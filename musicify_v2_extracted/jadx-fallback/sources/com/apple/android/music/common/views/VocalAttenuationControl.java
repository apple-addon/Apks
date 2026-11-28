package com.apple.android.music.common.views;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001:\u0004\u0012\u001a\"*B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u000eR.\u0010\u0018\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010 \u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010(\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R$\u00100\u001a\u0004\u0018\u00010)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R$\u00106\u001a\u0002012\u0006\u0010\u0011\u001a\u0002018\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b2\u00103\"\u0004\b4\u00105R$\u0010;\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\f8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b7\u00108\"\u0004\b9\u0010:¨\u0006<"}, d2 = {"Lcom/apple/android/music/common/views/VocalAttenuationControl;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "getSliderValue", "()F", "getRadius", "Landroidx/lifecycle/C;", "value", "a", "Landroidx/lifecycle/C;", "getLifecycleOwner", "()Landroidx/lifecycle/C;", "setLifecycleOwner", "(Landroidx/lifecycle/C;)V", "lifecycleOwner", "Lcom/apple/android/music/common/views/VocalAttenuationControl$b;", "b", "Lcom/apple/android/music/common/views/VocalAttenuationControl$b;", "getOnStateTransitionListener", "()Lcom/apple/android/music/common/views/VocalAttenuationControl$b;", "setOnStateTransitionListener", "(Lcom/apple/android/music/common/views/VocalAttenuationControl$b;)V", "onStateTransitionListener", "Lcom/apple/android/music/common/views/VocalAttenuationControl$c;", "c", "Lcom/apple/android/music/common/views/VocalAttenuationControl$c;", "getOnTouchStateListener", "()Lcom/apple/android/music/common/views/VocalAttenuationControl$c;", "setOnTouchStateListener", "(Lcom/apple/android/music/common/views/VocalAttenuationControl$c;)V", "onTouchStateListener", "Lcom/apple/android/music/common/views/VocalAttenuationControl$a;", "d", "Lcom/apple/android/music/common/views/VocalAttenuationControl$a;", "getOnSliderChangedListener", "()Lcom/apple/android/music/common/views/VocalAttenuationControl$a;", "setOnSliderChangedListener", "(Lcom/apple/android/music/common/views/VocalAttenuationControl$a;)V", "onSliderChangedListener", "", "x", "Z", "setDraggingExpandCollapseComplete", "(Z)V", "isDraggingExpandCollapseComplete", "H", "F", "setSliderFraction", "(F)V", "sliderFraction", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VocalAttenuationControl extends android.widget.FrameLayout {

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public static final int f42483T = 0;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final int f42484U = 0;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public static final int f42485V = 0;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final int f42486W = 0;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final float f42487a0 = 0.0f;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final float f42488b0 = 0.0f;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final float f42489c0 = 0.0f;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final float f42490d0 = 0.0f;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final float f42491e0 = 0.0f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final float f42492f0 = 0.0f;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final float f42493g0 = 0.0f;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final float f42494h0 = 0.0f;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final float f42495i0 = 0.0f;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final float f42496j0 = 0.0f;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final float f42497k0 = 0.0f;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public float f42498H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public com.apple.android.music.utils.V0 f42499L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f42500M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public Nj.InterfaceC1721r0 f42501Q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.lifecycle.C f42502a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.apple.android.music.common.views.VocalAttenuationControl.b f42503b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.apple.android.music.common.views.VocalAttenuationControl.c f42504c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.apple.android.music.common.views.VocalAttenuationControl.a f42505d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p338q8.eg f42506e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final android.graphics.drawable.GradientDrawable f42507f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f42508g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f42509h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f42510j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f42511k;
    public boolean l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f42512x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final androidx.lifecycle.MutableLiveData<java.lang.Boolean> f42513y;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface c {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum d extends java.lang.Enum<com.apple.android.music.common.views.VocalAttenuationControl.d> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.android.music.common.views.VocalAttenuationControl.d[] $VALUES = null;
        public static final com.apple.android.music.common.views.VocalAttenuationControl.d DRAGGING = null;
        public static final com.apple.android.music.common.views.VocalAttenuationControl.d OFF = null;
        public static final com.apple.android.music.common.views.VocalAttenuationControl.d ON = null;

        static {
                com.apple.android.music.common.views.VocalAttenuationControl$d r0 = new com.apple.android.music.common.views.VocalAttenuationControl$d
                java.lang.String r1 = "OFF"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.android.music.common.views.VocalAttenuationControl.d.OFF = r0
                com.apple.android.music.common.views.VocalAttenuationControl$d r1 = new com.apple.android.music.common.views.VocalAttenuationControl$d
                java.lang.String r2 = "ON"
                r3 = 1
                r1.<init>(r2, r3)
                com.apple.android.music.common.views.VocalAttenuationControl.d.ON = r1
                com.apple.android.music.common.views.VocalAttenuationControl$d r2 = new com.apple.android.music.common.views.VocalAttenuationControl$d
                java.lang.String r3 = "DRAGGING"
                r4 = 2
                r2.<init>(r3, r4)
                com.apple.android.music.common.views.VocalAttenuationControl.d.DRAGGING = r2
                com.apple.android.music.common.views.VocalAttenuationControl$d[] r0 = new com.apple.android.music.common.views.VocalAttenuationControl.d[]{r0, r1, r2}
                com.apple.android.music.common.views.VocalAttenuationControl.d.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.android.music.common.views.VocalAttenuationControl.d.$ENTRIES = r0
                return
        }

        public d() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static com.apple.android.music.common.views.VocalAttenuationControl.d valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.common.views.VocalAttenuationControl$d> r0 = com.apple.android.music.common.views.VocalAttenuationControl.d.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.common.views.VocalAttenuationControl$d r1 = (com.apple.android.music.common.views.VocalAttenuationControl.d) r1
                return r1
        }

        public static com.apple.android.music.common.views.VocalAttenuationControl.d[] values() {
                com.apple.android.music.common.views.VocalAttenuationControl$d[] r0 = com.apple.android.music.common.views.VocalAttenuationControl.d.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.common.views.VocalAttenuationControl$d[] r0 = (com.apple.android.music.common.views.VocalAttenuationControl.d[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends android.view.GestureDetector.SimpleOnGestureListener implements android.view.View.OnTouchListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public kotlin.Pair<java.lang.Float, java.lang.Float> f42514a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final android.view.GestureDetector f42515b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.views.VocalAttenuationControl f42516c;

        public e(com.apple.android.music.common.views.VocalAttenuationControl r3) {
                r2 = this;
                r2.f42516c = r3
                r2.<init>()
                kotlin.Pair r0 = new kotlin.Pair
                r1 = 2143289344(0x7fc00000, float:NaN)
                java.lang.Float r1 = java.lang.Float.valueOf(r1)
                r0.<init>(r1, r1)
                r2.f42514a = r0
                android.view.GestureDetector r0 = new android.view.GestureDetector
                android.content.Context r3 = r3.getContext()
                r0.<init>(r3, r2)
                r3 = 0
                r0.setIsLongpressEnabled(r3)
                r2.f42515b = r0
                return
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public final boolean onDoubleTap(android.view.MotionEvent r1) {
                r0 = this;
                java.lang.String r0 = "e"
                kotlin.jvm.internal.l.g(r1, r0)
                r0 = 1
                return r0
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public final boolean onDoubleTapEvent(android.view.MotionEvent r1) {
                r0 = this;
                java.lang.String r0 = "e"
                kotlin.jvm.internal.l.g(r1, r0)
                r0 = 1
                return r0
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onDown(android.view.MotionEvent r1) {
                r0 = this;
                java.lang.String r0 = "e"
                kotlin.jvm.internal.l.g(r1, r0)
                r0 = 1
                return r0
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onFling(android.view.MotionEvent r1, android.view.MotionEvent r2, float r3, float r4) {
                r0 = this;
                java.lang.String r0 = "e2"
                kotlin.jvm.internal.l.g(r2, r0)
                r0 = 1
                return r0
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onScroll(android.view.MotionEvent r3, android.view.MotionEvent r4, float r5, float r6) {
                r2 = this;
                java.lang.String r3 = "e2"
                kotlin.jvm.internal.l.g(r4, r3)
                com.apple.android.music.common.views.VocalAttenuationControl r3 = r2.f42516c
                q8.eg r5 = r3.f42506e
                com.apple.android.music.common.views.MaskingView r5 = r5.f72273a0
                int r5 = r5.getVisibility()
                if (r5 != 0) goto L109
                q8.eg r5 = r3.f42506e
                com.apple.android.music.common.views.MaskingView r5 = r5.f72273a0
                boolean r5 = r5.isActivated()
                if (r5 == 0) goto L109
                boolean r5 = r3.l
                if (r5 != 0) goto L24
                com.apple.android.music.common.views.VocalAttenuationControl.k(r3)
                goto L109
            L24:
                boolean r5 = r3.f42512x
                if (r5 == 0) goto L109
                float r4 = r4.getY()
                int r5 = r3.getPaddingTop()
                float r5 = (float) r5
                float r4 = r4 - r5
                kotlin.Pair<java.lang.Float, java.lang.Float> r5 = r2.f42514a
                java.lang.Object r5 = r5.getFirst()
                java.lang.Number r5 = (java.lang.Number) r5
                float r5 = r5.floatValue()
                boolean r5 = java.lang.Float.isNaN(r5)
                if (r5 == 0) goto L6a
                kotlin.Pair<java.lang.Float, java.lang.Float> r5 = r2.f42514a
                java.lang.Object r5 = r5.getSecond()
                java.lang.Number r5 = (java.lang.Number) r5
                float r5 = r5.floatValue()
                boolean r5 = java.lang.Float.isNaN(r5)
                if (r5 == 0) goto L6a
                kotlin.Pair r5 = new kotlin.Pair
                java.lang.Float r6 = java.lang.Float.valueOf(r4)
                float r0 = r3.f42498H
                float r1 = com.apple.android.music.common.views.VocalAttenuationControl.f42492f0
                float r0 = r0 * r1
                java.lang.Float r0 = java.lang.Float.valueOf(r0)
                r5.<init>(r6, r0)
                r2.f42514a = r5
            L6a:
                kotlin.Pair<java.lang.Float, java.lang.Float> r5 = r2.f42514a
                java.lang.Object r5 = r5.getFirst()
                java.lang.Number r5 = (java.lang.Number) r5
                float r5 = r5.floatValue()
                boolean r5 = java.lang.Float.isNaN(r5)
                r6 = 0
                if (r5 != 0) goto Lbc
                float r5 = r3.f42498H
                float r0 = com.apple.android.music.common.views.VocalAttenuationControl.f42497k0
                int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
                if (r0 != 0) goto L8b
                float r0 = com.apple.android.music.common.views.VocalAttenuationControl.f42492f0
                int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
                if (r0 > 0) goto Lbc
            L8b:
                r0 = 1065353216(0x3f800000, float:1.0)
                int r5 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
                if (r5 != 0) goto L96
                int r5 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                if (r5 >= 0) goto L96
                goto Lbc
            L96:
                kotlin.Pair<java.lang.Float, java.lang.Float> r2 = r2.f42514a
                java.lang.Object r5 = r2.component1()
                java.lang.Number r5 = (java.lang.Number) r5
                float r5 = r5.floatValue()
                java.lang.Object r2 = r2.component2()
                java.lang.Number r2 = (java.lang.Number) r2
                float r2 = r2.floatValue()
                float r4 = r4 - r5
                float r2 = r2 - r4
                int r4 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
                if (r4 >= 0) goto Lb3
                goto Lb4
            Lb3:
                r6 = r2
            Lb4:
                float r2 = com.apple.android.music.common.views.VocalAttenuationControl.f42492f0
                int r4 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
                if (r4 <= 0) goto Lef
                r6 = r2
                goto Lef
            Lbc:
                kotlin.Pair<java.lang.Float, java.lang.Float> r5 = r2.f42514a
                java.lang.Object r5 = r5.getFirst()
                java.lang.Number r5 = (java.lang.Number) r5
                float r5 = r5.floatValue()
                boolean r5 = java.lang.Float.isNaN(r5)
                if (r5 != 0) goto Le1
                kotlin.Pair r5 = new kotlin.Pair
                r0 = 2143289344(0x7fc00000, float:NaN)
                java.lang.Float r0 = java.lang.Float.valueOf(r0)
                kotlin.Pair<java.lang.Float, java.lang.Float> r1 = r2.f42514a
                java.lang.Object r1 = r1.getSecond()
                r5.<init>(r0, r1)
                r2.f42514a = r5
            Le1:
                int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                if (r2 >= 0) goto Le6
                r4 = r6
            Le6:
                float r2 = com.apple.android.music.common.views.VocalAttenuationControl.f42492f0
                int r5 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
                if (r5 <= 0) goto Led
                r4 = r2
            Led:
                float r6 = r2 - r4
            Lef:
                float r2 = com.apple.android.music.common.views.VocalAttenuationControl.f42492f0
                float r6 = r6 / r2
                float r2 = com.apple.android.music.common.views.VocalAttenuationControl.f42497k0
                int r4 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
                if (r4 >= 0) goto Lf9
                r6 = r2
            Lf9:
                com.apple.android.music.common.views.VocalAttenuationControl.m(r3, r6)
                float r2 = r3.f42498H
                com.apple.android.music.utils.V0 r3 = r3.f42499L
                if (r3 == 0) goto L109
                java.lang.Float r2 = java.lang.Float.valueOf(r2)
                r3.invoke(r2)
            L109:
                r2 = 1
                return r2
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final void onShowPress(android.view.MotionEvent r2) {
                r1 = this;
                java.lang.String r0 = "e"
                kotlin.jvm.internal.l.g(r2, r0)
                int r2 = com.apple.android.music.common.views.VocalAttenuationControl.f42483T
                com.apple.android.music.common.views.VocalAttenuationControl r1 = r1.f42516c
                boolean r2 = r1.l
                if (r2 != 0) goto L22
                q8.eg r2 = r1.f42506e
                com.apple.android.music.common.views.MaskingView r0 = r2.f72273a0
                int r0 = r0.getVisibility()
                if (r0 != 0) goto L22
                com.apple.android.music.common.views.MaskingView r2 = r2.f72273a0
                boolean r2 = r2.isActivated()
                if (r2 == 0) goto L22
                com.apple.android.music.common.views.VocalAttenuationControl.k(r1)
            L22:
                return
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onSingleTapUp(android.view.MotionEvent r2) {
                r1 = this;
                java.lang.String r0 = "e"
                kotlin.jvm.internal.l.g(r2, r0)
                int r2 = com.apple.android.music.common.views.VocalAttenuationControl.f42483T
                com.apple.android.music.common.views.VocalAttenuationControl r1 = r1.f42516c
                boolean r2 = r1.f42512x
                if (r2 == 0) goto L10
                r1.performClick()
            L10:
                r1 = 1
                return r1
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(android.view.View r6, android.view.MotionEvent r7) {
                r5 = this;
                r0 = 3
                java.lang.String r1 = "v"
                kotlin.jvm.internal.l.g(r6, r1)
                java.lang.String r6 = "event"
                kotlin.jvm.internal.l.g(r7, r6)
                com.apple.android.music.common.views.VocalAttenuationControl r6 = r5.f42516c
                q8.eg r1 = r6.f42506e
                com.apple.android.music.common.views.MaskingView r1 = r1.f72273a0
                boolean r1 = r1.isActivated()
                q8.eg r2 = r6.f42506e
                r3 = 1
                if (r1 == 0) goto L22
                com.apple.android.music.common.views.MaskingView r1 = r2.f72273a0
                int r1 = r1.getVisibility()
                if (r1 == 0) goto L34
            L22:
                android.widget.ImageView r1 = r2.f72272Z
                boolean r1 = r1.isActivated()
                if (r1 == 0) goto Ld4
                android.widget.ImageView r1 = r2.f72272Z
                int r1 = r1.getVisibility()
                if (r1 == 0) goto L34
                goto Ld4
            L34:
                com.apple.android.music.common.views.MaskingView r1 = r2.f72273a0
                int r1 = r1.getVisibility()
                if (r1 != 0) goto Lcd
                com.apple.android.music.common.views.MaskingView r1 = r2.f72273a0
                boolean r1 = r1.isActivated()
                if (r1 == 0) goto Lcd
                boolean r1 = r6.l
                r2 = 0
                if (r1 == 0) goto Lc2
                int r1 = r7.getActionMasked()
                if (r1 == r3) goto L55
                int r1 = r7.getActionMasked()
                if (r1 != r0) goto Lc2
            L55:
                int r1 = com.apple.android.music.common.views.VocalAttenuationControl.f42483T
                float r1 = r6.f42498H
                r3 = 1065353216(0x3f800000, float:1.0)
                int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                if (r1 >= 0) goto L83
                androidx.lifecycle.C r1 = r6.f42502a
                if (r1 == 0) goto L78
                androidx.lifecycle.x r1 = E.a.g(r1)
                com.apple.android.music.common.views.H0 r3 = new com.apple.android.music.common.views.H0
                r3.<init>(r6, r2)
                Nj.J0 r1 = Nj.C1699g.c(r1, r2, r2, r3, r0)
                E8.a r2 = new E8.a
                r2.<init>(r6, r0)
                r1.G(r2)
            L78:
                boolean r0 = r6.f42500M
                if (r0 == 0) goto Lb0
                Nj.r0 r0 = r6.p()
                r6.f42501Q = r0
                goto Lb0
            L83:
                kotlin.Pair<java.lang.Float, java.lang.Float> r1 = r5.f42514a
                java.lang.Object r1 = r1.getSecond()
                java.lang.Number r1 = (java.lang.Number) r1
                float r1 = r1.floatValue()
                float r3 = com.apple.android.music.common.views.VocalAttenuationControl.f42492f0
                float r1 = r1 / r3
                java.lang.Float r1 = java.lang.Float.valueOf(r1)
                androidx.lifecycle.C r3 = r6.f42502a
                if (r3 == 0) goto Lb0
                androidx.lifecycle.x r3 = E.a.g(r3)
                com.apple.android.music.common.views.M0 r4 = new com.apple.android.music.common.views.M0
                r4.<init>(r6, r2)
                Nj.J0 r0 = Nj.C1699g.c(r3, r2, r2, r4, r0)
                K.I r2 = new K.I
                r3 = 4
                r2.<init>(r6, r3, r1)
                r0.G(r2)
            Lb0:
                kotlin.Pair r6 = new kotlin.Pair
                r0 = 2143289344(0x7fc00000, float:NaN)
                java.lang.Float r1 = java.lang.Float.valueOf(r0)
                java.lang.Float r0 = java.lang.Float.valueOf(r0)
                r6.<init>(r1, r0)
                r5.f42514a = r6
                goto Lcd
            Lc2:
                Nj.r0 r0 = r6.f42501Q
                if (r0 == 0) goto Lcb
                java.lang.String r1 = "vocalOn touch: User touch activity detected again; cancel the previous auto-off task"
                J3.I.a(r0, r1)
            Lcb:
                r6.f42501Q = r2
            Lcd:
                android.view.GestureDetector r5 = r5.f42515b
                boolean r5 = r5.onTouchEvent(r7)
                return r5
            Ld4:
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements android.view.View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.views.VocalAttenuationControl f42517a;

        public f(com.apple.android.music.common.views.VocalAttenuationControl r1) {
                r0 = this;
                r0.<init>()
                r0.f42517a = r1
                return
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(android.view.View r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
                r0 = this;
                r1.removeOnLayoutChangeListener(r0)
                int r2 = r1.getWidth()
                com.apple.android.music.common.views.VocalAttenuationControl r0 = r0.f42517a
                r0.f42508g = r2
                int r1 = r1.getHeight()
                r0.f42509h = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g implements android.view.View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.views.VocalAttenuationControl f42518a;

        public g(com.apple.android.music.common.views.VocalAttenuationControl r1) {
                r0 = this;
                r0.<init>()
                r0.f42518a = r1
                return
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(android.view.View r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
                r0 = this;
                r1.removeOnLayoutChangeListener(r0)
                int r2 = r1.getWidth()
                com.apple.android.music.common.views.VocalAttenuationControl r0 = r0.f42518a
                r0.f42508g = r2
                int r1 = r1.getHeight()
                r0.f42509h = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h implements android.view.View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.views.VocalAttenuationControl f42519a;

        public h(com.apple.android.music.common.views.VocalAttenuationControl r1) {
                r0 = this;
                r0.<init>()
                r0.f42519a = r1
                return
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(android.view.View r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
                r0 = this;
                r1.removeOnLayoutChangeListener(r0)
                int r2 = r1.getWidth()
                com.apple.android.music.common.views.VocalAttenuationControl r0 = r0.f42519a
                r0.f42508g = r2
                int r1 = r1.getHeight()
                r0.f42509h = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.views.VocalAttenuationControl$startAutoOffTimer$1", f = "VocalAttenuationControl.kt", l = {1254}, m = "invokeSuspend")
    public static final class i extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42520a;

        public i() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.common.views.VocalAttenuationControl$i r0 = new com.apple.android.music.common.views.VocalAttenuationControl$i
                r1 = 2
                r0.<init>(r1, r2)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.views.VocalAttenuationControl$i r0 = (com.apple.android.music.common.views.VocalAttenuationControl.i) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f42520a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L24
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                r3.f42520a = r2
                r1 = 480000(0x75300, double:2.371515E-318)
                java.lang.Object r3 = Nj.S.b(r1, r3)
                if (r3 != r0) goto L24
                return r0
            L24:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.views.VocalAttenuationControl$turnOff$1", f = "VocalAttenuationControl.kt", l = {449, 461}, m = "invokeSuspend")
    public static final class j extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42521a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f42522b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.views.VocalAttenuationControl f42523c;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.common.views.VocalAttenuationControl$turnOff$1$3", f = "VocalAttenuationControl.kt", l = {473}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f42524a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.common.views.VocalAttenuationControl f42525b;

            public a(com.apple.android.music.common.views.VocalAttenuationControl r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.views.VocalAttenuationControl.j.a> r2) {
                    r0 = this;
                    r0.f42525b = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                    r0 = this;
                    com.apple.android.music.common.views.VocalAttenuationControl$j$a r1 = new com.apple.android.music.common.views.VocalAttenuationControl$j$a
                    com.apple.android.music.common.views.VocalAttenuationControl r0 = r0.f42525b
                    r1.<init>(r0, r2)
                    return r1
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.android.music.common.views.VocalAttenuationControl$j$a r0 = (com.apple.android.music.common.views.VocalAttenuationControl.j.a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                    r6 = this;
                    r0 = 1
                    fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                    int r2 = r6.f42524a
                    if (r2 == 0) goto L15
                    if (r2 != r0) goto Ld
                    p020ai.r.b(r7)
                    goto L23
                Ld:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L15:
                    p020ai.r.b(r7)
                    r6.f42524a = r0
                    r2 = 100
                    java.lang.Object r7 = Nj.S.b(r2, r6)
                    if (r7 != r1) goto L23
                    return r1
                L23:
                    android.animation.AnimatorSet r7 = new android.animation.AnimatorSet
                    r7.<init>()
                    com.apple.android.music.common.views.VocalAttenuationControl r6 = r6.f42525b
                    q8.eg r1 = r6.f42506e
                    androidx.constraintlayout.widget.ConstraintLayout r1 = r1.f72271Y
                    int r1 = r1.getHeight()
                    int r2 = r6.f42509h
                    int[] r1 = new int[]{r1, r2}
                    android.animation.ValueAnimator r1 = android.animation.ValueAnimator.ofInt(r1)
                    r2 = 750(0x2ee, double:3.705E-321)
                    r1.setDuration(r2)
                    android.view.animation.PathInterpolator r2 = new android.view.animation.PathInterpolator
                    r3 = 0
                    r4 = 1051931443(0x3eb33333, float:0.35)
                    r5 = 1065353216(0x3f800000, float:1.0)
                    r2.<init>(r5, r3, r4, r5)
                    r1.setInterpolator(r2)
                    com.apple.android.music.common.views.x0 r2 = new com.apple.android.music.common.views.x0
                    r2.<init>(r6)
                    r1.addUpdateListener(r2)
                    float r2 = com.apple.android.music.common.views.VocalAttenuationControl.f42487a0
                    N7.b r6 = com.apple.android.music.common.views.VocalAttenuationControl.h(r6, r2)
                    r2 = 2
                    android.animation.Animator[] r2 = new android.animation.Animator[r2]
                    r3 = 0
                    r2[r3] = r1
                    r2[r0] = r6
                    java.util.List r6 = p042bi.o.t(r2)
                    java.util.Collection r6 = (java.util.Collection) r6
                    r7.playTogether(r6)
                    r7.start()
                    kotlin.Unit r6 = kotlin.Unit.f62964a
                    return r6
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.common.views.VocalAttenuationControl$turnOff$1$5", f = "VocalAttenuationControl.kt", l = {490, 509}, m = "invokeSuspend")
        public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f42526a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.common.views.VocalAttenuationControl f42527b;

            /* JADX INFO: compiled from: MusicApp */
            public static final class a extends android.animation.AnimatorListenerAdapter {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ com.apple.android.music.common.views.VocalAttenuationControl f42528a;

                public a(com.apple.android.music.common.views.VocalAttenuationControl r1) {
                        r0 = this;
                        r0.f42528a = r1
                        r0.<init>()
                        return
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(android.animation.Animator r2) {
                        r1 = this;
                        java.lang.String r0 = "animation"
                        kotlin.jvm.internal.l.g(r2, r0)
                        com.apple.android.music.common.views.VocalAttenuationControl r1 = r1.f42528a
                        q8.eg r1 = r1.f42506e
                        com.apple.android.music.common.views.MaskingView r1 = r1.f72273a0
                        r2 = 4
                        r1.setVisibility(r2)
                        return
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(android.animation.Animator r2) {
                        r1 = this;
                        java.lang.String r0 = "animation"
                        kotlin.jvm.internal.l.g(r2, r0)
                        com.apple.android.music.common.views.VocalAttenuationControl r1 = r1.f42528a
                        q8.eg r1 = r1.f42506e
                        android.widget.ImageView r1 = r1.f72272Z
                        r2 = 0
                        r1.setVisibility(r2)
                        return
                }
            }

            public b(com.apple.android.music.common.views.VocalAttenuationControl r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.views.VocalAttenuationControl.j.b> r2) {
                    r0 = this;
                    r0.f42527b = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                    r0 = this;
                    com.apple.android.music.common.views.VocalAttenuationControl$j$b r1 = new com.apple.android.music.common.views.VocalAttenuationControl$j$b
                    com.apple.android.music.common.views.VocalAttenuationControl r0 = r0.f42527b
                    r1.<init>(r0, r2)
                    return r1
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.android.music.common.views.VocalAttenuationControl$j$b r0 = (com.apple.android.music.common.views.VocalAttenuationControl.j.b) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r7) {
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
            }
        }

        public j(com.apple.android.music.common.views.VocalAttenuationControl r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.views.VocalAttenuationControl.j> r2) {
                r0 = this;
                r0.f42523c = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.common.views.VocalAttenuationControl$j r0 = new com.apple.android.music.common.views.VocalAttenuationControl$j
                com.apple.android.music.common.views.VocalAttenuationControl r1 = r1.f42523c
                r0.<init>(r1, r3)
                r0.f42522b = r2
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.views.VocalAttenuationControl$j r0 = (com.apple.android.music.common.views.VocalAttenuationControl.j) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
                r11 = this;
                r0 = 1
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r11.f42521a
                com.apple.android.music.common.views.VocalAttenuationControl r3 = r11.f42523c
                java.lang.String r9 = "vocalOn"
                r10 = 2
                if (r2 == 0) goto L29
                if (r2 == r0) goto L20
                if (r2 != r10) goto L18
                java.lang.Object r11 = r11.f42522b
                Nj.G r11 = (Nj.G) r11
                p020ai.r.b(r12)
                goto L85
            L18:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L20:
                java.lang.Object r2 = r11.f42522b
                Nj.G r2 = (Nj.G) r2
                p020ai.r.b(r12)
                r12 = r2
                goto L5a
            L29:
                p020ai.r.b(r12)
                java.lang.Object r12 = r11.f42522b
                Nj.G r12 = (Nj.G) r12
                q8.eg r2 = r3.f42506e
                com.apple.android.music.common.views.MaskingView r6 = r2.f72273a0
                kotlin.jvm.internal.l.f(r6, r9)
                r4 = 1065353216(0x3f800000, float:1.0)
                r5 = 1064514355(0x3f733333, float:0.95)
                r7 = 1065353216(0x3f800000, float:1.0)
                r8 = 1065353216(0x3f800000, float:1.0)
                java.util.ArrayList r2 = com.apple.android.music.common.views.VocalAttenuationControl.j(r3, r4, r5, r6, r7, r8)
                android.animation.AnimatorSet r4 = new android.animation.AnimatorSet
                r4.<init>()
                r4.playTogether(r2)
                r4.start()
                r11.f42522b = r12
                r11.f42521a = r0
                java.lang.Object r2 = com.apple.android.music.common.views.G.b(r4, r0, r11)
                if (r2 != r1) goto L5a
                goto L83
            L5a:
                q8.eg r2 = r3.f42506e
                com.apple.android.music.common.views.MaskingView r6 = r2.f72273a0
                kotlin.jvm.internal.l.f(r6, r9)
                r4 = 1064514355(0x3f733333, float:0.95)
                r5 = 1065353216(0x3f800000, float:1.0)
                r7 = 1065353216(0x3f800000, float:1.0)
                r8 = 1065353216(0x3f800000, float:1.0)
                java.util.ArrayList r2 = com.apple.android.music.common.views.VocalAttenuationControl.j(r3, r4, r5, r6, r7, r8)
                android.animation.AnimatorSet r4 = new android.animation.AnimatorSet
                r4.<init>()
                r4.playTogether(r2)
                r4.start()
                r11.f42522b = r12
                r11.f42521a = r10
                java.lang.Object r11 = com.apple.android.music.common.views.G.b(r4, r0, r11)
                if (r11 != r1) goto L84
            L83:
                return r1
            L84:
                r11 = r12
            L85:
                int r12 = com.apple.android.music.common.views.VocalAttenuationControl.f42483T
                android.content.Context r12 = r3.getContext()
                android.content.res.Resources r12 = r12.getResources()
                r1 = 2131165745(0x7f070231, float:1.7945716E38)
                float r12 = r12.getDimension(r1)
                Q2.c r1 = new Q2.c
                float r2 = r3.f42498H
                float r2 = r2 * r12
                r1.<init>(r2)
                Q2.e r2 = new Q2.e
                r2.<init>(r12)
                r4 = 1065353216(0x3f800000, float:1.0)
                r2.a(r4)
                r4 = 1132068864(0x437a0000, float:250.0)
                r2.b(r4)
                N7.b r4 = new N7.b
                Q2.d r5 = new Q2.d
                r5.<init>(r1)
                r1 = 0
                r5.f15628a = r1
                r5.f15635h = r1
                r5.f15634g = r12
                r5.f15643s = r2
                com.apple.android.music.common.views.A0 r1 = new com.apple.android.music.common.views.A0
                r1.<init>(r3, r12)
                r5.b(r1)
                r12 = 0
                r4.<init>(r5, r12)
                r4.start()
                com.apple.android.music.common.views.VocalAttenuationControl$j$a r1 = new com.apple.android.music.common.views.VocalAttenuationControl$j$a
                r1.<init>(r3, r12)
                r2 = 3
                Nj.J0 r1 = Nj.C1699g.c(r11, r12, r12, r1, r2)
                Pb.c r4 = new Pb.c
                r4.<init>(r0)
                r1.G(r4)
                com.apple.android.music.common.views.VocalAttenuationControl$j$b r1 = new com.apple.android.music.common.views.VocalAttenuationControl$j$b
                r1.<init>(r3, r12)
                Nj.J0 r11 = Nj.C1699g.c(r11, r12, r12, r1, r2)
                Sa.z r12 = new Sa.z
                r12.<init>(r0)
                r11.G(r12)
                kotlin.Unit r11 = kotlin.Unit.f62964a
                return r11
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.views.VocalAttenuationControl$turnOn$1", f = "VocalAttenuationControl.kt", l = {345}, m = "invokeSuspend")
    public static final class k extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42529a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f42530b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.views.VocalAttenuationControl f42531c;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends android.animation.AnimatorListenerAdapter {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.common.views.VocalAttenuationControl f42532a;

            public a(com.apple.android.music.common.views.VocalAttenuationControl r1) {
                    r0 = this;
                    r0.f42532a = r1
                    r0.<init>()
                    return
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(android.animation.Animator r2) {
                    r1 = this;
                    java.lang.String r0 = "animation"
                    kotlin.jvm.internal.l.g(r2, r0)
                    com.apple.android.music.common.views.VocalAttenuationControl r1 = r1.f42532a
                    q8.eg r1 = r1.f42506e
                    android.widget.ImageView r1 = r1.f72272Z
                    r2 = 4
                    r1.setVisibility(r2)
                    return
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(android.animation.Animator r2) {
                    r1 = this;
                    java.lang.String r0 = "animation"
                    kotlin.jvm.internal.l.g(r2, r0)
                    com.apple.android.music.common.views.VocalAttenuationControl r1 = r1.f42532a
                    q8.eg r1 = r1.f42506e
                    com.apple.android.music.common.views.MaskingView r1 = r1.f72273a0
                    r2 = 0
                    r1.setVisibility(r2)
                    return
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.common.views.VocalAttenuationControl$turnOn$1$3", f = "VocalAttenuationControl.kt", l = {377}, m = "invokeSuspend")
        public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f42533a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.common.views.VocalAttenuationControl f42534b;

            public b(com.apple.android.music.common.views.VocalAttenuationControl r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.views.VocalAttenuationControl.k.b> r2) {
                    r0 = this;
                    r0.f42534b = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                    r0 = this;
                    com.apple.android.music.common.views.VocalAttenuationControl$k$b r1 = new com.apple.android.music.common.views.VocalAttenuationControl$k$b
                    com.apple.android.music.common.views.VocalAttenuationControl r0 = r0.f42534b
                    r1.<init>(r0, r2)
                    return r1
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.android.music.common.views.VocalAttenuationControl$k$b r0 = (com.apple.android.music.common.views.VocalAttenuationControl.k.b) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                    r5 = this;
                    r0 = 1
                    fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                    int r2 = r5.f42533a
                    if (r2 == 0) goto L15
                    if (r2 != r0) goto Ld
                    p020ai.r.b(r6)
                    goto L23
                Ld:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L15:
                    p020ai.r.b(r6)
                    r5.f42533a = r0
                    r2 = 200(0xc8, double:9.9E-322)
                    java.lang.Object r6 = Nj.S.b(r2, r5)
                    if (r6 != r1) goto L23
                    return r1
                L23:
                    android.animation.AnimatorSet r6 = new android.animation.AnimatorSet
                    r6.<init>()
                    Q2.c r1 = new Q2.c
                    com.apple.android.music.common.views.VocalAttenuationControl r5 = r5.f42534b
                    int r2 = r5.f42509h
                    float r2 = (float) r2
                    r1.<init>(r2)
                    Q2.e r2 = new Q2.e
                    android.content.Context r3 = r5.getContext()
                    android.content.res.Resources r3 = r3.getResources()
                    r4 = 2131165745(0x7f070231, float:1.7945716E38)
                    float r3 = r3.getDimension(r4)
                    r2.<init>(r3)
                    r3 = 1063004406(0x3f5c28f6, float:0.86)
                    r2.a(r3)
                    r3 = 1135542272(0x43af0000, float:350.0)
                    r2.b(r3)
                    N7.b r3 = new N7.b
                    Q2.d r4 = new Q2.d
                    r4.<init>(r1)
                    r1 = 0
                    r4.f15628a = r1
                    r4.f15635h = r1
                    r4.f15643s = r2
                    com.apple.android.music.common.views.y0 r1 = new com.apple.android.music.common.views.y0
                    r1.<init>(r5)
                    r4.b(r1)
                    r1 = 0
                    r3.<init>(r4, r1)
                    float r1 = com.apple.android.music.common.views.VocalAttenuationControl.f42488b0
                    N7.b r5 = com.apple.android.music.common.views.VocalAttenuationControl.h(r5, r1)
                    r1 = 2
                    android.animation.Animator[] r1 = new android.animation.Animator[r1]
                    r2 = 0
                    r1[r2] = r3
                    r1[r0] = r5
                    java.util.List r5 = p042bi.o.t(r1)
                    java.util.Collection r5 = (java.util.Collection) r5
                    r6.playTogether(r5)
                    r6.start()
                    kotlin.Unit r5 = kotlin.Unit.f62964a
                    return r5
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.common.views.VocalAttenuationControl$turnOn$1$5", f = "VocalAttenuationControl.kt", l = {394, 397, 402}, m = "invokeSuspend")
        public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public java.lang.Object f42535a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f42536b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.common.views.VocalAttenuationControl f42537c;

            public c(com.apple.android.music.common.views.VocalAttenuationControl r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.views.VocalAttenuationControl.k.c> r2) {
                    r0 = this;
                    r0.f42537c = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                    r0 = this;
                    com.apple.android.music.common.views.VocalAttenuationControl$k$c r1 = new com.apple.android.music.common.views.VocalAttenuationControl$k$c
                    com.apple.android.music.common.views.VocalAttenuationControl r0 = r0.f42537c
                    r1.<init>(r0, r2)
                    return r1
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.android.music.common.views.VocalAttenuationControl$k$c r0 = (com.apple.android.music.common.views.VocalAttenuationControl.k.c) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r10) {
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
                    float r5 = r3.f42498H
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
                    r0.<init>(r3)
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
            }
        }

        public k(com.apple.android.music.common.views.VocalAttenuationControl r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.views.VocalAttenuationControl.k> r2) {
                r0 = this;
                r0.f42531c = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.common.views.VocalAttenuationControl$k r0 = new com.apple.android.music.common.views.VocalAttenuationControl$k
                com.apple.android.music.common.views.VocalAttenuationControl r1 = r1.f42531c
                r0.<init>(r1, r3)
                r0.f42530b = r2
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.views.VocalAttenuationControl$k r0 = (com.apple.android.music.common.views.VocalAttenuationControl.k) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                r10 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r10.f42529a
                r2 = 1
                com.apple.android.music.common.views.VocalAttenuationControl r3 = r10.f42531c
                java.lang.String r9 = "vocalOff"
                if (r1 == 0) goto L1d
                if (r1 != r2) goto L15
                java.lang.Object r10 = r10.f42530b
                Nj.G r10 = (Nj.G) r10
                p020ai.r.b(r11)
                goto L50
            L15:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L1d:
                p020ai.r.b(r11)
                java.lang.Object r11 = r10.f42530b
                Nj.G r11 = (Nj.G) r11
                q8.eg r1 = r3.f42506e
                android.widget.ImageView r6 = r1.f72272Z
                kotlin.jvm.internal.l.f(r6, r9)
                r4 = 1065353216(0x3f800000, float:1.0)
                r5 = 1064514355(0x3f733333, float:0.95)
                r7 = 1065353216(0x3f800000, float:1.0)
                r8 = 1063675494(0x3f666666, float:0.9)
                java.util.ArrayList r1 = com.apple.android.music.common.views.VocalAttenuationControl.j(r3, r4, r5, r6, r7, r8)
                android.animation.AnimatorSet r4 = new android.animation.AnimatorSet
                r4.<init>()
                r4.playTogether(r1)
                r4.start()
                r10.f42530b = r11
                r10.f42529a = r2
                java.lang.Object r10 = com.apple.android.music.common.views.G.b(r4, r2, r10)
                if (r10 != r0) goto L4f
                return r0
            L4f:
                r10 = r11
            L50:
                q8.eg r11 = r3.f42506e
                android.widget.ImageView r6 = r11.f72272Z
                kotlin.jvm.internal.l.f(r6, r9)
                r4 = 1064514355(0x3f733333, float:0.95)
                r5 = 1065353216(0x3f800000, float:1.0)
                r7 = 1063675494(0x3f666666, float:0.9)
                r8 = 1065353216(0x3f800000, float:1.0)
                java.util.ArrayList r11 = com.apple.android.music.common.views.VocalAttenuationControl.j(r3, r4, r5, r6, r7, r8)
                q8.eg r0 = r3.f42506e
                com.apple.android.music.common.views.MaskingView r6 = r0.f72273a0
                java.lang.String r0 = "vocalOn"
                kotlin.jvm.internal.l.f(r6, r0)
                r4 = 1065353216(0x3f800000, float:1.0)
                r5 = 1065353216(0x3f800000, float:1.0)
                r7 = 1063675494(0x3f666666, float:0.9)
                r8 = 1065353216(0x3f800000, float:1.0)
                java.util.ArrayList r0 = com.apple.android.music.common.views.VocalAttenuationControl.j(r3, r4, r5, r6, r7, r8)
                r11.addAll(r0)
                java.util.List r0 = com.apple.android.music.common.views.VocalAttenuationControl.g(r3, r2)
                java.util.Collection r0 = (java.util.Collection) r0
                r11.addAll(r0)
                android.animation.AnimatorSet r0 = new android.animation.AnimatorSet
                r0.<init>()
                r0.playTogether(r11)
                com.apple.android.music.common.views.VocalAttenuationControl$k$a r11 = new com.apple.android.music.common.views.VocalAttenuationControl$k$a
                r11.<init>(r3)
                r0.addListener(r11)
                r0.start()
                com.apple.android.music.common.views.VocalAttenuationControl$k$b r11 = new com.apple.android.music.common.views.VocalAttenuationControl$k$b
                r0 = 0
                r11.<init>(r3, r0)
                r1 = 3
                Nj.J0 r11 = Nj.C1699g.c(r10, r0, r0, r11, r1)
                com.apple.android.music.common.views.N0 r2 = new com.apple.android.music.common.views.N0
                r4 = 0
                r2.<init>(r4)
                r11.G(r2)
                com.apple.android.music.common.views.VocalAttenuationControl$k$c r11 = new com.apple.android.music.common.views.VocalAttenuationControl$k$c
                r11.<init>(r3, r0)
                Nj.J0 r10 = Nj.C1699g.c(r10, r0, r0, r11, r1)
                S.k r11 = new S.k
                r0 = 2
                r11.<init>(r0)
                r10.G(r11)
                kotlin.Unit r10 = kotlin.Unit.f62964a
                return r10
        }
    }

    static {
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            r1 = 2131100626(0x7f0603d2, float:1.7813639E38)
            int r0 = r0.getColor(r1)
            com.apple.android.music.common.views.VocalAttenuationControl.f42483T = r0
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            r1 = 2131100627(0x7f0603d3, float:1.781364E38)
            int r0 = r0.getColor(r1)
            com.apple.android.music.common.views.VocalAttenuationControl.f42484U = r0
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r0 = r0.getResources()
            r1 = 2131165745(0x7f070231, float:1.7945716E38)
            int r0 = r0.getDimensionPixelSize(r1)
            int r0 = r0 / 2
            com.apple.android.music.common.views.VocalAttenuationControl.f42485V = r0
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r0 = r0.getResources()
            r1 = 2131165744(0x7f070230, float:1.7945714E38)
            int r0 = r0.getDimensionPixelSize(r1)
            int r0 = r0 / 2
            com.apple.android.music.common.views.VocalAttenuationControl.f42486W = r0
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r0 = r0.getResources()
            r2 = 2131165749(0x7f070235, float:1.7945724E38)
            float r0 = r0.getDimension(r2)
            com.apple.android.music.common.views.VocalAttenuationControl.f42487a0 = r0
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r0 = r0.getResources()
            r2 = 2131165751(0x7f070237, float:1.7945728E38)
            float r0 = r0.getDimension(r2)
            com.apple.android.music.common.views.VocalAttenuationControl.f42488b0 = r0
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r0 = r0.getResources()
            r2 = 2131165750(0x7f070236, float:1.7945726E38)
            float r0 = r0.getDimension(r2)
            com.apple.android.music.common.views.VocalAttenuationControl.f42489c0 = r0
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r0 = r0.getResources()
            r2 = 2131165753(0x7f070239, float:1.7945732E38)
            float r0 = r0.getDimension(r2)
            com.apple.android.music.common.views.VocalAttenuationControl.f42490d0 = r0
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r0 = r0.getResources()
            r2 = 2131165743(0x7f07022f, float:1.7945712E38)
            float r0 = r0.getDimension(r2)
            com.apple.android.music.common.views.VocalAttenuationControl.f42491e0 = r0
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r0 = r0.getResources()
            float r0 = r0.getDimension(r1)
            com.apple.android.music.common.views.VocalAttenuationControl.f42492f0 = r0
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2131165755(0x7f07023b, float:1.7945736E38)
            float r1 = r1.getDimension(r2)
            com.apple.android.music.common.views.VocalAttenuationControl.f42493g0 = r1
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2131165748(0x7f070234, float:1.7945722E38)
            float r1 = r1.getDimension(r2)
            com.apple.android.music.common.views.VocalAttenuationControl.f42494h0 = r1
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2131165752(0x7f070238, float:1.794573E38)
            float r1 = r1.getDimension(r2)
            com.apple.android.music.common.views.VocalAttenuationControl.f42495i0 = r1
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2131165754(0x7f07023a, float:1.7945734E38)
            float r1 = r1.getDimension(r2)
            com.apple.android.music.common.views.VocalAttenuationControl.f42496j0 = r1
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2131165742(0x7f07022e, float:1.794571E38)
            float r1 = r1.getDimension(r2)
            float r1 = r1 / r0
            com.apple.android.music.common.views.VocalAttenuationControl.f42497k0 = r1
            return
    }

    public VocalAttenuationControl(android.content.Context r4) {
            r3 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r4, r0)
            r3.<init>(r4)
            r4 = -2
            r3.f42508g = r4
            r3.f42509h = r4
            r4 = 1
            r3.f42512x = r4
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r3.f42513y = r0
            r0 = 1065353216(0x3f800000, float:1.0)
            r3.f42498H = r0
            int r0 = r3.getPaddingTop()
            float r0 = (float) r0
            float r1 = com.apple.android.music.common.views.VocalAttenuationControl.f42492f0
            float r1 = r1 + r0
            int r0 = r3.getPaddingBottom()
            float r0 = (float) r0
            float r1 = r1 + r0
            float r0 = com.apple.android.music.common.views.VocalAttenuationControl.f42495i0
            float r0 = r0 / r1
            float r1 = (float) r4
            float r0 = r0 + r1
            r3.f42510j = r0
            int r0 = r3.getPaddingLeft()
            float r0 = (float) r0
            float r2 = com.apple.android.music.common.views.VocalAttenuationControl.f42493g0
            float r2 = r2 + r0
            int r0 = r3.getPaddingRight()
            float r0 = (float) r0
            float r2 = r2 + r0
            float r0 = com.apple.android.music.common.views.VocalAttenuationControl.f42496j0
            float r0 = r0 / r2
            float r0 = r0 + r1
            r3.f42511k = r0
            android.content.Context r0 = r3.getContext()
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
            q8.W2 r1 = androidx.databinding.g.f30585b
            r2 = 2131560371(0x7f0d07b3, float:1.8746112E38)
            androidx.databinding.ViewDataBinding r4 = androidx.databinding.g.d(r0, r2, r3, r4, r1)
            q8.eg r4 = (p338q8.eg) r4
            r3.f42506e = r4
            android.graphics.drawable.GradientDrawable r0 = new android.graphics.drawable.GradientDrawable
            r0.<init>()
            r0.mutate()
            r1 = 0
            r0.setGradientType(r1)
            android.graphics.drawable.GradientDrawable$Orientation r2 = android.graphics.drawable.GradientDrawable.Orientation.BOTTOM_TOP
            r0.setOrientation(r2)
            int[] r1 = r3.n(r1)
            r0.setColors(r1)
            com.apple.android.music.common.views.MaskingView r1 = r4.f72273a0
            r1.setBackground(r0)
            r3.f42507f = r0
            r3.o()
            java.lang.String r0 = "imageContainer"
            androidx.constraintlayout.widget.ConstraintLayout r4 = r4.f72271Y
            kotlin.jvm.internal.l.f(r4, r0)
            boolean r0 = r4.isLaidOut()
            if (r0 == 0) goto L9b
            boolean r0 = r4.isLayoutRequested()
            if (r0 != 0) goto L9b
            int r0 = r4.getWidth()
            r3.f42508g = r0
            int r4 = r4.getHeight()
            r3.f42509h = r4
            goto La3
        L9b:
            com.apple.android.music.common.views.VocalAttenuationControl$f r0 = new com.apple.android.music.common.views.VocalAttenuationControl$f
            r0.<init>(r3)
            r4.addOnLayoutChangeListener(r0)
        La3:
            android.content.res.Resources r4 = r3.getResources()
            r0 = 2132017750(0x7f140256, float:1.9673787E38)
            java.lang.String r4 = r4.getString(r0)
            r3.setContentDescription(r4)
            return
    }

    public VocalAttenuationControl(android.content.Context r3, android.util.AttributeSet r4) {
            r2 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.<init>(r3, r4)
            r3 = -2
            r2.f42508g = r3
            r2.f42509h = r3
            r3 = 1
            r2.f42512x = r3
            androidx.lifecycle.MutableLiveData r4 = new androidx.lifecycle.MutableLiveData
            r4.<init>()
            r2.f42513y = r4
            r4 = 1065353216(0x3f800000, float:1.0)
            r2.f42498H = r4
            int r4 = r2.getPaddingTop()
            float r4 = (float) r4
            float r0 = com.apple.android.music.common.views.VocalAttenuationControl.f42492f0
            float r0 = r0 + r4
            int r4 = r2.getPaddingBottom()
            float r4 = (float) r4
            float r0 = r0 + r4
            float r4 = com.apple.android.music.common.views.VocalAttenuationControl.f42495i0
            float r4 = r4 / r0
            float r0 = (float) r3
            float r4 = r4 + r0
            r2.f42510j = r4
            int r4 = r2.getPaddingLeft()
            float r4 = (float) r4
            float r1 = com.apple.android.music.common.views.VocalAttenuationControl.f42493g0
            float r1 = r1 + r4
            int r4 = r2.getPaddingRight()
            float r4 = (float) r4
            float r1 = r1 + r4
            float r4 = com.apple.android.music.common.views.VocalAttenuationControl.f42496j0
            float r4 = r4 / r1
            float r4 = r4 + r0
            r2.f42511k = r4
            android.content.Context r4 = r2.getContext()
            android.view.LayoutInflater r4 = android.view.LayoutInflater.from(r4)
            q8.W2 r0 = androidx.databinding.g.f30585b
            r1 = 2131560371(0x7f0d07b3, float:1.8746112E38)
            androidx.databinding.ViewDataBinding r3 = androidx.databinding.g.d(r4, r1, r2, r3, r0)
            q8.eg r3 = (p338q8.eg) r3
            r2.f42506e = r3
            android.graphics.drawable.GradientDrawable r4 = new android.graphics.drawable.GradientDrawable
            r4.<init>()
            r4.mutate()
            r0 = 0
            r4.setGradientType(r0)
            android.graphics.drawable.GradientDrawable$Orientation r1 = android.graphics.drawable.GradientDrawable.Orientation.BOTTOM_TOP
            r4.setOrientation(r1)
            int[] r0 = r2.n(r0)
            r4.setColors(r0)
            com.apple.android.music.common.views.MaskingView r0 = r3.f72273a0
            r0.setBackground(r4)
            r2.f42507f = r4
            r2.o()
            java.lang.String r4 = "imageContainer"
            androidx.constraintlayout.widget.ConstraintLayout r3 = r3.f72271Y
            kotlin.jvm.internal.l.f(r3, r4)
            boolean r4 = r3.isLaidOut()
            if (r4 == 0) goto L9b
            boolean r4 = r3.isLayoutRequested()
            if (r4 != 0) goto L9b
            int r4 = r3.getWidth()
            r2.f42508g = r4
            int r3 = r3.getHeight()
            r2.f42509h = r3
            goto La3
        L9b:
            com.apple.android.music.common.views.VocalAttenuationControl$g r4 = new com.apple.android.music.common.views.VocalAttenuationControl$g
            r4.<init>(r2)
            r3.addOnLayoutChangeListener(r4)
        La3:
            android.content.res.Resources r3 = r2.getResources()
            r4 = 2132017750(0x7f140256, float:1.9673787E38)
            java.lang.String r3 = r3.getString(r4)
            r2.setContentDescription(r3)
            return
    }

    public VocalAttenuationControl(android.content.Context r2, android.util.AttributeSet r3, int r4) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2, r3, r4)
            r2 = -2
            r1.f42508g = r2
            r1.f42509h = r2
            r2 = 1
            r1.f42512x = r2
            androidx.lifecycle.MutableLiveData r3 = new androidx.lifecycle.MutableLiveData
            r3.<init>()
            r1.f42513y = r3
            r3 = 1065353216(0x3f800000, float:1.0)
            r1.f42498H = r3
            int r3 = r1.getPaddingTop()
            float r3 = (float) r3
            float r4 = com.apple.android.music.common.views.VocalAttenuationControl.f42492f0
            float r4 = r4 + r3
            int r3 = r1.getPaddingBottom()
            float r3 = (float) r3
            float r4 = r4 + r3
            float r3 = com.apple.android.music.common.views.VocalAttenuationControl.f42495i0
            float r3 = r3 / r4
            float r4 = (float) r2
            float r3 = r3 + r4
            r1.f42510j = r3
            int r3 = r1.getPaddingLeft()
            float r3 = (float) r3
            float r0 = com.apple.android.music.common.views.VocalAttenuationControl.f42493g0
            float r0 = r0 + r3
            int r3 = r1.getPaddingRight()
            float r3 = (float) r3
            float r0 = r0 + r3
            float r3 = com.apple.android.music.common.views.VocalAttenuationControl.f42496j0
            float r3 = r3 / r0
            float r3 = r3 + r4
            r1.f42511k = r3
            android.content.Context r3 = r1.getContext()
            android.view.LayoutInflater r3 = android.view.LayoutInflater.from(r3)
            q8.W2 r4 = androidx.databinding.g.f30585b
            r0 = 2131560371(0x7f0d07b3, float:1.8746112E38)
            androidx.databinding.ViewDataBinding r2 = androidx.databinding.g.d(r3, r0, r1, r2, r4)
            q8.eg r2 = (p338q8.eg) r2
            r1.f42506e = r2
            android.graphics.drawable.GradientDrawable r3 = new android.graphics.drawable.GradientDrawable
            r3.<init>()
            r3.mutate()
            r4 = 0
            r3.setGradientType(r4)
            android.graphics.drawable.GradientDrawable$Orientation r0 = android.graphics.drawable.GradientDrawable.Orientation.BOTTOM_TOP
            r3.setOrientation(r0)
            int[] r4 = r1.n(r4)
            r3.setColors(r4)
            com.apple.android.music.common.views.MaskingView r4 = r2.f72273a0
            r4.setBackground(r3)
            r1.f42507f = r3
            r1.o()
            java.lang.String r3 = "imageContainer"
            androidx.constraintlayout.widget.ConstraintLayout r2 = r2.f72271Y
            kotlin.jvm.internal.l.f(r2, r3)
            boolean r3 = r2.isLaidOut()
            if (r3 == 0) goto L9b
            boolean r3 = r2.isLayoutRequested()
            if (r3 != 0) goto L9b
            int r3 = r2.getWidth()
            r1.f42508g = r3
            int r2 = r2.getHeight()
            r1.f42509h = r2
            goto La3
        L9b:
            com.apple.android.music.common.views.VocalAttenuationControl$h r3 = new com.apple.android.music.common.views.VocalAttenuationControl$h
            r3.<init>(r1)
            r2.addOnLayoutChangeListener(r3)
        La3:
            android.content.res.Resources r2 = r1.getResources()
            r3 = 2132017750(0x7f140256, float:1.9673787E38)
            java.lang.String r2 = r2.getString(r3)
            r1.setContentDescription(r2)
            return
    }

    public static kotlin.Unit a(com.apple.android.music.common.views.VocalAttenuationControl r0, java.lang.Throwable r1) {
            java.util.Objects.toString(r1)
            r1 = 1
            r0.setDraggingExpandCollapseComplete(r1)
            com.apple.android.music.common.views.VocalAttenuationControl$b r0 = r0.f42503b
            if (r0 == 0) goto L12
            com.apple.android.music.common.views.VocalAttenuationControl$d r1 = com.apple.android.music.common.views.VocalAttenuationControl.d.DRAGGING
            com.apple.android.music.player.fragment.V r0 = (com.apple.android.music.player.fragment.V) r0
            r0.a(r1)
        L12:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public static void b(com.apple.android.music.common.views.VocalAttenuationControl r0, float r1, float r2) {
            float r2 = r2 / r1
            r0.setSliderFraction(r2)
            return
    }

    public static kotlin.Unit c(com.apple.android.music.common.views.VocalAttenuationControl r2, java.lang.Throwable r3) {
            java.util.Objects.toString(r3)
            r3 = 1
            r2.setDraggingExpandCollapseComplete(r3)
            q8.eg r0 = r2.f42506e
            com.apple.android.music.common.views.MaskingView r1 = r0.f72273a0
            r1.setActivated(r3)
            android.widget.ImageView r0 = r0.f72272Z
            r0.setActivated(r3)
            com.apple.android.music.common.views.VocalAttenuationControl$b r2 = r2.f42503b
            if (r2 == 0) goto L1e
            com.apple.android.music.common.views.VocalAttenuationControl$d r3 = com.apple.android.music.common.views.VocalAttenuationControl.d.ON
            com.apple.android.music.player.fragment.V r2 = (com.apple.android.music.player.fragment.V) r2
            r2.a(r3)
        L1e:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }

    public static kotlin.Unit d(com.apple.android.music.common.views.VocalAttenuationControl r2, java.lang.Float r3, java.lang.Throwable r4) {
            java.util.Objects.toString(r4)
            r4 = 1
            r2.setDraggingExpandCollapseComplete(r4)
            q8.eg r0 = r2.f42506e
            com.apple.android.music.common.views.MaskingView r1 = r0.f72273a0
            r1.setActivated(r4)
            android.widget.ImageView r0 = r0.f72272Z
            r0.setActivated(r4)
            com.apple.android.music.common.views.VocalAttenuationControl$b r4 = r2.f42503b
            if (r4 == 0) goto L1e
            com.apple.android.music.common.views.VocalAttenuationControl$d r0 = com.apple.android.music.common.views.VocalAttenuationControl.d.OFF
            com.apple.android.music.player.fragment.V r4 = (com.apple.android.music.player.fragment.V) r4
            r4.a(r0)
        L1e:
            com.apple.android.music.utils.V0 r2 = r2.f42499L
            if (r2 == 0) goto L25
            r2.invoke(r3)
        L25:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }

    public static void e(com.apple.android.music.common.views.VocalAttenuationControl r1, android.animation.ValueAnimator r2) {
            java.lang.String r0 = "animator"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.Object r2 = r2.getAnimatedValue()
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Float"
            kotlin.jvm.internal.l.e(r2, r0)
            java.lang.Float r2 = (java.lang.Float) r2
            float r2 = r2.floatValue()
            r1.setSliderFraction(r2)
            return
    }

    public static final java.util.ArrayList f(com.apple.android.music.common.views.VocalAttenuationControl r10, float r11, float r12) {
            r0 = 0
            Q2.c r1 = new Q2.c
            q8.eg r2 = r10.f42506e
            androidx.constraintlayout.widget.ConstraintLayout r3 = r2.f72271Y
            int r3 = r3.getHeight()
            float r3 = (float) r3
            r1.<init>(r3)
            Q2.e r3 = new Q2.e
            r3.<init>(r11)
            r11 = 1058642330(0x3f19999a, float:0.6)
            r3.a(r11)
            r4 = 1138819072(0x43e10000, float:450.0)
            r3.b(r4)
            N7.b r5 = new N7.b
            Q2.d r6 = new Q2.d
            r6.<init>(r1)
            r1 = 0
            r6.f15628a = r1
            r6.f15635h = r1
            r6.f15643s = r3
            com.apple.android.music.common.views.B0 r3 = new com.apple.android.music.common.views.B0
            r3.<init>(r10)
            r6.b(r3)
            r3 = 0
            r5.<init>(r6, r3)
            Q2.c r6 = new Q2.c
            androidx.constraintlayout.widget.ConstraintLayout r7 = r2.f72271Y
            int r7 = r7.getWidth()
            float r7 = (float) r7
            r6.<init>(r7)
            Q2.e r7 = new Q2.e
            int r8 = r10.f42508g
            float r8 = (float) r8
            r7.<init>(r8)
            r7.a(r11)
            r7.b(r4)
            N7.b r8 = new N7.b
            Q2.d r9 = new Q2.d
            r9.<init>(r6)
            r9.f15628a = r1
            r9.f15635h = r1
            r9.f15643s = r7
            com.apple.android.music.common.views.C0 r6 = new com.apple.android.music.common.views.C0
            r6.<init>(r10)
            r9.b(r6)
            r8.<init>(r9, r3)
            Q2.c r6 = new Q2.c
            com.google.android.material.card.MaterialCardView r7 = r2.f72270X
            float r7 = r7.getRadius()
            r6.<init>(r7)
            Q2.e r7 = new Q2.e
            r7.<init>(r12)
            r7.a(r11)
            r7.b(r4)
            N7.b r12 = new N7.b
            Q2.d r9 = new Q2.d
            r9.<init>(r6)
            r9.f15628a = r1
            r9.f15635h = r1
            r9.f15643s = r7
            com.apple.android.music.common.views.D0 r6 = new com.apple.android.music.common.views.D0
            r6.<init>(r10)
            r9.b(r6)
            r12.<init>(r9, r3)
            Q2.c r6 = new Q2.c
            com.apple.android.music.common.views.MaskingView r2 = r2.f72273a0
            java.lang.Integer r7 = r2.getMaskHeight()
            if (r7 == 0) goto La8
            int r7 = r7.intValue()
            goto La9
        La8:
            r7 = r0
        La9:
            float r7 = (float) r7
            r6.<init>(r7)
            Q2.e r7 = new Q2.e
            android.graphics.drawable.Drawable r2 = r2.getDrawableMask()
            if (r2 == 0) goto Lbb
            int r2 = r2.getIntrinsicHeight()
            float r2 = (float) r2
            goto Lbc
        Lbb:
            r2 = r1
        Lbc:
            r7.<init>(r2)
            r7.a(r11)
            r7.b(r4)
            N7.b r11 = new N7.b
            Q2.d r2 = new Q2.d
            r2.<init>(r6)
            r2.f15628a = r1
            r2.f15635h = r1
            r2.f15643s = r7
            com.apple.android.music.common.views.E0 r4 = new com.apple.android.music.common.views.E0
            r4.<init>(r10)
            r2.b(r4)
            r11.<init>(r2, r3)
            Q2.c r2 = new Q2.c
            r2.<init>(r1)
            Q2.e r4 = new Q2.e
            r6 = 1065353216(0x3f800000, float:1.0)
            r4.<init>(r6)
            r4.a(r6)
            r7 = 1144750080(0x443b8000, float:750.0)
            r4.b(r7)
            N7.b r7 = new N7.b
            Q2.d r9 = new Q2.d
            r9.<init>(r2)
            r2 = 998244352(0x3b800000, float:0.00390625)
            r9.f15637j = r2
            r9.f15628a = r1
            r9.f15635h = r1
            r9.f15634g = r6
            r9.f15643s = r4
            com.apple.android.music.common.views.I0 r1 = new com.apple.android.music.common.views.I0
            r1.<init>(r10)
            r9.b(r1)
            r7.<init>(r9, r3)
            r10 = 5
            android.animation.Animator[] r10 = new android.animation.Animator[r10]
            r10[r0] = r8
            r0 = 1
            r10[r0] = r5
            r0 = 2
            r10[r0] = r12
            r12 = 3
            r10[r12] = r11
            r11 = 4
            r10[r11] = r7
            java.util.ArrayList r10 = p042bi.o.v(r10)
            return r10
    }

    public static final java.util.List g(com.apple.android.music.common.views.VocalAttenuationControl r11, boolean r12) {
            r11.getClass()
            Q2.c r0 = new Q2.c
            r1 = 0
            r0.<init>(r1)
            Q2.e r2 = new Q2.e
            r3 = 1065353216(0x3f800000, float:1.0)
            r2.<init>(r3)
            r2.a(r3)
            r4 = 1144750080(0x443b8000, float:750.0)
            r2.b(r4)
            N7.b r5 = new N7.b
            Q2.d r6 = new Q2.d
            r6.<init>(r0)
            r0 = 998244352(0x3b800000, float:0.00390625)
            r6.f15637j = r0
            r6.f15628a = r1
            r6.f15635h = r1
            r6.f15634g = r3
            r6.f15643s = r2
            com.apple.android.music.common.views.J0 r0 = new com.apple.android.music.common.views.J0
            r0.<init>(r11, r12)
            r6.b(r0)
            r0 = 0
            r5.<init>(r6, r0)
            if (r12 == 0) goto L3c
            r2 = r3
            goto L3d
        L3c:
            r2 = r1
        L3d:
            if (r12 == 0) goto L41
            r6 = r1
            goto L42
        L41:
            r6 = r3
        L42:
            Q2.e r7 = new Q2.e
            r7.<init>(r6)
            r7.a(r3)
            r7.b(r4)
            N7.b r6 = new N7.b
            Q2.d r8 = new Q2.d
            q8.eg r11 = r11.f42506e
            android.widget.ImageView r9 = r11.f72272Z
            Q2.b$a r10 = Q2.b.f15627r
            r8.<init>(r10, r9)
            r8.f15635h = r1
            r8.f15634g = r3
            r8.f15643s = r7
            r8.f15629b = r2
            r2 = 1
            r8.f15630c = r2
            r6.<init>(r8, r0)
            if (r12 == 0) goto L6c
            r7 = r1
            goto L6d
        L6c:
            r7 = r3
        L6d:
            if (r12 == 0) goto L71
            r12 = r3
            goto L72
        L71:
            r12 = r1
        L72:
            Q2.e r8 = new Q2.e
            r8.<init>(r12)
            r8.a(r3)
            r8.b(r4)
            N7.b r12 = new N7.b
            Q2.d r4 = new Q2.d
            com.apple.android.music.common.views.MaskingView r11 = r11.f72273a0
            r4.<init>(r10, r11)
            r4.f15635h = r1
            r4.f15634g = r3
            r4.f15643s = r8
            r4.f15629b = r7
            r4.f15630c = r2
            r12.<init>(r4, r0)
            N7.b[] r11 = new N7.b[]{r5, r6, r12}
            java.util.List r11 = p042bi.o.t(r11)
            return r11
    }

    public static final N7.b h(com.apple.android.music.common.views.VocalAttenuationControl r3, float r4) {
            Q2.c r0 = new Q2.c
            q8.eg r1 = r3.f42506e
            com.google.android.material.card.MaterialCardView r1 = r1.f72270X
            float r1 = r1.getRadius()
            r0.<init>(r1)
            Q2.e r1 = new Q2.e
            r1.<init>(r4)
            r4 = 1063004406(0x3f5c28f6, float:0.86)
            r1.a(r4)
            r4 = 1135542272(0x43af0000, float:350.0)
            r1.b(r4)
            N7.b r4 = new N7.b
            Q2.d r2 = new Q2.d
            r2.<init>(r0)
            r0 = 0
            r2.f15628a = r0
            r2.f15635h = r0
            r2.f15643s = r1
            com.apple.android.music.common.views.w0 r0 = new com.apple.android.music.common.views.w0
            r0.<init>(r3)
            r2.b(r0)
            r3 = 0
            r4.<init>(r2, r3)
            return r4
    }

    public static final java.util.ArrayList i(com.apple.android.music.common.views.VocalAttenuationControl r9) {
            r9.getClass()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            Q2.e r1 = new Q2.e
            r2 = 1065353216(0x3f800000, float:1.0)
            r1.<init>(r2)
            r1.a(r2)
            r3 = 1138819072(0x43e10000, float:450.0)
            r1.b(r3)
            float r3 = r9.getScaleX()
            int r3 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            r4 = 0
            r5 = 1
            r6 = 0
            if (r3 != 0) goto L23
            goto L3e
        L23:
            N7.b r3 = new N7.b
            Q2.d r7 = new Q2.d
            Q2.b$c r8 = Q2.b.f15622m
            r7.<init>(r8, r9)
            r7.f15635h = r6
            r7.f15643s = r1
            float r8 = r9.getScaleX()
            r7.f15629b = r8
            r7.f15630c = r5
            r3.<init>(r7, r4)
            r0.add(r3)
        L3e:
            float r3 = r9.getScaleY()
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r2 != 0) goto L47
            return r0
        L47:
            N7.b r2 = new N7.b
            Q2.d r3 = new Q2.d
            Q2.b$d r7 = Q2.b.f15623n
            r3.<init>(r7, r9)
            r3.f15635h = r6
            r3.f15643s = r1
            float r9 = r9.getScaleY()
            r3.f15629b = r9
            r3.f15630c = r5
            r2.<init>(r3, r4)
            r0.add(r2)
            return r0
    }

    public static final java.util.ArrayList j(com.apple.android.music.common.views.VocalAttenuationControl r16, float r17, float r18, android.view.View r19, float r20, float r21) {
            r0 = r16
            r1 = r17
            r2 = r18
            r3 = r19
            r4 = r20
            r5 = r21
            r0.getClass()
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            int r7 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            Q2.b$d r8 = Q2.b.f15623n
            Q2.b$c r9 = Q2.b.f15622m
            r10 = 0
            r11 = 1
            r12 = 0
            r13 = 1056293519(0x3ef5c28f, float:0.48)
            r14 = 1148846080(0x447a0000, float:1000.0)
            if (r7 != 0) goto L25
            goto L5a
        L25:
            Q2.e r7 = new Q2.e
            r7.<init>(r2)
            r7.a(r13)
            r7.b(r14)
            N7.b r2 = new N7.b
            Q2.d r15 = new Q2.d
            r15.<init>(r9, r0)
            r15.f15635h = r12
            r15.f15643s = r7
            r15.f15629b = r1
            r15.f15630c = r11
            r2.<init>(r15, r10)
            N7.b r15 = new N7.b
            Q2.d r14 = new Q2.d
            r14.<init>(r8, r0)
            r14.f15635h = r12
            r14.f15643s = r7
            r14.f15629b = r1
            r14.f15630c = r11
            r15.<init>(r14, r10)
            r6.add(r2)
            r6.add(r15)
        L5a:
            int r0 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r0 != 0) goto L5f
            return r6
        L5f:
            Q2.e r0 = new Q2.e
            r0.<init>(r5)
            r0.a(r13)
            r1 = 1148846080(0x447a0000, float:1000.0)
            r0.b(r1)
            N7.b r1 = new N7.b
            Q2.d r2 = new Q2.d
            r2.<init>(r9, r3)
            r2.f15635h = r12
            r2.f15643s = r0
            r2.f15629b = r4
            r2.f15630c = r11
            r1.<init>(r2, r10)
            N7.b r2 = new N7.b
            Q2.d r5 = new Q2.d
            r5.<init>(r8, r3)
            r5.f15635h = r12
            r5.f15643s = r0
            r5.f15629b = r4
            r5.f15630c = r11
            r2.<init>(r5, r10)
            r6.add(r1)
            r6.add(r2)
            return r6
    }

    public static final void k(com.apple.android.music.common.views.VocalAttenuationControl r4) {
            boolean r0 = r4.l
            if (r0 != 0) goto L6a
            boolean r0 = r4.f42512x
            if (r0 == 0) goto L6a
            androidx.lifecycle.C r0 = r4.f42502a
            if (r0 == 0) goto L4e
            r0 = 1
            r4.l = r0
            r1 = 0
            r4.setDraggingExpandCollapseComplete(r1)
            r4.setAccessibilityLiveRegion(r0)
            android.content.res.Resources r0 = r4.getResources()
            float r1 = r4.f42498H
            r2 = 100
            float r2 = (float) r2
            float r1 = r1 * r2
            int r1 = p347qi.a.b(r1)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            r2 = 2132017752(0x7f140258, float:1.9673791E38)
            java.lang.String r0 = r0.getString(r2, r1)
            r4.setContentDescription(r0)
            com.apple.android.music.common.views.VocalAttenuationControl$b r0 = r4.f42503b
            if (r0 == 0) goto L43
            com.apple.android.music.common.views.VocalAttenuationControl$d r1 = com.apple.android.music.common.views.VocalAttenuationControl.d.DRAGGING
            com.apple.android.music.common.views.VocalAttenuationControl$d r2 = com.apple.android.music.common.views.VocalAttenuationControl.d.ON
            com.apple.android.music.player.fragment.V r0 = (com.apple.android.music.player.fragment.V) r0
            r0.b(r1, r2)
        L43:
            com.apple.android.music.common.views.VocalAttenuationControl$c r0 = r4.f42504c
            if (r0 == 0) goto L4e
            com.apple.android.music.common.views.VocalAttenuationControl$d r1 = com.apple.android.music.common.views.VocalAttenuationControl.d.DRAGGING
            com.apple.android.music.player.fragment.U r0 = (com.apple.android.music.player.fragment.U) r0
            r0.a(r1)
        L4e:
            androidx.lifecycle.C r0 = r4.f42502a
            if (r0 == 0) goto L6a
            androidx.lifecycle.x r0 = E.a.g(r0)
            com.apple.android.music.common.views.L0 r1 = new com.apple.android.music.common.views.L0
            r2 = 0
            r1.<init>(r4, r2)
            r3 = 3
            Nj.J0 r0 = Nj.C1699g.c(r0, r2, r2, r1, r3)
            Sb.N2 r1 = new Sb.N2
            r2 = 5
            r1.<init>(r4, r2)
            r0.G(r1)
        L6a:
            return
    }

    public static final /* synthetic */ void l(com.apple.android.music.common.views.VocalAttenuationControl r1) {
            r0 = 0
            r1.setDraggingExpandCollapseComplete(r0)
            return
    }

    public static final /* synthetic */ void m(com.apple.android.music.common.views.VocalAttenuationControl r0, float r1) {
            r0.setSliderFraction(r1)
            return
    }

    private final void setDraggingExpandCollapseComplete(boolean r2) {
            r1 = this;
            boolean r0 = r1.f42512x
            if (r0 == r2) goto Lf
            r1.f42512x = r2
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r1.f42513y
            r1.setValue(r2)
        Lf:
            return
    }

    private final void setSliderFraction(float r2) {
            r1 = this;
            float r0 = r1.f42498H
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L7
            return
        L7:
            r1.f42498H = r2
            boolean r2 = r1.l
            int[] r2 = r1.n(r2)
            android.graphics.drawable.GradientDrawable r1 = r1.f42507f
            r1.setColors(r2)
            return
    }

    public final androidx.lifecycle.C getLifecycleOwner() {
            r0 = this;
            androidx.lifecycle.C r0 = r0.f42502a
            return r0
    }

    public final com.apple.android.music.common.views.VocalAttenuationControl.a getOnSliderChangedListener() {
            r0 = this;
            com.apple.android.music.common.views.VocalAttenuationControl$a r0 = r0.f42505d
            return r0
    }

    public final com.apple.android.music.common.views.VocalAttenuationControl.b getOnStateTransitionListener() {
            r0 = this;
            com.apple.android.music.common.views.VocalAttenuationControl$b r0 = r0.f42503b
            return r0
    }

    public final com.apple.android.music.common.views.VocalAttenuationControl.c getOnTouchStateListener() {
            r0 = this;
            com.apple.android.music.common.views.VocalAttenuationControl$c r0 = r0.f42504c
            return r0
    }

    public final float getRadius() {
            r0 = this;
            q8.eg r0 = r0.f42506e
            com.google.android.material.card.MaterialCardView r0 = r0.f72270X
            float r0 = r0.getRadius()
            return r0
    }

    public final float getSliderValue() {
            r0 = this;
            float r0 = r0.f42498H
            return r0
    }

    public final int[] n(boolean r6) {
            r5 = this;
            float r5 = r5.f42498H
            r0 = 0
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            r1 = 2
            r2 = 1065353216(0x3f800000, float:1.0)
            if (r0 != 0) goto Lb
            goto Lf
        Lb:
            int r3 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r3 != 0) goto L11
        Lf:
            r3 = r1
            goto L18
        L11:
            if (r6 == 0) goto L16
            int r3 = com.apple.android.music.common.views.VocalAttenuationControl.f42486W
            goto L18
        L16:
            int r3 = com.apple.android.music.common.views.VocalAttenuationControl.f42485V
        L18:
            r4 = 0
            if (r0 != 0) goto L1d
            r1 = r4
            goto L28
        L1d:
            int r0 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r0 != 0) goto L22
            goto L28
        L22:
            float r0 = (float) r3
            float r0 = r0 * r5
            int r1 = p347qi.a.b(r0)
        L28:
            int[] r5 = new int[r3]
        L2a:
            if (r4 >= r3) goto L3c
            if (r4 >= r1) goto L35
            if (r6 == 0) goto L32
            r0 = -1
            goto L37
        L32:
            int r0 = com.apple.android.music.common.views.VocalAttenuationControl.f42483T
            goto L37
        L35:
            int r0 = com.apple.android.music.common.views.VocalAttenuationControl.f42484U
        L37:
            r5[r4] = r0
            int r4 = r4 + 1
            goto L2a
        L3c:
            return r5
    }

    public final void o() {
            r2 = this;
            com.apple.android.music.common.activity.k r0 = new com.apple.android.music.common.activity.k
            r1 = 1
            r0.<init>(r2, r1)
            r2.setOnClickListener(r0)
            com.apple.android.music.common.views.VocalAttenuationControl$e r0 = new com.apple.android.music.common.views.VocalAttenuationControl$e
            r0.<init>(r2)
            r2.setOnTouchListener(r0)
            return
    }

    public final Nj.InterfaceC1721r0 p() {
            r4 = this;
            androidx.lifecycle.C r0 = r4.f42502a
            r1 = 0
            if (r0 == 0) goto L1e
            androidx.lifecycle.x r0 = E.a.g(r0)
            com.apple.android.music.common.views.VocalAttenuationControl$i r2 = new com.apple.android.music.common.views.VocalAttenuationControl$i
            r3 = 2
            r2.<init>(r3, r1)
            r3 = 3
            Nj.J0 r0 = Nj.C1699g.c(r0, r1, r1, r2, r3)
            bi.d r1 = new bi.d
            r2 = 2
            r1.<init>(r4, r2)
            r0.G(r1)
            return r0
        L1e:
            return r1
    }

    public final void q(boolean r5) {
            r4 = this;
            androidx.lifecycle.C r0 = r4.f42502a
            r1 = 0
            if (r0 == 0) goto L45
            q8.eg r0 = r4.f42506e
            com.apple.android.music.common.views.MaskingView r2 = r0.f72273a0
            r3 = 0
            r2.setActivated(r3)
            android.widget.ImageView r0 = r0.f72272Z
            r0.setActivated(r3)
            Nj.r0 r0 = r4.f42501Q
            if (r0 == 0) goto L1b
            java.lang.String r2 = "Transitioning to OFF state; cancel the previous auto-off task"
            J3.I.a(r0, r2)
        L1b:
            r4.f42501Q = r1
            android.content.res.Resources r0 = r4.getResources()
            r2 = 2132017750(0x7f140256, float:1.9673787E38)
            java.lang.String r0 = r0.getString(r2)
            r4.setContentDescription(r0)
            com.apple.android.music.common.views.VocalAttenuationControl$b r0 = r4.f42503b
            if (r0 == 0) goto L38
            com.apple.android.music.common.views.VocalAttenuationControl$d r2 = com.apple.android.music.common.views.VocalAttenuationControl.d.OFF
            com.apple.android.music.common.views.VocalAttenuationControl$d r3 = com.apple.android.music.common.views.VocalAttenuationControl.d.ON
            com.apple.android.music.player.fragment.V r0 = (com.apple.android.music.player.fragment.V) r0
            r0.b(r2, r3)
        L38:
            if (r5 == 0) goto L45
            com.apple.android.music.common.views.VocalAttenuationControl$c r5 = r4.f42504c
            if (r5 == 0) goto L45
            com.apple.android.music.common.views.VocalAttenuationControl$d r0 = com.apple.android.music.common.views.VocalAttenuationControl.d.OFF
            com.apple.android.music.player.fragment.U r5 = (com.apple.android.music.player.fragment.U) r5
            r5.a(r0)
        L45:
            androidx.lifecycle.C r5 = r4.f42502a
            if (r5 == 0) goto L60
            androidx.lifecycle.x r5 = E.a.g(r5)
            com.apple.android.music.common.views.VocalAttenuationControl$j r0 = new com.apple.android.music.common.views.VocalAttenuationControl$j
            r0.<init>(r4, r1)
            r2 = 3
            Nj.J0 r5 = Nj.C1699g.c(r5, r1, r1, r0, r2)
            K.F r0 = new K.F
            r1 = 2
            r0.<init>(r4, r1)
            r5.G(r0)
        L60:
            return
    }

    public final void r(boolean r4) {
            r3 = this;
            androidx.lifecycle.C r0 = r3.f42502a
            if (r0 == 0) goto L39
            q8.eg r0 = r3.f42506e
            android.widget.ImageView r1 = r0.f72272Z
            r2 = 0
            r1.setActivated(r2)
            com.apple.android.music.common.views.MaskingView r0 = r0.f72273a0
            r0.setActivated(r2)
            android.content.res.Resources r0 = r3.getResources()
            r1 = 2132017751(0x7f140257, float:1.967379E38)
            java.lang.String r0 = r0.getString(r1)
            r3.setContentDescription(r0)
            com.apple.android.music.common.views.VocalAttenuationControl$b r0 = r3.f42503b
            if (r0 == 0) goto L2c
            com.apple.android.music.common.views.VocalAttenuationControl$d r1 = com.apple.android.music.common.views.VocalAttenuationControl.d.ON
            com.apple.android.music.common.views.VocalAttenuationControl$d r2 = com.apple.android.music.common.views.VocalAttenuationControl.d.OFF
            com.apple.android.music.player.fragment.V r0 = (com.apple.android.music.player.fragment.V) r0
            r0.b(r1, r2)
        L2c:
            if (r4 == 0) goto L39
            com.apple.android.music.common.views.VocalAttenuationControl$c r4 = r3.f42504c
            if (r4 == 0) goto L39
            com.apple.android.music.common.views.VocalAttenuationControl$d r0 = com.apple.android.music.common.views.VocalAttenuationControl.d.ON
            com.apple.android.music.player.fragment.U r4 = (com.apple.android.music.player.fragment.U) r4
            r4.a(r0)
        L39:
            androidx.lifecycle.C r4 = r3.f42502a
            if (r4 == 0) goto L55
            androidx.lifecycle.x r4 = E.a.g(r4)
            com.apple.android.music.common.views.VocalAttenuationControl$k r0 = new com.apple.android.music.common.views.VocalAttenuationControl$k
            r1 = 0
            r0.<init>(r3, r1)
            r2 = 3
            Nj.J0 r4 = Nj.C1699g.c(r4, r1, r1, r0, r2)
            Y9.i r0 = new Y9.i
            r1 = 6
            r0.<init>(r3, r1)
            r4.G(r0)
        L55:
            return
    }

    public final void setLifecycleOwner(androidx.lifecycle.C r7) {
            r6 = this;
            r6.f42502a = r7
            if (r7 == 0) goto L1c
            androidx.lifecycle.x r2 = E.a.g(r7)
            R4.n r5 = new R4.n
            r7 = 5
            r5.<init>(r6, r7)
            kotlin.jvm.internal.F r1 = new kotlin.jvm.internal.F
            r1.<init>()
            com.apple.android.music.utils.V0 r0 = new com.apple.android.music.utils.V0
            r3 = 300(0x12c, double:1.48E-321)
            r0.<init>(r1, r2, r3, r5)
            r6.f42499L = r0
        L1c:
            return
    }

    public final void setOnSliderChangedListener(com.apple.android.music.common.views.VocalAttenuationControl.a r1) {
            r0 = this;
            r0.f42505d = r1
            return
    }

    public final void setOnStateTransitionListener(com.apple.android.music.common.views.VocalAttenuationControl.b r1) {
            r0 = this;
            r0.f42503b = r1
            return
    }

    public final void setOnTouchStateListener(com.apple.android.music.common.views.VocalAttenuationControl.c r1) {
            r0 = this;
            r0.f42504c = r1
            return
    }
}
