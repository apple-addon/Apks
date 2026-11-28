package p077d9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements android.view.View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Z6.d.b f56671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p077d9.d f56672b;

    public c(p077d9.d r1, Z6.d.b r2) {
            r0 = this;
            r0.<init>()
            r0.f56672b = r1
            r0.f56671a = r2
            return
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(android.view.View r1, android.view.MotionEvent r2) {
            r0 = this;
            int r1 = r2.getActionMasked()
            if (r1 != 0) goto Lf
            d9.d r1 = r0.f56672b
            d9.h r1 = r1.f56674t
            Z6.d$b r0 = r0.f56671a
            r1.L0(r0)
        Lf:
            r0 = 0
            return r0
    }
}
