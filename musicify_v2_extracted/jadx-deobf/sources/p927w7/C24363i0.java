package p927w7;

import android.content.Context;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import java.lang.reflect.Method;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p212K.C3058w;
import p228Kf.C3300f;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5620q;
import p438V0.C6981a0;
import p438V0.C7017y;
import p503Y5.C7935r;
import p539a0.C8365h;
import p568bc.C9916a;
import p688i6.C19102g;
import p757m1.InterfaceC20508a0;
import p776n7.C20765a;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p920w0.C23957N1;
import p920w0.C24196t2;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w7.i0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C24363i0 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f82327a = 0;

    /* JADX INFO: renamed from: w7.i0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
        Method enclosingMethod = a.class.getEnclosingMethod();
        if (enclosingMethod != null) {
            enclosingMethod.getName();
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m30553a(final InterfaceC4280i modifier, final C20765a.a aVar, final boolean z10, final InterfaceC21222a onClickCamera, InterfaceC25604n interfaceC25604n, final int i10) {
        boolean z11;
        C19981l.m26525g(modifier, "modifier");
        C19981l.m26525g(onClickCamera, "onClickCamera");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1472374915);
        int i11 = i10 | (c25613qMo31819i.mo31809O(modifier) ? 4 : 2) | (c25613qMo31819i.mo31797C(aVar) ? 32 : 16) | (c25613qMo31819i.mo31813c(z10) ? 256 : 128) | (c25613qMo31819i.mo31797C(onClickCamera) ? 2048 : 1024);
        if ((i11 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            Context context = (Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
            InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(aVar2, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar3 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar3);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            C5620q c5620q = C5620q.f19077a;
            c25613qMo31819i.mo31810P(-1475126154);
            List<String> list = aVar.f67428i;
            if (list == null) {
                z11 = false;
            } else if (list.size() > 1) {
                c25613qMo31819i.mo31810P(-476208150);
                C24345Z.m30546b(i11 & 14, modifier, list, c25613qMo31819i);
                c25613qMo31819i.m31917Y(false);
                z11 = false;
            } else {
                c25613qMo31819i.mo31810P(-476080554);
                InterfaceC4280i interfaceC4280iM8203n = C5589f1.m8203n(modifier, C13449BR.horizontalMargin);
                C19102g.a aVar4 = new C19102g.a(context);
                aVar4.f61181c = list.get(0);
                C7935r.m10399b(aVar4.m25311a(), null, interfaceC4280iM8203n, null, null, c25613qMo31819i, 48, 4088);
                if (!z10 && aVar.f67429j) {
                    InterfaceC4280i interfaceC4280iMo8226a = c5620q.mo8226a(C3058w.m4886b(C5589f1.m8203n(C3300f.m5179f(aVar2, C8365h.f29043a), 64), C7017y.m9469b(((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36202l, 0.2f), C6981a0.f23513a), InterfaceC4274c.a.f14524e);
                    c25613qMo31819i.mo31810P(1370136141);
                    boolean z12 = (i11 & 7168) == 2048;
                    Object objMo31795A = c25613qMo31819i.mo31795A();
                    if (z12 || objMo31795A == InterfaceC25604n.a.f87992a) {
                        objMo31795A = new C24196t2(1, onClickCamera);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    c25613qMo31819i.m31917Y(false);
                    C23957N1.m30300b((InterfaceC21222a) objMo31795A, interfaceC4280iMo8226a, false, null, null, C24352d.f82305a, c25613qMo31819i, 1572864, 60);
                    c25613qMo31819i = c25613qMo31819i;
                }
                z11 = false;
                c25613qMo31819i.m31917Y(false);
            }
            c25613qMo31819i.m31917Y(z11);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(aVar, z10, onClickCamera, i10) { // from class: w7.h0

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C20765a.a f82324b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ boolean f82325c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ InterfaceC21222a f82326d;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    C20765a.a aVar5 = this.f82324b;
                    boolean z13 = this.f82325c;
                    InterfaceC21222a interfaceC21222a = this.f82326d;
                    C24363i0.m30553a(this.f82323a, aVar5, z13, interfaceC21222a, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
