package p379S1;

import ai.C8537n;
import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.Build;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.window.OnBackInvokedCallback;
import bi.C10076o;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.google.android.exoplayer2.C16311C;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19963E;
import kotlin.jvm.internal.C19981l;
import p047C3.C0514b;
import p048C4.C0558f;
import p067D1.C0767v;
import p196J4.C2756o3;
import p204Jc.C2859a;
import p253M0.C3587t;
import p295O1.C4297k;
import p295O1.C4298l;
import p295O1.EnumC4300n;
import p295O1.InterfaceC4289c;
import p457W.C7296K;
import p757m1.InterfaceC20458A;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p808p1.AbstractC21428a;
import p984z0.AbstractC25634x;
import p984z0.C25512C0;
import p984z0.C25538M;
import p984z0.C25550S0;
import p984z0.C25551T;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: S1.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ViewConstructor"})
public final class C5688L extends AbstractC21428a {

    /* JADX INFO: renamed from: i0 */
    public static final a f19240i0 = a.f19261a;

    /* JADX INFO: renamed from: H */
    public final boolean f19241H;

    /* JADX INFO: renamed from: L */
    public final C5692P f19242L;

    /* JADX INFO: renamed from: M */
    public final WindowManager f19243M;

    /* JADX INFO: renamed from: Q */
    public final WindowManager.LayoutParams f19244Q;

    /* JADX INFO: renamed from: T */
    public InterfaceC5694S f19245T;

    /* JADX INFO: renamed from: U */
    public EnumC4300n f19246U;

    /* JADX INFO: renamed from: V */
    public final C25512C0 f19247V;

    /* JADX INFO: renamed from: W */
    public final C25512C0 f19248W;

    /* JADX INFO: renamed from: a0 */
    public C4297k f19249a0;

    /* JADX INFO: renamed from: b0 */
    public final C25538M f19250b0;

    /* JADX INFO: renamed from: c0 */
    public final Rect f19251c0;

    /* JADX INFO: renamed from: d0 */
    public final C3587t f19252d0;

    /* JADX INFO: renamed from: e0 */
    public C5679C f19253e0;

    /* JADX INFO: renamed from: f0 */
    public final C25512C0 f19254f0;

    /* JADX INFO: renamed from: g0 */
    public boolean f19255g0;

    /* JADX INFO: renamed from: h0 */
    public final int[] f19256h0;

    /* JADX INFO: renamed from: k */
    public InterfaceC21222a<Unit> f19257k;

    /* JADX INFO: renamed from: l */
    public C5695T f19258l;

    /* JADX INFO: renamed from: x */
    public String f19259x;

    /* JADX INFO: renamed from: y */
    public final View f19260y;

