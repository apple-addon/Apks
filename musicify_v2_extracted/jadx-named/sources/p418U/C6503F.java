package p418U;

import p356R.C4907d;
import p457W.C7315a0;
import p984z0.C25506A0;

/* JADX INFO: renamed from: U.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6503F {

    /* JADX INFO: renamed from: a */
    public final C25506A0 f21857a;

    /* JADX INFO: renamed from: b */
    public final C25506A0 f21858b;

    /* JADX INFO: renamed from: c */
    public boolean f21859c;

    /* JADX INFO: renamed from: d */
    public Object f21860d;

    /* JADX INFO: renamed from: e */
    public final C7315a0 f21861e;

    public C6503F(int i10, int i11) {
        this.f21857a = new C25506A0(i10);
        this.f21858b = new C25506A0(i11);
        this.f21861e = new C7315a0(i10, 30, 100);
    }

    /* JADX INFO: renamed from: a */
    public final void m8748a(int i10, int i11) {
        if (i10 < 0.0f) {
            C4907d.m7139a("Index should be non-negative (" + i10 + ')');
        }
        this.f21857a.mo31949f(i10);
        this.f21861e.m9776d(i10);
        this.f21858b.mo31949f(i11);
    }
}
