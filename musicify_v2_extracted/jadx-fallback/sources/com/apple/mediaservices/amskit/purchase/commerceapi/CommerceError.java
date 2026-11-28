package com.apple.mediaservices.amskit.purchase.commerceapi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u0000 /2\u00020\u0001:\u00020/BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nBM\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\t\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0019J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0019J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0019JL\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b!\u0010\u0019J\u0010\u0010\"\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b&\u0010'R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010(\u001a\u0004\b)\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010*\u001a\u0004\b+\u0010\u001bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010(\u001a\u0004\b,\u0010\u0019R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010(\u001a\u0004\b-\u0010\u0019R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010(\u001a\u0004\b.\u0010\u0019¨\u00061"}, d2 = {"Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceError;", "", "", "id", "", "status", "code", "title", "detail", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$AMSKit_fullRelease", "(Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceError;Lek/b;Ldk/e;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Integer;", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceError;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "Ljava/lang/Integer;", "getStatus", "getCode", "getTitle", "getDetail", "Companion", "$serializer", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class CommerceError {
    public static final com.apple.mediaservices.amskit.purchase.commerceapi.CommerceError.Companion Companion = null;
    private final java.lang.String code;
    private final java.lang.String detail;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final java.lang.String f51808id;
    private final java.lang.Integer status;
    private final java.lang.String title;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceError$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceError;", "serializer", "()Lbk/c;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.mediaservices.amskit.purchase.commerceapi.CommerceError> serializer() {
                r0 = this;
                com.apple.mediaservices.amskit.purchase.commerceapi.CommerceError$$serializer r0 = com.apple.mediaservices.amskit.purchase.commerceapi.CommerceError$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.mediaservices.amskit.purchase.commerceapi.CommerceError$Companion r0 = new com.apple.mediaservices.amskit.purchase.commerceapi.CommerceError$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amskit.purchase.commerceapi.CommerceError.Companion = r0
            return
    }

    public CommerceError() {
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

    public /* synthetic */ CommerceError(int r2, java.lang.String r3, java.lang.Integer r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, fk.k0 r8) {
            r1 = this;
            r1.<init>()
            r8 = r2 & 1
            r0 = 0
            if (r8 != 0) goto Lb
            r1.f51808id = r0
            goto Ld
        Lb:
            r1.f51808id = r3
        Ld:
            r3 = r2 & 2
            if (r3 != 0) goto L14
            r1.status = r0
            goto L16
        L14:
            r1.status = r4
        L16:
            r3 = r2 & 4
            if (r3 != 0) goto L1d
            r1.code = r0
            goto L1f
        L1d:
            r1.code = r5
        L1f:
            r3 = r2 & 8
            if (r3 != 0) goto L26
            r1.title = r0
            goto L28
        L26:
            r1.title = r6
        L28:
            r2 = r2 & 16
            if (r2 != 0) goto L2f
            r1.detail = r0
            return
        L2f:
            r1.detail = r7
            return
    }

    public CommerceError(java.lang.String r1, java.lang.Integer r2, java.lang.String r3, java.lang.String r4, java.lang.String r5) {
            r0 = this;
            r0.<init>()
            r0.f51808id = r1
            r0.status = r2
            r0.code = r3
            r0.title = r4
            r0.detail = r5
            return
    }

    public /* synthetic */ CommerceError(java.lang.String r2, java.lang.Integer r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, int r7, kotlin.jvm.internal.C5263g r8) {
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

    public static /* synthetic */ com.apple.mediaservices.amskit.purchase.commerceapi.CommerceError copy$default(com.apple.mediaservices.amskit.purchase.commerceapi.CommerceError r0, java.lang.String r1, java.lang.Integer r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, int r6, java.lang.Object r7) {
            r7 = r6 & 1
            if (r7 == 0) goto L6
            java.lang.String r1 = r0.f51808id
        L6:
            r7 = r6 & 2
            if (r7 == 0) goto Lc
            java.lang.Integer r2 = r0.status
        Lc:
            r7 = r6 & 4
            if (r7 == 0) goto L12
            java.lang.String r3 = r0.code
        L12:
            r7 = r6 & 8
            if (r7 == 0) goto L18
            java.lang.String r4 = r0.title
        L18:
            r6 = r6 & 16
            if (r6 == 0) goto L1e
            java.lang.String r5 = r0.detail
        L1e:
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r2 = r0
            r3 = r1
            com.apple.mediaservices.amskit.purchase.commerceapi.CommerceError r0 = r2.copy(r3, r4, r5, r6, r7)
            return r0
    }

    public static final /* synthetic */ void write$Self$AMSKit_fullRelease(com.apple.mediaservices.amskit.purchase.commerceapi.CommerceError r3, ek.b r4, p088dk.e r5) {
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L7
            goto Lb
        L7:
            java.lang.String r0 = r3.f51808id
            if (r0 == 0) goto L13
        Lb:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.f51808id
            r2 = 0
            r4.Z(r5, r2, r0, r1)
        L13:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L1a
            goto L1e
        L1a:
            java.lang.Integer r0 = r3.status
            if (r0 == 0) goto L26
        L1e:
            fk.J r0 = fk.J.f58272a
            java.lang.Integer r1 = r3.status
            r2 = 1
            r4.Z(r5, r2, r0, r1)
        L26:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L2d
            goto L31
        L2d:
            java.lang.String r0 = r3.code
            if (r0 == 0) goto L39
        L31:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.code
            r2 = 2
            r4.Z(r5, r2, r0, r1)
        L39:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L40
            goto L44
        L40:
            java.lang.String r0 = r3.title
            if (r0 == 0) goto L4c
        L44:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.title
            r2 = 3
            r4.Z(r5, r2, r0, r1)
        L4c:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L53
            goto L57
        L53:
            java.lang.String r0 = r3.detail
            if (r0 == 0) goto L5f
        L57:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r3 = r3.detail
            r1 = 4
            r4.Z(r5, r1, r0, r3)
        L5f:
            return
    }

    public final java.lang.String component1() {
            r0 = this;
            java.lang.String r0 = r0.f51808id
            return r0
    }

    public final java.lang.Integer component2() {
            r0 = this;
            java.lang.Integer r0 = r0.status
            return r0
    }

    public final java.lang.String component3() {
            r0 = this;
            java.lang.String r0 = r0.code
            return r0
    }

    public final java.lang.String component4() {
            r0 = this;
            java.lang.String r0 = r0.title
            return r0
    }

    public final java.lang.String component5() {
            r0 = this;
            java.lang.String r0 = r0.detail
            return r0
    }

    public final com.apple.mediaservices.amskit.purchase.commerceapi.CommerceError copy(java.lang.String r1, java.lang.Integer r2, java.lang.String r3, java.lang.String r4, java.lang.String r5) {
            r0 = this;
            com.apple.mediaservices.amskit.purchase.commerceapi.CommerceError r0 = new com.apple.mediaservices.amskit.purchase.commerceapi.CommerceError
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.mediaservices.amskit.purchase.commerceapi.CommerceError
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.mediaservices.amskit.purchase.commerceapi.CommerceError r5 = (com.apple.mediaservices.amskit.purchase.commerceapi.CommerceError) r5
            java.lang.String r1 = r4.f51808id
            java.lang.String r3 = r5.f51808id
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.Integer r1 = r4.status
            java.lang.Integer r3 = r5.status
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.String r1 = r4.code
            java.lang.String r3 = r5.code
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.lang.String r1 = r4.title
            java.lang.String r3 = r5.title
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            java.lang.String r4 = r4.detail
            java.lang.String r5 = r5.detail
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L43
            return r2
        L43:
            return r0
    }

    public final java.lang.String getCode() {
            r0 = this;
            java.lang.String r0 = r0.code
            return r0
    }

    public final java.lang.String getDetail() {
            r0 = this;
            java.lang.String r0 = r0.detail
            return r0
    }

    public final java.lang.String getId() {
            r0 = this;
            java.lang.String r0 = r0.f51808id
            return r0
    }

    public final java.lang.Integer getStatus() {
            r0 = this;
            java.lang.Integer r0 = r0.status
            return r0
    }

    public final java.lang.String getTitle() {
            r0 = this;
            java.lang.String r0 = r0.title
            return r0
    }

    public int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.f51808id
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            int r0 = r0 * 31
            java.lang.Integer r2 = r3.status
            if (r2 != 0) goto L13
            r2 = r1
            goto L17
        L13:
            int r2 = r2.hashCode()
        L17:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.code
            if (r2 != 0) goto L20
            r2 = r1
            goto L24
        L20:
            int r2 = r2.hashCode()
        L24:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.title
            if (r2 != 0) goto L2d
            r2 = r1
            goto L31
        L2d:
            int r2 = r2.hashCode()
        L31:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r3 = r3.detail
            if (r3 != 0) goto L39
            goto L3d
        L39:
            int r1 = r3.hashCode()
        L3d:
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "CommerceError(id="
            r0.<init>(r1)
            java.lang.String r1 = r2.f51808id
            r0.append(r1)
            java.lang.String r1 = ", status="
            r0.append(r1)
            java.lang.Integer r1 = r2.status
            r0.append(r1)
            java.lang.String r1 = ", code="
            r0.append(r1)
            java.lang.String r1 = r2.code
            r0.append(r1)
            java.lang.String r1 = ", title="
            r0.append(r1)
            java.lang.String r1 = r2.title
            r0.append(r1)
            java.lang.String r1 = ", detail="
            r0.append(r1)
            java.lang.String r2 = r2.detail
            r1 = 41
            java.lang.String r2 = H.C1151a.f(r0, r2, r1)
            return r2
    }
}
