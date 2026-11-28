package U1;

import java.util.ArrayList;
import kotlin.Unit;
import p082de.AbstractC4927f;
import p252m1.InterfaceC5475v0;
import p312p1.G0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n extends j {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b f21811e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f21812f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList<C2424g> f21813g;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC4927f implements InterfaceC5475v0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final C2424g f21814b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final p308oi.l<C2423f, Unit> f21815c;

        /* JADX WARN: Multi-variable type inference failed */
        public a(C2424g c2424g, p308oi.l<? super C2423f, Unit> lVar) {
            super(G0.f67799a);
            this.f21814b = c2424g;
            this.f21815c = lVar;
        }

        public final boolean equals(Object obj) {
            a aVar = obj instanceof a ? (a) obj : null;
            return this.f21815c == (aVar != null ? aVar.f21815c : null);
        }

        public final int hashCode() {
            return this.f21815c.hashCode();
        }

        @Override // p252m1.InterfaceC5475v0
        public final Object q(O1.c cVar, Object obj) {
            return new m(this.f21814b, this.f21815c);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class b {
        public b() {
        }
    }

    public n() {
        super(null);
        this.f21812f = 0;
        this.f21813g = new ArrayList<>();
    }

    public static O0.i k(O0.i iVar, C2424g c2424g, p308oi.l lVar) {
        return iVar.d1(new a(c2424g, lVar));
    }

    public final C2424g l() {
        ArrayList<C2424g> arrayList = this.f21813g;
        int i10 = this.f21812f;
        this.f21812f = i10 + 1;
        C2424g c2424g = (C2424g) p042bi.v.e0(i10, arrayList);
        if (c2424g != null) {
            return c2424g;
        }
        C2424g c2424g2 = new C2424g(Integer.valueOf(this.f21812f));
        arrayList.add(c2424g2);
        return c2424g2;
    }

    public final b m() {
        b bVar = this.f21811e;
        if (bVar != null) {
            return bVar;
        }
        b bVar2 = new b();
        this.f21811e = bVar2;
        return bVar2;
    }

    public final void n() {
        this.f21797a.f26592e.clear();
        this.f21800d = this.f21799c;
        this.f21798b = 0;
        this.f21812f = 0;
    }
}
