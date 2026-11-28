package androidx.media;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplApi21Parcelizer {
    public AudioAttributesImplApi21Parcelizer() {
            r0 = this;
            r0.<init>()
            return
    }

    public static androidx.media.AudioAttributesImplApi21 read(p471x5.b r3) {
            androidx.media.AudioAttributesImplApi21 r0 = new androidx.media.AudioAttributesImplApi21
            r0.<init>()
            android.media.AudioAttributes r1 = r0.f31607a
            r2 = 1
            boolean r2 = r3.h(r2)
            if (r2 != 0) goto Lf
            goto L13
        Lf:
            android.os.Parcelable r1 = r3.k()
        L13:
            android.media.AudioAttributes r1 = (android.media.AudioAttributes) r1
            r0.f31607a = r1
            int r1 = r0.f31608b
            r2 = 2
            int r3 = r3.j(r1, r2)
            r0.f31608b = r3
            return r0
    }

    public static void write(androidx.media.AudioAttributesImplApi21 r2, p471x5.b r3) {
            r3.getClass()
            android.media.AudioAttributes r0 = r2.f31607a
            r1 = 1
            r3.n(r1)
            r3.t(r0)
            int r2 = r2.f31608b
            r0 = 2
            r3.s(r2, r0)
            return
    }
}
