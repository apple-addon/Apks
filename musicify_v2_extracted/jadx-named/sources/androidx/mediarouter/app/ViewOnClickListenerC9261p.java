package androidx.mediarouter.app;

import android.view.View;
import p278N4.C3832m;

/* JADX INFO: renamed from: androidx.mediarouter.app.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnClickListenerC9261p implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C3832m.g f32800a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ DialogC9260o.d.c f32801b;

    public ViewOnClickListenerC9261p(DialogC9260o.d.c cVar, C3832m.g gVar) {
        this.f32801b = cVar;
        this.f32800a = gVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        DialogC9260o.d.c cVar = this.f32801b;
        DialogC9260o dialogC9260o = DialogC9260o.this;
        C3832m.g gVar = this.f32800a;
        dialogC9260o.f32769H = gVar;
        gVar.m5909l(true);
        cVar.f32795v.setVisibility(4);
        cVar.f32796w.setVisibility(0);
    }
}
