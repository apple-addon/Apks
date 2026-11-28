package com.google.gson;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class JsonElement {
    @java.lang.Deprecated
    public JsonElement() {
            r0 = this;
            r0.<init>()
            return
    }

    public abstract com.google.gson.JsonElement deepCopy();

    public java.math.BigDecimal getAsBigDecimal() {
            r1 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getSimpleName()
            r0.<init>(r1)
            throw r0
    }

    public java.math.BigInteger getAsBigInteger() {
            r1 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getSimpleName()
            r0.<init>(r1)
            throw r0
    }

    public boolean getAsBoolean() {
            r1 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getSimpleName()
            r0.<init>(r1)
            throw r0
    }

    public byte getAsByte() {
            r1 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getSimpleName()
            r0.<init>(r1)
            throw r0
    }

    @java.lang.Deprecated
    public char getAsCharacter() {
            r1 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getSimpleName()
            r0.<init>(r1)
            throw r0
    }

    public double getAsDouble() {
            r1 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getSimpleName()
            r0.<init>(r1)
            throw r0
    }

    public float getAsFloat() {
            r1 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getSimpleName()
            r0.<init>(r1)
            throw r0
    }

    public int getAsInt() {
            r1 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getSimpleName()
            r0.<init>(r1)
            throw r0
    }

    public com.google.gson.JsonArray getAsJsonArray() {
            r3 = this;
            boolean r0 = r3.isJsonArray()
            if (r0 == 0) goto L9
            com.google.gson.JsonArray r3 = (com.google.gson.JsonArray) r3
            return r3
        L9:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Not a JSON Array: "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            throw r0
    }

    public com.google.gson.JsonNull getAsJsonNull() {
            r3 = this;
            boolean r0 = r3.isJsonNull()
            if (r0 == 0) goto L9
            com.google.gson.JsonNull r3 = (com.google.gson.JsonNull) r3
            return r3
        L9:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Not a JSON Null: "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            throw r0
    }

    public com.google.gson.JsonObject getAsJsonObject() {
            r3 = this;
            boolean r0 = r3.isJsonObject()
            if (r0 == 0) goto L9
            com.google.gson.JsonObject r3 = (com.google.gson.JsonObject) r3
            return r3
        L9:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Not a JSON Object: "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            throw r0
    }

    public com.google.gson.JsonPrimitive getAsJsonPrimitive() {
            r3 = this;
            boolean r0 = r3.isJsonPrimitive()
            if (r0 == 0) goto L9
            com.google.gson.JsonPrimitive r3 = (com.google.gson.JsonPrimitive) r3
            return r3
        L9:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Not a JSON Primitive: "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            throw r0
    }

    public long getAsLong() {
            r1 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getSimpleName()
            r0.<init>(r1)
            throw r0
    }

    public java.lang.Number getAsNumber() {
            r1 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getSimpleName()
            r0.<init>(r1)
            throw r0
    }

    public short getAsShort() {
            r1 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getSimpleName()
            r0.<init>(r1)
            throw r0
    }

    public java.lang.String getAsString() {
            r1 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getSimpleName()
            r0.<init>(r1)
            throw r0
    }

    public boolean isJsonArray() {
            r0 = this;
            boolean r0 = r0 instanceof com.google.gson.JsonArray
            return r0
    }

    public boolean isJsonNull() {
            r0 = this;
            boolean r0 = r0 instanceof com.google.gson.JsonNull
            return r0
    }

    public boolean isJsonObject() {
            r0 = this;
            boolean r0 = r0 instanceof com.google.gson.JsonObject
            return r0
    }

    public boolean isJsonPrimitive() {
            r0 = this;
            boolean r0 = r0 instanceof com.google.gson.JsonPrimitive
            return r0
    }

    public java.lang.String toString() {
            r3 = this;
            java.io.StringWriter r0 = new java.io.StringWriter     // Catch: java.io.IOException -> L16
            r0.<init>()     // Catch: java.io.IOException -> L16
            com.google.gson.stream.JsonWriter r1 = new com.google.gson.stream.JsonWriter     // Catch: java.io.IOException -> L16
            r1.<init>(r0)     // Catch: java.io.IOException -> L16
            r2 = 1
            r1.setLenient(r2)     // Catch: java.io.IOException -> L16
            com.google.gson.internal.Streams.write(r3, r1)     // Catch: java.io.IOException -> L16
            java.lang.String r3 = r0.toString()     // Catch: java.io.IOException -> L16
            return r3
        L16:
            r3 = move-exception
            java.lang.AssertionError r0 = new java.lang.AssertionError
            r0.<init>(r3)
            throw r0
    }
}
