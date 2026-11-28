package androidx.media;

import p471x5.b;
import p471x5.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(b bVar) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        d dVarM = audioAttributesCompat.f31606a;
        if (bVar.h(1)) {
            dVarM = bVar.m();
        }
        audioAttributesCompat.f31606a = (AudioAttributesImpl) dVarM;
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, b bVar) {
        bVar.getClass();
        AudioAttributesImpl audioAttributesImpl = audioAttributesCompat.f31606a;
        bVar.n(1);
        bVar.v(audioAttributesImpl);
    }
}
