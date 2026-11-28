package com.apple.android.music.mediaapi.models.internals;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0002\u001c\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003B+\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0002\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013R0\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\b\u0010\u0015\u0012\u0004\b\u001a\u0010\u0003\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001d"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/Contributors;", "Ljava/io/Serializable;", "<init>", "()V", "", "seen0", "", "", "socialProfiles", "Lfk/k0;", "serializationConstructorMarker", "(I[Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/internals/Contributors;Lek/b;Ldk/e;)V", "write$Self", "[Ljava/lang/String;", "getSocialProfiles", "()[Ljava/lang/String;", "setSocialProfiles", "([Ljava/lang/String;)V", "getSocialProfiles$annotations", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class Contributors implements java.io.Serializable {
    private static final p044bk.c<java.lang.Object>[] $childSerializers = null;
    public static final com.apple.android.music.mediaapi.models.internals.Contributors.Companion Companion = null;
    private java.lang.String[] socialProfiles;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/Contributors$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/internals/Contributors;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.mediaapi.models.internals.Contributors> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.models.internals.Contributors$$serializer r0 = com.apple.android.music.mediaapi.models.internals.Contributors$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.models.internals.Contributors$Companion r0 = new com.apple.android.music.mediaapi.models.internals.Contributors$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.internals.Contributors.Companion = r0
            fk.i0 r0 = new fk.i0
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<java.lang.String> r2 = java.lang.String.class
            vi.d r1 = r1.b(r2)
            fk.o0 r2 = fk.o0.f58340a
            r0.<init>(r1, r2)
            r1 = 1
            bk.c[] r1 = new p044bk.c[r1]
            r2 = 0
            r1[r2] = r0
            com.apple.android.music.mediaapi.models.internals.Contributors.$childSerializers = r1
            return
    }

    public Contributors() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ Contributors(int r1, java.lang.String[] r2, fk.k0 r3) {
            r0 = this;
            r0.<init>()
            r1 = r1 & 1
            if (r1 != 0) goto Lb
            r1 = 0
            r0.socialProfiles = r1
            return
        Lb:
            r0.socialProfiles = r2
            return
    }

    public static final /* synthetic */ p044bk.c[] access$get$childSerializers$cp() {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.models.internals.Contributors.$childSerializers
            return r0
    }

    public static /* synthetic */ void getSocialProfiles$annotations() {
            return
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(com.apple.android.music.mediaapi.models.internals.Contributors r2, ek.b r3, p088dk.e r4) {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.models.internals.Contributors.$childSerializers
            boolean r1 = r3.u0(r4)
            if (r1 == 0) goto L9
            goto Ld
        L9:
            java.lang.String[] r1 = r2.socialProfiles
            if (r1 == 0) goto L15
        Ld:
            r1 = 0
            r0 = r0[r1]
            java.lang.String[] r2 = r2.socialProfiles
            r3.Z(r4, r1, r0, r2)
        L15:
            return
    }

    public final java.lang.String[] getSocialProfiles() {
            r0 = this;
            java.lang.String[] r0 = r0.socialProfiles
            return r0
    }

    public final void setSocialProfiles(java.lang.String[] r1) {
            r0 = this;
            r0.socialProfiles = r1
            return
    }
}
