package androidx.media;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplApi21 implements androidx.media.AudioAttributesImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public android.media.AudioAttributes f31607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f31608b;

    public AudioAttributesImplApi21() {
            r1 = this;
            r1.<init>()
            r0 = -1
            r1.f31608b = r0
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof androidx.media.AudioAttributesImplApi21
            if (r0 != 0) goto L6
            r1 = 0
            return r1
        L6:
            androidx.media.AudioAttributesImplApi21 r2 = (androidx.media.AudioAttributesImplApi21) r2
            android.media.AudioAttributes r1 = r1.f31607a
            android.media.AudioAttributes r2 = r2.f31607a
            boolean r1 = r1.equals(r2)
            return r1
    }

    public final int hashCode() {
            r0 = this;
            android.media.AudioAttributes r0 = r0.f31607a
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "AudioAttributesCompat: audioattributes="
            r0.<init>(r1)
            android.media.AudioAttributes r2 = r2.f31607a
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
