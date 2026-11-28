package Gf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class o implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5430b;

    public /* synthetic */ o(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f5429a = r2
            r0.f5430b = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r1 = this;
            int r0 = r1.f5429a
            switch(r0) {
                case 0: goto Ld;
                default: goto L5;
            }
        L5:
            java.lang.Object r1 = r1.f5430b
            x1.c r1 = (p467x1.c) r1
            r1.invoke()
            return
        Ld:
            java.lang.Object r1 = r1.f5430b
            Gf.q r1 = (Gf.q) r1
            android.widget.AutoCompleteTextView r0 = r1.f5435h
            boolean r0 = r0.isPopupShowing()
            r1.t(r0)
            r1.f5439m = r0
            return
    }
}
