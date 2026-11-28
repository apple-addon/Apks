package p758m2;

import android.graphics.Typeface;

/* JADX INFO: renamed from: m2.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC20566h implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C20565g.c f66716a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Typeface f66717b;

    public /* synthetic */ RunnableC20566h(C20565g.c cVar, Typeface typeface) {
        this.f66716a = cVar;
        this.f66717b = typeface;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f66716a.mo27116c(this.f66717b);
    }
}
