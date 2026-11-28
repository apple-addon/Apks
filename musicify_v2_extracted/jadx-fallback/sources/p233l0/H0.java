package p233l0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class H0 implements p233l0.InterfaceC5296o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p233l0.H0 f63052a = null;

    static {
            l0.H0 r0 = new l0.H0
            r0.<init>()
            p233l0.H0.f63052a = r0
            return
    }

    @Override // p233l0.InterfaceC5296o
    public final int a(int r1, int r2) {
            r0 = this;
            r0 = 10
            if (r2 != r0) goto L7
            r0 = 32
            return r0
        L7:
            r0 = 13
            if (r2 != r0) goto Lf
            r0 = 65279(0xfeff, float:9.1475E-41)
            return r0
        Lf:
            return r2
    }

    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = "SingleLineCodepointTransformation"
            return r0
    }
}
