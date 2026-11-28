package p010a8;

import android.view.View;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f28855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f28856b;

    public c(d dVar, a aVar) {
        this.f28856b = dVar;
        this.f28855a = aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        d dVar = this.f28856b;
        dVar.f28858e.a(this.f28855a, dVar.f28860g);
    }
}
