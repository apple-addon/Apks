package p002A1;

import android.adservices.measurement.MeasurementManager;
import android.text.GraphemeClusterSegmentFinder;
import android.text.TextPaint;

/* JADX INFO: renamed from: A1.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0022c {
    /* JADX INFO: renamed from: d */
    public static /* synthetic */ GraphemeClusterSegmentFinder m79d(CharSequence charSequence, TextPaint textPaint) {
        return new GraphemeClusterSegmentFinder(charSequence, textPaint);
    }

    /* JADX INFO: renamed from: e */
    public static /* bridge */ /* synthetic */ Class m80e() {
        return MeasurementManager.class;
    }
}
