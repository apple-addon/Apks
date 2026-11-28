package p420U1;

import bi.C10083v;
import de.AbstractC18125f;
import java.util.ArrayList;
import kotlin.Unit;
import p294O0.InterfaceC4280i;
import p295O1.InterfaceC4289c;
import p757m1.InterfaceC20550v0;
import p803oi.InterfaceC21233l;
import p808p1.C21390G0;

/* JADX INFO: renamed from: U1.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6569n extends AbstractC6565j {

    /* JADX INFO: renamed from: e */
    public b f22088e;

    /* JADX INFO: renamed from: f */
    public int f22089f;

    /* JADX INFO: renamed from: g */
    public final ArrayList<C6562g> f22090g;

    /* JADX INFO: renamed from: U1.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC18125f implements InterfaceC20550v0 {

        /* JADX INFO: renamed from: b */
        public final C6562g f22091b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC21233l<C6561f, Unit> f22092c;

        /* JADX WARN: Multi-variable type inference failed */
        public a(C6562g c6562g, InterfaceC21233l<? super C6561f, Unit> interfaceC21233l) {
            super(C21390G0.f69483a);
            this.f22091b = c6562g;
            this.f22092c = interfaceC21233l;
        }

        public final boolean equals(Object obj) {
            a aVar = obj instanceof a ? (a) obj : null;
            return this.f22092c == (aVar != null ? aVar.f22092c : null);
        }

        public final int hashCode() {
            return this.f22092c.hashCode();
        }

        @Override // p757m1.InterfaceC20550v0
        /* JADX INFO: renamed from: q */
        public final Object mo3057q(InterfaceC4289c interfaceC4289c, Object obj) {
            return new C6568m(this.f22091b, this.f22092c);
        }
    }

    /* JADX INFO: renamed from: U1.n$b */
    /* JADX INFO: compiled from: MusicApp */
    public final class b {
        public b() {
        }
    }

    public C6569n() {
        super(null);
        this.f22089f = 0;
        this.f22090g = new ArrayList<>();
    }

    /* JADX INFO: renamed from: k */
    public static InterfaceC4280i m8869k(InterfaceC4280i interfaceC4280i, C6562g c6562g, InterfaceC21233l interfaceC21233l) {
        return interfaceC4280i.mo6436d1(new a(c6562g, interfaceC21233l));
    }

    /* JADX INFO: renamed from: l */
    public final C6562g m8870l() {
        ArrayList<C6562g> arrayList = this.f22090g;
        int i10 = this.f22089f;
        this.f22089f = i10 + 1;
        C6562g c6562g = (C6562g) C10083v.m14449e0(i10, arrayList);
        if (c6562g != null) {
            return c6562g;
        }
        C6562g c6562g2 = new C6562g(Integer.valueOf(this.f22089f));
        arrayList.add(c6562g2);
        return c6562g2;
    }

    /* JADX INFO: renamed from: m */
    public final b m8871m() {
        b bVar = this.f22088e;
        if (bVar != null) {
            return bVar;
        }
        b bVar2 = new b();
        this.f22088e = bVar2;
        return bVar2;
    }

    /* JADX INFO: renamed from: n */
    public final void m8872n() {
        this.f22074a.f26950e.clear();
        this.f22077d = this.f22076c;
        this.f22075b = 0;
        this.f22089f = 0;
    }
}
