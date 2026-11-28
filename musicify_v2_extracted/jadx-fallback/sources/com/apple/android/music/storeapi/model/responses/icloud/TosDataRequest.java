package com.apple.android.music.storeapi.model.responses.icloud;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001f\u001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003B/\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0002\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00122\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0018\u0010\u0019R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u0012\u0004\b\u001b\u0010\u0003R\u001e\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\t\u0010\u001c\u0012\u0004\b\u001d\u0010\u0003¨\u0006 "}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/TosDataRequest;", "Ljava/io/Serializable;", "<init>", "()V", "", "seen0", "", "country", "", "under13", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/Boolean;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$StoreApi_musicRelease", "(Lcom/apple/android/music/storeapi/model/responses/icloud/TosDataRequest;Lek/b;Ldk/e;)V", "write$Self", "setCountry", "(Ljava/lang/String;)V", "setUnder13", "(Z)V", "Ljava/lang/String;", "getCountry$annotations", "Ljava/lang/Boolean;", "getUnder13$annotations", "Companion", "$serializer", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class TosDataRequest implements java.io.Serializable {
    public static final com.apple.android.music.storeapi.model.responses.icloud.TosDataRequest.Companion Companion = null;
    private java.lang.String country;
    private java.lang.Boolean under13;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/TosDataRequest$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/storeapi/model/responses/icloud/TosDataRequest;", "serializer", "()Lbk/c;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.storeapi.model.responses.icloud.TosDataRequest> serializer() {
                r0 = this;
                com.apple.android.music.storeapi.model.responses.icloud.TosDataRequest$$serializer r0 = com.apple.android.music.storeapi.model.responses.icloud.TosDataRequest$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.storeapi.model.responses.icloud.TosDataRequest$Companion r0 = new com.apple.android.music.storeapi.model.responses.icloud.TosDataRequest$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.storeapi.model.responses.icloud.TosDataRequest.Companion = r0
            return
    }

    public TosDataRequest() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ TosDataRequest(int r2, java.lang.String r3, java.lang.Boolean r4, fk.k0 r5) {
            r1 = this;
            r1.<init>()
            r5 = r2 & 1
            r0 = 0
            if (r5 != 0) goto Lb
            r1.country = r0
            goto Ld
        Lb:
            r1.country = r3
        Ld:
            r2 = r2 & 2
            if (r2 != 0) goto L14
            r1.under13 = r0
            return
        L14:
            r1.under13 = r4
            return
    }

    private static /* synthetic */ void getCountry$annotations() {
            return
    }

    private static /* synthetic */ void getUnder13$annotations() {
            return
    }

    public static final /* synthetic */ void write$Self$StoreApi_musicRelease(com.apple.android.music.storeapi.model.responses.icloud.TosDataRequest r3, ek.b r4, p088dk.e r5) {
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L7
            goto Lb
        L7:
            java.lang.String r0 = r3.country
            if (r0 == 0) goto L13
        Lb:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.country
            r2 = 0
            r4.Z(r5, r2, r0, r1)
        L13:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L1a
            goto L1e
        L1a:
            java.lang.Boolean r0 = r3.under13
            if (r0 == 0) goto L26
        L1e:
            fk.h r0 = fk.C4965h.f58317a
            java.lang.Boolean r3 = r3.under13
            r1 = 1
            r4.Z(r5, r1, r0, r3)
        L26:
            return
    }

    public final void setCountry(java.lang.String r1) {
            r0 = this;
            r0.country = r1
            return
    }

    public final void setUnder13(boolean r1) {
            r0 = this;
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.under13 = r1
            return
    }
}
