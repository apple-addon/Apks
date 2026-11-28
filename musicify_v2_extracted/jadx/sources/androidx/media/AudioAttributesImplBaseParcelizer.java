package androidx.media;

import p471x5.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(b bVar) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.f31609a = bVar.j(audioAttributesImplBase.f31609a, 1);
        audioAttributesImplBase.f31610b = bVar.j(audioAttributesImplBase.f31610b, 2);
        audioAttributesImplBase.f31611c = bVar.j(audioAttributesImplBase.f31611c, 3);
        audioAttributesImplBase.f31612d = bVar.j(audioAttributesImplBase.f31612d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, b bVar) {
        bVar.getClass();
        bVar.s(audioAttributesImplBase.f31609a, 1);
        bVar.s(audioAttributesImplBase.f31610b, 2);
        bVar.s(audioAttributesImplBase.f31611c, 3);
        bVar.s(audioAttributesImplBase.f31612d, 4);
    }
}
