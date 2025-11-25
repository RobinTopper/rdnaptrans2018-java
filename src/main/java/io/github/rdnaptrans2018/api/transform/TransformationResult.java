package io.github.rdnaptrans2018.api.transform;

import com.fasterxml.jackson.annotation.JsonRawValue;

public class TransformationResult {

  @JsonRawValue
  private String data;

  private TransformationResult(String data) {
    this.data = data;
  }

  public static TransformationResultBuilder builder() {
    return new TransformationResultBuilder();
  }

  public String getData() {
    return data;
  }

  public static class TransformationResultBuilder {
    private String data;

    public TransformationResultBuilder data(String data) {
      this.data = data;
      return this;
    }

    public TransformationResult build() {
      return new TransformationResult(data);
    }
  }
}
