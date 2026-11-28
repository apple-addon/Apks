package bi;

import java.util.ArrayList;
import java.util.Iterator;
import p128Fj.InterfaceC1460i;
import p808p1.C21451h1;

/* JADX INFO: renamed from: bi.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10082u implements InterfaceC1460i {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f36816a;

    /* JADX INFO: renamed from: b */
    public final Iterable f36817b;

    public C10082u(Iterable iterable) {
        this.f36816a = 0;
        this.f36817b = iterable;
    }

    /* JADX INFO: renamed from: c */
    public void m14413c(String str, Object obj) {
        ((ArrayList) this.f36817b).add(new C21451h1(obj, str));
    }

    @Override // p128Fj.InterfaceC1460i
    public final Iterator iterator() {
        switch (this.f36816a) {
            case 0:
                return this.f36817b.iterator();
            default:
                return ((ArrayList) this.f36817b).iterator();
        }
    }

    public C10082u() {
        this.f36816a = 1;
        this.f36817b = new ArrayList();
    }
}
