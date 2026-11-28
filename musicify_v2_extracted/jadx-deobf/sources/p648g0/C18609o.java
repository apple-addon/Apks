package p648g0;

import android.content.Context;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.commerce.activities.C11269g;
import com.apple.android.music.library2.C12867q;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.mediaservices.amsuikit.p588ui.components.C16240e;
import com.apple.mediaservices.amsuikit.pageview.webcontainer.C16213y;
import kotlin.Unit;
import kotlin.jvm.internal.C19980k;
import p064Ck.C0711q0;
import p151H0.C1852h;
import p151H0.C1853i;
import p273N.C3778h;
import p273N.C3784n;
import p294O0.InterfaceC4280i;
import p377S.C5589f1;
import p377S.C5605l;
import p378S0.C5668r;
import p379S1.C5695T;
import p379S1.C5708k;
import p438V0.C7010r;
import p438V0.C7017y;
import p438V0.C7018z;
import p477X.C7544g;
import p518Z0.AbstractC8041c;
import p558b0.C9678f0;
import p610e0.C18218c;
import p610e0.C18219d;
import p610e0.InterfaceC18222g;
import p682i0.C19035g;
import p682i0.C19038j;
import p682i0.InterfaceC19036h;
import p757m1.InterfaceC20458A;
import p757m1.InterfaceC20527k;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p888u1.C23398c;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: g0.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18609o {

    /* JADX INFO: renamed from: a */
    public static final C5695T f59981a = new C5695T(true, 14);

    /* JADX INFO: renamed from: g0.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21238q<C7017y, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C18219d f59982a;

        public a(C18219d c18219d) {
            this.f59982a = c18219d;
        }

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(C7017y c7017y, InterfaceC25604n interfaceC25604n, Integer num) {
            long j10 = c7017y.f23614a;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            if ((iIntValue & 6) == 0) {
                iIntValue |= interfaceC25604n2.mo31816f(j10) ? 4 : 2;
            }
            if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 19) != 18)) {
                C18609o.m24737b(this.f59982a.f58581c, j10, interfaceC25604n2, (iIntValue << 3) & 112);
            } else {
                interfaceC25604n2.mo31803I();
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: g0.o$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class b extends C19980k implements InterfaceC21222a<C18218c> {
        @Override // p803oi.InterfaceC21222a
        public final C18218c invoke() {
            return ((InterfaceC19036h) this.receiver).mo25090Y();
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m24736a(InterfaceC18222g interfaceC18222g, C18218c c18218c, InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1904307118);
        int i11 = (c25613qMo31819i.mo31809O(interfaceC18222g) ? 4 : 2) | i10 | (c25613qMo31819i.mo31797C(c18218c) ? 32 : 16);
        if (c25613qMo31819i.mo31829s(i11 & 1, (i11 & 19) != 18)) {
            c25613qMo31819i.mo31810P(-1009482584);
            Context context = (Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
            c25613qMo31819i.m31917Y(false);
            boolean zMo31797C = c25613qMo31819i.mo31797C(c18218c) | ((i11 & 14) == 4) | c25613qMo31819i.mo31797C(context);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C16240e(c18218c, context, interfaceC18222g, 1);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            C3784n.m5767b(null, null, (InterfaceC21233l) objMo31795A, c25613qMo31819i, 0, 3);
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C11269g(interfaceC18222g, c18218c, i10);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m24737b(final int i10, final long j10, InterfaceC25604n interfaceC25604n, final int i11) {
        int i12;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1240244237);
        if ((i11 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31815e(i10) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31816f(j10) ? 32 : 16;
        }
        if (c25613qMo31819i.mo31829s(i12 & 1, (i12 & 19) != 18)) {
            Context context = (Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
            boolean zMo31809O = ((i12 & 14) == 4) | c25613qMo31819i.mo31809O(context);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31809O || objMo31795A == c26305a) {
                objMo31795A = Integer.valueOf(context.obtainStyledAttributes(new int[]{i10}).getResourceId(0, -1));
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            int iIntValue = ((Number) objMo31795A).intValue();
            if (iIntValue == -1) {
                C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: g0.l
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).intValue();
                            int iM16738m = C13017o.m16738m(i11 | 1);
                            C18609o.m24737b(i10, j10, (InterfaceC25604n) obj, iM16738m);
                            return Unit.f64582a;
                        }
                    };
                    return;
                }
                return;
            }
            AbstractC8041c abstractC8041cM29691a = C23398c.m29691a(iIntValue, c25613qMo31819i, 0);
            boolean z10 = (i12 & 112) == 32;
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (z10 || objMo31795A2 == c26305a) {
                objMo31795A2 = j10 == 16 ? null : new C7010r(j10, 5);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            C5605l.m8222a(C5668r.m8259a(C5589f1.m8203n(InterfaceC4280i.a.f14547a, C3778h.f12770j), abstractC8041cM29691a, null, InterfaceC20527k.a.f66631b, 0.0f, (C7018z) objMo31795A2, 22), c25613qMo31819i, 0);
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a1 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a1 != null) {
            c25550s0M31919a1.f87827d = new InterfaceC21237p() { // from class: g0.m
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int iM16738m = C13017o.m16738m(i11 | 1);
                    C18609o.m24737b(i10, j10, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m24738c(InterfaceC18222g interfaceC18222g, InterfaceC19036h interfaceC19036h, InterfaceC21222a<? extends InterfaceC20458A> interfaceC21222a, InterfaceC25604n interfaceC25604n, int i10) {
        int i11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-2040393164);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c25613qMo31819i.mo31809O(interfaceC18222g) : c25613qMo31819i.mo31797C(interfaceC18222g) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= (i10 & 64) == 0 ? c25613qMo31819i.mo31809O(interfaceC19036h) : c25613qMo31819i.mo31797C(interfaceC19036h) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21222a) ? 256 : 128;
        }
        boolean z10 = false;
        if (c25613qMo31819i.mo31829s(i11 & 1, (i11 & C13449BR.forceLyricsButtonEnabled) != 146)) {
            boolean z11 = (i11 & 112) == 32 || ((i11 & 64) != 0 && c25613qMo31819i.mo31809O(interfaceC19036h));
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (z11 || objMo31795A == c26305a) {
                objMo31795A = new C18611q(new C0711q0(new C7544g(interfaceC19036h, 3, interfaceC21222a)));
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            C18611q c18611q = (C18611q) objMo31795A;
            if ((i11 & 14) == 4 || ((i11 & 8) != 0 && c25613qMo31819i.mo31797C(interfaceC18222g))) {
                z10 = true;
            }
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (z10 || objMo31795A2 == c26305a) {
                objMo31795A2 = new C12867q(interfaceC18222g, 3);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            C5708k.m8288a(c18611q, (InterfaceC21222a) objMo31795A2, f59981a, C1853i.m3073c(1315155414, true, new C18608n(interfaceC19036h, 0, interfaceC18222g), c25613qMo31819i), c25613qMo31819i, 3456, 0);
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C16213y(interfaceC18222g, interfaceC19036h, interfaceC21222a, i10, 1);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m24739d(InterfaceC4280i interfaceC4280i, C1852h c1852h, InterfaceC25604n interfaceC25604n, int i10) {
        int i11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1392105195);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c1852h) ? 32 : 16;
        }
        if (c25613qMo31819i.mo31829s(i11 & 1, (i11 & 19) != 18)) {
            C19035g.m25254a(interfaceC4280i, C19038j.f60968a, c1852h, c25613qMo31819i, ((i11 << 6) & 7168) | (i11 & 14) | C13449BR.textColorOverride);
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C9678f0(interfaceC4280i, c1852h, i10, 1);
        }
    }
}
