package p083df;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ android.view.View f56869a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f56870b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.bottomsheet.BottomSheetBehavior f56871c;

    public a(com.google.android.material.bottomsheet.BottomSheetBehavior r1, android.view.View r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.f56871c = r1
            r0.f56869a = r2
            r0.f56870b = r3
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r3 = this;
            com.google.android.material.bottomsheet.BottomSheetBehavior r0 = r3.f56871c
            android.view.View r1 = r3.f56869a
            int r3 = r3.f56870b
            r2 = 0
            r0.P(r1, r3, r2)
            return
    }
}
