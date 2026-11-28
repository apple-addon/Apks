package Oj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements Uj.p {
    @Override // Uj.p
    public final Oj.d a() {
            r1 = this;
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            if (r1 == 0) goto L10
            Oj.d r0 = new Oj.d
            android.os.Handler r1 = Oj.f.a(r1)
            r0.<init>(r1)
            return r0
        L10:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "The main looper is not available"
            r1.<init>(r0)
            throw r1
    }
}
