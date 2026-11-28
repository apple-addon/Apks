package com.apple.android.music.mediaapi.models.internals;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0015\u001a\u00020\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/AudioTraitsSerializer;", "Lbk/c;", "", "<init>", "()V", "", "audioTrait", "Lcom/apple/android/music/model/AudioCapability;", "audioTraitFromCatalogAudioTrait", "(Ljava/lang/String;)Lcom/apple/android/music/model/AudioCapability;", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;I)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Ljava/lang/Integer;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AudioTraitsSerializer implements p044bk.c<java.lang.Integer> {
    public static final com.apple.android.music.mediaapi.models.internals.AudioTraitsSerializer INSTANCE = null;
    private static final p088dk.e descriptor = null;

    static {
            com.apple.android.music.mediaapi.models.internals.AudioTraitsSerializer r0 = new com.apple.android.music.mediaapi.models.internals.AudioTraitsSerializer
            r0.<init>()
            com.apple.android.music.mediaapi.models.internals.AudioTraitsSerializer.INSTANCE = r0
            java.lang.String r0 = "AudioTraits"
            dk.d$f r1 = dk.d.f.f56957a
            fk.g0 r0 = p088dk.h.a(r0, r1)
            com.apple.android.music.mediaapi.models.internals.AudioTraitsSerializer.descriptor = r0
            return
    }

    private AudioTraitsSerializer() {
            r0 = this;
            r0.<init>()
            return
    }

    private final com.apple.android.music.model.AudioCapability audioTraitFromCatalogAudioTrait(java.lang.String r1) {
            r0 = this;
            java.util.Locale r0 = java.util.Locale.ROOT
            java.lang.String r0 = r1.toLowerCase(r0)
            java.lang.String r1 = "toLowerCase(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            int r1 = r0.hashCode()
            switch(r1) {
                case -2011652860: goto L4f;
                case -1919475908: goto L43;
                case -1743413483: goto L37;
                case -1604098754: goto L2b;
                case 93145598: goto L1f;
                case 1452092399: goto L13;
                default: goto L12;
            }
        L12:
            goto L57
        L13:
            java.lang.String r1 = "lossy-stereo"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L1c
            goto L57
        L1c:
            com.apple.android.music.model.AudioCapability r0 = com.apple.android.music.model.AudioCapability.StereoLossy
            return r0
        L1f:
            java.lang.String r1 = "atmos"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L28
            goto L57
        L28:
            com.apple.android.music.model.AudioCapability r0 = com.apple.android.music.model.AudioCapability.DolbyAtmos
            return r0
        L2b:
            java.lang.String r1 = "surround"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L34
            goto L57
        L34:
            com.apple.android.music.model.AudioCapability r0 = com.apple.android.music.model.AudioCapability.Surround
            return r0
        L37:
            java.lang.String r1 = "hi-res-lossless"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L40
            goto L57
        L40:
            com.apple.android.music.model.AudioCapability r0 = com.apple.android.music.model.AudioCapability.HiResLossless
            return r0
        L43:
            java.lang.String r1 = "lossless"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L4c
            goto L57
        L4c:
            com.apple.android.music.model.AudioCapability r0 = com.apple.android.music.model.AudioCapability.Lossless
            return r0
        L4f:
            java.lang.String r1 = "spatial"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L5a
        L57:
            com.apple.android.music.model.AudioCapability r0 = com.apple.android.music.model.AudioCapability.Undefined
            return r0
        L5a:
            com.apple.android.music.model.AudioCapability r0 = com.apple.android.music.model.AudioCapability.Spatial
            return r0
    }

    @Override // p044bk.b
    public java.lang.Integer deserialize(ek.c r3) {
            r2 = this;
            java.lang.String r2 = "decoder"
            kotlin.jvm.internal.l.g(r3, r2)
            boolean r2 = r3 instanceof gk.k
            if (r2 == 0) goto Lc
            gk.k r3 = (gk.k) r3
            goto Ld
        Lc:
            r3 = 0
        Ld:
            if (r3 != 0) goto L1a
            com.apple.android.music.model.AudioCapability r2 = com.apple.android.music.model.AudioCapability.Undefined
            int r2 = r2.getValue()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            return r2
        L1a:
            gk.l r2 = r3.A()
            boolean r3 = r2 instanceof gk.C5006d
            if (r3 == 0) goto L50
            com.apple.android.music.model.AudioCapability r3 = com.apple.android.music.model.AudioCapability.Undefined
            int r3 = r3.getValue()
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
        L2e:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L61
            java.lang.Object r0 = r2.next()
            gk.l r0 = (gk.l) r0
            boolean r1 = r0 instanceof gk.B
            if (r1 == 0) goto L2e
            com.apple.android.music.mediaapi.models.internals.AudioTraitsSerializer r1 = com.apple.android.music.mediaapi.models.internals.AudioTraitsSerializer.INSTANCE
            gk.B r0 = (gk.B) r0
            java.lang.String r0 = r0.d()
            com.apple.android.music.model.AudioCapability r0 = r1.audioTraitFromCatalogAudioTrait(r0)
            int r0 = r0.getValue()
            r3 = r3 | r0
            goto L2e
        L50:
            boolean r3 = r2 instanceof gk.B
            if (r3 == 0) goto L5b
            gk.B r2 = (gk.B) r2
            int r3 = gk.m.h(r2)
            goto L61
        L5b:
            com.apple.android.music.model.AudioCapability r2 = com.apple.android.music.model.AudioCapability.Undefined
            int r3 = r2.getValue()
        L61:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            return r2
    }

    @Override // p044bk.b
    public /* bridge */ /* synthetic */ java.lang.Object deserialize(ek.c r1) {
            r0 = this;
            java.lang.Integer r0 = r0.deserialize(r1)
            return r0
    }

    @Override // p044bk.j, p044bk.b
    public p088dk.e getDescriptor() {
            r0 = this;
            dk.e r0 = com.apple.android.music.mediaapi.models.internals.AudioTraitsSerializer.descriptor
            return r0
    }

    public void serialize(ek.d r1, int r2) {
            r0 = this;
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r1, r0)
            r1.x0(r2)
            return
    }

    @Override // p044bk.j
    public /* bridge */ /* synthetic */ void serialize(ek.d r1, java.lang.Object r2) {
            r0 = this;
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r0.serialize(r1, r2)
            return
    }
}
