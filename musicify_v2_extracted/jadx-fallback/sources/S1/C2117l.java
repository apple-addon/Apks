package S1;

/* JADX INFO: renamed from: S1.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2117l implements p506z0.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ S1.L f19058a;

    public C2117l(S1.L r1) {
            r0 = this;
            r0.<init>()
            r0.f19058a = r1
            return
    }

    @Override // p506z0.Q
    public final void dispose() {
            r1 = this;
            S1.L r1 = r1.f19058a
            r1.d()
            r0 = 0
            Jc.a.e(r1, r0)
            android.view.WindowManager r0 = r1.f18999M
            r0.removeViewImmediate(r1)
            return
    }
}
