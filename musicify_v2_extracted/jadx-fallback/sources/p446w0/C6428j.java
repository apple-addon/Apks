package p446w0;

/* JADX INFO: renamed from: w0.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6428j implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> f79267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H0.h f79268b;

    public C6428j(p308oi.p r1, H0.h r2) {
            r0 = this;
            r0.<init>()
            r0.f79267a = r1
            r0.f79268b = r2
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r4, java.lang.Integer r5) {
            r3 = this;
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            r0 = r5 & 3
            r1 = 2
            r2 = 1
            if (r0 == r1) goto L10
            r0 = r2
            goto L11
        L10:
            r0 = 0
        L11:
            r5 = r5 & r2
            boolean r5 = r4.s(r5, r0)
            if (r5 == 0) goto L30
            float r5 = p446w0.C6442l.f79334a
            w0.i r5 = new w0.i
            H0.h r0 = r3.f79268b
            oi.p<z0.n, java.lang.Integer, kotlin.Unit> r3 = r3.f79267a
            r5.<init>(r3, r0)
            r3 = -459506658(0xffffffffe49c7c1e, float:-2.3093085E22)
            H0.h r3 = H0.i.c(r3, r2, r5, r4)
            r5 = 438(0x1b6, float:6.14E-43)
            p446w0.C6442l.b(r3, r4, r5)
            goto L33
        L30:
            r4.I()
        L33:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