    /* JADX INFO: renamed from: S1.L$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21233l<C5688L, Unit> {

        /* JADX INFO: renamed from: a */
        public static final a f19261a = new a(1);

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(C5688L c5688l) {
            C5688L c5688l2 = c5688l;
            if (c5688l2.isAttachedToWindow()) {
                c5688l2.m8285o();
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: S1.L$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC19983n implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f19263b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i10) {
            super(2);
            this.f19263b = i10;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            num.intValue();
            int iM16738m = C13017o.m16738m(this.f19263b | 1);
            C5688L.this.mo8275a(interfaceC25604n, iM16738m);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: S1.L$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f19264a;

        static {
            int[] iArr = new int[EnumC4300n.values().length];
            try {
                iArr[EnumC4300n.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC4300n.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f19264a = iArr;
        }
    }

    /* JADX INFO: renamed from: S1.L$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends AbstractC19983n implements InterfaceC21222a<Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C19963E f19265a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C5688L f19266b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C4297k f19267c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ long f19268d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ long f19269e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C19963E c19963e, C5688L c5688l, C4297k c4297k, long j10, long j11) {
            super(0);
            this.f19265a = c19963e;
            this.f19266b = c5688l;
            this.f19267c = c4297k;
            this.f19268d = j10;
            this.f19269e = j11;
        }

        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() {
            C5688L c5688l = this.f19266b;
            InterfaceC5694S positionProvider = c5688l.getPositionProvider();
            EnumC4300n parentLayoutDirection = c5688l.getParentLayoutDirection();
            this.f19265a.f64586a = positionProvider.mo1292a(this.f19267c, this.f19268d, parentLayoutDirection, this.f19269e);
            return Unit.f64582a;
        }
    }

    public C5688L() {
        throw null;
    }

    public C5688L(InterfaceC21222a interfaceC21222a, C5695T c5695t, String str, View view, InterfaceC4289c interfaceC4289c, InterfaceC5694S interfaceC5694S, UUID uuid, boolean z10) {
        C5692P c5692p = new C5692P();
        super(view.getContext(), null, 6, 0);
        this.f19257k = interfaceC21222a;
        this.f19258l = c5695t;
        this.f19259x = str;
        this.f19260y = view;
        this.f19241H = z10;
        this.f19242L = c5692p;
        Object systemService = view.getContext().getSystemService("window");
        C19981l.m26523e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.f19243M = (WindowManager) systemService;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.gravity = 8388659;
        C5695T c5695t2 = this.f19258l;
        boolean zM8289b = C5708k.m8289b(view);
        boolean z11 = c5695t2.f19276b;
        int i10 = c5695t2.f19275a;
        if (z11 && zM8289b) {
            i10 |= C16311C.ROLE_FLAG_EASY_TO_READ;
        } else if (z11 && !zM8289b) {
            i10 &= -8193;
        }
        layoutParams.flags = i10;
        layoutParams.type = 1002;
        layoutParams.token = view.getApplicationWindowToken();
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.setTitle(view.getContext().getResources().getString(R.string.default_popup_window_title));
        this.f19244Q = layoutParams;
        this.f19245T = interfaceC5694S;
        this.f19246U = EnumC4300n.Ltr;
        this.f19247V = C0558f.m1093h(null);
        this.f19248W = C0558f.m1093h(null);
        this.f19250b0 = C0558f.m1091f(new C5689M(this));
        this.f19251c0 = new Rect();
        this.f19252d0 = new C3587t(new C5691O(this, 0));
        setId(android.R.id.content);
        C2859a.m4707e(this, C2859a.m4704b(view));
        C0767v.m1399k(this, C0767v.m1393d(view));
        C7296K.m9765h(this, C7296K.m9761d(view));
        setTag(R.id.compose_view_saveable_id_tag, "Popup:" + uuid);
        setClipChildren(false);
        setElevation(interfaceC4289c.mo6312A1((float) 8));
        setOutlineProvider(new C5687K());
        this.f19254f0 = C0558f.m1093h(C5682F.f19216a);
        this.f19256h0 = new int[2];
    }

    private final InterfaceC21237p<InterfaceC25604n, Integer, Unit> getContent() {
        return (InterfaceC21237p) this.f19254f0.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC20458A getParentLayoutCoordinates() {
        return (InterfaceC20458A) this.f19248W.getValue();
    }

    private final C4297k getVisibleDisplayBounds() {
        this.f19242L.getClass();
        View view = this.f19260y;
        Rect rect = this.f19251c0;
        view.getWindowVisibleDisplayFrame(rect);
        C25551T c25551t = C5708k.f19299a;
        return new C4297k(rect.left, rect.top, rect.right, rect.bottom);
    }

    private final void setContent(InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit> interfaceC21237p) {
        this.f19254f0.setValue(interfaceC21237p);
    }

    private final void setParentLayoutCoordinates(InterfaceC20458A interfaceC20458A) {
        this.f19248W.setValue(interfaceC20458A);
    }

    @Override // p808p1.AbstractC21428a
    /* JADX INFO: renamed from: a */
    public final void mo8275a(InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-857613600);
        int i11 = (c25613qMo31819i.mo31797C(this) ? 4 : 2) | i10;
        if (c25613qMo31819i.mo31829s(i11 & 1, (i11 & 3) != 2)) {
            getContent().invoke(c25613qMo31819i, 0);
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new b(i10);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.f19258l.f19277c) {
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
                InterfaceC21222a<Unit> interfaceC21222a = this.f19257k;
                if (interfaceC21222a != null) {
                    interfaceC21222a.invoke();
                }
                return true;
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // p808p1.AbstractC21428a
    /* JADX INFO: renamed from: g */
    public final void mo8276g(boolean z10, int i10, int i11, int i12, int i13) {
        super.mo8276g(z10, i10, i11, i12, i13);
        this.f19258l.getClass();
        View childAt = getChildAt(0);
        if (childAt == null) {
            return;
        }
        WindowManager.LayoutParams layoutParams = this.f19244Q;
        layoutParams.width = childAt.getMeasuredWidth();
        layoutParams.height = childAt.getMeasuredHeight();
        this.f19242L.getClass();
        this.f19243M.updateViewLayout(this, layoutParams);
    }

    public final boolean getCanCalculatePosition() {
        return ((Boolean) this.f19250b0.getValue()).booleanValue();
    }

    public final WindowManager.LayoutParams getParams$ui() {
        return this.f19244Q;
    }

    public final EnumC4300n getParentLayoutDirection() {
        return this.f19246U;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: getPopupContentSize-bOM6tXw, reason: not valid java name */
    public final C4298l m32312getPopupContentSizebOM6tXw() {
        return (C4298l) this.f19247V.getValue();
    }

    public final InterfaceC5694S getPositionProvider() {
        return this.f19245T;
    }

    @Override // p808p1.AbstractC21428a
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.f19255g0;
    }

    public final String getTestTag() {
        return this.f19259x;
    }

    public /* bridge */ /* synthetic */ View getViewRoot() {
        return null;
    }

    @Override // p808p1.AbstractC21428a
    /* JADX INFO: renamed from: h */
    public final void mo8277h(int i10, int i11) {
        this.f19258l.getClass();
        C4297k visibleDisplayBounds = getVisibleDisplayBounds();
        super.mo8277h(View.MeasureSpec.makeMeasureSpec(visibleDisplayBounds.m6489d(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(visibleDisplayBounds.m6487b(), Integer.MIN_VALUE));
    }

    /* JADX INFO: renamed from: k */
    public final void m8281k(AbstractC25634x abstractC25634x, InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit> interfaceC21237p) {
        setParentCompositionContext(abstractC25634x);
        setContent(interfaceC21237p);
        this.f19255g0 = true;
    }

    /* JADX INFO: renamed from: l */
    public final void m8282l(InterfaceC21222a<Unit> interfaceC21222a, C5695T c5695t, String str, EnumC4300n enumC4300n) {
        this.f19257k = interfaceC21222a;
        this.f19259x = str;
        if (!C19981l.m26521c(this.f19258l, c5695t)) {
            c5695t.getClass();
            WindowManager.LayoutParams layoutParams = this.f19244Q;
            this.f19258l = c5695t;
            boolean zM8289b = C5708k.m8289b(this.f19260y);
            boolean z10 = c5695t.f19276b;
            int i10 = c5695t.f19275a;
            if (z10 && zM8289b) {
                i10 |= C16311C.ROLE_FLAG_EASY_TO_READ;
            } else if (z10 && !zM8289b) {
                i10 &= -8193;
            }
            layoutParams.flags = i10;
            this.f19242L.getClass();
            this.f19243M.updateViewLayout(this, layoutParams);
        }
        int i11 = c.f19264a[enumC4300n.ordinal()];
        int i12 = 1;
        if (i11 == 1) {
            i12 = 0;
        } else if (i11 != 2) {
            throw new C8537n();
        }
        super.setLayoutDirection(i12);
    }

    /* JADX INFO: renamed from: m */
    public final void m8283m() {
        InterfaceC20458A parentLayoutCoordinates = getParentLayoutCoordinates();
        if (parentLayoutCoordinates != null) {
            if (!parentLayoutCoordinates.mo26998b()) {
                parentLayoutCoordinates = null;
            }
            if (parentLayoutCoordinates == null) {
                return;
            }
            long jMo26997a = parentLayoutCoordinates.mo26997a();
            long jMo27004y = parentLayoutCoordinates.mo27004y(0L);
            C4297k c4297kM944b = C0514b.m944b((((long) Math.round(Float.intBitsToFloat((int) (jMo27004y >> 32)))) << 32) | (4294967295L & ((long) Math.round(Float.intBitsToFloat((int) (jMo27004y & 4294967295L))))), jMo26997a);
            if (c4297kM944b.equals(this.f19249a0)) {
                return;
            }
            this.f19249a0 = c4297kM944b;
            m8285o();
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m8284n(InterfaceC20458A interfaceC20458A) {
        setParentLayoutCoordinates(interfaceC20458A);
        m8283m();
    }

    /* JADX INFO: renamed from: o */
    public final void m8285o() {
        C4298l c4298lM32312getPopupContentSizebOM6tXw;
        C4297k c4297k = this.f19249a0;
        if (c4297k == null || (c4298lM32312getPopupContentSizebOM6tXw = m32312getPopupContentSizebOM6tXw()) == null) {
            return;
        }
        C4297k visibleDisplayBounds = getVisibleDisplayBounds();
        long jM6489d = (((long) visibleDisplayBounds.m6489d()) << 32) | (((long) visibleDisplayBounds.m6487b()) & 4294967295L);
        C19963E c19963e = new C19963E();
        c19963e.f64586a = 0L;
        this.f19252d0.m5563c(this, f19240i0, new d(c19963e, this, c4297k, jM6489d, c4298lM32312getPopupContentSizebOM6tXw.f14589a));
        int[] iArr = new int[2];
        this.f19260y.getLocationOnScreen(iArr);
        WindowManager.LayoutParams layoutParams = this.f19244Q;
        if (this.f19241H) {
            long j10 = c19963e.f64586a;
            layoutParams.x = (int) (j10 >> 32);
            layoutParams.y = (int) (j10 & 4294967295L);
        } else {
            long j11 = c19963e.f64586a;
            layoutParams.x = ((int) (j11 >> 32)) - iArr[0];
            layoutParams.y = ((int) (j11 & 4294967295L)) - iArr[1];
        }
        boolean z10 = this.f19258l.f19279e;
        C5692P c5692p = this.f19242L;
        if (z10) {
            c5692p.getClass();
            setSystemGestureExclusionRects(C10076o.m14392v(new Rect(0, 0, (int) (jM6489d >> 32), (int) (jM6489d & 4294967295L))));
        }
        c5692p.getClass();
        this.f19243M.updateViewLayout(this, layoutParams);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [S1.C] */
    @Override // p808p1.AbstractC21428a, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f19252d0.m5564d();
        if (!this.f19258l.f19277c || Build.VERSION.SDK_INT < 33) {
            return;
        }
        if (this.f19253e0 == null) {
            final InterfaceC21222a<Unit> interfaceC21222a = this.f19257k;
            this.f19253e0 = new OnBackInvokedCallback() { // from class: S1.C
                public final void onBackInvoked() {
                    InterfaceC21222a interfaceC21222a2 = interfaceC21222a;
                    if (interfaceC21222a2 != null) {
                        interfaceC21222a2.invoke();
                    }
                }
            };
        }
        C5680D.m8273a(this, this.f19253e0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C3587t c3587t = this.f19252d0;
        C2756o3 c2756o3 = c3587t.f12071h;
        if (c2756o3 != null) {
            c2756o3.dispose();
        }
        c3587t.m5561a();
        if (Build.VERSION.SDK_INT >= 33) {
            C5680D.m8274b(this, this.f19253e0);
        }
        this.f19253e0 = null;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f19258l.f19278d) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && (motionEvent.getX() < 0.0f || motionEvent.getX() >= getWidth() || motionEvent.getY() < 0.0f || motionEvent.getY() >= getHeight())) {
            InterfaceC21222a<Unit> interfaceC21222a = this.f19257k;
            if (interfaceC21222a != null) {
                interfaceC21222a.invoke();
                return true;
            }
        } else {
            if (motionEvent == null || motionEvent.getAction() != 4) {
                return super.onTouchEvent(motionEvent);
            }
            InterfaceC21222a<Unit> interfaceC21222a2 = this.f19257k;
            if (interfaceC21222a2 != null) {
                interfaceC21222a2.invoke();
            }
        }
        return true;
    }

    public final void setParentLayoutDirection(EnumC4300n enumC4300n) {
        this.f19246U = enumC4300n;
    }

    /* JADX INFO: renamed from: setPopupContentSize-fhxjrPA, reason: not valid java name */
    public final void m32313setPopupContentSizefhxjrPA(C4298l c4298l) {
        this.f19247V.setValue(c4298l);
    }

    public final void setPositionProvider(InterfaceC5694S interfaceC5694S) {
        this.f19245T = interfaceC5694S;
    }

    public final void setTestTag(String str) {
        this.f19259x = str;
    }

    public static /* synthetic */ void getParams$ui$annotations() {
    }

    public AbstractC21428a getSubCompositionView() {
        return this;
    }

    @Override // android.view.View
    public void setLayoutDirection(int i10) {
    }
}
