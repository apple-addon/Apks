package androidx.media;

import p946x5.AbstractC24911b;
import p946x5.InterfaceC24913d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(AbstractC24911b abstractC24911b) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        InterfaceC24913d interfaceC24913dM31093m = audioAttributesCompat.f32071a;
        if (abstractC24911b.mo31088h(1)) {
            interfaceC24913dM31093m = abstractC24911b.m31093m();
        }
        audioAttributesCompat.f32071a = (AudioAttributesImpl) interfaceC24913dM31093m;
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, AbstractC24911b abstractC24911b) {
        abstractC24911b.getClass();
        AudioAttributesImpl audioAttributesImpl = audioAttributesCompat.f32071a;
        abstractC24911b.mo31094n(1);
        abstractC24911b.m31102v(audioAttributesImpl);
    }
}
