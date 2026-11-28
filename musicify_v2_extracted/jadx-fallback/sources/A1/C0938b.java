package A1;

/* JADX INFO: renamed from: A1.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0938b {
    public static /* bridge */ /* synthetic */ android.adservices.measurement.MeasurementManager a(android.content.Context r0) {
            android.adservices.measurement.MeasurementManager r0 = android.adservices.measurement.MeasurementManager.get(r0)
            return r0
    }

    public static /* bridge */ /* synthetic */ void b(android.view.inputmethod.CursorAnchorInfo.Builder r0, float r1, float r2, float r3, float r4) {
            r0.addVisibleLineBounds(r1, r2, r3, r4)
            return
    }

    public static /* bridge */ /* synthetic */ int[] c(android.text.Layout r0, android.graphics.RectF r1, android.text.SegmentFinder r2, A1.C0941e r3) {
            int[] r0 = r0.getRangeForRect(r1, r2, r3)
            return r0
    }
}
