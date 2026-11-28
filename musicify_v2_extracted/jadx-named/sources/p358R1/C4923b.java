package p358R1;

import ai.C8541r;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Region;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import androidx.compose.p555ui.platform.ViewTreeObserverOnGlobalLayoutListenerC8824a;
import androidx.lifecycle.InterfaceC9131C;
import bi.C10086y;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13019q;
import com.google.android.exoplayer2.C16311C;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19968J;
import kotlin.jvm.internal.C19981l;
import p022B0.C0212c;
import p089E1.C0953M;
import p108F.C1180G;
import p149Gj.C1710a;
import p204Jc.C2859a;
import p210Ji.C2933e;
import p231Ki.C3369n;
import p253M0.C3587t;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p294O0.InterfaceC4280i;
import p295O1.C4287a;
import p295O1.C4298l;
import p295O1.C4305s;
import p295O1.InterfaceC4289c;
import p378S0.C5662l;
import p379S1.C5715r;
import p419U0.C6544d;
import p438V0.C6984c;
import p438V0.InterfaceC7016x;
import p457W.C7296K;
import p478X0.InterfaceC7568e;
import p649g1.C18623c;
import p663h1.C18862b;
import p663h1.C18866f;
import p663h1.C18867g;
import p683i1.C19044F;
import p728k5.InterfaceC19679e;
import p741l1.C20115a;
import p757m1.AbstractC20556y0;
import p757m1.C20534n0;
import p757m1.InterfaceC20458A;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20508a0;
import p757m1.InterfaceC20510b0;
import p757m1.InterfaceC20514d0;
import p757m1.InterfaceC20547u;
import p757m1.InterfaceC20549v;
import p771n2.C20728b;
import p786o1.AbstractC21012m;
import p786o1.C20949A0;
import p786o1.C20956E;
import p786o1.C20991b0;
import p786o1.C21008k;
import p786o1.C21030v;
import p786o1.InterfaceC20971L0;
import p786o1.InterfaceC21021q0;
import p786o1.InterfaceC21023r0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p808p1.C21382C1;
import p808p1.C21464m;
import p902ui.C23539j;
import p921w1.C24281v;
import p921w1.InterfaceC24253L;
import p943x2.C24861E;
import p943x2.C24876U;
import p943x2.C24877V;
import p943x2.C24894p;
import p943x2.InterfaceC24893o;
import p943x2.InterfaceC24895q;
import p984z0.AbstractC25634x;
import p984z0.InterfaceC25592j;

