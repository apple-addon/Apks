package androidx.mediarouter.app;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ N4.m.g f32311a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.mediarouter.app.o.d.c f32312b;

    public p(androidx.mediarouter.app.o.d.c r1, N4.m.g r2) {
            r0 = this;
            r0.<init>()
            r0.f32312b = r1
            r0.f32311a = r2
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r2) {
            r1 = this;
            androidx.mediarouter.app.o$d$c r2 = r1.f32312b
            androidx.mediarouter.app.o$d r0 = r2.f32309y
            androidx.mediarouter.app.o r0 = r0.f32302j
            N4.m$g r1 = r1.f32311a
            r0.f32282H = r1
            r0 = 1
            r1.l(r0)
            android.widget.ImageView r1 = r2.f32307v
            r0 = 4
            r1.setVisibility(r0)
            android.widget.ProgressBar r1 = r2.w
            r2 = 0
            r1.setVisibility(r2)
            return
    }
}
