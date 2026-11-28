package com.apple.android.music.playback.util;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class PersistableMap {
    private static final java.lang.String ATTRIBUTE_TYPE = "type";
    private static final java.lang.String ENCODING = "UTF-8";
    private static final java.lang.String TAG = "PersistableMap";
    private static final java.lang.String TAG_ARRAY = "array";
    private static final java.lang.String TAG_BYTE = "byte";
    private static final java.lang.String TAG_CHAR = "char";
    private static final java.lang.String TAG_FALSE = "false";
    private static final java.lang.String TAG_FLOAT = "float";
    private static final java.lang.String TAG_INT = "int";
    private static final java.lang.String TAG_KEY = "key";
    private static final java.lang.String TAG_LONG = "long";
    private static final java.lang.String TAG_MAP = "map";
    private static final java.lang.String TAG_NULL = "null";
    private static final java.lang.String TAG_STRING = "string";
    private static final java.lang.String TAG_TRUE = "true";
    private final F.C1093a<java.lang.String, java.lang.Object> values;

    public PersistableMap() {
            r1 = this;
            r1.<init>()
            F.a r0 = new F.a
            r0.<init>()
            r1.values = r0
            return
    }

    public PersistableMap(int r2) {
            r1 = this;
            r1.<init>()
            F.a r0 = new F.a
            r0.<init>(r2)
            r1.values = r0
            return
    }

    public static com.apple.android.music.playback.util.PersistableMap createFromByteArray(byte[] r1) throws java.io.IOException {
            java.io.ByteArrayInputStream r0 = new java.io.ByteArrayInputStream
            r0.<init>(r1)
            com.apple.android.music.playback.util.PersistableMap r1 = createFromInputStream(r0)
            return r1
    }

    public static com.apple.android.music.playback.util.PersistableMap createFromInputStream(java.io.InputStream r4) throws java.io.IOException {
            com.apple.android.music.playback.util.PersistableMap r0 = new com.apple.android.music.playback.util.PersistableMap
            r0.<init>()
            org.xmlpull.v1.XmlPullParser r1 = android.util.Xml.newPullParser()     // Catch: org.xmlpull.v1.XmlPullParserException -> L42
            java.lang.String r2 = "http://xmlpull.org/v1/doc/features.html#process-namespaces"
            r3 = 0
            r1.setFeature(r2, r3)     // Catch: org.xmlpull.v1.XmlPullParserException -> L42
            java.lang.String r2 = "UTF-8"
            r1.setInput(r4, r2)     // Catch: org.xmlpull.v1.XmlPullParserException -> L42
            int r4 = r1.getEventType()     // Catch: org.xmlpull.v1.XmlPullParserException -> L42
            r2 = 0
        L19:
            r3 = 1
            if (r4 == r3) goto L41
            r3 = 2
            if (r4 != r3) goto L3c
            java.lang.String r4 = r1.getName()     // Catch: org.xmlpull.v1.XmlPullParserException -> L42
            java.lang.String r3 = "key"
            boolean r4 = r3.equals(r4)     // Catch: org.xmlpull.v1.XmlPullParserException -> L42
            if (r4 == 0) goto L31
            java.lang.String r4 = r1.nextText()     // Catch: org.xmlpull.v1.XmlPullParserException -> L42
            r2 = r4
            goto L3c
        L31:
            java.lang.Object r4 = readValueTag(r1)     // Catch: org.xmlpull.v1.XmlPullParserException -> L42
            if (r2 == 0) goto L3c
            F.a<java.lang.String, java.lang.Object> r3 = r0.values     // Catch: org.xmlpull.v1.XmlPullParserException -> L42
            r3.put(r2, r4)     // Catch: org.xmlpull.v1.XmlPullParserException -> L42
        L3c:
            int r4 = r1.next()     // Catch: org.xmlpull.v1.XmlPullParserException -> L42
            goto L19
        L41:
            return r0
        L42:
            r4 = move-exception
            java.io.IOException r0 = new java.io.IOException
            r0.<init>(r4)
            throw r0
    }

    private static java.lang.Object readValueTag(org.xmlpull.v1.XmlPullParser r4) throws java.io.IOException, org.xmlpull.v1.XmlPullParserException {
            java.lang.String r0 = "byte"
            java.lang.String r1 = r4.getName()
            r2 = 0
            boolean r3 = r0.equals(r1)     // Catch: java.lang.Throwable -> Lb9
            if (r3 == 0) goto L1a
            java.lang.String r4 = r4.nextText()     // Catch: java.lang.Throwable -> Lb9
            byte r4 = java.lang.Byte.parseByte(r4)     // Catch: java.lang.Throwable -> Lb9
            java.lang.Byte r4 = java.lang.Byte.valueOf(r4)     // Catch: java.lang.Throwable -> Lb9
            return r4
        L1a:
            java.lang.String r3 = "char"
            boolean r3 = r3.equals(r1)     // Catch: java.lang.Throwable -> Lb9
            if (r3 == 0) goto L30
            java.lang.String r4 = r4.nextText()     // Catch: java.lang.Throwable -> Lb9
            r0 = 0
            char r4 = r4.charAt(r0)     // Catch: java.lang.Throwable -> Lb9
            java.lang.Character r4 = java.lang.Character.valueOf(r4)     // Catch: java.lang.Throwable -> Lb9
            return r4
        L30:
            java.lang.String r3 = "false"
            boolean r3 = r3.equals(r1)     // Catch: java.lang.Throwable -> Lb9
            if (r3 == 0) goto L3b
            java.lang.Boolean r4 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> Lb9
            return r4
        L3b:
            java.lang.String r3 = "float"
            boolean r3 = r3.equals(r1)     // Catch: java.lang.Throwable -> Lb9
            if (r3 == 0) goto L50
            java.lang.String r4 = r4.nextText()     // Catch: java.lang.Throwable -> Lb9
            float r4 = java.lang.Float.parseFloat(r4)     // Catch: java.lang.Throwable -> Lb9
            java.lang.Float r4 = java.lang.Float.valueOf(r4)     // Catch: java.lang.Throwable -> Lb9
            return r4
        L50:
            java.lang.String r3 = "int"
            boolean r3 = r3.equals(r1)     // Catch: java.lang.Throwable -> Lb9
            if (r3 == 0) goto L65
            java.lang.String r4 = r4.nextText()     // Catch: java.lang.Throwable -> Lb9
            int r4 = java.lang.Integer.parseInt(r4)     // Catch: java.lang.Throwable -> Lb9
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Throwable -> Lb9
            return r4
        L65:
            java.lang.String r3 = "long"
            boolean r3 = r3.equals(r1)     // Catch: java.lang.Throwable -> Lb9
            if (r3 == 0) goto L7a
            java.lang.String r4 = r4.nextText()     // Catch: java.lang.Throwable -> Lb9
            long r0 = java.lang.Long.parseLong(r4)     // Catch: java.lang.Throwable -> Lb9
            java.lang.Long r4 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Throwable -> Lb9
            return r4
        L7a:
            java.lang.String r3 = "null"
            boolean r3 = r3.equals(r1)     // Catch: java.lang.Throwable -> Lb9
            if (r3 == 0) goto L83
            return r2
        L83:
            java.lang.String r3 = "string"
            boolean r3 = r3.equals(r1)     // Catch: java.lang.Throwable -> Lb9
            if (r3 == 0) goto L90
            java.lang.String r4 = r4.nextText()     // Catch: java.lang.Throwable -> Lb9
            return r4
        L90:
            java.lang.String r3 = "true"
            boolean r3 = r3.equals(r1)     // Catch: java.lang.Throwable -> Lb9
            if (r3 == 0) goto L9b
            java.lang.Boolean r4 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> Lb9
            return r4
        L9b:
            java.lang.String r3 = "array"
            boolean r1 = r3.equals(r1)     // Catch: java.lang.Throwable -> Lb9
            if (r1 == 0) goto Lb9
            java.lang.String r1 = "type"
            java.lang.String r1 = r4.getAttributeValue(r2, r1)     // Catch: java.lang.Throwable -> Lb9
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Throwable -> Lb9
            if (r0 == 0) goto Lb9
            java.lang.String r4 = r4.nextText()     // Catch: java.lang.Throwable -> Lb9
            r0 = 3
            byte[] r4 = android.util.Base64.decode(r4, r0)     // Catch: java.lang.Throwable -> Lb9
            return r4
        Lb9:
            return r2
    }

    public static byte[] writeToByteArray(com.apple.android.music.playback.util.PersistableMap r1) throws java.io.IOException {
            java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream
            r0.<init>()
            writeToOutputStream(r1, r0)
            byte[] r1 = r0.toByteArray()
            return r1
    }

    public static void writeToOutputStream(com.apple.android.music.playback.util.PersistableMap r6, java.io.OutputStream r7) throws java.io.IOException {
            org.xmlpull.v1.XmlSerializer r0 = android.util.Xml.newSerializer()
            java.lang.String r1 = "UTF-8"
            r0.setOutput(r7, r1)
            r7 = 0
            java.lang.String r1 = "map"
            r0.startTag(r7, r1)
            F.a<java.lang.String, java.lang.Object> r2 = r6.values
            int r2 = r2.f3590c
            r3 = 0
        L14:
            if (r3 >= r2) goto L35
            java.lang.String r4 = "key"
            r0.startTag(r7, r4)
            F.a<java.lang.String, java.lang.Object> r5 = r6.values
            java.lang.Object r5 = r5.h(r3)
            java.lang.String r5 = (java.lang.String) r5
            r0.text(r5)
            r0.endTag(r7, r4)
            F.a<java.lang.String, java.lang.Object> r4 = r6.values
            java.lang.Object r4 = r4.l(r3)
            writeValue(r0, r4)
            int r3 = r3 + 1
            goto L14
        L35:
            r0.endTag(r7, r1)
            r0.flush()
            return
    }

    private static void writeValue(org.xmlpull.v1.XmlSerializer r4, java.lang.Object r5) throws java.io.IOException {
            r0 = 0
            if (r5 != 0) goto L9
            java.lang.String r5 = "null"
            writeValueTag(r4, r5, r0)
            return
        L9:
            boolean r1 = r5 instanceof java.lang.Boolean
            if (r1 == 0) goto L15
            java.lang.String r5 = r5.toString()
            writeValueTag(r4, r5, r0)
            return
        L15:
            boolean r1 = r5 instanceof java.lang.Byte
            java.lang.String r2 = "byte"
            if (r1 == 0) goto L23
            java.lang.String r5 = r5.toString()
            writeValueTag(r4, r2, r5)
            return
        L23:
            boolean r1 = r5 instanceof java.lang.Character
            if (r1 == 0) goto L31
            java.lang.String r0 = "char"
            java.lang.String r5 = r5.toString()
            writeValueTag(r4, r0, r5)
            return
        L31:
            boolean r1 = r5 instanceof java.lang.Float
            if (r1 == 0) goto L3f
            java.lang.String r0 = "float"
            java.lang.String r5 = r5.toString()
            writeValueTag(r4, r0, r5)
            return
        L3f:
            boolean r1 = r5 instanceof java.lang.Integer
            if (r1 == 0) goto L4d
            java.lang.String r0 = "int"
            java.lang.String r5 = r5.toString()
            writeValueTag(r4, r0, r5)
            return
        L4d:
            boolean r1 = r5 instanceof java.lang.Long
            if (r1 == 0) goto L5b
            java.lang.String r0 = "long"
            java.lang.String r5 = r5.toString()
            writeValueTag(r4, r0, r5)
            return
        L5b:
            boolean r1 = r5 instanceof java.lang.String
            if (r1 == 0) goto L69
            java.lang.String r0 = "string"
            java.lang.String r5 = r5.toString()
            writeValueTag(r4, r0, r5)
            return
        L69:
            boolean r1 = r5 instanceof byte[]
            if (r1 == 0) goto L84
            java.lang.String r1 = "array"
            r4.startTag(r0, r1)
            java.lang.String r3 = "type"
            r4.attribute(r0, r3, r2)
            byte[] r5 = (byte[]) r5
            r2 = 3
            java.lang.String r5 = android.util.Base64.encodeToString(r5, r2)
            r4.text(r5)
            r4.endTag(r0, r1)
        L84:
            return
    }

    private static void writeValueTag(org.xmlpull.v1.XmlSerializer r1, java.lang.String r2, java.lang.String r3) throws java.io.IOException {
            r0 = 0
            r1.startTag(r0, r2)
            if (r3 == 0) goto L9
            r1.text(r3)
        L9:
            r1.endTag(r0, r2)
            return
    }

    public void clear() {
            r0 = this;
            F.a<java.lang.String, java.lang.Object> r0 = r0.values
            r0.clear()
            return
    }

    public boolean containsKey(java.lang.String r1) {
            r0 = this;
            F.a<java.lang.String, java.lang.Object> r0 = r0.values
            boolean r0 = r0.containsKey(r1)
            return r0
    }

    public boolean getBoolean(java.lang.String r2) {
            r1 = this;
            r0 = 0
            boolean r1 = r1.getBoolean(r2, r0)
            return r1
    }

    public boolean getBoolean(java.lang.String r1, boolean r2) {
            r0 = this;
            F.a<java.lang.String, java.lang.Object> r0 = r0.values
            java.lang.Object r0 = r0.get(r1)
            if (r0 != 0) goto L9
            goto L14
        L9:
            boolean r1 = r0 instanceof java.lang.Boolean
            if (r1 == 0) goto L14
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
        L14:
            return r2
    }

    public byte getByte(java.lang.String r2) {
            r1 = this;
            r0 = 0
            byte r1 = r1.getByte(r2, r0)
            return r1
    }

    public byte getByte(java.lang.String r1, byte r2) {
            r0 = this;
            F.a<java.lang.String, java.lang.Object> r0 = r0.values
            java.lang.Object r0 = r0.get(r1)
            if (r0 != 0) goto L9
            goto L14
        L9:
            boolean r1 = r0 instanceof java.lang.Byte
            if (r1 == 0) goto L14
            java.lang.Byte r0 = (java.lang.Byte) r0
            byte r0 = r0.byteValue()
            return r0
        L14:
            return r2
    }

    public byte[] getByteArray(java.lang.String r2) {
            r1 = this;
            r0 = 0
            byte[] r1 = r1.getByteArray(r2, r0)
            return r1
    }

    public byte[] getByteArray(java.lang.String r1, byte[] r2) {
            r0 = this;
            F.a<java.lang.String, java.lang.Object> r0 = r0.values
            java.lang.Object r0 = r0.get(r1)
            if (r0 != 0) goto L9
            goto L10
        L9:
            boolean r1 = r0 instanceof byte[]
            if (r1 == 0) goto L10
            byte[] r0 = (byte[]) r0
            return r0
        L10:
            return r2
    }

    public char getChar(java.lang.String r2) {
            r1 = this;
            r0 = 0
            char r1 = r1.getChar(r2, r0)
            return r1
    }

    public char getChar(java.lang.String r1, char r2) {
            r0 = this;
            F.a<java.lang.String, java.lang.Object> r0 = r0.values
            java.lang.Object r0 = r0.get(r1)
            if (r0 != 0) goto L9
            goto L14
        L9:
            boolean r1 = r0 instanceof java.lang.Character
            if (r1 == 0) goto L14
            java.lang.Character r0 = (java.lang.Character) r0
            char r0 = r0.charValue()
            return r0
        L14:
            return r2
    }

    public float getFloat(java.lang.String r2) {
            r1 = this;
            r0 = 0
            float r1 = r1.getFloat(r2, r0)
            return r1
    }

    public float getFloat(java.lang.String r1, float r2) {
            r0 = this;
            F.a<java.lang.String, java.lang.Object> r0 = r0.values
            java.lang.Object r0 = r0.get(r1)
            if (r0 != 0) goto L9
            goto L14
        L9:
            boolean r1 = r0 instanceof java.lang.Float
            if (r1 == 0) goto L14
            java.lang.Float r0 = (java.lang.Float) r0
            float r0 = r0.floatValue()
            return r0
        L14:
            return r2
    }

    public int getInt(java.lang.String r2) {
            r1 = this;
            r0 = 0
            int r1 = r1.getInt(r2, r0)
            return r1
    }

    public int getInt(java.lang.String r1, int r2) {
            r0 = this;
            F.a<java.lang.String, java.lang.Object> r0 = r0.values
            java.lang.Object r0 = r0.get(r1)
            if (r0 != 0) goto L9
            goto L14
        L9:
            boolean r1 = r0 instanceof java.lang.Integer
            if (r1 == 0) goto L14
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            return r0
        L14:
            return r2
    }

    public long getLong(java.lang.String r3) {
            r2 = this;
            r0 = 0
            long r2 = r2.getLong(r3, r0)
            return r2
    }

    public long getLong(java.lang.String r1, long r2) {
            r0 = this;
            F.a<java.lang.String, java.lang.Object> r0 = r0.values
            java.lang.Object r0 = r0.get(r1)
            if (r0 != 0) goto L9
            goto L14
        L9:
            boolean r1 = r0 instanceof java.lang.Long
            if (r1 == 0) goto L14
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            return r0
        L14:
            return r2
    }

    public java.lang.String getString(java.lang.String r2) {
            r1 = this;
            r0 = 0
            java.lang.String r1 = r1.getString(r2, r0)
            return r1
    }

    public java.lang.String getString(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            F.a<java.lang.String, java.lang.Object> r0 = r0.values
            java.lang.Object r0 = r0.get(r1)
            if (r0 != 0) goto L9
            goto L10
        L9:
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto L10
            java.lang.String r0 = (java.lang.String) r0
            return r0
        L10:
            return r2
    }

    public java.util.Set<java.lang.String> keySet() {
            r0 = this;
            F.a<java.lang.String, java.lang.Object> r0 = r0.values
            java.util.Set r0 = r0.keySet()
            return r0
    }

    public void putBoolean(java.lang.String r1, boolean r2) {
            r0 = this;
            F.a<java.lang.String, java.lang.Object> r0 = r0.values
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.put(r1, r2)
            return
    }

    public void putByte(java.lang.String r1, byte r2) {
            r0 = this;
            F.a<java.lang.String, java.lang.Object> r0 = r0.values
            java.lang.Byte r2 = java.lang.Byte.valueOf(r2)
            r0.put(r1, r2)
            return
    }

    public void putByteArray(java.lang.String r1, byte[] r2) {
            r0 = this;
            F.a<java.lang.String, java.lang.Object> r0 = r0.values
            r0.put(r1, r2)
            return
    }

    public void putChar(java.lang.String r1, char r2) {
            r0 = this;
            F.a<java.lang.String, java.lang.Object> r0 = r0.values
            java.lang.Character r2 = java.lang.Character.valueOf(r2)
            r0.put(r1, r2)
            return
    }

    public void putFloat(java.lang.String r1, float r2) {
            r0 = this;
            F.a<java.lang.String, java.lang.Object> r0 = r0.values
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            r0.put(r1, r2)
            return
    }

    public void putInt(java.lang.String r1, int r2) {
            r0 = this;
            F.a<java.lang.String, java.lang.Object> r0 = r0.values
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.put(r1, r2)
            return
    }

    public void putLong(java.lang.String r1, long r2) {
            r0 = this;
            F.a<java.lang.String, java.lang.Object> r0 = r0.values
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            r0.put(r1, r2)
            return
    }

    public void putString(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            F.a<java.lang.String, java.lang.Object> r0 = r0.values
            r0.put(r1, r2)
            return
    }
}
