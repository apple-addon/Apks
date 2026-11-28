package C3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class G implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3.F.b f1626a;

    public /* synthetic */ G(C3.F.b r1) {
            r0 = this;
            r0.<init>()
            r0.f1626a = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r1 = this;
            C3.F$b r1 = r1.f1626a
            java.lang.ref.WeakReference<C3.F$a> r0 = r1.f1622a
            java.lang.Object r0 = r0.get()
            C3.F$a r0 = (C3.F.a) r0
            if (r0 == 0) goto L15
            C3.F r1 = r1.f1624c
            int r1 = r1.b()
            r0.a(r1)
        L15:
            return
    }
}
