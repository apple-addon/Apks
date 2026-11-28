package p138g6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d implements p138g6.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p138g6.g f58637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p138g6.h f58638b;

    public d(p138g6.g r1, p138g6.h r2) {
            r0 = this;
            r0.<init>()
            r0.f58637a = r1
            r0.f58638b = r2
            return
    }

    @Override // p138g6.b
    public final void a(int r2) {
            r1 = this;
            g6.g r0 = r1.f58637a
            r0.a(r2)
            g6.h r1 = r1.f58638b
            r1.a(r2)
            return
    }

    @Override // p138g6.b
    public final p138g6.b.C0694b b(g6.b.a r2) {
            r1 = this;
            g6.g r0 = r1.f58637a
            g6.b$b r0 = r0.b(r2)
            if (r0 != 0) goto Lf
            g6.h r1 = r1.f58638b
            g6.b$b r1 = r1.b(r2)
            return r1
        Lf:
            return r0
    }

    @Override // p138g6.b
    public final void c(g6.b.a r3, p138g6.b.C0694b r4) {
            r2 = this;
            java.util.Map<java.lang.String, java.lang.String> r0 = r3.f58632b
            java.util.Map r0 = p276n6.b.b(r0)
            g6.b$a r1 = new g6.b$a
            java.lang.String r3 = r3.f58631a
            r1.<init>(r3, r0)
            android.graphics.Bitmap r3 = r4.f58633a
            java.util.Map<java.lang.String, java.lang.Object> r4 = r4.f58634b
            java.util.Map r4 = p276n6.b.b(r4)
            g6.g r2 = r2.f58637a
            r2.c(r1, r3, r4)
            return
    }
}
