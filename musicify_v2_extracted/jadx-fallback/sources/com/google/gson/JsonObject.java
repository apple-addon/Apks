package com.google.gson;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class JsonObject extends com.google.gson.JsonElement {
    private final com.google.gson.internal.LinkedTreeMap<java.lang.String, com.google.gson.JsonElement> members;

    public JsonObject() {
            r2 = this;
            r2.<init>()
            com.google.gson.internal.LinkedTreeMap r0 = new com.google.gson.internal.LinkedTreeMap
            r1 = 0
            r0.<init>(r1)
            r2.members = r0
            return
    }

    public void add(java.lang.String r1, com.google.gson.JsonElement r2) {
            r0 = this;
            com.google.gson.internal.LinkedTreeMap<java.lang.String, com.google.gson.JsonElement> r0 = r0.members
            if (r2 != 0) goto L6
            com.google.gson.JsonNull r2 = com.google.gson.JsonNull.INSTANCE
        L6:
            r0.put(r1, r2)
            return
    }

    public void addProperty(java.lang.String r2, java.lang.Boolean r3) {
            r1 = this;
            if (r3 != 0) goto L5
            com.google.gson.JsonNull r3 = com.google.gson.JsonNull.INSTANCE
            goto Lb
        L5:
            com.google.gson.JsonPrimitive r0 = new com.google.gson.JsonPrimitive
            r0.<init>(r3)
            r3 = r0
        Lb:
            r1.add(r2, r3)
            return
    }

    public void addProperty(java.lang.String r2, java.lang.Character r3) {
            r1 = this;
            if (r3 != 0) goto L5
            com.google.gson.JsonNull r3 = com.google.gson.JsonNull.INSTANCE
            goto Lb
        L5:
            com.google.gson.JsonPrimitive r0 = new com.google.gson.JsonPrimitive
            r0.<init>(r3)
            r3 = r0
        Lb:
            r1.add(r2, r3)
            return
    }

    public void addProperty(java.lang.String r2, java.lang.Number r3) {
            r1 = this;
            if (r3 != 0) goto L5
            com.google.gson.JsonNull r3 = com.google.gson.JsonNull.INSTANCE
            goto Lb
        L5:
            com.google.gson.JsonPrimitive r0 = new com.google.gson.JsonPrimitive
            r0.<init>(r3)
            r3 = r0
        Lb:
            r1.add(r2, r3)
            return
    }

    public void addProperty(java.lang.String r2, java.lang.String r3) {
            r1 = this;
            if (r3 != 0) goto L5
            com.google.gson.JsonNull r3 = com.google.gson.JsonNull.INSTANCE
            goto Lb
        L5:
            com.google.gson.JsonPrimitive r0 = new com.google.gson.JsonPrimitive
            r0.<init>(r3)
            r3 = r0
        Lb:
            r1.add(r2, r3)
            return
    }

    public java.util.Map<java.lang.String, com.google.gson.JsonElement> asMap() {
            r0 = this;
            com.google.gson.internal.LinkedTreeMap<java.lang.String, com.google.gson.JsonElement> r0 = r0.members
            return r0
    }

    @Override // com.google.gson.JsonElement
    public /* bridge */ /* synthetic */ com.google.gson.JsonElement deepCopy() {
            r0 = this;
            com.google.gson.JsonObject r0 = r0.deepCopy()
            return r0
    }

    @Override // com.google.gson.JsonElement
    public com.google.gson.JsonObject deepCopy() {
            r3 = this;
            com.google.gson.JsonObject r0 = new com.google.gson.JsonObject
            r0.<init>()
            com.google.gson.internal.LinkedTreeMap<java.lang.String, com.google.gson.JsonElement> r3 = r3.members
            java.util.Set r3 = r3.entrySet()
            java.util.Iterator r3 = r3.iterator()
        Lf:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L2f
            java.lang.Object r1 = r3.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r1 = r1.getValue()
            com.google.gson.JsonElement r1 = (com.google.gson.JsonElement) r1
            com.google.gson.JsonElement r1 = r1.deepCopy()
            r0.add(r2, r1)
            goto Lf
        L2f:
            return r0
    }

    public java.util.Set<java.util.Map.Entry<java.lang.String, com.google.gson.JsonElement>> entrySet() {
            r0 = this;
            com.google.gson.internal.LinkedTreeMap<java.lang.String, com.google.gson.JsonElement> r0 = r0.members
            java.util.Set r0 = r0.entrySet()
            return r0
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r2 == r1) goto L15
            boolean r0 = r2 instanceof com.google.gson.JsonObject
            if (r0 == 0) goto L13
            com.google.gson.JsonObject r2 = (com.google.gson.JsonObject) r2
            com.google.gson.internal.LinkedTreeMap<java.lang.String, com.google.gson.JsonElement> r2 = r2.members
            com.google.gson.internal.LinkedTreeMap<java.lang.String, com.google.gson.JsonElement> r1 = r1.members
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

    public com.google.gson.JsonElement get(java.lang.String r1) {
            r0 = this;
            com.google.gson.internal.LinkedTreeMap<java.lang.String, com.google.gson.JsonElement> r0 = r0.members
            java.lang.Object r0 = r0.get(r1)
            com.google.gson.JsonElement r0 = (com.google.gson.JsonElement) r0
            return r0
    }

    public com.google.gson.JsonArray getAsJsonArray(java.lang.String r1) {
            r0 = this;
            com.google.gson.internal.LinkedTreeMap<java.lang.String, com.google.gson.JsonElement> r0 = r0.members
            java.lang.Object r0 = r0.get(r1)
            com.google.gson.JsonArray r0 = (com.google.gson.JsonArray) r0
            return r0
    }

    public com.google.gson.JsonObject getAsJsonObject(java.lang.String r1) {
            r0 = this;
            com.google.gson.internal.LinkedTreeMap<java.lang.String, com.google.gson.JsonElement> r0 = r0.members
            java.lang.Object r0 = r0.get(r1)
            com.google.gson.JsonObject r0 = (com.google.gson.JsonObject) r0
            return r0
    }

    public com.google.gson.JsonPrimitive getAsJsonPrimitive(java.lang.String r1) {
            r0 = this;
            com.google.gson.internal.LinkedTreeMap<java.lang.String, com.google.gson.JsonElement> r0 = r0.members
            java.lang.Object r0 = r0.get(r1)
            com.google.gson.JsonPrimitive r0 = (com.google.gson.JsonPrimitive) r0
            return r0
    }

    public boolean has(java.lang.String r1) {
            r0 = this;
            com.google.gson.internal.LinkedTreeMap<java.lang.String, com.google.gson.JsonElement> r0 = r0.members
            boolean r0 = r0.containsKey(r1)
            return r0
    }

    public int hashCode() {
            r0 = this;
            com.google.gson.internal.LinkedTreeMap<java.lang.String, com.google.gson.JsonElement> r0 = r0.members
            int r0 = r0.hashCode()
            return r0
    }

    public boolean isEmpty() {
            r0 = this;
            com.google.gson.internal.LinkedTreeMap<java.lang.String, com.google.gson.JsonElement> r0 = r0.members
            int r0 = r0.size()
            if (r0 != 0) goto La
            r0 = 1
            return r0
        La:
            r0 = 0
            return r0
    }

    public java.util.Set<java.lang.String> keySet() {
            r0 = this;
            com.google.gson.internal.LinkedTreeMap<java.lang.String, com.google.gson.JsonElement> r0 = r0.members
            java.util.Set r0 = r0.keySet()
            return r0
    }

    public com.google.gson.JsonElement remove(java.lang.String r1) {
            r0 = this;
            com.google.gson.internal.LinkedTreeMap<java.lang.String, com.google.gson.JsonElement> r0 = r0.members
            java.lang.Object r0 = r0.remove(r1)
            com.google.gson.JsonElement r0 = (com.google.gson.JsonElement) r0
            return r0
    }

    public int size() {
            r0 = this;
            com.google.gson.internal.LinkedTreeMap<java.lang.String, com.google.gson.JsonElement> r0 = r0.members
            int r0 = r0.size()
            return r0
    }
}
