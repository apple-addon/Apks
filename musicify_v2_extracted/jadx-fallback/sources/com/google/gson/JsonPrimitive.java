package com.google.gson;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class JsonPrimitive extends com.google.gson.JsonElement {
    private final java.lang.Object value;

    public JsonPrimitive(java.lang.Boolean r1) {
            r0 = this;
            r0.<init>()
            java.util.Objects.requireNonNull(r1)
            r0.value = r1
            return
    }

    public JsonPrimitive(java.lang.Character r1) {
            r0 = this;
            r0.<init>()
            java.util.Objects.requireNonNull(r1)
            java.lang.String r1 = r1.toString()
            r0.value = r1
            return
    }

    public JsonPrimitive(java.lang.Number r1) {
            r0 = this;
            r0.<init>()
            java.util.Objects.requireNonNull(r1)
            r0.value = r1
            return
    }

    public JsonPrimitive(java.lang.String r1) {
            r0 = this;
            r0.<init>()
            java.util.Objects.requireNonNull(r1)
            r0.value = r1
            return
    }

    private static boolean isIntegral(com.google.gson.JsonPrimitive r2) {
            java.lang.Object r2 = r2.value
            boolean r0 = r2 instanceof java.lang.Number
            r1 = 0
            if (r0 == 0) goto L21
            java.lang.Number r2 = (java.lang.Number) r2
            boolean r0 = r2 instanceof java.math.BigInteger
            if (r0 != 0) goto L1f
            boolean r0 = r2 instanceof java.lang.Long
            if (r0 != 0) goto L1f
            boolean r0 = r2 instanceof java.lang.Integer
            if (r0 != 0) goto L1f
            boolean r0 = r2 instanceof java.lang.Short
            if (r0 != 0) goto L1f
            boolean r2 = r2 instanceof java.lang.Byte
            if (r2 == 0) goto L1e
            goto L1f
        L1e:
            return r1
        L1f:
            r2 = 1
            return r2
        L21:
            return r1
    }

    @Override // com.google.gson.JsonElement
    public /* bridge */ /* synthetic */ com.google.gson.JsonElement deepCopy() {
            r0 = this;
            com.google.gson.JsonPrimitive r0 = r0.deepCopy()
            return r0
    }

    @Override // com.google.gson.JsonElement
    public com.google.gson.JsonPrimitive deepCopy() {
            r0 = this;
            return r0
    }

    public boolean equals(java.lang.Object r6) {
            r5 = this;
            r0 = 1
            if (r5 != r6) goto L4
            return r0
        L4:
            r1 = 0
            if (r6 == 0) goto L74
            java.lang.Class r2 = r6.getClass()
            java.lang.Class<com.google.gson.JsonPrimitive> r3 = com.google.gson.JsonPrimitive.class
            if (r3 == r2) goto L10
            goto L74
        L10:
            com.google.gson.JsonPrimitive r6 = (com.google.gson.JsonPrimitive) r6
            java.lang.Object r2 = r5.value
            if (r2 != 0) goto L1c
            java.lang.Object r5 = r6.value
            if (r5 != 0) goto L1b
            return r0
        L1b:
            return r1
        L1c:
            boolean r2 = isIntegral(r5)
            if (r2 == 0) goto L3e
            boolean r2 = isIntegral(r6)
            if (r2 == 0) goto L3e
            java.lang.Number r5 = r5.getAsNumber()
            long r2 = r5.longValue()
            java.lang.Number r5 = r6.getAsNumber()
            long r5 = r5.longValue()
            int r5 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r5 != 0) goto L3d
            return r0
        L3d:
            return r1
        L3e:
            java.lang.Object r2 = r5.value
            boolean r3 = r2 instanceof java.lang.Number
            if (r3 == 0) goto L6d
            java.lang.Object r3 = r6.value
            boolean r3 = r3 instanceof java.lang.Number
            if (r3 == 0) goto L6d
            java.lang.Number r5 = r5.getAsNumber()
            double r2 = r5.doubleValue()
            java.lang.Number r5 = r6.getAsNumber()
            double r5 = r5.doubleValue()
            int r4 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r4 == 0) goto L6c
            boolean r2 = java.lang.Double.isNaN(r2)
            if (r2 == 0) goto L6b
            boolean r5 = java.lang.Double.isNaN(r5)
            if (r5 == 0) goto L6b
            goto L6c
        L6b:
            return r1
        L6c:
            return r0
        L6d:
            java.lang.Object r5 = r6.value
            boolean r5 = r2.equals(r5)
            return r5
        L74:
            return r1
    }

    @Override // com.google.gson.JsonElement
    public java.math.BigDecimal getAsBigDecimal() {
            r2 = this;
            java.lang.Object r0 = r2.value
            boolean r1 = r0 instanceof java.math.BigDecimal
            if (r1 == 0) goto L9
            java.math.BigDecimal r0 = (java.math.BigDecimal) r0
            return r0
        L9:
            java.math.BigDecimal r0 = new java.math.BigDecimal
            java.lang.String r2 = r2.getAsString()
            r0.<init>(r2)
            return r0
    }

    @Override // com.google.gson.JsonElement
    public java.math.BigInteger getAsBigInteger() {
            r2 = this;
            java.lang.Object r0 = r2.value
            boolean r1 = r0 instanceof java.math.BigInteger
            if (r1 == 0) goto L9
            java.math.BigInteger r0 = (java.math.BigInteger) r0
            return r0
        L9:
            java.math.BigInteger r0 = new java.math.BigInteger
            java.lang.String r2 = r2.getAsString()
            r0.<init>(r2)
            return r0
    }

    @Override // com.google.gson.JsonElement
    public boolean getAsBoolean() {
            r1 = this;
            boolean r0 = r1.isBoolean()
            if (r0 == 0) goto Lf
            java.lang.Object r1 = r1.value
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            return r1
        Lf:
            java.lang.String r1 = r1.getAsString()
            boolean r1 = java.lang.Boolean.parseBoolean(r1)
            return r1
    }

    @Override // com.google.gson.JsonElement
    public byte getAsByte() {
            r1 = this;
            boolean r0 = r1.isNumber()
            if (r0 == 0) goto Lf
            java.lang.Number r1 = r1.getAsNumber()
            byte r1 = r1.byteValue()
            return r1
        Lf:
            java.lang.String r1 = r1.getAsString()
            byte r1 = java.lang.Byte.parseByte(r1)
            return r1
    }

    @Override // com.google.gson.JsonElement
    @java.lang.Deprecated
    public char getAsCharacter() {
            r1 = this;
            java.lang.String r1 = r1.getAsString()
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L10
            r0 = 0
            char r1 = r1.charAt(r0)
            return r1
        L10:
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "String value is empty"
            r1.<init>(r0)
            throw r1
    }

    @Override // com.google.gson.JsonElement
    public double getAsDouble() {
            r2 = this;
            boolean r0 = r2.isNumber()
            if (r0 == 0) goto Lf
            java.lang.Number r2 = r2.getAsNumber()
            double r0 = r2.doubleValue()
            return r0
        Lf:
            java.lang.String r2 = r2.getAsString()
            double r0 = java.lang.Double.parseDouble(r2)
            return r0
    }

    @Override // com.google.gson.JsonElement
    public float getAsFloat() {
            r1 = this;
            boolean r0 = r1.isNumber()
            if (r0 == 0) goto Lf
            java.lang.Number r1 = r1.getAsNumber()
            float r1 = r1.floatValue()
            return r1
        Lf:
            java.lang.String r1 = r1.getAsString()
            float r1 = java.lang.Float.parseFloat(r1)
            return r1
    }

    @Override // com.google.gson.JsonElement
    public int getAsInt() {
            r1 = this;
            boolean r0 = r1.isNumber()
            if (r0 == 0) goto Lf
            java.lang.Number r1 = r1.getAsNumber()
            int r1 = r1.intValue()
            return r1
        Lf:
            java.lang.String r1 = r1.getAsString()
            int r1 = java.lang.Integer.parseInt(r1)
            return r1
    }

    @Override // com.google.gson.JsonElement
    public long getAsLong() {
            r2 = this;
            boolean r0 = r2.isNumber()
            if (r0 == 0) goto Lf
            java.lang.Number r2 = r2.getAsNumber()
            long r0 = r2.longValue()
            return r0
        Lf:
            java.lang.String r2 = r2.getAsString()
            long r0 = java.lang.Long.parseLong(r2)
            return r0
    }

    @Override // com.google.gson.JsonElement
    public java.lang.Number getAsNumber() {
            r1 = this;
            java.lang.Object r1 = r1.value
            boolean r0 = r1 instanceof java.lang.Number
            if (r0 == 0) goto L9
            java.lang.Number r1 = (java.lang.Number) r1
            return r1
        L9:
            boolean r0 = r1 instanceof java.lang.String
            if (r0 == 0) goto L15
            com.google.gson.internal.LazilyParsedNumber r0 = new com.google.gson.internal.LazilyParsedNumber
            java.lang.String r1 = (java.lang.String) r1
            r0.<init>(r1)
            return r0
        L15:
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Primitive is neither a number nor a string"
            r1.<init>(r0)
            throw r1
    }

    @Override // com.google.gson.JsonElement
    public short getAsShort() {
            r1 = this;
            boolean r0 = r1.isNumber()
            if (r0 == 0) goto Lf
            java.lang.Number r1 = r1.getAsNumber()
            short r1 = r1.shortValue()
            return r1
        Lf:
            java.lang.String r1 = r1.getAsString()
            short r1 = java.lang.Short.parseShort(r1)
            return r1
    }

    @Override // com.google.gson.JsonElement
    public java.lang.String getAsString() {
            r3 = this;
            java.lang.Object r0 = r3.value
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto L9
            java.lang.String r0 = (java.lang.String) r0
            return r0
        L9:
            boolean r0 = r3.isNumber()
            if (r0 == 0) goto L18
            java.lang.Number r3 = r3.getAsNumber()
            java.lang.String r3 = r3.toString()
            return r3
        L18:
            boolean r0 = r3.isBoolean()
            if (r0 == 0) goto L27
            java.lang.Object r3 = r3.value
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            java.lang.String r3 = r3.toString()
            return r3
        L27:
            java.lang.AssertionError r0 = new java.lang.AssertionError
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unexpected value type: "
            r1.<init>(r2)
            java.lang.Object r3 = r3.value
            java.lang.Class r3 = r3.getClass()
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            throw r0
    }

    public int hashCode() {
            r4 = this;
            java.lang.Object r0 = r4.value
            if (r0 != 0) goto L7
            r4 = 31
            return r4
        L7:
            boolean r0 = isIntegral(r4)
            r1 = 32
            if (r0 == 0) goto L1c
            java.lang.Number r4 = r4.getAsNumber()
            long r2 = r4.longValue()
        L17:
            long r0 = r2 >>> r1
            long r0 = r0 ^ r2
            int r4 = (int) r0
            return r4
        L1c:
            java.lang.Object r0 = r4.value
            boolean r2 = r0 instanceof java.lang.Number
            if (r2 == 0) goto L2f
            java.lang.Number r4 = r4.getAsNumber()
            double r2 = r4.doubleValue()
            long r2 = java.lang.Double.doubleToLongBits(r2)
            goto L17
        L2f:
            int r4 = r0.hashCode()
            return r4
    }

    public boolean isBoolean() {
            r0 = this;
            java.lang.Object r0 = r0.value
            boolean r0 = r0 instanceof java.lang.Boolean
            return r0
    }

    public boolean isNumber() {
            r0 = this;
            java.lang.Object r0 = r0.value
            boolean r0 = r0 instanceof java.lang.Number
            return r0
    }

    public boolean isString() {
            r0 = this;
            java.lang.Object r0 = r0.value
            boolean r0 = r0 instanceof java.lang.String
            return r0
    }
}
