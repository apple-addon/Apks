package p433v5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i extends p433v5.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f77310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.util.ArrayList f77311b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f77312c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.util.ArrayList f77313d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p433v5.h f77314e;

    public i(p433v5.h r1, java.lang.Object r2, java.util.ArrayList r3, java.lang.Object r4, java.util.ArrayList r5) {
            r0 = this;
            r0.<init>()
            r0.f77314e = r1
            r0.f77310a = r2
            r0.f77311b = r3
            r0.f77312c = r4
            r0.f77313d = r5
            return
    }

    @Override // v5.p.d
    public final void e(p433v5.p r1) {
            r0 = this;
            r1.y(r0)
            return
    }

    @Override // p433v5.s, v5.p.d
    public final void f(p433v5.p r4) {
            r3 = this;
            r4 = 0
            v5.h r0 = r3.f77314e
            java.lang.Object r1 = r3.f77310a
            if (r1 == 0) goto Lc
            java.util.ArrayList r2 = r3.f77311b
            r0.s(r1, r2, r4)
        Lc:
            java.lang.Object r1 = r3.f77312c
            if (r1 == 0) goto L15
            java.util.ArrayList r3 = r3.f77313d
            r0.s(r1, r3, r4)
        L15:
            return
    }
}
