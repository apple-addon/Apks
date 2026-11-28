package Vb;

import Ba.C0968k;
import H.C1155c;
import H.InterfaceC1175m;
import I.C1239g;
import I.C1251m;
import J3.C1366x;
import O.C1769p0;
import O4.C1813x;
import S.C2047a1;
import S.C2057e;
import S.C2076l;
import S.O0;
import S.Y0;
import Sb.B1;
import U.C2414n;
import android.content.Context;
import android.text.TextUtils;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.C4153i;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p252m1.InterfaceC5434a0;
import p291o1.InterfaceC5563g;
import p446w0.S5;
import p456wa.C6666a;
import p456wa.C6690m;
import p506z0.C6994q;
import p506z0.D1;
import p506z0.E1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class X {

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.ui.component.lockup.MinutesListenedLockupKt$AnimatedMinutesString$1$1$1$1", f = "MinutesListenedLockup.kt", l = {BR.isProfileEditMode}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f23835a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f23836b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f23837c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0<Character> f23838d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0<Boolean> f23839e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i10, String str, InterfaceC7000t0<Character> interfaceC7000t0, InterfaceC7000t0<Boolean> interfaceC7000t1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f23836b = i10;
            this.f23837c = str;
            this.f23838d = interfaceC7000t0;
            this.f23839e = interfaceC7000t1;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f23836b, this.f23837c, this.f23838d, this.f23839e, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f23835a;
            int i11 = this.f23836b;
            if (i10 == 0) {
                p020ai.r.b(obj);
                this.f23835a = 1;
                if (Nj.S.b(((long) i11) * 160, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            this.f23838d.setValue(Character.valueOf(this.f23837c.charAt(i11)));
            this.f23839e.setValue(Boolean.FALSE);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.ui.component.lockup.MinutesListenedLockupKt$AnimatedMonth$2$1", f = "MinutesListenedLockup.kt", l = {318}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f23840a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0<Boolean> f23841b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC7000t0<Boolean> interfaceC7000t0, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f23841b = interfaceC7000t0;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f23841b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f23840a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                this.f23840a = 1;
                if (Nj.S.b(160L, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            this.f23841b.setValue(Boolean.FALSE);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p308oi.r<InterfaceC1175m, String, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ D1<O1.f> f23842a;

        public c(D1<O1.f> d10) {
            this.f23842a = d10;
        }

        @Override // p308oi.r
        public final Unit invoke(InterfaceC1175m interfaceC1175m, String str, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC1175m AnimatedContent = interfaceC1175m;
            String monthState = str;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(AnimatedContent, "$this$AnimatedContent");
            kotlin.jvm.internal.l.g(monthState, "monthState");
            O0.i.a aVar = O0.i.a.f14365a;
            float f10 = this.f23842a.getValue().f14397a;
            S5.b(monthState, F2.a.b(aVar, f10, f10, V0.a0.f23213a), ((p036bc.a) interfaceC6988n2.y(Rb.n.f17009d)).f35614A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) interfaceC6988n2.y(Rb.n.f17010e)).f35699b.d(interfaceC6988n2), interfaceC6988n2, (iIntValue >> 3) & 14, 0, 131064);
            return Unit.f62964a;
        }
    }

    public static final void a(final O0.i iVar, final char c10, InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994qI = interfaceC6988n.i(233325737);
        int i11 = (c6994qI.O(iVar) ? 4 : 2) | i10 | (c6994qI.R(c10) ? 32 : 16);
        if ((i11 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
        } else {
            Character chValueOf = Character.valueOf(c10);
            c6994qI.P(1728998491);
            Object objA = c6994qI.A();
            if (objA == InterfaceC6988n.a.f86081a) {
                objA = new C1769p0(2);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            C1155c.b(chValueOf, null, (p308oi.l) objA, null, "char", null, H0.i.c(-2088745064, true, new W(iVar), c6994qI), c6994qI, ((i11 >> 3) & 14) | 1597824, 42);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(c10, i10) { // from class: Vb.P

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ char f23821b;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    X.a(this.f23820a, this.f23821b, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v18 */
    public static final void b(String str, InterfaceC6988n interfaceC6988n, int i10) {
        int i11;
        Object objJ;
        String str2;
        boolean z10;
        C6994q c6994q;
        int i12;
        int i13;
        InterfaceC6988n.a.C0912a c0912a;
        int i14;
        int i15;
        char c10;
        Object aVar;
        InterfaceC7000t0 interfaceC7000t0;
        O0.i.a aVar2;
        String str3 = str;
        C6994q c6994qI = interfaceC6988n.i(263149337);
        if ((i10 & 6) == 0) {
            i11 = i10 | (c6994qI.O(str3) ? 4 : 2);
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
            str2 = str3;
            c6994q = c6994qI;
        } else {
            O0.i.a aVar3 = O0.i.a.f14365a;
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(aVar3, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar4 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar4);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(interfaceC5434a0D, cVar, c6994qI);
            InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0T, eVar, c6994qI);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf, bVar);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a);
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar, c6994qI);
            int i16 = i11 & 14;
            S5.b(str3, R6.b.d(aVar3, 0.0f), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35699b.d(c6994qI), c6994qI, i16 | 48, 0, 131068);
            C6994q c6994q2 = c6994qI;
            int layoutDirectionFromLocale = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault());
            c6994q2.P(-1788644790);
            boolean z11 = true;
            int i17 = i16;
            char c11 = 4;
            boolean zE = c6994q2.e(layoutDirectionFromLocale) | (i17 == 4);
            Object objA = c6994q2.A();
            InterfaceC6988n.a.C0912a c0912a2 = InterfaceC6988n.a.f86081a;
            if (zE || objA == c0912a2) {
                if (layoutDirectionFromLocale == 1) {
                    p425ui.f fVarJ = Gj.A.J(str3);
                    objJ = new p425ui.d(fVarJ.f76977b, fVarJ.f76976a, -fVarJ.f76978c);
                } else {
                    objJ = Gj.A.J(str3);
                }
                objA = C4.f.h(objJ);
                c6994q2.t(objA);
            }
            InterfaceC7000t0 interfaceC7000t1 = (InterfaceC7000t0) objA;
            int i18 = 0;
            c6994q2.Y(false);
            C2047a1 c2047a1A = Y0.a(C2057e.f18731a, O0.c.a.f14348j, c6994q2, 0);
            int iHashCode2 = Long.hashCode(c6994q2.f86140T);
            p506z0.J0 j0T2 = c6994q2.T();
            O0.i.a aVar5 = aVar3;
            O0.i iVarC2 = O0.h.c(aVar5, c6994q2);
            c6994q2.G();
            if (c6994q2.f86139S) {
                c6994q2.H(aVar4);
            } else {
                c6994q2.r();
            }
            H1.c(c2047a1A, cVar, c6994q2);
            H1.c(j0T2, eVar, c6994q2);
            C1366x.f(iHashCode2, c6994q2, bVar, c6994q2, c0784a);
            H1.c(iVarC2, dVar, c6994q2);
            c6994q2.P(484067122);
            p425ui.d dVar2 = (p425ui.d) interfaceC7000t1.getValue();
            int i19 = dVar2.f76976a;
            int i20 = dVar2.f76977b;
            int i21 = dVar2.f76978c;
            if ((i21 > 0 && i19 <= i20) || (i21 < 0 && i20 <= i19)) {
                while (true) {
                    if (str3.charAt(i19) == ' ') {
                        c6994q2.P(2121212345);
                        int i22 = i17;
                        C6994q c6994q3 = c6994q2;
                        int i23 = i19;
                        InterfaceC6988n.a.C0912a c0912a3 = c0912a2;
                        i12 = i21;
                        i13 = i20;
                        S5.b(String.valueOf(str3.charAt(i19)), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) c6994q2.y(Rb.n.f17010e)).f35699b.d(c6994q2), c6994q3, 0, 0, 131070);
                        c6994q3.Y(i18);
                        str2 = str3;
                        z10 = i18;
                        c6994q = c6994q3;
                        aVar2 = aVar5;
                        i15 = i22;
                        c0912a = c0912a3;
                        i14 = i23;
                        c10 = 4;
                    } else {
                        int i24 = i17;
                        i12 = i21;
                        int i25 = i19;
                        i13 = i20;
                        O0.i.a aVar6 = aVar5;
                        c6994q2.P(2121534993);
                        Object[] objArr = new Object[i18];
                        c6994q2.P(484089064);
                        Object objA2 = c6994q2.A();
                        c0912a = c0912a2;
                        if (objA2 == c0912a) {
                            objA2 = new B1(1);
                            c6994q2.t(objA2);
                        }
                        c6994q2.Y(i18);
                        InterfaceC7000t0 interfaceC7000t2 = (InterfaceC7000t0) L0.d.d(objArr, (p308oi.a) objA2, c6994q2, 48);
                        Object[] objArr2 = {str3};
                        c6994q2.P(484093341);
                        Object objA3 = c6994q2.A();
                        if (objA3 == c0912a) {
                            objA3 = new O(0);
                            c6994q2.t(objA3);
                        }
                        c6994q2.Y(i18);
                        InterfaceC7000t0 interfaceC7000t3 = (InterfaceC7000t0) L0.d.d(objArr2, (p308oi.a) objA3, c6994q2, 48);
                        D1 d1A = C1239g.a(((Boolean) interfaceC7000t3.getValue()).booleanValue() ? C2563a0.f23860a : i18, C1251m.f(640, i18, I.D.f6597d, 2), "blur", c6994q2, BR.showDescription, 8);
                        c6994q = c6994q2;
                        c6994q.P(484103578);
                        i14 = i25;
                        i15 = i24;
                        c10 = 4;
                        boolean z12 = (((c6994q.e(i14) ? 1 : 0) | (c6994q.O(interfaceC7000t2) ? 1 : 0)) | (i15 == 4 ? 1 : i18) ? 1 : 0) | (c6994q.O(interfaceC7000t3) ? 1 : 0);
                        Object objA4 = c6994q.A();
                        if (z12 != 0 || objA4 == c0912a) {
                            str2 = str;
                            interfaceC7000t0 = interfaceC7000t2;
                            aVar = new a(i14, str2, interfaceC7000t0, interfaceC7000t3, null);
                            c6994q.t(aVar);
                        } else {
                            str2 = str3;
                            aVar = objA4;
                            interfaceC7000t0 = interfaceC7000t2;
                        }
                        c6994q.Y(i18);
                        p506z0.V.g(str2, (p308oi.p) aVar, c6994q);
                        float f10 = ((O1.f) d1A.getValue()).f14397a;
                        aVar2 = aVar6;
                        a(F2.a.b(aVar2, f10, f10, V0.a0.f23213a), ((Character) interfaceC7000t0.getValue()).charValue(), c6994q, i18);
                        c6994q.Y(i18);
                        z10 = i18;
                    }
                    int i26 = i13;
                    if (i14 == i26) {
                        break;
                    }
                    int i27 = i15;
                    aVar5 = aVar2;
                    i17 = i27;
                    i20 = i26;
                    str3 = str2;
                    c6994q2 = c6994q;
                    c11 = c10;
                    i21 = i12;
                    z11 = true;
                    i19 = i14 + i12;
                    i18 = z10 ? 1 : 0;
                    c0912a2 = c0912a;
                }
            } else {
                str2 = str3;
                z10 = 0;
                c6994q = c6994q2;
            }
            F9.k.g(c6994q, z10, true, true);
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new Sb.D1(i10, 1, str2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void c(String str, InterfaceC6988n interfaceC6988n, int i10) {
        int i11;
        String str2;
        C6994q c6994qI = interfaceC6988n.i(-808364343);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(str) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
            str2 = str;
        } else {
            c6994qI.P(-1747903838);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = C4.f.h("");
                c6994qI.t(objA);
            }
            InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA;
            c6994qI.Y(false);
            c6994qI.P(-1747901924);
            int i12 = i11 & 14;
            boolean z10 = i12 == 4;
            Object objA2 = c6994qI.A();
            if (z10 || objA2 == c0912a) {
                objA2 = new V(interfaceC7000t0, str);
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            p506z0.S s10 = p506z0.V.f85954a;
            c6994qI.D((p308oi.a) objA2);
            Object[] objArr = {str};
            c6994qI.P(-1747899279);
            Object objA3 = c6994qI.A();
            if (objA3 == c0912a) {
                objA3 = new C0968k(interfaceC7000t0, 1);
                c6994qI.t(objA3);
            }
            c6994qI.Y(false);
            InterfaceC7000t0 interfaceC7000t1 = (InterfaceC7000t0) L0.d.d(objArr, (p308oi.a) objA3, c6994qI, 48);
            D1 d1A = C1239g.a(((Boolean) interfaceC7000t1.getValue()).booleanValue() ? C2563a0.f23860a : 0, C1251m.f(640, 0, I.D.f6597d, 2), "blur", c6994qI, BR.showDescription, 8);
            c6994qI.P(-1747889888);
            boolean zO = c6994qI.O(interfaceC7000t1);
            Object objA4 = c6994qI.A();
            if (zO || objA4 == c0912a) {
                objA4 = new b(interfaceC7000t1, null);
                c6994qI.t(objA4);
            }
            c6994qI.Y(false);
            p506z0.V.g(str, (p308oi.p) objA4, c6994qI);
            c6994qI.P(-1747884369);
            Object objA5 = c6994qI.A();
            if (objA5 == c0912a) {
                objA5 = new C1813x(4);
                c6994qI.t(objA5);
            }
            c6994qI.Y(false);
            str2 = str;
            C1155c.b(str2, null, (p308oi.l) objA5, null, "month", null, H0.i.c(-1190875789, true, new c(d1A), c6994qI), c6994qI, i12 | 1597824, 42);
            c6994qI = c6994qI;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C2414n(i10, 1, str2);
        }
    }

    public static final void d(final O0.i iVar, final p456wa.B0 tab, final int i10, InterfaceC6988n interfaceC6988n, final int i11) {
        String strR;
        kotlin.jvm.internal.l.g(tab, "tab");
        C6994q c6994qI = interfaceC6988n.i(222470638);
        if (((i11 | 6 | (c6994qI.O(tab) ? 32 : 16) | (c6994qI.e(i10) ? 256 : 128)) & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
        } else {
            iVar = O0.i.a.f14365a;
            if (tab instanceof C6690m) {
                c6994qI.P(-1626906982);
                strR = O1.q.r(R.string.replay_month_minutes_listened_message, new Object[]{String.format(Locale.getDefault(), "%,d", Arrays.copyOf(new Object[]{Integer.valueOf(i10)}, 1)), C4153i.n(((C6690m) tab).f82109f, TextStyle.FULL_STANDALONE)}, c6994qI);
                c6994qI.Y(false);
            } else {
                if (!(tab instanceof C6666a)) {
                    c6994qI.P(-1626120481);
                    c6994qI.Y(false);
                    S0 s0A0 = c6994qI.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p308oi.p(tab, i10, i11) { // from class: Vb.Q

                            /* JADX INFO: renamed from: b, reason: collision with root package name */
                            public final /* synthetic */ p456wa.B0 f23823b;

                            /* JADX INFO: renamed from: c, reason: collision with root package name */
                            public final /* synthetic */ int f23824c;

                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM = com.apple.android.music.library3.librarypin.o.m(1);
                                p456wa.B0 b10 = this.f23823b;
                                int i12 = this.f23824c;
                                X.d(this.f23822a, b10, i12, (InterfaceC6988n) obj, iM);
                                return Unit.f62964a;
                            }
                        };
                        return;
                    }
                    return;
                }
                c6994qI.P(-1626464240);
                strR = O1.q.r(R.string.replay_all_time_minutes_listened_message, new Object[]{String.format(Locale.getDefault(), "%,d", Arrays.copyOf(new Object[]{Integer.valueOf(i10)}, 1)), String.format(Locale.getDefault(), "%d", Arrays.copyOf(new Object[]{Integer.valueOf(((C6666a) tab).f82036d)}, 1))}, c6994qI);
                c6994qI.Y(false);
            }
            ArrayList arrayList = new ArrayList();
            Fj.g.a aVar = new Fj.g.a(Gj.n.c(p456wa.M.f81949b, strR));
            int i12 = 0;
            while (aVar.hasNext()) {
                Gj.j jVar = (Gj.j) aVar.next();
                if (jVar.a().f76976a > i12) {
                    String strSubstring = strR.substring(i12, jVar.a().f76976a);
                    kotlin.jvm.internal.l.f(strSubstring, "substring(...)");
                    arrayList.add(strSubstring);
                }
                arrayList.add(jVar.getValue());
                i12 = jVar.a().f76977b + 1;
            }
            if (i12 < strR.length()) {
                String strSubstring2 = strR.substring(i12);
                kotlin.jvm.internal.l.f(strSubstring2, "substring(...)");
                if (strSubstring2.length() != 1 || arrayList.isEmpty()) {
                    arrayList.add(strSubstring2);
                } else {
                    arrayList.add(((String) arrayList.remove(p042bi.o.s(arrayList))) + strSubstring2);
                }
            }
            ArrayList arrayListO0 = p042bi.v.O0(arrayList);
            String strG = p456wa.M.f81949b.g(strR, new S.Z(1));
            c6994qI.P(-1715013527);
            boolean zO = c6994qI.O(strG);
            Object objA = c6994qI.A();
            if (zO || objA == InterfaceC6988n.a.f86081a) {
                objA = new C9.k(strG, 3);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            O0.i iVarA = p447w1.v.a(iVar, (p308oi.l) objA);
            float f10 = Z.f23844a;
            float f11 = Z.f23845b;
            E1 e10 = Rb.n.f17008c;
            S.S.b(O0.i(iVarA, ((p036bc.l) c6994qI.y(e10)).f35817b, f10, ((p036bc.l) c6994qI.y(e10)).f35817b, f11), null, null, O0.c.a.l, 0, 0, H0.i.c(1824201385, true, new Y(arrayListO0), c6994qI), c6994qI, 1575936, 54);
        }
        S0 s0A1 = c6994qI.a0();
        if (s0A1 != null) {
            s0A1.f85921d = new p308oi.p(tab, i10, i11) { // from class: Vb.S

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ p456wa.B0 f23826b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ int f23827c;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    p456wa.B0 b10 = this.f23826b;
                    int i13 = this.f23827c;
                    X.d(this.f23825a, b10, i13, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00ec A[PHI: r0 r5
      0x00ec: PHI (r0v3 boolean) = (r0v2 boolean), (r0v4 boolean) binds: [B:36:0x016a, B:28:0x00ea] A[DONT_GENERATE, DONT_INLINE]
      0x00ec: PHI (r5v6 java.lang.String) = (r5v4 java.lang.String), (r5v7 java.lang.String) binds: [B:36:0x016a, B:28:0x00ea] A[DONT_GENERATE, DONT_INLINE]] */
    public static final void e(final String tagName, String str, InterfaceC6988n interfaceC6988n, final int i10) {
        boolean z10;
        String str2;
        boolean z11;
        final String textToShow = str;
        kotlin.jvm.internal.l.g(tagName, "tagName");
        kotlin.jvm.internal.l.g(textToShow, "textToShow");
        C6994q c6994qI = interfaceC6988n.i(1576046457);
        int i11 = i10 | (c6994qI.O(tagName) ? 4 : 2) | (c6994qI.O(textToShow) ? 32 : 16);
        if ((i11 & 19) != 18 || !c6994qI.j()) {
            switch (tagName.hashCode()) {
                case 3344077:
                    z10 = false;
                    if (!tagName.equals("mark")) {
                        c6994qI.P(948174676);
                        c6994qI.Y(z10);
                        textToShow = str;
                    } else {
                        c6994qI.P(947955382);
                        textToShow = str;
                        S5.b(textToShow, null, ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35667z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35699b.d(c6994qI), c6994qI, (i11 >> 3) & 14, 0, 131066);
                        c6994qI = c6994qI;
                        c6994qI.Y(false);
                    }
                    break;
                case 3704893:
                    z10 = false;
                    str2 = tagName;
                    if (str2.equals("year")) {
                        c6994qI.P(947482074);
                        if (C4153i.r((Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b))) {
                            c6994qI.P(947539021);
                            c(textToShow, c6994qI, (i11 >> 3) & 14);
                            c6994qI.Y(false);
                        } else {
                            c6994qI.P(947651861);
                            S5.b(textToShow, null, ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35614A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35699b.d(c6994qI), c6994qI, (i11 >> 3) & 14, 0, 131066);
                            c6994qI = c6994qI;
                            c6994qI.Y(false);
                        }
                        c6994qI.Y(false);
                    } else {
                        c6994qI.P(948174676);
                        c6994qI.Y(z10);
                    }
                    textToShow = str;
                    break;
                case 104080000:
                    z10 = false;
                    str2 = tagName;
                    if (!str2.equals("month")) {
                        c6994qI.P(948174676);
                        c6994qI.Y(z10);
                        textToShow = str;
                    } else {
                        c6994qI.P(947001946);
                        if (C4153i.r((Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b))) {
                            c6994qI.P(947058893);
                            c(textToShow, c6994qI, (i11 >> 3) & 14);
                            c6994qI.Y(false);
                        } else {
                            c6994qI.P(947171733);
                            S5.b(textToShow, null, ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35614A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35699b.d(c6994qI), c6994qI, (i11 >> 3) & 14, 0, 131066);
                            c6994qI = c6994qI;
                            c6994qI.Y(false);
                        }
                        c6994qI.Y(false);
                    }
                    break;
                case 1064901855:
                    if (tagName.equals("minutes")) {
                        c6994qI.P(946512177);
                        if (C4153i.r((Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b))) {
                            c6994qI.P(946569372);
                            b(textToShow, c6994qI, (i11 >> 3) & 14);
                            c6994qI.Y(false);
                            z11 = false;
                        } else {
                            c6994qI.P(946698301);
                            z11 = false;
                            S5.b(textToShow, null, ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35667z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35699b.d(c6994qI), c6994qI, (i11 >> 3) & 14, 0, 131066);
                            c6994qI = c6994qI;
                            c6994qI.Y(false);
                        }
                        c6994qI.Y(z11);
                        break;
                    }
                default:
                    z10 = false;
                    c6994qI.P(948174676);
                    c6994qI.Y(z10);
                    textToShow = str;
                    break;
            }
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(tagName, textToShow, i10) { // from class: Vb.U

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ String f23829a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ String f23830b;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    X.e(this.f23829a, this.f23830b, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0125  */
    /* JADX WARN: Code duplicated, block: B:27:? A[RETURN, SYNTHETIC] */
    public static final void f(final String str, InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994q;
        S0 s0A0;
        C6994q c6994qI = interfaceC6988n.i(392310868);
        if ((((c6994qI.O(str) ? 4 : 2) | i10) & 3) != 2 || !c6994qI.j()) {
            Gj.k kVarB = p456wa.M.f81948a.b(str);
            if (kVarB != null) {
                String str2 = (String) ((Gj.k.a) kVarB.b()).get(1);
                String str3 = (String) ((Gj.k.a) kVarB.b()).get(2);
                String str4 = (String) ((Gj.k.a) kVarB.b()).get(3);
                if (str4.length() == 0) {
                    c6994qI.P(-611138359);
                    e(str2, str3, c6994qI, 0);
                    c6994qI.Y(false);
                } else {
                    c6994qI.P(-610989559);
                    O0.i.a aVar = O0.i.a.f14365a;
                    C2047a1 c2047a1A = Y0.a(C2057e.f18731a, O0.c.a.f14348j, c6994qI, 0);
                    int iHashCode = Long.hashCode(c6994qI.f86140T);
                    p506z0.J0 j0T = c6994qI.T();
                    O0.i iVarC = O0.h.c(aVar, c6994qI);
                    InterfaceC5563g.f66765I.getClass();
                    o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
                    c6994qI.G();
                    if (c6994qI.f86139S) {
                        c6994qI.H(aVar2);
                    } else {
                        c6994qI.r();
                    }
                    H1.c(c2047a1A, InterfaceC5563g.a.f66771f, c6994qI);
                    H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
                    H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                    H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                    H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
                    e(str2, str3, c6994qI, 0);
                    S5.b(str4, null, ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35614A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35699b.d(c6994qI), c6994qI, 0, 0, 131066);
                    c6994q = c6994qI;
                    c6994q.Y(true);
                    c6994q.Y(false);
                }
            }
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p(str, i10) { // from class: Vb.T

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final /* synthetic */ String f23828a;

                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(1);
                        X.f(this.f23828a, (InterfaceC6988n) obj, iM);
                        return Unit.f62964a;
                    }
                };
            }
        }
        c6994qI.I();
        c6994q = c6994qI;
        s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(str, i10) { // from class: Vb.T

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ String f23828a;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    X.f(this.f23828a, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
