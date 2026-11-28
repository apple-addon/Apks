package com.apple.android.music.typeadapter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0015\u001a\u00020\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/apple/android/music/typeadapter/AudioTraitsSerializer;", "Lbk/c;", "", "<init>", "()V", "", "audioTrait", "Lcom/apple/android/music/model/AudioCapability;", "audioTraitFromCatalogAudioTrait", "(Ljava/lang/String;)Lcom/apple/android/music/model/AudioCapability;", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Ljava/lang/Integer;", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;I)V", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AudioTraitsSerializer implements p044bk.c<java.lang.Integer> {
    public static final com.apple.android.music.typeadapter.AudioTraitsSerializer INSTANCE = null;
    private static final p088dk.e descriptor = null;

    static {
            com.apple.android.music.typeadapter.AudioTraitsSerializer r0 = new com.apple.android.music.typeadapter.AudioTraitsSerializer
            r0.<init>()
            com.apple.android.music.typeadapter.AudioTraitsSerializer.INSTANCE = r0
            java.lang.String r0 = "AudioTraits"
            dk.d$f r1 = dk.d.f.f56957a
            fk.g0 r0 = p088dk.h.a(r0, r1)
            com.apple.android.music.typeadapter.AudioTraitsSerializer.descriptor = r0
            return
    }

    private AudioTraitsSerializer() {
            r0 = this;
            r0.<init>()
            return
    }

    private final com.apple.android.music.model.AudioCapability audioTraitFromCatalogAudioTrait(java.lang.String r2) {
            r1 = this;
            java.util.Locale r1 = java.util.Locale.getDefault()
            java.lang.String r0 = "getDefault(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            java.lang.String r1 = r2.toLowerCase(r1)
            java.lang.String r2 = "toLowerCase(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            int r2 = r1.hashCode()
            switch(r2) {
                case -2011652860: goto L56;
                case -1919475908: goto L4a;
                case -1743413483: goto L3e;
                case -1604098754: goto L32;
                case 93145598: goto L26;
                case 1452092399: goto L1a;
                default: goto L19;
            }
        L19:
            goto L5e
        L1a:
            java.lang.String r2 = "lossy-stereo"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L23
            goto L5e
        L23:
            com.apple.android.music.model.AudioCapability r1 = com.apple.android.music.model.AudioCapability.StereoLossy
            return r1
        L26:
            java.lang.String r2 = "atmos"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L2f
            goto L5e
        L2f:
            com.apple.android.music.model.AudioCapability r1 = com.apple.android.music.model.AudioCapability.DolbyAtmos
            return r1
        L32:
            java.lang.String r2 = "surround"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L3b
            goto L5e
        L3b:
            com.apple.android.music.model.AudioCapability r1 = com.apple.android.music.model.AudioCapability.Surround
            return r1
        L3e:
            java.lang.String r2 = "hi-res-lossless"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L47
            goto L5e
        L47:
            com.apple.android.music.model.AudioCapability r1 = com.apple.android.music.model.AudioCapability.HiResLossless
            return r1
        L4a:
            java.lang.String r2 = "lossless"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L53
            goto L5e
        L53:
            com.apple.android.music.model.AudioCapability r1 = com.apple.android.music.model.AudioCapability.Lossless
            return r1
        L56:
            java.lang.String r2 = "spatial"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L61
        L5e:
            com.apple.android.music.model.AudioCapability r1 = com.apple.android.music.model.AudioCapability.Undefined
            return r1
        L61:
            com.apple.android.music.model.AudioCapability r1 = com.apple.android.music.model.AudioCapability.Spatial
            return r1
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
            if (r3 == 0) goto L70
            gk.l r2 = r3.A()
            boolean r3 = r2 instanceof gk.B
            if (r3 == 0) goto L1e
            gk.B r2 = (gk.B) r2
            int r2 = gk.m.h(r2)
            goto L57
        L1e:
            boolean r3 = r2 instanceof gk.C5006d
            if (r3 == 0) goto L5c
            com.apple.android.music.model.AudioCapability r3 = com.apple.android.music.model.AudioCapability.Undefined
            int r3 = r3.getValue()
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
        L2e:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L56
            java.lang.Object r0 = r2.next()
            gk.l r0 = (gk.l) r0
            boolean r1 = r0 instanceof gk.B
            if (r1 == 0) goto L2e
            gk.B r0 = (gk.B) r0
            boolean r1 = r0.f()
            if (r1 == 0) goto L2e
            com.apple.android.music.typeadapter.AudioTraitsSerializer r1 = com.apple.android.music.typeadapter.AudioTraitsSerializer.INSTANCE
            java.lang.String r0 = r0.d()
            com.apple.android.music.model.AudioCapability r0 = r1.audioTraitFromCatalogAudioTrait(r0)
            int r0 = r0.getValue()
            r3 = r3 | r0
            goto L2e
        L56:
            r2 = r3
        L57:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            return r2
        L5c:
            bk.i r3 = new bk.i
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Unexpected JSON element: "
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            r3.<init>(r2)
            throw r3
        L70:
            bk.i r2 = new bk.i
            java.lang.String r3 = "Not JSON Format"
            r2.<init>(r3)
            throw r2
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
            dk.e r0 = com.apple.android.music.typeadapter.AudioTraitsSerializer.descriptor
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
