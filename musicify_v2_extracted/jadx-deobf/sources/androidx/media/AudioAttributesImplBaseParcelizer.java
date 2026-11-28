package androidx.media;

import p946x5.AbstractC24911b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(AbstractC24911b abstractC24911b) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.f32074a = abstractC24911b.m31090j(audioAttributesImplBase.f32074a, 1);
        audioAttributesImplBase.f32075b = abstractC24911b.m31090j(audioAttributesImplBase.f32075b, 2);
        audioAttributesImplBase.f32076c = abstractC24911b.m31090j(audioAttributesImplBase.f32076c, 3);
        audioAttributesImplBase.f32077d = abstractC24911b.m31090j(audioAttributesImplBase.f32077d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, AbstractC24911b abstractC24911b) {
        abstractC24911b.getClass();
        abstractC24911b.m31099s(audioAttributesImplBase.f32074a, 1);
        abstractC24911b.m31099s(audioAttributesImplBase.f32075b, 2);
        abstractC24911b.m31099s(audioAttributesImplBase.f32076c, 3);
        abstractC24911b.m31099s(audioAttributesImplBase.f32077d, 4);
    }
}
