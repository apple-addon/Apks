package com.apple.android.music.typeadapter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class ProfilePageDataTypeAdapter extends com.google.gson.TypeAdapter<com.apple.android.music.model.ProfilePageData> {
    public ProfilePageDataTypeAdapter() {
            r0 = this;
            r0.<init>()
            return
    }

    private void readChildrenArray(com.google.gson.stream.JsonReader r3, com.apple.android.music.model.PageModule r4, com.apple.android.music.model.ProfilePageData r5) throws java.io.IOException {
            r2 = this;
            com.google.gson.stream.JsonToken r0 = com.google.gson.stream.JsonToken.NULL
            com.google.gson.stream.JsonToken r1 = r3.peek()
            if (r0 != r1) goto Lc
            r3.nextNull()
            return
        Lc:
            java.util.ArrayList r0 = Hd.a.d(r3)
        L10:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L20
            java.lang.String r1 = r2.readContentObject(r3, r5)
            if (r1 == 0) goto L10
            r0.add(r1)
            goto L10
        L20:
            r3.endArray()
            r4.setContentIds(r0)
            return
    }

    private java.lang.String readContentObject(com.google.gson.stream.JsonReader r5, com.apple.android.music.model.ProfilePageData r6) throws java.io.IOException {
            r4 = this;
            r5.beginObject()
            com.apple.android.music.model.SocialProfileStatus r4 = com.apple.android.music.model.SocialProfileStatus.PROFILE_NONE
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1 = 0
        L8:
            boolean r2 = r5.hasNext()
            if (r2 == 0) goto L46
            java.lang.String r2 = r5.nextName()
            java.lang.String r3 = "contentId"
            boolean r3 = r3.equals(r2)
            if (r3 == 0) goto L1f
            java.lang.String r1 = com.apple.android.music.typeadapter.TypeAdapterUtil.nextOptionalString(r5)
            goto L8
        L1f:
            java.lang.String r3 = "followState"
            boolean r3 = r3.equals(r2)
            if (r3 == 0) goto L31
            com.apple.android.music.typeadapter.SocialProfileFollowStatusTypeAdapter r4 = new com.apple.android.music.typeadapter.SocialProfileFollowStatusTypeAdapter
            r4.<init>()
            com.apple.android.music.model.SocialProfileStatus r4 = r4.read(r5)
            goto L8
        L31:
            java.lang.String r3 = "isHidden"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L42
            boolean r0 = r5.nextBoolean()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            goto L8
        L42:
            r5.skipValue()
            goto L8
        L46:
            java.util.Map<java.lang.String, com.apple.android.music.model.SocialProfileStatus> r2 = r6.profileFollowMap
            r2.put(r1, r4)
            java.util.Map<java.lang.String, java.lang.Boolean> r4 = r6.contentExtras
            r4.put(r1, r0)
            r5.endObject()
            return r1
    }

    private com.apple.android.music.model.PageModule readProfilePageDataSection(com.google.gson.stream.JsonReader r4, com.apple.android.music.model.ProfilePageData r5) throws java.io.IOException {
            r3 = this;
            com.apple.android.music.model.PageModule r0 = new com.apple.android.music.model.PageModule
            r0.<init>()
            com.google.gson.stream.JsonToken r1 = com.google.gson.stream.JsonToken.NULL
            com.google.gson.stream.JsonToken r2 = r4.peek()
            if (r1 != r2) goto L11
            r4.nextNull()
            return r0
        L11:
            r4.beginObject()
        L14:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L6e
            java.lang.String r1 = r4.nextName()
            java.lang.String r2 = "moduleType"
            boolean r2 = r2.equals(r1)
            if (r2 == 0) goto L2e
            java.lang.String r1 = r4.nextString()
            r0.setModuleType(r1)
            goto L14
        L2e:
            java.lang.String r2 = "viewType"
            boolean r2 = r2.equals(r1)
            if (r2 == 0) goto L3e
            java.lang.String r1 = r4.nextString()
            r0.setViewDisplayType(r1)
            goto L14
        L3e:
            java.lang.String r2 = "seeAllUrl"
            boolean r2 = r2.equals(r1)
            if (r2 == 0) goto L4e
            java.lang.String r1 = r4.nextString()
            r0.setRoomUrl(r1)
            goto L14
        L4e:
            java.lang.String r2 = "children"
            boolean r2 = r2.equals(r1)
            if (r2 == 0) goto L5a
            r3.readChildrenArray(r4, r0, r5)
            goto L14
        L5a:
            java.lang.String r2 = "isHidden"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L6a
            boolean r1 = r4.nextBoolean()
            r0.setHiddenOnSocialProfile(r1)
            goto L14
        L6a:
            r4.skipValue()
            goto L14
        L6e:
            r4.endObject()
            return r0
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.TypeAdapter
    public com.apple.android.music.model.ProfilePageData read(com.google.gson.stream.JsonReader r5) throws java.io.IOException {
            r4 = this;
            com.apple.android.music.model.ProfilePageData r0 = new com.apple.android.music.model.ProfilePageData
            com.apple.android.music.model.PageModule r1 = new com.apple.android.music.model.PageModule
            r1.<init>()
            F.a r2 = new F.a
            r2.<init>()
            F.a r3 = new F.a
            r3.<init>()
            r0.<init>(r1, r2, r3)
            java.util.ArrayList r1 = Hd.a.d(r5)
        L18:
            boolean r2 = r5.hasNext()
            if (r2 == 0) goto L28
            com.apple.android.music.model.PageModule r2 = r4.readProfilePageDataSection(r5, r0)
            if (r2 == 0) goto L18
            r1.add(r2)
            goto L18
        L28:
            r5.endArray()
            com.apple.android.music.model.PageModule r4 = r0.pageModule
            r4.setChildren(r1)
            return r0
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ com.apple.android.music.model.ProfilePageData read(com.google.gson.stream.JsonReader r1) throws java.io.IOException {
            r0 = this;
            com.apple.android.music.model.ProfilePageData r0 = r0.read(r1)
            return r0
    }

    /* JADX INFO: renamed from: write, reason: avoid collision after fix types in other method */
    public void write2(com.google.gson.stream.JsonWriter r1, com.apple.android.music.model.ProfilePageData r2) throws java.io.IOException {
            r0 = this;
            return
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ void write(com.google.gson.stream.JsonWriter r1, com.apple.android.music.model.ProfilePageData r2) throws java.io.IOException {
            r0 = this;
            com.apple.android.music.model.ProfilePageData r2 = (com.apple.android.music.model.ProfilePageData) r2
            r0.write2(r1, r2)
            return
    }
}
