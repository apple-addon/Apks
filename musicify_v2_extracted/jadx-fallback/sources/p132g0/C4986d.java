package p132g0;

/* JADX INFO: renamed from: g0.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4986d implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f58411b;

    public /* synthetic */ C4986d(p506z0.InterfaceC7000t0 r1, int r2) {
            r0 = this;
            r0.f58410a = r2
            r0.f58411b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r1 = this;
            int r0 = r1.f58410a
            switch(r0) {
                case 0: goto L1b;
                default: goto L5;
            }
        L5:
            z0.t0 r1 = r1.f58411b
            java.lang.Object r1 = r1.getValue()
            m1.A r1 = (p252m1.A) r1
            if (r1 == 0) goto L10
            return r1
        L10:
            java.lang.String r1 = "Required value was null."
            R.d.d(r1)
            ai.h r1 = new ai.h
            r1.<init>()
            throw r1
        L1b:
            z0.t0 r1 = r1.f58411b
            java.lang.Object r1 = r1.getValue()
            m1.A r1 = (p252m1.A) r1
            if (r1 == 0) goto L26
            return r1
        L26:
            java.lang.String r1 = "Required value was null."
            R.d.d(r1)
            ai.h r1 = new ai.h
            r1.<init>()
            throw r1
    }
}
