package androidx.media;

import android.media.AudioAttributes;
import android.os.Parcelable;
import p946x5.AbstractC24911b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(AbstractC24911b abstractC24911b) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        Parcelable parcelableMo31091k = audioAttributesImplApi21.f32072a;
        if (abstractC24911b.mo31088h(1)) {
            parcelableMo31091k = abstractC24911b.mo31091k();
        }
        audioAttributesImplApi21.f32072a = (AudioAttributes) parcelableMo31091k;
        audioAttributesImplApi21.f32073b = abstractC24911b.m31090j(audioAttributesImplApi21.f32073b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, AbstractC24911b abstractC24911b) {
        abstractC24911b.getClass();
        AudioAttributes audioAttributes = audioAttributesImplApi21.f32072a;
        abstractC24911b.mo31094n(1);
        abstractC24911b.mo31100t(audioAttributes);
        abstractC24911b.m31099s(audioAttributesImplApi21.f32073b, 2);
    }
}
