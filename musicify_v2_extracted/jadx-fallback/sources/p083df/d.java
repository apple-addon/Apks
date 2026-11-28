package p083df;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements p488y2.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.bottomsheet.BottomSheetBehavior f56876b;

    public d(com.google.android.material.bottomsheet.BottomSheetBehavior r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.f56876b = r1
            r0.f56875a = r2
            return
    }

    @Override // p488y2.l
    public final boolean a(android.view.View r1) {
            r0 = this;
            com.google.android.material.bottomsheet.BottomSheetBehavior r1 = r0.f56876b
            int r0 = r0.f56875a
            r1.M(r0)
            r0 = 1
            return r0
    }
}
