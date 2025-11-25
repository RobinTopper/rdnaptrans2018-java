package io.github.rdnaptrans2018.api.transform;

public enum Crs {

  RD_NAP(7415, "epsg:7415", 1e4, 4), 
  ETRS89_ETRF2000(7931, "epsg:7931", 1e9, 9);

  private final int srid;
  private final String epsgCode;
  private final double scale;
  private final int decimals;

  Crs(int srid, String epsgCode, double scale, int decimals) {
    this.srid = srid;
    this.epsgCode = epsgCode;
    this.scale = scale;
    this.decimals = decimals;
  }

  public int getSrid() {
    return srid;
  }

  public String getEpsgCode() {
    return epsgCode;
  }

  public double getScale() {
    return scale;
  }

  public int getDecimals() {
    return decimals;
  }
}
