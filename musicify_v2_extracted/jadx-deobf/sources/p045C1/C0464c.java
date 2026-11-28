package p045C1;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.style.LeadingMarginSpan;
import kotlin.jvm.internal.C19981l;
import p002A1.C0016C;
import p002A1.C0019F;

/* JADX INFO: renamed from: C1.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0464c implements LeadingMarginSpan {
    @Override // android.text.style.LeadingMarginSpan
    public final void drawLeadingMargin(Canvas canvas, Paint paint, int i10, int i11, int i12, int i13, int i14, CharSequence charSequence, int i15, int i16, boolean z10, Layout layout) {
        int lineForOffset;
        if (layout == null || paint == null || (lineForOffset = layout.getLineForOffset(i15)) != layout.getLineCount() - 1) {
            return;
        }
        ThreadLocal<C0016C> threadLocal = C0019F.f96a;
        if (layout.getEllipsisCount(lineForOffset) > 0) {
            float fM825b = C0465d.m825b(layout, lineForOffset, paint) + C0465d.m824a(layout, lineForOffset, paint);
            if (fM825b == 0.0f) {
                return;
            }
            C19981l.m26522d(canvas);
            canvas.translate(fM825b, 0.0f);
        }
    }

    @Override // android.text.style.LeadingMarginSpan
    public final int getLeadingMargin(boolean z10) {
        return 0;
    }
}
