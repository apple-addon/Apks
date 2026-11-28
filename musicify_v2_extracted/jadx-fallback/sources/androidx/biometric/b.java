package androidx.biometric;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    public final boolean equals(java.lang.Object r1) {
            r0 = this;
            boolean r0 = r1 instanceof androidx.biometric.b
            if (r0 == 0) goto Lb
            androidx.biometric.b r1 = (androidx.biometric.b) r1
            r1.getClass()
            r0 = 1
            return r0
        Lb:
            r0 = 0
            return r0
    }

    public final int hashCode() {
            r1 = this;
            r1 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0 = 0
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r0}
            int r1 = java.util.Arrays.hashCode(r1)
            return r1
    }
}
