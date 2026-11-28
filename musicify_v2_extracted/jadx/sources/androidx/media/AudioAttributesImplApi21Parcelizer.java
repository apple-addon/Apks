package androidx.media;

import android.media.AudioAttributes;
import android.os.Parcelable;
import p471x5.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(b bVar) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        Parcelable parcelableK = audioAttributesImplApi21.f31607a;
        if (bVar.h(1)) {
            parcelableK = bVar.k();
        }
        audioAttributesImplApi21.f31607a = (AudioAttributes) parcelableK;
        audioAttributesImplApi21.f31608b = bVar.j(audioAttributesImplApi21.f31608b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, b bVar) {
        bVar.getClass();
        AudioAttributes audioAttributes = audioAttributesImplApi21.f31607a;
        bVar.n(1);
        bVar.t(audioAttributes);
        bVar.s(audioAttributesImplApi21.f31608b, 2);
    }
}
