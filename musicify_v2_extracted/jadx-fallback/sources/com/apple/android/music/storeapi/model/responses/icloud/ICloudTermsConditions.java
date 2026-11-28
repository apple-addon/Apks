package com.apple.android.music.storeapi.model.responses.icloud;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u0000 32\u00020\u0001:\u000243BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nBM\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÂ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÂ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÂ\u0003¢\u0006\u0004\b\u0013\u0010\u0011J'\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0011J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJL\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010\u0011J\u0010\u0010#\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010'\u001a\u00020&2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b'\u0010(R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010)R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010)R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010)R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010)\u001a\u0004\b*\u0010\u0011R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010+\u001a\u0004\b,\u0010\u001fR\u0013\u0010.\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\b-\u0010\u0011R\u0013\u00100\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\b/\u0010\u0011R\u0013\u00102\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\b1\u0010\u0011¨\u00065"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudTermsConditions;", "", "", "_content", "_summary", "_title", "type", "", "version", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Lfk/k0;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$StoreApi_musicRelease", "(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudTermsConditions;Lek/b;Ldk/e;)V", "write$Self", "component4", "component5", "()Ljava/lang/Long;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudTermsConditions;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getType", "Ljava/lang/Long;", "getVersion", "getContent", "content", "getSummary", "summary", "getTitle", "title", "Companion", "$serializer", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class ICloudTermsConditions {
    public static final com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditions.Companion Companion = null;

    @com.google.gson.annotations.SerializedName("content")
    private final java.lang.String _content;

    @com.google.gson.annotations.SerializedName("summary")
    private final java.lang.String _summary;

    @com.google.gson.annotations.SerializedName("title")
    private final java.lang.String _title;

    @com.google.gson.annotations.SerializedName("type")
    private final java.lang.String type;

    @com.google.gson.annotations.SerializedName("version")
    private final java.lang.Long version;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudTermsConditions$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudTermsConditions;", "serializer", "()Lbk/c;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditions> serializer() {
                r0 = this;
                com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditions$$serializer r0 = com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditions$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditions$Companion r0 = new com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditions$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditions.Companion = r0
            return
    }

    public ICloudTermsConditions() {
            r8 = this;
            r6 = 31
            r7 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r0 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return
    }

    public /* synthetic */ ICloudTermsConditions(int r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.Long r7, fk.k0 r8) {
            r1 = this;
            r1.<init>()
            r8 = r2 & 1
            r0 = 0
            if (r8 != 0) goto Lb
            r1._content = r0
            goto Ld
        Lb:
            r1._content = r3
        Ld:
            r3 = r2 & 2
            if (r3 != 0) goto L14
            r1._summary = r0
            goto L16
        L14:
            r1._summary = r4
        L16:
            r3 = r2 & 4
            if (r3 != 0) goto L1d
            r1._title = r0
            goto L1f
        L1d:
            r1._title = r5
        L1f:
            r3 = r2 & 8
            if (r3 != 0) goto L26
            r1.type = r0
            goto L28
        L26:
            r1.type = r6
        L28:
            r2 = r2 & 16
            if (r2 != 0) goto L2f
            r1.version = r0
            return
        L2f:
            r1.version = r7
            return
    }

    public ICloudTermsConditions(java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.Long r5) {
            r0 = this;
            r0.<init>()
            r0._content = r1
            r0._summary = r2
            r0._title = r3
            r0.type = r4
            r0.version = r5
            return
    }

    public /* synthetic */ ICloudTermsConditions(java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.Long r6, int r7, kotlin.jvm.internal.C5263g r8) {
            r1 = this;
            r8 = r7 & 1
            r0 = 0
            if (r8 == 0) goto L6
            r2 = r0
        L6:
            r8 = r7 & 2
            if (r8 == 0) goto Lb
            r3 = r0
        Lb:
            r8 = r7 & 4
            if (r8 == 0) goto L10
            r4 = r0
        L10:
            r8 = r7 & 8
            if (r8 == 0) goto L15
            r5 = r0
        L15:
            r7 = r7 & 16
            if (r7 == 0) goto L1a
            r6 = r0
        L1a:
            r1.<init>(r2, r3, r4, r5, r6)
            return
    }

    private final java.lang.String component1() {
            r0 = this;
            java.lang.String r0 = r0._content
            return r0
    }

    private final java.lang.String component2() {
            r0 = this;
            java.lang.String r0 = r0._summary
            return r0
    }

    private final java.lang.String component3() {
            r0 = this;
            java.lang.String r0 = r0._title
            return r0
    }

    public static /* synthetic */ com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditions copy$default(com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditions r0, java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.Long r5, int r6, java.lang.Object r7) {
            r7 = r6 & 1
            if (r7 == 0) goto L6
            java.lang.String r1 = r0._content
        L6:
            r7 = r6 & 2
            if (r7 == 0) goto Lc
            java.lang.String r2 = r0._summary
        Lc:
            r7 = r6 & 4
            if (r7 == 0) goto L12
            java.lang.String r3 = r0._title
        L12:
            r7 = r6 & 8
            if (r7 == 0) goto L18
            java.lang.String r4 = r0.type
        L18:
            r6 = r6 & 16
            if (r6 == 0) goto L1e
            java.lang.Long r5 = r0.version
        L1e:
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r2 = r0
            r3 = r1
            com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditions r0 = r2.copy(r3, r4, r5, r6, r7)
            return r0
    }

    public static final /* synthetic */ void write$Self$StoreApi_musicRelease(com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditions r3, ek.b r4, p088dk.e r5) {
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L7
            goto Lb
        L7:
            java.lang.String r0 = r3._content
            if (r0 == 0) goto L13
        Lb:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3._content
            r2 = 0
            r4.Z(r5, r2, r0, r1)
        L13:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L1a
            goto L1e
        L1a:
            java.lang.String r0 = r3._summary
            if (r0 == 0) goto L26
        L1e:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3._summary
            r2 = 1
            r4.Z(r5, r2, r0, r1)
        L26:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L2d
            goto L31
        L2d:
            java.lang.String r0 = r3._title
            if (r0 == 0) goto L39
        L31:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3._title
            r2 = 2
            r4.Z(r5, r2, r0, r1)
        L39:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L40
            goto L44
        L40:
            java.lang.String r0 = r3.type
            if (r0 == 0) goto L4c
        L44:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.type
            r2 = 3
            r4.Z(r5, r2, r0, r1)
        L4c:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L53
            goto L57
        L53:
            java.lang.Long r0 = r3.version
            if (r0 == 0) goto L5f
        L57:
            fk.S r0 = fk.S.f58280a
            java.lang.Long r3 = r3.version
            r1 = 4
            r4.Z(r5, r1, r0, r3)
        L5f:
            return
    }

    public final java.lang.String component4() {
            r0 = this;
            java.lang.String r0 = r0.type
            return r0
    }

    public final java.lang.Long component5() {
            r0 = this;
            java.lang.Long r0 = r0.version
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditions copy(java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.Long r5) {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditions r0 = new com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditions
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditions
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditions r5 = (com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditions) r5
            java.lang.String r1 = r4._content
            java.lang.String r3 = r5._content
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4._summary
            java.lang.String r3 = r5._summary
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.String r1 = r4._title
            java.lang.String r3 = r5._title
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.lang.String r1 = r4.type
            java.lang.String r3 = r5.type
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            java.lang.Long r4 = r4.version
            java.lang.Long r5 = r5.version
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L43
            return r2
        L43:
            return r0
    }

    public final java.lang.String getContent() {
            r2 = this;
            java.lang.String r2 = r2._content
            if (r2 == 0) goto L16
            r0 = 0
            byte[] r2 = android.util.Base64.decode(r2, r0)
            java.lang.String r0 = "decode(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            java.lang.String r0 = new java.lang.String
            java.nio.charset.Charset r1 = Gj.C1150b.f5517b
            r0.<init>(r2, r1)
            return r0
        L16:
            r2 = 0
            return r2
    }

    public final java.lang.String getSummary() {
            r2 = this;
            java.lang.String r2 = r2._summary
            if (r2 == 0) goto L16
            r0 = 0
            byte[] r2 = android.util.Base64.decode(r2, r0)
            java.lang.String r0 = "decode(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            java.lang.String r0 = new java.lang.String
            java.nio.charset.Charset r1 = Gj.C1150b.f5517b
            r0.<init>(r2, r1)
            return r0
        L16:
            r2 = 0
            return r2
    }

    public final java.lang.String getTitle() {
            r2 = this;
            java.lang.String r2 = r2._title
            if (r2 == 0) goto L16
            r0 = 0
            byte[] r2 = android.util.Base64.decode(r2, r0)
            java.lang.String r0 = "decode(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            java.lang.String r0 = new java.lang.String
            java.nio.charset.Charset r1 = Gj.C1150b.f5517b
            r0.<init>(r2, r1)
            return r0
        L16:
            r2 = 0
            return r2
    }

    public final java.lang.String getType() {
            r0 = this;
            java.lang.String r0 = r0.type
            return r0
    }

    public final java.lang.Long getVersion() {
            r0 = this;
            java.lang.Long r0 = r0.version
            return r0
    }

    public int hashCode() {
            r3 = this;
            java.lang.String r0 = r3._content
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            int r0 = r0 * 31
            java.lang.String r2 = r3._summary
            if (r2 != 0) goto L13
            r2 = r1
            goto L17
        L13:
            int r2 = r2.hashCode()
        L17:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3._title
            if (r2 != 0) goto L20
            r2 = r1
            goto L24
        L20:
            int r2 = r2.hashCode()
        L24:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.type
            if (r2 != 0) goto L2d
            r2 = r1
            goto L31
        L2d:
            int r2 = r2.hashCode()
        L31:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.Long r3 = r3.version
            if (r3 != 0) goto L39
            goto L3d
        L39:
            int r1 = r3.hashCode()
        L3d:
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r7 = this;
            java.lang.String r0 = r7._content
            java.lang.String r1 = r7._summary
            java.lang.String r2 = r7._title
            java.lang.String r3 = r7.type
            java.lang.Long r7 = r7.version
            java.lang.String r4 = "ICloudTermsConditions(_content="
            java.lang.String r5 = ", _summary="
            java.lang.String r6 = ", _title="
            java.lang.StringBuilder r0 = A6.m.b(r4, r0, r5, r1, r6)
            java.lang.String r1 = ", type="
            java.lang.String r4 = ", version="
            G4.A.c(r0, r2, r1, r3, r4)
            r0.append(r7)
            java.lang.String r7 = ")"
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            return r7
    }
}
