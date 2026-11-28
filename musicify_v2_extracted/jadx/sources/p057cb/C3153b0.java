package p057cb;

import E1.M;
import F7.C1127f;
import F7.z;
import Gj.A;
import H0.h;
import I.A0;
import I.B0;
import I.C1239g;
import I.H0;
import J3.C1366x;
import K.C1523a0;
import K.C1565w;
import K.K0;
import K.U;
import M0.u;
import N5.P;
import N5.T;
import Nj.G;
import O0.i;
import O4.B;
import O4.C1810u;
import Rb.C1880i;
import Rb.n;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.C2086q;
import S.C2089s;
import S.C2099x;
import S.C2100x0;
import S.C2103z;
import S.O0;
import S.T0;
import S.Y0;
import S.w1;
import S.x1;
import Sb.C2219j3;
import Sb.C2244n0;
import Sb.C2250o;
import Sb.C2251o0;
import Sb.C2258p0;
import Sb.C2293u1;
import Sb.S0;
import U.C2403c;
import U.InterfaceC2404d;
import U.L;
import U.O;
import V.C2527s;
import V0.AbstractC2555v;
import V0.C2558y;
import V0.a0;
import Vb.C2565b0;
import android.net.Uri;
import android.view.View;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.apple.android.music.ui.modal.C4116p;
import com.google.android.exoplayer2.C;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p033b9.C3100n;
import p033b9.C3103q;
import p079db.a;
import p079db.b;
import p079db.c;
import p252m1.InterfaceC5434a0;
import p252m1.InterfaceC5453k;
import p268mh.C5525w;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p308oi.q;
import p446w0.C1;
import p446w0.C6483q5;
import p446w0.C6503t5;
import p446w0.C6522w3;
import p446w0.R1;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.D1;
import p506z0.E1;
import p506z0.F;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.J0;
import p506z0.V;
import p507z1.X;

