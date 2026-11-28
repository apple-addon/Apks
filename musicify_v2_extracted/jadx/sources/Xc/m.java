package Xc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f26317a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l.c.a f26318b;

    public m(l.c.a aVar, boolean z10) {
        this.f26318b = aVar;
        this.f26317a = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l.c.a aVar = this.f26318b;
        aVar.getClass();
        p103ed.l.a();
        l.c cVar = l.c.this;
        boolean z10 = cVar.f26312a;
        boolean z11 = this.f26317a;
        cVar.f26312a = z11;
        if (z10 != z11) {
            cVar.f26313b.a(z11);
        }
    }
}
