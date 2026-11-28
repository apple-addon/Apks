package androidx.media;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplBaseParcelizer {
    public AudioAttributesImplBaseParcelizer() {
            r0 = this;
            r0.<init>()
            return
    }

    public static androidx.media.AudioAttributesImplBase read(p471x5.b r3) {
            androidx.media.AudioAttributesImplBase r0 = new androidx.media.AudioAttributesImplBase
            r0.<init>()
            int r1 = r0.f31609a
            r2 = 1
            int r1 = r3.j(r1, r2)
            r0.f31609a = r1
            int r1 = r0.f31610b
            r2 = 2
            int r1 = r3.j(r1, r2)
            r0.f31610b = r1
            int r1 = r0.f31611c
            r2 = 3
            int r1 = r3.j(r1, r2)
            r0.f31611c = r1
            int r1 = r0.f31612d
            r2 = 4
            int r3 = r3.j(r1, r2)
            r0.f31612d = r3
            return r0
    }

    public static void write(androidx.media.AudioAttributesImplBase r2, p471x5.b r3) {
            r3.getClass()
            int r0 = r2.f31609a
            r1 = 1
            r3.s(r0, r1)
            int r0 = r2.f31610b
            r1 = 2
            r3.s(r0, r1)
            int r0 = r2.f31611c
            r1 = 3
            r3.s(r0, r1)
            int r2 = r2.f31612d
            r0 = 4
            r3.s(r2, r0)
            return
    }
}
