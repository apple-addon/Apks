package com.apple.android.music.model.automotive;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001f\u001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003B/\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0002\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013R*\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0007\u0010\u0015\u0012\u0004\b\u001a\u0010\u0003\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R*\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\b\u0010\u0015\u0012\u0004\b\u001d\u0010\u0003\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019¨\u0006 "}, d2 = {"Lcom/apple/android/music/model/automotive/DeviceLinkResultResponse;", "", "<init>", "()V", "", "seen0", "", "wait", "status", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_DataModel_release", "(Lcom/apple/android/music/model/automotive/DeviceLinkResultResponse;Lek/b;Ldk/e;)V", "write$Self", "Ljava/lang/String;", "getWait", "()Ljava/lang/String;", "setWait", "(Ljava/lang/String;)V", "getWait$annotations", "getStatus", "setStatus", "getStatus$annotations", "Companion", "$serializer", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class DeviceLinkResultResponse {
    public static final com.apple.android.music.model.automotive.DeviceLinkResultResponse.Companion Companion = null;
    private java.lang.String status;
    private java.lang.String wait;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/model/automotive/DeviceLinkResultResponse$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/model/automotive/DeviceLinkResultResponse;", "serializer", "()Lbk/c;", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.model.automotive.DeviceLinkResultResponse> serializer() {
                r0 = this;
                com.apple.android.music.model.automotive.DeviceLinkResultResponse$$serializer r0 = com.apple.android.music.model.automotive.DeviceLinkResultResponse$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.model.automotive.DeviceLinkResultResponse$Companion r0 = new com.apple.android.music.model.automotive.DeviceLinkResultResponse$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.model.automotive.DeviceLinkResultResponse.Companion = r0
            return
    }

    public DeviceLinkResultResponse() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ DeviceLinkResultResponse(int r2, java.lang.String r3, java.lang.String r4, fk.k0 r5) {
            r1 = this;
            r1.<init>()
            r5 = r2 & 1
            r0 = 0
            if (r5 != 0) goto Lb
            r1.wait = r0
            goto Ld
        Lb:
            r1.wait = r3
        Ld:
            r2 = r2 & 2
            if (r2 != 0) goto L14
            r1.status = r0
            return
        L14:
            r1.status = r4
            return
    }

    public static /* synthetic */ void getStatus$annotations() {
            return
    }

    public static /* synthetic */ void getWait$annotations() {
            return
    }

    public static final /* synthetic */ void write$Self$SV_DataModel_release(com.apple.android.music.model.automotive.DeviceLinkResultResponse r3, ek.b r4, p088dk.e r5) {
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L7
            goto Lb
        L7:
            java.lang.String r0 = r3.wait
            if (r0 == 0) goto L13
        Lb:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.wait
            r2 = 0
            r4.Z(r5, r2, r0, r1)
        L13:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L1a
            goto L1e
        L1a:
            java.lang.String r0 = r3.status
            if (r0 == 0) goto L26
        L1e:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r3 = r3.status
            r1 = 1
            r4.Z(r5, r1, r0, r3)
        L26:
            return
    }

    public final java.lang.String getStatus() {
            r0 = this;
            java.lang.String r0 = r0.status
            return r0
    }

    public final java.lang.String getWait() {
            r0 = this;
            java.lang.String r0 = r0.wait
            return r0
    }

    public final void setStatus(java.lang.String r1) {
            r0 = this;
            r0.status = r1
            return
    }

    public final void setWait(java.lang.String r1) {
            r0 = this;
            r0.wait = r1
            return
    }
}
