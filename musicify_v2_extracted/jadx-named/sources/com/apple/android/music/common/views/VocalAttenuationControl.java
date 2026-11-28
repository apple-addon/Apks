package com.apple.android.music.common.views;

import ai.C8541r;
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
import androidx.databinding.C8878g;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.MutableLiveData;
import bi.C10065d;
import bi.C10076o;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.activity.ViewOnClickListenerC11803k;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.player.fragment.C13760U;
import com.apple.android.music.player.fragment.C13761V;
import com.apple.android.music.utils.C15531V0;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.gms.internal.measurement.C17167h0;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import p087E.C0911a;
import p096E8.C1030a;
import p195J3.C2460I;
import p212K.C2951F;
import p212K.C2957I;
import p281N7.C3926b;
import p292Nj.C4059J0;
import p292Nj.C4075S;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p326Pb.C4601c;
import p338Q2.AbstractC4721b;
import p338Q2.C4722c;
import p338Q2.C4723d;
import p338Q2.C4724e;
import p361R4.C5017n;
import p377S.C5602k;
import p388Sa.C5821z;
import p389Sb.C5916N2;
import p507Y9.C7958i;
import p679hi.InterfaceC18961a;
import p712ja.C19465u0;
import p803oi.InterfaceC21237p;
import p829q8.AbstractC22399eg;
import p837qi.C22829a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001:\u0004\u0012\u001a\"*B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u000eR.\u0010\u0018\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010 \u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010(\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R$\u00100\u001a\u0004\u0018\u00010)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R$\u00106\u001a\u0002012\u0006\u0010\u0011\u001a\u0002018\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b2\u00103\"\u0004\b4\u00105R$\u0010;\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\f8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b7\u00108\"\u0004\b9\u0010:¨\u0006<"}, m26487d2 = {"Lcom/apple/android/music/common/views/VocalAttenuationControl;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "getSliderValue", "()F", "getRadius", "Landroidx/lifecycle/C;", "value", CarrierLinkQueryParameters.ADAM_ID, "Landroidx/lifecycle/C;", "getLifecycleOwner", "()Landroidx/lifecycle/C;", "setLifecycleOwner", "(Landroidx/lifecycle/C;)V", "lifecycleOwner", "Lcom/apple/android/music/common/views/VocalAttenuationControl$b;", "b", "Lcom/apple/android/music/common/views/VocalAttenuationControl$b;", "getOnStateTransitionListener", "()Lcom/apple/android/music/common/views/VocalAttenuationControl$b;", "setOnStateTransitionListener", "(Lcom/apple/android/music/common/views/VocalAttenuationControl$b;)V", "onStateTransitionListener", "Lcom/apple/android/music/common/views/VocalAttenuationControl$c;", "c", "Lcom/apple/android/music/common/views/VocalAttenuationControl$c;", "getOnTouchStateListener", "()Lcom/apple/android/music/common/views/VocalAttenuationControl$c;", "setOnTouchStateListener", "(Lcom/apple/android/music/common/views/VocalAttenuationControl$c;)V", "onTouchStateListener", "Lcom/apple/android/music/common/views/VocalAttenuationControl$a;", "d", "Lcom/apple/android/music/common/views/VocalAttenuationControl$a;", "getOnSliderChangedListener", "()Lcom/apple/android/music/common/views/VocalAttenuationControl$a;", "setOnSliderChangedListener", "(Lcom/apple/android/music/common/views/VocalAttenuationControl$a;)V", "onSliderChangedListener", "", "x", "Z", "setDraggingExpandCollapseComplete", "(Z)V", "isDraggingExpandCollapseComplete", "H", "F", "setSliderFraction", "(F)V", "sliderFraction", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class VocalAttenuationControl extends FrameLayout {

    /* JADX INFO: renamed from: T */
    public static final int f43685T;

    /* JADX INFO: renamed from: U */
    public static final int f43686U;

    /* JADX INFO: renamed from: V */
    public static final int f43687V;

    /* JADX INFO: renamed from: W */
    public static final int f43688W;

    /* JADX INFO: renamed from: a0 */
    public static final float f43689a0;

    /* JADX INFO: renamed from: b0 */
    public static final float f43690b0;

    /* JADX INFO: renamed from: c0 */
    public static final float f43691c0;

    /* JADX INFO: renamed from: d0 */
    public static final float f43692d0;

    /* JADX INFO: renamed from: e0 */
    public static final float f43693e0;

    /* JADX INFO: renamed from: f0 */
    public static final float f43694f0;

    /* JADX INFO: renamed from: g0 */
    public static final float f43695g0;

    /* JADX INFO: renamed from: h0 */
    public static final float f43696h0;

    /* JADX INFO: renamed from: i0 */
    public static final float f43697i0;

    /* JADX INFO: renamed from: j0 */
    public static final float f43698j0;

    /* JADX INFO: renamed from: k0 */
    public static final float f43699k0;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public float sliderFraction;

    /* JADX INFO: renamed from: L */
    public C15531V0 f43701L;

    /* JADX INFO: renamed from: M */
    public boolean f43702M;

    /* JADX INFO: renamed from: Q */
    public InterfaceC4124r0 f43703Q;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public InterfaceC9131C lifecycleOwner;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public InterfaceC12107b onStateTransitionListener;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public InterfaceC12108c onTouchStateListener;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public InterfaceC12106a onSliderChangedListener;

    /* JADX INFO: renamed from: e */
    public final AbstractC22399eg f43708e;

    /* JADX INFO: renamed from: f */
    public final GradientDrawable f43709f;

    /* JADX INFO: renamed from: g */
    public int f43710g;

    /* JADX INFO: renamed from: h */
    public int f43711h;

    /* JADX INFO: renamed from: j */
    public final float f43712j;

    /* JADX INFO: renamed from: k */
    public final float f43713k;

    /* JADX INFO: renamed from: l */
    public boolean f43714l;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public boolean isDraggingExpandCollapseComplete;

    /* JADX INFO: renamed from: y */
    public final MutableLiveData<Boolean> f43716y;

    /* JADX INFO: renamed from: com.apple.android.music.common.views.VocalAttenuationControl$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC12106a {
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.views.VocalAttenuationControl$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC12107b {
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.views.VocalAttenuationControl$c */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC12108c {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.apple.android.music.common.views.VocalAttenuationControl$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class EnumC12109d {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private static final /* synthetic */ EnumC12109d[] $VALUES;
        public static final EnumC12109d DRAGGING;
        public static final EnumC12109d OFF;

        /* JADX INFO: renamed from: ON */
        public static final EnumC12109d f43717ON;

        static {
            EnumC12109d enumC12109d = new EnumC12109d("OFF", 0);
            OFF = enumC12109d;
            EnumC12109d enumC12109d2 = new EnumC12109d("ON", 1);
            f43717ON = enumC12109d2;
            EnumC12109d enumC12109d3 = new EnumC12109d("DRAGGING", 2);
            DRAGGING = enumC12109d3;
            EnumC12109d[] enumC12109dArr = {enumC12109d, enumC12109d2, enumC12109d3};
            $VALUES = enumC12109dArr;
            $ENTRIES = C17167h0.m21477e(enumC12109dArr);
        }

        public EnumC12109d() {
            throw null;
        }

        public static EnumC12109d valueOf(String str) {
            return (EnumC12109d) Enum.valueOf(EnumC12109d.class, str);
        }

        public static EnumC12109d[] values() {
            return (EnumC12109d[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.views.VocalAttenuationControl$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class ViewOnTouchListenerC12110e extends GestureDetector.SimpleOnGestureListener implements View.OnTouchListener {

        /* JADX INFO: renamed from: a */
        public Pair<Float, Float> f43718a;

        /* JADX INFO: renamed from: b */
        public final GestureDetector f43719b;

        public ViewOnTouchListenerC12110e() {
            Float fValueOf = Float.valueOf(Float.NaN);
            this.f43718a = new Pair<>(fValueOf, fValueOf);
            GestureDetector gestureDetector = new GestureDetector(VocalAttenuationControl.this.getContext(), this);
            gestureDetector.setIsLongpressEnabled(false);
            this.f43719b = gestureDetector;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public final boolean onDoubleTap(MotionEvent e10) {
            C19981l.m26525g(e10, "e");
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public final boolean onDoubleTapEvent(MotionEvent e10) {
            C19981l.m26525g(e10, "e");
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onDown(MotionEvent e10) {
            C19981l.m26525g(e10, "e");
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onFling(MotionEvent motionEvent, MotionEvent e10, float f10, float f11) {
            C19981l.m26525g(e10, "e2");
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
            C19981l.m26525g(e10, "e2");
            VocalAttenuationControl vocalAttenuationControl = VocalAttenuationControl.this;
            if (vocalAttenuationControl.f43708e.f73981a0.getVisibility() != 0 || !vocalAttenuationControl.f43708e.f73981a0.isActivated()) {
                return true;
            }
            if (!vocalAttenuationControl.f43714l) {
                VocalAttenuationControl.m16185k(vocalAttenuationControl);
                return true;
            }
            if (!vocalAttenuationControl.isDraggingExpandCollapseComplete) {
                return true;
            }
            float y10 = e10.getY() - vocalAttenuationControl.getPaddingTop();
            if (Float.isNaN(this.f43718a.getFirst().floatValue()) && Float.isNaN(this.f43718a.getSecond().floatValue())) {
                this.f43718a = new Pair<>(Float.valueOf(y10), Float.valueOf(vocalAttenuationControl.sliderFraction * VocalAttenuationControl.f43694f0));
            }
            if (Float.isNaN(this.f43718a.getFirst().floatValue())) {
                if (!Float.isNaN(this.f43718a.getFirst().floatValue())) {
                    this.f43718a = new Pair<>(Float.valueOf(Float.NaN), this.f43718a.getSecond());
                }
                if (y10 < 0.0f) {
                    y10 = 0.0f;
                }
                f12 = VocalAttenuationControl.f43694f0;
                if (y10 > f12) {
                    y10 = f12;
                }
                f13 = f12 - y10;
            } else {
                float f14 = vocalAttenuationControl.sliderFraction;
                if ((f14 != VocalAttenuationControl.f43699k0 || y10 <= VocalAttenuationControl.f43694f0) && (f14 != 1.0f || y10 >= 0.0f)) {
                    Pair<Float, Float> pair = this.f43718a;
                    float fFloatValue = pair.component2().floatValue() - (y10 - pair.component1().floatValue());
                    f13 = fFloatValue >= 0.0f ? fFloatValue : 0.0f;
                    float f15 = VocalAttenuationControl.f43694f0;
                    if (f13 > f15) {
                        f13 = f15;
                    }
                } else {
                    if (!Float.isNaN(this.f43718a.getFirst().floatValue())) {
                        this.f43718a = new Pair<>(Float.valueOf(Float.NaN), this.f43718a.getSecond());
                    }
                    if (y10 < 0.0f) {
                        y10 = 0.0f;
                    }
                    f12 = VocalAttenuationControl.f43694f0;
                    if (y10 > f12) {
                        y10 = f12;
                    }
                    f13 = f12 - y10;
                }
            }
            float f16 = f13 / VocalAttenuationControl.f43694f0;
            float f17 = VocalAttenuationControl.f43699k0;
            if (f16 < f17) {
                f16 = f17;
            }
            vocalAttenuationControl.setSliderFraction(f16);
            float f18 = vocalAttenuationControl.sliderFraction;
            C15531V0 c15531v0 = vocalAttenuationControl.f43701L;
            if (c15531v0 == null) {
                return true;
            }
            c15531v0.invoke(Float.valueOf(f18));
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final void onShowPress(MotionEvent e10) {
            C19981l.m26525g(e10, "e");
            int i10 = VocalAttenuationControl.f43685T;
            VocalAttenuationControl vocalAttenuationControl = VocalAttenuationControl.this;
            if (vocalAttenuationControl.f43714l) {
                return;
            }
            AbstractC22399eg abstractC22399eg = vocalAttenuationControl.f43708e;
            if (abstractC22399eg.f73981a0.getVisibility() == 0 && abstractC22399eg.f73981a0.isActivated()) {
                VocalAttenuationControl.m16185k(vocalAttenuationControl);
            }
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onSingleTapUp(MotionEvent e10) {
            C19981l.m26525g(e10, "e");
            int i10 = VocalAttenuationControl.f43685T;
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
            C19981l.m26525g(v9, "v");
            C19981l.m26525g(event, "event");
            VocalAttenuationControl vocalAttenuationControl = VocalAttenuationControl.this;
            boolean zIsActivated = vocalAttenuationControl.f43708e.f73981a0.isActivated();
            AbstractC22399eg abstractC22399eg = vocalAttenuationControl.f43708e;
            if ((!zIsActivated || abstractC22399eg.f73981a0.getVisibility() != 0) && (!abstractC22399eg.f73980Z.isActivated() || abstractC22399eg.f73980Z.getVisibility() != 0)) {
                return true;
            }
            if (abstractC22399eg.f73981a0.getVisibility() == 0 && abstractC22399eg.f73981a0.isActivated()) {
                if (vocalAttenuationControl.f43714l && (event.getActionMasked() == 1 || event.getActionMasked() == 3)) {
                    int i11 = VocalAttenuationControl.f43685T;
                    if (vocalAttenuationControl.sliderFraction < 1.0f) {
                        InterfaceC9131C interfaceC9131C = vocalAttenuationControl.lifecycleOwner;
                        if (interfaceC9131C != null) {
                            C4101g.m6221c(C0911a.m1575g(interfaceC9131C), null, null, new C12082H0(vocalAttenuationControl, null), 3).mo6129G(new C1030a(vocalAttenuationControl, i10));
                        }
                        if (vocalAttenuationControl.f43702M) {
                            vocalAttenuationControl.f43703Q = vocalAttenuationControl.m16190p();
                        }
                    } else {
                        Float fValueOf = Float.valueOf(this.f43718a.getSecond().floatValue() / VocalAttenuationControl.f43694f0);
                        InterfaceC9131C interfaceC9131C2 = vocalAttenuationControl.lifecycleOwner;
                        if (interfaceC9131C2 != null) {
                            C4101g.m6221c(C0911a.m1575g(interfaceC9131C2), null, null, new C12095M0(vocalAttenuationControl, null), 3).mo6129G(new C2957I(vocalAttenuationControl, 4, fValueOf));
                        }
                    }
                    this.f43718a = new Pair<>(Float.valueOf(Float.NaN), Float.valueOf(Float.NaN));
                } else {
                    InterfaceC4124r0 interfaceC4124r0 = vocalAttenuationControl.f43703Q;
                    if (interfaceC4124r0 != null) {
                        C2460I.m3873a(interfaceC4124r0, "vocalOn touch: User touch activity detected again; cancel the previous auto-off task");
                    }
                    vocalAttenuationControl.f43703Q = null;
                }
            }
            return this.f43719b.onTouchEvent(event);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.views.VocalAttenuationControl$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class ViewOnLayoutChangeListenerC12111f implements View.OnLayoutChangeListener {
        public ViewOnLayoutChangeListenerC12111f() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            view.removeOnLayoutChangeListener(this);
            int width = view.getWidth();
            VocalAttenuationControl vocalAttenuationControl = VocalAttenuationControl.this;
            vocalAttenuationControl.f43710g = width;
            vocalAttenuationControl.f43711h = view.getHeight();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.views.VocalAttenuationControl$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class ViewOnLayoutChangeListenerC12112g implements View.OnLayoutChangeListener {
        public ViewOnLayoutChangeListenerC12112g() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            view.removeOnLayoutChangeListener(this);
            int width = view.getWidth();
            VocalAttenuationControl vocalAttenuationControl = VocalAttenuationControl.this;
            vocalAttenuationControl.f43710g = width;
            vocalAttenuationControl.f43711h = view.getHeight();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.views.VocalAttenuationControl$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class ViewOnLayoutChangeListenerC12113h implements View.OnLayoutChangeListener {
        public ViewOnLayoutChangeListenerC12113h() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            view.removeOnLayoutChangeListener(this);
            int width = view.getWidth();
            VocalAttenuationControl vocalAttenuationControl = VocalAttenuationControl.this;
            vocalAttenuationControl.f43710g = width;
            vocalAttenuationControl.f43711h = view.getHeight();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.views.VocalAttenuationControl$i */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.views.VocalAttenuationControl$startAutoOffTimer$1", m24904f = "VocalAttenuationControl.kt", m24905l = {1254}, m24906m = "invokeSuspend")
    public static final class C12114i extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f43724a;

        public C12114i() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C12114i(2, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12114i) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43724a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f43724a = 1;
                if (C4075S.m6178b(480000L, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: com.apple.android.music.common.views.VocalAttenuationControl$j */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.views.VocalAttenuationControl$turnOff$1", m24904f = "VocalAttenuationControl.kt", m24905l = {C13449BR.totalTimeFormatted, C13449BR.warningMessage}, m24906m = "invokeSuspend")
    public static final class C12115j extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f43725a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f43726b;

        /* JADX INFO: renamed from: com.apple.android.music.common.views.VocalAttenuationControl$j$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.common.views.VocalAttenuationControl$turnOff$1$3", m24904f = "VocalAttenuationControl.kt", m24905l = {473}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f43728a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ VocalAttenuationControl f43729b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(VocalAttenuationControl vocalAttenuationControl, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f43729b = vocalAttenuationControl;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f43729b, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f43728a;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    this.f43728a = 1;
                    if (C4075S.m6178b(100L, this) == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                AnimatorSet animatorSet = new AnimatorSet();
                final VocalAttenuationControl vocalAttenuationControl = this.f43729b;
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(vocalAttenuationControl.f43708e.f73979Y.getHeight(), vocalAttenuationControl.f43711h);
                valueAnimatorOfInt.setDuration(750L);
                valueAnimatorOfInt.setInterpolator(new PathInterpolator(1.0f, 0.0f, 0.35f, 1.0f));
                valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.apple.android.music.common.views.x0
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator animator) {
                        int i11 = VocalAttenuationControl.f43685T;
                        C19981l.m26525g(animator, "animator");
                        ConstraintLayout imageContainer = vocalAttenuationControl.f43708e.f73979Y;
                        C19981l.m26524f(imageContainer, "imageContainer");
                        ViewGroup.LayoutParams layoutParams = imageContainer.getLayoutParams();
                        if (layoutParams == null) {
                            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                        }
                        Object animatedValue = animator.getAnimatedValue();
                        C19981l.m26523e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                        layoutParams.height = ((Integer) animatedValue).intValue();
                        imageContainer.setLayoutParams(layoutParams);
                    }
                });
                animatorSet.playTogether(C10076o.m14390t(valueAnimatorOfInt, VocalAttenuationControl.m16182h(vocalAttenuationControl, VocalAttenuationControl.f43689a0)));
                animatorSet.start();
                return Unit.f64582a;
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.common.views.VocalAttenuationControl$j$b */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.common.views.VocalAttenuationControl$turnOff$1$5", m24904f = "VocalAttenuationControl.kt", m24905l = {490, 509}, m24906m = "invokeSuspend")
        public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f43730a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ VocalAttenuationControl f43731b;

            /* JADX INFO: renamed from: com.apple.android.music.common.views.VocalAttenuationControl$j$b$a */
            /* JADX INFO: compiled from: MusicApp */
            public static final class a extends AnimatorListenerAdapter {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ VocalAttenuationControl f43732a;

                public a(VocalAttenuationControl vocalAttenuationControl) {
                    this.f43732a = vocalAttenuationControl;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    C19981l.m26525g(animation, "animation");
                    this.f43732a.f43708e.f73981a0.setVisibility(4);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    C19981l.m26525g(animation, "animation");
                    this.f43732a.f43708e.f73980Z.setVisibility(0);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(VocalAttenuationControl vocalAttenuationControl, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f43731b = vocalAttenuationControl;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f43731b, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x004c, code lost:
            
                if (com.apple.android.music.common.views.C12079G.m16142b(r4, true, r6) == r0) goto L15;
             */
            @Override // gi.AbstractC18773a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f43730a;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    this.f43730a = 1;
                    if (C4075S.m6178b(700L, this) != enumC18475a) {
                    }
                    return enumC18475a;
                }
                if (i10 == 1) {
                    C8541r.m11034b(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                return Unit.f64582a;
                VocalAttenuationControl vocalAttenuationControl = this.f43731b;
                List listM16181g = VocalAttenuationControl.m16181g(vocalAttenuationControl, false);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(listM16181g);
                animatorSet.addListener(new a(vocalAttenuationControl));
                animatorSet.start();
                this.f43730a = 2;
            }
        }

        public C12115j(Continuation<? super C12115j> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C12115j c12115j = VocalAttenuationControl.this.new C12115j(continuation);
            c12115j.f43726b = obj;
            return c12115j;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12115j) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            InterfaceC4052G interfaceC4052G;
            InterfaceC4052G interfaceC4052G2;
            int i10 = 1;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i11 = this.f43725a;
            final VocalAttenuationControl vocalAttenuationControl = VocalAttenuationControl.this;
            if (i11 == 0) {
                C8541r.m11034b(obj);
                interfaceC4052G = (InterfaceC4052G) this.f43726b;
                MaskingView vocalOn = vocalAttenuationControl.f43708e.f73981a0;
                C19981l.m26524f(vocalOn, "vocalOn");
                ArrayList arrayListM16184j = VocalAttenuationControl.m16184j(vocalAttenuationControl, 1.0f, 0.95f, vocalOn, 1.0f, 1.0f);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(arrayListM16184j);
                animatorSet.start();
                this.f43726b = interfaceC4052G;
                this.f43725a = 1;
                if (C12079G.m16142b(animatorSet, true, this) != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i11 == 1) {
                InterfaceC4052G interfaceC4052G3 = (InterfaceC4052G) this.f43726b;
                C8541r.m11034b(obj);
                interfaceC4052G = interfaceC4052G3;
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC4052G2 = (InterfaceC4052G) this.f43726b;
                C8541r.m11034b(obj);
            }
            int i12 = VocalAttenuationControl.f43685T;
            final float dimension = vocalAttenuationControl.getContext().getResources().getDimension(R.dimen.lyrics_vocal_attenuation_height_on);
            C4722c c4722c = new C4722c(vocalAttenuationControl.sliderFraction * dimension);
            C4724e c4724e = new C4724e(dimension);
            c4724e.m7020a(1.0f);
            c4724e.m7021b(250.0f);
            C4723d c4723d = new C4723d(c4722c);
            c4723d.f15823a = 0.0f;
            c4723d.f15830h = 0.0f;
            c4723d.f15829g = dimension;
            c4723d.f15839s = c4724e;
            c4723d.m7012b(new AbstractC4721b.j() { // from class: com.apple.android.music.common.views.A0
                @Override // p338Q2.AbstractC4721b.j
                /* JADX INFO: renamed from: a */
                public final void mo7017a(AbstractC4721b abstractC4721b, float f10, float f11) {
                    VocalAttenuationControl.m16176b(vocalAttenuationControl, dimension, f10);
                }
            });
            new C3926b(c4723d, null).start();
            C4101g.m6221c(interfaceC4052G2, null, null, new a(vocalAttenuationControl, null), 3).mo6129G(new C4601c(i10));
            C4101g.m6221c(interfaceC4052G2, null, null, new b(vocalAttenuationControl, null), 3).mo6129G(new C5821z(i10));
            return Unit.f64582a;
            MaskingView vocalOn2 = vocalAttenuationControl.f43708e.f73981a0;
            C19981l.m26524f(vocalOn2, "vocalOn");
            ArrayList arrayListM16184j2 = VocalAttenuationControl.m16184j(vocalAttenuationControl, 0.95f, 1.0f, vocalOn2, 1.0f, 1.0f);
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.playTogether(arrayListM16184j2);
            animatorSet2.start();
            this.f43726b = interfaceC4052G;
            this.f43725a = 2;
            if (C12079G.m16142b(animatorSet2, true, this) != enumC18475a) {
                interfaceC4052G2 = interfaceC4052G;
                int i13 = VocalAttenuationControl.f43685T;
                final float dimension2 = vocalAttenuationControl.getContext().getResources().getDimension(R.dimen.lyrics_vocal_attenuation_height_on);
                C4722c c4722c2 = new C4722c(vocalAttenuationControl.sliderFraction * dimension2);
                C4724e c4724e2 = new C4724e(dimension2);
                c4724e2.m7020a(1.0f);
                c4724e2.m7021b(250.0f);
                C4723d c4723d2 = new C4723d(c4722c2);
                c4723d2.f15823a = 0.0f;
                c4723d2.f15830h = 0.0f;
                c4723d2.f15829g = dimension2;
                c4723d2.f15839s = c4724e2;
                c4723d2.m7012b(new AbstractC4721b.j() { // from class: com.apple.android.music.common.views.A0
                    @Override // p338Q2.AbstractC4721b.j
                    /* JADX INFO: renamed from: a */
                    public final void mo7017a(AbstractC4721b abstractC4721b, float f10, float f11) {
                        VocalAttenuationControl.m16176b(vocalAttenuationControl, dimension2, f10);
                    }
                });
                new C3926b(c4723d2, null).start();
                C4101g.m6221c(interfaceC4052G2, null, null, new a(vocalAttenuationControl, null), 3).mo6129G(new C4601c(i10));
                C4101g.m6221c(interfaceC4052G2, null, null, new b(vocalAttenuationControl, null), 3).mo6129G(new C5821z(i10));
                return Unit.f64582a;
            }
            return enumC18475a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.views.VocalAttenuationControl$k */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.views.VocalAttenuationControl$turnOn$1", m24904f = "VocalAttenuationControl.kt", m24905l = {345}, m24906m = "invokeSuspend")
    public static final class C12116k extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f43733a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f43734b;

        /* JADX INFO: renamed from: com.apple.android.music.common.views.VocalAttenuationControl$k$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends AnimatorListenerAdapter {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ VocalAttenuationControl f43736a;

            public a(VocalAttenuationControl vocalAttenuationControl) {
                this.f43736a = vocalAttenuationControl;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                C19981l.m26525g(animation, "animation");
                this.f43736a.f43708e.f73980Z.setVisibility(4);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                C19981l.m26525g(animation, "animation");
                this.f43736a.f43708e.f73981a0.setVisibility(0);
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.common.views.VocalAttenuationControl$k$b */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.common.views.VocalAttenuationControl$turnOn$1$3", m24904f = "VocalAttenuationControl.kt", m24905l = {C13449BR.shareCount}, m24906m = "invokeSuspend")
        public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f43737a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ VocalAttenuationControl f43738b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(VocalAttenuationControl vocalAttenuationControl, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f43738b = vocalAttenuationControl;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f43738b, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f43737a;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    this.f43737a = 1;
                    if (C4075S.m6178b(200L, this) == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                AnimatorSet animatorSet = new AnimatorSet();
                final VocalAttenuationControl vocalAttenuationControl = this.f43738b;
                C4722c c4722c = new C4722c(vocalAttenuationControl.f43711h);
                C4724e c4724e = new C4724e(vocalAttenuationControl.getContext().getResources().getDimension(R.dimen.lyrics_vocal_attenuation_height_on));
                c4724e.m7020a(0.86f);
                c4724e.m7021b(350.0f);
                C4723d c4723d = new C4723d(c4722c);
                c4723d.f15823a = 0.0f;
                c4723d.f15830h = 0.0f;
                c4723d.f15839s = c4724e;
                c4723d.m7012b(new AbstractC4721b.j() { // from class: com.apple.android.music.common.views.y0
                    @Override // p338Q2.AbstractC4721b.j
                    /* JADX INFO: renamed from: a */
                    public final void mo7017a(AbstractC4721b abstractC4721b, float f10, float f11) {
                        ConstraintLayout imageContainer = vocalAttenuationControl.f43708e.f73979Y;
                        C19981l.m26524f(imageContainer, "imageContainer");
                        ViewGroup.LayoutParams layoutParams = imageContainer.getLayoutParams();
                        if (layoutParams == null) {
                            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                        }
                        layoutParams.height = C22829a.m29134b(f10);
                        imageContainer.setLayoutParams(layoutParams);
                    }
                });
                animatorSet.playTogether(C10076o.m14390t(new C3926b(c4723d, null), VocalAttenuationControl.m16182h(vocalAttenuationControl, VocalAttenuationControl.f43690b0)));
                animatorSet.start();
                return Unit.f64582a;
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.common.views.VocalAttenuationControl$k$c */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.common.views.VocalAttenuationControl$turnOn$1$5", m24904f = "VocalAttenuationControl.kt", m24905l = {394, C13449BR.showcaseTimeCaption, 402}, m24906m = "invokeSuspend")
        public static final class c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public Object f43739a;

            /* JADX INFO: renamed from: b */
            public int f43740b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ VocalAttenuationControl f43741c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(VocalAttenuationControl vocalAttenuationControl, Continuation<? super c> continuation) {
                super(2, continuation);
                this.f43741c = vocalAttenuationControl;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new c(this.f43741c, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:19:0x0094, code lost:
            
                if (com.apple.android.music.common.views.C12079G.m16142b(r10, true, r9) == r2) goto L20;
             */
            @Override // gi.AbstractC18773a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                final VocalAttenuationControl vocalAttenuationControl;
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f43740b;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    this.f43740b = 1;
                    if (C4075S.m6178b(350L, this) != enumC18475a) {
                    }
                    return enumC18475a;
                }
                if (i10 == 1) {
                    C8541r.m11034b(obj);
                } else if (i10 == 2) {
                    vocalAttenuationControl = (VocalAttenuationControl) this.f43739a;
                    C8541r.m11034b(obj);
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(vocalAttenuationControl.sliderFraction, ((Number) obj).floatValue());
                    valueAnimatorOfFloat.setDuration(850L);
                    valueAnimatorOfFloat.setInterpolator(new PathInterpolator(0.75f, 0.0f, 0.25f, 1.0f));
                    valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.apple.android.music.common.views.z0
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            VocalAttenuationControl.m16179e(vocalAttenuationControl, valueAnimator);
                        }
                    });
                    valueAnimatorOfFloat.start();
                    this.f43739a = valueAnimatorOfFloat;
                    this.f43740b = 3;
                } else {
                    if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                return Unit.f64582a;
                C19465u0 c19465u0 = C19465u0.f62547a;
                vocalAttenuationControl = this.f43741c;
                this.f43739a = vocalAttenuationControl;
                this.f43740b = 2;
                c19465u0.getClass();
                obj = C19465u0.m25828j().m25680e(C19465u0.f62565s, new Float(0.1f), this);
                if (obj != enumC18475a) {
                    ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(vocalAttenuationControl.sliderFraction, ((Number) obj).floatValue());
                    valueAnimatorOfFloat2.setDuration(850L);
                    valueAnimatorOfFloat2.setInterpolator(new PathInterpolator(0.75f, 0.0f, 0.25f, 1.0f));
                    valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.apple.android.music.common.views.z0
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            VocalAttenuationControl.m16179e(vocalAttenuationControl, valueAnimator);
                        }
                    });
                    valueAnimatorOfFloat2.start();
                    this.f43739a = valueAnimatorOfFloat2;
                    this.f43740b = 3;
                }
                return enumC18475a;
            }
        }

        public C12116k(Continuation<? super C12116k> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C12116k c12116k = VocalAttenuationControl.this.new C12116k(continuation);
            c12116k.f43734b = obj;
            return c12116k;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12116k) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            InterfaceC4052G interfaceC4052G;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43733a;
            VocalAttenuationControl vocalAttenuationControl = VocalAttenuationControl.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4052G interfaceC4052G2 = (InterfaceC4052G) this.f43734b;
                ImageView vocalOff = vocalAttenuationControl.f43708e.f73980Z;
                C19981l.m26524f(vocalOff, "vocalOff");
                ArrayList arrayListM16184j = VocalAttenuationControl.m16184j(vocalAttenuationControl, 1.0f, 0.95f, vocalOff, 1.0f, 0.9f);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(arrayListM16184j);
                animatorSet.start();
                this.f43734b = interfaceC4052G2;
                this.f43733a = 1;
                if (C12079G.m16142b(animatorSet, true, this) == enumC18475a) {
                    return enumC18475a;
                }
                interfaceC4052G = interfaceC4052G2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC4052G = (InterfaceC4052G) this.f43734b;
                C8541r.m11034b(obj);
            }
            ImageView vocalOff2 = vocalAttenuationControl.f43708e.f73980Z;
            C19981l.m26524f(vocalOff2, "vocalOff");
            ArrayList arrayListM16184j2 = VocalAttenuationControl.m16184j(vocalAttenuationControl, 0.95f, 1.0f, vocalOff2, 0.9f, 1.0f);
            MaskingView vocalOn = vocalAttenuationControl.f43708e.f73981a0;
            C19981l.m26524f(vocalOn, "vocalOn");
            arrayListM16184j2.addAll(VocalAttenuationControl.m16184j(vocalAttenuationControl, 1.0f, 1.0f, vocalOn, 0.9f, 1.0f));
            arrayListM16184j2.addAll(VocalAttenuationControl.m16181g(vocalAttenuationControl, true));
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.playTogether(arrayListM16184j2);
            animatorSet2.addListener(new a(vocalAttenuationControl));
            animatorSet2.start();
            C4101g.m6221c(interfaceC4052G, null, null, new b(vocalAttenuationControl, null), 3).mo6129G(new C12097N0(0));
            C4101g.m6221c(interfaceC4052G, null, null, new c(vocalAttenuationControl, null), 3).mo6129G(new C5602k(2));
            return Unit.f64582a;
        }
    }

    static {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        f43685T = AppleMusicApplication.C10541a.m15193a().getColor(R.color.player_vibrant_secondary);
        f43686U = AppleMusicApplication.C10541a.m15193a().getColor(R.color.player_vibrant_tertiary);
        f43687V = AppleMusicApplication.C10541a.m15193a().getResources().getDimensionPixelSize(R.dimen.lyrics_vocal_attenuation_height_on) / 2;
        f43688W = AppleMusicApplication.C10541a.m15193a().getResources().getDimensionPixelSize(R.dimen.lyrics_vocal_attenuation_height_dragging) / 2;
        f43689a0 = AppleMusicApplication.C10541a.m15193a().getResources().getDimension(R.dimen.lyrics_vocal_attenuation_platter_corner_radius);
        f43690b0 = AppleMusicApplication.C10541a.m15193a().getResources().getDimension(R.dimen.lyrics_vocal_attenuation_platter_corner_radius_on);
        f43691c0 = AppleMusicApplication.C10541a.m15193a().getResources().getDimension(R.dimen.lyrics_vocal_attenuation_platter_corner_radius_dragging);
        f43692d0 = AppleMusicApplication.C10541a.m15193a().getResources().getDimension(R.dimen.lyrics_vocal_attenuation_stretch_additional_radius);
        f43693e0 = AppleMusicApplication.C10541a.m15193a().getResources().getDimension(R.dimen.lyrics_vocal_attenuation_drawable_size_dragging);
        float dimension = AppleMusicApplication.C10541a.m15193a().getResources().getDimension(R.dimen.lyrics_vocal_attenuation_height_dragging);
        f43694f0 = dimension;
        f43695g0 = AppleMusicApplication.C10541a.m15193a().getResources().getDimension(R.dimen.lyrics_vocal_attenuation_width_dragging);
        f43696h0 = AppleMusicApplication.C10541a.m15193a().getResources().getDimension(R.dimen.lyrics_vocal_attenuation_past_bounds_drag_max);
        f43697i0 = AppleMusicApplication.C10541a.m15193a().getResources().getDimension(R.dimen.lyrics_vocal_attenuation_stretch_additional_height);
        f43698j0 = AppleMusicApplication.C10541a.m15193a().getResources().getDimension(R.dimen.lyrics_vocal_attenuation_stretch_additional_width);
        f43699k0 = AppleMusicApplication.C10541a.m15193a().getResources().getDimension(R.dimen.lyrics_vocal_attenuation_drag_value_min) / dimension;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VocalAttenuationControl(Context context) {
        super(context);
        C19981l.m26525g(context, "context");
        this.f43710g = -2;
        this.f43711h = -2;
        this.isDraggingExpandCollapseComplete = true;
        this.f43716y = new MutableLiveData<>();
        this.sliderFraction = 1.0f;
        float f10 = 1;
        this.f43712j = (f43697i0 / ((f43694f0 + getPaddingTop()) + getPaddingBottom())) + f10;
        this.f43713k = (f43698j0 / ((f43695g0 + getPaddingLeft()) + getPaddingRight())) + f10;
        AbstractC22399eg abstractC22399eg = (AbstractC22399eg) C8878g.m11715d(LayoutInflater.from(getContext()), R.layout.view_vocal_attenuation, this, true, C8878g.f31039b);
        this.f43708e = abstractC22399eg;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.mutate();
        gradientDrawable.setGradientType(0);
        gradientDrawable.setOrientation(GradientDrawable.Orientation.BOTTOM_TOP);
        gradientDrawable.setColors(m16188n(false));
        abstractC22399eg.f73981a0.setBackground(gradientDrawable);
        this.f43709f = gradientDrawable;
        m16189o();
        ConstraintLayout imageContainer = abstractC22399eg.f73979Y;
        C19981l.m26524f(imageContainer, "imageContainer");
        if (!imageContainer.isLaidOut() || imageContainer.isLayoutRequested()) {
            imageContainer.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC12111f());
        } else {
            this.f43710g = imageContainer.getWidth();
            this.f43711h = imageContainer.getHeight();
        }
        setContentDescription(getResources().getString(R.string.ax_va_control_off));
    }

    /* JADX INFO: renamed from: a */
    public static Unit m16175a(VocalAttenuationControl vocalAttenuationControl, Throwable th2) {
        Objects.toString(th2);
        vocalAttenuationControl.setDraggingExpandCollapseComplete(true);
        InterfaceC12107b interfaceC12107b = vocalAttenuationControl.onStateTransitionListener;
        if (interfaceC12107b != null) {
            ((C13761V) interfaceC12107b).m17430a(EnumC12109d.DRAGGING);
        }
        return Unit.f64582a;
    }

    /* JADX INFO: renamed from: b */
    public static void m16176b(VocalAttenuationControl vocalAttenuationControl, float f10, float f11) {
        vocalAttenuationControl.setSliderFraction(f11 / f10);
    }

    /* JADX INFO: renamed from: c */
    public static Unit m16177c(VocalAttenuationControl vocalAttenuationControl, Throwable th2) {
        Objects.toString(th2);
        vocalAttenuationControl.setDraggingExpandCollapseComplete(true);
        AbstractC22399eg abstractC22399eg = vocalAttenuationControl.f43708e;
        abstractC22399eg.f73981a0.setActivated(true);
        abstractC22399eg.f73980Z.setActivated(true);
        InterfaceC12107b interfaceC12107b = vocalAttenuationControl.onStateTransitionListener;
        if (interfaceC12107b != null) {
            ((C13761V) interfaceC12107b).m17430a(EnumC12109d.f43717ON);
        }
        return Unit.f64582a;
    }

    /* JADX INFO: renamed from: d */
    public static Unit m16178d(VocalAttenuationControl vocalAttenuationControl, Float f10, Throwable th2) {
        Objects.toString(th2);
        vocalAttenuationControl.setDraggingExpandCollapseComplete(true);
        AbstractC22399eg abstractC22399eg = vocalAttenuationControl.f43708e;
        abstractC22399eg.f73981a0.setActivated(true);
        abstractC22399eg.f73980Z.setActivated(true);
        InterfaceC12107b interfaceC12107b = vocalAttenuationControl.onStateTransitionListener;
        if (interfaceC12107b != null) {
            ((C13761V) interfaceC12107b).m17430a(EnumC12109d.OFF);
        }
        C15531V0 c15531v0 = vocalAttenuationControl.f43701L;
        if (c15531v0 != null) {
            c15531v0.invoke(f10);
        }
        return Unit.f64582a;
    }

    /* JADX INFO: renamed from: e */
    public static void m16179e(VocalAttenuationControl vocalAttenuationControl, ValueAnimator animator) {
        C19981l.m26525g(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        C19981l.m26523e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        vocalAttenuationControl.setSliderFraction(((Float) animatedValue).floatValue());
    }

    /* JADX INFO: renamed from: f */
    public static final ArrayList m16180f(final VocalAttenuationControl vocalAttenuationControl, float f10, float f11) {
        AbstractC22399eg abstractC22399eg = vocalAttenuationControl.f43708e;
        C4722c c4722c = new C4722c(abstractC22399eg.f73979Y.getHeight());
        C4724e c4724e = new C4724e(f10);
        c4724e.m7020a(0.6f);
        c4724e.m7021b(450.0f);
        C4723d c4723d = new C4723d(c4722c);
        c4723d.f15823a = 0.0f;
        c4723d.f15830h = 0.0f;
        c4723d.f15839s = c4724e;
        c4723d.m7012b(new AbstractC4721b.j() { // from class: com.apple.android.music.common.views.B0
            @Override // p338Q2.AbstractC4721b.j
            /* JADX INFO: renamed from: a */
            public final void mo7017a(AbstractC4721b abstractC4721b, float f12, float f13) {
                ConstraintLayout imageContainer = this.f43400a.f43708e.f73979Y;
                C19981l.m26524f(imageContainer, "imageContainer");
                ViewGroup.LayoutParams layoutParams = imageContainer.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
                layoutParams.height = C22829a.m29134b(f12);
                imageContainer.setLayoutParams(layoutParams);
            }
        });
        C3926b c3926b = new C3926b(c4723d, null);
        C4722c c4722c2 = new C4722c(abstractC22399eg.f73979Y.getWidth());
        C4724e c4724e2 = new C4724e(vocalAttenuationControl.f43710g);
        c4724e2.m7020a(0.6f);
        c4724e2.m7021b(450.0f);
        C4723d c4723d2 = new C4723d(c4722c2);
        c4723d2.f15823a = 0.0f;
        c4723d2.f15830h = 0.0f;
        c4723d2.f15839s = c4724e2;
        c4723d2.m7012b(new AbstractC4721b.j() { // from class: com.apple.android.music.common.views.C0
            @Override // p338Q2.AbstractC4721b.j
            /* JADX INFO: renamed from: a */
            public final void mo7017a(AbstractC4721b abstractC4721b, float f12, float f13) {
                ConstraintLayout imageContainer = this.f43403a.f43708e.f73979Y;
                C19981l.m26524f(imageContainer, "imageContainer");
                ViewGroup.LayoutParams layoutParams = imageContainer.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
                layoutParams.width = C22829a.m29134b(f12);
                imageContainer.setLayoutParams(layoutParams);
            }
        });
        C3926b c3926b2 = new C3926b(c4723d2, null);
        C4722c c4722c3 = new C4722c(abstractC22399eg.f73978X.getRadius());
        C4724e c4724e3 = new C4724e(f11);
        c4724e3.m7020a(0.6f);
        c4724e3.m7021b(450.0f);
        C4723d c4723d3 = new C4723d(c4722c3);
        c4723d3.f15823a = 0.0f;
        c4723d3.f15830h = 0.0f;
        c4723d3.f15839s = c4724e3;
        c4723d3.m7012b(new AbstractC4721b.j() { // from class: com.apple.android.music.common.views.D0
            @Override // p338Q2.AbstractC4721b.j
            /* JADX INFO: renamed from: a */
            public final void mo7017a(AbstractC4721b abstractC4721b, float f12, float f13) {
                this.f43453a.f43708e.f73978X.setRadius(f12);
            }
        });
        C3926b c3926b3 = new C3926b(c4723d3, null);
        MaskingView maskingView = abstractC22399eg.f73981a0;
        Integer maskHeight = maskingView.getMaskHeight();
        C4722c c4722c4 = new C4722c(maskHeight != null ? maskHeight.intValue() : 0);
        Drawable drawableMask = maskingView.getDrawableMask();
        C4724e c4724e4 = new C4724e(drawableMask != null ? drawableMask.getIntrinsicHeight() : 0.0f);
        c4724e4.m7020a(0.6f);
        c4724e4.m7021b(450.0f);
        C4723d c4723d4 = new C4723d(c4722c4);
        c4723d4.f15823a = 0.0f;
        c4723d4.f15830h = 0.0f;
        c4723d4.f15839s = c4724e4;
        c4723d4.m7012b(new AbstractC4721b.j() { // from class: com.apple.android.music.common.views.E0
            @Override // p338Q2.AbstractC4721b.j
            /* JADX INFO: renamed from: a */
            public final void mo7017a(AbstractC4721b abstractC4721b, float f12, float f13) {
                MaskingView maskingView2 = this.f43476a.f43708e.f73981a0;
                maskingView2.setMaskWidth(Integer.valueOf(C22829a.m29134b(f12)));
                maskingView2.setMaskHeight(Integer.valueOf(C22829a.m29134b(f12)));
            }
        });
        C3926b c3926b4 = new C3926b(c4723d4, null);
        C4722c c4722c5 = new C4722c(0.0f);
        C4724e c4724e5 = new C4724e(1.0f);
        c4724e5.m7020a(1.0f);
        c4724e5.m7021b(750.0f);
        C4723d c4723d5 = new C4723d(c4722c5);
        c4723d5.f15832j = 0.00390625f;
        c4723d5.f15823a = 0.0f;
        c4723d5.f15830h = 0.0f;
        c4723d5.f15829g = 1.0f;
        c4723d5.f15839s = c4724e5;
        c4723d5.m7012b(new C12084I0(vocalAttenuationControl));
        return C10076o.m14392v(c3926b2, c3926b, c3926b3, c3926b4, new C3926b(c4723d5, null));
    }

    /* JADX INFO: renamed from: g */
    public static final List m16181g(VocalAttenuationControl vocalAttenuationControl, boolean z10) {
        vocalAttenuationControl.getClass();
        C4722c c4722c = new C4722c(0.0f);
        C4724e c4724e = new C4724e(1.0f);
        c4724e.m7020a(1.0f);
        c4724e.m7021b(750.0f);
        C4723d c4723d = new C4723d(c4722c);
        c4723d.f15832j = 0.00390625f;
        c4723d.f15823a = 0.0f;
        c4723d.f15830h = 0.0f;
        c4723d.f15829g = 1.0f;
        c4723d.f15839s = c4724e;
        c4723d.m7012b(new C12086J0(vocalAttenuationControl, z10));
        C3926b c3926b = new C3926b(c4723d, null);
        float f10 = z10 ? 1.0f : 0.0f;
        C4724e c4724e2 = new C4724e(z10 ? 0.0f : 1.0f);
        c4724e2.m7020a(1.0f);
        c4724e2.m7021b(750.0f);
        AbstractC22399eg abstractC22399eg = vocalAttenuationControl.f43708e;
        ImageView imageView = abstractC22399eg.f73980Z;
        AbstractC4721b.a aVar = AbstractC4721b.f15822r;
        C4723d c4723d2 = new C4723d(aVar, imageView);
        c4723d2.f15830h = 0.0f;
        c4723d2.f15829g = 1.0f;
        c4723d2.f15839s = c4724e2;
        c4723d2.f15824b = f10;
        c4723d2.f15825c = true;
        C3926b c3926b2 = new C3926b(c4723d2, null);
        float f11 = z10 ? 0.0f : 1.0f;
        C4724e c4724e3 = new C4724e(z10 ? 1.0f : 0.0f);
        c4724e3.m7020a(1.0f);
        c4724e3.m7021b(750.0f);
        C4723d c4723d3 = new C4723d(aVar, abstractC22399eg.f73981a0);
        c4723d3.f15830h = 0.0f;
        c4723d3.f15829g = 1.0f;
        c4723d3.f15839s = c4724e3;
        c4723d3.f15824b = f11;
        c4723d3.f15825c = true;
        return C10076o.m14390t(c3926b, c3926b2, new C3926b(c4723d3, null));
    }

    /* JADX INFO: renamed from: h */
    public static final C3926b m16182h(final VocalAttenuationControl vocalAttenuationControl, float f10) {
        C4722c c4722c = new C4722c(vocalAttenuationControl.f43708e.f73978X.getRadius());
        C4724e c4724e = new C4724e(f10);
        c4724e.m7020a(0.86f);
        c4724e.m7021b(350.0f);
        C4723d c4723d = new C4723d(c4722c);
        c4723d.f15823a = 0.0f;
        c4723d.f15830h = 0.0f;
        c4723d.f15839s = c4724e;
        c4723d.m7012b(new AbstractC4721b.j() { // from class: com.apple.android.music.common.views.w0
            @Override // p338Q2.AbstractC4721b.j
            /* JADX INFO: renamed from: a */
            public final void mo7017a(AbstractC4721b abstractC4721b, float f11, float f12) {
                this.f43881a.f43708e.f73978X.setRadius(f11);
            }
        });
        return new C3926b(c4723d, null);
    }

    /* JADX INFO: renamed from: i */
    public static final ArrayList m16183i(VocalAttenuationControl vocalAttenuationControl) {
        vocalAttenuationControl.getClass();
        ArrayList arrayList = new ArrayList();
        C4724e c4724e = new C4724e(1.0f);
        c4724e.m7020a(1.0f);
        c4724e.m7021b(450.0f);
        if (vocalAttenuationControl.getScaleX() != 1.0f) {
            C4723d c4723d = new C4723d(AbstractC4721b.f15817m, vocalAttenuationControl);
            c4723d.f15830h = 0.0f;
            c4723d.f15839s = c4724e;
            c4723d.f15824b = vocalAttenuationControl.getScaleX();
            c4723d.f15825c = true;
            arrayList.add(new C3926b(c4723d, null));
        }
        if (vocalAttenuationControl.getScaleY() == 1.0f) {
            return arrayList;
        }
        C4723d c4723d2 = new C4723d(AbstractC4721b.f15818n, vocalAttenuationControl);
        c4723d2.f15830h = 0.0f;
        c4723d2.f15839s = c4724e;
        c4723d2.f15824b = vocalAttenuationControl.getScaleY();
        c4723d2.f15825c = true;
        arrayList.add(new C3926b(c4723d2, null));
        return arrayList;
    }

    /* JADX INFO: renamed from: j */
    public static final ArrayList m16184j(VocalAttenuationControl vocalAttenuationControl, float f10, float f11, View view, float f12, float f13) {
        vocalAttenuationControl.getClass();
        ArrayList arrayList = new ArrayList();
        AbstractC4721b.d dVar = AbstractC4721b.f15818n;
        AbstractC4721b.c cVar = AbstractC4721b.f15817m;
        if (f10 != f11) {
            C4724e c4724e = new C4724e(f11);
            c4724e.m7020a(0.48f);
            c4724e.m7021b(1000.0f);
            C4723d c4723d = new C4723d(cVar, vocalAttenuationControl);
            c4723d.f15830h = 0.0f;
            c4723d.f15839s = c4724e;
            c4723d.f15824b = f10;
            c4723d.f15825c = true;
            C3926b c3926b = new C3926b(c4723d, null);
            C4723d c4723d2 = new C4723d(dVar, vocalAttenuationControl);
            c4723d2.f15830h = 0.0f;
            c4723d2.f15839s = c4724e;
            c4723d2.f15824b = f10;
            c4723d2.f15825c = true;
            C3926b c3926b2 = new C3926b(c4723d2, null);
            arrayList.add(c3926b);
            arrayList.add(c3926b2);
        }
        if (f12 == f13) {
            return arrayList;
        }
        C4724e c4724e2 = new C4724e(f13);
        c4724e2.m7020a(0.48f);
        c4724e2.m7021b(1000.0f);
        C4723d c4723d3 = new C4723d(cVar, view);
        c4723d3.f15830h = 0.0f;
        c4723d3.f15839s = c4724e2;
        c4723d3.f15824b = f12;
        c4723d3.f15825c = true;
        C3926b c3926b3 = new C3926b(c4723d3, null);
        C4723d c4723d4 = new C4723d(dVar, view);
        c4723d4.f15830h = 0.0f;
        c4723d4.f15839s = c4724e2;
        c4723d4.f15824b = f12;
        c4723d4.f15825c = true;
        C3926b c3926b4 = new C3926b(c4723d4, null);
        arrayList.add(c3926b3);
        arrayList.add(c3926b4);
        return arrayList;
    }

    /* JADX INFO: renamed from: k */
    public static final void m16185k(VocalAttenuationControl vocalAttenuationControl) {
        if (vocalAttenuationControl.f43714l || !vocalAttenuationControl.isDraggingExpandCollapseComplete) {
            return;
        }
        if (vocalAttenuationControl.lifecycleOwner != null) {
            vocalAttenuationControl.f43714l = true;
            vocalAttenuationControl.setDraggingExpandCollapseComplete(false);
            vocalAttenuationControl.setAccessibilityLiveRegion(1);
            vocalAttenuationControl.setContentDescription(vocalAttenuationControl.getResources().getString(R.string.ax_va_control_on_percent, Integer.valueOf(C22829a.m29134b(vocalAttenuationControl.sliderFraction * 100))));
            InterfaceC12107b interfaceC12107b = vocalAttenuationControl.onStateTransitionListener;
            if (interfaceC12107b != null) {
                ((C13761V) interfaceC12107b).m17431b(EnumC12109d.DRAGGING, EnumC12109d.f43717ON);
            }
            InterfaceC12108c interfaceC12108c = vocalAttenuationControl.onTouchStateListener;
            if (interfaceC12108c != null) {
                ((C13760U) interfaceC12108c).m17428a(EnumC12109d.DRAGGING);
            }
        }
        InterfaceC9131C interfaceC9131C = vocalAttenuationControl.lifecycleOwner;
        if (interfaceC9131C != null) {
            C4101g.m6221c(C0911a.m1575g(interfaceC9131C), null, null, new C12090L0(vocalAttenuationControl, null), 3).mo6129G(new C5916N2(vocalAttenuationControl, 5));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setDraggingExpandCollapseComplete(boolean z10) {
        if (this.isDraggingExpandCollapseComplete != z10) {
            this.isDraggingExpandCollapseComplete = z10;
            this.f43716y.setValue(Boolean.valueOf(z10));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setSliderFraction(float f10) {
        if (this.sliderFraction == f10) {
            return;
        }
        this.sliderFraction = f10;
        this.f43709f.setColors(m16188n(this.f43714l));
    }

    public final InterfaceC9131C getLifecycleOwner() {
        return this.lifecycleOwner;
    }

    public final InterfaceC12106a getOnSliderChangedListener() {
        return this.onSliderChangedListener;
    }

    public final InterfaceC12107b getOnStateTransitionListener() {
        return this.onStateTransitionListener;
    }

    public final InterfaceC12108c getOnTouchStateListener() {
        return this.onTouchStateListener;
    }

    public final float getRadius() {
        return this.f43708e.f73978X.getRadius();
    }

    /* JADX INFO: renamed from: getSliderValue, reason: from getter */
    public final float getSliderFraction() {
        return this.sliderFraction;
    }

    /* JADX INFO: renamed from: n */
    public final int[] m16188n(boolean z10) {
        float f10 = this.sliderFraction;
        int iM29134b = 2;
        int i10 = (f10 == 0.0f || f10 == 1.0f) ? 2 : z10 ? f43688W : f43687V;
        if (f10 == 0.0f) {
            iM29134b = 0;
        } else if (f10 != 1.0f) {
            iM29134b = C22829a.m29134b(i10 * f10);
        }
        int[] iArr = new int[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            iArr[i11] = i11 < iM29134b ? z10 ? -1 : f43685T : f43686U;
        }
        return iArr;
    }

    /* JADX INFO: renamed from: o */
    public final void m16189o() {
        setOnClickListener(new ViewOnClickListenerC11803k(this, 1));
        setOnTouchListener(new ViewOnTouchListenerC12110e());
    }

    /* JADX INFO: renamed from: p */
    public final InterfaceC4124r0 m16190p() {
        InterfaceC9131C interfaceC9131C = this.lifecycleOwner;
        if (interfaceC9131C == null) {
            return null;
        }
        C4059J0 c4059j0M6221c = C4101g.m6221c(C0911a.m1575g(interfaceC9131C), null, null, new C12114i(2, null), 3);
        c4059j0M6221c.mo6129G(new C10065d(this, 2));
        return c4059j0M6221c;
    }

    /* JADX INFO: renamed from: q */
    public final void m16191q(boolean z10) {
        InterfaceC12108c interfaceC12108c;
        if (this.lifecycleOwner != null) {
            AbstractC22399eg abstractC22399eg = this.f43708e;
            abstractC22399eg.f73981a0.setActivated(false);
            abstractC22399eg.f73980Z.setActivated(false);
            InterfaceC4124r0 interfaceC4124r0 = this.f43703Q;
            if (interfaceC4124r0 != null) {
                C2460I.m3873a(interfaceC4124r0, "Transitioning to OFF state; cancel the previous auto-off task");
            }
            this.f43703Q = null;
            setContentDescription(getResources().getString(R.string.ax_va_control_off));
            InterfaceC12107b interfaceC12107b = this.onStateTransitionListener;
            if (interfaceC12107b != null) {
                ((C13761V) interfaceC12107b).m17431b(EnumC12109d.OFF, EnumC12109d.f43717ON);
            }
            if (z10 && (interfaceC12108c = this.onTouchStateListener) != null) {
                ((C13760U) interfaceC12108c).m17428a(EnumC12109d.OFF);
            }
        }
        InterfaceC9131C interfaceC9131C = this.lifecycleOwner;
        if (interfaceC9131C != null) {
            C4101g.m6221c(C0911a.m1575g(interfaceC9131C), null, null, new C12115j(null), 3).mo6129G(new C2951F(this, 2));
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m16192r(boolean z10) {
        InterfaceC12108c interfaceC12108c;
        if (this.lifecycleOwner != null) {
            AbstractC22399eg abstractC22399eg = this.f43708e;
            abstractC22399eg.f73980Z.setActivated(false);
            abstractC22399eg.f73981a0.setActivated(false);
            setContentDescription(getResources().getString(R.string.ax_va_control_on));
            InterfaceC12107b interfaceC12107b = this.onStateTransitionListener;
            if (interfaceC12107b != null) {
                ((C13761V) interfaceC12107b).m17431b(EnumC12109d.f43717ON, EnumC12109d.OFF);
            }
            if (z10 && (interfaceC12108c = this.onTouchStateListener) != null) {
                ((C13760U) interfaceC12108c).m17428a(EnumC12109d.f43717ON);
            }
        }
        InterfaceC9131C interfaceC9131C = this.lifecycleOwner;
        if (interfaceC9131C != null) {
            C4101g.m6221c(C0911a.m1575g(interfaceC9131C), null, null, new C12116k(null), 3).mo6129G(new C7958i(this, 6));
        }
    }

    public final void setLifecycleOwner(InterfaceC9131C interfaceC9131C) {
        this.lifecycleOwner = interfaceC9131C;
        if (interfaceC9131C != null) {
            this.f43701L = new C15531V0(new C19964F(), C0911a.m1575g(interfaceC9131C), 300L, new C5017n(this, 5));
        }
    }

    public final void setOnSliderChangedListener(InterfaceC12106a interfaceC12106a) {
        this.onSliderChangedListener = interfaceC12106a;
    }

    public final void setOnStateTransitionListener(InterfaceC12107b interfaceC12107b) {
        this.onStateTransitionListener = interfaceC12107b;
    }

    public final void setOnTouchStateListener(InterfaceC12108c interfaceC12108c) {
        this.onTouchStateListener = interfaceC12108c;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VocalAttenuationControl(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C19981l.m26525g(context, "context");
        this.f43710g = -2;
        this.f43711h = -2;
        this.isDraggingExpandCollapseComplete = true;
        this.f43716y = new MutableLiveData<>();
        this.sliderFraction = 1.0f;
        float f10 = 1;
        this.f43712j = (f43697i0 / ((f43694f0 + getPaddingTop()) + getPaddingBottom())) + f10;
        this.f43713k = (f43698j0 / ((f43695g0 + getPaddingLeft()) + getPaddingRight())) + f10;
        AbstractC22399eg abstractC22399eg = (AbstractC22399eg) C8878g.m11715d(LayoutInflater.from(getContext()), R.layout.view_vocal_attenuation, this, true, C8878g.f31039b);
        this.f43708e = abstractC22399eg;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.mutate();
        gradientDrawable.setGradientType(0);
        gradientDrawable.setOrientation(GradientDrawable.Orientation.BOTTOM_TOP);
        gradientDrawable.setColors(m16188n(false));
        abstractC22399eg.f73981a0.setBackground(gradientDrawable);
        this.f43709f = gradientDrawable;
        m16189o();
        ConstraintLayout imageContainer = abstractC22399eg.f73979Y;
        C19981l.m26524f(imageContainer, "imageContainer");
        if (imageContainer.isLaidOut() && !imageContainer.isLayoutRequested()) {
            this.f43710g = imageContainer.getWidth();
            this.f43711h = imageContainer.getHeight();
        } else {
            imageContainer.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC12112g());
        }
        setContentDescription(getResources().getString(R.string.ax_va_control_off));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VocalAttenuationControl(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C19981l.m26525g(context, "context");
        this.f43710g = -2;
        this.f43711h = -2;
        this.isDraggingExpandCollapseComplete = true;
        this.f43716y = new MutableLiveData<>();
        this.sliderFraction = 1.0f;
        float f10 = 1;
        this.f43712j = (f43697i0 / ((f43694f0 + getPaddingTop()) + getPaddingBottom())) + f10;
        this.f43713k = (f43698j0 / ((f43695g0 + getPaddingLeft()) + getPaddingRight())) + f10;
        AbstractC22399eg abstractC22399eg = (AbstractC22399eg) C8878g.m11715d(LayoutInflater.from(getContext()), R.layout.view_vocal_attenuation, this, true, C8878g.f31039b);
        this.f43708e = abstractC22399eg;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.mutate();
        gradientDrawable.setGradientType(0);
        gradientDrawable.setOrientation(GradientDrawable.Orientation.BOTTOM_TOP);
        gradientDrawable.setColors(m16188n(false));
        abstractC22399eg.f73981a0.setBackground(gradientDrawable);
        this.f43709f = gradientDrawable;
        m16189o();
        ConstraintLayout imageContainer = abstractC22399eg.f73979Y;
        C19981l.m26524f(imageContainer, "imageContainer");
        if (imageContainer.isLaidOut() && !imageContainer.isLayoutRequested()) {
            this.f43710g = imageContainer.getWidth();
            this.f43711h = imageContainer.getHeight();
        } else {
            imageContainer.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC12113h());
        }
        setContentDescription(getResources().getString(R.string.ax_va_control_off));
    }
}
