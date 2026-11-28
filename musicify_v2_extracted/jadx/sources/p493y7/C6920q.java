package p493y7;

import C4.f;
import D7.d;
import D7.g;
import D7.n;
import D7.p;
import D7.q;
import D7.u;
import E1.M;
import J3.C1334e;
import O0.i;
import Qj.y0;
import S.C2062f1;
import Sb.A5;
import Sb.B5;
import Sb.C2332z5;
import Sb.R0;
import Sb.g6;
import T4.B;
import U.InterfaceC2404d;
import U4.e;
import Wb.s;
import android.os.Build;
import android.util.Log;
import androidx.paging.F;
import androidx.paging.S;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p033b9.C3094h;
import p033b9.C3095i;
import p042bi.v;
import p308oi.a;
import p308oi.l;
import p308oi.r;
import p506z0.D1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: y7.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6920q implements r<InterfaceC2404d, Integer, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e<p> f85044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f85045b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C2332z5 f85046c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ B5 f85047d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f85048e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q f85049f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ D7.r f85050g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ l<H, Unit> f85051h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<n, d, Unit> f85052j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<n, g, Unit> f85053k;
    public final /* synthetic */ InterfaceC7000t0 l;

    public C6920q(e eVar, s sVar, C2332z5 c2332z5, B5 b10, boolean z10, q qVar, D7.r rVar, l lVar, p308oi.p pVar, p308oi.p pVar2, InterfaceC7000t0 interfaceC7000t0) {
        this.f85044a = eVar;
        this.f85045b = sVar;
        this.f85046c = c2332z5;
        this.f85047d = b10;
        this.f85048e = z10;
        this.f85049f = qVar;
        this.f85050g = rVar;
        this.f85051h = lVar;
        this.f85052j = pVar;
        this.f85053k = pVar2;
        this.l = interfaceC7000t0;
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
    @Override // p308oi.r
    public final Unit invoke(InterfaceC2404d interfaceC2404d, Integer num, InterfaceC6988n interfaceC6988n, Integer num2) {
        int i10;
        Object value;
        Object value2;
        A5 a10;
        InterfaceC2404d items = interfaceC2404d;
        int iIntValue = num.intValue();
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue2 = num2.intValue();
        kotlin.jvm.internal.l.g(items, "$this$items");
        if ((iIntValue2 & 6) == 0) {
            i10 = (interfaceC6988n2.O(items) ? 4 : 2) | iIntValue2;
        } else {
            i10 = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i10 |= interfaceC6988n2.e(iIntValue) ? 32 : 16;
        }
        if ((i10 & BR.forceLyricsButtonEnabled) != 146 || !interfaceC6988n2.j()) {
            e<p> eVar = this.f85044a;
            e.a aVar = eVar.f22066c;
            y0 y0Var = aVar.f32667j;
            do {
                value = y0Var.getValue();
                ((Boolean) value).getClass();
            } while (!y0Var.compareAndSet(value, Boolean.TRUE));
            aVar.f32665h = true;
            aVar.f32666i = iIntValue;
            if (Build.ID != null && Log.isLoggable("Paging", 2)) {
                String message = "Accessing item index[" + iIntValue + ']';
                kotlin.jvm.internal.l.g(message, "message");
            }
            F.b bVar = aVar.f32659b;
            if (bVar != null) {
                bVar.a(aVar.f32661d.a(iIntValue));
            }
            S<T> s10 = aVar.f32661d;
            if (iIntValue < 0) {
                s10.getClass();
            } else if (iIntValue < s10.getSize()) {
                int i11 = iIntValue - s10.f32601c;
                if (i11 >= 0 && i11 < s10.f32600b) {
                    s10.getItem(i11);
                }
                y0 y0Var2 = aVar.f32667j;
                do {
                    value2 = y0Var2.getValue();
                    ((Boolean) value2).getClass();
                } while (!y0Var2.compareAndSet(value2, Boolean.FALSE));
                p pVar = (p) ((B) eVar.f22067d.getValue()).get(iIntValue);
                boolean z10 = pVar instanceof p.b;
                InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                i.a aVar2 = i.a.f14365a;
                if (z10) {
                    interfaceC6988n2.P(-1582951687);
                    p.b bVar2 = (p.b) pVar;
                    String str = bVar2.f2734a.f2693c.f2711a;
                    interfaceC6988n2.P(-1436528086);
                    boolean zO = interfaceC6988n2.O(str);
                    InterfaceC7000t0 interfaceC7000t0 = this.l;
                    Object objA = interfaceC6988n2.A();
                    if (zO || objA == c0912a) {
                        objA = f.f(new C3094h(interfaceC7000t0, 2, (p.b) pVar));
                        interfaceC6988n2.t(objA);
                    }
                    D1 d10 = (D1) objA;
                    interfaceC6988n2.J();
                    boolean z11 = iIntValue == ((B) this.f85044a.f22067d.getValue()).d() - 1;
                    boolean z12 = bVar2.f2734a.f2696f;
                    if (z11) {
                        a10 = A5.a.f19343a;
                    } else {
                        a10 = z12 ? A5.c.f19345a : A5.b.f19344a;
                    }
                    C6916m.a(InterfaceC2404d.b(items, aVar2), bVar2.f2734a, (u) d10.getValue(), a10, this.f85045b, this.f85046c, this.f85047d, iIntValue, this.f85048e, this.f85049f, this.f85050g, this.f85051h, this.f85052j, this.f85053k, interfaceC6988n2, (i10 << 18) & 29360128);
                    interfaceC6988n2.J();
                } else if (pVar instanceof p.a) {
                    interfaceC6988n2.P(-1581322358);
                    interfaceC6988n2.P(-1436483350);
                    p.a aVar3 = (p.a) pVar;
                    if (aVar3.f2733c) {
                        M.c(InterfaceC2404d.b(items, C2062f1.f(C2062f1.e(aVar2, 1.0f), G.f84908b)), interfaceC6988n2);
                    }
                    interfaceC6988n2.J();
                    i iVarB = InterfaceC2404d.b(items, aVar2);
                    String strR = O1.q.r(R.string.disc_number, new Object[]{Integer.valueOf(aVar3.f2731a)}, interfaceC6988n2);
                    C2332z5 c2332z5 = this.f85046c;
                    interfaceC6988n2.P(-1436466935);
                    boolean zO2 = interfaceC6988n2.O(this.f85051h) | interfaceC6988n2.C(pVar);
                    l<H, Unit> lVar = this.f85051h;
                    Object objA2 = interfaceC6988n2.A();
                    if (zO2 || objA2 == c0912a) {
                        objA2 = new com.apple.android.music.common.fragment.e(lVar, (p.a) pVar, 2);
                        interfaceC6988n2.t(objA2);
                    }
                    interfaceC6988n2.J();
                    R0.a(iVarB, strR, c2332z5, (a) objA2, interfaceC6988n2, 0);
                    interfaceC6988n2.J();
                } else if (pVar instanceof p.c) {
                    interfaceC6988n2.P(-1580566423);
                    interfaceC6988n2.P(-1436459094);
                    p.c cVar = (p.c) pVar;
                    if (cVar.f2737c) {
                        M.c(InterfaceC2404d.b(items, C2062f1.f(C2062f1.e(aVar2, 1.0f), C6905b.f84944a)), interfaceC6988n2);
                    }
                    interfaceC6988n2.J();
                    i iVarB2 = InterfaceC2404d.b(items, aVar2);
                    D7.a aVar4 = cVar.f2735a;
                    String str2 = aVar4.f2674b;
                    String strR2 = aVar4.f2675c;
                    String str3 = (String) v.B0(aVar4.f2677e);
                    if (str3 == null || str3.equals(aVar4.f2676d) || str3.equals(aVar4.f2675c)) {
                        str3 = null;
                    }
                    interfaceC6988n2.P(353794245);
                    if (strR2 != null && str3 != null) {
                        strR2 = O1.q.r(R.string.classical_subtitle__composer_artist, new Object[]{strR2, str3}, interfaceC6988n2);
                    } else if (strR2 == null) {
                        strR2 = str3;
                    }
                    interfaceC6988n2.J();
                    C2332z5 c2332z6 = this.f85046c;
                    interfaceC6988n2.P(-1436438551);
                    boolean zO3 = interfaceC6988n2.O(this.f85051h) | interfaceC6988n2.C(pVar);
                    l<H, Unit> lVar2 = this.f85051h;
                    Object objA3 = interfaceC6988n2.A();
                    if (zO3 || objA3 == c0912a) {
                        objA3 = new C3095i(lVar2, 6, (p.c) pVar);
                        interfaceC6988n2.t(objA3);
                    }
                    interfaceC6988n2.J();
                    g6.a(iVarB2, c2332z6, str2, strR2, (a) objA3, interfaceC6988n2, 48);
                    interfaceC6988n2.J();
                } else {
                    if (pVar != null) {
                        interfaceC6988n2.P(-1436537076);
                        interfaceC6988n2.J();
                        throw new p020ai.n();
                    }
                    interfaceC6988n2.P(-1579593271);
                    interfaceC6988n2.J();
                }
            }
            StringBuilder sbC = C1334e.c(iIntValue, "Index: ", ", Size: ");
            sbC.append(s10.getSize());
            throw new IndexOutOfBoundsException(sbC.toString());
        }
        interfaceC6988n2.I();
        return Unit.f62964a;
    }
}