/* JADX INFO: renamed from: cb.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C3153b0 {

    /* JADX INFO: renamed from: cb.b0$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.screens.SocialProfileEditScreenKt$EditProfileLoadedContent$1$1", f = "SocialProfileEditScreen.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f36903a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0<Boolean> f36904b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0<String> f36905c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, InterfaceC7000t0<Boolean> interfaceC7000t0, InterfaceC7000t0<String> interfaceC7000t1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f36903a = str;
            this.f36904b = interfaceC7000t0;
            this.f36905c = interfaceC7000t1;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f36903a, this.f36904b, this.f36905c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            String str = this.f36903a;
            if (str != null) {
                InterfaceC7000t0<Boolean> interfaceC7000t0 = this.f36904b;
                if (!interfaceC7000t0.getValue().booleanValue()) {
                    this.f36905c.setValue(str);
                    interfaceC7000t0.setValue(Boolean.TRUE);
                }
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: cb.b0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Uri f36906a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p079db.b f36907b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0<String> f36908c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0<String> f36909d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<Unit> f36910e;

        public b(Uri uri, p079db.b bVar, InterfaceC7000t0<String> interfaceC7000t0, InterfaceC7000t0<String> interfaceC7000t1, p308oi.a<Unit> aVar) {
            this.f36906a = uri;
            this.f36907b = bVar;
            this.f36908c = interfaceC7000t0;
            this.f36909d = interfaceC7000t1;
            this.f36910e = aVar;
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0046  */
        @Override // p308oi.q
        public final Unit invoke(InterfaceC2404d interfaceC2404d, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC2404d item = interfaceC2404d;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                InterfaceC7000t0<String> interfaceC7000t0 = this.f36908c;
                String value = interfaceC7000t0.getValue();
                InterfaceC7000t0<String> interfaceC7000t1 = this.f36909d;
                String value2 = interfaceC7000t1.getValue();
                Comparable comparable = this.f36906a;
                if (comparable == null) {
                    comparable = this.f36907b.f56692c;
                } else {
                    if (comparable.equals(Uri.EMPTY)) {
                        comparable = null;
                    }
                    if (comparable == null) {
                        comparable = this.f36907b.f56692c;
                    }
                }
                Comparable comparable2 = comparable;
                interfaceC6988n2.P(-960595139);
                boolean zO = interfaceC6988n2.O(interfaceC7000t0);
                Object objA = interfaceC6988n2.A();
                InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                if (zO || objA == c0912a) {
                    objA = new C3100n(interfaceC7000t0, 1);
                    interfaceC6988n2.t(objA);
                }
                p308oi.l lVar = (p308oi.l) objA;
                interfaceC6988n2.J();
                interfaceC6988n2.P(-960593473);
                boolean zO2 = interfaceC6988n2.O(interfaceC7000t1);
                Object objA2 = interfaceC6988n2.A();
                if (zO2 || objA2 == c0912a) {
                    objA2 = new C2565b0(interfaceC7000t1, 1);
                    interfaceC6988n2.t(objA2);
                }
                p308oi.l lVar2 = (p308oi.l) objA2;
                Object objC = A.b.c(interfaceC6988n2, -960590085);
                if (objC == c0912a) {
                    objC = new C3155c0(0);
                    interfaceC6988n2.t(objC);
                }
                interfaceC6988n2.J();
                C3197y.a(value, value2, comparable2, lVar, lVar2, this.f36910e, (p) objC, O0.g(O0.i.a.f14365a, M.f(interfaceC6988n2, R.dimen.margin_24), C3170k.f37033d), interfaceC6988n2, 1572864);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: cb.b0$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0<Boolean> f36911a;

        public c(InterfaceC7000t0<Boolean> interfaceC7000t0) {
            this.f36911a = interfaceC7000t0;
        }

        @Override // p308oi.q
        public final Unit invoke(InterfaceC2404d interfaceC2404d, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC2404d item = interfaceC2404d;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                String strS = O1.q.s(interfaceC6988n2, R.string.social_profile_privacy_everyone);
                String strS2 = O1.q.s(interfaceC6988n2, R.string.social_profile_privacy_everyone_subtitle);
                InterfaceC7000t0<Boolean> interfaceC7000t0 = this.f36911a;
                boolean z10 = !interfaceC7000t0.getValue().booleanValue();
                interfaceC6988n2.P(-960565051);
                boolean zO = interfaceC6988n2.O(interfaceC7000t0);
                Object objA = interfaceC6988n2.A();
                if (zO || objA == InterfaceC6988n.a.f86081a) {
                    objA = new C2527s(interfaceC7000t0, 1);
                    interfaceC6988n2.t(objA);
                }
                interfaceC6988n2.J();
                C3153b0.d(strS, strS2, z10, (p308oi.a) objA, interfaceC6988n2, 0);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: cb.b0$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0<Boolean> f36912a;

        public d(InterfaceC7000t0<Boolean> interfaceC7000t0) {
            this.f36912a = interfaceC7000t0;
        }

        @Override // p308oi.q
        public final Unit invoke(InterfaceC2404d interfaceC2404d, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC2404d item = interfaceC2404d;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                String strS = O1.q.s(interfaceC6988n2, R.string.social_profile_privacy_selected_people);
                String strS2 = O1.q.s(interfaceC6988n2, R.string.social_profile_privacy_selected_people_subtitle);
                InterfaceC7000t0<Boolean> interfaceC7000t0 = this.f36912a;
                boolean zBooleanValue = interfaceC7000t0.getValue().booleanValue();
                interfaceC6988n2.P(-960551708);
                boolean zO = interfaceC6988n2.O(interfaceC7000t0);
                Object objA = interfaceC6988n2.A();
                if (zO || objA == InterfaceC6988n.a.f86081a) {
                    objA = new B(interfaceC7000t0, 5);
                    interfaceC6988n2.t(objA);
                }
                interfaceC6988n2.J();
                C3153b0.d(strS, strS2, zBooleanValue, (p308oi.a) objA, interfaceC6988n2, 0);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: cb.b0$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements q<Boolean, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p079db.a f36913a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ M0.q<p079db.a> f36914b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f36915c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ S0 f36916d;

        public e(p079db.a aVar, M0.q<p079db.a> qVar, int i10, S0 s10) {
            this.f36913a = aVar;
            this.f36914b = qVar;
            this.f36915c = i10;
            this.f36916d = s10;
        }

        @Override // p308oi.q
        public final Unit invoke(Boolean bool, InterfaceC6988n interfaceC6988n, Integer num) {
            boolean zBooleanValue = bool.booleanValue();
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            if ((iIntValue & 6) == 0) {
                iIntValue |= interfaceC6988n2.c(zBooleanValue) ? 4 : 2;
            }
            if ((iIntValue & 19) == 18 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                interfaceC6988n2.P(-1035048866);
                long j10 = zBooleanValue ? ((p036bc.a) interfaceC6988n2.y(n.f17009d)).f35665x : C2558y.f23310h;
                interfaceC6988n2.J();
                boolean z10 = !zBooleanValue;
                interfaceC6988n2.P(-1035038038);
                M0.q<p079db.a> qVar = this.f36914b;
                boolean zO = interfaceC6988n2.O(qVar);
                int i10 = this.f36915c;
                boolean zE = zO | interfaceC6988n2.e(i10);
                p079db.a aVar = this.f36913a;
                boolean zO2 = zE | interfaceC6988n2.O(aVar);
                Object objA = interfaceC6988n2.A();
                if (zO2 || objA == InterfaceC6988n.a.f86081a) {
                    objA = new C3157d0(qVar, i10, aVar);
                    interfaceC6988n2.t(objA);
                }
                p308oi.a aVar2 = (p308oi.a) objA;
                interfaceC6988n2.J();
                O0.i.a aVar3 = O0.i.a.f14365a;
                String key = A.b.e("pl_", aVar.f56685a);
                S0 dragDropState = this.f36916d;
                kotlin.jvm.internal.l.g(dragDropState, "dragDropState");
                kotlin.jvm.internal.l.g(key, "key");
                C3153b0.g(this.f36913a, z10, aVar2, p173i1.M.b(aVar3, dragDropState, new C2244n0(dragDropState, key)), C1565w.b(aVar3, j10, a0.f23213a), interfaceC6988n2, 0);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: cb.b0$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0<Boolean> f36917a;

        public f(InterfaceC7000t0<Boolean> interfaceC7000t0) {
            this.f36917a = interfaceC7000t0;
        }

        @Override // p308oi.q
        public final Unit invoke(InterfaceC2404d interfaceC2404d, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC2404d item = interfaceC2404d;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                InterfaceC7000t0<Boolean> interfaceC7000t0 = this.f36917a;
                boolean zBooleanValue = interfaceC7000t0.getValue().booleanValue();
                interfaceC6988n2.P(-960496922);
                boolean zO = interfaceC6988n2.O(interfaceC7000t0);
                Object objA = interfaceC6988n2.A();
                if (zO || objA == InterfaceC6988n.a.f86081a) {
                    objA = new C3103q(interfaceC7000t0, 1);
                    interfaceC6988n2.t(objA);
                }
                interfaceC6988n2.J();
                C3153b0.h(zBooleanValue, (p308oi.l) objA, interfaceC6988n2, 0);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: cb.b0$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g implements q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<Unit> f36918a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0<Boolean> f36919b;

        public g(p308oi.a<Unit> aVar, InterfaceC7000t0<Boolean> interfaceC7000t0) {
            this.f36918a = aVar;
            this.f36919b = interfaceC7000t0;
        }

        @Override // p308oi.q
        public final Unit invoke(InterfaceC2404d interfaceC2404d, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC2404d item = interfaceC2404d;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                String strS = O1.q.s(interfaceC6988n2, R.string.social_profile_edit_delete_profile);
                E1 e10 = n.f17009d;
                long j10 = ((p036bc.a) interfaceC6988n2.y(e10)).f35651h;
                p140g8.a aVar = ((p036bc.g) interfaceC6988n2.y(n.f17010e)).l;
                long j11 = ((p036bc.a) interfaceC6988n2.y(e10)).l;
                O0.i.a aVar2 = O0.i.a.f14365a;
                interfaceC6988n2.P(-960478933);
                Object objA = interfaceC6988n2.A();
                if (objA == InterfaceC6988n.a.f86081a) {
                    objA = new C3159e0(this.f36919b, 0);
                    interfaceC6988n2.t(objA);
                }
                interfaceC6988n2.J();
                C2293u1.a(strS, this.f36918a, C2062f1.e(O0.f(U.c(aVar2, false, null, null, (p308oi.a) objA, 15), M.f(interfaceC6988n2, R.dimen.default_padding)), 1.0f), null, j11, j10, aVar, false, interfaceC6988n2, 0, BR.explanation);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: cb.b0$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class h implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<Unit> f36920a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<p079db.c, Unit> f36921b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ M0.q<p079db.a> f36922c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0<String> f36923d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0<String> f36924e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0<Boolean> f36925f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0<Boolean> f36926g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ p079db.b f36927h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ List<String> f36928j;

        public h(p308oi.a aVar, p308oi.l lVar, M0.q qVar, InterfaceC7000t0 interfaceC7000t0, InterfaceC7000t0 interfaceC7000t1, InterfaceC7000t0 interfaceC7000t2, InterfaceC7000t0 interfaceC7000t3, p079db.b bVar, List list) {
            this.f36920a = aVar;
            this.f36921b = lVar;
            this.f36922c = qVar;
            this.f36923d = interfaceC7000t0;
            this.f36924e = interfaceC7000t1;
            this.f36925f = interfaceC7000t2;
            this.f36926g = interfaceC7000t3;
            this.f36927h = bVar;
            this.f36928j = list;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                O0.i iVarA = C2086q.f18836a.a(O0.i.a.f14365a, O0.c.a.f14340b);
                interfaceC6988n2.P(-944919216);
                boolean zO = interfaceC6988n2.O(this.f36921b) | interfaceC6988n2.O(this.f36922c) | interfaceC6988n2.O(this.f36923d) | interfaceC6988n2.O(this.f36924e) | interfaceC6988n2.O(this.f36925f) | interfaceC6988n2.O(this.f36926g) | interfaceC6988n2.C(this.f36927h) | interfaceC6988n2.C(this.f36928j);
                Object objA = interfaceC6988n2.A();
                if (zO || objA == InterfaceC6988n.a.f86081a) {
                    final InterfaceC7000t0<String> interfaceC7000t0 = this.f36923d;
                    final InterfaceC7000t0<String> interfaceC7000t1 = this.f36924e;
                    final p308oi.l<p079db.c, Unit> lVar = this.f36921b;
                    final M0.q<p079db.a> qVar = this.f36922c;
                    final p079db.b bVar = this.f36927h;
                    final List<String> list = this.f36928j;
                    final InterfaceC7000t0<Boolean> interfaceC7000t2 = this.f36925f;
                    final InterfaceC7000t0<Boolean> interfaceC7000t3 = this.f36926g;
                    p308oi.a aVar = new p308oi.a() { // from class: cb.f0
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // p308oi.a
                        public final Object invoke() {
                            ArrayList arrayList = new ArrayList();
                            ListIterator listIterator = qVar.listIterator();
                            while (true) {
                                u uVar = (u) listIterator;
                                if (!uVar.hasNext()) {
                                    break;
                                }
                                Object next = uVar.next();
                                if (((a) next).f56689e) {
                                    arrayList.add(next);
                                }
                            }
                            ArrayList arrayList2 = new ArrayList(p042bi.p.A(arrayList, 10));
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                arrayList2.add(((a) it.next()).f56685a);
                            }
                            String string = A.k0((String) interfaceC7000t0.getValue()).toString();
                            String string2 = A.k0((String) interfaceC7000t1.getValue()).toString();
                            InterfaceC7000t0 interfaceC7000t4 = interfaceC7000t2;
                            boolean zBooleanValue = ((Boolean) interfaceC7000t4.getValue()).booleanValue();
                            InterfaceC7000t0 interfaceC7000t5 = interfaceC7000t3;
                            boolean zBooleanValue2 = ((Boolean) interfaceC7000t5.getValue()).booleanValue();
                            b bVar2 = bVar;
                            String str = bVar2.f56690a;
                            boolean z10 = true;
                            if (((Boolean) interfaceC7000t4.getValue()).booleanValue() == bVar2.f56693d) {
                                z10 = false;
                            }
                            lVar.invoke(new c(string, string2, zBooleanValue, arrayList2, zBooleanValue2, str, bVar2.f56691b, z10, !arrayList2.equals(list), ((Boolean) interfaceC7000t5.getValue()).booleanValue() != bVar2.f56695f));
                            return Unit.f62964a;
                        }
                    };
                    interfaceC6988n2.t(aVar);
                    objA = aVar;
                }
                interfaceC6988n2.J();
                C3153b0.c(this.f36920a, iVarA, (p308oi.a) objA, interfaceC6988n2, 0, 0);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: cb.b0$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class i implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<Unit> f36929a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0<Boolean> f36930b;

        public i(p308oi.a<Unit> aVar, InterfaceC7000t0<Boolean> interfaceC7000t0) {
            this.f36929a = aVar;
            this.f36930b = interfaceC7000t0;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                String strS = O1.q.s(interfaceC6988n2, R.string.social_profile_edit_delete_profile);
                long j10 = ((p036bc.a) interfaceC6988n2.y(n.f17009d)).f35651h;
                interfaceC6988n2.P(-1067549762);
                p308oi.a<Unit> aVar = this.f36929a;
                boolean zO = interfaceC6988n2.O(aVar);
                Object objA = interfaceC6988n2.A();
                if (zO || objA == InterfaceC6988n.a.f86081a) {
                    objA = new z(aVar, 1, this.f36930b);
                    interfaceC6988n2.t(objA);
                }
                interfaceC6988n2.J();
                p014ac.b.a(strS, (p308oi.a) objA, null, j10, null, interfaceC6988n2, 0, 20);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: cb.b0$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class j implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0<Boolean> f36931a;

        public j(InterfaceC7000t0<Boolean> interfaceC7000t0) {
            this.f36931a = interfaceC7000t0;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                String strS = O1.q.s(interfaceC6988n2, R.string.cancel);
                interfaceC6988n2.P(-1067540369);
                Object objA = interfaceC6988n2.A();
                if (objA == InterfaceC6988n.a.f86081a) {
                    objA = new C3163g0(this.f36931a, 0);
                    interfaceC6988n2.t(objA);
                }
                interfaceC6988n2.J();
                p014ac.b.a(strS, (p308oi.a) objA, null, 0L, null, interfaceC6988n2, 48, 28);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: cb.b0$k */
    /* JADX INFO: compiled from: MusicApp */
    public static final class k implements p308oi.l<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ U f36932a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ List f36933b;

        public k(U u9, List list) {
            this.f36932a = u9;
            this.f36933b = list;
        }

        @Override // p308oi.l
        public final Object invoke(Integer num) {
            int iIntValue = num.intValue();
            return this.f36932a.invoke(Integer.valueOf(iIntValue), this.f36933b.get(iIntValue));
        }
    }

    /* JADX INFO: renamed from: cb.b0$l */
    /* JADX INFO: compiled from: MusicApp */
    public static final class l implements p308oi.l<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ List f36934a;

        public l(List list) {
            this.f36934a = list;
        }

        @Override // p308oi.l
        public final Object invoke(Integer num) {
            this.f36934a.get(num.intValue());
            return null;
        }
    }

    /* JADX INFO: renamed from: cb.b0$m */
    /* JADX INFO: compiled from: MusicApp */
    public static final class m implements p308oi.r<InterfaceC2404d, Integer, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ List f36935a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ S0 f36936b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ M0.q f36937c;

        public m(List list, S0 s10, M0.q qVar) {
            this.f36935a = list;
            this.f36936b = s10;
            this.f36937c = qVar;
        }

        @Override // p308oi.r
        public final Unit invoke(InterfaceC2404d interfaceC2404d, Integer num, InterfaceC6988n interfaceC6988n, Integer num2) {
            int i10;
            InterfaceC2404d interfaceC2404d2 = interfaceC2404d;
            int iIntValue = num.intValue();
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue2 = num2.intValue();
            if ((iIntValue2 & 6) == 0) {
                i10 = (interfaceC6988n2.O(interfaceC2404d2) ? 4 : 2) | iIntValue2;
            } else {
                i10 = iIntValue2;
            }
            if ((iIntValue2 & 48) == 0) {
                i10 |= interfaceC6988n2.e(iIntValue) ? 32 : 16;
            }
            if (interfaceC6988n2.s(i10 & 1, (i10 & BR.forceLyricsButtonEnabled) != 146)) {
                p079db.a aVar = (p079db.a) this.f36935a.get(iIntValue);
                interfaceC6988n2.P(288062013);
                M0.q qVar = this.f36937c;
                S0 s10 = this.f36936b;
                C2258p0.a(interfaceC2404d2, s10, iIntValue + 5, null, H0.i.c(-1423711307, true, new e(aVar, qVar, iIntValue, s10), interfaceC6988n2), interfaceC6988n2, (i10 & 14) | 24576);
                interfaceC6988n2.J();
            } else {
                interfaceC6988n2.I();
            }
            return Unit.f62964a;
        }
    }

    public static final void a(final int i10, final O0.i iVar, final p308oi.a aVar, InterfaceC6988n interfaceC6988n) {
        int i11;
        C6994q c6994q;
        C6994q c6994qI = interfaceC6988n.i(-529332592);
        if ((i10 & 6) == 0) {
            i11 = i10 | (c6994qI.C(aVar) ? 4 : 2);
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(iVar) ? 32 : 16;
        }
        int i12 = i11;
        if ((i12 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            O0.i iVarF = O0.f(iVar, M.f(c6994qI, R.dimen.larger_margin));
            C2103z c2103zA = C2099x.a(C2057e.f18735e, O0.c.a.f14351n, c6994qI, 54);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarF, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            String strS = O1.q.s(c6994qI, R.string.userprofile_update_common_error_onboarding_title);
            E1 e10 = n.f17010e;
            X xD = ((p036bc.g) c6994qI.y(e10)).f35703f.d(c6994qI);
            E1 e11 = n.f17009d;
            S5.b(strS, null, ((p036bc.a) c6994qI.y(e11)).f35667z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, xD, c6994qI, 0, 0, 131066);
            O0.i.a aVar3 = O0.i.a.f14365a;
            M.c(C2062f1.f(aVar3, M.f(c6994qI, R.dimen.list_bottom_padding_small)), c6994qI);
            S5.b(O1.q.s(c6994qI, R.string.userprofile_update_common_error_onboarding_body), null, ((p036bc.a) c6994qI.y(e11)).f35614A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) c6994qI.y(e10)).f35716t.d(c6994qI), c6994qI, 0, 0, 131066);
            M.c(C2062f1.f(aVar3, M.f(c6994qI, R.dimen.list_bottom_padding_small)), c6994qI);
            String strS2 = O1.q.s(c6994qI, R.string.connection_loss_btn_text);
            X xD2 = ((p036bc.g) c6994qI.y(e10)).f35716t.d(c6994qI);
            long jA = p411u1.a.a(c6994qI, R.color.color_primary);
            c6994qI.P(-1382934087);
            boolean z10 = (i12 & 14) == 4;
            Object objA = c6994qI.A();
            if (z10 || objA == InterfaceC6988n.a.f86081a) {
                objA = new C2219j3(1, aVar);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            S5.b(strS2, U.c(aVar3, false, null, null, (p308oi.a) objA, 15), jA, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, xD2, c6994qI, 0, 0, 131064);
            c6994q = c6994qI;
            c6994q.Y(true);
        }
        p506z0.S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: cb.S
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    p308oi.a aVar4 = aVar;
                    C3153b0.a(iM, iVar, aVar4, (InterfaceC6988n) obj);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void b(final p079db.b bVar, final Uri uri, final String str, final p308oi.a<Unit> aVar, final p308oi.a<Unit> aVar2, final p308oi.l<? super p079db.c, Unit> lVar, p308oi.a<Unit> aVar3, InterfaceC6988n interfaceC6988n, final int i10) {
        InterfaceC7000t0 interfaceC7000t0;
        int i11;
        final InterfaceC7000t0 interfaceC7000t1;
        Object obj;
        final InterfaceC7000t0 interfaceC7000t2;
        final M0.q qVar;
        final InterfaceC7000t0 interfaceC7000t3;
        O0.i.a aVar4;
        final InterfaceC7000t0 interfaceC7000t4;
        final p308oi.a<Unit> aVar5;
        C6994q c6994q;
        boolean z10;
        int i12 = 3;
        C6994q c6994qI = interfaceC6988n.i(-1296706429);
        int i13 = (i10 & 6) == 0 ? (c6994qI.C(bVar) ? 4 : 2) | i10 : i10;
        if ((i10 & 48) == 0) {
            i13 |= c6994qI.C(uri) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i13 |= c6994qI.O(str) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i13 |= c6994qI.C(aVar) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i13 |= c6994qI.C(aVar2) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i10 & 196608) == 0) {
            i13 |= c6994qI.C(lVar) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((i10 & 1572864) == 0) {
            i13 |= c6994qI.C(aVar3) ? 1048576 : 524288;
        }
        if ((i13 & 599187) == 599186 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
            aVar5 = aVar3;
        } else {
            Object[] objArr = {bVar};
            c6994qI.P(-230050927);
            boolean zC = c6994qI.C(bVar);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zC || objA == c0912a) {
                objA = new K0(bVar, i12);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            final InterfaceC7000t0 interfaceC7000t5 = (InterfaceC7000t0) L0.d.d(objArr, (p308oi.a) objA, c6994qI, 0);
            Object[] objArr2 = {bVar};
            c6994qI.P(-230048653);
            boolean zC2 = c6994qI.C(bVar);
            Object objA2 = c6994qI.A();
            if (zC2 || objA2 == c0912a) {
                objA2 = new F7.m(bVar, i12);
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            InterfaceC7000t0 interfaceC7000t6 = (InterfaceC7000t0) L0.d.d(objArr2, (p308oi.a) objA2, c6994qI, 0);
            Object[] objArr3 = {bVar};
            c6994qI.P(-230046218);
            boolean zC3 = c6994qI.C(bVar);
            Object objA3 = c6994qI.A();
            if (zC3 || objA3 == c0912a) {
                objA3 = new F7.n(bVar, 2);
                c6994qI.t(objA3);
            }
            c6994qI.Y(false);
            InterfaceC7000t0 interfaceC7000t7 = (InterfaceC7000t0) L0.d.d(objArr3, (p308oi.a) objA3, c6994qI, 0);
            Object[] objArr4 = {str};
            c6994qI.P(-230037395);
            Object objA4 = c6994qI.A();
            if (objA4 == c0912a) {
                objA4 = new Rb.j(4);
                c6994qI.t(objA4);
            }
            c6994qI.Y(false);
            InterfaceC7000t0 interfaceC7000t8 = (InterfaceC7000t0) L0.d.d(objArr4, (p308oi.a) objA4, c6994qI, 48);
            c6994qI.P(-230035268);
            boolean zO = ((i13 & 896) == 256) | c6994qI.O(interfaceC7000t8) | c6994qI.O(interfaceC7000t6);
            Object objA5 = c6994qI.A();
            if (zO || objA5 == c0912a) {
                objA5 = new a(str, interfaceC7000t8, interfaceC7000t6, null);
                c6994qI.t(objA5);
            }
            c6994qI.Y(false);
            V.g(str, (p) objA5, c6994qI);
            Object[] objArr5 = {bVar};
            c6994qI.P(-230028454);
            boolean zC4 = c6994qI.C(bVar);
            Object objA6 = c6994qI.A();
            if (zC4 || objA6 == c0912a) {
                objA6 = new P(bVar, 3);
                c6994qI.t(objA6);
            }
            int i14 = 0;
            c6994qI.Y(false);
            InterfaceC7000t0 interfaceC7000t9 = (InterfaceC7000t0) L0.d.d(objArr5, (p308oi.a) objA6, c6994qI, 0);
            Object[] objArr6 = {bVar};
            c6994qI.P(-230024093);
            Object objA7 = c6994qI.A();
            if (objA7 == c0912a) {
                objA7 = new Q(i14);
                c6994qI.t(objA7);
            }
            p pVar = (p) objA7;
            Object objD = J3.C.d(-230022833, c6994qI, false);
            if (objD == c0912a) {
                objD = new Q9.k(4);
                c6994qI.t(objD);
            }
            c6994qI.Y(false);
            L0.u uVarQ = L0.a.q((p308oi.l) objD, pVar);
            c6994qI.P(-230021413);
            boolean zC5 = c6994qI.C(bVar);
            Object objA8 = c6994qI.A();
            if (zC5 || objA8 == c0912a) {
                objA8 = new T(bVar, 2);
                c6994qI.t(objA8);
            }
            c6994qI.Y(false);
            M0.q qVar2 = (M0.q) L0.d.b(objArr6, uVarQ, (p308oi.a) objA8, c6994qI, 0);
            c6994qI.P(-230019242);
            Object objA9 = c6994qI.A();
            if (objA9 == c0912a) {
                objA9 = C4.f.h(Boolean.FALSE);
                c6994qI.t(objA9);
            }
            InterfaceC7000t0 interfaceC7000t10 = (InterfaceC7000t0) objA9;
            c6994qI.Y(false);
            c6994qI.P(-230017190);
            boolean zO2 = c6994qI.O(bVar);
            Object objA10 = c6994qI.A();
            if (zO2 || objA10 == c0912a) {
                List<p079db.a> list = bVar.f56694e;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    InterfaceC7000t0 interfaceC7000t11 = interfaceC7000t10;
                    int i15 = i13;
                    if (((p079db.a) obj2).f56689e) {
                        arrayList.add(obj2);
                    }
                    interfaceC7000t10 = interfaceC7000t11;
                    i13 = i15;
                }
                interfaceC7000t0 = interfaceC7000t10;
                i11 = i13;
                ArrayList arrayList2 = new ArrayList(p042bi.p.A(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((p079db.a) it.next()).f56685a);
                }
                c6994qI.t(arrayList2);
                objA10 = arrayList2;
            } else {
                interfaceC7000t0 = interfaceC7000t10;
                i11 = i13;
            }
            List list2 = (List) objA10;
            c6994qI.Y(false);
            L lazyListState = O.a(0, c6994qI, 3);
            c6994qI.P(-229986757);
            boolean zO3 = c6994qI.O(qVar2);
            Object objA11 = c6994qI.A();
            if (zO3 || objA11 == c0912a) {
                objA11 = new Q9.p(qVar2, 1);
                c6994qI.t(objA11);
            }
            p onMove = (p) objA11;
            Object objD2 = J3.C.d(-229979818, c6994qI, false);
            if (objD2 == c0912a) {
                objD2 = new C1523a0(5);
                c6994qI.t(objD2);
            }
            p308oi.l onMoveStart = (p308oi.l) objD2;
            Object objD3 = J3.C.d(-229979050, c6994qI, false);
            if (objD3 == c0912a) {
                objD3 = new H0(3);
                c6994qI.t(objD3);
            }
            p308oi.l onMoveEnd = (p308oi.l) objD3;
            c6994qI.Y(false);
            kotlin.jvm.internal.l.g(lazyListState, "lazyListState");
            kotlin.jvm.internal.l.g(onMove, "onMove");
            kotlin.jvm.internal.l.g(onMoveStart, "onMoveStart");
            kotlin.jvm.internal.l.g(onMoveEnd, "onMoveEnd");
            c6994qI.P(434702195);
            Object objA12 = c6994qI.A();
            if (objA12 == c0912a) {
                objA12 = B0.f(c6994qI.p(), c6994qI);
            }
            G g10 = (G) objA12;
            c6994qI.P(-1001802344);
            boolean zO4 = c6994qI.O(lazyListState) | c6994qI.O(null) | c6994qI.O(null);
            Object objA13 = c6994qI.A();
            if (zO4 || objA13 == c0912a) {
                objA13 = new S0(lazyListState, g10, onMove, onMoveStart, onMoveEnd);
                c6994qI.t(objA13);
            }
            final S0 s10 = (S0) objA13;
            c6994qI.Y(false);
            c6994qI.P(-1001792635);
            boolean zC6 = c6994qI.C(s10) | c6994qI.O(lazyListState);
            Object objA14 = c6994qI.A();
            if (zC6 || objA14 == c0912a) {
                objA14 = new C2251o0(s10, lazyListState, null);
                c6994qI.t(objA14);
            }
            c6994qI.Y(false);
            V.g(s10, (p) objA14, c6994qI);
            c6994qI.Y(false);
            c6994qI.P(-229977883);
            Object objA15 = c6994qI.A();
            if (objA15 == c0912a) {
                objA15 = C4.f.f(new Y(lazyListState, 0));
                c6994qI.t(objA15);
            }
            c6994qI.Y(false);
            D1 d1B = C1239g.b(((Boolean) ((D1) objA15).getValue()).booleanValue() ? 1.0f : 0.0f, null, "toolbarGradientAlpha", c6994qI, 3072, 22);
            O0.i.a aVar6 = O0.i.a.f14365a;
            O0.i iVarD = C2062f1.d(aVar6, 1.0f);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarD, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar7 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar7);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            C2086q c2086q = C2086q.f18836a;
            C5525w c5525wM = Gj.f.m(c6994qI);
            float f10 = C3170k.f37031b;
            WeakHashMap<View, w1> weakHashMap = w1.f18866x;
            T0 t0B = O0.b(0.0f, f10, 0.0f, x1.b(w1.a.c(c6994qI).f18873g, c6994qI).a(), 5);
            O0.i iVarK = Gj.f.k(C2062f1.d(aVar6, 1.0f), c5525wM, 0.0f, 6);
            c6994qI.P(-1067724166);
            boolean zO5 = ((i11 & 57344) == 16384) | c6994qI.O(interfaceC7000t5) | c6994qI.O(interfaceC7000t6) | c6994qI.C(uri) | c6994qI.C(bVar) | c6994qI.O(interfaceC7000t7) | c6994qI.O(qVar2) | c6994qI.C(s10) | c6994qI.O(interfaceC7000t9) | ((i11 & 3670016) == 1048576);
            Object objA16 = c6994qI.A();
            if (zO5 || objA16 == c0912a) {
                interfaceC7000t1 = interfaceC7000t9;
                interfaceC7000t2 = interfaceC7000t6;
                qVar = qVar2;
                interfaceC7000t3 = interfaceC7000t7;
                aVar4 = aVar6;
                interfaceC7000t4 = interfaceC7000t0;
                aVar5 = aVar3;
                c6994q = c6994qI;
                obj = new p308oi.l() { // from class: cb.Z
                    @Override // p308oi.l
                    public final Object invoke(Object obj3) {
                        U.E LazyColumn = (U.E) obj3;
                        l.g(LazyColumn, "$this$LazyColumn");
                        U.E.f(LazyColumn, "profile", new h(-1942788642, new C3153b0.b(uri, bVar, interfaceC7000t5, interfaceC7000t2, aVar2), true), 2);
                        U.E.f(LazyColumn, "who_header", C3156d.f36948a, 2);
                        InterfaceC7000t0 interfaceC7000t12 = interfaceC7000t3;
                        U.E.f(LazyColumn, "privacy_everyone", new h(2032982294, new C3153b0.c(interfaceC7000t12), true), 2);
                        U.E.f(LazyColumn, "privacy_approve", new h(-1036319209, new C3153b0.d(interfaceC7000t12), true), 2);
                        U.E.f(LazyColumn, "playlists_header", C3156d.f36949b, 2);
                        U u9 = new U(0);
                        M0.q qVar3 = qVar;
                        LazyColumn.b(qVar3.size(), new C3153b0.k(u9, qVar3), new C3153b0.l(qVar3), new h(2039820996, new C3153b0.m(qVar3, s10, qVar3), true));
                        U.E.f(LazyColumn, "show_header", C3156d.f36950c, 2);
                        U.E.f(LazyColumn, "show_toggle", new h(-1654289126, new C3153b0.f(interfaceC7000t1), true), 2);
                        U.E.f(LazyColumn, "delete", new h(-428623333, new C3153b0.g(aVar5, interfaceC7000t4), true), 2);
                        return Unit.f62964a;
                    }
                };
                c6994q.t(obj);
            } else {
                interfaceC7000t2 = interfaceC7000t6;
                qVar = qVar2;
                interfaceC7000t3 = interfaceC7000t7;
                aVar5 = aVar3;
                c6994q = c6994qI;
                aVar4 = aVar6;
                interfaceC7000t1 = interfaceC7000t9;
                obj = objA16;
                interfaceC7000t4 = interfaceC7000t0;
            }
            c6994q.Y(false);
            C2403c.a(iVarK, lazyListState, t0B, null, null, null, false, null, (p308oi.l) obj, c6994q, 0, 504);
            C2076l.a(C1565w.a(R6.b.d(C2062f1.f(Gj.f.k(C2062f1.e(c2086q.a(aVar4, O0.c.a.f14340b), 1.0f), c5525wM, 0.0f, 6), C3170k.f37032c), ((Number) d1B.getValue()).floatValue()), AbstractC2555v.a.g(p042bi.o.t(new C2558y(p411u1.a.a(c6994q, R.color.background_color_layer1)), new C2558y(C2558y.f23310h)), 0.0f, 0.0f, 14), null, 6), c6994q, 0);
            F.a(n.f17007b.b(c5525wM), H0.i.c(919244233, true, new h(aVar, lVar, qVar, interfaceC7000t5, interfaceC7000t2, interfaceC7000t3, interfaceC7000t1, bVar, list2), c6994q), c6994q, 56);
            c6994q.Y(true);
            if (((Boolean) interfaceC7000t4.getValue()).booleanValue()) {
                c6994q.P(-229792208);
                Object objA17 = c6994q.A();
                if (objA17 == c0912a) {
                    z10 = true;
                    objA17 = new C1810u(interfaceC7000t4, 1 == true ? 1 : 0);
                    c6994q.t(objA17);
                } else {
                    z10 = true;
                }
                c6994q.Y(false);
                C4116p.a((p308oi.a) objA17, H0.i.c(-833643018, z10, new i(aVar5, interfaceC7000t4), c6994q), null, H0.i.c(-2147472904, z10, new j(interfaceC7000t4), c6994q), C3156d.f36951d, C3156d.f36952e, c6994q, 224310, 4);
            }
        }
        p506z0.S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            final p308oi.a<Unit> aVar8 = aVar5;
            s0A0.f85921d = new p() { // from class: cb.a0
                @Override // p308oi.p
                public final Object invoke(Object obj3, Object obj4) {
                    ((Integer) obj4).intValue();
                    C3153b0.b(bVar, uri, str, aVar, aVar2, lVar, aVar8, (InterfaceC6988n) obj3, o.m(i10 | 1));
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003c  */
    /* JADX WARN: Code duplicated, block: B:25:0x0041  */
    /* JADX WARN: Code duplicated, block: B:27:0x0045  */
    /* JADX WARN: Code duplicated, block: B:29:0x004d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0050  */
    /* JADX WARN: Code duplicated, block: B:34:0x0059  */
    /* JADX WARN: Code duplicated, block: B:38:0x0066  */
    /* JADX WARN: Code duplicated, block: B:40:0x006a  */
    /* JADX WARN: Code duplicated, block: B:42:0x006d  */
    /* JADX WARN: Code duplicated, block: B:43:0x006f  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:51:0x0106  */
    /* JADX WARN: Code duplicated, block: B:54:0x011c  */
    /* JADX WARN: Code duplicated, block: B:55:0x0153  */
    /* JADX WARN: Code duplicated, block: B:59:0x0163  */
    /* JADX WARN: Code duplicated, block: B:61:? A[RETURN, SYNTHETIC] */
    public static final void c(p308oi.a<Unit> aVar, O0.i iVar, p308oi.a<Unit> aVar2, InterfaceC6988n interfaceC6988n, int i10, int i11) {
        int i12;
        O0.i iVar2;
        int i13;
        p308oi.a<Unit> aVar3;
        int i14;
        O0.i.a aVar4;
        p308oi.a<Unit> aVar5;
        E.a aVar6;
        Ba.C c10;
        E1 e10;
        p308oi.a<Unit> aVar7;
        p308oi.a<Unit> aVar8;
        p506z0.S0 s0A0;
        C6994q c6994qI = interfaceC6988n.i(-2096013803);
        if ((i10 & 6) == 0) {
            i12 = (c6994qI.C(aVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i15 = i11 & 2;
        if (i15 == 0) {
            if ((i10 & 48) == 0) {
                iVar2 = iVar;
                i12 |= c6994qI.O(iVar2) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 != 0) {
                if ((i10 & BR.showDescription) == 0) {
                    aVar3 = aVar2;
                    if (c6994qI.C(aVar3)) {
                        i14 = 256;
                    } else {
                        i14 = 128;
                    }
                    i12 |= i14;
                }
                if ((i12 & BR.forceLyricsButtonEnabled) == 146 || !c6994qI.j()) {
                    aVar4 = O0.i.a.f14365a;
                    if (i15 != 0) {
                        iVar2 = aVar4;
                    }
                    if (i13 != 0) {
                        aVar5 = null;
                    } else {
                        aVar5 = aVar3;
                    }
                    O0.i iVarF = O0.f(C2062f1.e(iVar2, 1.0f), C3170k.f37030a);
                    C2047a1 c2047a1A = Y0.a(C2057e.f18731a, O0.c.a.f14349k, c6994qI, 48);
                    int iHashCode = Long.hashCode(c6994qI.f86140T);
                    J0 j0T = c6994qI.T();
                    O0.i iVarC = O0.h.c(iVarF, c6994qI);
                    InterfaceC5563g.f66765I.getClass();
                    aVar6 = InterfaceC5563g.a.f66767b;
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar6);
                    } else {
                        c6994qI.r();
                    }
                    H1.c(c2047a1A, InterfaceC5563g.a.f66771f, c6994qI);
                    H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
                    H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                    H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                    H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
                    c10 = Ba.C.f988a;
                    e10 = n.f17008c;
                    c10.f(C2062f1.n(aVar4, ((p036bc.l) c6994qI.y(e10)).f35834t), null, O1.q.s(c6994qI, R.string.cancel), p411u1.f.b(R.drawable.navbar_close, c6994qI, 54), null, aVar, c6994qI, ((i12 << 15) & 458752) | 1572864, 18);
                    if (1.0f <= 0.0d) {
                        T.a.a("invalid weight; must be greater than zero");
                    }
                    M.c(new C2100x0(1.0f, true), c6994qI);
                    c6994qI.P(990647308);
                    if (aVar5 != null) {
                        aVar7 = aVar5;
                        c10.f(C2062f1.n(aVar4, ((p036bc.l) c6994qI.y(e10)).f35834t), null, O1.q.s(c6994qI, R.string.done), p411u1.f.b(R.drawable.ic_checkmark_circle_fill, c6994qI, 54), new C2558y(C2558y.f23311i), aVar7, c6994qI, ((i12 << 9) & 458752) | 1597440, 2);
                    } else {
                        aVar7 = aVar5;
                    }
                    c6994qI.Y(false);
                    c6994qI.Y(true);
                    aVar8 = aVar7;
                } else {
                    c6994qI.I();
                    aVar8 = aVar3;
                }
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new C2089s(aVar, iVar2, aVar8, i10, i11);
                }
            }
            i12 |= BR.showDescription;
            aVar3 = aVar2;
            if ((i12 & BR.forceLyricsButtonEnabled) == 146) {
                aVar4 = O0.i.a.f14365a;
                if (i15 != 0) {
                    iVar2 = aVar4;
                }
                if (i13 != 0) {
                    aVar5 = null;
                } else {
                    aVar5 = aVar3;
                }
                O0.i iVarF2 = O0.f(C2062f1.e(iVar2, 1.0f), C3170k.f37030a);
                C2047a1 c2047a1A2 = Y0.a(C2057e.f18731a, O0.c.a.f14349k, c6994qI, 48);
                int iHashCode2 = Long.hashCode(c6994qI.f86140T);
                J0 j0T2 = c6994qI.T();
                O0.i iVarC2 = O0.h.c(iVarF2, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                aVar6 = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar6);
                } else {
                    c6994qI.r();
                }
                H1.c(c2047a1A2, InterfaceC5563g.a.f66771f, c6994qI);
                H1.c(j0T2, InterfaceC5563g.a.f66770e, c6994qI);
                H1.a(c6994qI, Integer.valueOf(iHashCode2), InterfaceC5563g.a.f66772g);
                H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                H1.c(iVarC2, InterfaceC5563g.a.f66769d, c6994qI);
                c10 = Ba.C.f988a;
                e10 = n.f17008c;
                c10.f(C2062f1.n(aVar4, ((p036bc.l) c6994qI.y(e10)).f35834t), null, O1.q.s(c6994qI, R.string.cancel), p411u1.f.b(R.drawable.navbar_close, c6994qI, 54), null, aVar, c6994qI, ((i12 << 15) & 458752) | 1572864, 18);
                if (1.0f <= 0.0d) {
                    T.a.a("invalid weight; must be greater than zero");
                }
                M.c(new C2100x0(1.0f, true), c6994qI);
                c6994qI.P(990647308);
                if (aVar5 != null) {
                    aVar7 = aVar5;
                    c10.f(C2062f1.n(aVar4, ((p036bc.l) c6994qI.y(e10)).f35834t), null, O1.q.s(c6994qI, R.string.done), p411u1.f.b(R.drawable.ic_checkmark_circle_fill, c6994qI, 54), new C2558y(C2558y.f23311i), aVar7, c6994qI, ((i12 << 9) & 458752) | 1597440, 2);
                } else {
                    aVar7 = aVar5;
                }
                c6994qI.Y(false);
                c6994qI.Y(true);
                aVar8 = aVar7;
            } else {
                aVar4 = O0.i.a.f14365a;
                if (i15 != 0) {
                    iVar2 = aVar4;
                }
                if (i13 != 0) {
                    aVar5 = null;
                } else {
                    aVar5 = aVar3;
                }
                O0.i iVarF3 = O0.f(C2062f1.e(iVar2, 1.0f), C3170k.f37030a);
                C2047a1 c2047a1A3 = Y0.a(C2057e.f18731a, O0.c.a.f14349k, c6994qI, 48);
                int iHashCode3 = Long.hashCode(c6994qI.f86140T);
                J0 j0T3 = c6994qI.T();
                O0.i iVarC3 = O0.h.c(iVarF3, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                aVar6 = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar6);
                } else {
                    c6994qI.r();
                }
                H1.c(c2047a1A3, InterfaceC5563g.a.f66771f, c6994qI);
                H1.c(j0T3, InterfaceC5563g.a.f66770e, c6994qI);
                H1.a(c6994qI, Integer.valueOf(iHashCode3), InterfaceC5563g.a.f66772g);
                H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                H1.c(iVarC3, InterfaceC5563g.a.f66769d, c6994qI);
                c10 = Ba.C.f988a;
                e10 = n.f17008c;
                c10.f(C2062f1.n(aVar4, ((p036bc.l) c6994qI.y(e10)).f35834t), null, O1.q.s(c6994qI, R.string.cancel), p411u1.f.b(R.drawable.navbar_close, c6994qI, 54), null, aVar, c6994qI, ((i12 << 15) & 458752) | 1572864, 18);
                if (1.0f <= 0.0d) {
                    T.a.a("invalid weight; must be greater than zero");
                }
                M.c(new C2100x0(1.0f, true), c6994qI);
                c6994qI.P(990647308);
                if (aVar5 != null) {
                    aVar7 = aVar5;
                    c10.f(C2062f1.n(aVar4, ((p036bc.l) c6994qI.y(e10)).f35834t), null, O1.q.s(c6994qI, R.string.done), p411u1.f.b(R.drawable.ic_checkmark_circle_fill, c6994qI, 54), new C2558y(C2558y.f23311i), aVar7, c6994qI, ((i12 << 9) & 458752) | 1597440, 2);
                } else {
                    aVar7 = aVar5;
                }
                c6994qI.Y(false);
                c6994qI.Y(true);
                aVar8 = aVar7;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new C2089s(aVar, iVar2, aVar8, i10, i11);
            }
        }
        i12 |= 48;
        iVar2 = iVar;
        i13 = i11 & 4;
        if (i13 != 0) {
            if ((i10 & BR.showDescription) == 0) {
                aVar3 = aVar2;
                if (c6994qI.C(aVar3)) {
                    i14 = 256;
                } else {
                    i14 = 128;
                }
                i12 |= i14;
            }
            if ((i12 & BR.forceLyricsButtonEnabled) == 146) {
                aVar4 = O0.i.a.f14365a;
                if (i15 != 0) {
                    iVar2 = aVar4;
                }
                if (i13 != 0) {
                    aVar5 = null;
                } else {
                    aVar5 = aVar3;
                }
                O0.i iVarF4 = O0.f(C2062f1.e(iVar2, 1.0f), C3170k.f37030a);
                C2047a1 c2047a1A4 = Y0.a(C2057e.f18731a, O0.c.a.f14349k, c6994qI, 48);
                int iHashCode4 = Long.hashCode(c6994qI.f86140T);
                J0 j0T4 = c6994qI.T();
                O0.i iVarC4 = O0.h.c(iVarF4, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                aVar6 = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar6);
                } else {
                    c6994qI.r();
                }
                H1.c(c2047a1A4, InterfaceC5563g.a.f66771f, c6994qI);
                H1.c(j0T4, InterfaceC5563g.a.f66770e, c6994qI);
                H1.a(c6994qI, Integer.valueOf(iHashCode4), InterfaceC5563g.a.f66772g);
                H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                H1.c(iVarC4, InterfaceC5563g.a.f66769d, c6994qI);
                c10 = Ba.C.f988a;
                e10 = n.f17008c;
                c10.f(C2062f1.n(aVar4, ((p036bc.l) c6994qI.y(e10)).f35834t), null, O1.q.s(c6994qI, R.string.cancel), p411u1.f.b(R.drawable.navbar_close, c6994qI, 54), null, aVar, c6994qI, ((i12 << 15) & 458752) | 1572864, 18);
                if (1.0f <= 0.0d) {
                    T.a.a("invalid weight; must be greater than zero");
                }
                M.c(new C2100x0(1.0f, true), c6994qI);
                c6994qI.P(990647308);
                if (aVar5 != null) {
                    aVar7 = aVar5;
                    c10.f(C2062f1.n(aVar4, ((p036bc.l) c6994qI.y(e10)).f35834t), null, O1.q.s(c6994qI, R.string.done), p411u1.f.b(R.drawable.ic_checkmark_circle_fill, c6994qI, 54), new C2558y(C2558y.f23311i), aVar7, c6994qI, ((i12 << 9) & 458752) | 1597440, 2);
                } else {
                    aVar7 = aVar5;
                }
                c6994qI.Y(false);
                c6994qI.Y(true);
                aVar8 = aVar7;
            } else {
                aVar4 = O0.i.a.f14365a;
                if (i15 != 0) {
                    iVar2 = aVar4;
                }
                if (i13 != 0) {
                    aVar5 = null;
                } else {
                    aVar5 = aVar3;
                }
                O0.i iVarF5 = O0.f(C2062f1.e(iVar2, 1.0f), C3170k.f37030a);
                C2047a1 c2047a1A5 = Y0.a(C2057e.f18731a, O0.c.a.f14349k, c6994qI, 48);
                int iHashCode5 = Long.hashCode(c6994qI.f86140T);
                J0 j0T5 = c6994qI.T();
                O0.i iVarC5 = O0.h.c(iVarF5, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                aVar6 = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar6);
                } else {
                    c6994qI.r();
                }
                H1.c(c2047a1A5, InterfaceC5563g.a.f66771f, c6994qI);
                H1.c(j0T5, InterfaceC5563g.a.f66770e, c6994qI);
                H1.a(c6994qI, Integer.valueOf(iHashCode5), InterfaceC5563g.a.f66772g);
                H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                H1.c(iVarC5, InterfaceC5563g.a.f66769d, c6994qI);
                c10 = Ba.C.f988a;
                e10 = n.f17008c;
                c10.f(C2062f1.n(aVar4, ((p036bc.l) c6994qI.y(e10)).f35834t), null, O1.q.s(c6994qI, R.string.cancel), p411u1.f.b(R.drawable.navbar_close, c6994qI, 54), null, aVar, c6994qI, ((i12 << 15) & 458752) | 1572864, 18);
                if (1.0f <= 0.0d) {
                    T.a.a("invalid weight; must be greater than zero");
                }
                M.c(new C2100x0(1.0f, true), c6994qI);
                c6994qI.P(990647308);
                if (aVar5 != null) {
                    aVar7 = aVar5;
                    c10.f(C2062f1.n(aVar4, ((p036bc.l) c6994qI.y(e10)).f35834t), null, O1.q.s(c6994qI, R.string.done), p411u1.f.b(R.drawable.ic_checkmark_circle_fill, c6994qI, 54), new C2558y(C2558y.f23311i), aVar7, c6994qI, ((i12 << 9) & 458752) | 1597440, 2);
                } else {
                    aVar7 = aVar5;
                }
                c6994qI.Y(false);
                c6994qI.Y(true);
                aVar8 = aVar7;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new C2089s(aVar, iVar2, aVar8, i10, i11);
            }
        }
        i12 |= BR.showDescription;
        aVar3 = aVar2;
        if ((i12 & BR.forceLyricsButtonEnabled) == 146) {
            aVar4 = O0.i.a.f14365a;
            if (i15 != 0) {
                iVar2 = aVar4;
            }
            if (i13 != 0) {
                aVar5 = null;
            } else {
                aVar5 = aVar3;
            }
            O0.i iVarF6 = O0.f(C2062f1.e(iVar2, 1.0f), C3170k.f37030a);
            C2047a1 c2047a1A6 = Y0.a(C2057e.f18731a, O0.c.a.f14349k, c6994qI, 48);
            int iHashCode6 = Long.hashCode(c6994qI.f86140T);
            J0 j0T6 = c6994qI.T();
            O0.i iVarC6 = O0.h.c(iVarF6, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            aVar6 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar6);
            } else {
                c6994qI.r();
            }
            H1.c(c2047a1A6, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T6, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode6), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC6, InterfaceC5563g.a.f66769d, c6994qI);
            c10 = Ba.C.f988a;
            e10 = n.f17008c;
            c10.f(C2062f1.n(aVar4, ((p036bc.l) c6994qI.y(e10)).f35834t), null, O1.q.s(c6994qI, R.string.cancel), p411u1.f.b(R.drawable.navbar_close, c6994qI, 54), null, aVar, c6994qI, ((i12 << 15) & 458752) | 1572864, 18);
            if (1.0f <= 0.0d) {
                T.a.a("invalid weight; must be greater than zero");
            }
            M.c(new C2100x0(1.0f, true), c6994qI);
            c6994qI.P(990647308);
            if (aVar5 != null) {
                aVar7 = aVar5;
                c10.f(C2062f1.n(aVar4, ((p036bc.l) c6994qI.y(e10)).f35834t), null, O1.q.s(c6994qI, R.string.done), p411u1.f.b(R.drawable.ic_checkmark_circle_fill, c6994qI, 54), new C2558y(C2558y.f23311i), aVar7, c6994qI, ((i12 << 9) & 458752) | 1597440, 2);
            } else {
                aVar7 = aVar5;
            }
            c6994qI.Y(false);
            c6994qI.Y(true);
            aVar8 = aVar7;
        } else {
            aVar4 = O0.i.a.f14365a;
            if (i15 != 0) {
                iVar2 = aVar4;
            }
            if (i13 != 0) {
                aVar5 = null;
            } else {
                aVar5 = aVar3;
            }
            O0.i iVarF7 = O0.f(C2062f1.e(iVar2, 1.0f), C3170k.f37030a);
            C2047a1 c2047a1A7 = Y0.a(C2057e.f18731a, O0.c.a.f14349k, c6994qI, 48);
            int iHashCode7 = Long.hashCode(c6994qI.f86140T);
            J0 j0T7 = c6994qI.T();
            O0.i iVarC7 = O0.h.c(iVarF7, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            aVar6 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar6);
            } else {
                c6994qI.r();
            }
            H1.c(c2047a1A7, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T7, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode7), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC7, InterfaceC5563g.a.f66769d, c6994qI);
            c10 = Ba.C.f988a;
            e10 = n.f17008c;
            c10.f(C2062f1.n(aVar4, ((p036bc.l) c6994qI.y(e10)).f35834t), null, O1.q.s(c6994qI, R.string.cancel), p411u1.f.b(R.drawable.navbar_close, c6994qI, 54), null, aVar, c6994qI, ((i12 << 15) & 458752) | 1572864, 18);
            if (1.0f <= 0.0d) {
                T.a.a("invalid weight; must be greater than zero");
            }
            M.c(new C2100x0(1.0f, true), c6994qI);
            c6994qI.P(990647308);
            if (aVar5 != null) {
                aVar7 = aVar5;
                c10.f(C2062f1.n(aVar4, ((p036bc.l) c6994qI.y(e10)).f35834t), null, O1.q.s(c6994qI, R.string.done), p411u1.f.b(R.drawable.ic_checkmark_circle_fill, c6994qI, 54), new C2558y(C2558y.f23311i), aVar7, c6994qI, ((i12 << 9) & 458752) | 1597440, 2);
            } else {
                aVar7 = aVar5;
            }
            c6994qI.Y(false);
            c6994qI.Y(true);
            aVar8 = aVar7;
        }
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C2089s(aVar, iVar2, aVar8, i10, i11);
        }
    }

    public static final void d(final String str, final String str2, final boolean z10, final p308oi.a<Unit> aVar, InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994qI = interfaceC6988n.i(2084110836);
        int i11 = i10 | (c6994qI.O(str) ? 4 : 2) | (c6994qI.O(str2) ? 32 : 16) | (c6994qI.c(z10) ? 256 : 128) | (c6994qI.C(aVar) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        if ((i11 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
        } else {
            E1 e10 = n.f17009d;
            long j10 = ((p036bc.a) c6994qI.y(e10)).f35623J;
            O0.i.a aVar2 = O0.i.a.f14365a;
            C2057e.l lVar = C2057e.f18733c;
            O0.e.a aVar3 = O0.c.a.f14350m;
            C2103z c2103zA = C2099x.a(lVar, aVar3, c6994qI, 0);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(aVar2, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar4 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar4);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(c2103zA, cVar, c6994qI);
            InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0T, eVar, c6994qI);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf, bVar);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a);
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar, c6994qI);
            O0.i iVarE = C2062f1.e(aVar2, 1.0f);
            c6994qI.P(158988522);
            boolean z11 = (i11 & 7168) == 2048;
            Object objA = c6994qI.A();
            if (z11 || objA == InterfaceC6988n.a.f86081a) {
                objA = new A0(aVar, 4);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            O0.i iVarG = O0.g(U.c(iVarE, false, null, null, (p308oi.a) objA, 15), M.f(c6994qI, R.dimen.margin_24), C3170k.f37036g);
            C2047a1 c2047a1A = Y0.a(C2057e.f18731a, O0.c.a.f14349k, c6994qI, 48);
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            J0 j0T2 = c6994qI.T();
            O0.i iVarC2 = O0.h.c(iVarG, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar4);
            } else {
                c6994qI.r();
            }
            H1.c(c2047a1A, cVar, c6994qI);
            H1.c(j0T2, eVar, c6994qI);
            C1366x.f(iHashCode2, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC2, dVar, c6994qI);
            if (1.0f <= 0.0d) {
                T.a.a("invalid weight; must be greater than zero");
            }
            C2100x0 c2100x0 = new C2100x0(1.0f, true);
            C2103z c2103zA2 = C2099x.a(lVar, aVar3, c6994qI, 0);
            int iHashCode3 = Long.hashCode(c6994qI.f86140T);
            J0 j0T3 = c6994qI.T();
            O0.i iVarC3 = O0.h.c(c2100x0, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar4);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA2, cVar, c6994qI);
            H1.c(j0T3, eVar, c6994qI);
            C1366x.f(iHashCode3, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC3, dVar, c6994qI);
            E1 e11 = n.f17010e;
            S5.b(str, null, ((p036bc.a) c6994qI.y(e10)).f35667z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) c6994qI.y(e11)).l.d(c6994qI), c6994qI, i11 & 14, 0, 131066);
            S5.b(str2, O0.j(aVar2, 0.0f, C3170k.f37037h, 0.0f, 0.0f, 13), ((p036bc.a) c6994qI.y(e10)).f35614A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) c6994qI.y(e11)).w.d(c6994qI), c6994qI, ((i11 >> 3) & 14) | 48, 0, 131064);
            c6994qI = c6994qI;
            c6994qI.Y(true);
            O0.i iVarD1 = C2062f1.n(O0.j(aVar2, M.f(c6994qI, R.dimen.default_padding), 0.0f, 0.0f, 0.0f, 14), C3170k.f37038i).d1(z10 ? C1565w.b(aVar2, j10, p003a0.h.f28635a) : K.E.a(C3170k.f37040k, j10, aVar2, p003a0.h.f28635a));
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14343e, false);
            int iHashCode4 = Long.hashCode(c6994qI.f86140T);
            J0 j0T4 = c6994qI.T();
            O0.i iVarC4 = O0.h.c(iVarD1, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar4);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D, cVar, c6994qI);
            H1.c(j0T4, eVar, c6994qI);
            C1366x.f(iHashCode4, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC4, dVar, c6994qI);
            c6994qI.P(1493351894);
            if (z10) {
                R1.c(p371s0.a.a(), null, C2062f1.n(aVar2, C3170k.f37039j), C2558y.f23307e, c6994qI, 3504, 0);
            }
            F9.k.g(c6994qI, false, true, true);
            e(c6994qI, 0);
            c6994qI.Y(true);
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(str, str2, z10, aVar, i10) { // from class: cb.W

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ String f36825a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ String f36826b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ boolean f36827c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ p308oi.a f36828d;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    boolean z12 = this.f36827c;
                    p308oi.a aVar5 = this.f36828d;
                    C3153b0.d(this.f36825a, this.f36826b, z12, aVar5, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void e(InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(-1680197185);
        if (i10 == 0 && c6994qI.j()) {
            c6994qI.I();
        } else {
            C1.a(O0.h(O0.i.a.f14365a, M.f(c6994qI, R.dimen.margin_24), 0.0f, 2), 0.0f, ((p036bc.a) c6994qI.y(n.f17009d)).f35620G, c6994qI, 0, 2);
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new Uj.A(i10);
        }
    }

    public static final void f(String str, InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994q;
        C6994q c6994qI = interfaceC6988n.i(-386625042);
        if ((((c6994qI.O(str) ? 4 : 2) | i10) & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            String upperCase = str.toUpperCase(Locale.ROOT);
            kotlin.jvm.internal.l.f(upperCase, "toUpperCase(...)");
            c6994q = c6994qI;
            S5.b(upperCase, O0.i(C2062f1.e(O0.i.a.f14365a, 1.0f), M.f(c6994qI, R.dimen.margin_24), C3170k.f37034e, M.f(c6994qI, R.dimen.margin_24), C3170k.f37035f), ((p036bc.a) c6994qI.y(n.f17009d)).f35614A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) c6994qI.y(n.f17010e)).w.d(c6994qI), c6994q, 0, 0, 131064);
        }
        p506z0.S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C2250o(i10, 1, str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9, types: [boolean, int] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void g(final p079db.a aVar, final boolean z10, final p308oi.a aVar2, O0.i iVar, final O0.i iVar2, InterfaceC6988n interfaceC6988n, final int i10) {
        E.a aVar3;
        InterfaceC5563g.a.e eVar;
        E1 e10;
        ?? r10;
        O0.i.a aVar4;
        E.a aVar5;
        InterfaceC5563g.a.e eVar2;
        E.a aVar6;
        O0.i iVar3;
        C6994q c6994q;
        C6994q c6994qI = interfaceC6988n.i(-460771261);
        int i11 = i10 | (c6994qI.O(aVar) ? 4 : 2) | (c6994qI.c(z10) ? 32 : 16) | (c6994qI.C(aVar2) ? 256 : 128) | (c6994qI.O(iVar) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.O(iVar2) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ);
        if ((i11 & 9363) == 9362 && c6994qI.j()) {
            c6994qI.I();
            iVar3 = iVar;
            c6994q = c6994qI;
        } else {
            E1 e11 = n.f17009d;
            long j10 = ((p036bc.a) c6994qI.y(e11)).f35667z;
            C2057e.l lVar = C2057e.f18733c;
            O0.e.a aVar7 = O0.c.a.f14350m;
            C2103z c2103zA = C2099x.a(lVar, aVar7, c6994qI, 0);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVar2, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar8 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar8);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(c2103zA, cVar, c6994qI);
            InterfaceC5563g.a.e eVar3 = InterfaceC5563g.a.f66770e;
            H1.c(j0T, eVar3, c6994qI);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf, bVar);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a);
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar, c6994qI);
            O0.i.a aVar9 = O0.i.a.f14365a;
            O0.i iVarG = O0.g(C2062f1.e(aVar9, 1.0f), M.f(c6994qI, R.dimen.margin_24), C3170k.f37036g);
            C2047a1 c2047a1A = Y0.a(C2057e.f18731a, O0.c.a.f14349k, c6994qI, 48);
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            J0 j0T2 = c6994qI.T();
            O0.i iVarC2 = O0.h.c(iVarG, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar8);
            } else {
                c6994qI.r();
            }
            H1.c(c2047a1A, cVar, c6994qI);
            H1.c(j0T2, eVar3, c6994qI);
            C1366x.f(iHashCode2, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC2, dVar, c6994qI);
            O0.i iVarN = C2062f1.n(aVar9, C3170k.f37038i);
            c6994qI.P(-250939664);
            boolean z11 = (i11 & 896) == 256;
            Object objA = c6994qI.A();
            if (z11 || objA == InterfaceC6988n.a.f86081a) {
                objA = new C1127f(aVar2, 6);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            O0.i iVarD1 = U.c(iVarN, false, null, null, (p308oi.a) objA, 15).d1(aVar.f56689e ? C1565w.b(aVar9, j10, p003a0.h.f28635a) : K.E.a(C3170k.f37040k, j10, aVar9, p003a0.h.f28635a));
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14343e, false);
            int iHashCode3 = Long.hashCode(c6994qI.f86140T);
            J0 j0T3 = c6994qI.T();
            O0.i iVarC3 = O0.h.c(iVarD1, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar8);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D, cVar, c6994qI);
            H1.c(j0T3, eVar3, c6994qI);
            C1366x.f(iHashCode3, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC3, dVar, c6994qI);
            c6994qI.P(444704006);
            if (aVar.f56689e) {
                e10 = e11;
                eVar = eVar3;
                aVar3 = aVar8;
                aVar4 = aVar9;
                r10 = 0;
                R1.c(p371s0.a.a(), null, C2062f1.n(aVar9, C3170k.f37039j), ((p036bc.a) c6994qI.y(e10)).f35658p, c6994qI, BR.textColorOverride, 0);
            } else {
                aVar3 = aVar8;
                eVar = eVar3;
                e10 = e11;
                r10 = 0;
                aVar4 = aVar9;
            }
            c6994qI.Y(r10);
            c6994qI.Y(true);
            O0.i.a aVar10 = aVar4;
            O0.i iVarB = C1565w.b(Kf.f.f(C2062f1.n(O0.j(aVar4, M.f(c6994qI, R.dimen.default_padding), 0.0f, 0.0f, 0.0f, 14), C3170k.l), ((p036bc.f) c6994qI.y(n.f17011f)).f35681f), ((p036bc.a) c6994qI.y(e10)).f35665x, a0.f23213a);
            InterfaceC5434a0 interfaceC5434a0D2 = C2076l.d(O0.c.a.f14339a, r10);
            int iHashCode4 = Long.hashCode(c6994qI.f86140T);
            J0 j0T4 = c6994qI.T();
            O0.i iVarC4 = O0.h.c(iVarB, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                aVar5 = aVar3;
                c6994qI.H(aVar5);
            } else {
                aVar5 = aVar3;
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D2, cVar, c6994qI);
            InterfaceC5563g.a.e eVar4 = eVar;
            H1.c(j0T4, eVar4, c6994qI);
            C1366x.f(iHashCode4, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC4, dVar, c6994qI);
            c6994qI.P(444727747);
            String str = aVar.f56688d;
            if (str != null) {
                eVar2 = eVar4;
                aVar6 = aVar5;
                Y5.r.b(str, null, C2062f1.d(aVar10, 1.0f), InterfaceC5453k.a.f64979a, null, c6994qI, 1573296, 4024);
            } else {
                eVar2 = eVar4;
                aVar6 = aVar5;
            }
            c6994qI.Y(r10);
            c6994qI.Y(true);
            if (1.0f <= 0.0d) {
                T.a.a("invalid weight; must be greater than zero");
            }
            O0.i iVarH = O0.h(new C2100x0(1.0f, true), M.f(c6994qI, R.dimen.default_padding), 0.0f, 2);
            C2103z c2103zA2 = C2099x.a(lVar, aVar7, c6994qI, r10);
            int iHashCode5 = Long.hashCode(c6994qI.f86140T);
            J0 j0T5 = c6994qI.T();
            O0.i iVarC5 = O0.h.c(iVarH, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar6);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA2, cVar, c6994qI);
            H1.c(j0T5, eVar2, c6994qI);
            C1366x.f(iHashCode5, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC5, dVar, c6994qI);
            E1 e12 = n.f17010e;
            S5.b(aVar.f56686b, null, ((p036bc.a) c6994qI.y(e10)).f35667z, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((p036bc.g) c6994qI.y(e12)).f35713q.d(c6994qI), c6994qI, 0, 24960, 110586);
            C6994q c6994q2 = c6994qI;
            c6994q2.P(444755361);
            String str2 = aVar.f56687c;
            C6994q c6994q3 = c6994q2;
            if (str2 != null) {
                c6994q3 = c6994q2;
                if (str2.length() != 0) {
                    S5.b(aVar.f56687c, null, ((p036bc.a) c6994q2.y(e10)).f35614A, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((p036bc.g) c6994q2.y(e12)).w.d(c6994q2), c6994q2, 0, 24960, 110586);
                    c6994q3 = c6994q2;
                }
            }
            c6994q3.Y(r10);
            c6994q3.Y(true);
            iVar3 = iVar;
            R1.b(p411u1.c.a(R.drawable.ic_nowplaying_drag_handle, c6994q3, 6), null, C2062f1.n(iVar3, C3170k.f37041m), ((p036bc.a) c6994q3.y(e10)).f35614A, c6994q3, 56, 0);
            c6994q3.Y(true);
            c6994q3.P(-1491696036);
            if (z10) {
                e(c6994q3, r10);
            }
            c6994q3.Y(r10);
            c6994q3.Y(true);
            c6994q = c6994q3;
        }
        p506z0.S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            final O0.i iVar4 = iVar3;
            s0A0.f85921d = new p(z10, aVar2, iVar4, iVar2, i10) { // from class: cb.X

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ boolean f36830b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ p308oi.a f36831c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ i f36832d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ i f36833e;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    i iVar5 = this.f36832d;
                    i iVar6 = this.f36833e;
                    C3153b0.g(this.f36829a, this.f36830b, this.f36831c, iVar5, iVar6, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void h(boolean z10, final p308oi.l<? super Boolean, Unit> lVar, InterfaceC6988n interfaceC6988n, final int i10) {
        final boolean z11 = z10;
        C6994q c6994qI = interfaceC6988n.i(877203361);
        int i11 = (c6994qI.c(z11) ? 4 : 2) | i10 | (c6994qI.C(lVar) ? 32 : 16);
        if ((i11 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
        } else {
            O0.i.a aVar = O0.i.a.f14365a;
            C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(aVar, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(c2103zA, cVar, c6994qI);
            InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0T, eVar, c6994qI);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf, bVar);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a);
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar, c6994qI);
            O0.i iVarE = C2062f1.e(aVar, 1.0f);
            float f10 = M.f(c6994qI, R.dimen.margin_24);
            float f11 = C3170k.f37036g;
            O0.i iVarG = O0.g(iVarE, f10, f11);
            C2047a1 c2047a1A = Y0.a(C2057e.f18731a, O0.c.a.f14349k, c6994qI, 48);
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            J0 j0T2 = c6994qI.T();
            O0.i iVarC2 = O0.h.c(iVarG, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(c2047a1A, cVar, c6994qI);
            H1.c(j0T2, eVar, c6994qI);
            C1366x.f(iHashCode2, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC2, dVar, c6994qI);
            String strS = O1.q.s(c6994qI, R.string.social_profile_listening_to);
            E1 e10 = n.f17010e;
            X xD = ((p036bc.g) c6994qI.y(e10)).l.d(c6994qI);
            E1 e11 = n.f17009d;
            long j10 = ((p036bc.a) c6994qI.y(e11)).f35667z;
            if (1.0f <= 0.0d) {
                T.a.a("invalid weight; must be greater than zero");
            }
            S5.b(strS, new C2100x0(1.0f, true), j10, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, xD, c6994qI, 0, 0, 131064);
            c6994qI = c6994qI;
            z11 = z10;
            C6503t5.a(z11, lVar, null, false, C6483q5.a(C2558y.f23307e, ((p036bc.a) c6994qI.y(e11)).f35623J, 0L, 0L, 0L, c6994qI, 65532), c6994qI, i11 & 126, 92);
            c6994qI.Y(true);
            S5.b(O1.q.s(c6994qI, R.string.social_profile_edit_privacy_setting_msg_1), O0.j(aVar, M.f(c6994qI, R.dimen.margin_24), 0.0f, M.f(c6994qI, R.dimen.margin_24), f11, 2), ((p036bc.a) c6994qI.y(e11)).f35614A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) c6994qI.y(e10)).w.d(c6994qI), c6994qI, 0, 0, 131064);
            c6994qI.Y(true);
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(i10, lVar, z11) { // from class: cb.V

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ boolean f36819a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ p308oi.l f36820b;

                {
                    this.f36819a = z11;
                    this.f36820b = lVar;
                }

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    C3153b0.h(this.f36819a, this.f36820b, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void i(final com.apple.android.music.social.viewmodel.a uiState, final boolean z10, final Uri uri, final String str, final p308oi.a<Unit> onClose, final p308oi.a<Unit> onRetry, final p308oi.a<Unit> onPhotoClick, final p308oi.l<? super p079db.c, Unit> onSave, final p308oi.a<Unit> onDelete, InterfaceC6988n interfaceC6988n, final int i10) {
        float f10;
        O0.i.a aVar;
        E.a aVar2;
        InterfaceC5563g.a.c cVar;
        InterfaceC5563g.a.e eVar;
        InterfaceC5563g.a.d dVar;
        O0.e eVar2;
        InterfaceC5563g.a.C0784a c0784a;
        boolean z11;
        boolean z12;
        boolean z13;
        kotlin.jvm.internal.l.g(uiState, "uiState");
        kotlin.jvm.internal.l.g(onClose, "onClose");
        kotlin.jvm.internal.l.g(onRetry, "onRetry");
        kotlin.jvm.internal.l.g(onPhotoClick, "onPhotoClick");
        kotlin.jvm.internal.l.g(onSave, "onSave");
        kotlin.jvm.internal.l.g(onDelete, "onDelete");
        C6994q c6994qI = interfaceC6988n.i(-943965515);
        int i11 = i10 | (c6994qI.O(uiState) ? 4 : 2) | (c6994qI.c(z10) ? 32 : 16) | (c6994qI.C(uri) ? 256 : 128) | (c6994qI.O(str) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.C(onClose) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ) | (c6994qI.C(onRetry) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c6994qI.C(onPhotoClick) ? 1048576 : 524288) | (c6994qI.C(onSave) ? 8388608 : 4194304) | (c6994qI.C(onDelete) ? 67108864 : 33554432);
        if ((38347923 & i11) == 38347922 && c6994qI.j()) {
            c6994qI.I();
        } else {
            O0.i.a aVar3 = O0.i.a.f14365a;
            O0.i iVarD = C2062f1.d(aVar3, 1.0f);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarD, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar4 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar4);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar2 = InterfaceC5563g.a.f66771f;
            H1.c(interfaceC5434a0D, cVar2, c6994qI);
            InterfaceC5563g.a.e eVar3 = InterfaceC5563g.a.f66770e;
            H1.c(j0T, eVar3, c6994qI);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf, bVar);
            InterfaceC5563g.a.C0784a c0784a2 = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a2);
            InterfaceC5563g.a.d dVar2 = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar2, c6994qI);
            boolean z14 = uiState instanceof com.apple.android.music.social.viewmodel.a.b;
            O0.e eVar4 = O0.c.a.f14343e;
            if (z14) {
                c6994qI.P(1016832457);
                c(onClose, null, null, c6994qI, (i11 >> 12) & 14, 6);
                O0.i iVarD2 = C2062f1.d(aVar3, 1.0f);
                InterfaceC5434a0 interfaceC5434a0D2 = C2076l.d(eVar4, false);
                int iHashCode2 = Long.hashCode(c6994qI.f86140T);
                J0 j0T2 = c6994qI.T();
                O0.i iVarC2 = O0.h.c(iVarD2, c6994qI);
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar4);
                } else {
                    c6994qI.r();
                }
                H1.c(interfaceC5434a0D2, cVar2, c6994qI);
                H1.c(j0T2, eVar3, c6994qI);
                C1366x.f(iHashCode2, c6994qI, bVar, c6994qI, c0784a2);
                H1.c(iVarC2, dVar2, c6994qI);
                C6522w3.a(null, ((p036bc.a) c6994qI.y(n.f17009d)).f35667z, 0.0f, 0L, 0, 0.0f, c6994qI, 0, 61);
                c6994qI.Y(true);
                c6994qI.Y(false);
                aVar = aVar3;
                aVar2 = aVar4;
                cVar = cVar2;
                eVar = eVar3;
                dVar = dVar2;
                z12 = true;
                c6994qI = c6994qI;
                eVar2 = eVar4;
                c0784a = c0784a2;
                z11 = false;
                f10 = 1.0f;
            } else if (uiState instanceof com.apple.android.music.social.viewmodel.a.C0608a) {
                c6994qI.P(1017141589);
                O0.i iVarD3 = C2062f1.d(aVar3, 1.0f);
                C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
                int iHashCode3 = Long.hashCode(c6994qI.f86140T);
                J0 j0T3 = c6994qI.T();
                O0.i iVarC3 = O0.h.c(iVarD3, c6994qI);
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar4);
                } else {
                    c6994qI.r();
                }
                H1.c(c2103zA, cVar2, c6994qI);
                H1.c(j0T3, eVar3, c6994qI);
                c0784a = c0784a2;
                C1366x.f(iHashCode3, c6994qI, bVar, c6994qI, c0784a);
                H1.c(iVarC3, dVar2, c6994qI);
                aVar2 = aVar4;
                cVar = cVar2;
                eVar = eVar3;
                c6994qI = c6994qI;
                dVar = dVar2;
                eVar2 = eVar4;
                f10 = 1.0f;
                z11 = false;
                aVar = aVar3;
                c(onClose, null, null, c6994qI, (i11 >> 12) & 14, 6);
                if (1.0f <= 0.0d) {
                    T.a.a("invalid weight; must be greater than zero");
                }
                a((i11 >> 15) & 14, C2062f1.e(new C2100x0(1.0f, true), 1.0f), onRetry, c6994qI);
                c6994qI.Y(true);
                c6994qI.Y(false);
                z12 = true;
            } else {
                f10 = 1.0f;
                aVar = aVar3;
                aVar2 = aVar4;
                cVar = cVar2;
                eVar = eVar3;
                dVar = dVar2;
                eVar2 = eVar4;
                c0784a = c0784a2;
                z11 = false;
                if (!(uiState instanceof com.apple.android.music.social.viewmodel.a.c)) {
                    throw J3.A.a(-2045409999, c6994qI, false);
                }
                c6994qI.P(1017564119);
                int i12 = i11 >> 6;
                z12 = true;
                b(((com.apple.android.music.social.viewmodel.a.c) uiState).f50509a, uri, str, onClose, onPhotoClick, onSave, onDelete, c6994qI, ((i11 >> 3) & 8176) | (57344 & i12) | (458752 & i12) | (i12 & 3670016));
                c6994qI = c6994qI;
                c6994qI.Y(false);
            }
            c6994qI.P(-2045372614);
            if (z10) {
                O0.i iVarB = C1565w.b(C2062f1.d(aVar, f10), p411u1.a.a(c6994qI, R.color.translucent_dark_30), a0.f23213a);
                c6994qI.P(-2045365516);
                Object objA = c6994qI.A();
                if (objA == InterfaceC6988n.a.f86081a) {
                    objA = new C1880i(4);
                    c6994qI.t(objA);
                }
                c6994qI.Y(z11);
                O0.i iVarC4 = U.c(iVarB, false, null, null, (p308oi.a) objA, 14);
                InterfaceC5434a0 interfaceC5434a0D3 = C2076l.d(eVar2, z11);
                int iHashCode4 = Long.hashCode(c6994qI.f86140T);
                J0 j0T4 = c6994qI.T();
                O0.i iVarC5 = O0.h.c(iVarC4, c6994qI);
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar2);
                } else {
                    c6994qI.r();
                }
                H1.c(interfaceC5434a0D3, cVar, c6994qI);
                H1.c(j0T4, eVar, c6994qI);
                C1366x.f(iHashCode4, c6994qI, bVar, c6994qI, c0784a);
                H1.c(iVarC5, dVar, c6994qI);
                C6994q c6994q = c6994qI;
                z13 = z12;
                C6522w3.a(null, C2558y.f23307e, 0.0f, 0L, 0, 0.0f, c6994q, 48, 61);
                c6994qI = c6994q;
                c6994qI.Y(z13);
            } else {
                z13 = z12;
            }
            c6994qI.Y(z11);
            c6994qI.Y(z13);
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(z10, uri, str, onClose, onRetry, onPhotoClick, onSave, onDelete, i10) { // from class: cb.T

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ boolean f36797b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ Uri f36798c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ String f36799d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ p308oi.a f36800e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ p308oi.a f36801f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ p308oi.a f36802g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ p308oi.l f36803h;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ p308oi.a f36804j;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    p308oi.l lVar = this.f36803h;
                    p308oi.a aVar5 = this.f36804j;
                    C3153b0.i(this.f36796a, this.f36797b, this.f36798c, this.f36799d, this.f36800e, this.f36801f, this.f36802g, lVar, aVar5, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
