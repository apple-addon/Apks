package p699ij;

import ai.C8537n;
import dj.C18163b;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p040Bi.AbstractC0422m;
import p040Bi.C0428s;
import p067D1.C0748c;
import p106Ei.C1167u;
import p106Ei.InterfaceC1108D;
import p106Ei.InterfaceC1138e;
import p903uj.AbstractC23547H;
import p903uj.AbstractC23594o0;
import p903uj.AbstractC23607z;
import p903uj.C23542C;
import p903uj.C23561W;
import p903uj.C23576f0;
import p903uj.EnumC23596p0;
import p938wj.C24724l;
import p938wj.EnumC24723k;

/* JADX INFO: renamed from: ij.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19240t extends AbstractC19227g<a> {

    /* JADX INFO: renamed from: ij.t$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a {

        /* JADX INFO: renamed from: ij.t$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26224a extends a {

            /* JADX INFO: renamed from: a */
            public final AbstractC23607z f61482a;

            public C26224a(AbstractC23607z abstractC23607z) {
                this.f61482a = abstractC23607z;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C26224a) && C19981l.m26521c(this.f61482a, ((C26224a) obj).f61482a);
            }

            public final int hashCode() {
                return this.f61482a.hashCode();
            }

            public final String toString() {
                return "LocalClass(type=" + this.f61482a + ')';
            }
        }

        /* JADX INFO: renamed from: ij.t$a$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends a {

            /* JADX INFO: renamed from: a */
            public final C19226f f61483a;

            public b(C19226f c19226f) {
                this.f61483a = c19226f;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && C19981l.m26521c(this.f61483a, ((b) obj).f61483a);
            }

            public final int hashCode() {
                return this.f61483a.hashCode();
            }

            public final String toString() {
                return "NormalClass(value=" + this.f61483a + ')';
            }
        }
    }

    public C19240t(C18163b c18163b, int i10) {
        super(new a.b(new C19226f(c18163b, i10)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p699ij.AbstractC19227g
    /* JADX INFO: renamed from: a */
    public final AbstractC23607z mo25599a(InterfaceC1108D module) {
        AbstractC23607z abstractC23607zM30716c;
        C19981l.m26525g(module, "module");
        C23561W.f78775b.getClass();
        C23561W c23561w = C23561W.f78776c;
        AbstractC0422m abstractC0422mMo1816j = module.mo1816j();
        abstractC0422mMo1816j.getClass();
        InterfaceC1138e interfaceC1138eM778j = abstractC0422mMo1816j.m778j(C0428s.a.f1498Q.m24178g());
        T t9 = this.f61473a;
        a aVar = (a) t9;
        if (aVar instanceof a.C26224a) {
            abstractC23607zM30716c = ((a.C26224a) t9).f61482a;
        } else {
            if (!(aVar instanceof a.b)) {
                throw new C8537n();
            }
            C19226f c19226f = ((a.b) t9).f61483a;
            C18163b c18163b = c19226f.f61471a;
            InterfaceC1138e interfaceC1138eM1964a = C1167u.m1964a(module, c18163b);
            int i10 = c19226f.f61472b;
            if (interfaceC1138eM1964a == null) {
                abstractC23607zM30716c = C24724l.m30716c(EnumC24723k.UNRESOLVED_KCLASS_CONSTANT_VALUE, c18163b.toString(), String.valueOf(i10));
            } else {
                AbstractC23547H abstractC23547HMo1865m = interfaceC1138eM1964a.mo1865m();
                C19981l.m26524f(abstractC23547HMo1865m, "getDefaultType(...)");
                AbstractC23594o0 abstractC23594o0M1381v = C0748c.m1381v(abstractC23547HMo1865m);
                for (int i11 = 0; i11 < i10; i11++) {
                    abstractC23594o0M1381v = module.mo1816j().m777i(EnumC23596p0.INVARIANT, abstractC23594o0M1381v);
                }
                abstractC23607zM30716c = abstractC23594o0M1381v;
            }
        }
        return C23542C.m29869b(c23561w, interfaceC1138eM778j, C0354c.m568l(new C23576f0(abstractC23607zM30716c)));
    }
}
