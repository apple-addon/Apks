package p379S1;

import ai.C8537n;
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
import com.google.android.exoplayer2.C16311C;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p067D1.C0767v;
import p204Jc.C2859a;
import p234L0.C3408a;
import p295O1.EnumC4300n;
import p295O1.InterfaceC4289c;
import p457W.C7296K;
import p609e.AbstractC18209t;
import p609e.DialogC18202m;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p837qi.C22829a;
import p943x2.C24875T;

/* JADX INFO: renamed from: S1.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class DialogC5686J extends DialogC18202m {

    /* JADX INFO: renamed from: d */
    public InterfaceC21222a<Unit> f19233d;

    /* JADX INFO: renamed from: e */
    public C5684H f19234e;

    /* JADX INFO: renamed from: f */
    public final View f19235f;

    /* JADX INFO: renamed from: g */
    public final C5683G f19236g;

    /* JADX INFO: renamed from: h */
    public boolean f19237h;

    /* JADX INFO: renamed from: S1.J$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends ViewOutlineProvider {
        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            outline.setRect(0, 0, view.getWidth(), view.getHeight());
            outline.setAlpha(0.0f);
        }
    }

    /* JADX INFO: renamed from: S1.J$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC19983n implements InterfaceC21233l<AbstractC18209t, Unit> {
        public b() {
            super(1);
        }

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(AbstractC18209t abstractC18209t) {
            DialogC5686J dialogC5686J = DialogC5686J.this;
            if (dialogC5686J.f19234e.f19227a) {
                dialogC5686J.f19233d.invoke();
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: S1.J$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f19239a;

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
            f19239a = iArr;
        }
    }

    public DialogC5686J(InterfaceC21222a<Unit> interfaceC21222a, C5684H c5684h, View view, EnumC4300n enumC4300n, InterfaceC4289c interfaceC4289c, UUID uuid) {
        super(new ContextThemeWrapper(view.getContext(), c5684h.f19231e ? R.style.DialogWindowTheme : R.style.FloatingDialogWindowTheme), 0);
        this.f19233d = interfaceC21222a;
        this.f19234e = c5684h;
        this.f19235f = view;
        float f10 = 8;
        Window window = getWindow();
        if (window == null) {
            throw new IllegalStateException("Dialog has no window");
        }
        window.requestFeature(1);
        window.setBackgroundDrawableResource(android.R.color.transparent);
        C24875T.m30975a(window, this.f19234e.f19231e);
        window.setGravity(17);
        if (!this.f19234e.f19231e) {
            window.addFlags(65792);
            WindowManager.LayoutParams attributes = window.getAttributes();
            C5677A.f19211a.m8269a(attributes);
            C5678B c5678b = C5678B.f19212a;
            c5678b.m8271b(attributes, 0);
            c5678b.m8272c(attributes, 0);
            window.setAttributes(attributes);
        }
        C5683G c5683g = new C5683G(getContext(), window);
        setTitle(this.f19234e.f19232f);
        c5683g.setTag(R.id.compose_view_saveable_id_tag, "Dialog:" + uuid);
        c5683g.setClipChildren(false);
        c5683g.setElevation(interfaceC4289c.mo6312A1(f10));
        c5683g.setOutlineProvider(new a());
        this.f19236g = c5683g;
        View decorView = window.getDecorView();
        ViewGroup viewGroup = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
        if (viewGroup != null) {
            m8278c(viewGroup);
        }
        setContentView(c5683g);
        C2859a.m4707e(c5683g, C2859a.m4704b(view));
        C0767v.m1399k(c5683g, C0767v.m1393d(view));
        C7296K.m9765h(c5683g, C7296K.m9761d(view));
        m8279d(this.f19233d, this.f19234e, enumC4300n);
        C3408a.m5301f(this.f58548c, this, new b());
    }

    /* JADX INFO: renamed from: c */
    public static final void m8278c(ViewGroup viewGroup) {
        viewGroup.setClipChildren(false);
        if (viewGroup instanceof C5683G) {
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            ViewGroup viewGroup2 = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
            if (viewGroup2 != null) {
                m8278c(viewGroup2);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m8279d(InterfaceC21222a<Unit> interfaceC21222a, C5684H c5684h, EnumC4300n enumC4300n) {
        int i10;
        this.f19233d = interfaceC21222a;
        this.f19234e = c5684h;
        EnumC5696U enumC5696U = c5684h.f19229c;
        boolean zM8289b = C5708k.m8289b(this.f19235f);
        int i11 = C5697V.f19280a[enumC5696U.ordinal()];
        int i12 = 0;
        if (i11 == 1) {
            zM8289b = false;
        } else if (i11 == 2) {
            zM8289b = true;
        } else if (i11 != 3) {
            throw new C8537n();
        }
        Window window = getWindow();
        C19981l.m26522d(window);
        window.setFlags(zM8289b ? 8192 : -8193, C16311C.ROLE_FLAG_EASY_TO_READ);
        int i13 = c.f19239a[enumC4300n.ordinal()];
        if (i13 == 1) {
            i10 = 0;
        } else {
            if (i13 != 2) {
                throw new C8537n();
            }
            i10 = 1;
        }
        C5683G c5683g = this.f19236g;
        c5683g.setLayoutDirection(i10);
        boolean z10 = c5683g.f19218H;
        boolean z11 = c5684h.f19231e;
        boolean z12 = c5684h.f19230d;
        boolean z13 = (z10 && z12 == c5683g.f19222x && z11 == c5683g.f19223y) ? false : true;
        c5683g.f19222x = z12;
        c5683g.f19223y = z11;
        if (z13) {
            Window window2 = c5683g.f19220k;
            WindowManager.LayoutParams attributes = window2.getAttributes();
            int i14 = z12 ? -2 : -1;
            if (i14 != attributes.width || !c5683g.f19218H) {
                window2.setLayout(i14, -2);
                c5683g.f19218H = true;
            }
        }
        setCanceledOnTouchOutside(c5684h.f19228b);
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
        if (!this.f19234e.f19227a || !keyEvent.isTracking() || keyEvent.isCanceled() || i10 != 111) {
            return super.onKeyUp(i10, keyEvent);
        }
        this.f19233d.invoke();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x008b  */
    @Override // android.app.Dialog
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked;
        View childAt;
        int iM29134b;
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        if (!this.f19234e.f19228b) {
            actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
            }
            this.f19237h = false;
            return zOnTouchEvent;
        }
        C5683G c5683g = this.f19236g;
        c5683g.getClass();
        float x10 = motionEvent.getX();
        if (!Float.isInfinite(x10) && !Float.isNaN(x10)) {
            float y10 = motionEvent.getY();
            if (!Float.isInfinite(y10) && !Float.isNaN(y10) && (childAt = c5683g.getChildAt(0)) != null) {
                int left = childAt.getLeft() + c5683g.getLeft();
                int width = childAt.getWidth() + left;
                int top = childAt.getTop() + c5683g.getTop();
                int height = childAt.getHeight() + top;
                int iM29134b2 = C22829a.m29134b(motionEvent.getX());
                if (left <= iM29134b2 && iM29134b2 <= width && top <= (iM29134b = C22829a.m29134b(motionEvent.getY())) && iM29134b <= height) {
                    actionMasked = motionEvent.getActionMasked();
                    if (actionMasked != 0 || actionMasked == 1 || actionMasked == 3) {
                        this.f19237h = false;
                        return zOnTouchEvent;
                    }
                }
            }
        }
        int actionMasked2 = motionEvent.getActionMasked();
        if (actionMasked2 == 0) {
            this.f19237h = true;
            return true;
        }
        if (actionMasked2 != 1) {
            if (actionMasked2 == 3) {
                this.f19237h = false;
                return zOnTouchEvent;
            }
        } else if (this.f19237h) {
            this.f19233d.invoke();
            this.f19237h = false;
            return true;
        }
        return zOnTouchEvent;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
    }
}
