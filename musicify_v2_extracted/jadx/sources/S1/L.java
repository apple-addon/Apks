package S1;

import C3.C0984b;
import J4.C1443o3;
import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.Build;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.window.OnBackInvokedCallback;
import com.apple.android.music.R;
import java.util.UUID;
import kotlin.Unit;
import p312p1.AbstractC5643a;
import p506z0.AbstractC7007x;
import p506z0.C0;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ViewConstructor"})
public final class L extends AbstractC5643a {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final a f18996i0 = a.f19016a;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final boolean f18997H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final P f18998L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final WindowManager f18999M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final WindowManager.LayoutParams f19000Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public S f19001T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public O1.n f19002U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final C0 f19003V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final C0 f19004W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public O1.k f19005a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final p506z0.M f19006b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final Rect f19007c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final M0.t f19008d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public C f19009e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final C0 f19010f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f19011g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final int[] f19012h0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p308oi.a<Unit> f19013k;
    public T l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f19014x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final View f19015y;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.l<L, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f19016a = new a(1);

        @Override // p308oi.l
        public final Unit invoke(L l) {
            L l10 = l;
            if (l10.isAttachedToWindow()) {
                l10.o();
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f19018b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i10) {
            super(2);
            this.f19018b = i10;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            num.intValue();
            int iM = com.apple.android.music.library3.librarypin.o.m(this.f19018b | 1);
            L.this.a(interfaceC6988n, iM);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f19019a;

        static {
            int[] iArr = new int[O1.n.values().length];
            try {
                iArr[O1.n.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[O1.n.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f19019a = iArr;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.E f19020a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ L f19021b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ O1.k f19022c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ long f19023d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ long f19024e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(kotlin.jvm.internal.E e10, L l, O1.k kVar, long j10, long j11) {
            super(0);
            this.f19020a = e10;
            this.f19021b = l;
            this.f19022c = kVar;
            this.f19023d = j10;
            this.f19024e = j11;
        }

        @Override // p308oi.a
        public final Unit invoke() {
            L l = this.f19021b;
            S positionProvider = l.getPositionProvider();
            O1.n parentLayoutDirection = l.getParentLayoutDirection();
            this.f19020a.f62968a = positionProvider.a(this.f19022c, this.f19023d, parentLayoutDirection, this.f19024e);
            return Unit.f62964a;
        }
    }

    public L() {
        throw null;
    }

    public L(p308oi.a aVar, T t9, String str, View view, O1.c cVar, S s10, UUID uuid, boolean z10) {
        P p8 = new P();
        super(view.getContext(), null, 6, 0);
        this.f19013k = aVar;
        this.l = t9;
        this.f19014x = str;
        this.f19015y = view;
        this.f18997H = z10;
        this.f18998L = p8;
        Object systemService = view.getContext().getSystemService("window");
        kotlin.jvm.internal.l.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.f18999M = (WindowManager) systemService;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.gravity = 8388659;
        T t10 = this.l;
        boolean zB = C2116k.b(view);
        boolean z11 = t10.f19031b;
        int i10 = t10.f19030a;
        if (z11 && zB) {
            i10 |= com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        } else if (z11 && !zB) {
            i10 &= -8193;
        }
        layoutParams.flags = i10;
        layoutParams.type = 1002;
        layoutParams.token = view.getApplicationWindowToken();
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.setTitle(view.getContext().getResources().getString(R.string.default_popup_window_title));
        this.f19000Q = layoutParams;
        this.f19001T = s10;
        this.f19002U = O1.n.Ltr;
        this.f19003V = C4.f.h(null);
        this.f19004W = C4.f.h(null);
        this.f19006b0 = C4.f.f(new M(this));
        this.f19007c0 = new Rect();
        this.f19008d0 = new M0.t(new O(this, 0));
        setId(android.R.id.content);
        Jc.a.e(this, Jc.a.b(view));
        D1.v.k(this, D1.v.d(view));
        W.K.h(this, W.K.d(view));
        setTag(R.id.compose_view_saveable_id_tag, "Popup:" + uuid);
        setClipChildren(false);
        setElevation(cVar.A1((float) 8));
        setOutlineProvider(new K());
        this.f19010f0 = C4.f.h(F.f18973a);
        this.f19012h0 = new int[2];
    }

    private final p308oi.p<InterfaceC6988n, Integer, Unit> getContent() {
        return (p308oi.p) this.f19010f0.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final p252m1.A getParentLayoutCoordinates() {
        return (p252m1.A) this.f19004W.getValue();
    }

    private final O1.k getVisibleDisplayBounds() {
        this.f18998L.getClass();
        View view = this.f19015y;
        Rect rect = this.f19007c0;
        view.getWindowVisibleDisplayFrame(rect);
        p506z0.T t9 = C2116k.f19054a;
        return new O1.k(rect.left, rect.top, rect.right, rect.bottom);
    }

    private final void setContent(p308oi.p<? super InterfaceC6988n, ? super Integer, Unit> pVar) {
        this.f19010f0.setValue(pVar);
    }

    private final void setParentLayoutCoordinates(p252m1.A a10) {
        this.f19004W.setValue(a10);
    }

    @Override // p312p1.AbstractC5643a
    public final void a(InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(-857613600);
        int i11 = (c6994qI.C(this) ? 4 : 2) | i10;
        if (c6994qI.s(i11 & 1, (i11 & 3) != 2)) {
            getContent().invoke(c6994qI, 0);
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new b(i10);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.l.f19032c) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (keyEvent.getKeyCode() == 4 || keyEvent.getKeyCode() == 111) {
            KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
            if (keyDispatcherState == null) {
                return super.dispatchKeyEvent(keyEvent);
            }
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                keyDispatcherState.startTracking(keyEvent, this);
                return true;
            }
            if (keyEvent.getAction() == 1 && keyDispatcherState.isTracking(keyEvent) && !keyEvent.isCanceled()) {
                p308oi.a<Unit> aVar = this.f19013k;
                if (aVar != null) {
                    aVar.invoke();
                }
                return true;
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // p312p1.AbstractC5643a
    public final void g(boolean z10, int i10, int i11, int i12, int i13) {
        super.g(z10, i10, i11, i12, i13);
        this.l.getClass();
        View childAt = getChildAt(0);
        if (childAt == null) {
            return;
        }
        WindowManager.LayoutParams layoutParams = this.f19000Q;
        layoutParams.width = childAt.getMeasuredWidth();
        layoutParams.height = childAt.getMeasuredHeight();
        this.f18998L.getClass();
        this.f18999M.updateViewLayout(this, layoutParams);
    }

    public final boolean getCanCalculatePosition() {
        return ((Boolean) this.f19006b0.getValue()).booleanValue();
    }

    public final WindowManager.LayoutParams getParams$ui() {
        return this.f19000Q;
    }

    public final O1.n getParentLayoutDirection() {
        return this.f19002U;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: getPopupContentSize-bOM6tXw, reason: not valid java name */
    public final O1.l m7getPopupContentSizebOM6tXw() {
        return (O1.l) this.f19003V.getValue();
    }

    public final S getPositionProvider() {
        return this.f19001T;
    }

    @Override // p312p1.AbstractC5643a
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.f19011g0;
    }

    public final String getTestTag() {
        return this.f19014x;
    }

    public /* bridge */ /* synthetic */ View getViewRoot() {
        return null;
    }

    @Override // p312p1.AbstractC5643a
    public final void h(int i10, int i11) {
        this.l.getClass();
        O1.k visibleDisplayBounds = getVisibleDisplayBounds();
        super.h(View.MeasureSpec.makeMeasureSpec(visibleDisplayBounds.d(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(visibleDisplayBounds.b(), Integer.MIN_VALUE));
    }

    public final void k(AbstractC7007x abstractC7007x, p308oi.p<? super InterfaceC6988n, ? super Integer, Unit> pVar) {
        setParentCompositionContext(abstractC7007x);
        setContent(pVar);
        this.f19011g0 = true;
    }

    public final void l(p308oi.a<Unit> aVar, T t9, String str, O1.n nVar) {
        this.f19013k = aVar;
        this.f19014x = str;
        if (!kotlin.jvm.internal.l.c(this.l, t9)) {
            t9.getClass();
            WindowManager.LayoutParams layoutParams = this.f19000Q;
            this.l = t9;
            boolean zB = C2116k.b(this.f19015y);
            boolean z10 = t9.f19031b;
            int i10 = t9.f19030a;
            if (z10 && zB) {
                i10 |= com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
            } else if (z10 && !zB) {
                i10 &= -8193;
            }
            layoutParams.flags = i10;
            this.f18998L.getClass();
            this.f18999M.updateViewLayout(this, layoutParams);
        }
        int i11 = c.f19019a[nVar.ordinal()];
        int i12 = 1;
        if (i11 == 1) {
            i12 = 0;
        } else if (i11 != 2) {
            throw new p020ai.n();
        }
        super.setLayoutDirection(i12);
    }

    public final void m() {
        p252m1.A parentLayoutCoordinates = getParentLayoutCoordinates();
        if (parentLayoutCoordinates != null) {
            if (!parentLayoutCoordinates.b()) {
                parentLayoutCoordinates = null;
            }
            if (parentLayoutCoordinates == null) {
                return;
            }
            long jA = parentLayoutCoordinates.a();
            long jY = parentLayoutCoordinates.y(0L);
            O1.k kVarB = C0984b.b((((long) Math.round(Float.intBitsToFloat((int) (jY >> 32)))) << 32) | (4294967295L & ((long) Math.round(Float.intBitsToFloat((int) (jY & 4294967295L))))), jA);
            if (kVarB.equals(this.f19005a0)) {
                return;
            }
            this.f19005a0 = kVarB;
            o();
        }
    }

    public final void n(p252m1.A a10) {
        setParentLayoutCoordinates(a10);
        m();
    }

    public final void o() {
        O1.l lVarM7getPopupContentSizebOM6tXw;
        O1.k kVar = this.f19005a0;
        if (kVar == null || (lVarM7getPopupContentSizebOM6tXw = m7getPopupContentSizebOM6tXw()) == null) {
            return;
        }
        O1.k visibleDisplayBounds = getVisibleDisplayBounds();
        long jD = (((long) visibleDisplayBounds.d()) << 32) | (((long) visibleDisplayBounds.b()) & 4294967295L);
        kotlin.jvm.internal.E e10 = new kotlin.jvm.internal.E();
        e10.f62968a = 0L;
        this.f19008d0.c(this, f18996i0, new d(e10, this, kVar, jD, lVarM7getPopupContentSizebOM6tXw.f14406a));
        int[] iArr = new int[2];
        this.f19015y.getLocationOnScreen(iArr);
        WindowManager.LayoutParams layoutParams = this.f19000Q;
        if (this.f18997H) {
            long j10 = e10.f62968a;
            layoutParams.x = (int) (j10 >> 32);
            layoutParams.y = (int) (j10 & 4294967295L);
        } else {
            long j11 = e10.f62968a;
            layoutParams.x = ((int) (j11 >> 32)) - iArr[0];
            layoutParams.y = ((int) (j11 & 4294967295L)) - iArr[1];
        }
        boolean z10 = this.l.f19034e;
        P p8 = this.f18998L;
        if (z10) {
            p8.getClass();
            setSystemGestureExclusionRects(p042bi.o.v(new Rect(0, 0, (int) (jD >> 32), (int) (jD & 4294967295L))));
        }
        p8.getClass();
        this.f18999M.updateViewLayout(this, layoutParams);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [S1.C] */
    @Override // p312p1.AbstractC5643a, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f19008d0.d();
        if (!this.l.f19032c || Build.VERSION.SDK_INT < 33) {
            return;
        }
        if (this.f19009e0 == null) {
            final p308oi.a<Unit> aVar = this.f19013k;
            this.f19009e0 = new OnBackInvokedCallback() { // from class: S1.C
                public final void onBackInvoked() {
                    p308oi.a aVar2 = aVar;
                    if (aVar2 != null) {
                        aVar2.invoke();
                    }
                }
            };
        }
        D.a(this, this.f19009e0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        M0.t tVar = this.f19008d0;
        C1443o3 c1443o3 = tVar.f11931h;
        if (c1443o3 != null) {
            c1443o3.dispose();
        }
        tVar.a();
        if (Build.VERSION.SDK_INT >= 33) {
            D.b(this, this.f19009e0);
        }
        this.f19009e0 = null;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.l.f19033d) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && (motionEvent.getX() < 0.0f || motionEvent.getX() >= getWidth() || motionEvent.getY() < 0.0f || motionEvent.getY() >= getHeight())) {
            p308oi.a<Unit> aVar = this.f19013k;
            if (aVar != null) {
                aVar.invoke();
                return true;
            }
        } else {
            if (motionEvent == null || motionEvent.getAction() != 4) {
                return super.onTouchEvent(motionEvent);
            }
            p308oi.a<Unit> aVar2 = this.f19013k;
            if (aVar2 != null) {
                aVar2.invoke();
            }
        }
        return true;
    }

    public final void setParentLayoutDirection(O1.n nVar) {
        this.f19002U = nVar;
    }

    /* JADX INFO: renamed from: setPopupContentSize-fhxjrPA, reason: not valid java name */
    public final void m8setPopupContentSizefhxjrPA(O1.l lVar) {
        this.f19003V.setValue(lVar);
    }

    public final void setPositionProvider(S s10) {
        this.f19001T = s10;
    }

    public final void setTestTag(String str) {
        this.f19014x = str;
    }

    public static /* synthetic */ void getParams$ui$annotations() {
    }

    public AbstractC5643a getSubCompositionView() {
        return this;
    }

    @Override // android.view.View
    public void setLayoutDirection(int i10) {
    }
}
