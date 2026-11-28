package R1;

import E1.M;
import Gj.C1149a;
import M0.t;
import Nj.C1699g;
import Nj.G;
import V0.C2537c;
import V0.InterfaceC2557x;
import W.K;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Region;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import androidx.lifecycle.C;
import com.apple.android.music.R;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.J;
import p042bi.y;
import p173i1.F;
import p252m1.A;
import p252m1.C5460n0;
import p252m1.InterfaceC5434a0;
import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5440d0;
import p252m1.InterfaceC5472u;
import p252m1.InterfaceC5474v;
import p252m1.Z;
import p252m1.y0;
import p291o1.A0;
import p291o1.AbstractC5575m;
import p291o1.C5554b0;
import p291o1.C5571k;
import p291o1.C5586v;
import p291o1.E;
import p291o1.L0;
import p291o1.q0;
import p291o1.r0;
import p312p1.C1;
import p312p1.C5670m;
import p447w1.L;
import p447w1.v;
import p468x2.C6772p;
import p468x2.InterfaceC6771o;
import p468x2.InterfaceC6773q;
import p468x2.U;
import p468x2.V;
import p506z0.AbstractC7007x;
import p506z0.InterfaceC6980j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class b extends ViewGroup implements InterfaceC6771o, InterfaceC6980j, r0, InterfaceC6773q {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final C0181b f16309f0 = C0181b.f16336a;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final int[] f16310H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public long f16311L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public V f16312M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public p308oi.l<? super U0.d, Unit> f16313Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final q f16314T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final p f16315U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public p308oi.l<? super Boolean, Unit> f16316V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final int[] f16317W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p154h1.b f16318a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f16319a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f16320b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f16321b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q0 f16322c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final C6772p f16323c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p308oi.a<Unit> f16324d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f16325d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f16326e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final E f16327e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p308oi.a<Unit> f16328f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p308oi.a<Unit> f16329g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public O0.i f16330h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public p308oi.l<? super O0.i, Unit> f16331j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public O1.c f16332k;
    public p308oi.l<? super O1.c, Unit> l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public C f16333x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public p218k5.e f16334y;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends U.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ s f16335b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(s sVar) {
            super(1);
            this.f16335b = sVar;
        }

        @Override // x2.U.b
        public final V c(V v9, List<U> list) {
            return this.f16335b.h(v9);
        }

        @Override // x2.U.b
        public final U.a d(U u9, U.a aVar) {
            C5586v c5586v = this.f16335b.f16327e0.f66494i0.f66677c;
            if (c5586v.f66811z0.f14366H) {
                long jS = M.s(c5586v.I(0L));
                int i10 = (int) (jS >> 32);
                if (i10 < 0) {
                    i10 = 0;
                }
                int i11 = (int) (jS & 4294967295L);
                if (i11 < 0) {
                    i11 = 0;
                }
                long jA = C1149a.m(c5586v).a();
                int i12 = (int) (jA >> 32);
                int i13 = (int) (jA & 4294967295L);
                long j10 = c5586v.f65021c;
                long jS2 = M.s(c5586v.I((((long) Float.floatToRawIntBits((int) (j10 >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (j10 & 4294967295L))) & 4294967295L)));
                int i14 = i12 - ((int) (jS2 >> 32));
                if (i14 < 0) {
                    i14 = 0;
                }
                int i15 = i13 - ((int) (jS2 & 4294967295L));
                int i16 = i15 >= 0 ? i15 : 0;
                if (i10 != 0 || i11 != 0 || i14 != 0 || i16 != 0) {
                    return new U.a(b.d(aVar.f82809a, i10, i11, i14, i16), b.d(aVar.f82810b, i10, i11, i14, i16));
                }
            }
            return aVar;
        }
    }

    /* JADX INFO: renamed from: R1.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0181b extends kotlin.jvm.internal.n implements p308oi.l<b, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0181b f16336a = new C0181b(1);

        @Override // p308oi.l
        public final Unit invoke(b bVar) {
            b bVar2 = bVar;
            bVar2.getHandler().post(new R1.c(bVar2.f16314T, 0));
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.l<O0.i, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ E f16337a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ O0.i f16338b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(E e10, O0.i iVar) {
            super(1);
            this.f16337a = e10;
            this.f16338b = iVar;
        }

        @Override // p308oi.l
        public final Unit invoke(O0.i iVar) {
            this.f16337a.j(iVar.d1(this.f16338b));
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.l<O1.c, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ E f16339a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(E e10) {
            super(1);
            this.f16339a = e10;
        }

        @Override // p308oi.l
        public final Unit invoke(O1.c cVar) {
            this.f16339a.k0(cVar);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.l<q0, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ s f16340a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ E f16341b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(s sVar, E e10) {
            super(1);
            this.f16340a = sVar;
            this.f16341b = e10;
        }

        @Override // p308oi.l
        public final Unit invoke(q0 q0Var) {
            q0 q0Var2 = q0Var;
            androidx.compose.ui.platform.a aVar = q0Var2 instanceof androidx.compose.ui.platform.a ? (androidx.compose.ui.platform.a) q0Var2 : null;
            s sVar = this.f16340a;
            if (aVar != null) {
                HashMap<b, E> holderToLayoutNode = aVar.getAndroidViewsHandler$ui().getHolderToLayoutNode();
                E e10 = this.f16341b;
                holderToLayoutNode.put(sVar, e10);
                aVar.getAndroidViewsHandler$ui().addView(sVar);
                aVar.getAndroidViewsHandler$ui().getLayoutNodeToHolder().put(e10, sVar);
                sVar.setImportantForAccessibility(1);
                p468x2.E.k(sVar, new C5670m(aVar, e10, aVar));
            }
            if (sVar.getView().getParent() != sVar) {
                sVar.addView(sVar.getView());
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.l<q0, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ s f16342a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(s sVar) {
            super(1);
            this.f16342a = sVar;
        }

        @Override // p308oi.l
        public final Unit invoke(q0 q0Var) {
            q0 q0Var2 = q0Var;
            androidx.compose.ui.platform.a aVar = q0Var2 instanceof androidx.compose.ui.platform.a ? (androidx.compose.ui.platform.a) q0Var2 : null;
            s sVar = this.f16342a;
            if (aVar != null) {
                aVar.getAndroidViewsHandler$ui().removeViewInLayout(sVar);
                J.b(aVar.getAndroidViewsHandler$ui().getLayoutNodeToHolder()).remove(aVar.getAndroidViewsHandler$ui().getHolderToLayoutNode().remove(sVar));
                sVar.setImportantForAccessibility(0);
            }
            sVar.removeAllViewsInLayout();
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g implements InterfaceC5434a0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ s f16343a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ E f16344b;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends kotlin.jvm.internal.n implements p308oi.l<y0.a, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a f16345a = new a(1);

            @Override // p308oi.l
            public final /* bridge */ /* synthetic */ Unit invoke(y0.a aVar) {
                return Unit.f62964a;
            }
        }

        /* JADX INFO: renamed from: R1.b$g$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0182b extends kotlin.jvm.internal.n implements p308oi.l<y0.a, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ s f16346a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ E f16347b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0182b(s sVar, E e10) {
                super(1);
                this.f16346a = sVar;
                this.f16347b = e10;
            }

            @Override // p308oi.l
            public final Unit invoke(y0.a aVar) {
                R1.d.a(this.f16346a, this.f16347b);
                return Unit.f62964a;
            }
        }

        public g(s sVar, E e10) {
            this.f16343a = sVar;
            this.f16344b = e10;
        }

        @Override // p252m1.InterfaceC5434a0
        public final int g(InterfaceC5474v interfaceC5474v, List<? extends InterfaceC5472u> list, int i10) {
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            s sVar = this.f16343a;
            ViewGroup.LayoutParams layoutParams = sVar.getLayoutParams();
            kotlin.jvm.internal.l.d(layoutParams);
            sVar.measure(iMakeMeasureSpec, b.c(sVar, 0, i10, layoutParams.height));
            return sVar.getMeasuredWidth();
        }

        @Override // p252m1.InterfaceC5434a0
        public final InterfaceC5436b0 h(InterfaceC5440d0 interfaceC5440d0, List<? extends Z> list, long j10) {
            s sVar = this.f16343a;
            int childCount = sVar.getChildCount();
            y yVar = y.f36259a;
            if (childCount == 0) {
                return interfaceC5440d0.G0(O1.a.j(j10), O1.a.i(j10), yVar, a.f16345a);
            }
            if (O1.a.j(j10) != 0) {
                sVar.getChildAt(0).setMinimumWidth(O1.a.j(j10));
            }
            if (O1.a.i(j10) != 0) {
                sVar.getChildAt(0).setMinimumHeight(O1.a.i(j10));
            }
            int iJ = O1.a.j(j10);
            int iH = O1.a.h(j10);
            ViewGroup.LayoutParams layoutParams = sVar.getLayoutParams();
            kotlin.jvm.internal.l.d(layoutParams);
            int iC = b.c(sVar, iJ, iH, layoutParams.width);
            int i10 = O1.a.i(j10);
            int iG = O1.a.g(j10);
            ViewGroup.LayoutParams layoutParams2 = sVar.getLayoutParams();
            kotlin.jvm.internal.l.d(layoutParams2);
            sVar.measure(iC, b.c(sVar, i10, iG, layoutParams2.height));
            return interfaceC5440d0.G0(sVar.getMeasuredWidth(), sVar.getMeasuredHeight(), yVar, new C0182b(sVar, this.f16344b));
        }

        @Override // p252m1.InterfaceC5434a0
        public final int j(InterfaceC5474v interfaceC5474v, List<? extends InterfaceC5472u> list, int i10) {
            s sVar = this.f16343a;
            ViewGroup.LayoutParams layoutParams = sVar.getLayoutParams();
            kotlin.jvm.internal.l.d(layoutParams);
            sVar.measure(b.c(sVar, 0, i10, layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
            return sVar.getMeasuredHeight();
        }

        @Override // p252m1.InterfaceC5434a0
        public final int k(InterfaceC5474v interfaceC5474v, List<? extends InterfaceC5472u> list, int i10) {
            s sVar = this.f16343a;
            ViewGroup.LayoutParams layoutParams = sVar.getLayoutParams();
            kotlin.jvm.internal.l.d(layoutParams);
            sVar.measure(b.c(sVar, 0, i10, layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
            return sVar.getMeasuredHeight();
        }

        @Override // p252m1.InterfaceC5434a0
        public final int l(InterfaceC5474v interfaceC5474v, List<? extends InterfaceC5472u> list, int i10) {
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            s sVar = this.f16343a;
            ViewGroup.LayoutParams layoutParams = sVar.getLayoutParams();
            kotlin.jvm.internal.l.d(layoutParams);
            sVar.measure(iMakeMeasureSpec, b.c(sVar, 0, i10, layoutParams.height));
            return sVar.getMeasuredWidth();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.l<L, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final h f16348a = new h(1);

        @Override // p308oi.l
        public final /* bridge */ /* synthetic */ Unit invoke(L l) {
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.l<X0.e, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ s f16349a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ E f16350b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ s f16351c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(s sVar, E e10, s sVar2) {
            super(1);
            this.f16349a = sVar;
            this.f16350b = e10;
            this.f16351c = sVar2;
        }

        @Override // p308oi.l
        public final Unit invoke(X0.e eVar) {
            InterfaceC2557x interfaceC2557xA = eVar.E1().a();
            s sVar = this.f16349a;
            if (sVar.getView().getVisibility() != 8) {
                sVar.f16325d0 = true;
                androidx.compose.ui.platform.a aVar = this.f16350b.f66468L;
                if (aVar == null) {
                    aVar = null;
                }
                if (aVar != null) {
                    Canvas canvasB = C2537c.b(interfaceC2557xA);
                    aVar.getAndroidViewsHandler$ui().getClass();
                    this.f16351c.draw(canvasB);
                }
                sVar.f16325d0 = false;
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends kotlin.jvm.internal.n implements p308oi.l<A, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ s f16352a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ E f16353b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(s sVar, E e10) {
            super(1);
            this.f16352a = sVar;
            this.f16353b = e10;
        }

        @Override // p308oi.l
        public final Unit invoke(A a10) {
            WindowInsets windowInsetsG;
            s sVar = this.f16352a;
            R1.d.a(sVar, this.f16353b);
            sVar.f16322c.e();
            int[] iArr = sVar.f16310H;
            int i10 = iArr[0];
            int i11 = iArr[1];
            sVar.getView().getLocationOnScreen(iArr);
            long j10 = sVar.f16311L;
            long jA = a10.a();
            sVar.f16311L = jA;
            V v9 = sVar.f16312M;
            if (v9 != null && ((i10 != iArr[0] || i11 != iArr[1] || !O1.l.b(j10, jA)) && (windowInsetsG = sVar.h(v9).g()) != null)) {
                sVar.getView().dispatchApplyWindowInsets(windowInsetsG);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends kotlin.jvm.internal.n implements p308oi.l<p308oi.l<? super U0.d, ? extends Unit>, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ s f16354a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(s sVar) {
            super(1);
            this.f16354a = sVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p308oi.l
        public final Unit invoke(p308oi.l<? super U0.d, ? extends Unit> lVar) {
            this.f16354a.f16313Q = lVar;
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.ui.viewinterop.AndroidViewHolder$onNestedFling$1", f = "AndroidViewHolder.android.kt", l = {633, 635}, m = "invokeSuspend", v = 1)
    public static final class l extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f16355a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f16356b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ b f16357c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ long f16358d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(boolean z10, b bVar, long j10, Continuation<? super l> continuation) {
            super(2, continuation);
            this.f16356b = z10;
            this.f16357c = bVar;
            this.f16358d = j10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new l(this.f16356b, this.f16357c, this.f16358d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((l) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0032, code lost:
        
            if (r11 == r0) goto L18;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0048, code lost:
        
            if (r11 == r0) goto L18;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r10.f16355a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1c
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                p020ai.r.b(r11)
                goto L4b
            L10:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L18:
                p020ai.r.b(r11)
                goto L35
            L1c:
                p020ai.r.b(r11)
                R1.b r11 = r10.f16357c
                boolean r1 = r10.f16356b
                if (r1 != 0) goto L3b
                r10.f16355a = r3
                r5 = 0
                long r7 = r10.f16358d
                h1.b r4 = r11.f16318a
                r9 = r10
                java.lang.Object r11 = r4.a(r5, r7, r9)
                if (r11 != r0) goto L35
                goto L4a
            L35:
                O1.s r11 = (O1.s) r11
                r11.getClass()
                goto L50
            L3b:
                r6 = r10
                r6.f16355a = r2
                long r2 = r6.f16358d
                r4 = 0
                h1.b r1 = r11.f16318a
                java.lang.Object r11 = r1.a(r2, r4, r6)
                if (r11 != r0) goto L4b
            L4a:
                return r0
            L4b:
                O1.s r11 = (O1.s) r11
                r11.getClass()
            L50:
                kotlin.Unit r10 = kotlin.Unit.f62964a
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: R1.b.l.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.ui.viewinterop.AndroidViewHolder$onNestedPreFling$1", f = "AndroidViewHolder.android.kt", l = {644}, m = "invokeSuspend", v = 1)
    public static final class m extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f16359a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f16361c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(long j10, Continuation<? super m> continuation) {
            super(2, continuation);
            this.f16361c = j10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return b.this.new m(this.f16361c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((m) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f16359a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                b bVar = b.this;
                this.f16359a = 1;
                if (bVar.f16318a.b(this.f16361c, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class n extends kotlin.jvm.internal.n implements p308oi.a<Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final n f16362a = new n(0);

        @Override // p308oi.a
        public final /* bridge */ /* synthetic */ Unit invoke() {
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class o extends kotlin.jvm.internal.n implements p308oi.a<Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final o f16363a = new o(0);

        @Override // p308oi.a
        public final /* bridge */ /* synthetic */ Unit invoke() {
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class p extends kotlin.jvm.internal.n implements p308oi.a<Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ s f16364a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(s sVar) {
            super(0);
            this.f16364a = sVar;
        }

        @Override // p308oi.a
        public final Unit invoke() {
            this.f16364a.getLayoutNode().N();
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class q extends kotlin.jvm.internal.n implements p308oi.a<Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ s f16365a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(s sVar) {
            super(0);
            this.f16365a = sVar;
        }

        @Override // p308oi.a
        public final Unit invoke() {
            s sVar = this.f16365a;
            if (sVar.f16326e && sVar.isAttachedToWindow() && sVar.getView().getParent() == sVar) {
                A0 snapshotObserver = sVar.getSnapshotObserver();
                snapshotObserver.f66444a.c(sVar, b.f16309f0, sVar.getUpdate());
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class r extends kotlin.jvm.internal.n implements p308oi.a<Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final r f16366a = new r(0);

        @Override // p308oi.a
        public final /* bridge */ /* synthetic */ Unit invoke() {
            return Unit.f62964a;
        }
    }

    public b(Context context, AbstractC7007x abstractC7007x, int i10, p154h1.b bVar, View view, q0 q0Var) {
        super(context);
        this.f16318a = bVar;
        this.f16320b = view;
        this.f16322c = q0Var;
        if (abstractC7007x != null) {
            LinkedHashMap linkedHashMap = C1.f67783a;
            setTag(R.id.androidx_compose_ui_view_composition_context, abstractC7007x);
        }
        setSaveFromParentEnabled(false);
        addView(view);
        s sVar = (s) this;
        p468x2.E.m(this, new a(sVar));
        x2.E.d.m(this, this);
        this.f16324d = r.f16366a;
        this.f16328f = o.f16363a;
        this.f16329g = n.f16362a;
        O0.i.a aVar = O0.i.a.f14365a;
        this.f16330h = aVar;
        this.f16332k = p133g1.c.b();
        this.f16310H = new int[2];
        this.f16311L = 0L;
        this.f16314T = new q(sVar);
        this.f16315U = new p(sVar);
        this.f16317W = new int[2];
        this.f16319a0 = Integer.MIN_VALUE;
        this.f16321b0 = Integer.MIN_VALUE;
        this.f16323c0 = new C6772p();
        E e10 = new E(3);
        e10.f66469M = sVar;
        O0.i iVarB = v.b(p154h1.f.a(aVar, R1.d.f16369a, bVar), true, h.f16348a);
        F f10 = new F();
        f10.f59424a = new S1.r(sVar, 1);
        Ki.n nVar = new Ki.n();
        Ki.n nVar2 = f10.f59425b;
        if (nVar2 != null) {
            nVar2.f11254b = null;
        }
        f10.f59425b = nVar;
        nVar.f11254b = f10;
        setOnRequestDisallowInterceptTouchEvent$ui(nVar);
        O0.i iVarD1 = C5460n0.a(S0.l.a(iVarB.d1(f10), new i(sVar, e10, sVar)), new j(sVar, e10)).d1(new R1.f(new k(sVar)));
        e10.j(this.f16330h.d1(iVarD1));
        this.f16331j = new c(e10, iVarD1);
        e10.k0(this.f16332k);
        this.l = new d(e10);
        e10.f66503p0 = new e(sVar, e10);
        e10.f66504q0 = new f(sVar);
        e10.d(new g(sVar, e10));
        this.f16327e0 = e10;
    }

    public static final int c(s sVar, int i10, int i11, int i12) {
        if (i12 >= 0 || i10 == i11) {
            return View.MeasureSpec.makeMeasureSpec(p425ui.j.h(i12, i10, i11), com.google.android.exoplayer2.C.BUFFER_FLAG_ENCRYPTED);
        }
        if (i12 != -2 || i11 == Integer.MAX_VALUE) {
            return (i12 != -1 || i11 == Integer.MAX_VALUE) ? View.MeasureSpec.makeMeasureSpec(0, 0) : View.MeasureSpec.makeMeasureSpec(i11, com.google.android.exoplayer2.C.BUFFER_FLAG_ENCRYPTED);
        }
        return View.MeasureSpec.makeMeasureSpec(i11, Integer.MIN_VALUE);
    }

    public static p272n2.b d(p272n2.b bVar, int i10, int i11, int i12, int i13) {
        int i14 = bVar.f65670a - i10;
        if (i14 < 0) {
            i14 = 0;
        }
        int i15 = bVar.f65671b - i11;
        if (i15 < 0) {
            i15 = 0;
        }
        int i16 = bVar.f65672c - i12;
        if (i16 < 0) {
            i16 = 0;
        }
        int i17 = bVar.f65673d - i13;
        return p272n2.b.a(i14, i15, i16, i17 >= 0 ? i17 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final A0 getSnapshotObserver() {
        if (!isAttachedToWindow()) {
            p234l1.a.b("Expected AndroidViewHolder to be attached when observing reads.");
        }
        return this.f16322c.getSnapshotObserver();
    }

    @Override // p291o1.r0
    public final boolean Z0() {
        return isAttachedToWindow();
    }

    @Override // p506z0.InterfaceC6980j
    public final void a() {
        this.f16329g.invoke();
    }

    @Override // p506z0.InterfaceC6980j
    public final void e() {
        this.f16328f.invoke();
        removeAllViewsInLayout();
    }

    @Override // p468x2.InterfaceC6773q
    public final V f(View view, V v9) {
        this.f16312M = new V(v9);
        return h(v9);
    }

    @Override // p506z0.InterfaceC6980j
    public final void g() {
        View view = this.f16320b;
        if (view.getParent() != this) {
            addView(view);
        } else {
            this.f16328f.invoke();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean gatherTransparentRegion(Region region) {
        if (region == null) {
            return true;
        }
        int[] iArr = this.f16317W;
        getLocationInWindow(iArr);
        int i10 = iArr[0];
        region.op(i10, iArr[1], getWidth() + i10, getHeight() + iArr[1], Region.Op.DIFFERENCE);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return getClass().getName();
    }

    public final O1.c getDensity() {
        return this.f16332k;
    }

    public final View getInteropView() {
        return this.f16320b;
    }

    public final E getLayoutNode() {
        return this.f16327e0;
    }

    @Override // android.view.View
    public ViewGroup.LayoutParams getLayoutParams() {
        ViewGroup.LayoutParams layoutParams = this.f16320b.getLayoutParams();
        return layoutParams == null ? new ViewGroup.LayoutParams(-1, -1) : layoutParams;
    }

    public final C getLifecycleOwner() {
        return this.f16333x;
    }

    public final O0.i getModifier() {
        return this.f16330h;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        C6772p c6772p = this.f16323c0;
        return c6772p.f82878b | c6772p.f82877a;
    }

    public final p308oi.l<O1.c, Unit> getOnDensityChanged$ui() {
        return this.l;
    }

    public final p308oi.l<O0.i, Unit> getOnModifierChanged$ui() {
        return this.f16331j;
    }

    public final p308oi.l<Boolean, Unit> getOnRequestDisallowInterceptTouchEvent$ui() {
        return this.f16316V;
    }

    public final p308oi.a<Unit> getRelease() {
        return this.f16329g;
    }

    public final p308oi.a<Unit> getReset() {
        return this.f16328f;
    }

    public final p218k5.e getSavedStateRegistryOwner() {
        return this.f16334y;
    }

    public final p308oi.a<Unit> getUpdate() {
        return this.f16324d;
    }

    public final View getView() {
        return this.f16320b;
    }

    public final V h(V v9) {
        V.k kVar = v9.f82818a;
        p272n2.b bVarG = kVar.g(-1);
        p272n2.b bVar = p272n2.b.f65669e;
        if (!bVarG.equals(bVar) || !kVar.h(-9).equals(bVar) || kVar.f() != null) {
            C5586v c5586v = this.f16327e0.f66494i0.f66677c;
            if (c5586v.f66811z0.f14366H) {
                long jS = M.s(c5586v.I(0L));
                int i10 = (int) (jS >> 32);
                if (i10 < 0) {
                    i10 = 0;
                }
                int i11 = (int) (jS & 4294967295L);
                if (i11 < 0) {
                    i11 = 0;
                }
                long jA = C1149a.m(c5586v).a();
                int i12 = (int) (jA >> 32);
                int i13 = (int) (jA & 4294967295L);
                long j10 = c5586v.f65021c;
                long jS2 = M.s(c5586v.I((((long) Float.floatToRawIntBits((int) (j10 >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (j10 & 4294967295L))) & 4294967295L)));
                int i14 = i12 - ((int) (jS2 >> 32));
                if (i14 < 0) {
                    i14 = 0;
                }
                int i15 = i13 - ((int) (4294967295L & jS2));
                int i16 = i15 >= 0 ? i15 : 0;
                if (i10 != 0 || i11 != 0 || i14 != 0 || i16 != 0) {
                    return v9.f82818a.n(i10, i11, i14, i16);
                }
            }
        }
        return v9;
    }

    @Override // p468x2.InterfaceC6770n
    public final void i(View view, View view2, int i10, int i11) {
        C6772p c6772p = this.f16323c0;
        if (i11 == 1) {
            c6772p.f82878b = i10;
        } else {
            c6772p.f82877a = i10;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        super.invalidateChildInParent(iArr, rect);
        if (!this.f16325d0) {
            this.f16327e0.N();
            return null;
        }
        this.f16320b.postOnAnimation(new R1.a(this.f16315U, 0));
        return null;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.f16320b.isNestedScrollingEnabled();
    }

    @Override // p468x2.InterfaceC6770n
    public final void j(View view, int i10) {
        C6772p c6772p = this.f16323c0;
        if (i10 == 1) {
            c6772p.f82878b = 0;
        } else {
            c6772p.f82877a = 0;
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
    @Override // p468x2.InterfaceC6770n
    public final void k(View view, int i10, int i11, int[] iArr, int i12) {
        char c10;
        long j10;
        C5554b0 c5554b0;
        ?? cVar;
        ?? B10;
        long j11;
        if (this.f16320b.isNestedScrollingEnabled()) {
            float f10 = -1;
            char c11 = ' ';
            long j12 = 4294967295L;
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(i10 * f10)) << 32) | (((long) Float.floatToRawIntBits(i11 * f10)) & 4294967295L);
            int i13 = i12 == 0 ? 1 : 2;
            p154h1.g gVar = this.f16318a.f59007a;
            p154h1.g gVar2 = null;
            L0 l10 = null;
            if (gVar == null || !gVar.f14366H) {
                c10 = ' ';
                j10 = 4294967295L;
            } else {
                if (!gVar.f14367a.f14366H) {
                    p234l1.a.b("visitAncestors called on an unattached node");
                }
                O0.i.c cVar2 = gVar.f14367a.f14371e;
                E eG = C5571k.g(gVar);
                loop0: while (true) {
                    if (eG == null) {
                        c10 = c11;
                        break;
                    }
                    if ((eG.f66494i0.f66680f.f14370d & 262144) != 0) {
                        while (cVar2 != null) {
                            if ((cVar2.f14369c & 262144) != 0) {
                                ?? r14 = 0;
                                ?? r12 = cVar2;
                                while (r12 != 0) {
                                    if (r12 instanceof L0) {
                                        L0 l11 = (L0) r12;
                                        c10 = c11;
                                        if (kotlin.jvm.internal.l.c(gVar.x(), l11.x()) && p154h1.g.class == l11.getClass()) {
                                            l10 = l11;
                                            break loop0;
                                        }
                                    } else {
                                        c10 = c11;
                                        if ((r12.f14369c & 262144) != 0 && (r12 instanceof AbstractC5575m)) {
                                            O0.i.c cVar3 = ((AbstractC5575m) r12).f66782M;
                                            int i14 = 0;
                                            B10 = r12;
                                            cVar = r14;
                                            while (cVar3 != null) {
                                                long j13 = j12;
                                                if ((cVar3.f14369c & 262144) != 0) {
                                                    i14++;
                                                    cVar = cVar;
                                                    if (i14 == 1) {
                                                        B10 = cVar3;
                                                    } else {
                                                        if (cVar == 0) {
                                                            cVar = new B0.c(0, new O0.i.c[16]);
                                                        }
                                                        if (B10 != 0) {
                                                            cVar.e(B10);
                                                            B10 = 0;
                                                        }
                                                        cVar.e(cVar3);
                                                    }
                                                }
                                                cVar3 = cVar3.f14372f;
                                                j12 = j13;
                                                B10 = B10;
                                                cVar = cVar;
                                            }
                                            j11 = j12;
                                            cVar = cVar;
                                            if (i14 == 1) {
                                            }
                                            c11 = c10;
                                            j12 = j11;
                                            r12 = B10;
                                            r14 = cVar;
                                        }
                                        B10 = C5571k.b(cVar);
                                        c11 = c10;
                                        j12 = j11;
                                        r12 = B10;
                                        r14 = cVar;
                                    }
                                    j11 = j12;
                                    cVar = r14;
                                    B10 = C5571k.b(cVar);
                                    c11 = c10;
                                    j12 = j11;
                                    r12 = B10;
                                    r14 = cVar;
                                }
                            }
                            cVar2 = cVar2.f14371e;
                            c11 = c11;
                            j12 = j12;
                        }
                    }
                    char c12 = c11;
                    long j14 = j12;
                    eG = eG.H();
                    cVar2 = (eG == null || (c5554b0 = eG.f66494i0) == null) ? null : c5554b0.f66679e;
                    c11 = c12;
                    j12 = j14;
                }
                j10 = j12;
                gVar2 = (p154h1.g) l10;
            }
            long jV = gVar2 != null ? gVar2.V(i13, jFloatToRawIntBits) : 0L;
            iArr[0] = com.apple.android.music.library3.librarypin.q.h(Float.intBitsToFloat((int) (jV >> c10)));
            iArr[1] = com.apple.android.music.library3.librarypin.q.h(Float.intBitsToFloat((int) (jV & j10)));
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
    @Override // p468x2.InterfaceC6771o
    public final void m(View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        char c10;
        long j10;
        p154h1.g gVar;
        L0 l10;
        C5554b0 c5554b0;
        ?? B10;
        if (this.f16320b.isNestedScrollingEnabled()) {
            float f10 = -1;
            char c11 = ' ';
            long j11 = 4294967295L;
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(i10 * f10)) << 32) | (((long) Float.floatToRawIntBits(i11 * f10)) & 4294967295L);
            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(i13 * f10)) & 4294967295L) | (((long) Float.floatToRawIntBits(i12 * f10)) << 32);
            int i15 = i14 == 0 ? 1 : 2;
            p154h1.g gVar2 = this.f16318a.f59007a;
            if (gVar2 == null || !gVar2.f14366H) {
                c10 = ' ';
                j10 = 4294967295L;
                gVar = null;
            } else {
                if (!gVar2.f14367a.f14366H) {
                    p234l1.a.b("visitAncestors called on an unattached node");
                }
                O0.i.c cVar = gVar2.f14367a.f14371e;
                E eG = C5571k.g(gVar2);
                loop0: while (true) {
                    if (eG == null) {
                        c10 = c11;
                        j10 = j11;
                        l10 = null;
                        break;
                    }
                    if ((eG.f66494i0.f66680f.f14370d & 262144) != 0) {
                        while (cVar != null) {
                            if ((cVar.f14369c & 262144) != 0) {
                                ?? r14 = cVar;
                                ?? r16 = 0;
                                while (r14 != 0) {
                                    c10 = c11;
                                    if (r14 instanceof L0) {
                                        L0 l11 = (L0) r14;
                                        j10 = j11;
                                        if (kotlin.jvm.internal.l.c(gVar2.x(), l11.x()) && p154h1.g.class == l11.getClass()) {
                                            l10 = l11;
                                            break loop0;
                                        }
                                    } else {
                                        j10 = j11;
                                        if ((r14.f14369c & 262144) != 0 && (r14 instanceof AbstractC5575m)) {
                                            O0.i.c cVar2 = ((AbstractC5575m) r14).f66782M;
                                            int i16 = 0;
                                            B10 = r14;
                                            r16 = r16;
                                            while (cVar2 != null) {
                                                if ((cVar2.f14369c & 262144) != 0) {
                                                    i16++;
                                                    if (i16 == 1) {
                                                        B10 = cVar2;
                                                    } else {
                                                        ?? cVar3 = r16 == 0 ? new B0.c(0, new O0.i.c[16]) : r16;
                                                        if (B10 != 0) {
                                                            cVar3.e(B10);
                                                            B10 = 0;
                                                        }
                                                        cVar3.e(cVar2);
                                                        r16 = cVar3;
                                                    }
                                                }
                                                cVar2 = cVar2.f14372f;
                                                B10 = B10;
                                                r16 = r16;
                                            }
                                            if (i16 == 1) {
                                            }
                                        }
                                        c11 = c10;
                                        j11 = j10;
                                        r14 = B10;
                                        r16 = r16;
                                    }
                                    B10 = C5571k.b(r16);
                                    c11 = c10;
                                    j11 = j10;
                                    r14 = B10;
                                    r16 = r16;
                                }
                            }
                            cVar = cVar.f14371e;
                            c11 = c11;
                            j11 = j11;
                        }
                    }
                    char c12 = c11;
                    long j12 = j11;
                    eG = eG.H();
                    cVar = (eG == null || (c5554b0 = eG.f66494i0) == null) ? null : c5554b0.f66679e;
                    c11 = c12;
                    j11 = j12;
                }
                gVar = (p154h1.g) l10;
            }
            long jW0 = gVar != null ? gVar.w0(i15, jFloatToRawIntBits, jFloatToRawIntBits2) : 0L;
            iArr[0] = com.apple.android.music.library3.librarypin.q.h(Float.intBitsToFloat((int) (jW0 >> c10)));
            iArr[1] = com.apple.android.music.library3.librarypin.q.h(Float.intBitsToFloat((int) (jW0 & j10)));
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
    @Override // p468x2.InterfaceC6770n
    public final void n(View view, int i10, int i11, int i12, int i13, int i14) {
        p154h1.g gVar;
        L0 l10;
        C5554b0 c5554b0;
        if (this.f16320b.isNestedScrollingEnabled()) {
            float f10 = -1;
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(i10 * f10)) << 32) | (((long) Float.floatToRawIntBits(i11 * f10)) & 4294967295L);
            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(i12 * f10)) << 32) | (((long) Float.floatToRawIntBits(i13 * f10)) & 4294967295L);
            int i15 = i14 == 0 ? 1 : 2;
            p154h1.g gVar2 = this.f16318a.f59007a;
            if (gVar2 == null || !gVar2.f14366H) {
                gVar = null;
            } else {
                if (!gVar2.f14367a.f14366H) {
                    p234l1.a.b("visitAncestors called on an unattached node");
                }
                O0.i.c cVar = gVar2.f14367a.f14371e;
                E eG = C5571k.g(gVar2);
                loop0: while (true) {
                    if (eG == null) {
                        l10 = null;
                        break;
                    }
                    if ((eG.f66494i0.f66680f.f14370d & 262144) != 0) {
                        while (cVar != null) {
                            if ((cVar.f14369c & 262144) != 0) {
                                ?? B10 = cVar;
                                ?? cVar2 = 0;
                                while (B10 != 0) {
                                    if (B10 instanceof L0) {
                                        L0 l11 = (L0) B10;
                                        if (kotlin.jvm.internal.l.c(gVar2.x(), l11.x()) && p154h1.g.class == l11.getClass()) {
                                            l10 = l11;
                                            break loop0;
                                        }
                                    } else if ((B10.f14369c & 262144) != 0 && (B10 instanceof AbstractC5575m)) {
                                        O0.i.c cVar3 = ((AbstractC5575m) B10).f66782M;
                                        int i16 = 0;
                                        B10 = B10;
                                        cVar2 = cVar2;
                                        while (cVar3 != null) {
                                            if ((cVar3.f14369c & 262144) != 0) {
                                                i16++;
                                                cVar2 = cVar2;
                                                if (i16 == 1) {
                                                    B10 = cVar3;
                                                } else {
                                                    if (cVar2 == 0) {
                                                        cVar2 = new B0.c(0, new O0.i.c[16]);
                                                    }
                                                    if (B10 != 0) {
                                                        cVar2.e(B10);
                                                        B10 = 0;
                                                    }
                                                    cVar2.e(cVar3);
                                                }
                                            }
                                            cVar3 = cVar3.f14372f;
                                            B10 = B10;
                                            cVar2 = cVar2;
                                        }
                                        if (i16 == 1) {
                                        }
                                    }
                                    B10 = C5571k.b(cVar2);
                                }
                            }
                            cVar = cVar.f14371e;
                        }
                    }
                    eG = eG.H();
                    cVar = (eG == null || (c5554b0 = eG.f66494i0) == null) ? null : c5554b0.f66679e;
                }
                gVar = (p154h1.g) l10;
            }
            if (gVar != null) {
                gVar.w0(i15, jFloatToRawIntBits, jFloatToRawIntBits2);
            }
        }
    }

    @Override // p468x2.InterfaceC6770n
    public final boolean o(View view, View view2, int i10, int i11) {
        return ((i10 & 2) == 0 && (i10 & 1) == 0) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f16314T.invoke();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View view, View view2) {
        super.onDescendantInvalidated(view, view2);
        if (!this.f16325d0) {
            this.f16327e0.N();
        } else {
            this.f16320b.postOnAnimation(new R1.a(this.f16315U, 0));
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
        t tVar = getSnapshotObserver().f66444a;
        synchronized (tVar.f11930g) {
            try {
                B0.c<t.a> cVar = tVar.f11929f;
                int i11 = cVar.f757c;
                int i12 = 0;
                int i13 = 0;
                while (i12 < i11) {
                    t.a aVar = cVar.f755a[i12];
                    F.G<Object> gK = aVar.f11939f.k(this);
                    if (gK == null) {
                        i10 = i12;
                    } else {
                        Object[] objArr = gK.f3521b;
                        int[] iArr = gK.f3522c;
                        long[] jArr = gK.f3520a;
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
                                            aVar.c(this, obj);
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
                    if (!aVar.f11939f.f()) {
                        i13++;
                    } else if (i13 > 0) {
                        t.a[] aVarArr = cVar.f755a;
                        aVarArr[i10 - i13] = aVarArr[i10];
                    }
                    i12 = i10 + 1;
                }
                int i20 = i11 - i13;
                Arrays.fill(cVar.f755a, i20, i11, (Object) null);
                cVar.f757c = i20;
                Unit unit = Unit.f62964a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        this.f16320b.layout(0, 0, i12 - i10, i13 - i11);
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        View view = this.f16320b;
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
        this.f16319a0 = i10;
        this.f16321b0 = i11;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        if (!this.f16320b.isNestedScrollingEnabled()) {
            return false;
        }
        C1699g.c(this.f16318a.c(), null, null, new l(z10, this, Ji.e.b(f10 * (-1.0f), f11 * (-1.0f)), null), 3);
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f10, float f11) {
        if (!this.f16320b.isNestedScrollingEnabled()) {
            return false;
        }
        C1699g.c(this.f16318a.c(), null, null, new m(Ji.e.b(f10 * (-1.0f), f11 * (-1.0f)), null), 3);
        return false;
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i10) {
        super.onWindowVisibilityChanged(i10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z10) {
        p308oi.l<? super U0.d, Unit> lVar = this.f16313Q;
        if (lVar == null) {
            return true;
        }
        lVar.invoke(rect != null ? com.apple.android.music.library3.librarypin.q.r(rect) : null);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z10) {
        p308oi.l<? super Boolean, Unit> lVar = this.f16316V;
        if (lVar != null) {
            lVar.invoke(Boolean.valueOf(z10));
        }
        super.requestDisallowInterceptTouchEvent(z10);
    }

    public final void setDensity(O1.c cVar) {
        if (cVar != this.f16332k) {
            this.f16332k = cVar;
            p308oi.l<? super O1.c, Unit> lVar = this.l;
            if (lVar != null) {
                lVar.invoke(cVar);
            }
        }
    }

    public final void setLifecycleOwner(C c10) {
        if (c10 != this.f16333x) {
            this.f16333x = c10;
            Jc.a.e(this, c10);
        }
    }

    public final void setModifier(O0.i iVar) {
        if (iVar != this.f16330h) {
            this.f16330h = iVar;
            p308oi.l<? super O0.i, Unit> lVar = this.f16331j;
            if (lVar != null) {
                lVar.invoke(iVar);
            }
        }
    }

    public final void setOnDensityChanged$ui(p308oi.l<? super O1.c, Unit> lVar) {
        this.l = lVar;
    }

    public final void setOnModifierChanged$ui(p308oi.l<? super O0.i, Unit> lVar) {
        this.f16331j = lVar;
    }

    public final void setOnRequestDisallowInterceptTouchEvent$ui(p308oi.l<? super Boolean, Unit> lVar) {
        this.f16316V = lVar;
    }

    public final void setRelease(p308oi.a<Unit> aVar) {
        this.f16329g = aVar;
    }

    public final void setReset(p308oi.a<Unit> aVar) {
        this.f16328f = aVar;
    }

    public final void setSavedStateRegistryOwner(p218k5.e eVar) {
        if (eVar != this.f16334y) {
            this.f16334y = eVar;
            K.h(this, eVar);
        }
    }

    public final void setUpdate(p308oi.a<Unit> aVar) {
        this.f16324d = aVar;
        this.f16326e = true;
        this.f16314T.invoke();
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }
}
