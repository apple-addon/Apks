package androidx.legacy.widget;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@java.lang.Deprecated
public class Space extends android.view.View {
    @java.lang.Deprecated
    public Space(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    @java.lang.Deprecated
    public Space(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r0)
            return
    }

    @java.lang.Deprecated
    public Space(android.content.Context r1, android.util.AttributeSet r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            int r1 = r0.getVisibility()
            if (r1 != 0) goto Ld
            r1 = 4
            r0.setVisibility(r1)
        Ld:
            return
    }

    @Override // android.view.View
    @android.annotation.SuppressLint({"MissingSuperCall"})
    @java.lang.Deprecated
    public final void draw(android.graphics.Canvas r1) {
            r0 = this;
            return
    }

    @Override // android.view.View
    @java.lang.Deprecated
    public final void onMeasure(int r5, int r6) {
            r4 = this;
            int r0 = r4.getSuggestedMinimumWidth()
            int r1 = android.view.View.MeasureSpec.getMode(r5)
            int r5 = android.view.View.MeasureSpec.getSize(r5)
            r2 = 1073741824(0x40000000, float:2.0)
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r1 == r3) goto L17
            if (r1 == r2) goto L15
            goto L1b
        L15:
            r0 = r5
            goto L1b
        L17:
            int r0 = java.lang.Math.min(r0, r5)
        L1b:
            int r5 = r4.getSuggestedMinimumHeight()
            int r1 = android.view.View.MeasureSpec.getMode(r6)
            int r6 = android.view.View.MeasureSpec.getSize(r6)
            if (r1 == r3) goto L2e
            if (r1 == r2) goto L2c
            goto L32
        L2c:
            r5 = r6
            goto L32
        L2e:
            int r5 = java.lang.Math.min(r5, r6)
        L32:
            r4.setMeasuredDimension(r0, r5)
            return
    }
}
