package androidx.media;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesCompat implements p471x5.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f31605b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.media.AudioAttributesImpl f31606a;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            r1 = 5
            r2 = 1
            r0.put(r1, r2)
            r1 = 6
            r3 = 2
            r0.put(r1, r3)
            r1 = 7
            r0.put(r1, r3)
            r1 = 8
            r0.put(r1, r2)
            r1 = 9
            r0.put(r1, r2)
            r1 = 10
            r0.put(r1, r2)
            return
    }

    public AudioAttributesCompat() {
            r0 = this;
            r0.<init>()
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof androidx.media.AudioAttributesCompat
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.media.AudioAttributesCompat r3 = (androidx.media.AudioAttributesCompat) r3
            androidx.media.AudioAttributesImpl r2 = r2.f31606a
            if (r2 != 0) goto L13
            androidx.media.AudioAttributesImpl r2 = r3.f31606a
            if (r2 != 0) goto L12
            r2 = 1
            return r2
        L12:
            return r1
        L13:
            androidx.media.AudioAttributesImpl r3 = r3.f31606a
            boolean r2 = r2.equals(r3)
            return r2
    }

    public final int hashCode() {
            r0 = this;
            androidx.media.AudioAttributesImpl r0 = r0.f31606a
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r0 = this;
            androidx.media.AudioAttributesImpl r0 = r0.f31606a
            java.lang.String r0 = r0.toString()
            return r0
    }
}
