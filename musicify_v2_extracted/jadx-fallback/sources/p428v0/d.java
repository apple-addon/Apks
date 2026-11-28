package p428v0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lv0/d;", "Landroid/view/ViewGroup;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "material-ripple"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class d extends android.view.ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f77104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.ArrayList f77105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.ArrayList f77106c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p104ee.h f77107d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f77108e;

    public d(android.content.Context r4) {
            r3 = this;
            r3.<init>(r4)
            r0 = 5
            r3.f77104a = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r3.f77105b = r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r3.f77106c = r1
            ee.h r2 = new ee.h
            r2.<init>()
            r3.f77107d = r2
            r2 = 0
            r3.setClipChildren(r2)
            v0.f r2 = new v0.f
            r2.<init>(r4)
            r3.addView(r2)
            r0.add(r2)
            r1.add(r2)
            r4 = 1
            r3.f77108e = r4
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            r0 = 2131363428(0x7f0a0664, float:1.8346665E38)
            r3.setTag(r0, r4)
            return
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
