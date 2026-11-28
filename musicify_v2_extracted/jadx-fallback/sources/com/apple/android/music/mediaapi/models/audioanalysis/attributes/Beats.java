package com.apple.android.music.mediaapi.models.audioanalysis.attributes;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0002\u001d\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003B;\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0002\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013R*\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R*\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017\"\u0004\b\u001b\u0010\u0019¨\u0006\u001e"}, d2 = {"Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Beats;", "Ljava/io/Serializable;", "<init>", "()V", "", "seen0", "", "beatsInMilliseconds", "barsInMilliseconds", "Lfk/k0;", "serializationConstructorMarker", "(I[Ljava/lang/Integer;[Ljava/lang/Integer;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Beats;Lek/b;Ldk/e;)V", "write$Self", "[Ljava/lang/Integer;", "getBeatsInMilliseconds", "()[Ljava/lang/Integer;", "setBeatsInMilliseconds", "([Ljava/lang/Integer;)V", "getBarsInMilliseconds", "setBarsInMilliseconds", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class Beats implements java.io.Serializable {
    private static final p044bk.c<java.lang.Object>[] $childSerializers = null;
    public static final com.apple.android.music.mediaapi.models.audioanalysis.attributes.Beats.Companion Companion = null;
    private java.lang.Integer[] barsInMilliseconds;
    private java.lang.Integer[] beatsInMilliseconds;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Beats$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Beats;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.mediaapi.models.audioanalysis.attributes.Beats> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.models.audioanalysis.attributes.Beats$$serializer r0 = com.apple.android.music.mediaapi.models.audioanalysis.attributes.Beats$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.models.audioanalysis.attributes.Beats$Companion r0 = new com.apple.android.music.mediaapi.models.audioanalysis.attributes.Beats$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.audioanalysis.attributes.Beats.Companion = r0
            fk.i0 r0 = new fk.i0
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<java.lang.Integer> r2 = java.lang.Integer.class
            vi.d r3 = r1.b(r2)
            fk.J r4 = fk.J.f58272a
            r0.<init>(r3, r4)
            fk.i0 r3 = new fk.i0
            vi.d r1 = r1.b(r2)
            r3.<init>(r1, r4)
            r1 = 2
            bk.c[] r1 = new p044bk.c[r1]
            r2 = 0
            r1[r2] = r0
            r0 = 1
            r1[r0] = r3
            com.apple.android.music.mediaapi.models.audioanalysis.attributes.Beats.$childSerializers = r1
            return
    }

    public Beats() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ Beats(int r2, java.lang.Integer[] r3, java.lang.Integer[] r4, fk.k0 r5) {
            r1 = this;
            r1.<init>()
            r5 = r2 & 1
            r0 = 0
            if (r5 != 0) goto Lb
            r1.beatsInMilliseconds = r0
            goto Ld
        Lb:
            r1.beatsInMilliseconds = r3
        Ld:
            r2 = r2 & 2
            if (r2 != 0) goto L14
            r1.barsInMilliseconds = r0
            return
        L14:
            r1.barsInMilliseconds = r4
            return
    }

    public static final /* synthetic */ p044bk.c[] access$get$childSerializers$cp() {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.models.audioanalysis.attributes.Beats.$childSerializers
            return r0
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(com.apple.android.music.mediaapi.models.audioanalysis.attributes.Beats r4, ek.b r5, p088dk.e r6) {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.models.audioanalysis.attributes.Beats.$childSerializers
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L9
            goto Ld
        L9:
            java.lang.Integer[] r1 = r4.beatsInMilliseconds
            if (r1 == 0) goto L15
        Ld:
            r1 = 0
            r2 = r0[r1]
            java.lang.Integer[] r3 = r4.beatsInMilliseconds
            r5.Z(r6, r1, r2, r3)
        L15:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L1c
            goto L20
        L1c:
            java.lang.Integer[] r1 = r4.barsInMilliseconds
            if (r1 == 0) goto L28
        L20:
            r1 = 1
            r0 = r0[r1]
            java.lang.Integer[] r4 = r4.barsInMilliseconds
            r5.Z(r6, r1, r0, r4)
        L28:
            return
    }

    public final java.lang.Integer[] getBarsInMilliseconds() {
            r0 = this;
            java.lang.Integer[] r0 = r0.barsInMilliseconds
            return r0
    }

    public final java.lang.Integer[] getBeatsInMilliseconds() {
            r0 = this;
            java.lang.Integer[] r0 = r0.beatsInMilliseconds
            return r0
    }

    public final void setBarsInMilliseconds(java.lang.Integer[] r1) {
            r0 = this;
            r0.barsInMilliseconds = r1
            return
    }

    public final void setBeatsInMilliseconds(java.lang.Integer[] r1) {
            r0 = this;
            r0.beatsInMilliseconds = r1
            return
    }
}
