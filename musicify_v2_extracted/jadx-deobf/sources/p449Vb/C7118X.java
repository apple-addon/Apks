package p449Vb;

import ai.C8541r;
import android.content.Context;
import android.text.TextUtils;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import bi.C10076o;
import bi.C10083v;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.C15564i;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0323k;
import p048C4.C0558f;
import p053C9.C0595k;
import p111F2.C1236a;
import p118F9.C1365k;
import p128Fj.C1458g;
import p149Gj.C1708A;
import p149Gj.C1720k;
import p149Gj.C1723n;
import p149Gj.InterfaceC1719j;
import p150H.C1793c;
import p150H.InterfaceC1817m;
import p151H0.C1853i;
import p170I.C2047D;
import p170I.C2110g;
import p170I.C2128m;
import p195J3.C2533x;
import p234L0.C3411d;
import p292Nj.C4075S;
import p292Nj.InterfaceC4052G;
import p293O.C4240p0;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4292f;
import p295O1.C4303q;
import p298O4.C4391x;
import p363R6.C5033b;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5556S;
import p377S.C5569Y0;
import p377S.C5570Z;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5605l;
import p389Sb.C5831B1;
import p389Sb.C5845D1;
import p418U.C6528n;
import p438V0.C6981a0;
import p568bc.C9916a;
import p568bc.C9922g;
import p568bc.C9927l;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21239r;
import p902ui.C23533d;
import p902ui.C23535f;
import p920w0.C23995S5;
import p921w1.C24281v;
import p930wa.C24577M;
import p930wa.C24595a;
import p930wa.C24619m;
import p930wa.InterfaceC24556B0;
import p984z0.C25519E1;
import p984z0.C25528H1;
import p984z0.C25549S;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Vb.X */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C7118X {

    /* JADX INFO: renamed from: Vb.X$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.ui.component.lockup.MinutesListenedLockupKt$AnimatedMinutesString$1$1$1$1", m24904f = "MinutesListenedLockup.kt", m24905l = {C13449BR.isProfileEditMode}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f24145a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f24146b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f24147c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC25623t0<Character> f24148d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC25623t0<Boolean> f24149e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i10, String str, InterfaceC25623t0<Character> interfaceC25623t0, InterfaceC25623t0<Boolean> interfaceC25623t1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f24146b = i10;
            this.f24147c = str;
            this.f24148d = interfaceC25623t0;
            this.f24149e = interfaceC25623t1;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f24146b, this.f24147c, this.f24148d, this.f24149e, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f24145a;
            int i11 = this.f24146b;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f24145a = 1;
                if (C4075S.m6178b(((long) i11) * 160, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            this.f24148d.setValue(Character.valueOf(this.f24147c.charAt(i11)));
            this.f24149e.setValue(Boolean.FALSE);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: Vb.X$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.ui.component.lockup.MinutesListenedLockupKt$AnimatedMonth$2$1", m24904f = "MinutesListenedLockup.kt", m24905l = {318}, m24906m = "invokeSuspend")
    public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f24150a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC25623t0<Boolean> f24151b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC25623t0<Boolean> interfaceC25623t0, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f24151b = interfaceC25623t0;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f24151b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f24150a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f24150a = 1;
                if (C4075S.m6178b(160L, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            this.f24151b.setValue(Boolean.FALSE);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: Vb.X$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC21239r<InterfaceC1817m, String, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC25516D1<C4292f> f24152a;

        public c(InterfaceC25516D1<C4292f> interfaceC25516D1) {
            this.f24152a = interfaceC25516D1;
        }

        @Override // p803oi.InterfaceC21239r
        public final Unit invoke(InterfaceC1817m interfaceC1817m, String str, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC1817m AnimatedContent = interfaceC1817m;
            String monthState = str;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(AnimatedContent, "$this$AnimatedContent");
            C19981l.m26525g(monthState, "monthState");
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            float f10 = this.f24152a.getValue().f14580a;
            C23995S5.m30325b(monthState, C1236a.m2150b(aVar, f10, f10, C6981a0.f23513a), ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36161A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) interfaceC25604n2.mo31835y(C5068n.f17226e)).f36248b.m24823d(interfaceC25604n2), interfaceC25604n2, (iIntValue >> 3) & 14, 0, 131064);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m9624a(final InterfaceC4280i interfaceC4280i, final char c10, InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(233325737);
        int i11 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10 | (c25613qMo31819i.m31910R(c10) ? 32 : 16);
        if ((i11 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            Character chValueOf = Character.valueOf(c10);
            c25613qMo31819i.mo31810P(1728998491);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C4240p0(2);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            C1793c.m3028b(chValueOf, null, (InterfaceC21233l) objMo31795A, null, "char", null, C1853i.m3073c(-2088745064, true, new C7117W(interfaceC4280i), c25613qMo31819i), c25613qMo31819i, ((i11 >> 3) & 14) | 1597824, 42);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(c10, i10) { // from class: Vb.P

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ char f24131b;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    C7118X.m9624a(this.f24130a, this.f24131b, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX INFO: renamed from: b */
    public static final void m9625b(String str, InterfaceC25604n interfaceC25604n, int i10) {
        int i11;
        Object objM2853J;
        String str2;
        boolean z10;
        C25613q c25613q;
        int i12;
        int i13;
        InterfaceC25604n.a.C26305a c26305a;
        int i14;
        int i15;
        char c10;
        Object aVar;
        InterfaceC25623t0 interfaceC25623t0;
        InterfaceC4280i.a aVar2;
        String str3 = str;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(263149337);
        if ((i10 & 6) == 0) {
            i11 = i10 | (c25613qMo31819i.mo31809O(str3) ? 4 : 2);
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            str2 = str3;
            c25613q = c25613qMo31819i;
        } else {
            InterfaceC4280i.a aVar3 = InterfaceC4280i.a.f14547a;
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(aVar3, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar4 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar4);
            } else {
                c25613qMo31819i.mo31828r();
            }
            InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(interfaceC20508a0M8225d, cVar, c25613qMo31819i);
            InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T, eVar, c25613qMo31819i);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf, bVar);
            InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a);
            InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar, c25613qMo31819i);
            int i16 = i11 & 14;
            C23995S5.m30325b(str3, C5033b.m7328d(aVar3, 0.0f), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36248b.m24823d(c25613qMo31819i), c25613qMo31819i, i16 | 48, 0, 131068);
            C25613q c25613q2 = c25613qMo31819i;
            int layoutDirectionFromLocale = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault());
            c25613q2.mo31810P(-1788644790);
            boolean z11 = true;
            int i17 = i16;
            char c11 = 4;
            boolean zMo31815e = c25613q2.mo31815e(layoutDirectionFromLocale) | (i17 == 4);
            Object objMo31795A = c25613q2.mo31795A();
            InterfaceC25604n.a.C26305a c26305a2 = InterfaceC25604n.a.f87992a;
            if (zMo31815e || objMo31795A == c26305a2) {
                if (layoutDirectionFromLocale == 1) {
                    C23535f c23535fM2853J = C1708A.m2853J(str3);
                    objM2853J = new C23533d(c23535fM2853J.f78733b, c23535fM2853J.f78732a, -c23535fM2853J.f78734c);
                } else {
                    objM2853J = C1708A.m2853J(str3);
                }
                objMo31795A = C0558f.m1093h(objM2853J);
                c25613q2.mo31830t(objMo31795A);
            }
            InterfaceC25623t0 interfaceC25623t1 = (InterfaceC25623t0) objMo31795A;
            int i18 = 0;
            c25613q2.m31917Y(false);
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14529j, c25613q2, 0);
            int iHashCode2 = Long.hashCode(c25613q2.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613q2.m31912T();
            InterfaceC4280i.a aVar5 = aVar3;
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(aVar5, c25613q2);
            c25613q2.mo31801G();
            if (c25613q2.f88052S) {
                c25613q2.mo31802H(aVar4);
            } else {
                c25613q2.mo31828r();
            }
            C25528H1.m31692c(c5574a1M8172a, cVar, c25613q2);
            C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613q2);
            C2533x.m4044f(iHashCode2, c25613q2, bVar, c25613q2, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613q2);
            c25613q2.mo31810P(484067122);
            C23533d c23533d = (C23533d) interfaceC25623t1.getValue();
            int i19 = c23533d.f78732a;
            int i20 = c23533d.f78733b;
            int i21 = c23533d.f78734c;
            if ((i21 > 0 && i19 <= i20) || (i21 < 0 && i20 <= i19)) {
                while (true) {
                    if (str3.charAt(i19) == ' ') {
                        c25613q2.mo31810P(2121212345);
                        int i22 = i17;
                        C25613q c25613q3 = c25613q2;
                        int i23 = i19;
                        InterfaceC25604n.a.C26305a c26305a3 = c26305a2;
                        i12 = i21;
                        i13 = i20;
                        C23995S5.m30325b(String.valueOf(str3.charAt(i19)), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) c25613q2.mo31835y(C5068n.f17226e)).f36248b.m24823d(c25613q2), c25613q3, 0, 0, 131070);
                        c25613q3.m31917Y(i18);
                        str2 = str3;
                        z10 = i18;
                        c25613q = c25613q3;
                        aVar2 = aVar5;
                        i15 = i22;
                        c26305a = c26305a3;
                        i14 = i23;
                        c10 = 4;
                    } else {
                        int i24 = i17;
                        i12 = i21;
                        int i25 = i19;
                        i13 = i20;
                        InterfaceC4280i.a aVar6 = aVar5;
                        c25613q2.mo31810P(2121534993);
                        Object[] objArr = new Object[i18];
                        c25613q2.mo31810P(484089064);
                        Object objMo31795A2 = c25613q2.mo31795A();
                        c26305a = c26305a2;
                        if (objMo31795A2 == c26305a) {
                            objMo31795A2 = new C5831B1(1);
                            c25613q2.mo31830t(objMo31795A2);
                        }
                        c25613q2.m31917Y(i18);
                        InterfaceC25623t0 interfaceC25623t2 = (InterfaceC25623t0) C3411d.m5323d(objArr, (InterfaceC21222a) objMo31795A2, c25613q2, 48);
                        Object[] objArr2 = {str3};
                        c25613q2.mo31810P(484093341);
                        Object objMo31795A3 = c25613q2.mo31795A();
                        if (objMo31795A3 == c26305a) {
                            objMo31795A3 = new C7110O(0);
                            c25613q2.mo31830t(objMo31795A3);
                        }
                        c25613q2.m31917Y(i18);
                        InterfaceC25623t0 interfaceC25623t3 = (InterfaceC25623t0) C3411d.m5323d(objArr2, (InterfaceC21222a) objMo31795A3, c25613q2, 48);
                        InterfaceC25516D1 interfaceC25516D1M3486a = C2110g.m3486a(((Boolean) interfaceC25623t3.getValue()).booleanValue() ? C7122a0.f24171a : i18, C2128m.m3509f(640, i18, C2047D.f6662d, 2), "blur", c25613q2, C13449BR.showDescription, 8);
                        c25613q = c25613q2;
                        c25613q.mo31810P(484103578);
                        i14 = i25;
                        i15 = i24;
                        c10 = 4;
                        boolean z12 = (((c25613q.mo31815e(i14) ? 1 : 0) | (c25613q.mo31809O(interfaceC25623t2) ? 1 : 0)) | (i15 == 4 ? 1 : i18) ? 1 : 0) | (c25613q.mo31809O(interfaceC25623t3) ? 1 : 0);
                        Object objMo31795A4 = c25613q.mo31795A();
                        if (z12 != 0 || objMo31795A4 == c26305a) {
                            str2 = str;
                            interfaceC25623t0 = interfaceC25623t2;
                            aVar = new a(i14, str2, interfaceC25623t0, interfaceC25623t3, null);
                            c25613q.mo31830t(aVar);
                        } else {
                            str2 = str3;
                            aVar = objMo31795A4;
                            interfaceC25623t0 = interfaceC25623t2;
                        }
                        c25613q.m31917Y(i18);
                        C25555V.m31754g(str2, (InterfaceC21237p) aVar, c25613q);
                        float f10 = ((C4292f) interfaceC25516D1M3486a.getValue()).f14580a;
                        aVar2 = aVar6;
                        m9624a(C1236a.m2150b(aVar2, f10, f10, C6981a0.f23513a), ((Character) interfaceC25623t0.getValue()).charValue(), c25613q, i18);
                        c25613q.m31917Y(i18);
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
                    c25613q2 = c25613q;
                    c11 = c10;
                    i21 = i12;
                    z11 = true;
                    i19 = i14 + i12;
                    i18 = z10 ? 1 : 0;
                    c26305a2 = c26305a;
                }
            } else {
                str2 = str3;
                z10 = 0;
                c25613q = c25613q2;
            }
            C1365k.m2303g(c25613q, z10, true, true);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C5845D1(i10, 1, str2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public static final void m9626c(String str, InterfaceC25604n interfaceC25604n, int i10) {
        int i11;
        String str2;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-808364343);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(str) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            str2 = str;
        } else {
            c25613qMo31819i.mo31810P(-1747903838);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = C0558f.m1093h("");
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(-1747901924);
            int i12 = i11 & 14;
            boolean z10 = i12 == 4;
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (z10 || objMo31795A2 == c26305a) {
                objMo31795A2 = new C7116V(interfaceC25623t0, str);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(false);
            C25549S c25549s = C25555V.f87862a;
            c25613qMo31819i.mo31798D((InterfaceC21222a) objMo31795A2);
            Object[] objArr = {str};
            c25613qMo31819i.mo31810P(-1747899279);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (objMo31795A3 == c26305a) {
                objMo31795A3 = new C0323k(interfaceC25623t0, 1);
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC25623t0 interfaceC25623t1 = (InterfaceC25623t0) C3411d.m5323d(objArr, (InterfaceC21222a) objMo31795A3, c25613qMo31819i, 48);
            InterfaceC25516D1 interfaceC25516D1M3486a = C2110g.m3486a(((Boolean) interfaceC25623t1.getValue()).booleanValue() ? C7122a0.f24171a : 0, C2128m.m3509f(640, 0, C2047D.f6662d, 2), "blur", c25613qMo31819i, C13449BR.showDescription, 8);
            c25613qMo31819i.mo31810P(-1747889888);
            boolean zMo31809O = c25613qMo31819i.mo31809O(interfaceC25623t1);
            Object objMo31795A4 = c25613qMo31819i.mo31795A();
            if (zMo31809O || objMo31795A4 == c26305a) {
                objMo31795A4 = new b(interfaceC25623t1, null);
                c25613qMo31819i.mo31830t(objMo31795A4);
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31754g(str, (InterfaceC21237p) objMo31795A4, c25613qMo31819i);
            c25613qMo31819i.mo31810P(-1747884369);
            Object objMo31795A5 = c25613qMo31819i.mo31795A();
            if (objMo31795A5 == c26305a) {
                objMo31795A5 = new C4391x(4);
                c25613qMo31819i.mo31830t(objMo31795A5);
            }
            c25613qMo31819i.m31917Y(false);
            str2 = str;
            C1793c.m3028b(str2, null, (InterfaceC21233l) objMo31795A5, null, "month", null, C1853i.m3073c(-1190875789, true, new c(interfaceC25516D1M3486a), c25613qMo31819i), c25613qMo31819i, i12 | 1597824, 42);
            c25613qMo31819i = c25613qMo31819i;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C6528n(i10, 1, str2);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m9627d(final InterfaceC4280i interfaceC4280i, final InterfaceC24556B0 tab, final int i10, InterfaceC25604n interfaceC25604n, final int i11) {
        String strM6519r;
        C19981l.m26525g(tab, "tab");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(222470638);
        if (((i11 | 6 | (c25613qMo31819i.mo31809O(tab) ? 32 : 16) | (c25613qMo31819i.mo31815e(i10) ? 256 : 128)) & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            interfaceC4280i = InterfaceC4280i.a.f14547a;
            if (tab instanceof C24619m) {
                c25613qMo31819i.mo31810P(-1626906982);
                strM6519r = C4303q.m6519r(R.string.replay_month_minutes_listened_message, new Object[]{String.format(Locale.getDefault(), "%,d", Arrays.copyOf(new Object[]{Integer.valueOf(i10)}, 1)), C15564i.m19431n(((C24619m) tab).f83953f, TextStyle.FULL_STANDALONE)}, c25613qMo31819i);
                c25613qMo31819i.m31917Y(false);
            } else {
                if (!(tab instanceof C24595a)) {
                    c25613qMo31819i.mo31810P(-1626120481);
                    c25613qMo31819i.m31917Y(false);
                    C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                    if (c25550s0M31919a0 != null) {
                        c25550s0M31919a0.f87827d = new InterfaceC21237p(tab, i10, i11) { // from class: Vb.Q

                            /* JADX INFO: renamed from: b */
                            public final /* synthetic */ InterfaceC24556B0 f24133b;

                            /* JADX INFO: renamed from: c */
                            public final /* synthetic */ int f24134c;

                            @Override // p803oi.InterfaceC21237p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM16738m = C13017o.m16738m(1);
                                InterfaceC24556B0 interfaceC24556B0 = this.f24133b;
                                int i12 = this.f24134c;
                                C7118X.m9627d(this.f24132a, interfaceC24556B0, i12, (InterfaceC25604n) obj, iM16738m);
                                return Unit.f64582a;
                            }
                        };
                        return;
                    }
                    return;
                }
                c25613qMo31819i.mo31810P(-1626464240);
                strM6519r = C4303q.m6519r(R.string.replay_all_time_minutes_listened_message, new Object[]{String.format(Locale.getDefault(), "%,d", Arrays.copyOf(new Object[]{Integer.valueOf(i10)}, 1)), String.format(Locale.getDefault(), "%d", Arrays.copyOf(new Object[]{Integer.valueOf(((C24595a) tab).f83880d)}, 1))}, c25613qMo31819i);
                c25613qMo31819i.m31917Y(false);
            }
            ArrayList arrayList = new ArrayList();
            C1458g.a aVar = new C1458g.a(C1723n.m2934c(C24577M.f83790b, strM6519r));
            int i12 = 0;
            while (aVar.hasNext()) {
                InterfaceC1719j interfaceC1719j = (InterfaceC1719j) aVar.next();
                if (interfaceC1719j.mo2931a().f78732a > i12) {
                    String strSubstring = strM6519r.substring(i12, interfaceC1719j.mo2931a().f78732a);
                    C19981l.m26524f(strSubstring, "substring(...)");
                    arrayList.add(strSubstring);
                }
                arrayList.add(interfaceC1719j.getValue());
                i12 = interfaceC1719j.mo2931a().f78733b + 1;
            }
            if (i12 < strM6519r.length()) {
                String strSubstring2 = strM6519r.substring(i12);
                C19981l.m26524f(strSubstring2, "substring(...)");
                if (strSubstring2.length() != 1 || arrayList.isEmpty()) {
                    arrayList.add(strSubstring2);
                } else {
                    arrayList.add(((String) arrayList.remove(C10076o.m14389s(arrayList))) + strSubstring2);
                }
            }
            ArrayList arrayListM14428O0 = C10083v.m14428O0(arrayList);
            String strM2940g = C24577M.f83790b.m2940g(strM6519r, new C5570Z(1));
            c25613qMo31819i.mo31810P(-1715013527);
            boolean zMo31809O = c25613qMo31819i.mo31809O(strM2940g);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C0595k(strM2940g, 3);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM30492a = C24281v.m30492a(interfaceC4280i, (InterfaceC21233l) objMo31795A);
            float f10 = C7120Z.f24154a;
            float f11 = C7120Z.f24155b;
            C25519E1 c25519e1 = C5068n.f17224c;
            C5556S.m8158b(C5550O0.m8151i(interfaceC4280iM30492a, ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36370b, f10, ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36370b, f11), null, null, InterfaceC4274c.a.f14531l, 0, 0, C1853i.m3073c(1824201385, true, new C7119Y(arrayListM14428O0), c25613qMo31819i), c25613qMo31819i, 1575936, 54);
        }
        C25550S0 c25550s0M31919a1 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a1 != null) {
            c25550s0M31919a1.f87827d = new InterfaceC21237p(tab, i10, i11) { // from class: Vb.S

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ InterfaceC24556B0 f24136b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ int f24137c;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    InterfaceC24556B0 interfaceC24556B0 = this.f24136b;
                    int i13 = this.f24137c;
                    C7118X.m9627d(this.f24135a, interfaceC24556B0, i13, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00ec A[PHI: r0 r5
      0x00ec: PHI (r0v3 boolean) = (r0v2 boolean), (r0v4 boolean) binds: [B:36:0x016a, B:28:0x00ea] A[DONT_GENERATE, DONT_INLINE]
      0x00ec: PHI (r5v6 java.lang.String) = (r5v4 java.lang.String), (r5v7 java.lang.String) binds: [B:36:0x016a, B:28:0x00ea] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: e */
    public static final void m9628e(final String tagName, String str, InterfaceC25604n interfaceC25604n, final int i10) {
        boolean z10;
        String str2;
        boolean z11;
        final String textToShow = str;
        C19981l.m26525g(tagName, "tagName");
        C19981l.m26525g(textToShow, "textToShow");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1576046457);
        int i11 = i10 | (c25613qMo31819i.mo31809O(tagName) ? 4 : 2) | (c25613qMo31819i.mo31809O(textToShow) ? 32 : 16);
        if ((i11 & 19) != 18 || !c25613qMo31819i.mo31820j()) {
            switch (tagName.hashCode()) {
                case 3344077:
                    z10 = false;
                    if (!tagName.equals("mark")) {
                        c25613qMo31819i.mo31810P(948174676);
                        c25613qMo31819i.m31917Y(z10);
                        textToShow = str;
                    } else {
                        c25613qMo31819i.mo31810P(947955382);
                        textToShow = str;
                        C23995S5.m30325b(textToShow, null, ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36216z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36248b.m24823d(c25613qMo31819i), c25613qMo31819i, (i11 >> 3) & 14, 0, 131066);
                        c25613qMo31819i = c25613qMo31819i;
                        c25613qMo31819i.m31917Y(false);
                    }
                    break;
                case 3704893:
                    z10 = false;
                    str2 = tagName;
                    if (str2.equals("year")) {
                        c25613qMo31819i.mo31810P(947482074);
                        if (C15564i.m19435r((Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b))) {
                            c25613qMo31819i.mo31810P(947539021);
                            m9626c(textToShow, c25613qMo31819i, (i11 >> 3) & 14);
                            c25613qMo31819i.m31917Y(false);
                        } else {
                            c25613qMo31819i.mo31810P(947651861);
                            C23995S5.m30325b(textToShow, null, ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36161A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36248b.m24823d(c25613qMo31819i), c25613qMo31819i, (i11 >> 3) & 14, 0, 131066);
                            c25613qMo31819i = c25613qMo31819i;
                            c25613qMo31819i.m31917Y(false);
                        }
                        c25613qMo31819i.m31917Y(false);
                    } else {
                        c25613qMo31819i.mo31810P(948174676);
                        c25613qMo31819i.m31917Y(z10);
                    }
                    textToShow = str;
                    break;
                case 104080000:
                    z10 = false;
                    str2 = tagName;
                    if (!str2.equals("month")) {
                        c25613qMo31819i.mo31810P(948174676);
                        c25613qMo31819i.m31917Y(z10);
                        textToShow = str;
                    } else {
                        c25613qMo31819i.mo31810P(947001946);
                        if (C15564i.m19435r((Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b))) {
                            c25613qMo31819i.mo31810P(947058893);
                            m9626c(textToShow, c25613qMo31819i, (i11 >> 3) & 14);
                            c25613qMo31819i.m31917Y(false);
                        } else {
                            c25613qMo31819i.mo31810P(947171733);
                            C23995S5.m30325b(textToShow, null, ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36161A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36248b.m24823d(c25613qMo31819i), c25613qMo31819i, (i11 >> 3) & 14, 0, 131066);
                            c25613qMo31819i = c25613qMo31819i;
                            c25613qMo31819i.m31917Y(false);
                        }
                        c25613qMo31819i.m31917Y(false);
                    }
                    break;
                case 1064901855:
                    if (tagName.equals("minutes")) {
                        c25613qMo31819i.mo31810P(946512177);
                        if (C15564i.m19435r((Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b))) {
                            c25613qMo31819i.mo31810P(946569372);
                            m9625b(textToShow, c25613qMo31819i, (i11 >> 3) & 14);
                            c25613qMo31819i.m31917Y(false);
                            z11 = false;
                        } else {
                            c25613qMo31819i.mo31810P(946698301);
                            z11 = false;
                            C23995S5.m30325b(textToShow, null, ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36216z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36248b.m24823d(c25613qMo31819i), c25613qMo31819i, (i11 >> 3) & 14, 0, 131066);
                            c25613qMo31819i = c25613qMo31819i;
                            c25613qMo31819i.m31917Y(false);
                        }
                        c25613qMo31819i.m31917Y(z11);
                        break;
                    }
                default:
                    z10 = false;
                    c25613qMo31819i.mo31810P(948174676);
                    c25613qMo31819i.m31917Y(z10);
                    textToShow = str;
                    break;
            }
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(tagName, textToShow, i10) { // from class: Vb.U

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ String f24139a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ String f24140b;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    C7118X.m9628e(this.f24139a, this.f24140b, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0125  */
    /* JADX WARN: Code duplicated, block: B:27:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: f */
    public static final void m9629f(final String str, InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613q;
        C25550S0 c25550s0M31919a0;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(392310868);
        if ((((c25613qMo31819i.mo31809O(str) ? 4 : 2) | i10) & 3) != 2 || !c25613qMo31819i.mo31820j()) {
            C1720k c1720kM2936b = C24577M.f83789a.m2936b(str);
            if (c1720kM2936b != null) {
                String str2 = (String) ((C1720k.a) c1720kM2936b.m2932b()).get(1);
                String str3 = (String) ((C1720k.a) c1720kM2936b.m2932b()).get(2);
                String str4 = (String) ((C1720k.a) c1720kM2936b.m2932b()).get(3);
                if (str4.length() == 0) {
                    c25613qMo31819i.mo31810P(-611138359);
                    m9628e(str2, str3, c25613qMo31819i, 0);
                    c25613qMo31819i.m31917Y(false);
                } else {
                    c25613qMo31819i.mo31810P(-610989559);
                    InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
                    C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14529j, c25613qMo31819i, 0);
                    int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(aVar, c25613qMo31819i);
                    InterfaceC21000g.f68439I.getClass();
                    C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
                    c25613qMo31819i.mo31801G();
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(aVar2);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    C25528H1.m31692c(c5574a1M8172a, InterfaceC21000g.a.f68445f, c25613qMo31819i);
                    C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
                    C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                    C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
                    C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
                    m9628e(str2, str3, c25613qMo31819i, 0);
                    C23995S5.m30325b(str4, null, ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36161A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36248b.m24823d(c25613qMo31819i), c25613qMo31819i, 0, 0, 131066);
                    c25613q = c25613qMo31819i;
                    c25613q.m31917Y(true);
                    c25613q.m31917Y(false);
                }
            }
            c25550s0M31919a0 = c25613q.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p(str, i10) { // from class: Vb.T

                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ String f24138a;

                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(1);
                        C7118X.m9629f(this.f24138a, (InterfaceC25604n) obj, iM16738m);
                        return Unit.f64582a;
                    }
                };
            }
        }
        c25613qMo31819i.mo31803I();
        c25613q = c25613qMo31819i;
        c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(str, i10) { // from class: Vb.T

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ String f24138a;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    C7118X.m9629f(this.f24138a, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
