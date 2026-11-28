package com.apple.android.music.typeadapter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class NotesTypeAdapter extends com.google.gson.TypeAdapter<com.apple.android.music.model.Notes> {
    public NotesTypeAdapter() {
            r0 = this;
            r0.<init>()
            return
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.TypeAdapter
    public com.apple.android.music.model.Notes read(com.google.gson.stream.JsonReader r3) throws java.io.IOException {
            r2 = this;
            com.apple.android.music.model.Notes r2 = new com.apple.android.music.model.Notes
            r2.<init>()
            com.google.gson.stream.JsonToken r0 = com.google.gson.stream.JsonToken.NULL
            com.google.gson.stream.JsonToken r1 = r3.peek()
            if (r0 != r1) goto L12
            r3.nextNull()
            r2 = 0
            return r2
        L12:
            r3.beginObject()
        L15:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L53
            java.lang.String r0 = r3.nextName()
            java.lang.String r1 = "standard"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L2f
            java.lang.String r0 = com.apple.android.music.typeadapter.TypeAdapterUtil.nextOptionalString(r3)
            r2.setStandardNotes(r0)
            goto L15
        L2f:
            java.lang.String r1 = "short"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L3f
            java.lang.String r0 = com.apple.android.music.typeadapter.TypeAdapterUtil.nextOptionalString(r3)
            r2.setShortNotes(r0)
            goto L15
        L3f:
            java.lang.String r1 = "tagline"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L4f
            java.lang.String r0 = com.apple.android.music.typeadapter.TypeAdapterUtil.nextOptionalString(r3)
            r2.setTagline(r0)
            goto L15
        L4f:
            r3.skipValue()
            goto L15
        L53:
            r3.endObject()
            return r2
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ com.apple.android.music.model.Notes read(com.google.gson.stream.JsonReader r1) throws java.io.IOException {
            r0 = this;
            com.apple.android.music.model.Notes r0 = r0.read(r1)
            return r0
    }

    /* JADX INFO: renamed from: write, reason: avoid collision after fix types in other method */
    public void write2(com.google.gson.stream.JsonWriter r1, com.apple.android.music.model.Notes r2) throws java.io.IOException {
            r0 = this;
            r1.beginObject()
            r1.endObject()
            return
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ void write(com.google.gson.stream.JsonWriter r1, com.apple.android.music.model.Notes r2) throws java.io.IOException {
            r0 = this;
            com.apple.android.music.model.Notes r2 = (com.apple.android.music.model.Notes) r2
            r0.write2(r1, r2)
            return
    }
}
