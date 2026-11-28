package H0;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.C5257a;
import kotlin.jvm.internal.J;
import p020ai.InterfaceC2826f;
import p308oi.u;
import p308oi.v;
import p308oi.w;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.Q0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h implements p308oi.p, p308oi.q, p308oi.r, p308oi.s, p308oi.t, u, v, w, p308oi.b, p308oi.c, p308oi.e, p308oi.f, p308oi.g, p308oi.h, p308oi.i, p308oi.j, p308oi.k, p308oi.m, p308oi.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f5941b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f5942c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Q0 f5943d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f5944e;

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a extends C5257a implements p308oi.p<InterfaceC6988n, Integer, Unit> {
        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            int iIntValue = num.intValue();
            ((h) this.f62973a).f(interfaceC6988n, iIntValue);
            return Unit.f62964a;
        }
    }

    public h(int i10, Object obj, boolean z10) {
        this.f5940a = i10;
        this.f5941b = z10;
        this.f5942c = obj;
    }

    public final Object a(final Object obj, final Object obj2, final Object obj3, InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994qI = interfaceC6988n.i(this.f5940a);
        g(c6994qI);
        int iA = c6994qI.O(this) ? i.a(2, 3) : i.a(1, 3);
        Object obj4 = this.f5942c;
        kotlin.jvm.internal.l.e(obj4, "null cannot be cast to non-null type kotlin.Function5<@[ParameterName(name = \"p1\")] kotlin.Any?, @[ParameterName(name = \"p2\")] kotlin.Any?, @[ParameterName(name = \"p3\")] kotlin.Any?, @[ParameterName(name = \"c\")] androidx.compose.runtime.Composer, @[ParameterName(name = \"changed\")] kotlin.Int, kotlin.Any?>");
        J.d(5, obj4);
        Object objK = ((p308oi.s) obj4).k(obj, obj2, obj3, c6994qI, Integer.valueOf(iA | i10));
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: H0.e
                @Override // p308oi.p
                public final Object invoke(Object obj5, Object obj6) {
                    ((Integer) obj6).intValue();
                    this.f5924a.a(obj, obj2, obj3, (InterfaceC6988n) obj5, com.apple.android.music.library3.librarypin.o.m(i10) | 1);
                    return Unit.f62964a;
                }
            };
        }
        return objK;
    }

    public final Object b(final Object obj, final Object obj2, InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994qI = interfaceC6988n.i(this.f5940a);
        g(c6994qI);
        int iA = c6994qI.O(this) ? i.a(2, 2) : i.a(1, 2);
        Object obj3 = this.f5942c;
        kotlin.jvm.internal.l.e(obj3, "null cannot be cast to non-null type kotlin.Function4<@[ParameterName(name = \"p1\")] kotlin.Any?, @[ParameterName(name = \"p2\")] kotlin.Any?, @[ParameterName(name = \"c\")] androidx.compose.runtime.Composer, @[ParameterName(name = \"changed\")] kotlin.Int, kotlin.Any?>");
        J.d(4, obj3);
        Object objInvoke = ((p308oi.r) obj3).invoke(obj, obj2, c6994qI, Integer.valueOf(iA | i10));
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: H0.d
                @Override // p308oi.p
                public final Object invoke(Object obj4, Object obj5) {
                    ((Integer) obj5).intValue();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10) | 1;
                    this.f5920a.b(obj, obj2, (InterfaceC6988n) obj4, iM);
                    return Unit.f62964a;
                }
            };
        }
        return objInvoke;
    }

    public final Object c(final Object obj, InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994qI = interfaceC6988n.i(this.f5940a);
        g(c6994qI);
        int iA = c6994qI.O(this) ? i.a(2, 1) : i.a(1, 1);
        Object obj2 = this.f5942c;
        kotlin.jvm.internal.l.e(obj2, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"p1\")] kotlin.Any?, @[ParameterName(name = \"c\")] androidx.compose.runtime.Composer, @[ParameterName(name = \"changed\")] kotlin.Int, kotlin.Any?>");
        J.d(3, obj2);
        Object objInvoke = ((p308oi.q) obj2).invoke(obj, c6994qI, Integer.valueOf(iA | i10));
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: H0.f
                @Override // p308oi.p
                public final Object invoke(Object obj3, Object obj4) {
                    ((Integer) obj4).intValue();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10) | 1;
                    this.f5929a.c(obj, (InterfaceC6988n) obj3, iM);
                    return Unit.f62964a;
                }
            };
        }
        return objInvoke;
    }

    public final Object d(String str, Boolean bool, N.d dVar, Object obj, Object obj2, InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(this.f5940a);
        g(c6994qI);
        int iA = c6994qI.O(this) ? i.a(2, 6) : i.a(1, 6);
        Object obj3 = this.f5942c;
        kotlin.jvm.internal.l.e(obj3, "null cannot be cast to non-null type kotlin.Function8<@[ParameterName(name = \"p1\")] kotlin.Any?, @[ParameterName(name = \"p2\")] kotlin.Any?, @[ParameterName(name = \"p3\")] kotlin.Any?, @[ParameterName(name = \"p4\")] kotlin.Any?, @[ParameterName(name = \"p5\")] kotlin.Any?, @[ParameterName(name = \"p6\")] kotlin.Any?, @[ParameterName(name = \"c\")] androidx.compose.runtime.Composer, @[ParameterName(name = \"changed\")] kotlin.Int, kotlin.Any?>");
        J.d(8, obj3);
        Object objJ = ((v) obj3).j(str, bool, dVar, obj, obj2, c6994qI, Integer.valueOf(i10 | iA));
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new g(this, str, bool, dVar, obj, obj2, i10);
        }
        return objJ;
    }

    public final Object f(InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(this.f5940a);
        g(c6994qI);
        int iA = i10 | (c6994qI.O(this) ? i.a(2, 0) : i.a(1, 0));
        Object obj = this.f5942c;
        kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type kotlin.Function2<@[ParameterName(name = \"c\")] androidx.compose.runtime.Composer, @[ParameterName(name = \"changed\")] kotlin.Int, kotlin.Any?>");
        J.d(2, obj);
        Object objInvoke = ((p308oi.p) obj).invoke(c6994qI, Integer.valueOf(iA));
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new a(2, this, h.class, "invoke", "invoke(Landroidx/compose/runtime/Composer;I)Ljava/lang/Object;", 8);
        }
        return objInvoke;
    }

    public final void g(InterfaceC6988n interfaceC6988n) {
        S0 s0W;
        if (!this.f5941b || (s0W = interfaceC6988n.w()) == null) {
            return;
        }
        interfaceC6988n.o(s0W);
        if (i.d(this.f5943d, s0W)) {
            this.f5943d = s0W;
            return;
        }
        ArrayList arrayList = this.f5944e;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList();
            this.f5944e = arrayList2;
            arrayList2.add(s0W);
            return;
        }
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (i.d((Q0) arrayList.get(i10), s0W)) {
                arrayList.set(i10, s0W);
                return;
            }
        }
        arrayList.add(s0W);
    }

    public final void h(InterfaceC2826f interfaceC2826f) {
        if (kotlin.jvm.internal.l.c(this.f5942c, interfaceC2826f)) {
            return;
        }
        boolean z10 = this.f5942c == null;
        this.f5942c = interfaceC2826f;
        if (z10 || !this.f5941b) {
            return;
        }
        Q0 q2 = this.f5943d;
        if (q2 != null) {
            q2.invalidate();
            this.f5943d = null;
        }
        ArrayList arrayList = this.f5944e;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((Q0) arrayList.get(i10)).invalidate();
            }
            arrayList.clear();
        }
    }

    @Override // p308oi.p
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return f((InterfaceC6988n) obj, ((Number) obj2).intValue());
    }

    @Override // p308oi.v
    public final /* bridge */ /* synthetic */ Object j(String str, Boolean bool, N.d dVar, Object obj, Object obj2, InterfaceC6988n interfaceC6988n, Integer num) {
        return d(str, bool, dVar, obj, obj2, interfaceC6988n, num.intValue());
    }

    @Override // p308oi.s
    public final /* bridge */ /* synthetic */ Object k(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return a(obj, obj2, obj3, (InterfaceC6988n) obj4, ((Number) obj5).intValue());
    }

    @Override // p308oi.q
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return c(obj, (InterfaceC6988n) obj2, ((Number) obj3).intValue());
    }

    @Override // p308oi.r
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        return b(obj, obj2, (InterfaceC6988n) obj3, ((Number) obj4).intValue());
    }
}
