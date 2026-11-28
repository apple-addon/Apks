package p253m2;

import android.graphics.Typeface;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g.c f65065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Typeface f65066b;

    public /* synthetic */ h(g.c cVar, Typeface typeface) {
        this.f65065a = cVar;
        this.f65066b = typeface;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f65065a.c(this.f65066b);
    }
}
