package androidx.media;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesCompatParcelizer {
    public AudioAttributesCompatParcelizer() {
            r0 = this;
            r0.<init>()
            return
    }

    public static androidx.media.AudioAttributesCompat read(p471x5.b r3) {
            androidx.media.AudioAttributesCompat r0 = new androidx.media.AudioAttributesCompat
            r0.<init>()
            androidx.media.AudioAttributesImpl r1 = r0.f31606a
            r2 = 1
            boolean r2 = r3.h(r2)
            if (r2 != 0) goto Lf
            goto L13
        Lf:
            x5.d r1 = r3.m()
        L13:
            androidx.media.AudioAttributesImpl r1 = (androidx.media.AudioAttributesImpl) r1
            r0.f31606a = r1
            return r0
    }

    public static void write(androidx.media.AudioAttributesCompat r1, p471x5.b r2) {
            r2.getClass()
            androidx.media.AudioAttributesImpl r1 = r1.f31606a
            r0 = 1
            r2.n(r0)
            r2.v(r1)
            return
    }
}
