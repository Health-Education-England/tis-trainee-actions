/*
 * The MIT License (MIT)
 *
 * Copyright 2025 Crown Copyright (Health Education England)
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy of this software and
 * associated documentation files (the "Software"), to deal in the Software without restriction,
 * including without limitation the rights to use, copy, modify, merge, publish, distribute,
 * sublicense, and/or sell copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in all copies or
 * substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR IMPLIED, INCLUDING BUT
 * NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND
 * NONINFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM,
 * DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE SOFTWARE.
 *
 */

package uk.nhs.tis.trainee.actions.dto.helpers;

import java.util.List;
import tools.jackson.core.JacksonException;
import tools.jackson.core.JsonParser;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.DeserializationContext;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.ValueDeserializer;
import tools.jackson.databind.json.JsonMapper;
import uk.nhs.tis.trainee.actions.dto.ProgrammeMembershipDto.CurriculumDto;

/**
 * A deserializer for CurriculumDto.
 *
 * <p>This deserializes a JSON string into a List of CurriculumDto object using Jackson.</p>
 */
public class CurriculaDeserializer extends ValueDeserializer<List<CurriculumDto>> {

  private static final ObjectMapper OBJECT_MAPPER = JsonMapper.builder().build();

  /**
   * Deserialize a JSON string into a CurriculumDto List. Note that a serialized value of "null"
   * will be converted into a null object.
   *
   * @param p    The JsonParser to read the JSON string.
   * @param ctxt The DeserializationContext.
   * @return The deserialized CurriculumDto List.
   * @throws JacksonException If an error occurs during deserialization.
   */
  @Override
  public List<CurriculumDto> deserialize(JsonParser p, DeserializationContext ctxt) {
    String curriculaString = p.getValueAsString();
    return OBJECT_MAPPER.readValue(curriculaString, new TypeReference<>() {
    });
  }
}
