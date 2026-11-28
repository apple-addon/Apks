package com.apple.android.music.common.views;

import Nj.C1699g;
import Nj.InterfaceC1721r0;
import S.C2074k;
import Sa.C2151z;
import Sb.N2;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.activity.ViewOnClickListenerC3445k;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.V0;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p042bi.C3140d;
import p338q8.eg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001:\u0004\u0012\u001a\"*B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u000eR.\u0010\u0018\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010 \u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010(\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R$\u00100\u001a\u0004\u0018\u00010)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R$\u00106\u001a\u0002012\u0006\u0010\u0011\u001a\u0002018\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b2\u00103\"\u0004\b4\u00105R$\u0010;\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\f8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b7\u00108\"\u0004\b9\u0010:¨\u0006<"}, d2 = {"Lcom/apple/android/music/common/views/VocalAttenuationControl;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "getSliderValue", "()F", "getRadius", "Landroidx/lifecycle/C;", "value", CarrierLinkQueryParameters.ADAM_ID, "Landroidx/lifecycle/C;", "getLifecycleOwner", "()Landroidx/lifecycle/C;", "setLifecycleOwner", "(Landroidx/lifecycle/C;)V", "lifecycleOwner", "Lcom/apple/android/music/common/views/VocalAttenuationControl$b;", "b", "Lcom/apple/android/music/common/views/VocalAttenuationControl$b;", "getOnStateTransitionListener", "()Lcom/apple/android/music/common/views/VocalAttenuationControl$b;", "setOnStateTransitionListener", "(Lcom/apple/android/music/common/views/VocalAttenuationControl$b;)V", "onStateTransitionListener", "Lcom/apple/android/music/common/views/VocalAttenuationControl$c;", "c", "Lcom/apple/android/music/common/views/VocalAttenuationControl$c;", "getOnTouchStateListener", "()Lcom/apple/android/music/common/views/VocalAttenuationControl$c;", "setOnTouchStateListener", "(Lcom/apple/android/music/common/views/VocalAttenuationControl$c;)V", "onTouchStateListener", "Lcom/apple/android/music/common/views/VocalAttenuationControl$a;", "d", "Lcom/apple/android/music/common/views/VocalAttenuationControl$a;", "getOnSliderChangedListener", "()Lcom/apple/android/music/common/views/VocalAttenuationControl$a;", "setOnSliderChangedListener", "(Lcom/apple/android/music/common/views/VocalAttenuationControl$a;)V", "onSliderChangedListener", "", "x", "Z", "setDraggingExpandCollapseComplete", "(Z)V", "isDraggingExpandCollapseComplete", "H", "F", "setSliderFraction", "(F)V", "sliderFraction", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VocalAttenuationControl extends FrameLayout {

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public static final int f42483T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final int f42484U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public static final int f42485V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final int f42486W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final float f42487a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final float f42488b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final float f42489c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final float f42490d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final float f42491e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final float f42492f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final float f42493g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final float f42494h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final float f42495i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final float f42496j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final float f42497k0;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    public float sliderFraction;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public V0 f42499L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f42500M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public InterfaceC1721r0 f42501Q;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public androidx.lifecycle.C lifecycleOwner;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public b onStateTransitionListener;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public c onTouchStateListener;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public a onSliderChangedListener;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final eg f42506e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final GradientDrawable f42507f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f42508g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f42509h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f42510j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f42511k;
    public boolean l;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    public boolean isDraggingExpandCollapseComplete;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final MutableLiveData<Boolean> f42513y;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface c {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ d[] $VALUES;
        public static final d DRAGGING;
        public static final d OFF;
        public static final d ON;

        static {
            d dVar = new d("OFF", 0);
            OFF = dVar;
            d dVar2 = new d("ON", 1);
            ON = dVar2;
            d dVar3 = new d("DRAGGING", 2);
            DRAGGING = dVar3;
            d[] dVarArr = {dVar, dVar2, dVar3};
            $VALUES = dVarArr;
            $ENTRIES = C4609h0.e(dVarArr);
        }

        public d() {
            throw null;
        }

        public static d valueOf(String str) {
            return (d) Enum.valueOf(d.class, str);
        }

        public static d[] values() {
            return (d[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends GestureDetector.SimpleOnGestureListener implements View.OnTouchListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Pair<Float, Float> f42514a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final GestureDetector f42515b;

        public e() {
            Float fValueOf = Float.valueOf(Float.NaN);
            this.f42514a = new Pair<>(fValueOf, fValueOf);
            GestureDetector gestureDetector = new GestureDetector(VocalAttenuationControl.this.getContext(), this);
            gestureDetector.setIsLongpressEnabled(false);
            this.f42515b = gestureDetector;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public final boolean onDoubleTap(MotionEvent e10) {
            kotlin.jvm.internal.l.g(e10, "e");
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public final boolean onDoubleTapEvent(MotionEvent e10) {
            kotlin.jvm.internal.l.g(e10, "e");
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onDown(MotionEvent e10) {
            kotlin.jvm.internal.l.g(e10, "e");
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onFling(MotionEvent motionEvent, MotionEvent e10, float f10, float f11) {
            kotlin.jvm.internal.l.g(e10, "e2");
            return true;
        }

        /* JADX WARN: Code duplicated, block: B:34:0x00bc  */
        /* JADX WARN: Code duplicated, block: B:36:0x00ce  */
        /* JADX WARN: Code duplicated, block: B:39:0x00e5  */
        /* JADX WARN: Code duplicated, block: B:42:0x00ec  */
        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onScroll(MotionEvent motionEvent, MotionEvent e10, float f10, float f11) {
            float f12;
            float f13;
            kotlin.jvm.internal.l.g(e10, "e2");
            VocalAttenuationControl vocalAttenuationControl = VocalAttenuationControl.this;
            if (vocalAttenuationControl.f42506e.f72273a0.getVisibility() != 0 || !vocalAttenuationControl.f42506e.f72273a0.isActivated()) {
                return true;
            }
            if (!vocalAttenuationControl.l) {
                VocalAttenuationControl.k(vocalAttenuationControl);
                return true;
            }
            if (!vocalAttenuationControl.isDraggingExpandCollapseComplete) {
                return true;
            }
            float y10 = e10.getY() - vocalAttenuationControl.getPaddingTop();
            if (Float.isNaN(this.f42514a.getFirst().floatValue()) && Float.isNaN(this.f42514a.getSecond().floatValue())) {
                this.f42514a = new Pair<>(Float.valueOf(y10), Float.valueOf(vocalAttenuationControl.sliderFraction * VocalAttenuationControl.f42492f0));
            }
            if (Float.isNaN(this.f42514a.getFirst().floatValue())) {
                if (!Float.isNaN(this.f42514a.getFirst().floatValue())) {
                    this.f42514a = new Pair<>(Float.valueOf(Float.NaN), this.f42514a.getSecond());
                }
                if (y10 < 0.0f) {
                    y10 = 0.0f;
                }
                f12 = VocalAttenuationControl.f42492f0;
                if (y10 > f12) {
                    y10 = f12;
                }
                f13 = f12 - y10;
            } else {
                float f14 = vocalAttenuationControl.sliderFraction;
                if ((f14 != VocalAttenuationControl.f42497k0 || y10 <= VocalAttenuationControl.f42492f0) && (f14 != 1.0f || y10 >= 0.0f)) {
                    Pair<Float, Float> pair = this.f42514a;
                    float fFloatValue = pair.component2().floatValue() - (y10 - pair.component1().floatValue());
                    f13 = fFloatValue >= 0.0f ? fFloatValue : 0.0f;
                    float f15 = VocalAttenuationControl.f42492f0;
                    if (f13 > f15) {
                        f13 = f15;
                    }
                } else {
                    if (!Float.isNaN(this.f42514a.getFirst().floatValue())) {
                        this.f42514a = new Pair<>(Float.valueOf(Float.NaN), this.f42514a.getSecond());
                    }
                    if (y10 < 0.0f) {
                        y10 = 0.0f;
                    }
                    f12 = VocalAttenuationControl.f42492f0;
                    if (y10 > f12) {
                        y10 = f12;
                    }
                    f13 = f12 - y10;
                }
            }
            float f16 = f13 / VocalAttenuationControl.f42492f0;
            float f17 = VocalAttenuationControl.f42497k0;
            if (f16 < f17) {
                f16 = f17;
            }
            vocalAttenuationControl.setSliderFraction(f16);
            float f18 = vocalAttenuationControl.sliderFraction;
            V0 v9 = vocalAttenuationControl.f42499L;
            if (v9 == null) {
                return true;
            }
            v9.invoke(Float.valueOf(f18));
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final void onShowPress(MotionEvent e10) {
            kotlin.jvm.internal.l.g(e10, "e");
            int i10 = VocalAttenuationControl.f42483T;
            VocalAttenuationControl vocalAttenuationControl = VocalAttenuationControl.this;
            if (vocalAttenuationControl.l) {
                return;
            }
            eg egVar = vocalAttenuationControl.f42506e;
            if (egVar.f72273a0.getVisibility() == 0 && egVar.f72273a0.isActivated()) {
                VocalAttenuationControl.k(vocalAttenuationControl);
            }
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onSingleTapUp(MotionEvent e10) {
            kotlin.jvm.internal.l.g(e10, "e");
            int i10 = VocalAttenuationControl.f42483T;
            VocalAttenuationControl vocalAttenuationControl = VocalAttenuationControl.this;
            if (!vocalAttenuationControl.isDraggingExpandCollapseComplete) {
                return true;
            }
            vocalAttenuationControl.performClick();
            return true;
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View v9, MotionEvent event) {
            int i10 = 3;
            kotlin.jvm.internal.l.g(v9, "v");
            kotlin.jvm.internal.l.g(event, "event");
            VocalAttenuationControl vocalAttenuationControl = VocalAttenuationControl.this;
            boolean zIsActivated = vocalAttenuationControl.f42506e.f72273a0.isActivated();
            eg egVar = vocalAttenuationControl.f42506e;
            if ((!zIsActivated || egVar.f72273a0.getVisibility() != 0) && (!egVar.f72272Z.isActivated() || egVar.f72272Z.getVisibility() != 0)) {
                return true;
            }
            if (egVar.f72273a0.getVisibility() == 0 && egVar.f72273a0.isActivated()) {
                if (vocalAttenuationControl.l && (event.getActionMasked() == 1 || event.getActionMasked() == 3)) {
                    int i11 = VocalAttenuationControl.f42483T;
                    if (vocalAttenuationControl.sliderFraction < 1.0f) {
                        androidx.lifecycle.C c10 = vocalAttenuationControl.lifecycleOwner;
                        if (c10 != null) {
                            C1699g.c(E.a.g(c10), null, null, new H0(vocalAttenuationControl, null), 3).G(new E8.a(vocalAttenuationControl, i10));
                        }
                        if (vocalAttenuationControl.f42500M) {
                            vocalAttenuationControl.f42501Q = vocalAttenuationControl.p();
                        }
                    } else {
                        Float fValueOf = Float.valueOf(this.f42514a.getSecond().floatValue() / VocalAttenuationControl.f42492f0);
                        androidx.lifecycle.C c11 = vocalAttenuationControl.lifecycleOwner;
                        if (c11 != null) {
                            C1699g.c(E.a.g(c11), null, null, new M0(vocalAttenuationControl, null), 3).G(new K.I(vocalAttenuationControl, 4, fValueOf));
                        }
                    }
                    this.f42514a = new Pair<>(Float.valueOf(Float.NaN), Float.valueOf(Float.NaN));
                } else {
                    InterfaceC1721r0 interfaceC1721r0 = vocalAttenuationControl.f42501Q;
                    if (interfaceC1721r0 != null) {
                        J3.I.a(interfaceC1721r0, "vocalOn touch: User touch activity detected again; cancel the previous auto-off task");
                    }
                    vocalAttenuationControl.f42501Q = null;
                }
            }
            return this.f42515b.onTouchEvent(event);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements View.OnLayoutChangeListener {
        public f() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            view.removeOnLayoutChangeListener(this);
            int width = view.getWidth();
            VocalAttenuationControl vocalAttenuationControl = VocalAttenuationControl.this;
            vocalAttenuationControl.f42508g = width;
            vocalAttenuationControl.f42509h = view.getHeight();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g implements View.OnLayoutChangeListener {
        public g() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            view.removeOnLayoutChangeListener(this);
            int width = view.getWidth();
            VocalAttenuationControl vocalAttenuationControl = VocalAttenuationControl.this;
            vocalAttenuationControl.f42508g = width;
            vocalAttenuationControl.f42509h = view.getHeight();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h implements View.OnLayoutChangeListener {
        public h() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            view.removeOnLayoutChangeListener(this);
            int width = view.getWidth();
            VocalAttenuationControl vocalAttenuationControl = VocalAttenuationControl.this;
            vocalAttenuationControl.f42508g = width;
            vocalAttenuationControl.f42509h = view.getHeight();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.views.VocalAttenuationControl$startAutoOffTimer$1", f = "VocalAttenuationControl.kt", l = {1254}, m = "invokeSuspend")
    public static final class i extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42520a;

        public i() {
            throw null;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new i(2, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((i) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f42520a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                this.f42520a = 1;
                if (Nj.S.b(480000L, this) == aVar) {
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
    @p150gi.e(c = "com.apple.android.music.common.views.VocalAttenuationControl$turnOff$1", f = "VocalAttenuationControl.kt", l = {BR.totalTimeFormatted, BR.warningMessage}, m = "invokeSuspend")
    public static final class j extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42521a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f42522b;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.common.views.VocalAttenuationControl$turnOff$1$3", f = "VocalAttenuationControl.kt", l = {473}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f42524a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ VocalAttenuationControl f42525b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(VocalAttenuationControl vocalAttenuationControl, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f42525b = vocalAttenuationControl;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f42525b, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
                return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f42524a;
                if (i10 == 0) {
                    p020ai.r.b(obj);
                    this.f42524a = 1;
                    if (Nj.S.b(100L, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p020ai.r.b(obj);
                }
                AnimatorSet animatorSet = new AnimatorSet();
                final VocalAttenuationControl vocalAttenuationControl = this.f42525b;
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(vocalAttenuationControl.f42506e.f72271Y.getHeight(), vocalAttenuationControl.f42509h);
                valueAnimatorOfInt.setDuration(750L);
                valueAnimatorOfInt.setInterpolator(new PathInterpolator(1.0f, 0.0f, 0.35f, 1.0f));
                valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.apple.android.music.common.views.x0
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator animator) {
                        int i11 = VocalAttenuationControl.f42483T;
                        kotlin.jvm.internal.l.g(animator, "animator");
                        ConstraintLayout imageContainer = vocalAttenuationControl.f42506e.f72271Y;
                        kotlin.jvm.internal.l.f(imageContainer, "imageContainer");
                        ViewGroup.LayoutParams layoutParams = imageContainer.getLayoutParams();
                        if (layoutParams == null) {
                            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                        }
                        Object animatedValue = animator.getAnimatedValue();
                        kotlin.jvm.internal.l.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                        layoutParams.height = ((Integer) animatedValue).intValue();
                        imageContainer.setLayoutParams(layoutParams);
                    }
                });
                animatorSet.playTogether(p042bi.o.t(valueAnimatorOfInt, VocalAttenuationControl.h(vocalAttenuationControl, VocalAttenuationControl.f42487a0)));
                animatorSet.start();
                return Unit.f62964a;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.common.views.VocalAttenuationControl$turnOff$1$5", f = "VocalAttenuationControl.kt", l = {490, 509}, m = "invokeSuspend")
        public static final class b extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f42526a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ VocalAttenuationControl f42527b;

            /* JADX INFO: compiled from: MusicApp */
            public static final class a extends AnimatorListenerAdapter {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ VocalAttenuationControl f42528a;

                public a(VocalAttenuationControl vocalAttenuationControl) {
                    this.f42528a = vocalAttenuationControl;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    kotlin.jvm.internal.l.g(animation, "animation");
                    this.f42528a.f42506e.f72273a0.setVisibility(4);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    kotlin.jvm.internal.l.g(animation, "animation");
                    this.f42528a.f42506e.f72272Z.setVisibility(0);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(VocalAttenuationControl vocalAttenuationControl, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f42527b = vocalAttenuationControl;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f42527b, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
                return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x004c, code lost:
            
                if (com.apple.android.music.common.views.G.b(r4, true, r6) == r0) goto L15;
             */
            @Override // p150gi.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                /*
                    r6 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r6.f42526a
                    r2 = 1
                    r3 = 2
                    if (r1 == 0) goto L1c
                    if (r1 == r2) goto L18
                    if (r1 != r3) goto L10
                    p020ai.r.b(r7)
                    goto L4f
                L10:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L18:
                    p020ai.r.b(r7)
                    goto L2a
                L1c:
                    p020ai.r.b(r7)
                    r6.f42526a = r2
                    r4 = 700(0x2bc, double:3.46E-321)
                    java.lang.Object r7 = Nj.S.b(r4, r6)
                    if (r7 != r0) goto L2a
                    goto L4e
                L2a:
                    r7 = 0
                    com.apple.android.music.common.views.VocalAttenuationControl r1 = r6.f42527b
                    java.util.List r7 = com.apple.android.music.common.views.VocalAttenuationControl.g(r1, r7)
                    android.animation.AnimatorSet r4 = new android.animation.AnimatorSet
                    r4.<init>()
                    java.util.Collection r7 = (java.util.Collection) r7
                    r4.playTogether(r7)
                    com.apple.android.music.common.views.VocalAttenuationControl$j$b$a r7 = new com.apple.android.music.common.views.VocalAttenuationControl$j$b$a
                    r7.<init>(r1)
                    r4.addListener(r7)
                    r4.start()
                    r6.f42526a = r3
                    java.lang.Object r6 = com.apple.android.music.common.views.G.b(r4, r2, r6)
                    if (r6 != r0) goto L4f
                L4e:
                    return r0
                L4f:
                    kotlin.Unit r6 = kotlin.Unit.f62964a
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.common.views.VocalAttenuationControl.j.b.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        public j(Continuation<? super j> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            j jVar = VocalAttenuationControl.this.new j(continuation);
            jVar.f42522b = obj;
            return jVar;
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((j) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            Nj.G g10;
            Nj.G g11;
            int i10 = 1;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i11 = this.f42521a;
            final VocalAttenuationControl vocalAttenuationControl = VocalAttenuationControl.this;
            if (i11 == 0) {
                p020ai.r.b(obj);
                g10 = (Nj.G) this.f42522b;
                MaskingView vocalOn = vocalAttenuationControl.f42506e.f72273a0;
                kotlin.jvm.internal.l.f(vocalOn, "vocalOn");
                ArrayList arrayListJ = VocalAttenuationControl.j(vocalAttenuationControl, 1.0f, 0.95f, vocalOn, 1.0f, 1.0f);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(arrayListJ);
                animatorSet.start();
                this.f42522b = g10;
                this.f42521a = 1;
                if (G.b(animatorSet, true, this) != aVar) {
                }
                return aVar;
            }
            if (i11 == 1) {
                Nj.G g12 = (Nj.G) this.f42522b;
                p020ai.r.b(obj);
                g10 = g12;
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g11 = (Nj.G) this.f42522b;
                p020ai.r.b(obj);
            }
            int i12 = VocalAttenuationControl.f42483T;
            final float dimension = vocalAttenuationControl.getContext().getResources().getDimension(R.dimen.lyrics_vocal_attenuation_height_on);
            Q2.c cVar = new Q2.c(vocalAttenuationControl.sliderFraction * dimension);
            Q2.e eVar = new Q2.e(dimension);
            eVar.a(1.0f);
            eVar.b(250.0f);
            Q2.d dVar = new Q2.d(cVar);
            dVar.f15628a = 0.0f;
            dVar.f15635h = 0.0f;
            dVar.f15634g = dimension;
            dVar.f15643s = eVar;
            dVar.b(new Q2.b.j() { // from class: com.apple.android.music.common.views.A0
                @Override // Q2.b.j
                public final void a(Q2.b bVar, float f10, float f11) {
                    VocalAttenuationControl.b(vocalAttenuationControl, dimension, f10);
                }
            });
            new N7.b(dVar, null).start();
            C1699g.c(g11, null, null, new a(vocalAttenuationControl, null), 3).G(new Pb.c(i10));
            C1699g.c(g11, null, null, new b(vocalAttenuationControl, null), 3).G(new C2151z(i10));
            return Unit.f62964a;
            MaskingView vocalOn2 = vocalAttenuationControl.f42506e.f72273a0;
            kotlin.jvm.internal.l.f(vocalOn2, "vocalOn");
            ArrayList arrayListJ2 = VocalAttenuationControl.j(vocalAttenuationControl, 0.95f, 1.0f, vocalOn2, 1.0f, 1.0f);
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.playTogether(arrayListJ2);
            animatorSet2.start();
            this.f42522b = g10;
            this.f42521a = 2;
            if (G.b(animatorSet2, true, this) != aVar) {
                g11 = g10;
                int i13 = VocalAttenuationControl.f42483T;
                final float dimension2 = vocalAttenuationControl.getContext().getResources().getDimension(R.dimen.lyrics_vocal_attenuation_height_on);
                Q2.c cVar2 = new Q2.c(vocalAttenuationControl.sliderFraction * dimension2);
                Q2.e eVar2 = new Q2.e(dimension2);
                eVar2.a(1.0f);
                eVar2.b(250.0f);
                Q2.d dVar2 = new Q2.d(cVar2);
                dVar2.f15628a = 0.0f;
                dVar2.f15635h = 0.0f;
                dVar2.f15634g = dimension2;
                dVar2.f15643s = eVar2;
                dVar2.b(new Q2.b.j() { // from class: com.apple.android.music.common.views.A0
                    @Override // Q2.b.j
                    public final void a(Q2.b bVar, float f10, float f11) {
                        VocalAttenuationControl.b(vocalAttenuationControl, dimension2, f10);
                    }
                });
                new N7.b(dVar2, null).start();
                C1699g.c(g11, null, null, new a(vocalAttenuationControl, null), 3).G(new Pb.c(i10));
                C1699g.c(g11, null, null, new b(vocalAttenuationControl, null), 3).G(new C2151z(i10));
                return Unit.f62964a;
            }
            return aVar;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.views.VocalAttenuationControl$turnOn$1", f = "VocalAttenuationControl.kt", l = {345}, m = "invokeSuspend")
    public static final class k extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42529a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f42530b;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends AnimatorListenerAdapter {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ VocalAttenuationControl f42532a;

            public a(VocalAttenuationControl vocalAttenuationControl) {
                this.f42532a = vocalAttenuationControl;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                kotlin.jvm.internal.l.g(animation, "animation");
                this.f42532a.f42506e.f72272Z.setVisibility(4);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                kotlin.jvm.internal.l.g(animation, "animation");
                this.f42532a.f42506e.f72273a0.setVisibility(0);
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.common.views.VocalAttenuationControl$turnOn$1$3", f = "VocalAttenuationControl.kt", l = {BR.shareCount}, m = "invokeSuspend")
        public static final class b extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f42533a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ VocalAttenuationControl f42534b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(VocalAttenuationControl vocalAttenuationControl, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f42534b = vocalAttenuationControl;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f42534b, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
                return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f42533a;
                if (i10 == 0) {
                    p020ai.r.b(obj);
                    this.f42533a = 1;
                    if (Nj.S.b(200L, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p020ai.r.b(obj);
                }
                AnimatorSet animatorSet = new AnimatorSet();
                final VocalAttenuationControl vocalAttenuationControl = this.f42534b;
                Q2.c cVar = new Q2.c(vocalAttenuationControl.f42509h);
                Q2.e eVar = new Q2.e(vocalAttenuationControl.getContext().getResources().getDimension(R.dimen.lyrics_vocal_attenuation_height_on));
                eVar.a(0.86f);
                eVar.b(350.0f);
                Q2.d dVar = new Q2.d(cVar);
                dVar.f15628a = 0.0f;
                dVar.f15635h = 0.0f;
                dVar.f15643s = eVar;
                dVar.b(new Q2.b.j() { // from class: com.apple.android.music.common.views.y0
                    @Override // Q2.b.j
                    public final void a(Q2.b bVar, float f10, float f11) {
                        ConstraintLayout imageContainer = vocalAttenuationControl.f42506e.f72271Y;
                        kotlin.jvm.internal.l.f(imageContainer, "imageContainer");
                        ViewGroup.LayoutParams layoutParams = imageContainer.getLayoutParams();
                        if (layoutParams == null) {
                            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                        }
                        layoutParams.height = p347qi.a.b(f10);
                        imageContainer.setLayoutParams(layoutParams);
                    }
                });
                animatorSet.playTogether(p042bi.o.t(new N7.b(dVar, null), VocalAttenuationControl.h(vocalAttenuationControl, VocalAttenuationControl.f42488b0)));
                animatorSet.start();
                return Unit.f62964a;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.common.views.VocalAttenuationControl$turnOn$1$5", f = "VocalAttenuationControl.kt", l = {394, BR.showcaseTimeCaption, 402}, m = "invokeSuspend")
        public static final class c extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public Object f42535a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f42536b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ VocalAttenuationControl f42537c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(VocalAttenuationControl vocalAttenuationControl, Continuation<? super c> continuation) {
                super(2, continuation);
                this.f42537c = vocalAttenuationControl;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new c(this.f42537c, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
                return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:19:0x0094, code lost:
            
                if (com.apple.android.music.common.views.G.b(r10, true, r9) == r2) goto L20;
             */
            @Override // p150gi.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                /*
                    r9 = this;
                    r0 = 2
                    r1 = 1
                    fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
                    int r3 = r9.f42536b
                    r4 = 3
                    if (r3 == 0) goto L2c
                    if (r3 == r1) goto L28
                    if (r3 == r0) goto L20
                    if (r3 != r4) goto L18
                    java.lang.Object r9 = r9.f42535a
                    android.animation.Animator r9 = (android.animation.Animator) r9
                    p020ai.r.b(r10)
                    goto L97
                L18:
                    java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                    java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                    r9.<init>(r10)
                    throw r9
                L20:
                    java.lang.Object r3 = r9.f42535a
                    com.apple.android.music.common.views.VocalAttenuationControl r3 = (com.apple.android.music.common.views.VocalAttenuationControl) r3
                    p020ai.r.b(r10)
                    goto L5a
                L28:
                    p020ai.r.b(r10)
                    goto L3a
                L2c:
                    p020ai.r.b(r10)
                    r9.f42536b = r1
                    r5 = 350(0x15e, double:1.73E-321)
                    java.lang.Object r10 = Nj.S.b(r5, r9)
                    if (r10 != r2) goto L3a
                    goto L96
                L3a:
                    ja.u0 r10 = p202ja.C5143u0.f60961a
                    com.apple.android.music.common.views.VocalAttenuationControl r3 = r9.f42537c
                    r9.f42535a = r3
                    r9.f42536b = r0
                    r10.getClass()
                    ja.E0 r10 = p202ja.C5143u0.j()
                    java.lang.Float r5 = new java.lang.Float
                    r6 = 1036831949(0x3dcccccd, float:0.1)
                    r5.<init>(r6)
                    O2.e$a<java.lang.Float> r6 = p202ja.C5143u0.f60978s
                    java.lang.Object r10 = r10.e(r6, r5, r9)
                    if (r10 != r2) goto L5a
                    goto L96
                L5a:
                    java.lang.Number r10 = (java.lang.Number) r10
                    float r10 = r10.floatValue()
                    float r5 = r3.sliderFraction
                    float[] r0 = new float[r0]
                    r6 = 0
                    r0[r6] = r5
                    r0[r1] = r10
                    android.animation.ValueAnimator r10 = android.animation.ValueAnimator.ofFloat(r0)
                    r5 = 850(0x352, double:4.2E-321)
                    r10.setDuration(r5)
                    android.view.animation.PathInterpolator r0 = new android.view.animation.PathInterpolator
                    r5 = 1061158912(0x3f400000, float:0.75)
                    r6 = 0
                    r7 = 1048576000(0x3e800000, float:0.25)
                    r8 = 1065353216(0x3f800000, float:1.0)
                    r0.<init>(r5, r6, r7, r8)
                    r10.setInterpolator(r0)
                    com.apple.android.music.common.views.z0 r0 = new com.apple.android.music.common.views.z0
                    r0.<init>()
                    r10.addUpdateListener(r0)
                    r10.start()
                    r9.f42535a = r10
                    r9.f42536b = r4
                    java.lang.Object r9 = com.apple.android.music.common.views.G.b(r10, r1, r9)
                    if (r9 != r2) goto L97
                L96:
                    return r2
                L97:
                    kotlin.Unit r9 = kotlin.Unit.f62964a
                    return r9
                */
                throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.common.views.VocalAttenuationControl.k.c.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        public k(Continuation<? super k> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            k kVar = VocalAttenuationControl.this.new k(continuation);
            kVar.f42530b = obj;
            return kVar;
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((k) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            Nj.G g10;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f42529a;
            VocalAttenuationControl vocalAttenuationControl = VocalAttenuationControl.this;
            if (i10 == 0) {
                p020ai.r.b(obj);
                Nj.G g11 = (Nj.G) this.f42530b;
                ImageView vocalOff = vocalAttenuationControl.f42506e.f72272Z;
                kotlin.jvm.internal.l.f(vocalOff, "vocalOff");
                ArrayList arrayListJ = VocalAttenuationControl.j(vocalAttenuationControl, 1.0f, 0.95f, vocalOff, 1.0f, 0.9f);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(arrayListJ);
                animatorSet.start();
                this.f42530b = g11;
                this.f42529a = 1;
                if (G.b(animatorSet, true, this) == aVar) {
                    return aVar;
                }
                g10 = g11;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g10 = (Nj.G) this.f42530b;
                p020ai.r.b(obj);
            }
            ImageView vocalOff2 = vocalAttenuationControl.f42506e.f72272Z;
            kotlin.jvm.internal.l.f(vocalOff2, "vocalOff");
            ArrayList arrayListJ2 = VocalAttenuationControl.j(vocalAttenuationControl, 0.95f, 1.0f, vocalOff2, 0.9f, 1.0f);
            MaskingView vocalOn = vocalAttenuationControl.f42506e.f72273a0;
            kotlin.jvm.internal.l.f(vocalOn, "vocalOn");
            arrayListJ2.addAll(VocalAttenuationControl.j(vocalAttenuationControl, 1.0f, 1.0f, vocalOn, 0.9f, 1.0f));
            arrayListJ2.addAll(VocalAttenuationControl.g(vocalAttenuationControl, true));
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.playTogether(arrayListJ2);
            animatorSet2.addListener(new a(vocalAttenuationControl));
            animatorSet2.start();
            C1699g.c(g10, null, null, new b(vocalAttenuationControl, null), 3).G(new N0(0));
            C1699g.c(g10, null, null, new c(vocalAttenuationControl, null), 3).G(new C2074k(2));
            return Unit.f62964a;
        }
    }

    static {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        f42483T = AppleMusicApplication.a.a().getColor(R.color.player_vibrant_secondary);
        f42484U = AppleMusicApplication.a.a().getColor(R.color.player_vibrant_tertiary);
        f42485V = AppleMusicApplication.a.a().getResources().getDimensionPixelSize(R.dimen.lyrics_vocal_attenuation_height_on) / 2;
        f42486W = AppleMusicApplication.a.a().getResources().getDimensionPixelSize(R.dimen.lyrics_vocal_attenuation_height_dragging) / 2;
        f42487a0 = AppleMusicApplication.a.a().getResources().getDimension(R.dimen.lyrics_vocal_attenuation_platter_corner_radius);
        f42488b0 = AppleMusicApplication.a.a().getResources().getDimension(R.dimen.lyrics_vocal_attenuation_platter_corner_radius_on);
        f42489c0 = AppleMusicApplication.a.a().getResources().getDimension(R.dimen.lyrics_vocal_attenuation_platter_corner_radius_dragging);
        f42490d0 = AppleMusicApplication.a.a().getResources().getDimension(R.dimen.lyrics_vocal_attenuation_stretch_additional_radius);
        f42491e0 = AppleMusicApplication.a.a().getResources().getDimension(R.dimen.lyrics_vocal_attenuation_drawable_size_dragging);
        float dimension = AppleMusicApplication.a.a().getResources().getDimension(R.dimen.lyrics_vocal_attenuation_height_dragging);
        f42492f0 = dimension;
        f42493g0 = AppleMusicApplication.a.a().getResources().getDimension(R.dimen.lyrics_vocal_attenuation_width_dragging);
        f42494h0 = AppleMusicApplication.a.a().getResources().getDimension(R.dimen.lyrics_vocal_attenuation_past_bounds_drag_max);
        f42495i0 = AppleMusicApplication.a.a().getResources().getDimension(R.dimen.lyrics_vocal_attenuation_stretch_additional_height);
        f42496j0 = AppleMusicApplication.a.a().getResources().getDimension(R.dimen.lyrics_vocal_attenuation_stretch_additional_width);
        f42497k0 = AppleMusicApplication.a.a().getResources().getDimension(R.dimen.lyrics_vocal_attenuation_drag_value_min) / dimension;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VocalAttenuationControl(Context context) {
        super(context);
        kotlin.jvm.internal.l.g(context, "context");
        this.f42508g = -2;
        this.f42509h = -2;
        this.isDraggingExpandCollapseComplete = true;
        this.f42513y = new MutableLiveData<>();
        this.sliderFraction = 1.0f;
        float f10 = 1;
        this.f42510j = (f42495i0 / ((f42492f0 + getPaddingTop()) + getPaddingBottom())) + f10;
        this.f42511k = (f42496j0 / ((f42493g0 + getPaddingLeft()) + getPaddingRight())) + f10;
        eg egVar = (eg) androidx.databinding.g.d(LayoutInflater.from(getContext()), R.layout.view_vocal_attenuation, this, true, androidx.databinding.g.f30585b);
        this.f42506e = egVar;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.mutate();
        gradientDrawable.setGradientType(0);
        gradientDrawable.setOrientation(GradientDrawable.Orientation.BOTTOM_TOP);
        gradientDrawable.setColors(n(false));
        egVar.f72273a0.setBackground(gradientDrawable);
        this.f42507f = gradientDrawable;
        o();
        ConstraintLayout imageContainer = egVar.f72271Y;
        kotlin.jvm.internal.l.f(imageContainer, "imageContainer");
        if (!imageContainer.isLaidOut() || imageContainer.isLayoutRequested()) {
            imageContainer.addOnLayoutChangeListener(new f());
        } else {
            this.f42508g = imageContainer.getWidth();
            this.f42509h = imageContainer.getHeight();
        }
        setContentDescription(getResources().getString(R.string.ax_va_control_off));
    }

    public static Unit a(VocalAttenuationControl vocalAttenuationControl, Throwable th2) {
        Objects.toString(th2);
        vocalAttenuationControl.setDraggingExpandCollapseComplete(true);
        b bVar = vocalAttenuationControl.onStateTransitionListener;
        if (bVar != null) {
            ((com.apple.android.music.player.fragment.V) bVar).a(d.DRAGGING);
        }
        return Unit.f62964a;
    }

    public static void b(VocalAttenuationControl vocalAttenuationControl, float f10, float f11) {
        vocalAttenuationControl.setSliderFraction(f11 / f10);
    }

    public static Unit c(VocalAttenuationControl vocalAttenuationControl, Throwable th2) {
        Objects.toString(th2);
        vocalAttenuationControl.setDraggingExpandCollapseComplete(true);
        eg egVar = vocalAttenuationControl.f42506e;
        egVar.f72273a0.setActivated(true);
        egVar.f72272Z.setActivated(true);
        b bVar = vocalAttenuationControl.onStateTransitionListener;
        if (bVar != null) {
            ((com.apple.android.music.player.fragment.V) bVar).a(d.ON);
        }
        return Unit.f62964a;
    }

    public static Unit d(VocalAttenuationControl vocalAttenuationControl, Float f10, Throwable th2) {
        Objects.toString(th2);
        vocalAttenuationControl.setDraggingExpandCollapseComplete(true);
        eg egVar = vocalAttenuationControl.f42506e;
        egVar.f72273a0.setActivated(true);
        egVar.f72272Z.setActivated(true);
        b bVar = vocalAttenuationControl.onStateTransitionListener;
        if (bVar != null) {
            ((com.apple.android.music.player.fragment.V) bVar).a(d.OFF);
        }
        V0 v9 = vocalAttenuationControl.f42499L;
        if (v9 != null) {
            v9.invoke(f10);
        }
        return Unit.f62964a;
    }

    public static void e(VocalAttenuationControl vocalAttenuationControl, ValueAnimator animator) {
        kotlin.jvm.internal.l.g(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        kotlin.jvm.internal.l.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        vocalAttenuationControl.setSliderFraction(((Float) animatedValue).floatValue());
    }

    public static final ArrayList f(final VocalAttenuationControl vocalAttenuationControl, float f10, float f11) {
        eg egVar = vocalAttenuationControl.f42506e;
        Q2.c cVar = new Q2.c(egVar.f72271Y.getHeight());
        Q2.e eVar = new Q2.e(f10);
        eVar.a(0.6f);
        eVar.b(450.0f);
        Q2.d dVar = new Q2.d(cVar);
        dVar.f15628a = 0.0f;
        dVar.f15635h = 0.0f;
        dVar.f15643s = eVar;
        dVar.b(new Q2.b.j() { // from class: com.apple.android.music.common.views.B0
            @Override // Q2.b.j
            public final void a(Q2.b bVar, float f12, float f13) {
                ConstraintLayout imageContainer = this.f42203a.f42506e.f72271Y;
                kotlin.jvm.internal.l.f(imageContainer, "imageContainer");
                ViewGroup.LayoutParams layoutParams = imageContainer.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
                layoutParams.height = p347qi.a.b(f12);
                imageContainer.setLayoutParams(layoutParams);
            }
        });
        N7.b bVar = new N7.b(dVar, null);
        Q2.c cVar2 = new Q2.c(egVar.f72271Y.getWidth());
        Q2.e eVar2 = new Q2.e(vocalAttenuationControl.f42508g);
        eVar2.a(0.6f);
        eVar2.b(450.0f);
        Q2.d dVar2 = new Q2.d(cVar2);
        dVar2.f15628a = 0.0f;
        dVar2.f15635h = 0.0f;
        dVar2.f15643s = eVar2;
        dVar2.b(new Q2.b.j() { // from class: com.apple.android.music.common.views.C0
            @Override // Q2.b.j
            public final void a(Q2.b bVar2, float f12, float f13) {
                ConstraintLayout imageContainer = this.f42206a.f42506e.f72271Y;
                kotlin.jvm.internal.l.f(imageContainer, "imageContainer");
                ViewGroup.LayoutParams layoutParams = imageContainer.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
                layoutParams.width = p347qi.a.b(f12);
                imageContainer.setLayoutParams(layoutParams);
            }
        });
        N7.b bVar2 = new N7.b(dVar2, null);
        Q2.c cVar3 = new Q2.c(egVar.f72270X.getRadius());
        Q2.e eVar3 = new Q2.e(f11);
        eVar3.a(0.6f);
        eVar3.b(450.0f);
        Q2.d dVar3 = new Q2.d(cVar3);
        dVar3.f15628a = 0.0f;
        dVar3.f15635h = 0.0f;
        dVar3.f15643s = eVar3;
        dVar3.b(new Q2.b.j() { // from class: com.apple.android.music.common.views.D0
            @Override // Q2.b.j
            public final void a(Q2.b bVar3, float f12, float f13) {
                this.f42255a.f42506e.f72270X.setRadius(f12);
            }
        });
        N7.b bVar3 = new N7.b(dVar3, null);
        MaskingView maskingView = egVar.f72273a0;
        Integer maskHeight = maskingView.getMaskHeight();
        Q2.c cVar4 = new Q2.c(maskHeight != null ? maskHeight.intValue() : 0);
        Drawable drawableMask = maskingView.getDrawableMask();
        Q2.e eVar4 = new Q2.e(drawableMask != null ? drawableMask.getIntrinsicHeight() : 0.0f);
        eVar4.a(0.6f);
        eVar4.b(450.0f);
        Q2.d dVar4 = new Q2.d(cVar4);
        dVar4.f15628a = 0.0f;
        dVar4.f15635h = 0.0f;
        dVar4.f15643s = eVar4;
        dVar4.b(new Q2.b.j() { // from class: com.apple.android.music.common.views.E0
            @Override // Q2.b.j
            public final void a(Q2.b bVar4, float f12, float f13) {
                MaskingView maskingView2 = this.f42278a.f42506e.f72273a0;
                maskingView2.setMaskWidth(Integer.valueOf(p347qi.a.b(f12)));
                maskingView2.setMaskHeight(Integer.valueOf(p347qi.a.b(f12)));
            }
        });
        N7.b bVar4 = new N7.b(dVar4, null);
        Q2.c cVar5 = new Q2.c(0.0f);
        Q2.e eVar5 = new Q2.e(1.0f);
        eVar5.a(1.0f);
        eVar5.b(750.0f);
        Q2.d dVar5 = new Q2.d(cVar5);
        dVar5.f15637j = 0.00390625f;
        dVar5.f15628a = 0.0f;
        dVar5.f15635h = 0.0f;
        dVar5.f15634g = 1.0f;
        dVar5.f15643s = eVar5;
        dVar5.b(new I0(vocalAttenuationControl));
        return p042bi.o.v(bVar2, bVar, bVar3, bVar4, new N7.b(dVar5, null));
    }

    public static final List g(VocalAttenuationControl vocalAttenuationControl, boolean z10) {
        vocalAttenuationControl.getClass();
        Q2.c cVar = new Q2.c(0.0f);
        Q2.e eVar = new Q2.e(1.0f);
        eVar.a(1.0f);
        eVar.b(750.0f);
        Q2.d dVar = new Q2.d(cVar);
        dVar.f15637j = 0.00390625f;
        dVar.f15628a = 0.0f;
        dVar.f15635h = 0.0f;
        dVar.f15634g = 1.0f;
        dVar.f15643s = eVar;
        dVar.b(new J0(vocalAttenuationControl, z10));
        N7.b bVar = new N7.b(dVar, null);
        float f10 = z10 ? 1.0f : 0.0f;
        Q2.e eVar2 = new Q2.e(z10 ? 0.0f : 1.0f);
        eVar2.a(1.0f);
        eVar2.b(750.0f);
        eg egVar = vocalAttenuationControl.f42506e;
        ImageView imageView = egVar.f72272Z;
        Q2.b.a aVar = Q2.b.f15627r;
        Q2.d dVar2 = new Q2.d(aVar, imageView);
        dVar2.f15635h = 0.0f;
        dVar2.f15634g = 1.0f;
        dVar2.f15643s = eVar2;
        dVar2.f15629b = f10;
        dVar2.f15630c = true;
        N7.b bVar2 = new N7.b(dVar2, null);
        float f11 = z10 ? 0.0f : 1.0f;
        Q2.e eVar3 = new Q2.e(z10 ? 1.0f : 0.0f);
        eVar3.a(1.0f);
        eVar3.b(750.0f);
        Q2.d dVar3 = new Q2.d(aVar, egVar.f72273a0);
        dVar3.f15635h = 0.0f;
        dVar3.f15634g = 1.0f;
        dVar3.f15643s = eVar3;
        dVar3.f15629b = f11;
        dVar3.f15630c = true;
        return p042bi.o.t(bVar, bVar2, new N7.b(dVar3, null));
    }

    public static final N7.b h(final VocalAttenuationControl vocalAttenuationControl, float f10) {
        Q2.c cVar = new Q2.c(vocalAttenuationControl.f42506e.f72270X.getRadius());
        Q2.e eVar = new Q2.e(f10);
        eVar.a(0.86f);
        eVar.b(350.0f);
        Q2.d dVar = new Q2.d(cVar);
        dVar.f15628a = 0.0f;
        dVar.f15635h = 0.0f;
        dVar.f15643s = eVar;
        dVar.b(new Q2.b.j() { // from class: com.apple.android.music.common.views.w0
            @Override // Q2.b.j
            public final void a(Q2.b bVar, float f11, float f12) {
                this.f42675a.f42506e.f72270X.setRadius(f11);
            }
        });
        return new N7.b(dVar, null);
    }

    public static final ArrayList i(VocalAttenuationControl vocalAttenuationControl) {
        vocalAttenuationControl.getClass();
        ArrayList arrayList = new ArrayList();
        Q2.e eVar = new Q2.e(1.0f);
        eVar.a(1.0f);
        eVar.b(450.0f);
        if (vocalAttenuationControl.getScaleX() != 1.0f) {
            Q2.d dVar = new Q2.d(Q2.b.f15622m, vocalAttenuationControl);
            dVar.f15635h = 0.0f;
            dVar.f15643s = eVar;
            dVar.f15629b = vocalAttenuationControl.getScaleX();
            dVar.f15630c = true;
            arrayList.add(new N7.b(dVar, null));
        }
        if (vocalAttenuationControl.getScaleY() == 1.0f) {
            return arrayList;
        }
        Q2.d dVar2 = new Q2.d(Q2.b.f15623n, vocalAttenuationControl);
        dVar2.f15635h = 0.0f;
        dVar2.f15643s = eVar;
        dVar2.f15629b = vocalAttenuationControl.getScaleY();
        dVar2.f15630c = true;
        arrayList.add(new N7.b(dVar2, null));
        return arrayList;
    }

    public static final ArrayList j(VocalAttenuationControl vocalAttenuationControl, float f10, float f11, View view, float f12, float f13) {
        vocalAttenuationControl.getClass();
        ArrayList arrayList = new ArrayList();
        Q2.b.d dVar = Q2.b.f15623n;
        Q2.b.c cVar = Q2.b.f15622m;
        if (f10 != f11) {
            Q2.e eVar = new Q2.e(f11);
            eVar.a(0.48f);
            eVar.b(1000.0f);
            Q2.d dVar2 = new Q2.d(cVar, vocalAttenuationControl);
            dVar2.f15635h = 0.0f;
            dVar2.f15643s = eVar;
            dVar2.f15629b = f10;
            dVar2.f15630c = true;
            N7.b bVar = new N7.b(dVar2, null);
            Q2.d dVar3 = new Q2.d(dVar, vocalAttenuationControl);
            dVar3.f15635h = 0.0f;
            dVar3.f15643s = eVar;
            dVar3.f15629b = f10;
            dVar3.f15630c = true;
            N7.b bVar2 = new N7.b(dVar3, null);
            arrayList.add(bVar);
            arrayList.add(bVar2);
        }
        if (f12 == f13) {
            return arrayList;
        }
        Q2.e eVar2 = new Q2.e(f13);
        eVar2.a(0.48f);
        eVar2.b(1000.0f);
        Q2.d dVar4 = new Q2.d(cVar, view);
        dVar4.f15635h = 0.0f;
        dVar4.f15643s = eVar2;
        dVar4.f15629b = f12;
        dVar4.f15630c = true;
        N7.b bVar3 = new N7.b(dVar4, null);
        Q2.d dVar5 = new Q2.d(dVar, view);
        dVar5.f15635h = 0.0f;
        dVar5.f15643s = eVar2;
        dVar5.f15629b = f12;
        dVar5.f15630c = true;
        N7.b bVar4 = new N7.b(dVar5, null);
        arrayList.add(bVar3);
        arrayList.add(bVar4);
        return arrayList;
    }

    public static final void k(VocalAttenuationControl vocalAttenuationControl) {
        if (vocalAttenuationControl.l || !vocalAttenuationControl.isDraggingExpandCollapseComplete) {
            return;
        }
        if (vocalAttenuationControl.lifecycleOwner != null) {
            vocalAttenuationControl.l = true;
            vocalAttenuationControl.setDraggingExpandCollapseComplete(false);
            vocalAttenuationControl.setAccessibilityLiveRegion(1);
            vocalAttenuationControl.setContentDescription(vocalAttenuationControl.getResources().getString(R.string.ax_va_control_on_percent, Integer.valueOf(p347qi.a.b(vocalAttenuationControl.sliderFraction * 100))));
            b bVar = vocalAttenuationControl.onStateTransitionListener;
            if (bVar != null) {
                ((com.apple.android.music.player.fragment.V) bVar).b(d.DRAGGING, d.ON);
            }
            c cVar = vocalAttenuationControl.onTouchStateListener;
            if (cVar != null) {
                ((com.apple.android.music.player.fragment.U) cVar).a(d.DRAGGING);
            }
        }
        androidx.lifecycle.C c10 = vocalAttenuationControl.lifecycleOwner;
        if (c10 != null) {
            C1699g.c(E.a.g(c10), null, null, new L0(vocalAttenuationControl, null), 3).G(new N2(vocalAttenuationControl, 5));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setDraggingExpandCollapseComplete(boolean z10) {
        if (this.isDraggingExpandCollapseComplete != z10) {
            this.isDraggingExpandCollapseComplete = z10;
            this.f42513y.setValue(Boolean.valueOf(z10));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setSliderFraction(float f10) {
        if (this.sliderFraction == f10) {
            return;
        }
        this.sliderFraction = f10;
        this.f42507f.setColors(n(this.l));
    }

    public final androidx.lifecycle.C getLifecycleOwner() {
        return this.lifecycleOwner;
    }

    public final a getOnSliderChangedListener() {
        return this.onSliderChangedListener;
    }

    public final b getOnStateTransitionListener() {
        return this.onStateTransitionListener;
    }

    public final c getOnTouchStateListener() {
        return this.onTouchStateListener;
    }

    public final float getRadius() {
        return this.f42506e.f72270X.getRadius();
    }

    /* JADX INFO: renamed from: getSliderValue, reason: from getter */
    public final float getSliderFraction() {
        return this.sliderFraction;
    }

    public final int[] n(boolean z10) {
        float f10 = this.sliderFraction;
        int iB = 2;
        int i10 = (f10 == 0.0f || f10 == 1.0f) ? 2 : z10 ? f42486W : f42485V;
        if (f10 == 0.0f) {
            iB = 0;
        } else if (f10 != 1.0f) {
            iB = p347qi.a.b(i10 * f10);
        }
        int[] iArr = new int[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            iArr[i11] = i11 < iB ? z10 ? -1 : f42483T : f42484U;
        }
        return iArr;
    }

    public final void o() {
        setOnClickListener(new ViewOnClickListenerC3445k(this, 1));
        setOnTouchListener(new e());
    }

    public final InterfaceC1721r0 p() {
        androidx.lifecycle.C c10 = this.lifecycleOwner;
        if (c10 == null) {
            return null;
        }
        Nj.J0 j0C = C1699g.c(E.a.g(c10), null, null, new i(2, null), 3);
        j0C.G(new C3140d(this, 2));
        return j0C;
    }

    public final void q(boolean z10) {
        c cVar;
        if (this.lifecycleOwner != null) {
            eg egVar = this.f42506e;
            egVar.f72273a0.setActivated(false);
            egVar.f72272Z.setActivated(false);
            InterfaceC1721r0 interfaceC1721r0 = this.f42501Q;
            if (interfaceC1721r0 != null) {
                J3.I.a(interfaceC1721r0, "Transitioning to OFF state; cancel the previous auto-off task");
            }
            this.f42501Q = null;
            setContentDescription(getResources().getString(R.string.ax_va_control_off));
            b bVar = this.onStateTransitionListener;
            if (bVar != null) {
                ((com.apple.android.music.player.fragment.V) bVar).b(d.OFF, d.ON);
            }
            if (z10 && (cVar = this.onTouchStateListener) != null) {
                ((com.apple.android.music.player.fragment.U) cVar).a(d.OFF);
            }
        }
        androidx.lifecycle.C c10 = this.lifecycleOwner;
        if (c10 != null) {
            C1699g.c(E.a.g(c10), null, null, new j(null), 3).G(new K.F(this, 2));
        }
    }

    public final void r(boolean z10) {
        c cVar;
        if (this.lifecycleOwner != null) {
            eg egVar = this.f42506e;
            egVar.f72272Z.setActivated(false);
            egVar.f72273a0.setActivated(false);
            setContentDescription(getResources().getString(R.string.ax_va_control_on));
            b bVar = this.onStateTransitionListener;
            if (bVar != null) {
                ((com.apple.android.music.player.fragment.V) bVar).b(d.ON, d.OFF);
            }
            if (z10 && (cVar = this.onTouchStateListener) != null) {
                ((com.apple.android.music.player.fragment.U) cVar).a(d.ON);
            }
        }
        androidx.lifecycle.C c10 = this.lifecycleOwner;
        if (c10 != null) {
            C1699g.c(E.a.g(c10), null, null, new k(null), 3).G(new Y9.i(this, 6));
        }
    }

    public final void setLifecycleOwner(androidx.lifecycle.C c10) {
        this.lifecycleOwner = c10;
        if (c10 != null) {
            this.f42499L = new V0(new kotlin.jvm.internal.F(), E.a.g(c10), 300L, new R4.n(this, 5));
        }
    }

    public final void setOnSliderChangedListener(a aVar) {
        this.onSliderChangedListener = aVar;
    }

    public final void setOnStateTransitionListener(b bVar) {
        this.onStateTransitionListener = bVar;
    }

    public final void setOnTouchStateListener(c cVar) {
        this.onTouchStateListener = cVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VocalAttenuationControl(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.l.g(context, "context");
        this.f42508g = -2;
        this.f42509h = -2;
        this.isDraggingExpandCollapseComplete = true;
        this.f42513y = new MutableLiveData<>();
        this.sliderFraction = 1.0f;
        float f10 = 1;
        this.f42510j = (f42495i0 / ((f42492f0 + getPaddingTop()) + getPaddingBottom())) + f10;
        this.f42511k = (f42496j0 / ((f42493g0 + getPaddingLeft()) + getPaddingRight())) + f10;
        eg egVar = (eg) androidx.databinding.g.d(LayoutInflater.from(getContext()), R.layout.view_vocal_attenuation, this, true, androidx.databinding.g.f30585b);
        this.f42506e = egVar;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.mutate();
        gradientDrawable.setGradientType(0);
        gradientDrawable.setOrientation(GradientDrawable.Orientation.BOTTOM_TOP);
        gradientDrawable.setColors(n(false));
        egVar.f72273a0.setBackground(gradientDrawable);
        this.f42507f = gradientDrawable;
        o();
        ConstraintLayout imageContainer = egVar.f72271Y;
        kotlin.jvm.internal.l.f(imageContainer, "imageContainer");
        if (imageContainer.isLaidOut() && !imageContainer.isLayoutRequested()) {
            this.f42508g = imageContainer.getWidth();
            this.f42509h = imageContainer.getHeight();
        } else {
            imageContainer.addOnLayoutChangeListener(new g());
        }
        setContentDescription(getResources().getString(R.string.ax_va_control_off));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VocalAttenuationControl(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        kotlin.jvm.internal.l.g(context, "context");
        this.f42508g = -2;
        this.f42509h = -2;
        this.isDraggingExpandCollapseComplete = true;
        this.f42513y = new MutableLiveData<>();
        this.sliderFraction = 1.0f;
        float f10 = 1;
        this.f42510j = (f42495i0 / ((f42492f0 + getPaddingTop()) + getPaddingBottom())) + f10;
        this.f42511k = (f42496j0 / ((f42493g0 + getPaddingLeft()) + getPaddingRight())) + f10;
        eg egVar = (eg) androidx.databinding.g.d(LayoutInflater.from(getContext()), R.layout.view_vocal_attenuation, this, true, androidx.databinding.g.f30585b);
        this.f42506e = egVar;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.mutate();
        gradientDrawable.setGradientType(0);
        gradientDrawable.setOrientation(GradientDrawable.Orientation.BOTTOM_TOP);
        gradientDrawable.setColors(n(false));
        egVar.f72273a0.setBackground(gradientDrawable);
        this.f42507f = gradientDrawable;
        o();
        ConstraintLayout imageContainer = egVar.f72271Y;
        kotlin.jvm.internal.l.f(imageContainer, "imageContainer");
        if (imageContainer.isLaidOut() && !imageContainer.isLayoutRequested()) {
            this.f42508g = imageContainer.getWidth();
            this.f42509h = imageContainer.getHeight();
        } else {
            imageContainer.addOnLayoutChangeListener(new h());
        }
        setContentDescription(getResources().getString(R.string.ax_va_control_off));
    }
}