/* JADX INFO: renamed from: R1.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C4923b extends ViewGroup implements InterfaceC24893o, InterfaceC25592j, InterfaceC21023r0, InterfaceC24895q {

    /* JADX INFO: renamed from: f0 */
    public static final b f16509f0 = b.f16537a;

    /* JADX INFO: renamed from: H */
    public final int[] f16510H;

    /* JADX INFO: renamed from: L */
    public long f16511L;

    /* JADX INFO: renamed from: M */
    public C24877V f16512M;

    /* JADX INFO: renamed from: Q */
    public InterfaceC21233l<? super C6544d, Unit> f16513Q;

    /* JADX INFO: renamed from: T */
    public final q f16514T;

    /* JADX INFO: renamed from: U */
    public final p f16515U;

    /* JADX INFO: renamed from: V */
    public InterfaceC21233l<? super Boolean, Unit> f16516V;

    /* JADX INFO: renamed from: W */
    public final int[] f16517W;

    /* JADX INFO: renamed from: a */
    public final C18862b f16518a;

    /* JADX INFO: renamed from: a0 */
    public int f16519a0;

    /* JADX INFO: renamed from: b */
    public final View f16520b;

    /* JADX INFO: renamed from: b0 */
    public int f16521b0;

    /* JADX INFO: renamed from: c */
    public final InterfaceC21021q0 f16522c;

    /* JADX INFO: renamed from: c0 */
    public final C24894p f16523c0;

    /* JADX INFO: renamed from: d */
    public InterfaceC21222a<Unit> f16524d;

    /* JADX INFO: renamed from: d0 */
    public boolean f16525d0;

    /* JADX INFO: renamed from: e */
    public boolean f16526e;

    /* JADX INFO: renamed from: e0 */
    public final C20956E f16527e0;

    /* JADX INFO: renamed from: f */
    public InterfaceC21222a<Unit> f16528f;

    /* JADX INFO: renamed from: g */
    public InterfaceC21222a<Unit> f16529g;

    /* JADX INFO: renamed from: h */
    public InterfaceC4280i f16530h;

    /* JADX INFO: renamed from: j */
    public InterfaceC21233l<? super InterfaceC4280i, Unit> f16531j;

    /* JADX INFO: renamed from: k */
    public InterfaceC4289c f16532k;

    /* JADX INFO: renamed from: l */
    public InterfaceC21233l<? super InterfaceC4289c, Unit> f16533l;

    /* JADX INFO: renamed from: x */
    public InterfaceC9131C f16534x;

    /* JADX INFO: renamed from: y */
    public InterfaceC19679e f16535y;

    /* JADX INFO: renamed from: R1.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends C24876U.b {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C4940s f16536b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C4940s c4940s) {
            super(1);
            this.f16536b = c4940s;
        }

        @Override // p943x2.C24876U.b
        /* JADX INFO: renamed from: c */
        public final C24877V mo7167c(C24877V c24877v, List<C24876U> list) {
            return this.f16536b.m7160h(c24877v);
        }

        @Override // p943x2.C24876U.b
        /* JADX INFO: renamed from: d */
        public final C24876U.a mo7168d(C24876U c24876u, C24876U.a aVar) {
            C21030v c21030v = this.f16536b.f16527e0.f68163i0.f68351c;
            if (c21030v.f68485z0.f14548H) {
                long jM1678s = C0953M.m1678s(c21030v.mo26995I(0L));
                int i10 = (int) (jM1678s >> 32);
                if (i10 < 0) {
                    i10 = 0;
                }
                int i11 = (int) (jM1678s & 4294967295L);
                if (i11 < 0) {
                    i11 = 0;
                }
                long jMo26997a = C1710a.m2899m(c21030v).mo26997a();
                int i12 = (int) (jMo26997a >> 32);
                int i13 = (int) (jMo26997a & 4294967295L);
                long j10 = c21030v.f66672c;
                long jM1678s2 = C0953M.m1678s(c21030v.mo26995I((((long) Float.floatToRawIntBits((int) (j10 >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (j10 & 4294967295L))) & 4294967295L)));
                int i14 = i12 - ((int) (jM1678s2 >> 32));
                if (i14 < 0) {
                    i14 = 0;
                }
                int i15 = i13 - ((int) (jM1678s2 & 4294967295L));
                int i16 = i15 >= 0 ? i15 : 0;
                if (i10 != 0 || i11 != 0 || i14 != 0 || i16 != 0) {
                    return new C24876U.a(C4923b.m7155d(aVar.f84657a, i10, i11, i14, i16), C4923b.m7155d(aVar.f84658b, i10, i11, i14, i16));
                }
            }
            return aVar;
        }
    }

    /* JADX INFO: renamed from: R1.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC19983n implements InterfaceC21233l<C4923b, Unit> {

        /* JADX INFO: renamed from: a */
        public static final b f16537a = new b(1);

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(C4923b c4923b) {
            C4923b c4923b2 = c4923b;
            c4923b2.getHandler().post(new RunnableC4924c(c4923b2.f16514T, 0));
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: R1.b$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC19983n implements InterfaceC21233l<InterfaceC4280i, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C20956E f16538a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC4280i f16539b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C20956E c20956e, InterfaceC4280i interfaceC4280i) {
            super(1);
            this.f16538a = c20956e;
            this.f16539b = interfaceC4280i;
        }

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(InterfaceC4280i interfaceC4280i) {
            this.f16538a.mo27589j(interfaceC4280i.mo6436d1(this.f16539b));
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: R1.b$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends AbstractC19983n implements InterfaceC21233l<InterfaceC4289c, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C20956E f16540a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C20956E c20956e) {
            super(1);
            this.f16540a = c20956e;
        }

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(InterfaceC4289c interfaceC4289c) {
            this.f16540a.m27591k0(interfaceC4289c);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: R1.b$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends AbstractC19983n implements InterfaceC21233l<InterfaceC21021q0, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C4940s f16541a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C20956E f16542b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C4940s c4940s, C20956E c20956e) {
            super(1);
            this.f16541a = c4940s;
            this.f16542b = c20956e;
        }

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(InterfaceC21021q0 interfaceC21021q0) {
            InterfaceC21021q0 interfaceC21021q1 = interfaceC21021q0;
            ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a = interfaceC21021q1 instanceof ViewTreeObserverOnGlobalLayoutListenerC8824a ? (ViewTreeObserverOnGlobalLayoutListenerC8824a) interfaceC21021q1 : null;
            C4940s c4940s = this.f16541a;
            if (viewTreeObserverOnGlobalLayoutListenerC8824a != null) {
                HashMap<C4923b, C20956E> holderToLayoutNode = viewTreeObserverOnGlobalLayoutListenerC8824a.getAndroidViewsHandler$ui().getHolderToLayoutNode();
                C20956E c20956e = this.f16542b;
                holderToLayoutNode.put(c4940s, c20956e);
                viewTreeObserverOnGlobalLayoutListenerC8824a.getAndroidViewsHandler$ui().addView(c4940s);
                viewTreeObserverOnGlobalLayoutListenerC8824a.getAndroidViewsHandler$ui().getLayoutNodeToHolder().put(c20956e, c4940s);
                c4940s.setImportantForAccessibility(1);
                C24861E.m30926k(c4940s, new C21464m(viewTreeObserverOnGlobalLayoutListenerC8824a, c20956e, viewTreeObserverOnGlobalLayoutListenerC8824a));
            }
            if (c4940s.getView().getParent() != c4940s) {
                c4940s.addView(c4940s.getView());
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: R1.b$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends AbstractC19983n implements InterfaceC21233l<InterfaceC21021q0, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C4940s f16543a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(C4940s c4940s) {
            super(1);
            this.f16543a = c4940s;
        }

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(InterfaceC21021q0 interfaceC21021q0) {
            InterfaceC21021q0 interfaceC21021q1 = interfaceC21021q0;
            ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a = interfaceC21021q1 instanceof ViewTreeObserverOnGlobalLayoutListenerC8824a ? (ViewTreeObserverOnGlobalLayoutListenerC8824a) interfaceC21021q1 : null;
            C4940s c4940s = this.f16543a;
            if (viewTreeObserverOnGlobalLayoutListenerC8824a != null) {
                viewTreeObserverOnGlobalLayoutListenerC8824a.getAndroidViewsHandler$ui().removeViewInLayout(c4940s);
                C19968J.m26504b(viewTreeObserverOnGlobalLayoutListenerC8824a.getAndroidViewsHandler$ui().getLayoutNodeToHolder()).remove(viewTreeObserverOnGlobalLayoutListenerC8824a.getAndroidViewsHandler$ui().getHolderToLayoutNode().remove(c4940s));
                c4940s.setImportantForAccessibility(0);
            }
            c4940s.removeAllViewsInLayout();
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: R1.b$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g implements InterfaceC20508a0 {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C4940s f16544a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C20956E f16545b;

        /* JADX INFO: renamed from: R1.b$g$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends AbstractC19983n implements InterfaceC21233l<AbstractC20556y0.a, Unit> {

            /* JADX INFO: renamed from: a */
            public static final a f16546a = new a(1);

            @Override // p803oi.InterfaceC21233l
            public final /* bridge */ /* synthetic */ Unit invoke(AbstractC20556y0.a aVar) {
                return Unit.f64582a;
            }
        }

        /* JADX INFO: renamed from: R1.b$g$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends AbstractC19983n implements InterfaceC21233l<AbstractC20556y0.a, Unit> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C4940s f16547a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C20956E f16548b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C4940s c4940s, C20956E c20956e) {
                super(1);
                this.f16547a = c4940s;
                this.f16548b = c20956e;
            }

            @Override // p803oi.InterfaceC21233l
            public final Unit invoke(AbstractC20556y0.a aVar) {
                C4925d.m7169a(this.f16547a, this.f16548b);
                return Unit.f64582a;
            }
        }

        public g(C4940s c4940s, C20956E c20956e) {
            this.f16544a = c4940s;
            this.f16545b = c20956e;
        }

        @Override // p757m1.InterfaceC20508a0
        /* JADX INFO: renamed from: g */
        public final int mo2982g(InterfaceC20549v interfaceC20549v, List<? extends InterfaceC20547u> list, int i10) {
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            C4940s c4940s = this.f16544a;
            ViewGroup.LayoutParams layoutParams = c4940s.getLayoutParams();
            C19981l.m26522d(layoutParams);
            c4940s.measure(iMakeMeasureSpec, C4923b.m7154c(c4940s, 0, i10, layoutParams.height));
            return c4940s.getMeasuredWidth();
        }

        @Override // p757m1.InterfaceC20508a0
        /* JADX INFO: renamed from: h */
        public final InterfaceC20510b0 mo2983h(InterfaceC20514d0 interfaceC20514d0, List<? extends InterfaceC20506Z> list, long j10) {
            C4940s c4940s = this.f16544a;
            int childCount = c4940s.getChildCount();
            C10086y c10086y = C10086y.f36820a;
            if (childCount == 0) {
                return interfaceC20514d0.mo9770G0(C4287a.m6455j(j10), C4287a.m6454i(j10), c10086y, a.f16546a);
            }
            if (C4287a.m6455j(j10) != 0) {
                c4940s.getChildAt(0).setMinimumWidth(C4287a.m6455j(j10));
            }
            if (C4287a.m6454i(j10) != 0) {
                c4940s.getChildAt(0).setMinimumHeight(C4287a.m6454i(j10));
            }
            int iM6455j = C4287a.m6455j(j10);
            int iM6453h = C4287a.m6453h(j10);
            ViewGroup.LayoutParams layoutParams = c4940s.getLayoutParams();
            C19981l.m26522d(layoutParams);
            int iM7154c = C4923b.m7154c(c4940s, iM6455j, iM6453h, layoutParams.width);
            int iM6454i = C4287a.m6454i(j10);
            int iM6452g = C4287a.m6452g(j10);
            ViewGroup.LayoutParams layoutParams2 = c4940s.getLayoutParams();
            C19981l.m26522d(layoutParams2);
            c4940s.measure(iM7154c, C4923b.m7154c(c4940s, iM6454i, iM6452g, layoutParams2.height));
            return interfaceC20514d0.mo9770G0(c4940s.getMeasuredWidth(), c4940s.getMeasuredHeight(), c10086y, new b(c4940s, this.f16545b));
        }

        @Override // p757m1.InterfaceC20508a0
        /* JADX INFO: renamed from: j */
        public final int mo2984j(InterfaceC20549v interfaceC20549v, List<? extends InterfaceC20547u> list, int i10) {
            C4940s c4940s = this.f16544a;
            ViewGroup.LayoutParams layoutParams = c4940s.getLayoutParams();
            C19981l.m26522d(layoutParams);
            c4940s.measure(C4923b.m7154c(c4940s, 0, i10, layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
            return c4940s.getMeasuredHeight();
        }

        @Override // p757m1.InterfaceC20508a0
        /* JADX INFO: renamed from: k */
        public final int mo2985k(InterfaceC20549v interfaceC20549v, List<? extends InterfaceC20547u> list, int i10) {
            C4940s c4940s = this.f16544a;
            ViewGroup.LayoutParams layoutParams = c4940s.getLayoutParams();
            C19981l.m26522d(layoutParams);
            c4940s.measure(C4923b.m7154c(c4940s, 0, i10, layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
            return c4940s.getMeasuredHeight();
        }

        @Override // p757m1.InterfaceC20508a0
        /* JADX INFO: renamed from: l */
        public final int mo2986l(InterfaceC20549v interfaceC20549v, List<? extends InterfaceC20547u> list, int i10) {
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            C4940s c4940s = this.f16544a;
            ViewGroup.LayoutParams layoutParams = c4940s.getLayoutParams();
            C19981l.m26522d(layoutParams);
            c4940s.measure(iMakeMeasureSpec, C4923b.m7154c(c4940s, 0, i10, layoutParams.height));
            return c4940s.getMeasuredWidth();
        }
    }

    /* JADX INFO: renamed from: R1.b$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends AbstractC19983n implements InterfaceC21233l<InterfaceC24253L, Unit> {

        /* JADX INFO: renamed from: a */
        public static final h f16549a = new h(1);

        @Override // p803oi.InterfaceC21233l
        public final /* bridge */ /* synthetic */ Unit invoke(InterfaceC24253L interfaceC24253L) {
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: R1.b$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends AbstractC19983n implements InterfaceC21233l<InterfaceC7568e, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C4940s f16550a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C20956E f16551b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C4940s f16552c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(C4940s c4940s, C20956E c20956e, C4940s c4940s2) {
            super(1);
            this.f16550a = c4940s;
            this.f16551b = c20956e;
            this.f16552c = c4940s2;
        }

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(InterfaceC7568e interfaceC7568e) {
            InterfaceC7016x interfaceC7016xM10019a = interfaceC7568e.mo10004E1().m10019a();
            C4940s c4940s = this.f16550a;
            if (c4940s.getView().getVisibility() != 8) {
                c4940s.f16525d0 = true;
                ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a = this.f16551b.f68137L;
                if (viewTreeObserverOnGlobalLayoutListenerC8824a == null) {
                    viewTreeObserverOnGlobalLayoutListenerC8824a = null;
                }
                if (viewTreeObserverOnGlobalLayoutListenerC8824a != null) {
                    Canvas canvasM9427b = C6984c.m9427b(interfaceC7016xM10019a);
                    viewTreeObserverOnGlobalLayoutListenerC8824a.getAndroidViewsHandler$ui().getClass();
                    this.f16552c.draw(canvasM9427b);
                }
                c4940s.f16525d0 = false;
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: R1.b$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends AbstractC19983n implements InterfaceC21233l<InterfaceC20458A, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C4940s f16553a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C20956E f16554b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(C4940s c4940s, C20956E c20956e) {
            super(1);
            this.f16553a = c4940s;
            this.f16554b = c20956e;
        }

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(InterfaceC20458A interfaceC20458A) {
            WindowInsets windowInsetsM30984g;
            C4940s c4940s = this.f16553a;
            C4925d.m7169a(c4940s, this.f16554b);
            c4940s.f16522c.mo11477e();
            int[] iArr = c4940s.f16510H;
            int i10 = iArr[0];
            int i11 = iArr[1];
            c4940s.getView().getLocationOnScreen(iArr);
            long j10 = c4940s.f16511L;
            long jMo26997a = interfaceC20458A.mo26997a();
            c4940s.f16511L = jMo26997a;
            C24877V c24877v = c4940s.f16512M;
            if (c24877v != null && ((i10 != iArr[0] || i11 != iArr[1] || !C4298l.m6491b(j10, jMo26997a)) && (windowInsetsM30984g = c4940s.m7160h(c24877v).m30984g()) != null)) {
                c4940s.getView().dispatchApplyWindowInsets(windowInsetsM30984g);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: R1.b$k */
    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends AbstractC19983n implements InterfaceC21233l<InterfaceC21233l<? super C6544d, ? extends Unit>, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C4940s f16555a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(C4940s c4940s) {
            super(1);
            this.f16555a = c4940s;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(InterfaceC21233l<? super C6544d, ? extends Unit> interfaceC21233l) {
            this.f16555a.f16513Q = interfaceC21233l;
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: R1.b$l */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.ui.viewinterop.AndroidViewHolder$onNestedFling$1", m24904f = "AndroidViewHolder.android.kt", m24905l = {633, 635}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class l extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f16556a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ boolean f16557b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C4923b f16558c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ long f16559d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(boolean z10, C4923b c4923b, long j10, Continuation<? super l> continuation) {
            super(2, continuation);
            this.f16557b = z10;
            this.f16558c = c4923b;
            this.f16559d = j10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new l(this.f16557b, this.f16558c, this.f16559d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((l) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0032, code lost:
        
            if (r11 == r0) goto L18;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0048, code lost:
        
            if (r11 == r0) goto L18;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f16556a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C4923b c4923b = this.f16558c;
                if (this.f16557b) {
                    this.f16556a = 2;
                    obj = c4923b.f16518a.m25099a(this.f16559d, 0L, this);
                } else {
                    this.f16556a = 1;
                    obj = c4923b.f16518a.m25099a(0L, this.f16559d, this);
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                C8541r.m11034b(obj);
                ((C4305s) obj).getClass();
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                ((C4305s) obj).getClass();
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: R1.b$m */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.ui.viewinterop.AndroidViewHolder$onNestedPreFling$1", m24904f = "AndroidViewHolder.android.kt", m24905l = {644}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class m extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f16560a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ long f16562c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(long j10, Continuation<? super m> continuation) {
            super(2, continuation);
            this.f16562c = j10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C4923b.this.new m(this.f16562c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((m) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f16560a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C4923b c4923b = C4923b.this;
                this.f16560a = 1;
                if (c4923b.f16518a.m25100b(this.f16562c, this) == enumC18475a) {
                    return enumC18475a;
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

    /* JADX INFO: renamed from: R1.b$n */
    /* JADX INFO: compiled from: MusicApp */
    public static final class n extends AbstractC19983n implements InterfaceC21222a<Unit> {

        /* JADX INFO: renamed from: a */
        public static final n f16563a = new n(0);

        @Override // p803oi.InterfaceC21222a
        public final /* bridge */ /* synthetic */ Unit invoke() {
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: R1.b$o */
    /* JADX INFO: compiled from: MusicApp */
    public static final class o extends AbstractC19983n implements InterfaceC21222a<Unit> {

        /* JADX INFO: renamed from: a */
        public static final o f16564a = new o(0);

        @Override // p803oi.InterfaceC21222a
        public final /* bridge */ /* synthetic */ Unit invoke() {
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: R1.b$p */
    /* JADX INFO: compiled from: MusicApp */
    public static final class p extends AbstractC19983n implements InterfaceC21222a<Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C4940s f16565a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(C4940s c4940s) {
            super(0);
            this.f16565a = c4940s;
        }

        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() {
            this.f16565a.getLayoutNode().m27569N();
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: R1.b$q */
    /* JADX INFO: compiled from: MusicApp */
    public static final class q extends AbstractC19983n implements InterfaceC21222a<Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C4940s f16566a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(C4940s c4940s) {
            super(0);
            this.f16566a = c4940s;
        }

        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() {
            C4940s c4940s = this.f16566a;
            if (c4940s.f16526e && c4940s.isAttachedToWindow() && c4940s.getView().getParent() == c4940s) {
                C20949A0 snapshotObserver = c4940s.getSnapshotObserver();
                snapshotObserver.f68113a.m5563c(c4940s, C4923b.f16509f0, c4940s.getUpdate());
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: R1.b$r */
    /* JADX INFO: compiled from: MusicApp */
    public static final class r extends AbstractC19983n implements InterfaceC21222a<Unit> {

        /* JADX INFO: renamed from: a */
        public static final r f16567a = new r(0);

        @Override // p803oi.InterfaceC21222a
        public final /* bridge */ /* synthetic */ Unit invoke() {
            return Unit.f64582a;
        }
    }

    public C4923b(Context context, AbstractC25634x abstractC25634x, int i10, C18862b c18862b, View view, InterfaceC21021q0 interfaceC21021q0) {
        super(context);
        this.f16518a = c18862b;
        this.f16520b = view;
        this.f16522c = interfaceC21021q0;
        if (abstractC25634x != null) {
            LinkedHashMap linkedHashMap = C21382C1.f69467a;
            setTag(R.id.androidx_compose_ui_view_composition_context, abstractC25634x);
        }
        setSaveFromParentEnabled(false);
        addView(view);
        C4940s c4940s = (C4940s) this;
        C24861E.m30928m(this, new a(c4940s));
        C24861E.d.m30944m(this, this);
        this.f16524d = r.f16567a;
        this.f16528f = o.f16564a;
        this.f16529g = n.f16563a;
        InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
        this.f16530h = aVar;
        this.f16532k = C18623c.m24747b();
        this.f16510H = new int[2];
        this.f16511L = 0L;
        this.f16514T = new q(c4940s);
        this.f16515U = new p(c4940s);
        this.f16517W = new int[2];
        this.f16519a0 = Integer.MIN_VALUE;
        this.f16521b0 = Integer.MIN_VALUE;
        this.f16523c0 = new C24894p();
        C20956E c20956e = new C20956E(3);
        c20956e.f68138M = c4940s;
        InterfaceC4280i interfaceC4280iM30493b = C24281v.m30493b(C18866f.m25102a(aVar, C4925d.f16570a, c18862b), true, h.f16549a);
        C19044F c19044f = new C19044F();
        c19044f.f60986a = new C5715r(c4940s, 1);
        C3369n c3369n = new C3369n();
        C3369n c3369n2 = c19044f.f60987b;
        if (c3369n2 != null) {
            c3369n2.f11380b = null;
        }
        c19044f.f60987b = c3369n;
        c3369n.f11380b = c19044f;
        setOnRequestDisallowInterceptTouchEvent$ui(c3369n);
        InterfaceC4280i interfaceC4280iMo6436d1 = C20534n0.m27074a(C5662l.m8256a(interfaceC4280iM30493b.mo6436d1(c19044f), new i(c4940s, c20956e, c4940s)), new j(c4940s, c20956e)).mo6436d1(new C4927f(new k(c4940s)));
        c20956e.mo27589j(this.f16530h.mo6436d1(interfaceC4280iMo6436d1));
        this.f16531j = new c(c20956e, interfaceC4280iMo6436d1);
        c20956e.m27591k0(this.f16532k);
        this.f16533l = new d(c20956e);
        c20956e.f68173p0 = new e(c4940s, c20956e);
        c20956e.f68174q0 = new f(c4940s);
        c20956e.mo27584d(new g(c4940s, c20956e));
        this.f16527e0 = c20956e;
    }

    /* JADX INFO: renamed from: c */
    public static final int m7154c(C4940s c4940s, int i10, int i11, int i12) {
        if (i12 >= 0 || i10 == i11) {
            return View.MeasureSpec.makeMeasureSpec(C23539j.m29860h(i12, i10, i11), C16311C.BUFFER_FLAG_ENCRYPTED);
        }
        if (i12 != -2 || i11 == Integer.MAX_VALUE) {
            return (i12 != -1 || i11 == Integer.MAX_VALUE) ? View.MeasureSpec.makeMeasureSpec(0, 0) : View.MeasureSpec.makeMeasureSpec(i11, C16311C.BUFFER_FLAG_ENCRYPTED);
        }
        return View.MeasureSpec.makeMeasureSpec(i11, Integer.MIN_VALUE);
    }

    /* JADX INFO: renamed from: d */
    public static C20728b m7155d(C20728b c20728b, int i10, int i11, int i12, int i13) {
        int i14 = c20728b.f67326a - i10;
        if (i14 < 0) {
            i14 = 0;
        }
        int i15 = c20728b.f67327b - i11;
        if (i15 < 0) {
            i15 = 0;
        }
        int i16 = c20728b.f67328c - i12;
        if (i16 < 0) {
            i16 = 0;
        }
        int i17 = c20728b.f67329d - i13;
        return C20728b.m27294a(i14, i15, i16, i17 >= 0 ? i17 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C20949A0 getSnapshotObserver() {
        if (!isAttachedToWindow()) {
            C20115a.m26657b("Expected AndroidViewHolder to be attached when observing reads.");
        }
        return this.f16522c.getSnapshotObserver();
    }

    @Override // p786o1.InterfaceC21023r0
    /* JADX INFO: renamed from: Z0 */
    public final boolean mo7156Z0() {
        return isAttachedToWindow();
    }

    @Override // p984z0.InterfaceC25592j
    /* JADX INFO: renamed from: a */
    public final void mo7157a() {
        this.f16529g.invoke();
    }

    @Override // p984z0.InterfaceC25592j
    /* JADX INFO: renamed from: e */
    public final void mo7158e() {
        this.f16528f.invoke();
        removeAllViewsInLayout();
    }

    @Override // p943x2.InterfaceC24895q
    /* JADX INFO: renamed from: f */
    public final C24877V mo223f(View view, C24877V c24877v) {
        this.f16512M = new C24877V(c24877v);
        return m7160h(c24877v);
    }

    @Override // p984z0.InterfaceC25592j
    /* JADX INFO: renamed from: g */
    public final void mo7159g() {
        View view = this.f16520b;
        if (view.getParent() != this) {
            addView(view);
        } else {
            this.f16528f.invoke();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean gatherTransparentRegion(Region region) {
        if (region == null) {
            return true;
        }
        int[] iArr = this.f16517W;
        getLocationInWindow(iArr);
        int i10 = iArr[0];
        region.op(i10, iArr[1], getWidth() + i10, getHeight() + iArr[1], Region.Op.DIFFERENCE);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return getClass().getName();
    }

    public final InterfaceC4289c getDensity() {
        return this.f16532k;
    }

    public final View getInteropView() {
        return this.f16520b;
    }

    public final C20956E getLayoutNode() {
        return this.f16527e0;
    }

    @Override // android.view.View
    public ViewGroup.LayoutParams getLayoutParams() {
        ViewGroup.LayoutParams layoutParams = this.f16520b.getLayoutParams();
        return layoutParams == null ? new ViewGroup.LayoutParams(-1, -1) : layoutParams;
    }

    public final InterfaceC9131C getLifecycleOwner() {
        return this.f16534x;
    }

    public final InterfaceC4280i getModifier() {
        return this.f16530h;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        C24894p c24894p = this.f16523c0;
        return c24894p.f84727b | c24894p.f84726a;
    }

    public final InterfaceC21233l<InterfaceC4289c, Unit> getOnDensityChanged$ui() {
        return this.f16533l;
    }

    public final InterfaceC21233l<InterfaceC4280i, Unit> getOnModifierChanged$ui() {
        return this.f16531j;
    }

    public final InterfaceC21233l<Boolean, Unit> getOnRequestDisallowInterceptTouchEvent$ui() {
        return this.f16516V;
    }

    public final InterfaceC21222a<Unit> getRelease() {
        return this.f16529g;
    }

    public final InterfaceC21222a<Unit> getReset() {
        return this.f16528f;
    }

    public final InterfaceC19679e getSavedStateRegistryOwner() {
        return this.f16535y;
    }

    public final InterfaceC21222a<Unit> getUpdate() {
        return this.f16524d;
    }

    public final View getView() {
        return this.f16520b;
    }

    /* JADX INFO: renamed from: h */
    public final C24877V m7160h(C24877V c24877v) {
        C24877V.k kVar = c24877v.f84666a;
        C20728b c20728bMo30999g = kVar.mo30999g(-1);
        C20728b c20728b = C20728b.f67325e;
        if (!c20728bMo30999g.equals(c20728b) || !kVar.mo31000h(-9).equals(c20728b) || kVar.mo31016f() != null) {
            C21030v c21030v = this.f16527e0.f68163i0.f68351c;
            if (c21030v.f68485z0.f14548H) {
                long jM1678s = C0953M.m1678s(c21030v.mo26995I(0L));
                int i10 = (int) (jM1678s >> 32);
                if (i10 < 0) {
                    i10 = 0;
                }
                int i11 = (int) (jM1678s & 4294967295L);
                if (i11 < 0) {
                    i11 = 0;
                }
                long jMo26997a = C1710a.m2899m(c21030v).mo26997a();
                int i12 = (int) (jMo26997a >> 32);
                int i13 = (int) (jMo26997a & 4294967295L);
                long j10 = c21030v.f66672c;
                long jM1678s2 = C0953M.m1678s(c21030v.mo26995I((((long) Float.floatToRawIntBits((int) (j10 >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (j10 & 4294967295L))) & 4294967295L)));
                int i14 = i12 - ((int) (jM1678s2 >> 32));
                if (i14 < 0) {
                    i14 = 0;
                }
                int i15 = i13 - ((int) (4294967295L & jM1678s2));
                int i16 = i15 >= 0 ? i15 : 0;
                if (i10 != 0 || i11 != 0 || i14 != 0 || i16 != 0) {
                    return c24877v.f84666a.mo31002n(i10, i11, i14, i16);
                }
            }
        }
        return c24877v;
    }

    @Override // p943x2.InterfaceC24892n
    /* JADX INFO: renamed from: i */
    public final void mo7161i(View view, View view2, int i10, int i11) {
        C24894p c24894p = this.f16523c0;
        if (i11 == 1) {
            c24894p.f84727b = i10;
        } else {
            c24894p.f84726a = i10;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        super.invalidateChildInParent(iArr, rect);
        if (!this.f16525d0) {
            this.f16527e0.m27569N();
            return null;
        }
        this.f16520b.postOnAnimation(new RunnableC4922a(this.f16515U, 0));
        return null;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.f16520b.isNestedScrollingEnabled();
    }

    @Override // p943x2.InterfaceC24892n
    /* JADX INFO: renamed from: j */
    public final void mo7162j(View view, int i10) {
        C24894p c24894p = this.f16523c0;
        if (i10 == 1) {
            c24894p.f84727b = 0;
        } else {
            c24894p.f84726a = 0;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v14, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r12v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r5v13 */
    @Override // p943x2.InterfaceC24892n
    /* JADX INFO: renamed from: k */
    public final void mo7163k(View view, int i10, int i11, int[] iArr, int i12) {
        char c10;
        long j10;
        C20991b0 c20991b0;
        ?? c0212c;
        ?? M27765b;
        long j11;
        if (this.f16520b.isNestedScrollingEnabled()) {
            float f10 = -1;
            char c11 = ' ';
            long j12 = 4294967295L;
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(i10 * f10)) << 32) | (((long) Float.floatToRawIntBits(i11 * f10)) & 4294967295L);
            int i13 = i12 == 0 ? 1 : 2;
            C18867g c18867g = this.f16518a.f60567a;
            C18867g c18867g2 = null;
            InterfaceC20971L0 interfaceC20971L0 = null;
            if (c18867g == null || !c18867g.f14548H) {
                c10 = ' ';
                j10 = 4294967295L;
            } else {
                if (!c18867g.f14549a.f14548H) {
                    C20115a.m26657b("visitAncestors called on an unattached node");
                }
                InterfaceC4280i.c cVar = c18867g.f14549a.f14553e;
                C20956E c20956eM27770g = C21008k.m27770g(c18867g);
                loop0: while (true) {
                    if (c20956eM27770g == null) {
                        c10 = c11;
                        break;
                    }
                    if ((c20956eM27770g.f68163i0.f68354f.f14552d & 262144) != 0) {
                        while (cVar != null) {
                            if ((cVar.f14551c & 262144) != 0) {
                                ?? r14 = 0;
                                ?? r12 = cVar;
                                while (r12 != 0) {
                                    if (r12 instanceof InterfaceC20971L0) {
                                        InterfaceC20971L0 interfaceC20971L1 = (InterfaceC20971L0) r12;
                                        c10 = c11;
                                        if (C19981l.m26521c(c18867g.mo4831x(), interfaceC20971L1.mo4831x()) && C18867g.class == interfaceC20971L1.getClass()) {
                                            interfaceC20971L0 = interfaceC20971L1;
                                            break loop0;
                                        }
                                    } else {
                                        c10 = c11;
                                        if ((r12.f14551c & 262144) != 0 && (r12 instanceof AbstractC21012m)) {
                                            InterfaceC4280i.c cVar2 = ((AbstractC21012m) r12).f68456M;
                                            int i14 = 0;
                                            M27765b = r12;
                                            c0212c = r14;
                                            while (cVar2 != null) {
                                                long j13 = j12;
                                                if ((cVar2.f14551c & 262144) != 0) {
                                                    i14++;
                                                    c0212c = c0212c;
                                                    if (i14 == 1) {
                                                        M27765b = cVar2;
                                                    } else {
                                                        if (c0212c == 0) {
                                                            c0212c = new C0212c(0, new InterfaceC4280i.c[16]);
                                                        }
                                                        if (M27765b != 0) {
                                                            c0212c.m403e(M27765b);
                                                            M27765b = 0;
                                                        }
                                                        c0212c.m403e(cVar2);
                                                    }
                                                }
                                                cVar2 = cVar2.f14554f;
                                                j12 = j13;
                                                M27765b = M27765b;
                                                c0212c = c0212c;
                                            }
                                            j11 = j12;
                                            c0212c = c0212c;
                                            if (i14 == 1) {
                                            }
                                            c11 = c10;
                                            j12 = j11;
                                            r12 = M27765b;
                                            r14 = c0212c;
                                        }
                                        M27765b = C21008k.m27765b(c0212c);
                                        c11 = c10;
                                        j12 = j11;
                                        r12 = M27765b;
                                        r14 = c0212c;
                                    }
                                    j11 = j12;
                                    c0212c = r14;
                                    M27765b = C21008k.m27765b(c0212c);
                                    c11 = c10;
                                    j12 = j11;
                                    r12 = M27765b;
                                    r14 = c0212c;
                                }
                            }
                            cVar = cVar.f14553e;
                            c11 = c11;
                            j12 = j12;
                        }
                    }
                    char c12 = c11;
                    long j14 = j12;
                    c20956eM27770g = c20956eM27770g.m27563H();
                    cVar = (c20956eM27770g == null || (c20991b0 = c20956eM27770g.f68163i0) == null) ? null : c20991b0.f68353e;
                    c11 = c12;
                    j12 = j14;
                }
                j10 = j12;
                c18867g2 = (C18867g) interfaceC20971L0;
            }
            long jMo9995V = c18867g2 != null ? c18867g2.mo9995V(i13, jFloatToRawIntBits) : 0L;
            iArr[0] = C13019q.m16760h(Float.intBitsToFloat((int) (jMo9995V >> c10)));
            iArr[1] = C13019q.m16760h(Float.intBitsToFloat((int) (jMo9995V & j10)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v14, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r14v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v6, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r16v9 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r9v5 */
    @Override // p943x2.InterfaceC24893o
    /* JADX INFO: renamed from: m */
    public final void mo7164m(View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        char c10;
        long j10;
        C18867g c18867g;
        InterfaceC20971L0 interfaceC20971L0;
        C20991b0 c20991b0;
        ?? M27765b;
        if (this.f16520b.isNestedScrollingEnabled()) {
            float f10 = -1;
            char c11 = ' ';
            long j11 = 4294967295L;
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(i10 * f10)) << 32) | (((long) Float.floatToRawIntBits(i11 * f10)) & 4294967295L);
            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(i13 * f10)) & 4294967295L) | (((long) Float.floatToRawIntBits(i12 * f10)) << 32);
            int i15 = i14 == 0 ? 1 : 2;
            C18867g c18867g2 = this.f16518a.f60567a;
            if (c18867g2 == null || !c18867g2.f14548H) {
                c10 = ' ';
                j10 = 4294967295L;
                c18867g = null;
            } else {
                if (!c18867g2.f14549a.f14548H) {
                    C20115a.m26657b("visitAncestors called on an unattached node");
                }
                InterfaceC4280i.c cVar = c18867g2.f14549a.f14553e;
                C20956E c20956eM27770g = C21008k.m27770g(c18867g2);
                loop0: while (true) {
                    if (c20956eM27770g == null) {
                        c10 = c11;
                        j10 = j11;
                        interfaceC20971L0 = null;
                        break;
                    }
                    if ((c20956eM27770g.f68163i0.f68354f.f14552d & 262144) != 0) {
                        while (cVar != null) {
                            if ((cVar.f14551c & 262144) != 0) {
                                ?? r14 = cVar;
                                ?? r16 = 0;
                                while (r14 != 0) {
                                    c10 = c11;
                                    if (r14 instanceof InterfaceC20971L0) {
                                        InterfaceC20971L0 interfaceC20971L1 = (InterfaceC20971L0) r14;
                                        j10 = j11;
                                        if (C19981l.m26521c(c18867g2.mo4831x(), interfaceC20971L1.mo4831x()) && C18867g.class == interfaceC20971L1.getClass()) {
                                            interfaceC20971L0 = interfaceC20971L1;
                                            break loop0;
                                        }
                                    } else {
                                        j10 = j11;
                                        if ((r14.f14551c & 262144) != 0 && (r14 instanceof AbstractC21012m)) {
                                            InterfaceC4280i.c cVar2 = ((AbstractC21012m) r14).f68456M;
                                            int i16 = 0;
                                            M27765b = r14;
                                            r16 = r16;
                                            while (cVar2 != null) {
                                                if ((cVar2.f14551c & 262144) != 0) {
                                                    i16++;
                                                    if (i16 == 1) {
                                                        M27765b = cVar2;
                                                    } else {
                                                        ?? c0212c = r16 == 0 ? new C0212c(0, new InterfaceC4280i.c[16]) : r16;
                                                        if (M27765b != 0) {
                                                            c0212c.m403e(M27765b);
                                                            M27765b = 0;
                                                        }
                                                        c0212c.m403e(cVar2);
                                                        r16 = c0212c;
                                                    }
                                                }
                                                cVar2 = cVar2.f14554f;
                                                M27765b = M27765b;
                                                r16 = r16;
                                            }
                                            if (i16 == 1) {
                                            }
                                        }
                                        c11 = c10;
                                        j11 = j10;
                                        r14 = M27765b;
                                        r16 = r16;
                                    }
                                    M27765b = C21008k.m27765b(r16);
                                    c11 = c10;
                                    j11 = j10;
                                    r14 = M27765b;
                                    r16 = r16;
                                }
                            }
                            cVar = cVar.f14553e;
                            c11 = c11;
                            j11 = j11;
                        }
                    }
                    char c12 = c11;
                    long j12 = j11;
                    c20956eM27770g = c20956eM27770g.m27563H();
                    cVar = (c20956eM27770g == null || (c20991b0 = c20956eM27770g.f68163i0) == null) ? null : c20991b0.f68353e;
                    c11 = c12;
                    j11 = j12;
                }
                c18867g = (C18867g) interfaceC20971L0;
            }
            long jMo6356w0 = c18867g != null ? c18867g.mo6356w0(i15, jFloatToRawIntBits, jFloatToRawIntBits2) : 0L;
            iArr[0] = C13019q.m16760h(Float.intBitsToFloat((int) (jMo6356w0 >> c10)));
            iArr[1] = C13019q.m16760h(Float.intBitsToFloat((int) (jMo6356w0 & j10)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r10v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r13v7 */
    @Override // p943x2.InterfaceC24892n
    /* JADX INFO: renamed from: n */
    public final void mo7165n(View view, int i10, int i11, int i12, int i13, int i14) {
        C18867g c18867g;
        InterfaceC20971L0 interfaceC20971L0;
        C20991b0 c20991b0;
        if (this.f16520b.isNestedScrollingEnabled()) {
            float f10 = -1;
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(i10 * f10)) << 32) | (((long) Float.floatToRawIntBits(i11 * f10)) & 4294967295L);
            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(i12 * f10)) << 32) | (((long) Float.floatToRawIntBits(i13 * f10)) & 4294967295L);
            int i15 = i14 == 0 ? 1 : 2;
            C18867g c18867g2 = this.f16518a.f60567a;
            if (c18867g2 == null || !c18867g2.f14548H) {
                c18867g = null;
            } else {
                if (!c18867g2.f14549a.f14548H) {
                    C20115a.m26657b("visitAncestors called on an unattached node");
                }
                InterfaceC4280i.c cVar = c18867g2.f14549a.f14553e;
                C20956E c20956eM27770g = C21008k.m27770g(c18867g2);
                loop0: while (true) {
                    if (c20956eM27770g == null) {
                        interfaceC20971L0 = null;
                        break;
                    }
                    if ((c20956eM27770g.f68163i0.f68354f.f14552d & 262144) != 0) {
                        while (cVar != null) {
                            if ((cVar.f14551c & 262144) != 0) {
                                ?? M27765b = cVar;
                                ?? c0212c = 0;
                                while (M27765b != 0) {
                                    if (M27765b instanceof InterfaceC20971L0) {
                                        InterfaceC20971L0 interfaceC20971L1 = (InterfaceC20971L0) M27765b;
                                        if (C19981l.m26521c(c18867g2.mo4831x(), interfaceC20971L1.mo4831x()) && C18867g.class == interfaceC20971L1.getClass()) {
                                            interfaceC20971L0 = interfaceC20971L1;
                                            break loop0;
                                        }
                                    } else if ((M27765b.f14551c & 262144) != 0 && (M27765b instanceof AbstractC21012m)) {
                                        InterfaceC4280i.c cVar2 = ((AbstractC21012m) M27765b).f68456M;
                                        int i16 = 0;
                                        M27765b = M27765b;
                                        c0212c = c0212c;
                                        while (cVar2 != null) {
                                            if ((cVar2.f14551c & 262144) != 0) {
                                                i16++;
                                                c0212c = c0212c;
                                                if (i16 == 1) {
                                                    M27765b = cVar2;
                                                } else {
                                                    if (c0212c == 0) {
                                                        c0212c = new C0212c(0, new InterfaceC4280i.c[16]);
                                                    }
                                                    if (M27765b != 0) {
                                                        c0212c.m403e(M27765b);
                                                        M27765b = 0;
                                                    }
                                                    c0212c.m403e(cVar2);
                                                }
                                            }
                                            cVar2 = cVar2.f14554f;
                                            M27765b = M27765b;
                                            c0212c = c0212c;
                                        }
                                        if (i16 == 1) {
                                        }
                                    }
                                    M27765b = C21008k.m27765b(c0212c);
                                }
                            }
                            cVar = cVar.f14553e;
                        }
                    }
                    c20956eM27770g = c20956eM27770g.m27563H();
                    cVar = (c20956eM27770g == null || (c20991b0 = c20956eM27770g.f68163i0) == null) ? null : c20991b0.f68353e;
                }
                c18867g = (C18867g) interfaceC20971L0;
            }
            if (c18867g != null) {
                c18867g.mo6356w0(i15, jFloatToRawIntBits, jFloatToRawIntBits2);
            }
        }
    }

    @Override // p943x2.InterfaceC24892n
    /* JADX INFO: renamed from: o */
    public final boolean mo7166o(View view, View view2, int i10, int i11) {
        return ((i10 & 2) == 0 && (i10 & 1) == 0) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f16514T.invoke();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View view, View view2) {
        super.onDescendantInvalidated(view, view2);
        if (!this.f16525d0) {
            this.f16527e0.m27569N();
        } else {
            this.f16520b.postOnAnimation(new RunnableC4922a(this.f16515U, 0));
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0079 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x007b A[Catch: all -> 0x0096, LOOP:1: B:12:0x0035->B:23:0x007b, LOOP_END, TryCatch #0 {all -> 0x0096, blocks: (B:4:0x000e, B:6:0x0016, B:24:0x0080, B:26:0x0088, B:31:0x0098, B:28:0x008d, B:9:0x0029, B:12:0x0035, B:14:0x004a, B:16:0x0056, B:18:0x0060, B:20:0x0070, B:23:0x007b, B:32:0x009c), top: B:37:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0080 A[EDGE_INSN: B:44:0x0080->B:24:0x0080 BREAK  A[LOOP:1: B:12:0x0035->B:23:0x007b], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0026  */
    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        int i10;
        super.onDetachedFromWindow();
        C3587t c3587t = getSnapshotObserver().f68113a;
        synchronized (c3587t.f12070g) {
            try {
                C0212c<C3587t.a> c0212c = c3587t.f12069f;
                int i11 = c0212c.f734c;
                int i12 = 0;
                int i13 = 0;
                while (i12 < i11) {
                    C3587t.a aVar = c0212c.f732a[i12];
                    C1180G<Object> c1180gM2044k = aVar.f12079f.m2044k(this);
                    if (c1180gM2044k == null) {
                        i10 = i12;
                    } else {
                        Object[] objArr = c1180gM2044k.f3531b;
                        int[] iArr = c1180gM2044k.f3532c;
                        long[] jArr = c1180gM2044k.f3530a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i14 = 0;
                            while (true) {
                                long j10 = jArr[i14];
                                i10 = i12;
                                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                                    if (i14 != length) {
                                        break;
                                        break;
                                    } else {
                                        i14++;
                                        i12 = i10;
                                    }
                                } else {
                                    int i15 = 8;
                                    int i16 = 8 - ((~(i14 - length)) >>> 31);
                                    int i17 = 0;
                                    while (i17 < i16) {
                                        if ((j10 & 255) < 128) {
                                            int i18 = (i14 << 3) + i17;
                                            Object obj = objArr[i18];
                                            int i19 = iArr[i18];
                                            aVar.m5567c(this, obj);
                                        }
                                        j10 >>= i15;
                                        i17++;
                                        i15 = i15;
                                    }
                                    if (i16 != i15) {
                                        break;
                                    }
                                    if (i14 != length) {
                                        break;
                                    }
                                    i14++;
                                    i12 = i10;
                                }
                            }
                        } else {
                            i10 = i12;
                        }
                    }
                    if (!aVar.f12079f.m2074f()) {
                        i13++;
                    } else if (i13 > 0) {
                        C3587t.a[] aVarArr = c0212c.f732a;
                        aVarArr[i10 - i13] = aVarArr[i10];
                    }
                    i12 = i10 + 1;
                }
                int i20 = i11 - i13;
                Arrays.fill(c0212c.f732a, i20, i11, (Object) null);
                c0212c.f734c = i20;
                Unit unit = Unit.f64582a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        this.f16520b.layout(0, 0, i12 - i10, i13 - i11);
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        View view = this.f16520b;
        if (view.getParent() != this) {
            setMeasuredDimension(View.MeasureSpec.getSize(i10), View.MeasureSpec.getSize(i11));
            return;
        }
        if (view.getVisibility() == 8) {
            setMeasuredDimension(0, 0);
            return;
        }
        view.measure(i10, i11);
        setMeasuredDimension(view.getMeasuredWidth(), view.getMeasuredHeight());
        this.f16519a0 = i10;
        this.f16521b0 = i11;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        if (!this.f16520b.isNestedScrollingEnabled()) {
            return false;
        }
        C4101g.m6221c(this.f16518a.m25101c(), null, null, new l(z10, this, C2933e.m4756b(f10 * (-1.0f), f11 * (-1.0f)), null), 3);
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f10, float f11) {
        if (!this.f16520b.isNestedScrollingEnabled()) {
            return false;
        }
        C4101g.m6221c(this.f16518a.m25101c(), null, null, new m(C2933e.m4756b(f10 * (-1.0f), f11 * (-1.0f)), null), 3);
        return false;
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i10) {
        super.onWindowVisibilityChanged(i10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z10) {
        InterfaceC21233l<? super C6544d, Unit> interfaceC21233l = this.f16513Q;
        if (interfaceC21233l == null) {
            return true;
        }
        interfaceC21233l.invoke(rect != null ? C13019q.m16770r(rect) : null);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z10) {
        InterfaceC21233l<? super Boolean, Unit> interfaceC21233l = this.f16516V;
        if (interfaceC21233l != null) {
            interfaceC21233l.invoke(Boolean.valueOf(z10));
        }
        super.requestDisallowInterceptTouchEvent(z10);
    }

    public final void setDensity(InterfaceC4289c interfaceC4289c) {
        if (interfaceC4289c != this.f16532k) {
            this.f16532k = interfaceC4289c;
            InterfaceC21233l<? super InterfaceC4289c, Unit> interfaceC21233l = this.f16533l;
            if (interfaceC21233l != null) {
                interfaceC21233l.invoke(interfaceC4289c);
            }
        }
    }

    public final void setLifecycleOwner(InterfaceC9131C interfaceC9131C) {
        if (interfaceC9131C != this.f16534x) {
            this.f16534x = interfaceC9131C;
            C2859a.m4707e(this, interfaceC9131C);
        }
    }

    public final void setModifier(InterfaceC4280i interfaceC4280i) {
        if (interfaceC4280i != this.f16530h) {
            this.f16530h = interfaceC4280i;
            InterfaceC21233l<? super InterfaceC4280i, Unit> interfaceC21233l = this.f16531j;
            if (interfaceC21233l != null) {
                interfaceC21233l.invoke(interfaceC4280i);
            }
        }
    }

    public final void setOnDensityChanged$ui(InterfaceC21233l<? super InterfaceC4289c, Unit> interfaceC21233l) {
        this.f16533l = interfaceC21233l;
    }

    public final void setOnModifierChanged$ui(InterfaceC21233l<? super InterfaceC4280i, Unit> interfaceC21233l) {
        this.f16531j = interfaceC21233l;
    }

    public final void setOnRequestDisallowInterceptTouchEvent$ui(InterfaceC21233l<? super Boolean, Unit> interfaceC21233l) {
        this.f16516V = interfaceC21233l;
    }

    public final void setRelease(InterfaceC21222a<Unit> interfaceC21222a) {
        this.f16529g = interfaceC21222a;
    }

    public final void setReset(InterfaceC21222a<Unit> interfaceC21222a) {
        this.f16528f = interfaceC21222a;
    }

    public final void setSavedStateRegistryOwner(InterfaceC19679e interfaceC19679e) {
        if (interfaceC19679e != this.f16535y) {
            this.f16535y = interfaceC19679e;
            C7296K.m9765h(this, interfaceC19679e);
        }
    }

    public final void setUpdate(InterfaceC21222a<Unit> interfaceC21222a) {
        this.f16524d = interfaceC21222a;
        this.f16526e = true;
        this.f16514T.invoke();
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }
}
