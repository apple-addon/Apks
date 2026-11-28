package p465W7;

import android.util.Pair;
import android.view.View;
import com.google.android.exoplayer2.C16311C;

/* JADX INFO: renamed from: W7.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C7423e {
    /* JADX INFO: renamed from: a */
    public static Pair m9872a(float f10, int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        int mode2 = View.MeasureSpec.getMode(i10);
        int size2 = View.MeasureSpec.getSize(i10);
        if (mode == 1073741824) {
            i10 = View.MeasureSpec.makeMeasureSpec((int) Math.round(((double) size) * ((double) f10)), C16311C.BUFFER_FLAG_ENCRYPTED);
        } else if (mode != Integer.MIN_VALUE || mode2 != Integer.MIN_VALUE) {
            i11 = View.MeasureSpec.makeMeasureSpec((int) Math.round(((double) size2) / ((double) f10)), C16311C.BUFFER_FLAG_ENCRYPTED);
        } else if (f10 < 1.0f) {
            i10 = View.MeasureSpec.makeMeasureSpec((int) Math.round(((double) size) * ((double) f10)), C16311C.BUFFER_FLAG_ENCRYPTED);
            i11 = View.MeasureSpec.makeMeasureSpec(size, C16311C.BUFFER_FLAG_ENCRYPTED);
        } else {
            i11 = View.MeasureSpec.makeMeasureSpec((int) Math.round(((double) size2) / ((double) f10)), C16311C.BUFFER_FLAG_ENCRYPTED);
            i10 = View.MeasureSpec.makeMeasureSpec(size2, C16311C.BUFFER_FLAG_ENCRYPTED);
        }
        return new Pair(Integer.valueOf(i10), Integer.valueOf(i11));
    }
}
