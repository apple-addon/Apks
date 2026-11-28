package com.apple.android.music.typeadapter;

import com.apple.android.music.model.AudioCapability;
import dk.AbstractC18176d;
import dk.C18180h;
import dk.InterfaceC18177e;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p569bk.C10097i;
import p569bk.InterfaceC10091c;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;
import p660gk.AbstractC18803B;
import p660gk.AbstractC18817l;
import p660gk.C18809d;
import p660gk.C18818m;
import p660gk.InterfaceC18816k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0015\u001a\u00020\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m26487d2 = {"Lcom/apple/android/music/typeadapter/AudioTraitsSerializer;", "Lbk/c;", "", "<init>", "()V", "", "audioTrait", "Lcom/apple/android/music/model/AudioCapability;", "audioTraitFromCatalogAudioTrait", "(Ljava/lang/String;)Lcom/apple/android/music/model/AudioCapability;", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Ljava/lang/Integer;", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;I)V", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AudioTraitsSerializer implements InterfaceC10091c<Integer> {
    public static final AudioTraitsSerializer INSTANCE = new AudioTraitsSerializer();
    private static final InterfaceC18177e descriptor = C18180h.m24204a("AudioTraits", AbstractC18176d.f.f58468a);

    private AudioTraitsSerializer() {
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final AudioCapability audioTraitFromCatalogAudioTrait(String audioTrait) {
        Locale locale = Locale.getDefault();
        C19981l.m26524f(locale, "getDefault(...)");
        String lowerCase = audioTrait.toLowerCase(locale);
        C19981l.m26524f(lowerCase, "toLowerCase(...)");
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

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public InterfaceC18177e getDescriptor() {
        return descriptor;
    }

    @Override // p569bk.InterfaceC10098j
    public /* bridge */ /* synthetic */ void serialize(InterfaceC18341d interfaceC18341d, Object obj) {
        serialize(interfaceC18341d, ((Number) obj).intValue());
    }

    @Override // p569bk.InterfaceC10090b
    public Integer deserialize(InterfaceC18340c decoder) {
        int iM25066h;
        C19981l.m26525g(decoder, "decoder");
        InterfaceC18816k interfaceC18816k = decoder instanceof InterfaceC18816k ? (InterfaceC18816k) decoder : null;
        if (interfaceC18816k == null) {
            throw new C10097i("Not JSON Format");
        }
        Object objMo25057A = interfaceC18816k.mo25057A();
        if (objMo25057A instanceof AbstractC18803B) {
            iM25066h = C18818m.m25066h((AbstractC18803B) objMo25057A);
        } else {
            if (!(objMo25057A instanceof C18809d)) {
                throw new C10097i("Unexpected JSON element: " + objMo25057A);
            }
            int value = AudioCapability.Undefined.getValue();
            for (AbstractC18817l abstractC18817l : (Iterable) objMo25057A) {
                if (abstractC18817l instanceof AbstractC18803B) {
                    AbstractC18803B abstractC18803B = (AbstractC18803B) abstractC18817l;
                    if (abstractC18803B.mo25049f()) {
                        value |= INSTANCE.audioTraitFromCatalogAudioTrait(abstractC18803B.mo25048d()).getValue();
                    }
                }
            }
            iM25066h = value;
        }
        return Integer.valueOf(iM25066h);
    }

    public void serialize(InterfaceC18341d encoder, int value) {
        C19981l.m26525g(encoder, "encoder");
        encoder.mo3461x0(value);
    }
}
