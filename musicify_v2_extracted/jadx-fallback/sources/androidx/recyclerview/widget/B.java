package androidx.recyclerview.widget;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.recyclerview.widget.RecyclerView f33045a;

    public B(androidx.recyclerview.widget.RecyclerView r1) {
            r0 = this;
            r0.<init>()
            r0.f33045a = r1
            return
    }

    public final void a(int r2) {
            r1 = this;
            androidx.recyclerview.widget.RecyclerView r1 = r1.f33045a
            android.view.View r0 = r1.getChildAt(r2)
            if (r0 == 0) goto Le
            r1.r(r0)
            r0.clearAnimation()
        Le:
            r1.removeViewAt(r2)
            return
    }
}
