package p077d9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f56667b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f56668c;

    public /* synthetic */ a(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f56666a = r2
            r0.f56668c = r3
            r0.f56667b = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r1 = this;
            int r0 = r1.f56666a
            switch(r0) {
                case 0: goto Lf;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r1.f56668c
            m2.g$c r0 = (m2.g.c) r0
            int r1 = r1.f56667b
            r0.b(r1)
            return
        Lf:
            java.lang.Object r0 = r1.f56668c
            d9.d r0 = (p077d9.d) r0
            androidx.recyclerview.widget.RecyclerView r0 = r0.f56676v
            int r1 = r1.f56667b
            r0.q0(r1)
            return
    }
}
