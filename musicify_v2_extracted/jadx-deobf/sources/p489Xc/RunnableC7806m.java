package p489Xc;

import p622ed.C18279l;

/* JADX INFO: renamed from: Xc.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC7806m implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f26670a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C7805l.c.a f26671b;

    public RunnableC7806m(C7805l.c.a aVar, boolean z10) {
        this.f26671b = aVar;
        this.f26670a = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C7805l.c.a aVar = this.f26671b;
        aVar.getClass();
        C18279l.m24288a();
        C7805l.c cVar = C7805l.c.this;
        boolean z10 = cVar.f26665a;
        boolean z11 = this.f26670a;
        cVar.f26665a = z11;
        if (z10 != z11) {
            cVar.f26666b.mo10252a(z11);
        }
    }
}
