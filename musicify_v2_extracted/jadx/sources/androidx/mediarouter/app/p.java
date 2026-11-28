package androidx.mediarouter.app;

import android.view.View;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ N4.m.g f32311a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o.d.c f32312b;

    public p(o.d.c cVar, N4.m.g gVar) {
        this.f32312b = cVar;
        this.f32311a = gVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        o.d.c cVar = this.f32312b;
        o oVar = o.this;
        N4.m.g gVar = this.f32311a;
        oVar.f32282H = gVar;
        gVar.l(true);
        cVar.f32307v.setVisibility(4);
        cVar.w.setVisibility(0);
    }
}
