package p106Ei;

import bi.AbstractC10052D;
import bi.C10077p;
import bi.C10085x;
import bi.C10087z;
import dj.C18163b;
import dj.C18164c;
import dj.C18167f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p127Fi.InterfaceC1441g;
import p129G.C1477b;
import p168Hi.AbstractC2024p;
import p168Hi.C2007c0;
import p738kj.C19955d;
import p782nj.InterfaceC20897l;
import p902ui.C23534e;
import p902ui.C23535f;
import p902ui.C23539j;
import p903uj.AbstractC23547H;
import p903uj.C23583j;
import p903uj.EnumC23596p0;
import p903uj.InterfaceC23563Y;
import p918vj.AbstractC23843g;
import tj.C23360c;
import tj.InterfaceC23364g;

/* JADX INFO: renamed from: Ei.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1112H {

    /* JADX INFO: renamed from: a */
    public final C23360c f3413a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC1108D f3414b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC23364g<C18164c, InterfaceC1113I> f3415c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC23364g<a, InterfaceC1138e> f3416d;

    /* JADX INFO: renamed from: Ei.H$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final C18163b f3417a;

        /* JADX INFO: renamed from: b */
        public final List<Integer> f3418b;

        public a(C18163b classId, List<Integer> list) {
            C19981l.m26525g(classId, "classId");
            this.f3417a = classId;
            this.f3418b = list;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return C19981l.m26521c(this.f3417a, aVar.f3417a) && C19981l.m26521c(this.f3418b, aVar.f3418b);
        }

        public final int hashCode() {
            return this.f3418b.hashCode() + (this.f3417a.hashCode() * 31);
        }

        public final String toString() {
            return "ClassRequest(classId=" + this.f3417a + ", typeParametersCount=" + this.f3418b + ')';
        }
    }

    /* JADX INFO: renamed from: Ei.H$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC2024p {

        /* JADX INFO: renamed from: g */
        public final boolean f3419g;

        /* JADX INFO: renamed from: h */
        public final ArrayList f3420h;

        /* JADX INFO: renamed from: j */
        public final C23583j f3421j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C23360c c23360c, InterfaceC1142g container, C18167f c18167f, boolean z10, int i10) {
            super(c23360c, container, c18167f, InterfaceC1133b0.f3439a);
            C19981l.m26525g(container, "container");
            this.f3419g = z10;
            C23535f c23535fM29866n = C23539j.m29866n(0, i10);
            ArrayList arrayList = new ArrayList(C10077p.m14397A(c23535fM29866n, 10));
            Iterator<Integer> it = c23535fM29866n.iterator();
            while (((C23534e) it).f78737c) {
                int iMo2110a = ((AbstractC10052D) it).mo2110a();
                arrayList.add(C2007c0.m3326Q0(this, EnumC23596p0.INVARIANT, C18167f.m24182o("T" + iMo2110a), iMo2110a, c23360c));
            }
            this.f3420h = arrayList;
            this.f3421j = new C23583j(this, C1151k0.m1884g(this), C1477b.m2539m(C19955d.m26456j(this).mo1816j().m773e()), c23360c);
        }

        @Override // p106Ei.InterfaceC1146i
        /* JADX INFO: renamed from: A */
        public final boolean mo1216A() {
            return this.f3419g;
        }

        @Override // p106Ei.InterfaceC1138e
        /* JADX INFO: renamed from: F */
        public final InterfaceC1136d mo1217F() {
            return null;
        }

        @Override // p106Ei.InterfaceC1138e
        /* JADX INFO: renamed from: G0 */
        public final boolean mo1218G0() {
            return false;
        }

        @Override // p106Ei.InterfaceC1138e
        /* JADX INFO: renamed from: T */
        public final AbstractC1153l0<AbstractC23547H> mo1219T() {
            return null;
        }

        @Override // p106Ei.InterfaceC1105A
        /* JADX INFO: renamed from: X */
        public final boolean mo1220X() {
            return false;
        }

        @Override // p106Ei.InterfaceC1138e
        /* JADX INFO: renamed from: Z */
        public final boolean mo1221Z() {
            return false;
        }

        @Override // p106Ei.InterfaceC1138e
        /* JADX INFO: renamed from: c0 */
        public final boolean mo1222c0() {
            return false;
        }

        @Override // p106Ei.InterfaceC1138e
        /* JADX INFO: renamed from: f */
        public final Collection<InterfaceC1136d> mo1224f() {
            return C10087z.f36821a;
        }

        @Override // p127Fi.InterfaceC1435a
        public final InterfaceC1441g getAnnotations() {
            return InterfaceC1441g.a.f4468a;
        }

        @Override // p106Ei.InterfaceC1138e
        public final EnumC1140f getKind() {
            return EnumC1140f.CLASS;
        }

        @Override // p106Ei.InterfaceC1138e, p106Ei.InterfaceC1105A, p106Ei.InterfaceC1158o
        public final AbstractC1164r getVisibility() {
            C1162q.h PUBLIC = C1162q.f3464e;
            C19981l.m26524f(PUBLIC, "PUBLIC");
            return PUBLIC;
        }

        @Override // p106Ei.InterfaceC1105A
        /* JADX INFO: renamed from: h0 */
        public final boolean mo1226h0() {
            return false;
        }

        @Override // p106Ei.InterfaceC1144h
        /* JADX INFO: renamed from: i */
        public final InterfaceC23563Y mo1227i() {
            return this.f3421j;
        }

        @Override // p168Hi.AbstractC2024p, p106Ei.InterfaceC1105A
        public final boolean isExternal() {
            return false;
        }

        @Override // p106Ei.InterfaceC1138e
        public final boolean isInline() {
            return false;
        }

        @Override // p106Ei.InterfaceC1138e
        /* JADX INFO: renamed from: j0 */
        public final InterfaceC20897l mo1228j0() {
            return InterfaceC20897l.b.f67795b;
        }

        @Override // p106Ei.InterfaceC1138e
        /* JADX INFO: renamed from: k0 */
        public final InterfaceC1138e mo1229k0() {
            return null;
        }

        @Override // p106Ei.InterfaceC1138e, p106Ei.InterfaceC1146i
        /* JADX INFO: renamed from: n */
        public final List<InterfaceC1143g0> mo1230n() {
            return this.f3420h;
        }

        @Override // p106Ei.InterfaceC1138e, p106Ei.InterfaceC1105A
        /* JADX INFO: renamed from: p */
        public final EnumC1106B mo1231p() {
            return EnumC1106B.FINAL;
        }

        @Override // p106Ei.InterfaceC1138e
        /* JADX INFO: renamed from: q */
        public final boolean mo1232q() {
            return false;
        }

        @Override // p168Hi.AbstractC1986J
        /* JADX INFO: renamed from: t */
        public final InterfaceC20897l mo1233t(AbstractC23843g kotlinTypeRefiner) {
            C19981l.m26525g(kotlinTypeRefiner, "kotlinTypeRefiner");
            return InterfaceC20897l.b.f67795b;
        }

        public final String toString() {
            return "class " + getName() + " (not found)";
        }

        @Override // p106Ei.InterfaceC1138e
        /* JADX INFO: renamed from: z */
        public final Collection<InterfaceC1138e> mo1234z() {
            return C10085x.f36819a;
        }
    }

    public C1112H(C23360c c23360c, InterfaceC1108D module) {
        C19981l.m26525g(module, "module");
        this.f3413a = c23360c;
        this.f3414b = module;
        int i10 = 0;
        this.f3415c = c23360c.m29658e(new C1110F(this, i10));
        this.f3416d = c23360c.m29658e(new C1111G(this, i10));
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC1138e m1822a(C18163b classId, List<Integer> list) {
        C19981l.m26525g(classId, "classId");
        return (InterfaceC1138e) ((C23360c.k) this.f3416d).invoke(new a(classId, list));
    }
}
