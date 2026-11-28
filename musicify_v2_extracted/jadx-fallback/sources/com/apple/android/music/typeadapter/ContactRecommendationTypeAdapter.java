package com.apple.android.music.typeadapter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class ContactRecommendationTypeAdapter extends com.google.gson.TypeAdapter<java.util.List<com.apple.android.music.model.Contact>> {
    java.util.List<com.apple.android.music.model.Contact> recommendedContacts;

    public ContactRecommendationTypeAdapter() {
            r1 = this;
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.recommendedContacts = r0
            return
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ java.util.List<com.apple.android.music.model.Contact> read(com.google.gson.stream.JsonReader r1) throws java.io.IOException {
            r0 = this;
            java.util.List r0 = r0.read2(r1)
            return r0
    }

    @Override // com.google.gson.TypeAdapter
    /* JADX INFO: renamed from: read, reason: avoid collision after fix types in other method */
    public java.util.List<com.apple.android.music.model.Contact> read2(com.google.gson.stream.JsonReader r4) throws java.io.IOException {
            r3 = this;
            com.google.gson.stream.JsonToken r0 = com.google.gson.stream.JsonToken.NULL
            com.google.gson.stream.JsonToken r1 = r4.peek()
            if (r0 != r1) goto Le
            r4.nextNull()
            java.util.List<com.apple.android.music.model.Contact> r3 = r3.recommendedContacts
            return r3
        Le:
            com.google.gson.Gson r0 = new com.google.gson.Gson
            r0.<init>()
            r4.beginObject()
        L16:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L50
            java.lang.String r1 = r4.nextName()
            java.lang.String r2 = "contacts"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L35
            java.lang.String r2 = "friends"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L31
            goto L35
        L31:
            r4.skipValue()
            goto L16
        L35:
            r4.beginArray()
        L38:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L4c
            java.util.List<com.apple.android.music.model.Contact> r1 = r3.recommendedContacts
            java.lang.Class<com.apple.android.music.model.Contact> r2 = com.apple.android.music.model.Contact.class
            java.lang.Object r2 = r0.fromJson(r4, r2)
            com.apple.android.music.model.Contact r2 = (com.apple.android.music.model.Contact) r2
            r1.add(r2)
            goto L38
        L4c:
            r4.endArray()
            goto L16
        L50:
            r4.endObject()
            java.util.List<com.apple.android.music.model.Contact> r3 = r3.recommendedContacts
            return r3
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ void write(com.google.gson.stream.JsonWriter r1, java.util.List<com.apple.android.music.model.Contact> r2) throws java.io.IOException {
            r0 = this;
            java.util.List r2 = (java.util.List) r2
            r0.write2(r1, r2)
            return
    }

    /* JADX INFO: renamed from: write, reason: avoid collision after fix types in other method */
    public void write2(com.google.gson.stream.JsonWriter r1, java.util.List<com.apple.android.music.model.Contact> r2) throws java.io.IOException {
            r0 = this;
            r1.beginArray()
            r1.beginObject()
            r1.endObject()
            r1.endArray()
            return
    }
}
