package p875t2;

import android.graphics.Typeface;
import p758m2.C20565g;
import p771n2.C20731e;

/* JADX INFO: renamed from: t2.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC23248a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C20731e.a f77561a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Typeface f77562b;

    public RunnableC23248a(C20731e.a aVar, Typeface typeface) {
        this.f77561a = aVar;
        this.f77562b = typeface;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C20565g.c cVar = this.f77561a.f67335a;
        if (cVar != null) {
            cVar.mo27116c(this.f77562b);
        }
    }
}
