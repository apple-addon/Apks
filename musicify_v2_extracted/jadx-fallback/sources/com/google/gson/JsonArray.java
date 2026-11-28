package com.google.gson;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class JsonArray extends com.google.gson.JsonElement implements java.lang.Iterable<com.google.gson.JsonElement> {
    private final java.util.ArrayList<com.google.gson.JsonElement> elements;

    public JsonArray() {
            r1 = this;
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.elements = r0
            return
    }

    public JsonArray(int r2) {
            r1 = this;
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>(r2)
            r1.elements = r0
            return
    }

    private com.google.gson.JsonElement getAsSingleElement() {
            r2 = this;
            java.util.ArrayList<com.google.gson.JsonElement> r0 = r2.elements
            int r0 = r0.size()
            r1 = 1
            if (r0 != r1) goto L13
            java.util.ArrayList<com.google.gson.JsonElement> r2 = r2.elements
            r0 = 0
            java.lang.Object r2 = r2.get(r0)
            com.google.gson.JsonElement r2 = (com.google.gson.JsonElement) r2
            return r2
        L13:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r1 = "Array must have size 1, but has size "
            java.lang.String r0 = F9.c.a(r0, r1)
            r2.<init>(r0)
            throw r2
    }

    public void add(com.google.gson.JsonElement r1) {
            r0 = this;
            if (r1 != 0) goto L4
            com.google.gson.JsonNull r1 = com.google.gson.JsonNull.INSTANCE
        L4:
            java.util.ArrayList<com.google.gson.JsonElement> r0 = r0.elements
            r0.add(r1)
            return
    }

    public void add(java.lang.Boolean r2) {
            r1 = this;
            java.util.ArrayList<com.google.gson.JsonElement> r1 = r1.elements
            if (r2 != 0) goto L7
            com.google.gson.JsonNull r2 = com.google.gson.JsonNull.INSTANCE
            goto Ld
        L7:
            com.google.gson.JsonPrimitive r0 = new com.google.gson.JsonPrimitive
            r0.<init>(r2)
            r2 = r0
        Ld:
            r1.add(r2)
            return
    }

    public void add(java.lang.Character r2) {
            r1 = this;
            java.util.ArrayList<com.google.gson.JsonElement> r1 = r1.elements
            if (r2 != 0) goto L7
            com.google.gson.JsonNull r2 = com.google.gson.JsonNull.INSTANCE
            goto Ld
        L7:
            com.google.gson.JsonPrimitive r0 = new com.google.gson.JsonPrimitive
            r0.<init>(r2)
            r2 = r0
        Ld:
            r1.add(r2)
            return
    }

    public void add(java.lang.Number r2) {
            r1 = this;
            java.util.ArrayList<com.google.gson.JsonElement> r1 = r1.elements
            if (r2 != 0) goto L7
            com.google.gson.JsonNull r2 = com.google.gson.JsonNull.INSTANCE
            goto Ld
        L7:
            com.google.gson.JsonPrimitive r0 = new com.google.gson.JsonPrimitive
            r0.<init>(r2)
            r2 = r0
        Ld:
            r1.add(r2)
            return
    }

    public void add(java.lang.String r2) {
            r1 = this;
            java.util.ArrayList<com.google.gson.JsonElement> r1 = r1.elements
            if (r2 != 0) goto L7
            com.google.gson.JsonNull r2 = com.google.gson.JsonNull.INSTANCE
            goto Ld
        L7:
            com.google.gson.JsonPrimitive r0 = new com.google.gson.JsonPrimitive
            r0.<init>(r2)
            r2 = r0
        Ld:
            r1.add(r2)
            return
    }

    public void addAll(com.google.gson.JsonArray r1) {
            r0 = this;
            java.util.ArrayList<com.google.gson.JsonElement> r0 = r0.elements
            java.util.ArrayList<com.google.gson.JsonElement> r1 = r1.elements
            r0.addAll(r1)
            return
    }

    public java.util.List<com.google.gson.JsonElement> asList() {
            r1 = this;
            com.google.gson.internal.NonNullElementWrapperList r0 = new com.google.gson.internal.NonNullElementWrapperList
            java.util.ArrayList<com.google.gson.JsonElement> r1 = r1.elements
            r0.<init>(r1)
            return r0
    }

    public boolean contains(com.google.gson.JsonElement r1) {
            r0 = this;
            java.util.ArrayList<com.google.gson.JsonElement> r0 = r0.elements
            boolean r0 = r0.contains(r1)
            return r0
    }

    @Override // com.google.gson.JsonElement
    public com.google.gson.JsonArray deepCopy() {
            r2 = this;
            java.util.ArrayList<com.google.gson.JsonElement> r0 = r2.elements
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L2e
            com.google.gson.JsonArray r0 = new com.google.gson.JsonArray
            java.util.ArrayList<com.google.gson.JsonElement> r1 = r2.elements
            int r1 = r1.size()
            r0.<init>(r1)
            java.util.ArrayList<com.google.gson.JsonElement> r2 = r2.elements
            java.util.Iterator r2 = r2.iterator()
        L19:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L2d
            java.lang.Object r1 = r2.next()
            com.google.gson.JsonElement r1 = (com.google.gson.JsonElement) r1
            com.google.gson.JsonElement r1 = r1.deepCopy()
            r0.add(r1)
            goto L19
        L2d:
            return r0
        L2e:
            com.google.gson.JsonArray r2 = new com.google.gson.JsonArray
            r2.<init>()
            return r2
    }

    @Override // com.google.gson.JsonElement
    public /* bridge */ /* synthetic */ com.google.gson.JsonElement deepCopy() {
            r0 = this;
            com.google.gson.JsonArray r0 = r0.deepCopy()
            return r0
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r2 == r1) goto L15
            boolean r0 = r2 instanceof com.google.gson.JsonArray
            if (r0 == 0) goto L13
            com.google.gson.JsonArray r2 = (com.google.gson.JsonArray) r2
            java.util.ArrayList<com.google.gson.JsonElement> r2 = r2.elements
            java.util.ArrayList<com.google.gson.JsonElement> r1 = r1.elements
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L13
            goto L15
        L13:
            r1 = 0
            return r1
        L15:
            r1 = 1
            return r1
    }

    public com.google.gson.JsonElement get(int r1) {
            r0 = this;
            java.util.ArrayList<com.google.gson.JsonElement> r0 = r0.elements
            java.lang.Object r0 = r0.get(r1)
            com.google.gson.JsonElement r0 = (com.google.gson.JsonElement) r0
            return r0
    }

    @Override // com.google.gson.JsonElement
    public java.math.BigDecimal getAsBigDecimal() {
            r0 = this;
            com.google.gson.JsonElement r0 = r0.getAsSingleElement()
            java.math.BigDecimal r0 = r0.getAsBigDecimal()
            return r0
    }

    @Override // com.google.gson.JsonElement
    public java.math.BigInteger getAsBigInteger() {
            r0 = this;
            com.google.gson.JsonElement r0 = r0.getAsSingleElement()
            java.math.BigInteger r0 = r0.getAsBigInteger()
            return r0
    }

    @Override // com.google.gson.JsonElement
    public boolean getAsBoolean() {
            r0 = this;
            com.google.gson.JsonElement r0 = r0.getAsSingleElement()
            boolean r0 = r0.getAsBoolean()
            return r0
    }

    @Override // com.google.gson.JsonElement
    public byte getAsByte() {
            r0 = this;
            com.google.gson.JsonElement r0 = r0.getAsSingleElement()
            byte r0 = r0.getAsByte()
            return r0
    }

    @Override // com.google.gson.JsonElement
    @java.lang.Deprecated
    public char getAsCharacter() {
            r0 = this;
            com.google.gson.JsonElement r0 = r0.getAsSingleElement()
            char r0 = r0.getAsCharacter()
            return r0
    }

    @Override // com.google.gson.JsonElement
    public double getAsDouble() {
            r2 = this;
            com.google.gson.JsonElement r2 = r2.getAsSingleElement()
            double r0 = r2.getAsDouble()
            return r0
    }

    @Override // com.google.gson.JsonElement
    public float getAsFloat() {
            r0 = this;
            com.google.gson.JsonElement r0 = r0.getAsSingleElement()
            float r0 = r0.getAsFloat()
            return r0
    }

    @Override // com.google.gson.JsonElement
    public int getAsInt() {
            r0 = this;
            com.google.gson.JsonElement r0 = r0.getAsSingleElement()
            int r0 = r0.getAsInt()
            return r0
    }

    @Override // com.google.gson.JsonElement
    public long getAsLong() {
            r2 = this;
            com.google.gson.JsonElement r2 = r2.getAsSingleElement()
            long r0 = r2.getAsLong()
            return r0
    }

    @Override // com.google.gson.JsonElement
    public java.lang.Number getAsNumber() {
            r0 = this;
            com.google.gson.JsonElement r0 = r0.getAsSingleElement()
            java.lang.Number r0 = r0.getAsNumber()
            return r0
    }

    @Override // com.google.gson.JsonElement
    public short getAsShort() {
            r0 = this;
            com.google.gson.JsonElement r0 = r0.getAsSingleElement()
            short r0 = r0.getAsShort()
            return r0
    }

    @Override // com.google.gson.JsonElement
    public java.lang.String getAsString() {
            r0 = this;
            com.google.gson.JsonElement r0 = r0.getAsSingleElement()
            java.lang.String r0 = r0.getAsString()
            return r0
    }

    public int hashCode() {
            r0 = this;
            java.util.ArrayList<com.google.gson.JsonElement> r0 = r0.elements
            int r0 = r0.hashCode()
            return r0
    }

    public boolean isEmpty() {
            r0 = this;
            java.util.ArrayList<com.google.gson.JsonElement> r0 = r0.elements
            boolean r0 = r0.isEmpty()
            return r0
    }

    @Override // java.lang.Iterable
    public java.util.Iterator<com.google.gson.JsonElement> iterator() {
            r0 = this;
            java.util.ArrayList<com.google.gson.JsonElement> r0 = r0.elements
            java.util.Iterator r0 = r0.iterator()
            return r0
    }

    public com.google.gson.JsonElement remove(int r1) {
            r0 = this;
            java.util.ArrayList<com.google.gson.JsonElement> r0 = r0.elements
            java.lang.Object r0 = r0.remove(r1)
            com.google.gson.JsonElement r0 = (com.google.gson.JsonElement) r0
            return r0
    }

    public boolean remove(com.google.gson.JsonElement r1) {
            r0 = this;
            java.util.ArrayList<com.google.gson.JsonElement> r0 = r0.elements
            boolean r0 = r0.remove(r1)
            return r0
    }

    public com.google.gson.JsonElement set(int r1, com.google.gson.JsonElement r2) {
            r0 = this;
            java.util.ArrayList<com.google.gson.JsonElement> r0 = r0.elements
            if (r2 != 0) goto L6
            com.google.gson.JsonNull r2 = com.google.gson.JsonNull.INSTANCE
        L6:
            java.lang.Object r0 = r0.set(r1, r2)
            com.google.gson.JsonElement r0 = (com.google.gson.JsonElement) r0
            return r0
    }

    public int size() {
            r0 = this;
            java.util.ArrayList<com.google.gson.JsonElement> r0 = r0.elements
            int r0 = r0.size()
            return r0
    }
}
