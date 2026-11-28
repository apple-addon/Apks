package p970y7;

import ai.C8537n;
import android.os.Build;
import android.util.Log;
import androidx.paging.C9284F;
import androidx.paging.C9298S;
import bi.C10083v;
import com.apple.android.music.R;
import com.apple.android.music.common.fragment.C11887e;
import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p073D7.C0795a;
import p073D7.C0808n;
import p073D7.C0811q;
import p073D7.C0812r;
import p073D7.InterfaceC0798d;
import p073D7.InterfaceC0801g;
import p073D7.InterfaceC0810p;
import p073D7.InterfaceC0815u;
import p089E1.C0953M;
import p195J3.C2495e;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p355Qj.C4901y0;
import p377S.C5589f1;
import p389Sb.C5941R0;
import p389Sb.C6058g6;
import p389Sb.C6191z5;
import p389Sb.InterfaceC5828A5;
import p389Sb.InterfaceC5835B5;
import p402T4.C6283B;
import p418U.InterfaceC6518d;
import p423U4.C6611e;
import p469Wb.C7456s;
import p567b9.C9887h;
import p567b9.C9888i;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21239r;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: y7.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C25323q implements InterfaceC21239r<InterfaceC6518d, Integer, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C6611e<InterfaceC0810p> f86934a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C7456s f86935b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C6191z5 f86936c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC5835B5 f86937d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ boolean f86938e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C0811q f86939f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C0812r f86940g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ InterfaceC21233l<InterfaceC25297H, Unit> f86941h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ InterfaceC21237p<C0808n, InterfaceC0798d, Unit> f86942j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ InterfaceC21237p<C0808n, InterfaceC0801g, Unit> f86943k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ InterfaceC25623t0 f86944l;

    public C25323q(C6611e c6611e, C7456s c7456s, C6191z5 c6191z5, InterfaceC5835B5 interfaceC5835B5, boolean z10, C0811q c0811q, C0812r c0812r, InterfaceC21233l interfaceC21233l, InterfaceC21237p interfaceC21237p, InterfaceC21237p interfaceC21237p2, InterfaceC25623t0 interfaceC25623t0) {
        this.f86934a = c6611e;
        this.f86935b = c7456s;
        this.f86936c = c6191z5;
        this.f86937d = interfaceC5835B5;
        this.f86938e = z10;
        this.f86939f = c0811q;
        this.f86940g = c0812r;
        this.f86941h = interfaceC21233l;
        this.f86942j = interfaceC21237p;
        this.f86943k = interfaceC21237p2;
        this.f86944l = interfaceC25623t0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p803oi.InterfaceC21239r
    public final Unit invoke(InterfaceC6518d interfaceC6518d, Integer num, InterfaceC25604n interfaceC25604n, Integer num2) {
        int i10;
        Object value;
        Object value2;
        InterfaceC5828A5 interfaceC5828A5;
        InterfaceC6518d items = interfaceC6518d;
        int iIntValue = num.intValue();
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue2 = num2.intValue();
        C19981l.m26525g(items, "$this$items");
        if ((iIntValue2 & 6) == 0) {
            i10 = (interfaceC25604n2.mo31809O(items) ? 4 : 2) | iIntValue2;
        } else {
            i10 = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i10 |= interfaceC25604n2.mo31815e(iIntValue) ? 32 : 16;
        }
        if ((i10 & C13449BR.forceLyricsButtonEnabled) != 146 || !interfaceC25604n2.mo31820j()) {
            C6611e<InterfaceC0810p> c6611e = this.f86934a;
            C6611e.a aVar = c6611e.f22349c;
            C4901y0 c4901y0 = aVar.f33163j;
            do {
                value = c4901y0.getValue();
                ((Boolean) value).getClass();
            } while (!c4901y0.compareAndSet(value, Boolean.TRUE));
            aVar.f33161h = true;
            aVar.f33162i = iIntValue;
            if (Build.ID != null && Log.isLoggable("Paging", 2)) {
                String message = "Accessing item index[" + iIntValue + ']';
                C19981l.m26525g(message, "message");
            }
            C9284F.b bVar = aVar.f33155b;
            if (bVar != null) {
                bVar.m13127a(aVar.f33157d.m13154a(iIntValue));
            }
            C9298S<T> c9298s = aVar.f33157d;
            if (iIntValue < 0) {
                c9298s.getClass();
            } else if (iIntValue < c9298s.getSize()) {
                int i11 = iIntValue - c9298s.f33097c;
                if (i11 >= 0 && i11 < c9298s.f33096b) {
                    c9298s.getItem(i11);
                }
                C4901y0 c4901y1 = aVar.f33163j;
                do {
                    value2 = c4901y1.getValue();
                    ((Boolean) value2).getClass();
                } while (!c4901y1.compareAndSet(value2, Boolean.FALSE));
                InterfaceC0810p interfaceC0810p = (InterfaceC0810p) ((C6283B) c6611e.f22350d.getValue()).get(iIntValue);
                boolean z10 = interfaceC0810p instanceof InterfaceC0810p.b;
                InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
                if (z10) {
                    interfaceC25604n2.mo31810P(-1582951687);
                    InterfaceC0810p.b bVar2 = (InterfaceC0810p.b) interfaceC0810p;
                    String str = bVar2.f2736a.f2695c.f2713a;
                    interfaceC25604n2.mo31810P(-1436528086);
                    boolean zMo31809O = interfaceC25604n2.mo31809O(str);
                    InterfaceC25623t0 interfaceC25623t0 = this.f86944l;
                    Object objMo31795A = interfaceC25604n2.mo31795A();
                    if (zMo31809O || objMo31795A == c26305a) {
                        objMo31795A = C0558f.m1091f(new C9887h(interfaceC25623t0, 2, (InterfaceC0810p.b) interfaceC0810p));
                        interfaceC25604n2.mo31830t(objMo31795A);
                    }
                    InterfaceC25516D1 interfaceC25516D1 = (InterfaceC25516D1) objMo31795A;
                    interfaceC25604n2.mo31804J();
                    boolean z11 = iIntValue == ((C6283B) this.f86934a.f22350d.getValue()).mo822d() - 1;
                    boolean z12 = bVar2.f2736a.f2698f;
                    if (z11) {
                        interfaceC5828A5 = InterfaceC5828A5.a.f19590a;
                    } else {
                        interfaceC5828A5 = z12 ? InterfaceC5828A5.c.f19592a : InterfaceC5828A5.b.f19591a;
                    }
                    C25319m.m31375a(InterfaceC6518d.m8770b(items, aVar2), bVar2.f2736a, (InterfaceC0815u) interfaceC25516D1.getValue(), interfaceC5828A5, this.f86935b, this.f86936c, this.f86937d, iIntValue, this.f86938e, this.f86939f, this.f86940g, this.f86941h, this.f86942j, this.f86943k, interfaceC25604n2, (i10 << 18) & 29360128);
                    interfaceC25604n2.mo31804J();
                } else if (interfaceC0810p instanceof InterfaceC0810p.a) {
                    interfaceC25604n2.mo31810P(-1581322358);
                    interfaceC25604n2.mo31810P(-1436483350);
                    InterfaceC0810p.a aVar3 = (InterfaceC0810p.a) interfaceC0810p;
                    if (aVar3.f2735c) {
                        C0953M.m1662c(InterfaceC6518d.m8770b(items, C5589f1.m8195f(C5589f1.m8194e(aVar2, 1.0f), C25296G.f86794b)), interfaceC25604n2);
                    }
                    interfaceC25604n2.mo31804J();
                    InterfaceC4280i interfaceC4280iM8770b = InterfaceC6518d.m8770b(items, aVar2);
                    String strM6519r = C4303q.m6519r(R.string.disc_number, new Object[]{Integer.valueOf(aVar3.f2733a)}, interfaceC25604n2);
                    C6191z5 c6191z5 = this.f86936c;
                    interfaceC25604n2.mo31810P(-1436466935);
                    boolean zMo31809O2 = interfaceC25604n2.mo31809O(this.f86941h) | interfaceC25604n2.mo31797C(interfaceC0810p);
                    InterfaceC21233l<InterfaceC25297H, Unit> interfaceC21233l = this.f86941h;
                    Object objMo31795A2 = interfaceC25604n2.mo31795A();
                    if (zMo31809O2 || objMo31795A2 == c26305a) {
                        objMo31795A2 = new C11887e(interfaceC21233l, (InterfaceC0810p.a) interfaceC0810p, 2);
                        interfaceC25604n2.mo31830t(objMo31795A2);
                    }
                    interfaceC25604n2.mo31804J();
                    C5941R0.m8357a(interfaceC4280iM8770b, strM6519r, c6191z5, (InterfaceC21222a) objMo31795A2, interfaceC25604n2, 0);
                    interfaceC25604n2.mo31804J();
                } else if (interfaceC0810p instanceof InterfaceC0810p.c) {
                    interfaceC25604n2.mo31810P(-1580566423);
                    interfaceC25604n2.mo31810P(-1436459094);
                    InterfaceC0810p.c cVar = (InterfaceC0810p.c) interfaceC0810p;
                    if (cVar.f2739c) {
                        C0953M.m1662c(InterfaceC6518d.m8770b(items, C5589f1.m8195f(C5589f1.m8194e(aVar2, 1.0f), C25308b.f86831a)), interfaceC25604n2);
                    }
                    interfaceC25604n2.mo31804J();
                    InterfaceC4280i interfaceC4280iM8770b2 = InterfaceC6518d.m8770b(items, aVar2);
                    C0795a c0795a = cVar.f2737a;
                    String str2 = c0795a.f2676b;
                    String strM6519r2 = c0795a.f2677c;
                    String str3 = (String) C10083v.m14415B0(c0795a.f2679e);
                    if (str3 == null || str3.equals(c0795a.f2678d) || str3.equals(c0795a.f2677c)) {
                        str3 = null;
                    }
                    interfaceC25604n2.mo31810P(353794245);
                    if (strM6519r2 != null && str3 != null) {
                        strM6519r2 = C4303q.m6519r(R.string.classical_subtitle__composer_artist, new Object[]{strM6519r2, str3}, interfaceC25604n2);
                    } else if (strM6519r2 == null) {
                        strM6519r2 = str3;
                    }
                    interfaceC25604n2.mo31804J();
                    C6191z5 c6191z6 = this.f86936c;
                    interfaceC25604n2.mo31810P(-1436438551);
                    boolean zMo31809O3 = interfaceC25604n2.mo31809O(this.f86941h) | interfaceC25604n2.mo31797C(interfaceC0810p);
                    InterfaceC21233l<InterfaceC25297H, Unit> interfaceC21233l2 = this.f86941h;
                    Object objMo31795A3 = interfaceC25604n2.mo31795A();
                    if (zMo31809O3 || objMo31795A3 == c26305a) {
                        objMo31795A3 = new C9888i(interfaceC21233l2, 6, (InterfaceC0810p.c) interfaceC0810p);
                        interfaceC25604n2.mo31830t(objMo31795A3);
                    }
                    interfaceC25604n2.mo31804J();
                    C6058g6.m8407a(interfaceC4280iM8770b2, c6191z6, str2, strM6519r2, (InterfaceC21222a) objMo31795A3, interfaceC25604n2, 48);
                    interfaceC25604n2.mo31804J();
                } else {
                    if (interfaceC0810p != null) {
                        interfaceC25604n2.mo31810P(-1436537076);
                        interfaceC25604n2.mo31804J();
                        throw new C8537n();
                    }
                    interfaceC25604n2.mo31810P(-1579593271);
                    interfaceC25604n2.mo31804J();
                }
            }
            StringBuilder sbM3981c = C2495e.m3981c(iIntValue, "Index: ", ", Size: ");
            sbM3981c.append(c9298s.getSize());
            throw new IndexOutOfBoundsException(sbM3981c.toString());
        }
        interfaceC25604n2.mo31803I();
        return Unit.f64582a;
    }
}
