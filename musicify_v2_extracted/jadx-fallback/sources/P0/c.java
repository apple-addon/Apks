package P0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends kotlin.jvm.internal.n implements p308oi.r<java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ P0.b f15259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f15260b;

    public c(P0.b r1, int r2) {
            r0 = this;
            r0.f15259a = r1
            r0.f15260b = r2
            r1 = 4
            r0.<init>(r1)
            return
    }

    @Override // p308oi.r
    public final kotlin.Unit invoke(java.lang.Integer r4, java.lang.Integer r5, java.lang.Integer r6, java.lang.Integer r7) {
            r3 = this;
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            P0.b r0 = r3.f15259a
            P0.q r1 = r0.f15249a
            android.graphics.Rect r2 = new android.graphics.Rect
            r2.<init>(r4, r5, r6, r7)
            android.view.autofill.AutofillManager r4 = r1.f15276a
            androidx.compose.ui.platform.a r5 = r0.f15251c
            int r3 = r3.f15260b
            r4.notifyViewEntered(r5, r3, r2)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
