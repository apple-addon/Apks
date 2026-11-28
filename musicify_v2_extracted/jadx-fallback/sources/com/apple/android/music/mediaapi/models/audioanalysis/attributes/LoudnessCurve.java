package com.apple.android.music.mediaapi.models.audioanalysis.attributes;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0002\u001b\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003B+\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0002\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013R*\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, d2 = {"Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/LoudnessCurve;", "Ljava/io/Serializable;", "<init>", "()V", "", "seen0", "", "", "value", "Lfk/k0;", "serializationConstructorMarker", "(I[Ljava/lang/Float;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/LoudnessCurve;Lek/b;Ldk/e;)V", "write$Self", "[Ljava/lang/Float;", "getValue", "()[Ljava/lang/Float;", "setValue", "([Ljava/lang/Float;)V", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class LoudnessCurve implements java.io.Serializable {
    private static final p044bk.c<java.lang.Object>[] $childSerializers = null;
    public static final com.apple.android.music.mediaapi.models.audioanalysis.attributes.LoudnessCurve.Companion Companion = null;
    private java.lang.Float[] value;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/LoudnessCurve$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/LoudnessCurve;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.mediaapi.models.audioanalysis.attributes.LoudnessCurve> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.models.audioanalysis.attributes.LoudnessCurve$$serializer r0 = com.apple.android.music.mediaapi.models.audioanalysis.attributes.LoudnessCurve$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.models.audioanalysis.attributes.LoudnessCurve$Companion r0 = new com.apple.android.music.mediaapi.models.audioanalysis.attributes.LoudnessCurve$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.audioanalysis.attributes.LoudnessCurve.Companion = r0
            fk.i0 r0 = new fk.i0
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<java.lang.Float> r2 = java.lang.Float.class
            vi.d r1 = r1.b(r2)
            fk.B r2 = fk.B.f58260a
            r0.<init>(r1, r2)
            r1 = 1
            bk.c[] r1 = new p044bk.c[r1]
            r2 = 0
            r1[r2] = r0
            com.apple.android.music.mediaapi.models.audioanalysis.attributes.LoudnessCurve.$childSerializers = r1
            return
    }

    public LoudnessCurve() {
            r1 = this;
            r1.<init>()
            r0 = 0
            java.lang.Float[] r0 = new java.lang.Float[r0]
            r1.value = r0
            return
    }

    public /* synthetic */ LoudnessCurve(int r1, java.lang.Float[] r2, fk.k0 r3) {
            r0 = this;
            r0.<init>()
            r1 = r1 & 1
            if (r1 != 0) goto Ld
            r1 = 0
            java.lang.Float[] r1 = new java.lang.Float[r1]
            r0.value = r1
            return
        Ld:
            r0.value = r2
            return
    }

    public static final /* synthetic */ p044bk.c[] access$get$childSerializers$cp() {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.models.audioanalysis.attributes.LoudnessCurve.$childSerializers
            return r0
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(com.apple.android.music.mediaapi.models.audioanalysis.attributes.LoudnessCurve r4, ek.b r5, p088dk.e r6) {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.models.audioanalysis.attributes.LoudnessCurve.$childSerializers
            boolean r1 = r5.u0(r6)
            r2 = 0
            if (r1 == 0) goto La
            goto L14
        La:
            java.lang.Float[] r1 = r4.value
            java.lang.Float[] r3 = new java.lang.Float[r2]
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L1b
        L14:
            r0 = r0[r2]
            java.lang.Float[] r4 = r4.value
            r5.Z(r6, r2, r0, r4)
        L1b:
            return
    }

    public final java.lang.Float[] getValue() {
            r0 = this;
            java.lang.Float[] r0 = r0.value
            return r0
    }

    public final void setValue(java.lang.Float[] r1) {
            r0 = this;
            r0.value = r1
            return
    }
}
