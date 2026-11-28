package P0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d extends kotlin.jvm.internal.n implements p308oi.r<java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ P0.b f15261a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p291o1.E f15262b;

    public d(P0.b r1, p291o1.E r2) {
            r0 = this;
            r0.f15261a = r1
            r0.f15262b = r2
            r1 = 4
            r0.<init>(r1)
            return
    }

    @Override // p308oi.r
    public final kotlin.Unit invoke(java.lang.Integer r3, java.lang.Integer r4, java.lang.Integer r5, java.lang.Integer r6) {
            r2 = this;
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            P0.b r0 = r2.f15261a
            android.graphics.Rect r1 = r0.f15254f
            r1.set(r3, r4, r5, r6)
            o1.E r2 = r2.f15262b
            int r2 = r2.f66480b
            P0.q r3 = r0.f15249a
            android.graphics.Rect r4 = r0.f15254f
            android.view.autofill.AutofillManager r3 = r3.f15276a
            androidx.compose.ui.platform.a r5 = r0.f15251c
            r3.requestAutofill(r5, r2, r4)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
