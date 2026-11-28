package com.apple.android.music.storeapi.model.responses.icloud;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0013\b\u0007\u0018\u0000 -2\u00020\u0001:\u0002.-B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006B_\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\t\u0012\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000b\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0002\u0010\u0016J'\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u0004\u0018\u00010\t¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\r¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b$\u0010!J\u0015\u0010%\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u000b¢\u0006\u0004\b%\u0010&J\u0015\u0010'\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000b¢\u0006\u0004\b'\u0010&J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010(R\u0018\u0010\n\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\n\u0010)R\u001e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\f\u0010*R\u0016\u0010\u000e\u001a\u00020\r8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010+R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010)R\u001e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010*R\u0016\u0010\u0013\u001a\u00020\u00128\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010,¨\u0006/"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamily;", "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudBaseResponse;", "<init>", "()V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "", "seen0", "", "etag", "", "members", "", "organizer", "familyId", "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;", "familyMembers", "", "isMemberOfFamily", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/util/List;JLjava/lang/String;Ljava/util/List;ZLfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$StoreApi_musicRelease", "(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamily;Lek/b;Ldk/e;)V", "write$Self", "getFamilyId", "()Ljava/lang/String;", "getOrganizer", "()J", "getEtag", "getMembers", "()Ljava/util/List;", "getFamilyMembers", "()Z", "Ljava/lang/String;", "Ljava/util/List;", "J", "Z", "Companion", "$serializer", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class ICloudFamily extends com.apple.android.music.storeapi.model.responses.icloud.ICloudBaseResponse {
    private static final p044bk.c<java.lang.Object>[] $childSerializers = null;
    public static final com.apple.android.music.storeapi.model.responses.icloud.ICloudFamily.Companion Companion = null;

    @com.google.gson.annotations.SerializedName("etag")
    private java.lang.String etag;

    @com.google.gson.annotations.SerializedName("familyId")
    private java.lang.String familyId;

    @com.google.gson.annotations.SerializedName("familyMembers")
    private java.util.List<com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember> familyMembers;

    @com.google.gson.annotations.SerializedName("isMemberOfFamily")
    private boolean isMemberOfFamily;

    @com.google.gson.annotations.SerializedName("members")
    private java.util.List<java.lang.String> members;

    @com.google.gson.annotations.SerializedName("organizer")
    private long organizer;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamily$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamily;", "serializer", "()Lbk/c;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final p044bk.c<com.apple.android.music.storeapi.model.responses.icloud.ICloudFamily> serializer() {
                r0 = this;
                com.apple.android.music.storeapi.model.responses.icloud.ICloudFamily$$serializer r0 = com.apple.android.music.storeapi.model.responses.icloud.ICloudFamily$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.storeapi.model.responses.icloud.ICloudFamily$Companion r0 = new com.apple.android.music.storeapi.model.responses.icloud.ICloudFamily$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.storeapi.model.responses.icloud.ICloudFamily.Companion = r0
            fk.e r0 = new fk.e
            fk.o0 r2 = fk.o0.f58340a
            r0.<init>(r2)
            fk.e r2 = new fk.e
            com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember$$serializer r3 = com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember$$serializer.INSTANCE
            r2.<init>(r3)
            r3 = 6
            bk.c[] r3 = new p044bk.c[r3]
            r4 = 0
            r3[r4] = r1
            r4 = 1
            r3[r4] = r0
            r0 = 2
            r3[r0] = r1
            r0 = 3
            r3[r0] = r1
            r0 = 4
            r3[r0] = r2
            r0 = 5
            r3[r0] = r1
            com.apple.android.music.storeapi.model.responses.icloud.ICloudFamily.$childSerializers = r3
            return
    }

    public ICloudFamily() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ ICloudFamily(int r2, java.lang.String r3, java.util.List r4, long r5, java.lang.String r7, java.util.List r8, boolean r9, fk.k0 r10) {
            r1 = this;
            r1.<init>()
            r10 = r2 & 1
            r0 = 0
            if (r10 != 0) goto Lb
            r1.etag = r0
            goto Ld
        Lb:
            r1.etag = r3
        Ld:
            r3 = r2 & 2
            if (r3 != 0) goto L14
            r1.members = r0
            goto L16
        L14:
            r1.members = r4
        L16:
            r3 = r2 & 4
            if (r3 != 0) goto L1f
            r3 = 0
            r1.organizer = r3
            goto L21
        L1f:
            r1.organizer = r5
        L21:
            r3 = r2 & 8
            if (r3 != 0) goto L28
            r1.familyId = r0
            goto L2a
        L28:
            r1.familyId = r7
        L2a:
            r3 = r2 & 16
            if (r3 != 0) goto L31
            r1.familyMembers = r0
            goto L33
        L31:
            r1.familyMembers = r8
        L33:
            r2 = r2 & 32
            if (r2 != 0) goto L3b
            r2 = 0
            r1.isMemberOfFamily = r2
            return
        L3b:
            r1.isMemberOfFamily = r9
            return
    }

    public ICloudFamily(android.os.Parcel r3) {
            r2 = this;
            java.lang.String r0 = "parcel"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.<init>()
            java.lang.String r0 = r3.readString()
            r2.etag = r0
            java.util.ArrayList r0 = r3.createStringArrayList()
            r2.members = r0
            long r0 = r3.readLong()
            r2.organizer = r0
            java.lang.String r0 = r3.readString()
            r2.familyId = r0
            byte r0 = r3.readByte()
            if (r0 == 0) goto L28
            r0 = 1
            goto L29
        L28:
            r0 = 0
        L29:
            r2.isMemberOfFamily = r0
            int r0 = r3.readInt()
            r2.setStatus(r0)
            java.lang.String r3 = r3.readString()
            r2.setStatusMessage(r3)
            return
    }

    public static final /* synthetic */ p044bk.c[] access$get$childSerializers$cp() {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.storeapi.model.responses.icloud.ICloudFamily.$childSerializers
            return r0
    }

    public static final /* synthetic */ void write$Self$StoreApi_musicRelease(com.apple.android.music.storeapi.model.responses.icloud.ICloudFamily r5, ek.b r6, p088dk.e r7) {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.storeapi.model.responses.icloud.ICloudFamily.$childSerializers
            boolean r1 = r6.u0(r7)
            if (r1 == 0) goto L9
            goto Ld
        L9:
            java.lang.String r1 = r5.etag
            if (r1 == 0) goto L15
        Ld:
            fk.o0 r1 = fk.o0.f58340a
            java.lang.String r2 = r5.etag
            r3 = 0
            r6.Z(r7, r3, r1, r2)
        L15:
            boolean r1 = r6.u0(r7)
            if (r1 == 0) goto L1c
            goto L20
        L1c:
            java.util.List<java.lang.String> r1 = r5.members
            if (r1 == 0) goto L28
        L20:
            r1 = 1
            r2 = r0[r1]
            java.util.List<java.lang.String> r3 = r5.members
            r6.Z(r7, r1, r2, r3)
        L28:
            boolean r1 = r6.u0(r7)
            if (r1 == 0) goto L2f
            goto L37
        L2f:
            long r1 = r5.organizer
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 == 0) goto L3d
        L37:
            long r1 = r5.organizer
            r3 = 2
            r6.S(r7, r3, r1)
        L3d:
            boolean r1 = r6.u0(r7)
            if (r1 == 0) goto L44
            goto L48
        L44:
            java.lang.String r1 = r5.familyId
            if (r1 == 0) goto L50
        L48:
            fk.o0 r1 = fk.o0.f58340a
            java.lang.String r2 = r5.familyId
            r3 = 3
            r6.Z(r7, r3, r1, r2)
        L50:
            boolean r1 = r6.u0(r7)
            if (r1 == 0) goto L57
            goto L5b
        L57:
            java.util.List<com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember> r1 = r5.familyMembers
            if (r1 == 0) goto L63
        L5b:
            r1 = 4
            r0 = r0[r1]
            java.util.List<com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember> r2 = r5.familyMembers
            r6.Z(r7, r1, r0, r2)
        L63:
            boolean r0 = r6.u0(r7)
            if (r0 == 0) goto L6a
            goto L6e
        L6a:
            boolean r0 = r5.isMemberOfFamily
            if (r0 == 0) goto L74
        L6e:
            boolean r5 = r5.isMemberOfFamily
            r0 = 5
            r6.y(r7, r0, r5)
        L74:
            return
    }

    public final java.lang.String getEtag() {
            r0 = this;
            java.lang.String r0 = r0.etag
            return r0
    }

    public final java.lang.String getFamilyId() {
            r0 = this;
            java.lang.String r0 = r0.familyId
            return r0
    }

    public final java.util.List<com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember> getFamilyMembers() {
            r0 = this;
            java.util.List<com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember> r0 = r0.familyMembers
            return r0
    }

    public final java.util.List<java.lang.String> getMembers() {
            r0 = this;
            java.util.List<java.lang.String> r0 = r0.members
            return r0
    }

    public final long getOrganizer() {
            r2 = this;
            long r0 = r2.organizer
            return r0
    }

    public final boolean isMemberOfFamily() {
            r0 = this;
            boolean r0 = r0.isMemberOfFamily
            return r0
    }
}
