package S1;

import android.graphics.Outline;
import android.os.Build;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.Window;
import android.view.WindowManager;
import com.apple.android.music.R;
import java.util.UUID;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class J extends p089e.m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p308oi.a<Unit> f18989d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public H f18990e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final View f18991f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final G f18992g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f18993h;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends ViewOutlineProvider {
        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            outline.setRect(0, 0, view.getWidth(), view.getHeight());
            outline.setAlpha(0.0f);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.l<p089e.t, Unit> {
        public b() {
            super(1);
        }

        @Override // p308oi.l
        public final Unit invoke(p089e.t tVar) {
            J j10 = J.this;
            if (j10.f18990e.f18983a) {
                j10.f18989d.invoke();
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f18995a;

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
            f18995a = iArr;
        }
    }

    public J(p308oi.a<Unit> aVar, H h3, View view, O1.n nVar, O1.c cVar, UUID uuid) {
        super(new ContextThemeWrapper(view.getContext(), h3.f18987e ? R.style.DialogWindowTheme : R.style.FloatingDialogWindowTheme), 0);
        this.f18989d = aVar;
        this.f18990e = h3;
        this.f18991f = view;
        float f10 = 8;
        Window window = getWindow();
        if (window == null) {
            throw new IllegalStateException("Dialog has no window");
        }
        window.requestFeature(1);
        window.setBackgroundDrawableResource(android.R.color.transparent);
        p468x2.T.a(window, this.f18990e.f18987e);
        window.setGravity(17);
        if (!this.f18990e.f18987e) {
            window.addFlags(65792);
            WindowManager.LayoutParams attributes = window.getAttributes();
            A.f18968a.a(attributes);
            B b10 = B.f18969a;
            b10.b(attributes, 0);
            b10.c(attributes, 0);
            window.setAttributes(attributes);
        }
        G g10 = new G(getContext(), window);
        setTitle(this.f18990e.f18988f);
        g10.setTag(R.id.compose_view_saveable_id_tag, "Dialog:" + uuid);
        g10.setClipChildren(false);
        g10.setElevation(cVar.A1(f10));
        g10.setOutlineProvider(new a());
        this.f18992g = g10;
        View decorView = window.getDecorView();
        ViewGroup viewGroup = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
        if (viewGroup != null) {
            c(viewGroup);
        }
        setContentView(g10);
        Jc.a.e(g10, Jc.a.b(view));
        D1.v.k(g10, D1.v.d(view));
        W.K.h(g10, W.K.d(view));
        d(this.f18989d, this.f18990e, nVar);
        L0.a.f(this.f57035c, this, new b());
    }

    public static final void c(ViewGroup viewGroup) {
        viewGroup.setClipChildren(false);
        if (viewGroup instanceof G) {
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            ViewGroup viewGroup2 = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
            if (viewGroup2 != null) {
                c(viewGroup2);
            }
        }
    }

    public final void d(p308oi.a<Unit> aVar, H h3, O1.n nVar) {
        int i10;
        this.f18989d = aVar;
        this.f18990e = h3;
        U u9 = h3.f18985c;
        boolean zB = C2116k.b(this.f18991f);
        int i11 = V.f19035a[u9.ordinal()];
        int i12 = 0;
        if (i11 == 1) {
            zB = false;
        } else if (i11 == 2) {
            zB = true;
        } else if (i11 != 3) {
            throw new p020ai.n();
        }
        Window window = getWindow();
        kotlin.jvm.internal.l.d(window);
        window.setFlags(zB ? 8192 : -8193, com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ);
        int i13 = c.f18995a[nVar.ordinal()];
        if (i13 == 1) {
            i10 = 0;
        } else {
            if (i13 != 2) {
                throw new p020ai.n();
            }
            i10 = 1;
        }
        G g10 = this.f18992g;
        g10.setLayoutDirection(i10);
        boolean z10 = g10.f18975H;
        boolean z11 = h3.f18987e;
        boolean z12 = h3.f18986d;
        boolean z13 = (z10 && z12 == g10.f18978x && z11 == g10.f18979y) ? false : true;
        g10.f18978x = z12;
        g10.f18979y = z11;
        if (z13) {
            Window window2 = g10.f18977k;
            WindowManager.LayoutParams attributes = window2.getAttributes();
            int i14 = z12 ? -2 : -1;
            if (i14 != attributes.width || !g10.f18975H) {
                window2.setLayout(i14, -2);
                g10.f18975H = true;
            }
        }
        setCanceledOnTouchOutside(h3.f18984b);
        Window window3 = getWindow();
        if (window3 != null) {
            if (!z11) {
                i12 = Build.VERSION.SDK_INT < 31 ? 16 : 48;
            }
            window3.setSoftInputMode(i12);
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i10, KeyEvent keyEvent) {
        if (!this.f18990e.f18983a || !keyEvent.isTracking() || keyEvent.isCanceled() || i10 != 111) {
            return super.onKeyUp(i10, keyEvent);
        }
        this.f18989d.invoke();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x008b  */
    @Override // android.app.Dialog
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked;
        View childAt;
        int iB;
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        if (!this.f18990e.f18984b) {
            actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
            }
            this.f18993h = false;
            return zOnTouchEvent;
        }
        G g10 = this.f18992g;
        g10.getClass();
        float x10 = motionEvent.getX();
        if (!Float.isInfinite(x10) && !Float.isNaN(x10)) {
            float y10 = motionEvent.getY();
            if (!Float.isInfinite(y10) && !Float.isNaN(y10) && (childAt = g10.getChildAt(0)) != null) {
                int left = childAt.getLeft() + g10.getLeft();
                int width = childAt.getWidth() + left;
                int top = childAt.getTop() + g10.getTop();
                int height = childAt.getHeight() + top;
                int iB2 = p347qi.a.b(motionEvent.getX());
                if (left <= iB2 && iB2 <= width && top <= (iB = p347qi.a.b(motionEvent.getY())) && iB <= height) {
                    actionMasked = motionEvent.getActionMasked();
                    if (actionMasked != 0 || actionMasked == 1 || actionMasked == 3) {
                        this.f18993h = false;
                        return zOnTouchEvent;
                    }
                }
            }
        }
        int actionMasked2 = motionEvent.getActionMasked();
        if (actionMasked2 == 0) {
            this.f18993h = true;
            return true;
        }
        if (actionMasked2 != 1) {
            if (actionMasked2 == 3) {
                this.f18993h = false;
                return zOnTouchEvent;
            }
        } else if (this.f18993h) {
            this.f18989d.invoke();
            this.f18993h = false;
            return true;
        }
        return zOnTouchEvent;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
    }
}
