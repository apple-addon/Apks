package hk;

import fk.AbstractC4957b;
import gk.AbstractC5005c;
import gk.EnumC5003a;
import p082de.AbstractC4927f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class V extends AbstractC4927f implements gk.p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C5033o f59316b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AbstractC5005c f59317c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a0 f59318d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final gk.p[] f59319e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ik.c f59320f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final gk.i f59321g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f59322h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f59323j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f59324k;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f59325a;

        static {
            int[] iArr = new int[a0.values().length];
            try {
                iArr[a0.LIST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a0.MAP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a0.POLY_OBJ.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f59325a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V(C5033o composer, AbstractC5005c json, a0 a0Var, gk.p[] pVarArr) {
        super(16);
        kotlin.jvm.internal.l.g(composer, "composer");
        kotlin.jvm.internal.l.g(json, "json");
        this.f59316b = composer;
        this.f59317c = json;
        this.f59318d = a0Var;
        this.f59319e = pVarArr;
        this.f59320f = json.f58901b;
        this.f59321g = json.f58900a;
        int iOrdinal = a0Var.ordinal();
        if (pVarArr != null) {
            gk.p pVar = pVarArr[iOrdinal];
            if (pVar == null && pVar == this) {
                return;
            }
            pVarArr[iOrdinal] = this;
        }
    }

    @Override // p082de.AbstractC4927f, ek.d
    public final void D0(String value) {
        kotlin.jvm.internal.l.g(value, "value");
        this.f59316b.j(value);
    }

    @Override // gk.p
    public final void E(gk.l element) {
        kotlin.jvm.internal.l.g(element, "element");
        if (this.f59323j == null || (element instanceof gk.y)) {
            P(gk.n.f58932a, element);
        } else {
            S.d(element, this.f59324k);
            throw null;
        }
    }

    @Override // p082de.AbstractC4927f, ek.d
    public final void G(p088dk.e enumDescriptor, int i10) {
        kotlin.jvm.internal.l.g(enumDescriptor, "enumDescriptor");
        D0(enumDescriptor.e(i10));
    }

    @Override // p082de.AbstractC4927f, ek.d
    public final ek.d H(p088dk.e descriptor) {
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        boolean zA = W.a(descriptor);
        a0 a0Var = this.f59318d;
        AbstractC5005c abstractC5005c = this.f59317c;
        C5033o c5034p = this.f59316b;
        if (zA) {
            if (!(c5034p instanceof C5035q)) {
                c5034p = new C5035q(c5034p.f59365a, this.f59322h);
            }
            return new V(c5034p, abstractC5005c, a0Var, null);
        }
        if (descriptor.isInline() && descriptor.equals(gk.m.f58931a)) {
            if (!(c5034p instanceof C5034p)) {
                c5034p = new C5034p(c5034p.f59365a, this.f59322h);
            }
            return new V(c5034p, abstractC5005c, a0Var, null);
        }
        if (this.f59323j != null) {
            this.f59324k = descriptor.h();
        }
        return this;
    }

    @Override // p082de.AbstractC4927f
    public final void M0(p088dk.e descriptor, int i10) {
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        int i11 = a.f59325a[this.f59318d.ordinal()];
        boolean z10 = true;
        C5033o c5033o = this.f59316b;
        if (i11 == 1) {
            if (!c5033o.f59366b) {
                c5033o.e(',');
            }
            c5033o.b();
            return;
        }
        if (i11 == 2) {
            if (c5033o.f59366b) {
                this.f59322h = true;
                c5033o.b();
                return;
            }
            if (i10 % 2 == 0) {
                c5033o.e(',');
                c5033o.b();
            } else {
                c5033o.e(':');
                c5033o.k();
                z10 = false;
            }
            this.f59322h = z10;
            return;
        }
        if (i11 == 3) {
            if (i10 == 0) {
                this.f59322h = true;
            }
            if (i10 == 1) {
                c5033o.e(',');
                c5033o.k();
                this.f59322h = false;
                return;
            }
            return;
        }
        if (!c5033o.f59366b) {
            c5033o.e(',');
        }
        c5033o.b();
        AbstractC5005c json = this.f59317c;
        kotlin.jvm.internal.l.g(json, "json");
        B.d(descriptor, json);
        D0(descriptor.e(i10));
        c5033o.e(':');
        c5033o.k();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003f  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // ek.d
    public final <T> void P(p044bk.j<? super T> serializer, T t9) {
        String strC;
        kotlin.jvm.internal.l.g(serializer, "serializer");
        AbstractC5005c abstractC5005c = this.f59317c;
        gk.i iVar = abstractC5005c.f58900a;
        boolean z10 = serializer instanceof AbstractC4957b;
        if (!z10) {
            int i10 = S.a.f59301a[iVar.f58930j.ordinal()];
            if (i10 != 1 && i10 != 2) {
                if (i10 != 3) {
                    throw new p020ai.n();
                }
                p088dk.i kind = serializer.getDescriptor().getKind();
                strC = (kotlin.jvm.internal.l.c(kind, dk.j.a.f56976a) || kotlin.jvm.internal.l.c(kind, dk.j.d.f56979a)) ? S.c(serializer.getDescriptor(), abstractC5005c) : null;
            }
        } else if (iVar.f58930j != EnumC5003a.NONE) {
        }
        if (z10) {
            AbstractC4957b abstractC4957b = (AbstractC4957b) serializer;
            if (t9 == 0) {
                throw new IllegalArgumentException(("Value for serializer " + abstractC4957b.getDescriptor() + " should always be non-null. Please report issue to the kotlinx.serialization tracker.").toString());
            }
            p044bk.j<? super T> jVarE = D0.n.e(abstractC4957b, this, t9);
            if (strC != null) {
                S.a(serializer, jVarE, strC);
                S.b(jVarE.getDescriptor().getKind());
            }
            serializer = jVarE;
        }
        if (strC != null) {
            String strH = serializer.getDescriptor().h();
            this.f59323j = strC;
            this.f59324k = strH;
        }
        serializer.serialize(this, t9);
    }

    @Override // p082de.AbstractC4927f, ek.d
    public final void T(long j10) {
        if (this.f59322h) {
            D0(String.valueOf(j10));
        } else {
            this.f59316b.g(j10);
        }
    }

    @Override // p082de.AbstractC4927f, ek.b
    public final <T> void Z(p088dk.e descriptor, int i10, p044bk.j<? super T> serializer, T t9) {
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        kotlin.jvm.internal.l.g(serializer, "serializer");
        if (t9 != null || this.f59321g.f58925e) {
            super.Z(descriptor, i10, serializer, t9);
        }
    }

    @Override // ek.c, ek.a, ek.d
    public final AbstractC4927f a() {
        return this.f59320f;
    }

    @Override // p082de.AbstractC4927f, ek.d
    public final void b0() {
        this.f59316b.h("null");
    }

    @Override // p082de.AbstractC4927f, ek.a, ek.b
    public final void c(p088dk.e descriptor) {
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        a0 a0Var = this.f59318d;
        if (a0Var.end != 0) {
            C5033o c5033o = this.f59316b;
            c5033o.l();
            c5033o.c();
            c5033o.e(a0Var.end);
        }
    }

    @Override // p082de.AbstractC4927f, ek.d
    /* JADX INFO: renamed from: e */
    public final ek.b mo562e(p088dk.e descriptor) {
        gk.p pVar;
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        AbstractC5005c abstractC5005c = this.f59317c;
        a0 a0VarB = b0.b(descriptor, abstractC5005c);
        char c10 = a0VarB.begin;
        C5033o c5033o = this.f59316b;
        if (c10 != 0) {
            c5033o.e(c10);
            c5033o.a();
        }
        String str = this.f59323j;
        if (str != null) {
            String strH = this.f59324k;
            if (strH == null) {
                strH = descriptor.h();
            }
            c5033o.b();
            D0(str);
            c5033o.e(':');
            c5033o.k();
            D0(strH);
            this.f59323j = null;
            this.f59324k = null;
        }
        if (this.f59318d == a0VarB) {
            return this;
        }
        gk.p[] pVarArr = this.f59319e;
        return (pVarArr == null || (pVar = pVarArr[a0VarB.ordinal()]) == null) ? new V(c5033o, abstractC5005c, a0VarB, pVarArr) : pVar;
    }

    @Override // p082de.AbstractC4927f, ek.d
    public final void f0(short s10) {
        if (this.f59322h) {
            D0(String.valueOf((int) s10));
        } else {
            this.f59316b.i(s10);
        }
    }

    @Override // gk.p
    public final AbstractC5005c g() {
        return this.f59317c;
    }

    @Override // p082de.AbstractC4927f, ek.d
    public final void h0(boolean z10) {
        if (this.f59322h) {
            D0(String.valueOf(z10));
        } else {
            this.f59316b.f59365a.b(String.valueOf(z10));
        }
    }

    @Override // p082de.AbstractC4927f, ek.d
    public final void k0(float f10) {
        boolean z10 = this.f59322h;
        C5033o c5033o = this.f59316b;
        if (z10) {
            D0(String.valueOf(f10));
        } else {
            c5033o.f59365a.b(String.valueOf(f10));
        }
        if (Float.isInfinite(f10) || Float.isNaN(f10)) {
            throw O1.q.b(c5033o.f59365a.toString(), Float.valueOf(f10));
        }
    }

    @Override // p082de.AbstractC4927f, ek.d
    public final void l0(char c10) {
        D0(String.valueOf(c10));
    }

    @Override // p082de.AbstractC4927f, ek.d
    public final void r(double d10) {
        boolean z10 = this.f59322h;
        C5033o c5033o = this.f59316b;
        if (z10) {
            D0(String.valueOf(d10));
        } else {
            c5033o.f59365a.b(String.valueOf(d10));
        }
        if (Double.isInfinite(d10) || Double.isNaN(d10)) {
            throw O1.q.b(c5033o.f59365a.toString(), Double.valueOf(d10));
        }
    }

    @Override // ek.b
    public final boolean u0(p088dk.e descriptor) {
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        return this.f59321g.f58921a;
    }

    @Override // p082de.AbstractC4927f, ek.d
    public final void w(byte b10) {
        if (this.f59322h) {
            D0(String.valueOf((int) b10));
        } else {
            this.f59316b.d(b10);
        }
    }

    @Override // p082de.AbstractC4927f, ek.d
    public final void x0(int i10) {
        if (this.f59322h) {
            D0(String.valueOf(i10));
        } else {
            this.f59316b.f(i10);
        }
    }
}
