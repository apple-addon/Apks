package p151H0;

import ai.InterfaceC8529f;
import com.apple.android.music.library3.librarypin.C13017o;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.C19968J;
import kotlin.jvm.internal.C19970a;
import kotlin.jvm.internal.C19981l;
import p273N.C3774d;
import p803oi.InterfaceC21223b;
import p803oi.InterfaceC21224c;
import p803oi.InterfaceC21226e;
import p803oi.InterfaceC21227f;
import p803oi.InterfaceC21228g;
import p803oi.InterfaceC21229h;
import p803oi.InterfaceC21230i;
import p803oi.InterfaceC21231j;
import p803oi.InterfaceC21232k;
import p803oi.InterfaceC21234m;
import p803oi.InterfaceC21235n;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p803oi.InterfaceC21239r;
import p803oi.InterfaceC21240s;
import p803oi.InterfaceC21241t;
import p803oi.InterfaceC21242u;
import p803oi.InterfaceC21243v;
import p803oi.InterfaceC21244w;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25547Q0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: H0.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1852h implements InterfaceC21237p, InterfaceC21238q, InterfaceC21239r, InterfaceC21240s, InterfaceC21241t, InterfaceC21242u, InterfaceC21243v, InterfaceC21244w, InterfaceC21223b, InterfaceC21224c, InterfaceC21226e, InterfaceC21227f, InterfaceC21228g, InterfaceC21229h, InterfaceC21230i, InterfaceC21231j, InterfaceC21232k, InterfaceC21234m, InterfaceC21235n {

    /* JADX INFO: renamed from: a */
    public final int f5986a;

    /* JADX INFO: renamed from: b */
    public final boolean f5987b;

    /* JADX INFO: renamed from: c */
    public Object f5988c;

    /* JADX INFO: renamed from: d */
    public InterfaceC25547Q0 f5989d;

    /* JADX INFO: renamed from: e */
    public ArrayList f5990e;

    /* JADX INFO: renamed from: H0.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a extends C19970a implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {
        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            int iIntValue = num.intValue();
            ((C1852h) this.f64591a).m3066f(interfaceC25604n, iIntValue);
            return Unit.f64582a;
        }
    }

    public C1852h(int i10, Object obj, boolean z10) {
        this.f5986a = i10;
        this.f5987b = z10;
        this.f5988c = obj;
    }

    /* JADX INFO: renamed from: a */
    public final Object m3062a(final Object obj, final Object obj2, final Object obj3, InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(this.f5986a);
        m3067g(c25613qMo31819i);
        int iM3071a = c25613qMo31819i.mo31809O(this) ? C1853i.m3071a(2, 3) : C1853i.m3071a(1, 3);
        Object obj4 = this.f5988c;
        C19981l.m26523e(obj4, "null cannot be cast to non-null type kotlin.Function5<@[ParameterName(name = \"p1\")] kotlin.Any?, @[ParameterName(name = \"p2\")] kotlin.Any?, @[ParameterName(name = \"p3\")] kotlin.Any?, @[ParameterName(name = \"c\")] androidx.compose.runtime.Composer, @[ParameterName(name = \"changed\")] kotlin.Int, kotlin.Any?>");
        C19968J.m26506d(5, obj4);
        Object objMo3070k = ((InterfaceC21240s) obj4).mo3070k(obj, obj2, obj3, c25613qMo31819i, Integer.valueOf(iM3071a | i10));
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: H0.e
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj5, Object obj6) {
                    ((Integer) obj6).intValue();
                    this.f5970a.m3062a(obj, obj2, obj3, (InterfaceC25604n) obj5, C13017o.m16738m(i10) | 1);
                    return Unit.f64582a;
                }
            };
        }
        return objMo3070k;
    }

    /* JADX INFO: renamed from: b */
    public final Object m3063b(final Object obj, final Object obj2, InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(this.f5986a);
        m3067g(c25613qMo31819i);
        int iM3071a = c25613qMo31819i.mo31809O(this) ? C1853i.m3071a(2, 2) : C1853i.m3071a(1, 2);
        Object obj3 = this.f5988c;
        C19981l.m26523e(obj3, "null cannot be cast to non-null type kotlin.Function4<@[ParameterName(name = \"p1\")] kotlin.Any?, @[ParameterName(name = \"p2\")] kotlin.Any?, @[ParameterName(name = \"c\")] androidx.compose.runtime.Composer, @[ParameterName(name = \"changed\")] kotlin.Int, kotlin.Any?>");
        C19968J.m26506d(4, obj3);
        Object objInvoke = ((InterfaceC21239r) obj3).invoke(obj, obj2, c25613qMo31819i, Integer.valueOf(iM3071a | i10));
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: H0.d
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj4, Object obj5) {
                    ((Integer) obj5).intValue();
                    int iM16738m = C13017o.m16738m(i10) | 1;
                    this.f5966a.m3063b(obj, obj2, (InterfaceC25604n) obj4, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
        return objInvoke;
    }

    /* JADX INFO: renamed from: c */
    public final Object m3064c(final Object obj, InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(this.f5986a);
        m3067g(c25613qMo31819i);
        int iM3071a = c25613qMo31819i.mo31809O(this) ? C1853i.m3071a(2, 1) : C1853i.m3071a(1, 1);
        Object obj2 = this.f5988c;
        C19981l.m26523e(obj2, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"p1\")] kotlin.Any?, @[ParameterName(name = \"c\")] androidx.compose.runtime.Composer, @[ParameterName(name = \"changed\")] kotlin.Int, kotlin.Any?>");
        C19968J.m26506d(3, obj2);
        Object objInvoke = ((InterfaceC21238q) obj2).invoke(obj, c25613qMo31819i, Integer.valueOf(iM3071a | i10));
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: H0.f
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj3, Object obj4) {
                    ((Integer) obj4).intValue();
                    int iM16738m = C13017o.m16738m(i10) | 1;
                    this.f5975a.m3064c(obj, (InterfaceC25604n) obj3, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
        return objInvoke;
    }

    /* JADX INFO: renamed from: d */
    public final Object m3065d(String str, Boolean bool, C3774d c3774d, Object obj, Object obj2, InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(this.f5986a);
        m3067g(c25613qMo31819i);
        int iM3071a = c25613qMo31819i.mo31809O(this) ? C1853i.m3071a(2, 6) : C1853i.m3071a(1, 6);
        Object obj3 = this.f5988c;
        C19981l.m26523e(obj3, "null cannot be cast to non-null type kotlin.Function8<@[ParameterName(name = \"p1\")] kotlin.Any?, @[ParameterName(name = \"p2\")] kotlin.Any?, @[ParameterName(name = \"p3\")] kotlin.Any?, @[ParameterName(name = \"p4\")] kotlin.Any?, @[ParameterName(name = \"p5\")] kotlin.Any?, @[ParameterName(name = \"p6\")] kotlin.Any?, @[ParameterName(name = \"c\")] androidx.compose.runtime.Composer, @[ParameterName(name = \"changed\")] kotlin.Int, kotlin.Any?>");
        C19968J.m26506d(8, obj3);
        Object objMo3069j = ((InterfaceC21243v) obj3).mo3069j(str, bool, c3774d, obj, obj2, c25613qMo31819i, Integer.valueOf(i10 | iM3071a));
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C1851g(this, str, bool, c3774d, obj, obj2, i10);
        }
        return objMo3069j;
    }

    /* JADX INFO: renamed from: f */
    public final Object m3066f(InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(this.f5986a);
        m3067g(c25613qMo31819i);
        int iM3071a = i10 | (c25613qMo31819i.mo31809O(this) ? C1853i.m3071a(2, 0) : C1853i.m3071a(1, 0));
        Object obj = this.f5988c;
        C19981l.m26523e(obj, "null cannot be cast to non-null type kotlin.Function2<@[ParameterName(name = \"c\")] androidx.compose.runtime.Composer, @[ParameterName(name = \"changed\")] kotlin.Int, kotlin.Any?>");
        C19968J.m26506d(2, obj);
        Object objInvoke = ((InterfaceC21237p) obj).invoke(c25613qMo31819i, Integer.valueOf(iM3071a));
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new a(2, this, C1852h.class, "invoke", "invoke(Landroidx/compose/runtime/Composer;I)Ljava/lang/Object;", 8);
        }
        return objInvoke;
    }

    /* JADX INFO: renamed from: g */
    public final void m3067g(InterfaceC25604n interfaceC25604n) {
        C25550S0 c25550s0Mo31833w;
        if (!this.f5987b || (c25550s0Mo31833w = interfaceC25604n.mo31833w()) == null) {
            return;
        }
        interfaceC25604n.mo31825o(c25550s0Mo31833w);
        if (C1853i.m3074d(this.f5989d, c25550s0Mo31833w)) {
            this.f5989d = c25550s0Mo31833w;
            return;
        }
        ArrayList arrayList = this.f5990e;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList();
            this.f5990e = arrayList2;
            arrayList2.add(c25550s0Mo31833w);
            return;
        }
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (C1853i.m3074d((InterfaceC25547Q0) arrayList.get(i10), c25550s0Mo31833w)) {
                arrayList.set(i10, c25550s0Mo31833w);
                return;
            }
        }
        arrayList.add(c25550s0Mo31833w);
    }

    /* JADX INFO: renamed from: h */
    public final void m3068h(InterfaceC8529f interfaceC8529f) {
        if (C19981l.m26521c(this.f5988c, interfaceC8529f)) {
            return;
        }
        boolean z10 = this.f5988c == null;
        this.f5988c = interfaceC8529f;
        if (z10 || !this.f5987b) {
            return;
        }
        InterfaceC25547Q0 interfaceC25547Q0 = this.f5989d;
        if (interfaceC25547Q0 != null) {
            interfaceC25547Q0.invalidate();
            this.f5989d = null;
        }
        ArrayList arrayList = this.f5990e;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((InterfaceC25547Q0) arrayList.get(i10)).invalidate();
            }
            arrayList.clear();
        }
    }

    @Override // p803oi.InterfaceC21237p
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return m3066f((InterfaceC25604n) obj, ((Number) obj2).intValue());
    }

    @Override // p803oi.InterfaceC21243v
    /* JADX INFO: renamed from: j */
    public final /* bridge */ /* synthetic */ Object mo3069j(String str, Boolean bool, C3774d c3774d, Object obj, Object obj2, InterfaceC25604n interfaceC25604n, Integer num) {
        return m3065d(str, bool, c3774d, obj, obj2, interfaceC25604n, num.intValue());
    }

    @Override // p803oi.InterfaceC21240s
    /* JADX INFO: renamed from: k */
    public final /* bridge */ /* synthetic */ Object mo3070k(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return m3062a(obj, obj2, obj3, (InterfaceC25604n) obj4, ((Number) obj5).intValue());
    }

    @Override // p803oi.InterfaceC21238q
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return m3064c(obj, (InterfaceC25604n) obj2, ((Number) obj3).intValue());
    }

    @Override // p803oi.InterfaceC21239r
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        return m3063b(obj, obj2, (InterfaceC25604n) obj3, ((Number) obj4).intValue());
    }
}
