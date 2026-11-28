package p558b0;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p032Ba.C0331q;
import p048C4.C0558f;
import p108F.C1181H;
import p195J3.C2505j;
import p212K.C2980U;
import p212K.C3047s0;
import p253M0.C3584q;
import p292Nj.C4042B;
import p292Nj.InterfaceC4052G;
import p293O.C4271z1;
import p294O0.InterfaceC4280i;
import p335Q.InterfaceC4709k;
import p349Qd.C4787b;
import p355Qj.C4881o0;
import p377S.C5605l;
import p437V.C6954z;
import p438V0.C6966L;
import p457W.C7351s0;
import p683i1.C19079v;
import p683i1.InterfaceC19077t;
import p688i6.C19112q;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p808p1.C21471o0;
import p808p1.InterfaceC21448g1;
import p921w1.C24281v;
import p984z0.C25506A0;
import p984z0.C25512C0;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25546Q;
import p984z0.InterfaceC25604n;
import p985z1.AbstractC25684o;
import p985z1.C25654L;
import p985z1.C25659Q;
import p985z1.C25660S;
import p985z1.C25672c;
import p985z1.C25688s;

/* JADX INFO: renamed from: b0.T1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9639T1 {

    /* JADX INFO: renamed from: b */
    public C25672c f34904b;

    /* JADX INFO: renamed from: a */
    public final C25512C0 f34903a = C0558f.m1093h(null);

    /* JADX INFO: renamed from: c */
    public final C3584q<InterfaceC21233l<C9685h1, Unit>> f34905c = new C3584q<>();

    /* JADX INFO: renamed from: b0.T1$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.foundation.text.TextLinkScope$LinksComposables$1$3$1", m24904f = "TextLinkScope.kt", m24905l = {C13449BR.isPreviewPlaying}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f34906a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C9647W0 f34907b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C9647W0 c9647w0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f34907b = c9647w0;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f34907b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object obj2 = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f34906a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f34906a = 1;
                C9647W0 c9647w0 = this.f34907b;
                c9647w0.getClass();
                C1181H c1181h = new C1181H((Object) null);
                C4881o0 c4881o0Mo6987c = c9647w0.f34954a.mo6987c();
                C9644V0 c9644v0 = new C9644V0(c1181h, c9647w0);
                c4881o0Mo6987c.getClass();
                Object objM7109l = C4881o0.m7109l(c4881o0Mo6987c, c9644v0, this);
                if (objM7109l != obj2) {
                    objM7109l = Unit.f64582a;
                }
                if (objM7109l == obj2) {
                    return obj2;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: b0.T1$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC25546Q {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC21233l f34909b;

        public b(InterfaceC21233l interfaceC21233l) {
            this.f34909b = interfaceC21233l;
        }

        @Override // p984z0.InterfaceC25546Q
        public final void dispose() {
            C9639T1.this.f34905c.remove(this.f34909b);
        }
    }

    public C9639T1(C25672c c25672c) {
        this.f34904b = c25672c.m32012a(new C4042B(3));
    }

    /* JADX INFO: renamed from: c */
    public static C25672c.d m13998c(C25672c.d dVar, C25659Q c25659q) {
        C25688s c25688s = c25659q.f88232b;
        int iM32038c = c25688s.m32038c(c25688s.f88320f - 1, false);
        if (dVar.f88276b < iM32038c) {
            return C25672c.d.m32026a(dVar, null, 0, Math.min(dVar.f88277c, iM32038c), 11);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final void m13999a(InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1154651354);
        char c10 = 2;
        int i11 = (c25613qMo31819i.mo31797C(this) ? 4 : 2) | i10;
        if (c25613qMo31819i.mo31829s(i11 & 1, (i11 & 3) != 2)) {
            InterfaceC21448g1 interfaceC21448g1 = (InterfaceC21448g1) c25613qMo31819i.mo31835y(C21471o0.f69661r);
            C25672c c25672c = this.f34904b;
            List listM32013b = c25672c.m32013b(c25672c.f88265b.length());
            int size = listM32013b.size();
            int i12 = 0;
            while (i12 < size) {
                C25672c.d dVar = (C25672c.d) listM32013b.get(i12);
                if (dVar.f88276b != dVar.f88277c) {
                    c25613qMo31819i.mo31810P(725478935);
                    Object objMo31795A = c25613qMo31819i.mo31795A();
                    InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                    if (objMo31795A == c26305a) {
                        objMo31795A = C2505j.m3997c(c25613qMo31819i);
                    }
                    InterfaceC4709k interfaceC4709k = (InterfaceC4709k) objMo31795A;
                    InterfaceC4280i interfaceC4280iM9336a = C6966L.m9336a(InterfaceC4280i.a.f14547a, new C6954z(this, 1, dVar));
                    Object objMo31795A2 = c25613qMo31819i.mo31795A();
                    if (objMo31795A2 == c26305a) {
                        objMo31795A2 = new C0331q(2);
                        c25613qMo31819i.mo31830t(objMo31795A2);
                    }
                    InterfaceC4280i interfaceC4280iM4872a = C3047s0.m4872a(C24281v.m30493b(interfaceC4280iM9336a, false, (InterfaceC21233l) objMo31795A2).mo6436d1(new C9654Y1(new C9636S1(this, dVar))), interfaceC4709k);
                    InterfaceC19077t.f61088a.getClass();
                    InterfaceC4280i interfaceC4280iM7064h = C4787b.m7064h(interfaceC4280iM4872a, C19079v.f61092c);
                    boolean zMo31797C = c25613qMo31819i.mo31797C(this) | c25613qMo31819i.mo31809O(dVar) | c25613qMo31819i.mo31797C(interfaceC21448g1);
                    Object objMo31795A3 = c25613qMo31819i.mo31795A();
                    if (zMo31797C || objMo31795A3 == c26305a) {
                        objMo31795A3 = new C9628P1(this, dVar, interfaceC21448g1, 0);
                        c25613qMo31819i.mo31830t(objMo31795A3);
                    }
                    C5605l.m8222a(C2980U.m4802d(interfaceC4280iM7064h, interfaceC4709k, null, false, null, (InterfaceC21222a) objMo31795A3, 508), c25613qMo31819i, 0);
                    AbstractC25684o abstractC25684o = (AbstractC25684o) dVar.f88275a;
                    C25660S c25660sMo32033b = abstractC25684o.mo32033b();
                    if (c25660sMo32033b == null || (c25660sMo32033b.f88237a == null && c25660sMo32033b.f88238b == null && c25660sMo32033b.f88239c == null && c25660sMo32033b.f88240d == null)) {
                        c25613qMo31819i.mo31810P(716130110);
                    } else {
                        c25613qMo31819i.mo31810P(726303039);
                        Object objMo31795A4 = c25613qMo31819i.mo31795A();
                        if (objMo31795A4 == c26305a) {
                            objMo31795A4 = new C9647W0(interfaceC4709k);
                            c25613qMo31819i.mo31830t(objMo31795A4);
                        }
                        C9647W0 c9647w0 = (C9647W0) objMo31795A4;
                        Unit unit = Unit.f64582a;
                        Object objMo31795A5 = c25613qMo31819i.mo31795A();
                        if (objMo31795A5 == c26305a) {
                            objMo31795A5 = new a(c9647w0, null);
                            c25613qMo31819i.mo31830t(objMo31795A5);
                        }
                        C25555V.m31754g(unit, (InterfaceC21237p) objMo31795A5, c25613qMo31819i);
                        Boolean boolValueOf = Boolean.valueOf((c9647w0.f34955b.mo31950p() & 2) != 0);
                        C25506A0 c25506a0 = c9647w0.f34955b;
                        Boolean boolValueOf2 = Boolean.valueOf((c25506a0.mo31950p() & 1) != 0);
                        Boolean boolValueOf3 = Boolean.valueOf((c25506a0.mo31950p() & 4) != 0);
                        C25660S c25660sMo32033b2 = abstractC25684o.mo32033b();
                        C25654L c25654l = c25660sMo32033b2 != null ? c25660sMo32033b2.f88237a : null;
                        C25660S c25660sMo32033b3 = abstractC25684o.mo32033b();
                        C25654L c25654l2 = c25660sMo32033b3 != null ? c25660sMo32033b3.f88238b : null;
                        C25660S c25660sMo32033b4 = abstractC25684o.mo32033b();
                        C25654L c25654l3 = c25660sMo32033b4 != null ? c25660sMo32033b4.f88239c : null;
                        C25660S c25660sMo32033b5 = abstractC25684o.mo32033b();
                        Object[] objArr = {boolValueOf, boolValueOf2, boolValueOf3, c25654l, c25654l2, c25654l3, c25660sMo32033b5 != null ? c25660sMo32033b5.f88240d : null};
                        boolean zMo31797C2 = c25613qMo31819i.mo31797C(this) | c25613qMo31819i.mo31809O(dVar);
                        Object objMo31795A6 = c25613qMo31819i.mo31795A();
                        if (zMo31797C2 || objMo31795A6 == c26305a) {
                            objMo31795A6 = new C9631Q1(this, dVar, c9647w0, 0);
                            c25613qMo31819i.mo31830t(objMo31795A6);
                        }
                        m14000b(objArr, (InterfaceC21233l) objMo31795A6, c25613qMo31819i, (i11 << 6) & 896);
                    }
                    c25613qMo31819i.m31917Y(false);
                } else {
                    c25613qMo31819i.mo31810P(716130110);
                }
                c25613qMo31819i.m31917Y(false);
                i12++;
                c10 = c10;
            }
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C9633R1(i10, 0, this);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m14000b(Object[] objArr, InterfaceC21233l<? super C9685h1, Unit> interfaceC21233l, InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-2083052099);
        int i11 = (i10 & 48) == 0 ? (c25613qMo31819i.mo31797C(interfaceC21233l) ? 32 : 16) | i10 : i10;
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31797C(this) ? 256 : 128;
        }
        c25613qMo31819i.mo31800F(-358306546, Integer.valueOf(objArr.length));
        int i12 = i11 | (c25613qMo31819i.mo31815e(objArr.length) ? 4 : 0);
        for (Object obj : objArr) {
            i12 |= c25613qMo31819i.mo31797C(obj) ? 4 : 0;
        }
        c25613qMo31819i.m31917Y(false);
        if ((i12 & 14) == 0) {
            i12 |= 2;
        }
        if (c25613qMo31819i.mo31829s(i12 & 1, (i12 & C13449BR.forceLyricsButtonEnabled) != 146)) {
            C19112q c19112q = new C19112q(2);
            c19112q.m25320a(interfaceC21233l);
            c19112q.m25321b(objArr);
            ArrayList arrayList = (ArrayList) c19112q.f61234a;
            Object[] array = arrayList.toArray(new Object[arrayList.size()]);
            boolean zMo31797C = c25613qMo31819i.mo31797C(this) | ((i12 & 112) == 32);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C4271z1(this, 5, interfaceC21233l);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            C25555V.m31751d(array, (InterfaceC21233l) objMo31795A, c25613qMo31819i);
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C7351s0(this, objArr, interfaceC21233l, i10, 1);
        }
    }
}
