package com.apple.android.music.mediaapi.models.internals;

import com.apple.android.music.model.AudioCapability;
import gk.B;
import gk.C5006d;
import gk.k;
import gk.m;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p044bk.c;
import p088dk.d;
import p088dk.e;
import p088dk.h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0015\u001a\u00020\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/AudioTraitsSerializer;", "Lbk/c;", "", "<init>", "()V", "", "audioTrait", "Lcom/apple/android/music/model/AudioCapability;", "audioTraitFromCatalogAudioTrait", "(Ljava/lang/String;)Lcom/apple/android/music/model/AudioCapability;", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;I)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Ljava/lang/Integer;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AudioTraitsSerializer implements c<Integer> {
    public static final AudioTraitsSerializer INSTANCE = new AudioTraitsSerializer();
    private static final e descriptor = h.a("AudioTraits", d.f.f56957a);

    private AudioTraitsSerializer() {
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final AudioCapability audioTraitFromCatalogAudioTrait(String audioTrait) {
        String lowerCase = audioTrait.toLowerCase(Locale.ROOT);
        l.f(lowerCase, "toLowerCase(...)");
        switch (lowerCase.hashCode()) {
            case -2011652860:
                if (lowerCase.equals("spatial")) {
                    return AudioCapability.Spatial;
                }
                break;
            case -1919475908:
                if (lowerCase.equals("lossless")) {
                    return AudioCapability.Lossless;
                }
                break;
            case -1743413483:
                if (lowerCase.equals("hi-res-lossless")) {
                    return AudioCapability.HiResLossless;
                }
                break;
            case -1604098754:
                if (lowerCase.equals("surround")) {
                    return AudioCapability.Surround;
                }
                break;
            case 93145598:
                if (lowerCase.equals("atmos")) {
                    return AudioCapability.DolbyAtmos;
                }
                break;
            case 1452092399:
                if (lowerCase.equals("lossy-stereo")) {
                    return AudioCapability.StereoLossy;
                }
                break;
        }
        return AudioCapability.Undefined;
    }

    @Override // p044bk.j, p044bk.b
    public e getDescriptor() {
        return descriptor;
    }

    @Override // p044bk.j
    public /* bridge */ /* synthetic */ void serialize(ek.d dVar, Object obj) {
        serialize(dVar, ((Number) obj).intValue());
    }

    @Override // p044bk.b
    public Integer deserialize(ek.c decoder) {
        int iH;
        l.g(decoder, "decoder");
        k kVar = decoder instanceof k ? (k) decoder : null;
        if (kVar == null) {
            return Integer.valueOf(AudioCapability.Undefined.getValue());
        }
        Object objA = kVar.A();
        if (objA instanceof C5006d) {
            iH = AudioCapability.Undefined.getValue();
            for (gk.l lVar : (Iterable) objA) {
                if (lVar instanceof B) {
                    iH |= INSTANCE.audioTraitFromCatalogAudioTrait(((B) lVar).d()).getValue();
                }
            }
        } else {
            iH = objA instanceof B ? m.h((B) objA) : AudioCapability.Undefined.getValue();
        }
        return Integer.valueOf(iH);
    }

    public void serialize(ek.d encoder, int value) {
        l.g(encoder, "encoder");
        encoder.x0(value);
    }
}
