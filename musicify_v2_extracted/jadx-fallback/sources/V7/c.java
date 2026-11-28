package V7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class c extends androidx.recyclerview.widget.RecyclerView.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.graphics.Paint f23515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f23516b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f23517c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final android.content.Context f23518d;

    public c(float r4, android.content.Context r5) {
            r3 = this;
            r3.<init>()
            android.graphics.Paint r0 = new android.graphics.Paint
            r0.<init>()
            r3.f23515a = r0
            r1 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r0.setColor(r1)
            android.content.res.Resources r0 = r5.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            r1 = 1
            r2 = 1065353216(0x3f800000, float:1.0)
            float r0 = android.util.TypedValue.applyDimension(r1, r2, r0)
            r3.f23516b = r0
            r3.f23517c = r4
            r3.f23518d = r5
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void g(android.graphics.Canvas r10, androidx.recyclerview.widget.RecyclerView r11, androidx.recyclerview.widget.RecyclerView.z r12) {
            r9 = this;
            int r0 = r11.getPaddingStart()
            float r0 = (float) r0
            float r1 = r9.f23517c
            float r3 = r0 + r1
            int r0 = r11.getWidth()
            int r1 = r11.getPaddingEnd()
            int r0 = r0 - r1
            float r0 = (float) r0
            r1 = 0
            float r5 = r0 - r1
            int r12 = r12.b()
            r0 = 0
        L1b:
            if (r0 >= r12) goto L5e
            android.view.View r1 = r11.getChildAt(r0)
            if (r1 == 0) goto L59
            android.view.ViewGroup$LayoutParams r2 = r1.getLayoutParams()
            androidx.recyclerview.widget.RecyclerView$o r2 = (androidx.recyclerview.widget.RecyclerView.o) r2
            int r1 = r1.getBottom()
            int r2 = r2.bottomMargin
            int r1 = r1 + r2
            float r4 = (float) r1
            float r1 = r9.f23516b
            float r6 = r4 + r1
            android.content.Context r1 = r9.f23518d
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2131034134(0x7f050016, float:1.7678777E38)
            boolean r1 = r1.getBoolean(r2)
            android.graphics.Paint r7 = r9.f23515a
            if (r1 == 0) goto L51
            r2 = r5
            r5 = r3
            r3 = r2
            r2 = r10
            r2.drawRect(r3, r4, r5, r6, r7)
            r8 = r5
            r5 = r3
            r3 = r8
            goto L55
        L51:
            r2 = r10
            r2.drawRect(r3, r4, r5, r6, r7)
        L55:
            r2.drawRect(r3, r4, r5, r6, r7)
            goto L5a
        L59:
            r2 = r10
        L5a:
            int r0 = r0 + 1
            r10 = r2
            goto L1b
        L5e:
            return
    }
}
