package androidx.media;

import android.media.AudioAttributes;
import android.os.Parcelable;
import p946x5.AbstractC24911b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplApi26Parcelizer {
    public static AudioAttributesImplApi26 read(AbstractC24911b abstractC24911b) {
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        Parcelable parcelableMo31091k = audioAttributesImplApi26.f32072a;
        if (abstractC24911b.mo31088h(1)) {
            parcelableMo31091k = abstractC24911b.mo31091k();
        }
        audioAttributesImplApi26.f32072a = (AudioAttributes) parcelableMo31091k;
        audioAttributesImplApi26.f32073b = abstractC24911b.m31090j(audioAttributesImplApi26.f32073b, 2);
        return audioAttributesImplApi26;
    }

    public static void write(AudioAttributesImplApi26 audioAttributesImplApi26, AbstractC24911b abstractC24911b) {
        abstractC24911b.getClass();
        AudioAttributes audioAttributes = audioAttributesImplApi26.f32072a;
        abstractC24911b.mo31094n(1);
        abstractC24911b.mo31100t(audioAttributes);
        abstractC24911b.m31099s(audioAttributesImplApi26.f32073b, 2);
    }
}
