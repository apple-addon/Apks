package p312p1;

/* JADX INFO: renamed from: p1.w0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0011\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lp1/w0;", "Landroid/view/ViewGroup;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "getChildCount", "()I", "ui"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class C5690w0 extends android.view.ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f68047a;

    public C5690w0(android.content.Context r2) {
            r1 = this;
            r1.<init>(r2)
            r2 = 0
            r1.setClipChildren(r2)
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            r0 = 2131363428(0x7f0a0664, float:1.8346665E38)
            r1.setTag(r0, r2)
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(android.graphics.Canvas r6) {
            r5 = this;
            int r0 = super.getChildCount()
            r1 = 0
            r2 = r1
        L6:
            if (r2 >= r0) goto L27
            android.view.View r3 = r5.getChildAt(r2)
            java.lang.String r4 = "null cannot be cast to non-null type androidx.compose.ui.platform.ViewLayer"
            kotlin.jvm.internal.l.e(r3, r4)
            p1.q1 r3 = (p312p1.q1) r3
            boolean r3 = r3.f68019c
            if (r3 == 0) goto L24
            r0 = 1
            r5.f68047a = r0
            super.dispatchDraw(r6)     // Catch: java.lang.Throwable -> L20
            r5.f68047a = r1
            return
        L20:
            r6 = move-exception
            r5.f68047a = r1
            throw r6
        L24:
            int r2 = r2 + 1
            goto L6
        L27:
            return
    }

    @Override // android.view.ViewGroup
    public int getChildCount() {
            r1 = this;
            boolean r0 = r1.f68047a
            if (r0 == 0) goto L9
            int r1 = super.getChildCount()
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
            r0 = this;
            return
    }

    @Override // android.view.View
    public final void onMeasure(int r1, int r2) {
            r0 = this;
            r1 = 0
            r0.setMeasuredDimension(r1, r1)
            return
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
            r0 = this;
            return
    }
}
