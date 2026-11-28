package androidx.compose.ui.platform;

import C3.C0984b;
import E1.C1058q;
import E1.C1064x;
import E1.N;
import F.B;
import F.C1104l;
import F.H;
import Gj.C1149a;
import J3.C1336f;
import J3.C1349l0;
import J4.C1413i3;
import J4.C1443o3;
import J4.RunnableC1374b;
import J4.RunnableC1379c;
import J4.RunnableC1471u2;
import M0.t;
import Nj.C1727u0;
import R1.s;
import T0.C2339g;
import T0.C2343k;
import T0.C2349q;
import T0.C2350s;
import T0.I;
import T0.InterfaceC2346n;
import T0.J;
import T0.P;
import Uj.C2505d;
import V0.C2536b;
import V0.C2540f;
import V0.T;
import W.K;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.StrictMode;
import android.os.SystemClock;
import android.os.Trace;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.ScrollCaptureTarget;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AnimationUtils;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillManager;
import android.view.autofill.AutofillValue;
import android.view.contentcapture.ContentCaptureSession;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.translation.TranslationRequestValue;
import android.view.translation.ViewTranslationRequest;
import android.view.translation.ViewTranslationResponse;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.C;
import androidx.lifecycle.InterfaceC2910h;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import com.apple.android.music.R;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.google.android.exoplayer2.util.Log;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C5267k;
import kotlin.jvm.internal.F;
import kotlin.jvm.internal.G;
import p020ai.InterfaceC2824d;
import p042bi.C3148l;
import p173i1.A;
import p173i1.C5044a;
import p173i1.C5045b;
import p173i1.C5049f;
import p173i1.C5055l;
import p173i1.InterfaceC5054k;
import p173i1.InterfaceC5062t;
import p173i1.O;
import p173i1.u;
import p173i1.v;
import p173i1.z;
import p242la.C5335f0;
import p252m1.C5473u0;
import p252m1.H0;
import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5440d0;
import p252m1.RunnableC5470t;
import p252m1.U0;
import p252m1.W0;
import p252m1.X0;
import p252m1.y0;
import p252m1.z0;
import p291o1.A0;
import p291o1.AbstractC5558d0;
import p291o1.AbstractC5575m;
import p291o1.C5554b0;
import p291o1.C5571k;
import p291o1.C5579o;
import p291o1.C5585u;
import p291o1.D0;
import p291o1.E;
import p291o1.E0;
import p291o1.EnumC5589y;
import p291o1.G0;
import p291o1.InterfaceC5580o0;
import p291o1.O0;
import p291o1.S;
import p291o1.p0;
import p291o1.q0;
import p291o1.s0;
import p308oi.q;
import p312p1.C5644a0;
import p312p1.C5647b0;
import p312p1.C5650c0;
import p312p1.C5660h;
import p312p1.C5662i;
import p312p1.C5664j;
import p312p1.C5674o;
import p312p1.C5676p;
import p312p1.C5677p0;
import p312p1.C5679q0;
import p312p1.C5681s;
import p312p1.C5693y;
import p312p1.C5695z;
import p312p1.D;
import p312p1.F0;
import p312p1.InterfaceC5645a1;
import p312p1.J0;
import p312p1.L;
import p312p1.L0;
import p312p1.Q;
import p312p1.RunnableC5668l;
import p312p1.RunnableC5678q;
import p312p1.W;
import p312p1.X;
import p312p1.Y;
import p312p1.Z;
import p312p1.e1;
import p312p1.f1;
import p312p1.p1;
import p312p1.q1;
import p312p1.r1;
import p312p1.s1;
import p447w1.C6546a;
import p447w1.C6553h;
import p447w1.C6561p;
import p447w1.C6562q;
import p447w1.InterfaceC6563s;
import p447w1.r;
import p447w1.y;
import p506z0.C0;
import p506z0.C6955a1;
import p506z0.InterfaceC6968f;
import p506z0.InterfaceC7000t0;
import p506z0.M;
import p507z1.C7015c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends ViewGroup implements q0, P, E0, InterfaceC5054k, InterfaceC2910h, InterfaceC5580o0, ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, ViewTreeObserver.OnTouchModeChangeListener, InterfaceC2346n {

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    public static Class<?> f29996l1;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    public static Method f29997m1;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    public static final H<a> f29998n1 = new H<>((Object) null);

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    public static RunnableC5668l f29999o1;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    public static Method f30000p1;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public final int[] f30001A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public final float[] f30002B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public final float[] f30003C0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public final float[] f30004D0;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public long f30005E0;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public boolean f30006F0;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public long f30007G0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public p108ei.e f30008H;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public final C0 f30009H0;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    public final M f30010I0;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    public p308oi.l<? super b, Unit> f30011J0;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    public final E1.P f30012K0;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final R0.b f30013L;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    public final N f30014L0;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final J0 f30015M;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    public final AtomicReference<O0.l<p312p1.P>> f30016M0;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    public final C5677p0 f30017N0;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public final L f30018O0;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    public final C0 f30019P0;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final p248lh.f f30020Q;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    public final C0 f30021Q0;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    public final p069d1.b f30022R0;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    public final p091e1.c f30023S0;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final W f30024T;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    public final p271n1.e f30025T0;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final RunnableC5470t f30026U;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    public final Q f30027U0;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final E f30028V;

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    public MotionEvent f30029V0;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final B<E> f30030W;

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    public long f30031W0;

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    public final Qg.b f30032X0;

    /* JADX INFO: renamed from: Y0, reason: collision with root package name */
    public final H<p308oi.a<Unit>> f30033Y0;

    /* JADX INFO: renamed from: Z0, reason: collision with root package name */
    public float f30034Z0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f30035a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final p467x1.d f30036a0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public float f30037a1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f30038b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final a f30039b0;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public final m f30040b1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p112f1.b f30041c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final p447w1.B f30042c0;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    public final RunnableC1379c f30043c1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p291o1.H f30044d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final androidx.compose.ui.platform.b f30045d0;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public boolean f30046d1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public LifecycleRetainedValuesStoreOwner.a f30047e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public Q0.a f30048e0;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    public final p312p1.C0 f30049e1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public LifecycleRetainedValuesStoreOwner.b f30050f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final C5660h f30051f0;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    public final l f30052f1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public J0.f f30053g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final C2540f f30054g0;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    public final C5650c0 f30055g1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C3148l<p308oi.a<Unit>> f30056h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final P0.l f30057h0;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    public boolean f30058h1;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final H<p0> f30059i0;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final p429v1.k f30060i1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final RunnableC1374b f30061j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public H<p0> f30062j0;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    public View f30063j1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C0 f30064k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public boolean f30065k0;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    public final k f30066k1;
    public final View l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public boolean f30067l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final C5055l f30068m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final p173i1.B f30069n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final C0 f30070o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final P0.a f30071p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public final P0.b f30072q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public boolean f30073r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public final C5664j f30074s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public final C5662i f30075t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public final A0 f30076u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public X f30077v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public O1.a f30078w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final boolean f30079x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public boolean f30080x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final C2350s f30081y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public final S f30082y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public long f30083z0;

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C f30089a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p218k5.e f30090b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final g0 f30091c;

        public b(C c10, p218k5.e eVar, g0 g0Var) {
            this.f30089a = c10;
            this.f30090b = eVar;
            this.f30091c = g0Var;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.l<p091e1.a, Boolean> {
        public c() {
            super(1);
        }

        @Override // p308oi.l
        public final Boolean invoke(p091e1.a aVar) {
            int i10 = aVar.f57078a;
            a aVar2 = a.this;
            boolean zRequestFocusFromTouch = true;
            if (i10 == 1) {
                zRequestFocusFromTouch = aVar2.isInTouchMode();
            } else if (i10 != 2) {
                zRequestFocusFromTouch = false;
            } else if (aVar2.isInTouchMode()) {
                zRequestFocusFromTouch = aVar2.requestFocusFromTouch();
            }
            return Boolean.valueOf(zRequestFocusFromTouch);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class d extends C5267k implements p308oi.a<Q0.f> {
        @Override // p308oi.a
        public final Q0.f invoke() {
            View view = (View) this.receiver;
            p1.E.a aVar = p312p1.E.f67786a;
            view.setImportantForContentCapture(1);
            ContentCaptureSession contentCaptureSession = view.getContentCaptureSession();
            if (contentCaptureSession == null) {
                return null;
            }
            return new p372s1.a(contentCaptureSession, view);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ KeyEvent f30094b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(KeyEvent keyEvent) {
            super(0);
            this.f30094b = keyEvent;
        }

        @Override // p308oi.a
        public final Boolean invoke() {
            return Boolean.valueOf(a.super.dispatchKeyEvent(this.f30094b));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class f extends C5267k implements q<R0.m, U0.f, p308oi.l<? super X0.e, ? extends Unit>, Boolean> {
        @Override // p308oi.q
        public final Boolean invoke(R0.m mVar, U0.f fVar, p308oi.l<? super X0.e, ? extends Unit> lVar) {
            a aVar = (a) this.receiver;
            Resources resources = aVar.getContext().getResources();
            R0.c cVar = new R0.c(new O1.d(resources.getDisplayMetrics().density, resources.getConfiguration().fontScale), fVar.f21757a, lVar);
            return Boolean.valueOf(C5695z.f68062a.a(aVar, mVar, cVar));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.l<J, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ F<J> f30095a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(F<J> f10) {
            super(1);
            this.f30095a = f10;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [T, T0.J] */
        @Override // p308oi.l
        public final Boolean invoke(J j10) {
            this.f30095a.f62969a = j10;
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.l<J, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final h f30096a = new h(1);

        @Override // p308oi.l
        public final /* bridge */ /* synthetic */ Boolean invoke(J j10) {
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.l<C2339g, Unit> {
        public i() {
            super(1);
        }

        @Override // p308oi.l
        public final Unit invoke(C2339g c2339g) {
            a.this.getFocusOwner().c(c2339g.f20717a, false);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends kotlin.jvm.internal.n implements p308oi.a<C5679q0> {
        public j() {
            super(0);
        }

        @Override // p308oi.a
        public final C5679q0 invoke() {
            return Y.a(a.this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k implements u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public InterfaceC5062t f30099a;

        public k() {
            InterfaceC5062t.f59526a.getClass();
        }

        @Override // p173i1.u
        public final InterfaceC5062t a() {
            return this.f30099a;
        }

        @Override // p173i1.u
        public final void b(InterfaceC5062t interfaceC5062t) {
            this.f30099a = interfaceC5062t;
        }

        @Override // p173i1.u
        public final void c(InterfaceC5062t interfaceC5062t) {
            if (interfaceC5062t == null) {
                InterfaceC5062t.f59526a.getClass();
                interfaceC5062t = v.f59528a;
            }
            p312p1.C.f67778a.a(a.this, interfaceC5062t);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l extends kotlin.jvm.internal.n implements p308oi.a<Unit> {
        public l() {
            super(0);
        }

        @Override // p308oi.a
        public final Unit invoke() {
            int actionMasked;
            a aVar = a.this;
            MotionEvent motionEvent = aVar.f30029V0;
            if (motionEvent != null && ((actionMasked = motionEvent.getActionMasked()) == 7 || actionMasked == 9)) {
                aVar.f30031W0 = SystemClock.uptimeMillis();
                aVar.post(aVar.f30040b1);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m implements Runnable {
        public m() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            a aVar = a.this;
            aVar.removeCallbacks(this);
            MotionEvent motionEvent = aVar.f30029V0;
            if (motionEvent != null) {
                boolean z10 = motionEvent.getToolType(0) == 3;
                int actionMasked = motionEvent.getActionMasked();
                if (z10) {
                    if (actionMasked == 10 || actionMasked == 1) {
                        return;
                    }
                } else if (actionMasked == 1) {
                    return;
                }
                int i10 = 7;
                if (actionMasked != 7 && actionMasked != 9) {
                    i10 = 2;
                }
                a aVar2 = a.this;
                aVar2.O(motionEvent, i10, aVar2.f30031W0, false);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00030\u0001¨\u0006\u0004"}, d2 = {"androidx/compose/ui/platform/a$n", "Lo1/Y;", "Landroidx/compose/ui/platform/a$a;", "Landroidx/compose/ui/platform/a;", "ui"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class n extends p291o1.Y<C0347a> {
        public n() {
        }

        @Override // p291o1.Y
        public final O0.i.c a() {
            return a.this.new C0347a();
        }

        @Override // p291o1.Y
        public final /* bridge */ /* synthetic */ void c(O0.i.c cVar) {
        }

        public final boolean equals(Object obj) {
            return obj == this;
        }

        public final int hashCode() {
            return a.this.hashCode();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class o extends kotlin.jvm.internal.n implements p308oi.l<p308oi.a<? extends Unit>, Unit> {
        public o() {
            super(1);
        }

        @Override // p308oi.l
        public final Unit invoke(p308oi.a<? extends Unit> aVar) {
            p308oi.a<? extends Unit> aVar2 = aVar;
            a aVar3 = a.this;
            aVar3.getUncaughtExceptionHandler$ui();
            Handler handler = aVar3.getHandler();
            if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                aVar2.invoke();
            } else {
                Handler handler2 = aVar3.getHandler();
                if (handler2 != null) {
                    handler2.post(new RunnableC5678q(aVar2, 0));
                }
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class p extends kotlin.jvm.internal.n implements p308oi.a<b> {
        public p() {
            super(0);
        }

        @Override // p308oi.a
        public final b invoke() {
            return a.this.get_viewTreeOwners();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, p108ei.e eVar) {
        O1.n nVar;
        super(context);
        int i10 = 0;
        this.f30035a = 9205357640488583168L;
        int i11 = 1;
        this.f30038b = true;
        this.f30044d = new p291o1.H();
        this.f30053g = J0.a.f7835a;
        this.f30056h = new C3148l<>();
        this.f30061j = new RunnableC1374b(this, 2);
        O1.e eVarB = C1727u0.b(context);
        C6955a1 c6955a1 = C6955a1.f85997a;
        this.f30064k = new C0(eVarB, c6955a1);
        int i12 = Build.VERSION.SDK_INT;
        boolean z10 = i12 >= 35;
        this.f30079x = z10;
        C6553h c6553h = new C6553h();
        this.f30081y = new C2350s(this, this);
        this.f30008H = eVar;
        this.f30013L = new R0.b(new f(3, this, a.class, "startDrag", "startDrag-12SF9DM(Landroidx/compose/ui/draganddrop/DragAndDropTransferData;JLkotlin/jvm/functions/Function1;)Z", 0));
        this.f30015M = new J0();
        this.f30020Q = new p248lh.f();
        this.f30024T = new W(ViewConfiguration.get(context));
        this.f30026U = new RunnableC5470t();
        E e10 = new E(3);
        e10.d(p252m1.E0.f64827b);
        e10.k0(getDensity());
        e10.n0(getViewConfiguration());
        e10.j(new n().d1(getFocusOwner().a()).d1(getDragAndDropManager().f16287c));
        this.f30028V = e10;
        B b10 = C1104l.f3644a;
        this.f30030W = new B<>();
        m15getLayoutNodes();
        this.f30036a0 = new p467x1.d();
        this.f30039b0 = this;
        this.f30042c0 = new p447w1.B(getRoot(), c6553h, m15getLayoutNodes());
        androidx.compose.ui.platform.b bVar = new androidx.compose.ui.platform.b(this);
        this.f30045d0 = bVar;
        this.f30048e0 = new Q0.a(this, new d(0, this, p312p1.E.class, "getContentCaptureSessionCompat", "getContentCaptureSessionCompat(Landroid/view/View;)Landroidx/compose/ui/contentcapture/ContentCaptureSessionWrapper;", 1));
        this.f30051f0 = new C5660h(context);
        this.f30054g0 = new C2540f(this);
        this.f30057h0 = new P0.l();
        p429v1.k kVar = null;
        this.f30059i0 = new H<>(kVar);
        this.f30068m0 = new C5055l();
        this.f30069n0 = new p173i1.B(getRoot());
        this.f30070o0 = C4.f.h(new Configuration(context.getResources().getConfiguration()));
        this.f30071p0 = new P0.a(this, getAutofillTree());
        AutofillManager autofillManager = (AutofillManager) context.getSystemService(AutofillManager.class);
        if (autofillManager == null) {
            throw C1336f.a("Autofill service could not be located.");
        }
        this.f30072q0 = new P0.b(new P0.q(autofillManager), getSemanticsOwner(), this, getRectManager(), context.getPackageName());
        this.f30074s0 = new C5664j(context);
        this.f30075t0 = new C5662i(getClipboardManager());
        this.f30076u0 = new A0(new o());
        this.f30082y0 = new S(getRoot());
        long j10 = Log.LOG_LEVEL_OFF;
        this.f30083z0 = (j10 & 4294967295L) | (j10 << 32);
        this.f30001A0 = new int[]{0, 0};
        this.f30002B0 = T.a();
        this.f30003C0 = T.a();
        this.f30004D0 = T.a();
        this.f30005E0 = -1L;
        this.f30007G0 = 9187343241974906880L;
        this.f30009H0 = C4.f.h(null);
        this.f30010I0 = C4.f.f(new p());
        E1.P p8 = new E1.P(getView(), this);
        this.f30012K0 = p8;
        p312p1.E.f67786a.getClass();
        this.f30014L0 = new N(p8);
        this.f30016M0 = new AtomicReference<>(null);
        this.f30017N0 = new C5677p0(getTextInputService());
        this.f30018O0 = new L();
        this.f30019P0 = new C0(D1.k.a(context), c6955a1);
        int layoutDirection = context.getResources().getConfiguration().getLayoutDirection();
        int[] iArr = C2343k.f20718a;
        if (layoutDirection != 0) {
            nVar = layoutDirection != 1 ? null : O1.n.Rtl;
        } else {
            nVar = O1.n.Ltr;
        }
        this.f30021Q0 = C4.f.h(nVar == null ? O1.n.Ltr : nVar);
        this.f30022R0 = new p069d1.b(this, i10);
        this.f30023S0 = new p091e1.c(isInTouchMode() ? 1 : 2, new c());
        this.f30025T0 = new p271n1.e(this);
        Q q2 = new Q();
        new p351r1.a(new com.apple.android.music.collection.mediaapi.fragment.E0(q2, i11));
        f1 f1Var = f1.Hidden;
        this.f30027U0 = q2;
        this.f30032X0 = new Qg.b();
        this.f30033Y0 = new H<>(kVar);
        this.f30040b1 = new m();
        this.f30043c1 = new RunnableC1379c(this, 4);
        this.f30049e1 = new p312p1.C0(context, new i());
        this.f30052f1 = new l();
        this.f30055g1 = new C5650c0();
        addOnAttachStateChangeListener(this.f30048e0);
        setWillNotDraw(false);
        setFocusable(true);
        D.f67784a.a(this, 1, false);
        setFocusableInTouchMode(true);
        setClipChildren(false);
        p468x2.E.k(this, bVar);
        setOnDragListener(getDragAndDropManager());
        getRoot().n(this);
        C5693y.f68057a.a(this);
        if (z10) {
            View view = new View(context);
            view.setLayoutParams(new ViewGroup.LayoutParams(1, 1));
            view.setTag(R.id.hide_in_inspector_tag, Boolean.TRUE);
            this.l = view;
            addView(view, -1);
        }
        this.f30060i1 = i12 >= 31 ? new p429v1.k() : null;
        this.f30066k1 = new k();
    }

    public static final void f(a aVar, int i10, AccessibilityNodeInfo accessibilityNodeInfo, String str) {
        int iB;
        androidx.compose.ui.platform.b bVar = aVar.f30045d0;
        if (kotlin.jvm.internal.l.c(str, bVar.f30128g0)) {
            int iB2 = bVar.f30124e0.b(i10);
            if (iB2 != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, iB2);
                return;
            }
            return;
        }
        if (!kotlin.jvm.internal.l.c(str, bVar.f30130h0) || (iB = bVar.f30126f0.b(i10)) == -1) {
            return;
        }
        accessibilityNodeInfo.getExtras().putInt(str, iB);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final b get_viewTreeOwners() {
        return (b) this.f30009H0.getValue();
    }

    public static void k(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            if (childAt instanceof a) {
                ((a) childAt).B();
            } else if (childAt instanceof ViewGroup) {
                k((ViewGroup) childAt);
            }
        }
    }

    public static long l(int i10) {
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        if (mode == Integer.MIN_VALUE) {
            return (((long) 0) << 32) | ((long) size);
        }
        if (mode == 0) {
            return (((long) 0) << 32) | ((long) Log.LOG_LEVEL_OFF);
        }
        if (mode != 1073741824) {
            throw new IllegalStateException();
        }
        long j10 = size;
        return (j10 << 32) | j10;
    }

    public static void q(E e10) {
        e10.O();
        B0.c<E> cVarK = e10.K();
        E[] eArr = cVarK.f755a;
        int i10 = cVarK.f757c;
        for (int i11 = 0; i11 < i10; i11++) {
            q(eArr[i11]);
        }
    }

    public static boolean s(MotionEvent motionEvent) {
        boolean z10 = (Float.floatToRawIntBits(motionEvent.getX()) & Log.LOG_LEVEL_OFF) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getY()) & Log.LOG_LEVEL_OFF) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getRawX()) & Log.LOG_LEVEL_OFF) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getRawY()) & Log.LOG_LEVEL_OFF) >= 2139095040;
        if (!z10) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i10 = 1; i10 < pointerCount; i10++) {
                z10 = (Float.floatToRawIntBits(motionEvent.getX(i10)) & Log.LOG_LEVEL_OFF) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getY(i10)) & Log.LOG_LEVEL_OFF) >= 2139095040 || !L0.f67815a.a(motionEvent, i10);
                if (z10) {
                    break;
                }
            }
        }
        return z10;
    }

    private void setDensity(O1.c cVar) {
        this.f30064k.setValue(cVar);
    }

    private void setFontFamilyResolver(D1.f.a aVar) {
        this.f30019P0.setValue(aVar);
    }

    private void setLayoutDirection(O1.n nVar) {
        this.f30021Q0.setValue(nVar);
    }

    private final void set_viewTreeOwners(b bVar) {
        this.f30009H0.setValue(bVar);
    }

    public final void A(p0 p0Var, boolean z10) {
        H<p0> h3 = this.f30059i0;
        if (!z10) {
            if (this.f30065k0) {
                return;
            }
            h3.k(p0Var);
            H<p0> h10 = this.f30062j0;
            if (h10 != null) {
                h10.k(p0Var);
                return;
            }
            return;
        }
        if (!this.f30065k0) {
            h3.g(p0Var);
            return;
        }
        H<p0> h11 = this.f30062j0;
        if (h11 == null) {
            h11 = new H<>((Object) null);
            this.f30062j0 = h11;
        }
        h11.g(p0Var);
    }

    public final void B() {
        if (this.f30073r0) {
            t tVar = getSnapshotObserver().f66444a;
            s0 s0Var = s0.f66796a;
            synchronized (tVar.f11930g) {
                try {
                    B0.c<t.a> cVar = tVar.f11929f;
                    int i10 = cVar.f757c;
                    int i11 = 0;
                    for (int i12 = 0; i12 < i10; i12++) {
                        t.a aVar = cVar.f755a[i12];
                        aVar.d(s0Var);
                        if (!aVar.f11939f.f()) {
                            i11++;
                        } else if (i11 > 0) {
                            t.a[] aVarArr = cVar.f755a;
                            aVarArr[i12 - i11] = aVarArr[i12];
                        }
                    }
                    int i13 = i10 - i11;
                    Arrays.fill(cVar.f755a, i13, i10, (Object) null);
                    cVar.f757c = i13;
                    Unit unit = Unit.f62964a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            this.f30073r0 = false;
        }
        X x10 = this.f30077v0;
        if (x10 != null) {
            k(x10);
        }
        P0.b bVar = this.f30072q0;
        if (bVar != null) {
            F.C c10 = bVar.f15256h;
            if (c10.f3648d == 0 && bVar.f15257j) {
                bVar.f15249a.f15276a.commit();
                bVar.f15257j = false;
            }
            if (c10.f3648d != 0) {
                bVar.f15257j = true;
            }
        }
        while (this.f30033Y0.e() && this.f30033Y0.b(0) != null) {
            int i14 = this.f30033Y0.f3527b;
            for (int i15 = 0; i15 < i14; i15++) {
                p308oi.a<Unit> aVarB = this.f30033Y0.b(i15);
                H<p308oi.a<Unit>> h3 = this.f30033Y0;
                if (i15 < 0 || i15 >= h3.f3527b) {
                    h3.f(i15);
                    throw null;
                }
                Object[] objArr = h3.f3526a;
                Object obj = objArr[i15];
                objArr[i15] = null;
                if (aVarB != null) {
                    aVarB.invoke();
                }
            }
            this.f30033Y0.m(0, i14);
        }
    }

    public final void C(E e10) {
        androidx.compose.ui.platform.b bVar = this.f30045d0;
        bVar.f30118a0 = true;
        if (bVar.v()) {
            bVar.w(e10);
        }
        Q0.a aVar = this.f30048e0;
        aVar.f15592g = true;
        if (aVar.e()) {
            aVar.f15593h.e(Unit.f62964a);
        }
    }

    public final void D(E e10, boolean z10, boolean z11, boolean z12) {
        E eH;
        E eH2;
        S s10 = this.f30082y0;
        if (!z10) {
            if (s10.p(e10, z11) && z12) {
                L(e10);
                return;
            }
            return;
        }
        s10.getClass();
        if (e10.f66495j == null) {
            p234l1.a.b("Error: requestLookaheadRemeasure cannot be called on a node outside LookaheadScope");
        }
        p291o1.J j10 = e10.f66496j0;
        int i10 = S.b.f66620a[j10.f66532d.ordinal()];
        if (i10 != 1) {
            if (i10 == 2 || i10 == 3 || i10 == 4) {
                s10.f66615h.e(new S.a(e10, true, z11));
                return;
            }
            if (i10 != 5) {
                throw new p020ai.n();
            }
            if (!j10.f66533e || z11) {
                j10.f66533e = true;
                j10.f66543p.f66629X = true;
                if (e10.f66507t0) {
                    return;
                }
                boolean zC = kotlin.jvm.internal.l.c(e10.S(), Boolean.TRUE);
                C5579o c5579o = s10.f66609b;
                if ((zC || S.h(e10)) && ((eH = e10.H()) == null || !eH.f66496j0.f66533e)) {
                    c5579o.a(e10, EnumC5589y.LookaheadMeasurement);
                } else if ((e10.h() || S.i(e10)) && ((eH2 = e10.H()) == null || !eH2.D())) {
                    c5579o.a(e10, EnumC5589y.Measurement);
                }
                if (s10.f66611d || !z12) {
                    return;
                }
                L(e10);
            }
        }
    }

    public final void E(E e10, boolean z10, boolean z11) {
        S s10 = this.f30082y0;
        if (!z10) {
            s10.getClass();
            int i10 = S.b.f66620a[e10.f66496j0.f66532d.ordinal()];
            if (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) {
                return;
            }
            if (i10 != 5) {
                throw new p020ai.n();
            }
            E eH = e10.H();
            boolean z12 = eH == null || eH.h();
            p291o1.J j10 = e10.f66496j0;
            if (!z11) {
                if (e10.D()) {
                    return;
                }
                if (e10.C() && e10.h() == z12 && e10.h() == j10.f66543p.f66628W) {
                    return;
                }
            }
            p291o1.T t9 = j10.f66543p;
            t9.f66630Y = true;
            t9.f66631Z = true;
            if (!e10.f66507t0 && t9.f66628W && z12) {
                if ((eH == null || !eH.C()) && (eH == null || !eH.D())) {
                    s10.f66609b.a(e10, EnumC5589y.Placement);
                }
                if (s10.f66611d) {
                    return;
                }
                L(null);
                return;
            }
            return;
        }
        s10.getClass();
        int i11 = S.b.f66620a[e10.f66496j0.f66532d.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 == 3) {
                    return;
                }
                if (i11 != 4 && i11 != 5) {
                    throw new p020ai.n();
                }
            }
            p291o1.J j11 = e10.f66496j0;
            if ((j11.f66533e || j11.f66534f) && !z11) {
                return;
            }
            j11.f66534f = true;
            j11.f66535g = true;
            p291o1.T t10 = j11.f66543p;
            t10.f66630Y = true;
            t10.f66631Z = true;
            if (e10.f66507t0) {
                return;
            }
            E eH2 = e10.H();
            boolean zC = kotlin.jvm.internal.l.c(e10.S(), Boolean.TRUE);
            C5579o c5579o = s10.f66609b;
            if (zC && ((eH2 == null || !eH2.f66496j0.f66533e) && (eH2 == null || !eH2.f66496j0.f66534f))) {
                c5579o.a(e10, EnumC5589y.LookaheadPlacement);
            } else if (e10.h() && ((eH2 == null || !eH2.C()) && (eH2 == null || !eH2.D()))) {
                c5579o.a(e10, EnumC5589y.Placement);
            }
            if (s10.f66611d) {
                return;
            }
            L(null);
        }
    }

    public final void F() {
        androidx.compose.ui.platform.b bVar = this.f30045d0;
        bVar.f30118a0 = true;
        if (bVar.v() && !bVar.f30136l0) {
            bVar.f30136l0 = true;
            bVar.f30134k.post(bVar.f30138n0);
        }
        Q0.a aVar = this.f30048e0;
        aVar.f15592g = true;
        if (!aVar.e() || aVar.f15584H) {
            return;
        }
        aVar.f15584H = true;
        aVar.f15594j.post(aVar.f15585L);
    }

    public final void G() {
        if (this.f30006F0) {
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (jCurrentAnimationTimeMillis != this.f30005E0) {
            this.f30005E0 = jCurrentAnimationTimeMillis;
            C5650c0 c5650c0 = this.f30055g1;
            float[] fArr = this.f30003C0;
            c5650c0.a(this, fArr);
            H1.n.f(fArr, this.f30004D0);
            ViewParent parent = getParent();
            View view = this;
            while (parent instanceof ViewGroup) {
                view = (View) parent;
                parent = ((ViewGroup) view).getParent();
            }
            int[] iArr = this.f30001A0;
            view.getLocationOnScreen(iArr);
            float f10 = iArr[0];
            float f11 = iArr[1];
            view.getLocationInWindow(iArr);
            this.f30007G0 = (((long) Float.floatToRawIntBits(f10 - iArr[0])) << 32) | (((long) Float.floatToRawIntBits(f11 - iArr[1])) & 4294967295L);
        }
    }

    public final void H(MotionEvent motionEvent) {
        this.f30005E0 = AnimationUtils.currentAnimationTimeMillis();
        C5650c0 c5650c0 = this.f30055g1;
        float[] fArr = this.f30003C0;
        c5650c0.a(this, fArr);
        H1.n.f(fArr, this.f30004D0);
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        long jB = T.b((((long) Float.floatToRawIntBits(x10)) << 32) | (((long) Float.floatToRawIntBits(y10)) & 4294967295L), fArr);
        float rawX = motionEvent.getRawX() - Float.intBitsToFloat((int) (jB >> 32));
        float rawY = motionEvent.getRawY() - Float.intBitsToFloat((int) (jB & 4294967295L));
        this.f30007G0 = (((long) Float.floatToRawIntBits(rawX)) << 32) | (((long) Float.floatToRawIntBits(rawY)) & 4294967295L);
    }

    public final void I(p308oi.a<Unit> aVar) {
        H<p308oi.a<Unit>> h3 = this.f30033Y0;
        if (h3.c(aVar) >= 0) {
            return;
        }
        h3.g(aVar);
    }

    public final void J(E e10) {
        V.P p8 = this.f30082y0.f66612e;
        p8.getClass();
        if (e10.f66506s0 > 0) {
            ((B0.c) p8.f23050a).e(e10);
            e10.f66505r0 = true;
        }
        L(null);
    }

    public final boolean K() {
        if (isFocused()) {
            return true;
        }
        return super.requestFocus(130, null);
    }

    public final void L(E e10) {
        if (isLayoutRequested() || !isAttachedToWindow()) {
            return;
        }
        if (e10 != null) {
            while (e10 != null && e10.E() == E.f.InMeasureBlock) {
                if (!this.f30080x0) {
                    E eH = e10.H();
                    if (eH == null) {
                        break;
                    }
                    long j10 = eH.f66494i0.f66677c.f65022d;
                    if (O1.a.f(j10) && O1.a.e(j10)) {
                        break;
                    }
                }
                e10 = e10.H();
            }
            if (e10 == getRoot()) {
                requestLayout();
                return;
            }
        }
        if (getWidth() == 0 || getHeight() == 0) {
            requestLayout();
        } else {
            invalidate();
        }
    }

    public final long M(long j10) {
        G();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32)) - Float.intBitsToFloat((int) (this.f30007G0 >> 32));
        return T.b((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j10 & 4294967295L)) - Float.intBitsToFloat((int) (this.f30007G0 & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32), this.f30004D0);
    }

    public final int N(MotionEvent motionEvent) {
        Object obj;
        if (this.f30058h1) {
            this.f30058h1 = false;
            int metaState = motionEvent.getMetaState();
            this.f30015M.getClass();
            s1.f68030a.setValue(new p173i1.H(metaState));
        }
        C5055l c5055l = this.f30068m0;
        z zVarC = c5055l.c(motionEvent, this);
        int actionMasked = motionEvent.getActionMasked();
        p173i1.B b10 = this.f30069n0;
        if (zVarC == null) {
            if (!b10.f59423e) {
                b10.f59421c.f59545a.a();
                b10.f59420b.c();
            }
            return 0;
        }
        ArrayList arrayList = zVarC.f59549a;
        int size = arrayList.size() - 1;
        if (size < 0) {
            obj = null;
            break;
        }
        while (true) {
            int i10 = size - 1;
            obj = arrayList.get(size);
            if (((A) obj).f59412e && (actionMasked == 0 || actionMasked == 5)) {
                break;
            }
            if (i10 < 0) {
                obj = null;
                break;
            }
            size = i10;
        }
        A a10 = (A) obj;
        if (a10 != null) {
            this.f30035a = a10.f59411d;
        }
        int iA = b10.a(zVarC, this, t(motionEvent));
        zVarC.f59550b = null;
        if ((actionMasked != 0 && actionMasked != 5) || (iA & 1) != 0) {
            return iA;
        }
        int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
        c5055l.f59502c.delete(pointerId);
        c5055l.f59501b.delete(pointerId);
        return iA;
    }

    public final void O(MotionEvent motionEvent, int i10, long j10, boolean z10) {
        int actionMasked = motionEvent.getActionMasked();
        int i11 = 1;
        int actionIndex = -1;
        if (actionMasked != 1) {
            if (actionMasked == 6) {
                actionIndex = motionEvent.getActionIndex();
            }
        } else if (i10 != 9 && i10 != 10) {
            actionIndex = 0;
        }
        int pointerCount = motionEvent.getPointerCount() - (actionIndex >= 0 ? 1 : 0);
        if (pointerCount == 0) {
            return;
        }
        MotionEvent.PointerProperties[] pointerPropertiesArr = new MotionEvent.PointerProperties[pointerCount];
        for (int i12 = 0; i12 < pointerCount; i12++) {
            pointerPropertiesArr[i12] = new MotionEvent.PointerProperties();
        }
        MotionEvent.PointerCoords[] pointerCoordsArr = new MotionEvent.PointerCoords[pointerCount];
        for (int i13 = 0; i13 < pointerCount; i13++) {
            pointerCoordsArr[i13] = new MotionEvent.PointerCoords();
        }
        int i14 = 0;
        while (i14 < pointerCount) {
            int i15 = ((actionIndex < 0 || i14 < actionIndex) ? 0 : i11) + i14;
            motionEvent.getPointerProperties(i15, pointerPropertiesArr[i14]);
            MotionEvent.PointerCoords pointerCoords = pointerCoordsArr[i14];
            motionEvent.getPointerCoords(i15, pointerCoords);
            long jW = w((((long) Float.floatToRawIntBits(pointerCoords.y)) & 4294967295L) | (((long) Float.floatToRawIntBits(pointerCoords.x)) << 32));
            pointerCoords.x = Float.intBitsToFloat((int) (jW >> 32));
            pointerCoords.y = Float.intBitsToFloat((int) (jW & 4294967295L));
            i14++;
            actionIndex = actionIndex;
            i11 = 1;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent.getDownTime() == motionEvent.getEventTime() ? j10 : motionEvent.getDownTime(), j10, i10, pointerCount, pointerPropertiesArr, pointerCoordsArr, motionEvent.getMetaState(), z10 ? 0 : motionEvent.getButtonState(), motionEvent.getXPrecision(), motionEvent.getYPrecision(), motionEvent.getDeviceId(), motionEvent.getEdgeFlags(), motionEvent.getSource(), motionEvent.getFlags());
        z zVarC = this.f30068m0.c(motionEventObtain, this);
        kotlin.jvm.internal.l.d(zVarC);
        this.f30069n0.a(zVarC, this, true);
        motionEventObtain.recycle();
    }

    public final void P(Configuration configuration) {
        C0 c10;
        Configuration configuration2 = getConfiguration();
        if (kotlin.jvm.internal.l.c(configuration2, configuration)) {
            return;
        }
        setConfiguration(new Configuration(configuration));
        if (configuration2.fontScale != configuration.fontScale || configuration2.densityDpi != configuration.densityDpi) {
            setDensity(C1727u0.b(getContext()));
        }
        p1.E.a aVar = p312p1.E.f67786a;
        if ((configuration2.diff(configuration) & (-1342235264)) != 0 && (c10 = this.f30015M.f67811b) != null) {
            c10.setValue(Y.a(this));
        }
        int i10 = Build.VERSION.SDK_INT;
        if ((i10 >= 31 ? configuration2.fontWeightAdjustment : 0) != (i10 >= 31 ? configuration.fontWeightAdjustment : 0)) {
            setFontFamilyResolver(D1.k.a(getContext()));
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0044  */
    public final void Q() {
        boolean z10;
        int i10;
        boolean z11;
        int[] iArr = this.f30001A0;
        getLocationOnScreen(iArr);
        long j10 = this.f30083z0;
        int i11 = (int) (j10 >> 32);
        int i12 = (int) (j10 & 4294967295L);
        int i13 = iArr[0];
        if (i11 == i13 && i12 == iArr[1] && this.f30005E0 >= 0) {
            z10 = false;
        } else {
            this.f30083z0 = (((long) i13) << 32) | (((long) iArr[1]) & 4294967295L);
            if (i11 == Integer.MAX_VALUE || i12 == Integer.MAX_VALUE) {
                z10 = false;
            } else {
                getRoot().f66496j0.f66543p.n0();
                z10 = true;
            }
        }
        G();
        View rootView = this.f30063j1;
        if (rootView == null) {
            rootView = getRootView();
            this.f30063j1 = rootView;
        }
        p467x1.d rectManager = getRectManager();
        long j11 = this.f30083z0;
        long jS = E1.M.s(this.f30007G0);
        int width = rootView.getWidth();
        int height = rootView.getHeight();
        rectManager.getClass();
        float[] fArr = this.f30003C0;
        if (fArr.length < 16) {
            i10 = 0;
        } else {
            i10 = (((fArr[0] == 1.0f && fArr[1] == 0.0f && fArr[2] == 0.0f && fArr[4] == 0.0f && fArr[5] == 1.0f && fArr[6] == 0.0f && fArr[8] == 0.0f && fArr[9] == 0.0f && fArr[10] == 1.0f) ? 1 : 0) << 1) | ((fArr[12] == 0.0f && fArr[13] == 0.0f && fArr[14] == 0.0f && fArr[15] == 1.0f) ? 1 : 0);
        }
        if ((i10 & 2) != 0) {
            fArr = null;
        }
        p467x1.f fVar = rectManager.f82751b;
        if (O1.j.b(jS, fVar.f82770d)) {
            z11 = false;
        } else {
            fVar.f82770d = jS;
            z11 = true;
        }
        if (!O1.j.b(j11, fVar.f82771e)) {
            fVar.f82771e = j11;
            z11 = true;
        }
        if (fArr != null) {
            fVar.f82773g = fArr;
            z11 = true;
        }
        long j12 = (((long) width) << 32) | (((long) height) & 4294967295L);
        if (j12 != fVar.f82772f) {
            fVar.f82772f = j12;
            z11 = true;
        }
        rectManager.f82754e = z11 || rectManager.f82754e;
        this.f30082y0.a(z10);
        getRectManager().a();
    }

    public final void R(float f10) {
        if (this.f30079x) {
            if (f10 > 0.0f) {
                if (Float.isNaN(this.f30034Z0) || f10 > this.f30034Z0) {
                    this.f30034Z0 = f10;
                    return;
                }
                return;
            }
            if (f10 < 0.0f) {
                if (Float.isNaN(this.f30037a1) || f10 < this.f30037a1) {
                    this.f30037a1 = f10;
                }
            }
        }
    }

    @Override // T0.InterfaceC2346n
    public final void a(I i10, J j10) {
        C5554b0 c5554b0;
        C5554b0 c5554b1;
        if (i10 != null) {
            if (!i10.g().f14366H) {
                p234l1.a.b("visitAncestors called on an unattached node");
            }
            O0.i.c cVarG = i10.g();
            E eG = C5571k.g(i10);
            LinkedHashSet linkedHashSet = null;
            ArrayList arrayList = null;
            while (eG != null) {
                if ((eG.f66494i0.f66680f.f14370d & 2097152) != 0) {
                    while (cVarG != null) {
                        if ((cVarG.f14369c & 2097152) != 0) {
                            O0.i.c cVarB = cVarG;
                            B0.c cVar = null;
                            while (cVarB != null) {
                                if (cVarB instanceof p112f1.d) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(cVarB);
                                } else if ((cVarB.f14369c & 2097152) != 0 && (cVarB instanceof AbstractC5575m)) {
                                    int i11 = 0;
                                    for (O0.i.c cVar2 = ((AbstractC5575m) cVarB).f66782M; cVar2 != null; cVar2 = cVar2.f14372f) {
                                        if ((cVar2.f14369c & 2097152) != 0) {
                                            i11++;
                                            if (i11 == 1) {
                                                cVarB = cVar2;
                                            } else {
                                                if (cVar == null) {
                                                    cVar = new B0.c(0, new O0.i.c[16]);
                                                }
                                                if (cVarB != null) {
                                                    cVar.e(cVarB);
                                                    cVarB = null;
                                                }
                                                cVar.e(cVar2);
                                            }
                                        }
                                    }
                                    if (i11 == 1) {
                                    }
                                }
                                cVarB = C5571k.b(cVar);
                            }
                        }
                        cVarG = cVarG.f14371e;
                    }
                }
                eG = eG.H();
                cVarG = (eG == null || (c5554b1 = eG.f66494i0) == null) ? null : c5554b1.f66679e;
            }
            if (arrayList == null) {
                return;
            }
            if (j10 != null) {
                if (!j10.f14367a.f14366H) {
                    p234l1.a.b("visitAncestors called on an unattached node");
                }
                O0.i.c cVar3 = j10.f14367a;
                E eG2 = C5571k.g(j10);
                LinkedHashSet linkedHashSet2 = null;
                while (eG2 != null) {
                    if ((eG2.f66494i0.f66680f.f14370d & 2097152) != 0) {
                        while (cVar3 != null) {
                            if ((cVar3.f14369c & 2097152) != 0) {
                                O0.i.c cVarB2 = cVar3;
                                B0.c cVar4 = null;
                                while (cVarB2 != null) {
                                    if (cVarB2 instanceof p112f1.d) {
                                        if (linkedHashSet2 == null) {
                                            linkedHashSet2 = new LinkedHashSet();
                                        }
                                        linkedHashSet2.add(cVarB2);
                                    } else if ((cVarB2.f14369c & 2097152) != 0 && (cVarB2 instanceof AbstractC5575m)) {
                                        int i12 = 0;
                                        for (O0.i.c cVar5 = ((AbstractC5575m) cVarB2).f66782M; cVar5 != null; cVar5 = cVar5.f14372f) {
                                            if ((cVar5.f14369c & 2097152) != 0) {
                                                i12++;
                                                if (i12 == 1) {
                                                    cVarB2 = cVar5;
                                                } else {
                                                    if (cVar4 == null) {
                                                        cVar4 = new B0.c(0, new O0.i.c[16]);
                                                    }
                                                    if (cVarB2 != null) {
                                                        cVar4.e(cVarB2);
                                                        cVarB2 = null;
                                                    }
                                                    cVar4.e(cVar5);
                                                }
                                            }
                                        }
                                        if (i12 == 1) {
                                        }
                                    }
                                    cVarB2 = C5571k.b(cVar4);
                                }
                            }
                            cVar3 = cVar3.f14371e;
                        }
                    }
                    eG2 = eG2.H();
                    cVar3 = (eG2 == null || (c5554b0 = eG2.f66494i0) == null) ? null : c5554b0.f66679e;
                }
                linkedHashSet = linkedHashSet2;
            }
            int size = arrayList.size();
            for (int i13 = 0; i13 < size; i13++) {
                p112f1.d dVar = (p112f1.d) arrayList.get(i13);
                if (!(linkedHashSet != null ? linkedHashSet.contains(dVar) : false)) {
                    dVar.C1();
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList<View> arrayList, int i10, int i11) {
        if (getFocusOwner().o()) {
            super.addFocusables(arrayList, i10, i11);
            if (getFocusOwner().l() || arrayList == null) {
                return;
            }
            arrayList.remove(this);
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        addView(view, -1);
    }

    @Override // android.view.View
    public final void autofill(SparseArray<AutofillValue> sparseArray) {
        C6562q c6562qU;
        p308oi.l lVar;
        p308oi.l lVar2;
        P0.b bVar = this.f30072q0;
        if (bVar != null) {
            int size = sparseArray.size();
            for (int i10 = 0; i10 < size; i10++) {
                int iKeyAt = sparseArray.keyAt(i10);
                AutofillValue autofillValue = sparseArray.get(iKeyAt);
                InterfaceC6563s interfaceC6563s = (InterfaceC6563s) bVar.f15250b.f80047c.b(iKeyAt);
                if (interfaceC6563s != null && (c6562qU = interfaceC6563s.u()) != null) {
                    C6546a c6546a = (C6546a) r.a(c6562qU, C6561p.f80159g);
                    if (c6546a != null && (lVar2 = (p308oi.l) c6546a.f80128b) != null) {
                    }
                    C6546a c6546a2 = (C6546a) r.a(c6562qU, C6561p.f80160h);
                    if (c6546a2 != null && (lVar = (p308oi.l) c6546a2.f80128b) != null) {
                    }
                }
            }
        }
        P0.a aVar = this.f30071p0;
        if (aVar != null) {
            P0.l lVar3 = aVar.f15246b;
            if (lVar3.f15267a.isEmpty()) {
                return;
            }
            int size2 = sparseArray.size();
            for (int i11 = 0; i11 < size2; i11++) {
                int iKeyAt2 = sparseArray.keyAt(i11);
                AutofillValue autofillValue2 = sparseArray.get(iKeyAt2);
                if (autofillValue2.isText()) {
                    autofillValue2.getTextValue().toString();
                } else {
                    if (autofillValue2.isDate()) {
                        throw new p020ai.o("An operation is not implemented: b/138604541: Add onFill() callback for date");
                    }
                    if (autofillValue2.isList()) {
                        throw new p020ai.o("An operation is not implemented: b/138604541: Add onFill() callback for list");
                    }
                    if (autofillValue2.isToggle()) {
                        throw new p020ai.o("An operation is not implemented: b/138604541:  Add onFill() callback for toggle");
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p291o1.q0
    public final p129fi.a b(p308oi.p pVar, p150gi.c cVar) {
        p312p1.r rVar;
        if (cVar instanceof p312p1.r) {
            rVar = (p312p1.r) cVar;
            int i10 = rVar.f68025c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                rVar.f68025c = i10 - Integer.MIN_VALUE;
            } else {
                rVar = new p312p1.r(this, cVar);
            }
        } else {
            rVar = new p312p1.r(this, cVar);
        }
        Object obj = rVar.f68023a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = rVar.f68025c;
        if (i11 == 0) {
            p020ai.r.b(obj);
            AtomicReference<O0.l<p312p1.P>> atomicReference = this.f30016M0;
            C5681s c5681s = new C5681s(this);
            rVar.f68025c = 1;
            if (Nj.H.e(new O0.m(c5681s, atomicReference, pVar, null), rVar) == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        throw new p020ai.h();
    }

    @Override // p173i1.InterfaceC5054k
    public final void c(float[] fArr) {
        G();
        T.e(fArr, this.f30003C0);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (this.f30007G0 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (this.f30007G0 & 4294967295L));
        p1.E.a aVar = p312p1.E.f67786a;
        float[] fArr2 = this.f30002B0;
        T.d(fArr2);
        T.f(fArr2, fIntBitsToFloat, fIntBitsToFloat2);
        float fB = p312p1.E.b(0, fArr2, fArr, 0);
        float fB2 = p312p1.E.b(0, fArr2, fArr, 1);
        float fB3 = p312p1.E.b(0, fArr2, fArr, 2);
        float fB4 = p312p1.E.b(0, fArr2, fArr, 3);
        float fB5 = p312p1.E.b(1, fArr2, fArr, 0);
        float fB6 = p312p1.E.b(1, fArr2, fArr, 1);
        float fB7 = p312p1.E.b(1, fArr2, fArr, 2);
        float fB8 = p312p1.E.b(1, fArr2, fArr, 3);
        float fB9 = p312p1.E.b(2, fArr2, fArr, 0);
        float fB10 = p312p1.E.b(2, fArr2, fArr, 1);
        float fB11 = p312p1.E.b(2, fArr2, fArr, 2);
        float fB12 = p312p1.E.b(2, fArr2, fArr, 3);
        float fB13 = p312p1.E.b(3, fArr2, fArr, 0);
        float fB14 = p312p1.E.b(3, fArr2, fArr, 1);
        float fB15 = p312p1.E.b(3, fArr2, fArr, 2);
        float fB16 = p312p1.E.b(3, fArr2, fArr, 3);
        fArr[0] = fB;
        fArr[1] = fB2;
        fArr[2] = fB3;
        fArr[3] = fB4;
        fArr[4] = fB5;
        fArr[5] = fB6;
        fArr[6] = fB7;
        fArr[7] = fB8;
        fArr[8] = fB9;
        fArr[9] = fB10;
        fArr[10] = fB11;
        fArr[11] = fB12;
        fArr[12] = fB13;
        fArr[13] = fB14;
        fArr[14] = fB15;
        fArr[15] = fB16;
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i10) {
        return this.f30045d0.m(i10, this.f30035a, false);
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i10) {
        return this.f30045d0.m(i10, this.f30035a, true);
    }

    @Override // p291o1.InterfaceC5580o0
    public final void d(p252m1.T t9) {
        C3148l<p308oi.a<Unit>> c3148l = this.f30056h;
        boolean zIsEmpty = c3148l.isEmpty();
        c3148l.addLast(t9);
        if (zIsEmpty) {
            Handler handler = getHandler();
            if (handler == null) {
                throw new IllegalArgumentException("schedule is called when outOfFrameExecutor is not available (view is detached)");
            }
            handler.postAtFrontOfQueue(this.f30061j);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (!isAttachedToWindow()) {
            q(getRoot());
        }
        x(true);
        M0.n.j().m();
        this.f30065k0 = true;
        p248lh.f fVar = this.f30020Q;
        C2536b c2536b = (C2536b) fVar.f64508a;
        Canvas canvas2 = c2536b.f23214a;
        c2536b.f23214a = canvas;
        getRoot().s(c2536b, null);
        ((C2536b) fVar.f64508a).f23214a = canvas2;
        H<p0> h3 = this.f30059i0;
        if (h3.e()) {
            int i10 = h3.f3527b;
            for (int i11 = 0; i11 < i10; i11++) {
                h3.b(i11).k();
            }
        }
        if (q1.f68016j) {
            int iSave = canvas.save();
            canvas.clipRect(0.0f, 0.0f, 0.0f, 0.0f);
            super.dispatchDraw(canvas);
            canvas.restoreToCount(iSave);
        }
        h3.j();
        this.f30065k0 = false;
        H<p0> h10 = this.f30062j0;
        if (h10 != null) {
            h3.h(h10);
            h10.j();
        }
        if (this.f30079x) {
            C5644a0.a(this, this.f30034Z0);
            View view = this.l;
            if (view == null) {
                kotlin.jvm.internal.l.m("frameRateCategoryView");
                throw null;
            }
            C5644a0.a(view, this.f30037a1);
            if (!Float.isNaN(this.f30037a1)) {
                view.invalidate();
                drawChild(canvas, view, getDrawingTime());
            }
            this.f30034Z0 = Float.NaN;
            this.f30037a1 = Float.NaN;
        }
        getRectManager().a();
    }

    /* JADX WARN: Failed to calculate best type for var: r4v21 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v21 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r4v21 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v21 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r4v22 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v22 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v21 ??, new type: long
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(android.view.MotionEvent r39) {
        /*
            Method dump skipped, instruction units count: 687
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.a.dispatchGenericMotionEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Code duplicated, block: B:72:0x016a A[RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        boolean z10;
        int i10;
        boolean z11 = this.f30046d1;
        RunnableC1379c runnableC1379c = this.f30043c1;
        if (z11) {
            removeCallbacks(runnableC1379c);
            runnableC1379c.run();
        }
        if (!s(motionEvent) && isAttachedToWindow()) {
            androidx.compose.ui.platform.b bVar = this.f30045d0;
            AccessibilityManager accessibilityManager = bVar.f30127g;
            if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
                int action = motionEvent.getAction();
                a aVar = bVar.f30121d;
                if (action == 7 || action == 9) {
                    float x10 = motionEvent.getX();
                    float y10 = motionEvent.getY();
                    aVar.x(true);
                    C5585u c5585u = new C5585u();
                    E root = aVar.getRoot();
                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(x10)) << 32) | (((long) Float.floatToRawIntBits(y10)) & 4294967295L);
                    E.c cVar = E.f66463u0;
                    C5554b0 c5554b0 = root.f66494i0;
                    AbstractC5558d0 abstractC5558d0 = c5554b0.f66678d;
                    AbstractC5558d0.d dVar = AbstractC5558d0.f66701s0;
                    c5554b0.f66678d.x1(AbstractC5558d0.f66707y0, abstractC5558d0.j1(jFloatToRawIntBits), c5585u, 1, true);
                    int iS = p042bi.o.s(c5585u);
                    while (true) {
                        if (-1 < iS) {
                            Object objB = c5585u.f66798a.b(iS);
                            kotlin.jvm.internal.l.e(objB, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
                            E eG = C5571k.g((O0.i.c) objB);
                            if (aVar.getAndroidViewsHandler$ui().getLayoutNodeToHolder().get(eG) == null) {
                                if (eG.f66494i0.d(8)) {
                                    int iA = bVar.A(eG.f66480b);
                                    y yVarA = p447w1.z.a(eG, false);
                                    if (p447w1.C.d(yVarA)) {
                                        if (!yVarA.k().f80178a.b(p447w1.D.f80050A)) {
                                            i10 = iA;
                                            break;
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                                iS--;
                            }
                        }
                        i10 = Integer.MIN_VALUE;
                        break;
                    }
                    aVar.getAndroidViewsHandler$ui().dispatchGenericMotionEvent(motionEvent);
                    int i11 = bVar.f30123e;
                    if (i11 != i10) {
                        bVar.f30123e = i10;
                        androidx.compose.ui.platform.b.E(bVar, i10, 128, null, 12);
                        androidx.compose.ui.platform.b.E(bVar, i11, 256, null, 12);
                    }
                } else if (action == 10) {
                    int i12 = bVar.f30123e;
                    if (i12 == Integer.MIN_VALUE) {
                        aVar.getAndroidViewsHandler$ui().dispatchGenericMotionEvent(motionEvent);
                    } else if (i12 != Integer.MIN_VALUE) {
                        bVar.f30123e = Integer.MIN_VALUE;
                        androidx.compose.ui.platform.b.E(bVar, Integer.MIN_VALUE, 128, null, 12);
                        androidx.compose.ui.platform.b.E(bVar, i12, 256, null, 12);
                    }
                }
            }
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 7) {
                z10 = 1;
                if (v(motionEvent)) {
                    if ((p(motionEvent) & z10) != 0) {
                        return z10;
                    }
                }
            } else if (actionMasked != 10 || !t(motionEvent)) {
                z10 = 1;
                if ((p(motionEvent) & z10) != 0) {
                    return z10;
                }
            } else if (motionEvent.getToolType(0) != 3 || motionEvent.getButtonState() == 0) {
                MotionEvent motionEvent2 = this.f30029V0;
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                this.f30029V0 = MotionEvent.obtainNoHistory(motionEvent);
                this.f30046d1 = true;
                postDelayed(runnableC1379c, 8L);
                return false;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!isFocused()) {
            return getFocusOwner().m(keyEvent, new e(keyEvent));
        }
        int metaState = keyEvent.getMetaState();
        this.f30015M.getClass();
        s1.f68030a.setValue(new p173i1.H(metaState));
        return getFocusOwner().m(keyEvent, C2349q.f20725a) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        return (isFocused() && getFocusOwner().e(keyEvent)) || super.dispatchKeyEventPreIme(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        Object c5647b0;
        J jF;
        if (this.f30046d1) {
            RunnableC1379c runnableC1379c = this.f30043c1;
            removeCallbacks(runnableC1379c);
            MotionEvent motionEvent2 = this.f30029V0;
            kotlin.jvm.internal.l.d(motionEvent2);
            if (motionEvent.getActionMasked() == 0 && motionEvent2.getSource() == motionEvent.getSource() && motionEvent2.getToolType(0) == motionEvent.getToolType(0)) {
                this.f30046d1 = false;
            } else {
                runnableC1379c.run();
            }
        }
        if (!s(motionEvent) && isAttachedToWindow() && (motionEvent.getActionMasked() != 2 || v(motionEvent))) {
            int iP = p(motionEvent);
            int i10 = 1;
            if ((iP & 2) != 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            boolean z10 = motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5;
            boolean z11 = motionEvent.isFromSource(8194) || motionEvent.isFromSource(1048584);
            if (z10 && z11) {
                Object parent = getParent();
                View view = parent instanceof View ? (View) parent : null;
                if (view == null || (c5647b0 = view.getTag(R.id.auto_clear_focus_behavior_tag)) == null) {
                    c5647b0 = new C5647b0(i10);
                }
                if (c5647b0.equals(new C5647b0(i10)) && (jF = getFocusOwner().f()) != null) {
                    AbstractC5558d0 abstractC5558d0F = C5571k.f(jF);
                    if (!C1149a.m(abstractC5558d0F).N(abstractC5558d0F, true).a((((long) Float.floatToRawIntBits(motionEvent.getX())) << 32) | (((long) Float.floatToRawIntBits(motionEvent.getY())) & 4294967295L))) {
                        getFocusOwner().x(false);
                    }
                }
            }
            if ((iP & 1) != 0) {
                return true;
            }
        }
        return false;
    }

    @Override // p291o1.q0
    public final void e() {
        this.f30067l0 = true;
    }

    public final View findViewByAccessibilityIdTraversal(int i10) throws IllegalAccessException, InvocationTargetException {
        try {
            Method declaredMethod = View.class.getDeclaredMethod("findViewByAccessibilityIdTraversal", Integer.TYPE);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(this, Integer.valueOf(i10));
            if (objInvoke instanceof View) {
                return (View) objInvoke;
            }
        } catch (NoSuchMethodException unused) {
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup, android.view.ViewParent
    public final View focusSearch(View view, int i10) {
        U0.d dVarA;
        if (view == null || this.f30082y0.f66610c) {
            return super.focusSearch(view, i10);
        }
        View rootView = getRootView();
        kotlin.jvm.internal.l.e(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus((ViewGroup) rootView, view, i10);
        if (viewFindNextFocus == null || !p312p1.E.a(this, viewFindNextFocus)) {
            viewFindNextFocus = null;
        }
        if (view != this || (dVarA = getFocusOwner().q()) == null) {
            dVarA = C2343k.a(view, this);
        }
        C2339g c2339gD = C2343k.d(i10);
        int i11 = c2339gD != null ? c2339gD.f20717a : 6;
        F f10 = new F();
        if (getFocusOwner().b(i11, dVarA, new g(f10)) == null) {
            return view;
        }
        T t9 = f10.f62969a;
        if (t9 == 0) {
            if (viewFindNextFocus == null) {
                return super.focusSearch(view, i10);
            }
        } else if (viewFindNextFocus == null || i11 == 1 || i11 == 2 || T0.Q.g(T0.L.b((J) t9), C2343k.a(viewFindNextFocus, this), dVarA, i11)) {
            return this;
        }
        return viewFindNextFocus;
    }

    public final X getAndroidViewsHandler$ui() {
        if (this.f30077v0 == null) {
            X x10 = new X(getContext());
            this.f30077v0 = x10;
            addView(x10, -1);
            requestLayout();
        }
        X x11 = this.f30077v0;
        kotlin.jvm.internal.l.d(x11);
        return x11;
    }

    @Override // p291o1.q0
    public P0.h getAutofill() {
        return this.f30071p0;
    }

    @Override // p291o1.q0
    public P0.j getAutofillManager() {
        return this.f30072q0;
    }

    @Override // p291o1.q0
    public P0.l getAutofillTree() {
        return this.f30057h0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Configuration getConfiguration() {
        return (Configuration) this.f30070o0.getValue();
    }

    public final Q0.a getContentCaptureManager$ui() {
        return this.f30048e0;
    }

    @Override // p291o1.q0
    public p108ei.e getCoroutineContext() {
        return this.f30008H;
    }

    @Override // p291o1.q0
    public O1.c getDensity() {
        return (O1.c) this.f30064k.getValue();
    }

    @Override // T0.P
    public U0.d getEmbeddedViewFocusRect() {
        if (isFocused()) {
            return getFocusOwner().q();
        }
        View viewFindFocus = findFocus();
        if (viewFindFocus != null) {
            return C2343k.a(viewFindFocus, this);
        }
        return null;
    }

    @Override // p291o1.q0
    public T0.r getFocusOwner() {
        return this.f30081y;
    }

    @Override // android.view.View
    public final void getFocusedRect(Rect rect) {
        U0.d embeddedViewFocusRect = getEmbeddedViewFocusRect();
        if (embeddedViewFocusRect != null) {
            rect.left = Math.round(embeddedViewFocusRect.f21745a);
            rect.top = Math.round(embeddedViewFocusRect.f21746b);
            rect.right = Math.round(embeddedViewFocusRect.f21747c);
            rect.bottom = Math.round(embeddedViewFocusRect.f21748d);
            return;
        }
        if (kotlin.jvm.internal.l.c(getFocusOwner().b(6, null, h.f30096a), Boolean.TRUE)) {
            super.getFocusedRect(rect);
        } else {
            rect.set(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
        }
    }

    @Override // p291o1.q0
    public D1.f.a getFontFamilyResolver() {
        return (D1.f.a) this.f30019P0.getValue();
    }

    @Override // p291o1.q0
    public D1.e.a getFontLoader() {
        return this.f30018O0;
    }

    public final LifecycleRetainedValuesStoreOwner.a getFrameEndScheduler$ui() {
        return this.f30047e;
    }

    @Override // p291o1.q0
    public V0.I getGraphicsContext() {
        return this.f30054g0;
    }

    @Override // p291o1.q0
    public p069d1.a getHapticFeedBack() {
        return this.f30022R0;
    }

    public boolean getHasPendingMeasureOrLayout() {
        return this.f30082y0.f66609b.c() || !this.f30056h.isEmpty();
    }

    @Override // android.view.View
    public int getImportantForAutofill() {
        return 1;
    }

    @Override // p291o1.q0
    public p091e1.b getInputModeManager() {
        return this.f30023S0;
    }

    public final RunnableC5470t getInsetsListener() {
        return this.f30026U;
    }

    public final long getLastMatrixRecalculationAnimationTime$ui() {
        return this.f30005E0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View, android.view.ViewParent, p291o1.q0
    public O1.n getLayoutDirection() {
        return (O1.n) this.f30021Q0.getValue();
    }

    public long getMeasureIteration() {
        S s10 = this.f30082y0;
        if (!s10.f66610c) {
            p234l1.a.a("measureIteration should be only used during the measure/layout pass");
        }
        return s10.f66614g;
    }

    @Override // p291o1.q0
    public p271n1.e getModifierLocalManager() {
        return this.f30025T0;
    }

    @Override // p291o1.q0
    public y0.a getPlacementScope() {
        z0.a aVar = z0.f65027a;
        return new C5473u0(this);
    }

    @Override // p291o1.q0
    public u getPointerIconService() {
        return this.f30066k1;
    }

    /* JADX INFO: renamed from: getPrimaryDirectionalMotionAxisOverride-dqNNBbU$ui, reason: not valid java name */
    public final p112f1.b m13getPrimaryDirectionalMotionAxisOverridedqNNBbU$ui() {
        return this.f30041c;
    }

    @Override // p291o1.q0
    public p467x1.d getRectManager() {
        return this.f30036a0;
    }

    @Override // p291o1.q0
    public J0.f getRetainedValuesStore() {
        return this.f30053g;
    }

    @Override // p291o1.q0
    public E getRoot() {
        return this.f30028V;
    }

    public E0 getRootForTest() {
        return this.f30039b0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getScrollCaptureInProgress$ui() {
        p429v1.k kVar;
        if (Build.VERSION.SDK_INT < 31 || (kVar = this.f30060i1) == null) {
            return false;
        }
        return ((Boolean) kVar.f77180a.getValue()).booleanValue();
    }

    @Override // p291o1.q0
    public p447w1.B getSemanticsOwner() {
        return this.f30042c0;
    }

    @Override // p291o1.q0
    public p291o1.H getSharedDrawScope() {
        return this.f30044d;
    }

    @Override // p291o1.q0
    public boolean getShowLayoutBounds() {
        return Z.f67872a.a(this);
    }

    @Override // p291o1.q0
    public A0 getSnapshotObserver() {
        return this.f30076u0;
    }

    @Override // p291o1.q0
    public InterfaceC5645a1 getSoftwareKeyboardController() {
        return this.f30017N0;
    }

    @Override // p291o1.q0
    public N getTextInputService() {
        return this.f30014L0;
    }

    @Override // p291o1.q0
    public e1 getTextToolbar() {
        return this.f30027U0;
    }

    public final E0.a getUncaughtExceptionHandler$ui() {
        return null;
    }

    @Override // p291o1.q0
    public p1 getViewConfiguration() {
        return this.f30024T;
    }

    public final b getViewTreeOwners() {
        return (b) this.f30010I0.getValue();
    }

    @Override // p291o1.q0
    public r1 getWindowInfo() {
        return this.f30015M;
    }

    public final P0.b get_autofillManager$ui() {
        return this.f30072q0;
    }

    public final p0 n(p308oi.p pVar, AbstractC5558d0.f fVar, Y0.e eVar) {
        Reference referencePoll;
        B0.c cVar;
        Object obj;
        if (eVar != null) {
            return new p312p1.A0(eVar, null, this, pVar, fVar);
        }
        do {
            Qg.b bVar = this.f30032X0;
            referencePoll = ((ReferenceQueue) bVar.f15829b).poll();
            cVar = (B0.c) bVar.f15828a;
            if (referencePoll != null) {
                cVar.s(referencePoll);
            }
        } while (referencePoll != null);
        do {
            int i10 = cVar.f757c;
            if (i10 == 0) {
                obj = null;
                break;
            }
            obj = ((Reference) cVar.t(i10 - 1)).get();
        } while (obj == null);
        p0 p0Var = (p0) obj;
        if (p0Var == null) {
            return new p312p1.A0(getGraphicsContext().c(), getGraphicsContext(), this, pVar, fVar);
        }
        p0Var.h(pVar, fVar);
        return p0Var;
    }

    public final void o(E e10, boolean z10) {
        this.f30082y0.f(e10, z10);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        J0.f fVar;
        AbstractC2922u lifecycle;
        super.onAttachedToWindow();
        this.f30026U.onViewAttachedToWindow(this);
        if (f29999o1 == null) {
            RunnableC5668l runnableC5668l = new RunnableC5668l();
            f29999o1 = runnableC5668l;
            StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
            try {
                if (f29996l1 == null) {
                    f29996l1 = Class.forName("android.os.SystemProperties");
                }
                if (f29997m1 == null) {
                    StrictMode.setVmPolicy(StrictMode.VmPolicy.LAX);
                    Class<?> cls = f29996l1;
                    f29997m1 = cls != null ? cls.getDeclaredMethod("addChangeCallback", Runnable.class) : null;
                }
                Method method = f29997m1;
                if (method != null) {
                    method.invoke(null, runnableC5668l);
                }
            } catch (Throwable unused) {
            }
            StrictMode.setVmPolicy(vmPolicy);
        }
        H<a> h3 = f29998n1;
        synchronized (h3) {
            h3.g(this);
            Unit unit = Unit.f62964a;
        }
        this.f30015M.f67812c.setValue(Boolean.valueOf(hasWindowFocus()));
        J0 j10 = this.f30015M;
        j jVar = new j();
        if (j10.f67811b == null) {
            j10.f67810a = jVar;
        }
        C0 c10 = this.f30015M.f67811b;
        if (c10 != null) {
            c10.setValue(Y.a(this));
        }
        r(getRoot());
        q(getRoot());
        getSnapshotObserver().f66444a.d();
        P0.a aVar = this.f30071p0;
        if (aVar != null) {
            P0.i iVar = P0.i.f15266a;
            iVar.getClass();
            aVar.f15247c.registerCallback(iVar);
        }
        C cB = Jc.a.b(this);
        p218k5.e eVarD = K.d(this);
        g0 g0VarD = D1.v.d(this);
        LifecycleRetainedValuesStoreOwner.a aVar2 = this.f30047e;
        if (cB == null || g0VarD == null || aVar2 == null) {
            fVar = null;
        } else {
            f0 store = g0VarD.getViewModelStore();
            e0.d dVar = new e0.d();
            p374s3.a.C0822a extras = p374s3.a.C0822a.f75177b;
            kotlin.jvm.internal.l.g(store, "store");
            kotlin.jvm.internal.l.g(extras, "extras");
            p413u3.d dVar2 = new p413u3.d(store, dVar, extras);
            p445vi.d dVarB = G.f62970a.b(LifecycleRetainedValuesStoreOwner.class);
            String strH = dVarB.h();
            if (strH == null) {
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            LifecycleRetainedValuesStoreOwner lifecycleRetainedValuesStoreOwner = (LifecycleRetainedValuesStoreOwner) dVar2.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH), dVarB);
            Object parent = getParent();
            kotlin.jvm.internal.l.e(parent, "null cannot be cast to non-null type android.view.View");
            LifecycleRetainedValuesStoreOwner.b orCreateRetainedValuesStoreEntry = lifecycleRetainedValuesStoreOwner.getOrCreateRetainedValuesStoreEntry(((View) parent).getId());
            this.f30050f = orCreateRetainedValuesStoreEntry;
            fVar = orCreateRetainedValuesStoreEntry.f29993b;
        }
        if (fVar == null) {
            fVar = J0.a.f7835a;
        }
        this.f30053g = fVar;
        b viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners == null || (cB != null && eVarD != null && (cB != viewTreeOwners.f30089a || eVarD != viewTreeOwners.f30090b || g0VarD != viewTreeOwners.f30091c))) {
            if (cB == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagate ViewTreeLifecycleOwner!");
            }
            if (eVarD == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagateViewTreeSavedStateRegistryOwner!");
            }
            if (viewTreeOwners != null && (lifecycle = viewTreeOwners.f30089a.getLifecycle()) != null) {
                lifecycle.d(this);
            }
            cB.getLifecycle().a(this);
            b bVar = new b(cB, eVarD, g0VarD);
            set_viewTreeOwners(bVar);
            p308oi.l<? super b, Unit> lVar = this.f30011J0;
            if (lVar != null) {
                lVar.invoke(bVar);
            }
            this.f30011J0 = null;
        }
        p091e1.c cVar = this.f30023S0;
        int i10 = isInTouchMode() ? 1 : 2;
        cVar.getClass();
        cVar.f57079a.setValue(new p091e1.a(i10));
        b viewTreeOwners2 = getViewTreeOwners();
        AbstractC2922u lifecycle2 = viewTreeOwners2 != null ? viewTreeOwners2.f30089a.getLifecycle() : null;
        if (lifecycle2 == null) {
            throw C1336f.a("No lifecycle owner exists");
        }
        lifecycle2.a(this);
        lifecycle2.a(this.f30048e0);
        getViewTreeObserver().addOnGlobalLayoutListener(this);
        getViewTreeObserver().addOnScrollChangedListener(this);
        getViewTreeObserver().addOnTouchModeChangeListener(this);
        if (Build.VERSION.SDK_INT >= 31) {
            p312p1.B.f67775a.b(this);
        }
        P0.b bVar2 = this.f30072q0;
        if (bVar2 != null) {
            getFocusOwner().u().g(bVar2);
            getSemanticsOwner().f80048d.g(bVar2);
        }
        getFocusOwner().u().g(this);
    }

    @Override // android.view.View
    public final boolean onCheckIsTextEditor() {
        O0.l<p312p1.P> lVar = this.f30016M0.get();
        p312p1.P p8 = lVar != null ? lVar.f14381b : null;
        if (p8 == null) {
            return this.f30012K0.f3081d;
        }
        O0.l<F0> lVar2 = p8.f67832d.get();
        F0 f10 = lVar2 != null ? lVar2.f14381b : null;
        return f10 != null && (f10.f67796e ^ true);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        P(configuration);
    }

    @Override // android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        int i10;
        int i11 = 1;
        O0.l<p312p1.P> lVar = this.f30016M0.get();
        p312p1.P p8 = lVar != null ? lVar.f14381b : null;
        if (p8 == null) {
            E1.P p10 = this.f30012K0;
            if (p10.f3081d) {
                C1058q c1058q = p10.f3085h;
                E1.L l10 = p10.f3084g;
                int i12 = c1058q.f3152e;
                boolean z10 = c1058q.f3148a;
                if (i12 == 1) {
                    i10 = z10 ? 6 : 0;
                } else if (i12 == 0) {
                    i10 = 1;
                } else if (i12 == 2) {
                    i10 = 2;
                } else if (i12 == 6) {
                    i10 = 5;
                } else if (i12 == 5) {
                    i10 = 7;
                } else if (i12 == 3) {
                    i10 = 3;
                } else if (i12 == 4) {
                    i10 = 4;
                } else {
                    if (i12 != 7) {
                        throw new IllegalStateException("invalid ImeAction");
                    }
                }
                editorInfo.imeOptions = i10;
                int i13 = c1058q.f3151d;
                if (i13 == 1) {
                    editorInfo.inputType = 1;
                } else if (i13 == 2) {
                    editorInfo.inputType = 1;
                    editorInfo.imeOptions = Integer.MIN_VALUE | i10;
                } else if (i13 == 3) {
                    editorInfo.inputType = 2;
                } else if (i13 == 4) {
                    editorInfo.inputType = 3;
                } else if (i13 == 5) {
                    editorInfo.inputType = 17;
                } else if (i13 == 6) {
                    editorInfo.inputType = 33;
                } else if (i13 == 7) {
                    editorInfo.inputType = 129;
                } else if (i13 == 8) {
                    editorInfo.inputType = 18;
                } else {
                    if (i13 != 9) {
                        throw new IllegalStateException("Invalid Keyboard Type");
                    }
                    editorInfo.inputType = 8194;
                }
                if (!z10) {
                    int i14 = editorInfo.inputType;
                    if ((i14 & 1) == 1) {
                        editorInfo.inputType = i14 | 131072;
                        if (i12 == 1) {
                            editorInfo.imeOptions |= com.google.android.exoplayer2.C.BUFFER_FLAG_ENCRYPTED;
                        }
                    }
                }
                int i15 = editorInfo.inputType;
                if ((i15 & 1) == 1) {
                    int i16 = c1058q.f3149b;
                    if (i16 == 1) {
                        editorInfo.inputType = i15 | 4096;
                    } else if (i16 == 2) {
                        editorInfo.inputType = i15 | com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                    } else if (i16 == 3) {
                        editorInfo.inputType = i15 | com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    }
                    if (c1058q.f3150c) {
                        editorInfo.inputType |= 32768;
                    }
                }
                long j10 = l10.f3072b;
                int i17 = p507z1.W.f86328c;
                editorInfo.initialSelStart = (int) (j10 >> 32);
                editorInfo.initialSelEnd = (int) (j10 & 4294967295L);
                editorInfo.setInitialSurroundingSubText(l10.f3071a.f86347b, 0);
                editorInfo.imeOptions |= 33554432;
                if (androidx.emoji2.text.c.d()) {
                    androidx.emoji2.text.c.a().i(editorInfo);
                }
                E1.F f10 = new E1.F(p10.f3084g, new E1.S(p10), p10.f3085h.f3150c);
                p10.f3086i.add(new WeakReference(f10));
                return f10;
            }
        } else {
            O0.l<F0> lVar2 = p8.f67832d.get();
            F0 f11 = lVar2 != null ? lVar2.f14381b : null;
            if (f11 != null) {
                synchronized (f11.f67794c) {
                    if (f11.f67796e) {
                        return null;
                    }
                    InputConnection inputConnectionA = f11.f67792a.a(editorInfo);
                    S0.u uVar = new S0.u(f11, i11);
                    InputConnection a10 = Build.VERSION.SDK_INT >= 34 ? new E1.A(inputConnectionA, uVar) : new C1064x(inputConnectionA, uVar);
                    f11.f67795d.e(new O0(a10));
                    return a10;
                }
            }
        }
        return null;
    }

    @Override // android.view.View
    public final void onCreateVirtualViewTranslationRequests(long[] jArr, int[] iArr, Consumer<ViewTranslationRequest> consumer) {
        y yVar;
        String strB;
        Q0.a aVar = this.f30048e0;
        aVar.getClass();
        for (long j10 : jArr) {
            p447w1.A aB = aVar.d().b((int) j10);
            if (aB != null && (yVar = aB.f80043a) != null) {
                C1413i3.a();
                ViewTranslationRequest.Builder builderB = K3.I.b(aVar.f15586a.getAutofillId(), yVar.f80192g);
                List list = (List) r.a(yVar.f80189d, p447w1.D.f80051B);
                if (list != null && (strB = Q1.a.b(list, "\n", null, 62)) != null) {
                    builderB.setValue("android:text", TranslationRequestValue.forText(new C7015c(strB)));
                    consumer.accept(builderB.build());
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f30026U.onViewDetachedFromWindow(this);
        if (this.f30079x) {
            View view = this.l;
            if (view == null) {
                kotlin.jvm.internal.l.m("frameRateCategoryView");
                throw null;
            }
            removeView(view);
        }
        H<a> h3 = f29998n1;
        synchronized (h3) {
            h3.k(this);
            Unit unit = Unit.f62964a;
        }
        t tVar = getSnapshotObserver().f66444a;
        C1443o3 c1443o3 = tVar.f11931h;
        if (c1443o3 != null) {
            c1443o3.dispose();
        }
        tVar.a();
        J0 j10 = this.f30015M;
        if (j10.f67811b == null) {
            j10.f67810a = null;
        }
        b viewTreeOwners = getViewTreeOwners();
        AbstractC2922u lifecycle = viewTreeOwners != null ? viewTreeOwners.f30089a.getLifecycle() : null;
        if (lifecycle == null) {
            throw C1336f.a("No lifecycle owner exists");
        }
        lifecycle.d(this.f30048e0);
        lifecycle.d(this);
        P0.a aVar = this.f30071p0;
        if (aVar != null) {
            P0.i iVar = P0.i.f15266a;
            iVar.getClass();
            aVar.f15247c.unregisterCallback(iVar);
        }
        getViewTreeObserver().removeOnGlobalLayoutListener(this);
        getViewTreeObserver().removeOnScrollChangedListener(this);
        getViewTreeObserver().removeOnTouchModeChangeListener(this);
        LifecycleRetainedValuesStoreOwner.b bVar = this.f30050f;
        if (bVar != null) {
            bVar.f29994c = false;
        }
        this.f30050f = null;
        if (Build.VERSION.SDK_INT >= 31) {
            p312p1.B.f67775a.a(this);
        }
        P0.b bVar2 = this.f30072q0;
        if (bVar2 != null) {
            getSemanticsOwner().f80048d.k(bVar2);
            getFocusOwner().u().k(bVar2);
        }
        p467x1.d rectManager = getRectManager();
        Gf.o oVar = rectManager.f82756g;
        if (oVar != null) {
            O0.b.f14338a.removeCallbacks(oVar);
            rectManager.f82756g = null;
        }
        getFocusOwner().u().k(this);
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z10, int i10, Rect rect) {
        super.onFocusChanged(z10, i10, rect);
        if (z10 || hasFocus()) {
            return;
        }
        getFocusOwner().t();
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.f30005E0 = 0L;
        Q();
        int i10 = Build.VERSION.SDK_INT;
        if (32 > i10 || i10 >= 34) {
            return;
        }
        P(getResources().getConfiguration());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        this.f30005E0 = 0L;
        this.f30082y0.j(this.f30052f1);
        this.f30078w0 = null;
        Q();
        if (this.f30077v0 != null) {
            getAndroidViewsHandler$ui().layout(0, 0, i12 - i10, i13 - i11);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        S s10 = this.f30082y0;
        Trace.beginSection("AndroidOwner:onMeasure");
        try {
            if (!isAttachedToWindow()) {
                r(getRoot());
            }
            long jL = l(i10);
            long jL2 = l(i11);
            long jA = O1.a.C0145a.a((int) (jL >>> 32), (int) (jL & 4294967295L), (int) (jL2 >>> 32), (int) (4294967295L & jL2));
            O1.a aVar = this.f30078w0;
            if (aVar == null) {
                this.f30078w0 = new O1.a(jA);
                this.f30080x0 = false;
            } else if (!O1.a.b(aVar.f14391a, jA)) {
                this.f30080x0 = true;
            }
            s10.q(jA);
            s10.l();
            setMeasuredDimension(getRoot().f66496j0.f66543p.f65019a, getRoot().f66496j0.f66543p.f65020b);
            if (this.f30077v0 != null) {
                getAndroidViewsHandler$ui().measure(View.MeasureSpec.makeMeasureSpec(getRoot().f66496j0.f66543p.f65019a, com.google.android.exoplayer2.C.BUFFER_FLAG_ENCRYPTED), View.MeasureSpec.makeMeasureSpec(getRoot().f66496j0.f66543p.f65020b, com.google.android.exoplayer2.C.BUFFER_FLAG_ENCRYPTED));
            }
            Unit unit = Unit.f62964a;
        } finally {
            Trace.endSection();
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00a5  */
    @Override // android.view.View
    public final void onProvideAutofillVirtualStructure(ViewStructure viewStructure, int i10) {
        if (viewStructure != null) {
            P0.b bVar = this.f30072q0;
            if (bVar != null) {
                E e10 = bVar.f15250b.f80045a;
                AutofillId autofillId = bVar.f15255g;
                String str = bVar.f15253e;
                p467x1.d dVar = bVar.f15252d;
                P0.r.a(viewStructure, e10, autofillId, str, dVar);
                Object[] objArr = F.Q.f3529a;
                H h3 = new H(2);
                h3.g(e10);
                h3.g(viewStructure);
                while (h3.e()) {
                    Object objL = h3.l(h3.f3527b - 1);
                    kotlin.jvm.internal.l.e(objL, "null cannot be cast to non-null type android.view.ViewStructure");
                    ViewStructure viewStructure2 = (ViewStructure) objL;
                    Object objL2 = h3.l(h3.f3527b - 1);
                    kotlin.jvm.internal.l.e(objL2, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsInfo");
                    List<InterfaceC6563s> listW = ((InterfaceC6563s) objL2).w();
                    int size = listW.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        InterfaceC6563s interfaceC6563s = listW.get(i11);
                        if (!interfaceC6563s.k() && interfaceC6563s.b() && interfaceC6563s.h()) {
                            C6562q c6562qU = interfaceC6563s.u();
                            if (c6562qU != null) {
                                p447w1.K<C6546a<p308oi.l<C7015c, Boolean>>> k10 = C6561p.f80159g;
                                F.K<p447w1.K<?>, Object> k11 = c6562qU.f80178a;
                                if (k11.a(k10) || k11.a(C6561p.f80160h) || k11.a(p447w1.D.f80081q) || k11.a(p447w1.D.f80082r)) {
                                    ViewStructure viewStructureNewChild = viewStructure2.newChild(viewStructure2.addChildCount(1));
                                    P0.r.a(viewStructureNewChild, interfaceC6563s, autofillId, str, dVar);
                                    h3.g(interfaceC6563s);
                                    h3.g(viewStructureNewChild);
                                } else {
                                    h3.g(interfaceC6563s);
                                    h3.g(viewStructure2);
                                }
                            } else {
                                h3.g(interfaceC6563s);
                                h3.g(viewStructure2);
                            }
                        }
                    }
                }
            }
            P0.a aVar = this.f30071p0;
            if (aVar != null) {
                P0.l lVar = aVar.f15246b;
                if (lVar.f15267a.isEmpty()) {
                    return;
                }
                LinkedHashMap linkedHashMap = lVar.f15267a;
                int iAddChildCount = viewStructure.addChildCount(linkedHashMap.size());
                Iterator it = linkedHashMap.entrySet().iterator();
                if (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    int iIntValue = ((Number) entry.getKey()).intValue();
                    P0.k kVar = (P0.k) entry.getValue();
                    ViewStructure viewStructureNewChild2 = viewStructure.newChild(iAddChildCount);
                    viewStructureNewChild2.setAutofillId(aVar.f15248d, iIntValue);
                    viewStructureNewChild2.setId(iIntValue, aVar.f15245a.getContext().getPackageName(), null, null);
                    viewStructureNewChild2.setAutofillType(1);
                    kVar.getClass();
                    throw null;
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i10) {
        InterfaceC5062t interfaceC5062tA;
        int toolType = motionEvent.getToolType(i10);
        if (motionEvent.isFromSource(8194) || !motionEvent.isFromSource(16386) || (!(toolType == 2 || toolType == 4) || (interfaceC5062tA = getPointerIconService().a()) == null)) {
            return super.onResolvePointerIcon(motionEvent, i10);
        }
        Context context = getContext();
        if (interfaceC5062tA instanceof C5044a) {
            return null;
        }
        return interfaceC5062tA instanceof C5045b ? PointerIcon.getSystemIcon(context, ((C5045b) interfaceC5062tA).f59477b) : PointerIcon.getSystemIcon(context, ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
    }

    @Override // androidx.lifecycle.InterfaceC2910h
    public final void onResume(C c10) {
        InterfaceC6968f interfaceC6968fA;
        LifecycleRetainedValuesStoreOwner.b bVar = this.f30050f;
        if (bVar != null) {
            LifecycleRetainedValuesStoreOwner.a aVar = this.f30047e;
            kotlin.jvm.internal.l.d(aVar);
            Ck.q0 q0Var = bVar.f29992a;
            J0.d dVar = (J0.d) q0Var.f2390a;
            if (!dVar.f7838a || dVar.f7840c) {
                return;
            }
            try {
                interfaceC6968fA = aVar.a(new androidx.compose.ui.platform.c(bVar));
            } catch (CancellationException unused) {
                J0.d dVar2 = (J0.d) q0Var.f2390a;
                if (!dVar2.f7839b) {
                    if (dVar2.f7840c) {
                        K0.a.a("ManagedValuesStore tried to enter composition twice. Did you attempt to install the same store multiple times or into two compositions?");
                    }
                    dVar2.a();
                    dVar2.f7840c = true;
                }
                interfaceC6968fA = null;
            }
            InterfaceC6968f interfaceC6968f = bVar.f29995d;
            if (interfaceC6968f != null) {
                interfaceC6968f.cancel();
            }
            bVar.f29995d = interfaceC6968fA;
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i10) {
        O1.n nVar;
        if (this.f30038b) {
            int[] iArr = C2343k.f20718a;
            if (i10 != 0) {
                nVar = i10 != 1 ? null : O1.n.Rtl;
            } else {
                nVar = O1.n.Ltr;
            }
            if (nVar == null) {
                nVar = O1.n.Ltr;
            }
            setLayoutDirection(nVar);
        }
    }

    @Override // android.view.View
    public final void onScrollCaptureSearch(Rect rect, Point point, Consumer<ScrollCaptureTarget> consumer) {
        p429v1.k kVar;
        if (Build.VERSION.SDK_INT < 31 || (kVar = this.f30060i1) == null) {
            return;
        }
        p447w1.B semanticsOwner = getSemanticsOwner();
        p108ei.e coroutineContext = getCoroutineContext();
        B0.c cVar = new B0.c(0, new p429v1.l[16]);
        p229kg.b.e(semanticsOwner.a(), 0, new p429v1.h(1, cVar, B0.c.class, "add", "add(Ljava/lang/Object;)Z", 8));
        C5335f0.I(cVar.f755a, com.apple.android.music.library3.librarypin.o.f(p429v1.i.f77178a, p429v1.j.f77179a), 0, cVar.f757c);
        int i10 = cVar.f757c;
        p429v1.l lVar = (p429v1.l) (i10 == 0 ? null : cVar.f755a[i10 - 1]);
        if (lVar == null) {
            return;
        }
        C2505d c2505dA = Nj.H.a(coroutineContext);
        y yVar = lVar.f77181a;
        O1.k kVar2 = lVar.f77183c;
        p429v1.a aVar = new p429v1.a(yVar, kVar2, c2505dA, kVar, this);
        AbstractC5558d0 abstractC5558d0 = lVar.f77184d;
        U0.d dVarN = C1149a.m(abstractC5558d0).N(abstractC5558d0, true);
        long jC = kVar2.c();
        ScrollCaptureTarget scrollCaptureTargetA = C1349l0.a(this, com.apple.android.music.library3.librarypin.q.p(C0984b.l(dVarN)), new Point((int) (jC >> 32), (int) (jC & 4294967295L)), aVar);
        scrollCaptureTargetA.setScrollBounds(com.apple.android.music.library3.librarypin.q.p(kVar2));
        consumer.accept(scrollCaptureTargetA);
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        Q();
    }

    @Override // androidx.lifecycle.InterfaceC2910h
    public final void onStop(C c10) {
        LifecycleRetainedValuesStoreOwner.b bVar = this.f30050f;
        if (bVar != null) {
            J0.d dVar = (J0.d) bVar.f29992a.f2390a;
            if (dVar.f7838a && !dVar.f7840c) {
                InterfaceC6968f interfaceC6968f = bVar.f29995d;
                if (interfaceC6968f != null) {
                    interfaceC6968f.cancel();
                }
                bVar.f29995d = null;
                return;
            }
            if (dVar.f7839b) {
                return;
            }
            if (!dVar.f7840c) {
                K0.a.a("ManagedValuesStore tried to leave composition twice. Is the store installed in multiple places?");
            }
            if (!dVar.f7841d.e()) {
                K0.a.a("Attempted to start retaining exited values with pending exited values");
            }
            dVar.f7840c = false;
        }
    }

    @Override // android.view.ViewTreeObserver.OnTouchModeChangeListener
    public final void onTouchModeChanged(boolean z10) {
        int i10 = z10 ? 1 : 2;
        p091e1.c cVar = this.f30023S0;
        cVar.getClass();
        cVar.f57079a.setValue(new p091e1.a(i10));
    }

    @Override // android.view.View
    public final void onVirtualViewTranslationResponses(LongSparseArray<ViewTranslationResponse> longSparseArray) {
        Q0.a aVar = this.f30048e0;
        aVar.getClass();
        if (Build.VERSION.SDK_INT < 31) {
            return;
        }
        if (kotlin.jvm.internal.l.c(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            Q0.a.b.a(aVar, longSparseArray);
        } else {
            aVar.f15586a.post(new RunnableC1471u2(aVar, 1, longSparseArray));
        }
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z10) {
        this.f30015M.f67812c.setValue(Boolean.valueOf(z10));
        this.f30058h1 = true;
        super.onWindowFocusChanged(z10);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x007c  */
    public final int p(MotionEvent motionEvent) {
        int actionMasked;
        MotionEvent motionEvent2;
        a aVar;
        removeCallbacks(this.f30040b1);
        try {
            H(motionEvent);
            this.f30006F0 = true;
            x(false);
            Trace.beginSection("AndroidOwner:onTouch");
            try {
                int actionMasked2 = motionEvent.getActionMasked();
                MotionEvent motionEvent3 = this.f30029V0;
                boolean z10 = motionEvent3 != null && motionEvent3.getToolType(0) == 3;
                p173i1.B b10 = this.f30069n0;
                if (motionEvent3 != null) {
                    try {
                        if (!((motionEvent3.getSource() == motionEvent.getSource() && motionEvent3.getToolType(0) == motionEvent.getToolType(0)) ? false : true)) {
                            motionEvent2 = motionEvent3;
                        } else if (motionEvent3.getButtonState() != 0 || (actionMasked = motionEvent3.getActionMasked()) == 0 || actionMasked == 2 || actionMasked == 6) {
                            motionEvent2 = motionEvent3;
                            if (!b10.f59423e) {
                                b10.f59421c.f59545a.a();
                                b10.f59420b.c();
                            }
                        } else if (motionEvent3.getActionMasked() == 10 || !z10) {
                            motionEvent2 = motionEvent3;
                        } else {
                            O(motionEvent3, 10, motionEvent3.getEventTime(), true);
                            motionEvent2 = motionEvent3;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        Trace.endSection();
                        throw th;
                    }
                } else {
                    motionEvent2 = motionEvent3;
                }
                boolean z11 = motionEvent.getToolType(0) == 3;
                if (z10 || !z11 || actionMasked2 == 3 || actionMasked2 == 9 || !t(motionEvent)) {
                    aVar = this;
                } else {
                    aVar = this;
                    aVar.O(motionEvent, 9, motionEvent.getEventTime(), true);
                }
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                MotionEvent motionEvent4 = aVar.f30029V0;
                if (motionEvent4 != null && motionEvent4.getAction() == 10) {
                    MotionEvent motionEvent5 = aVar.f30029V0;
                    int pointerId = motionEvent5 != null ? motionEvent5.getPointerId(0) : -1;
                    int action = motionEvent.getAction();
                    C5055l c5055l = aVar.f30068m0;
                    if (action == 9 && motionEvent.getHistorySize() == 0) {
                        if (pointerId >= 0) {
                            c5055l.f59502c.delete(pointerId);
                            c5055l.f59501b.delete(pointerId);
                        }
                    } else if (motionEvent.getAction() == 0 && motionEvent.getHistorySize() == 0) {
                        MotionEvent motionEvent6 = aVar.f30029V0;
                        float x10 = motionEvent6 != null ? motionEvent6.getX() : Float.NaN;
                        MotionEvent motionEvent7 = aVar.f30029V0;
                        boolean z12 = (x10 == motionEvent.getX() && (motionEvent7 != null ? motionEvent7.getY() : Float.NaN) == motionEvent.getY()) ? false : true;
                        MotionEvent motionEvent8 = aVar.f30029V0;
                        boolean z13 = (motionEvent8 != null ? motionEvent8.getEventTime() : -1L) != motionEvent.getEventTime();
                        if (z12 || z13) {
                            if (pointerId >= 0) {
                                c5055l.f59502c.delete(pointerId);
                                c5055l.f59501b.delete(pointerId);
                            }
                            C5049f c5049f = b10.f59420b;
                            if (c5049f.f59485d) {
                                c5049f.f59485d = true;
                            } else {
                                c5049f.f59488g.f59516a.o();
                            }
                        }
                    }
                }
                aVar.f30029V0 = MotionEvent.obtainNoHistory(motionEvent);
                int iN = N(motionEvent);
                Trace.endSection();
                aVar.f30006F0 = false;
                return iN;
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            this.f30006F0 = false;
            throw th4;
        }
    }

    public final void r(E e10) {
        this.f30082y0.p(e10, false);
        B0.c<E> cVarK = e10.K();
        E[] eArr = cVarK.f755a;
        int i10 = cVarK.f757c;
        for (int i11 = 0; i11 < i10; i11++) {
            r(eArr[i11]);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i10, Rect rect) {
        if (!isFocused()) {
            C2339g c2339gD = C2343k.d(i10);
            int i11 = c2339gD != null ? c2339gD.f20717a : 7;
            Boolean boolB = getFocusOwner().b(i11, rect != null ? com.apple.android.music.library3.librarypin.q.r(rect) : null, new C5674o(i11));
            Boolean bool = Boolean.TRUE;
            if (!kotlin.jvm.internal.l.c(boolB, bool) && !kotlin.jvm.internal.l.c(getFocusOwner().b(i11, null, new C5676p(i11)), bool)) {
                if (!hasFocus()) {
                    return false;
                }
                if (i11 == 1 || i11 == 2) {
                    return getFocusOwner().p(i11);
                }
                return false;
            }
        }
        return true;
    }

    public void setAccessibilityEventBatchIntervalMillis(long j10) {
        this.f30045d0.f30129h = j10;
    }

    public final void setConfiguration(Configuration configuration) {
        this.f30070o0.setValue(configuration);
    }

    public final void setContentCaptureManager$ui(Q0.a aVar) {
        this.f30048e0 = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v3, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v5 */
    public void setCoroutineContext(p108ei.e eVar) {
        this.f30008H = eVar;
        ?? r10 = getRoot().f66494i0.f66680f;
        if (r10 instanceof O) {
            ((O) r10).M0();
        }
        if (!r10.f14367a.f14366H) {
            p234l1.a.b("visitSubtreeIf called on an unattached node");
        }
        B0.c cVar = new B0.c(0, new O0.i.c[16]);
        O0.i.c cVar2 = r10.f14367a;
        O0.i.c cVar3 = cVar2.f14372f;
        if (cVar3 == null) {
            C5571k.a(cVar, cVar2);
        } else {
            cVar.e(cVar3);
        }
        while (true) {
            int i10 = cVar.f757c;
            if (i10 == 0) {
                return;
            }
            O0.i.c cVar4 = (O0.i.c) cVar.t(i10 - 1);
            if ((cVar4.f14370d & 16) != 0) {
                for (O0.i.c cVar5 = cVar4; cVar5 != null && cVar5.f14366H; cVar5 = cVar5.f14372f) {
                    if ((cVar5.f14369c & 16) != 0) {
                        ?? B10 = cVar5;
                        ?? cVar6 = 0;
                        while (B10 != 0) {
                            if (B10 instanceof D0) {
                                D0 d10 = (D0) B10;
                                if (d10 instanceof O) {
                                    ((O) d10).M0();
                                }
                            } else if ((B10.f14369c & 16) != 0 && (B10 instanceof AbstractC5575m)) {
                                O0.i.c cVar7 = ((AbstractC5575m) B10).f66782M;
                                int i11 = 0;
                                B10 = B10;
                                cVar6 = cVar6;
                                while (cVar7 != null) {
                                    if ((cVar7.f14369c & 16) != 0) {
                                        i11++;
                                        cVar6 = cVar6;
                                        if (i11 == 1) {
                                            B10 = cVar7;
                                        } else {
                                            if (cVar6 == 0) {
                                                cVar6 = new B0.c(0, new O0.i.c[16]);
                                            }
                                            if (B10 != 0) {
                                                cVar6.e(B10);
                                                B10 = 0;
                                            }
                                            cVar6.e(cVar7);
                                        }
                                    }
                                    cVar7 = cVar7.f14372f;
                                    B10 = B10;
                                    cVar6 = cVar6;
                                }
                                if (i11 == 1) {
                                }
                            }
                            B10 = C5571k.b(cVar6);
                        }
                    }
                }
            }
            C5571k.a(cVar, cVar4);
        }
    }

    public final void setFrameEndScheduler$ui(LifecycleRetainedValuesStoreOwner.a aVar) {
        this.f30047e = aVar;
    }

    public final void setLastMatrixRecalculationAnimationTime$ui(long j10) {
        this.f30005E0 = j10;
    }

    public final void setOnViewTreeOwnersAvailable(p308oi.l<? super b, Unit> lVar) {
        b viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners != null) {
            lVar.invoke(viewTreeOwners);
        }
        if (isAttachedToWindow()) {
            return;
        }
        this.f30011J0 = lVar;
    }

    /* JADX INFO: renamed from: setPrimaryDirectionalMotionAxisOverride-r2epLt8$ui, reason: not valid java name */
    public final void m14setPrimaryDirectionalMotionAxisOverrider2epLt8$ui(p112f1.b bVar) {
        this.f30041c = bVar;
    }

    public void setUncaughtExceptionHandler(E0.a aVar) {
        this.f30082y0.getClass();
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public final boolean t(MotionEvent motionEvent) {
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        return 0.0f <= x10 && x10 <= ((float) getWidth()) && 0.0f <= y10 && y10 <= ((float) getHeight());
    }

    public final boolean v(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        return (motionEvent.getPointerCount() == 1 && (motionEvent2 = this.f30029V0) != null && motionEvent2.getPointerCount() == motionEvent.getPointerCount() && motionEvent.getRawX() == motionEvent2.getRawX() && motionEvent.getRawY() == motionEvent2.getRawY()) ? false : true;
    }

    public final long w(long j10) {
        G();
        long jB = T.b(j10, this.f30003C0);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (this.f30007G0 >> 32)) + Float.intBitsToFloat((int) (jB >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (this.f30007G0 & 4294967295L)) + Float.intBitsToFloat((int) (jB & 4294967295L));
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
    }

    public final void x(boolean z10) {
        l lVar;
        S s10 = this.f30082y0;
        if (s10.f66609b.c() || ((B0.c) s10.f66612e.f23050a).f757c != 0) {
            Trace.beginSection("AndroidOwner:measureAndLayout");
            if (z10) {
                try {
                    lVar = this.f30052f1;
                } finally {
                    Trace.endSection();
                }
            } else {
                lVar = null;
            }
            if (s10.j(lVar)) {
                requestLayout();
            }
            s10.a(false);
            if (this.f30067l0) {
                getViewTreeObserver().dispatchOnGlobalLayout();
                this.f30067l0 = false;
            }
            Unit unit = Unit.f62964a;
        }
    }

    public final void y(E e10, long j10) {
        S s10 = this.f30082y0;
        Trace.beginSection("AndroidOwner:measureAndLayout");
        try {
            s10.k(e10, j10);
            if (!s10.f66609b.c()) {
                s10.a(false);
                if (this.f30067l0) {
                    getViewTreeObserver().dispatchOnGlobalLayout();
                    this.f30067l0 = false;
                }
            }
            getRectManager().a();
            Unit unit = Unit.f62964a;
        } finally {
            Trace.endSection();
        }
    }

    public final boolean z(int i10) {
        if (i10 == 7 || i10 == 8) {
            return false;
        }
        Integer numC = C2343k.c(i10);
        if (numC == null) {
            throw C1336f.a("Invalid focus direction");
        }
        int iIntValue = numC.intValue();
        J jF = getFocusOwner().f();
        if (jF == null) {
            throw new IllegalStateException("findNextViewInEmbeddedView called when owner does not have anything focused.");
        }
        Integer numC2 = C2343k.c(i10);
        if (numC2 == null) {
            throw C1336f.a("Invalid focus direction");
        }
        int iIntValue2 = numC2.intValue();
        s sVar = C5571k.g(jF).f66469M;
        View interopView = sVar != null ? sVar.getInteropView() : null;
        View viewFindFocus = findFocus();
        FocusFinder focusFinder = FocusFinder.getInstance();
        View rootView = getRootView();
        kotlin.jvm.internal.l.e(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
        View viewFindNextFocus = focusFinder.findNextFocus((ViewGroup) rootView, viewFindFocus, iIntValue2);
        if (viewFindNextFocus == null || interopView == null || !p312p1.E.a(interopView, viewFindNextFocus)) {
            viewFindNextFocus = null;
        }
        if (viewFindNextFocus != null) {
            return C2343k.b(viewFindNextFocus, Integer.valueOf(iIntValue), null);
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i10) {
        kotlin.jvm.internal.l.d(view);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = generateDefaultLayoutParams();
        }
        addViewInLayout(view, i10, layoutParams, true);
    }

    @Override // p291o1.q0
    public C5660h getAccessibilityManager() {
        return this.f30051f0;
    }

    @Override // p291o1.q0
    public C5662i getClipboard() {
        return this.f30075t0;
    }

    @Override // p291o1.q0
    public C5664j getClipboardManager() {
        return this.f30074s0;
    }

    @Override // p291o1.q0
    public R0.b getDragAndDropManager() {
        return this.f30013L;
    }

    /* JADX INFO: renamed from: getLayoutNodes, reason: merged with bridge method [inline-methods] */
    public B<E> m15getLayoutNodes() {
        return this.f30030W;
    }

    @Override // p291o1.q0
    public a getOutOfFrameExecutor() {
        if (isAttachedToWindow()) {
            return this;
        }
        return null;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i10, int i11) {
        ViewGroup.LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
        layoutParamsGenerateDefaultLayoutParams.width = i10;
        layoutParamsGenerateDefaultLayoutParams.height = i11;
        Unit unit = Unit.f62964a;
        addViewInLayout(view, -1, layoutParamsGenerateDefaultLayoutParams, true);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, i10, layoutParams, true);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, -1, layoutParams, true);
    }

    @InterfaceC2824d
    public static /* synthetic */ void getFontLoader$annotations() {
    }

    public static /* synthetic */ void getLastMatrixRecalculationAnimationTime$ui$annotations() {
    }

    /* JADX INFO: renamed from: getPrimaryDirectionalMotionAxisOverride-dqNNBbU$ui$annotations, reason: not valid java name */
    public static /* synthetic */ void m12getPrimaryDirectionalMotionAxisOverridedqNNBbU$ui$annotations() {
    }

    public static /* synthetic */ void getRoot$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    @InterfaceC2824d
    public static /* synthetic */ void getTextInputService$annotations() {
    }

    public View getView() {
        return this;
    }

    /* JADX INFO: renamed from: androidx.compose.ui.platform.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public final class C0347a extends O0.i.c implements p391t1.a, G0, p214k1.a, p133g1.f, p291o1.B, p291o1.L0 {

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public final c f30084L = new c();

        /* JADX INFO: renamed from: androidx.compose.ui.platform.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0348a extends kotlin.jvm.internal.n implements p308oi.l<y0.a, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ y0 f30086a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0348a(y0 y0Var) {
                super(1);
                this.f30086a = y0Var;
            }

            @Override // p308oi.l
            public final Unit invoke(y0.a aVar) {
                aVar.h(this.f30086a, 0, 0, 0.0f);
                return Unit.f62964a;
            }
        }

        /* JADX INFO: renamed from: androidx.compose.ui.platform.a$a$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends kotlin.jvm.internal.n implements p308oi.l<J, Boolean> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ C2339g f30087a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C2339g c2339g) {
                super(1);
                this.f30087a = c2339g;
            }

            @Override // p308oi.l
            public final Boolean invoke(J j10) {
                return Boolean.valueOf(j10.v(this.f30087a.f20717a));
            }
        }

        /* JADX INFO: renamed from: androidx.compose.ui.platform.a$a$c */
        /* JADX INFO: compiled from: MusicApp */
        public static final class c extends kotlin.jvm.internal.n implements p308oi.l<H0, Unit> {
            public c() {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p308oi.l
            public final Unit invoke(H0 h3) {
                H0 h10 = h3;
                C0347a c0347a = C0347a.this;
                if (a.this.getInsetsListener().f65006f.p() > 0) {
                    B b10 = W0.f64935a;
                    long jA = h10.e1().a();
                    a aVar = a.this;
                    F.K k10 = aVar.getInsetsListener().f65005e;
                    int i10 = (int) (jA >> 32);
                    int i11 = (int) (jA & 4294967295L);
                    for (U0 u9 : W0.f64936b) {
                        V vD = k10.d(u9);
                        kotlin.jvm.internal.l.d(vD);
                        X0 x10 = (X0) vD;
                        W0.a(h10, u9.b(), x10.f64945h, i10, i11);
                        if (((Boolean) x10.f64939b.getValue()).booleanValue()) {
                            W0.a(h10, x10.f64943f, x10.f64947j, i10, i11);
                            W0.a(h10, x10.f64944g, x10.f64948k, i10, i11);
                        }
                        W0.a(h10, u9.c(), x10.f64946i, i10, i11);
                    }
                    H<InterfaceC7000t0<Rect>> h11 = aVar.getInsetsListener().f65007g;
                    if (h11.e()) {
                        M0.q<p252m1.A0> qVar = aVar.getInsetsListener().f65008h;
                        Object[] objArr = h11.f3526a;
                        int i12 = h11.f3527b;
                        for (int i13 = 0; i13 < i12; i13++) {
                            InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objArr[i13];
                            p252m1.A0 a10 = qVar.get(i13);
                            Rect rect = (Rect) interfaceC7000t0.getValue();
                            h10.C0(a10.a(), rect.left);
                            h10.C0(a10.b(), rect.top);
                            h10.C0(a10.d(), rect.right);
                            h10.C0(a10.c(), rect.bottom);
                        }
                    }
                }
                return Unit.f62964a;
            }
        }

        public C0347a() {
        }

        @Override // p133g1.f
        public final boolean O0(KeyEvent keyEvent) {
            return false;
        }

        @Override // p391t1.a
        public final Object Y1(AbstractC5558d0 abstractC5558d0, p391t1.b bVar, p150gi.c cVar) {
            long jI = abstractC5558d0.I(0L);
            U0.d dVar = (U0.d) bVar.invoke();
            U0.d dVarK = dVar != null ? dVar.k(jI) : null;
            if (dVarK != null) {
                a.this.requestRectangleOnScreen(new Rect((int) dVarK.f21745a, (int) dVarK.f21746b, (int) dVarK.f21747c, (int) dVarK.f21748d), false);
            }
            return Unit.f62964a;
        }

        @Override // p133g1.f
        public final boolean g1(KeyEvent keyEvent) {
            C2339g c2339g;
            int[] iArr = C2343k.f20718a;
            long jI = p133g1.c.i(keyEvent);
            boolean z10 = true;
            if (p133g1.a.a(jI, p133g1.a.f58462b)) {
                c2339g = new C2339g(2);
            } else if (p133g1.a.a(jI, p133g1.a.f58463c)) {
                c2339g = new C2339g(1);
            } else if (p133g1.a.a(jI, p133g1.a.f58475p)) {
                c2339g = new C2339g(keyEvent.isShiftPressed() ? 2 : 1);
            } else if (p133g1.a.a(jI, p133g1.a.f58467g)) {
                c2339g = new C2339g(4);
            } else if (p133g1.a.a(jI, p133g1.a.f58466f)) {
                c2339g = new C2339g(3);
            } else if (p133g1.a.a(jI, p133g1.a.f58464d) || p133g1.a.a(jI, p133g1.a.f58457C)) {
                c2339g = new C2339g(5);
            } else if (p133g1.a.a(jI, p133g1.a.f58465e) || p133g1.a.a(jI, p133g1.a.f58458D)) {
                c2339g = new C2339g(6);
            } else if (p133g1.a.a(jI, p133g1.a.f58468h) || p133g1.a.a(jI, p133g1.a.f58477r) || p133g1.a.a(jI, p133g1.a.f58459E)) {
                c2339g = new C2339g(7);
            } else {
                c2339g = (p133g1.a.a(jI, p133g1.a.f58461a) || p133g1.a.a(jI, p133g1.a.f58480u)) ? new C2339g(8) : null;
            }
            if (c2339g != null && p133g1.c.j(keyEvent) == 2) {
                a aVar = a.this;
                J jF = aVar.getFocusOwner().f();
                int i10 = c2339g.f20717a;
                if (jF == null || !jF.f20685L || !aVar.z(i10)) {
                    Boolean boolB = aVar.getFocusOwner().b(i10, aVar.getEmbeddedViewFocusRect(), new b(c2339g));
                    if (!(boolB != null ? boolB.booleanValue() : true)) {
                        if (i10 != 1 && i10 != 2) {
                            z10 = false;
                        }
                        if (z10) {
                            Integer numC = C2343k.c(i10);
                            int iIntValue = numC != null ? numC.intValue() : 2;
                            FocusFinder focusFinder = FocusFinder.getInstance();
                            View rootView = aVar.getRootView();
                            kotlin.jvm.internal.l.e(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
                            View viewFindNextFocus = focusFinder.findNextFocus((ViewGroup) rootView, aVar.getView(), iIntValue);
                            if (viewFindNextFocus == null || viewFindNextFocus.equals(aVar)) {
                                return aVar.getFocusOwner().p(i10);
                            }
                        }
                    }
                }
                return true;
            }
            return false;
        }

        @Override // p291o1.B
        public final InterfaceC5436b0 o(InterfaceC5440d0 interfaceC5440d0, p252m1.Z z10, long j10) {
            y0 y0VarZ = z10.z(j10);
            return interfaceC5440d0.e2(y0VarZ.f65019a, y0VarZ.f65020b, p042bi.y.f36259a, this.f30084L, new C0348a(y0VarZ));
        }

        @Override // p291o1.L0
        public final Object x() {
            return "androidx.compose.ui.layout.WindowInsetsRulers";
        }

        @Override // p291o1.G0
        public final void I0(p447w1.L l) {
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }

    @Override // p291o1.q0
    public void setShowLayoutBounds(boolean z10) {
    }

    public final void setUncaughtExceptionHandler$ui(E0.a aVar) {
    }
}
