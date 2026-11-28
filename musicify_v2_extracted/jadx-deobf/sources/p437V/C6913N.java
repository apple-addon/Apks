package p437V;

import p356R.C4907d;
import p457W.C7315a0;
import p984z0.C25506A0;

/* JADX INFO: renamed from: V.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6913N {

    /* JADX INFO: renamed from: a */
    public final C25506A0 f23338a;

    /* JADX INFO: renamed from: b */
    public final C25506A0 f23339b;

    /* JADX INFO: renamed from: c */
    public boolean f23340c;

    /* JADX INFO: renamed from: d */
    public Object f23341d;

    /* JADX INFO: renamed from: e */
    public final C7315a0 f23342e;

    public C6913N(int i10, int i11) {
        this.f23338a = new C25506A0(i10);
        this.f23339b = new C25506A0(i11);
        this.f23342e = new C7315a0(i10, 90, 200);
    }

    /* JADX INFO: renamed from: a */
    public final void m9304a(int i10, int i11) {
        if (i10 < 0.0f) {
            C4907d.m7139a("Index should be non-negative");
        }
        this.f23338a.mo31949f(i10);
        this.f23342e.m9776d(i10);
        this.f23339b.mo31949f(i11);
    }
}
