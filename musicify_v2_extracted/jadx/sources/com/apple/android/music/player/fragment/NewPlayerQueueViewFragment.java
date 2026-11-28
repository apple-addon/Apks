package com.apple.android.music.player.fragment;

import I.C1260q0;
import I3.C1299u;
import I3.C1300v;
import I3.C1301w;
import I3.C1302x;
import I3.RunnableC1303y;
import J4.C1483x;
import android.animation.Animator;
import android.animation.ArgbEvaluator;
import android.animation.FloatEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.ArrayMap;
import android.view.LayoutInflater;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.lifecycle.InterfaceC2919q;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.activity.TopNavigationActivity;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.playback.player.PlaybackFormat;
import com.apple.android.music.playback.util.LocaleUtil;
import com.apple.android.music.player.C3884b;
import com.apple.android.music.player.C3979z0;
import com.apple.android.music.player.PlayerTransitionImageView;
import com.apple.android.music.player.Y0;
import com.apple.android.music.player.e1;
import com.apple.android.music.player.f1;
import com.apple.android.music.player.mediarouter.cast.CustomMediaRouteButton;
import com.apple.android.music.player.queuefa.NewPlayerQueueViewModel;
import com.apple.android.music.viewmodel.PlayerActivityViewModel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import p338q8.AbstractC5858d8;
import p338q8.AbstractC6046oa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;", "Lcom/apple/android/music/player/fragment/e;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NewPlayerQueueViewFragment extends AbstractC3902e {

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    public static final String f46482J0 = A.c.d(kotlin.jvm.internal.G.f62970a.b(NewPlayerQueueViewFragment.class).h(), ".BUNDLE_RECYCLER_LAYOUT");

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    public static Parcelable f46483K0;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public float[] f46484A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public int[] f46485B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public float[] f46486C0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public View[] f46487D0;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public String f46488E0;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public final androidx.lifecycle.d0 f46490G0;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public final androidx.lifecycle.d0 f46491H0;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    public final G8.w f46492I0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public boolean f46493l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public boolean f46494m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public boolean f46495n0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public LinkedList f46497p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public boolean f46498q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public AbstractC6046oa f46499r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public com.apple.android.music.player.E0 f46500s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public p100ea.a f46501t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public C3884b f46502u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public boolean f46503v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public AnonymousClass3 f46504w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public boolean f46505x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public boolean f46506y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public int[] f46507z0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public Boolean f46496o0 = Boolean.FALSE;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public final Ah.a f46489F0 = new Ah.a();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArgbEvaluator f46508a = new ArgbEvaluator();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final FloatEvaluator f46509b = new FloatEvaluator();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int[] f46510c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float[] f46511d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ int f46513f;

        public a(int i10) {
            this.f46513f = i10;
            AbstractC6046oa abstractC6046oa = NewPlayerQueueViewFragment.this.f46499r0;
            if (abstractC6046oa == null) {
                kotlin.jvm.internal.l.m("queueSheetBinding");
                throw null;
            }
            this.f46510c = abstractC6046oa.f73140d0.getBottomFadeColors();
            AbstractC6046oa abstractC6046oa2 = NewPlayerQueueViewFragment.this.f46499r0;
            if (abstractC6046oa2 != null) {
                this.f46511d = abstractC6046oa2.f73140d0.getBottomFadePositions();
            } else {
                kotlin.jvm.internal.l.m("queueSheetBinding");
                throw null;
            }
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator animation) {
            kotlin.jvm.internal.l.g(animation, "animation");
            float animatedFraction = animation.getAnimatedFraction();
            NewPlayerQueueViewFragment newPlayerQueueViewFragment = NewPlayerQueueViewFragment.this;
            int i10 = this.f46513f;
            int[] iArr = i10 == 0 ? newPlayerQueueViewFragment.f46507z0 : newPlayerQueueViewFragment.f46485B0;
            kotlin.jvm.internal.l.d(iArr);
            int[] iArr2 = new int[iArr.length];
            float[] fArr = i10 == 0 ? newPlayerQueueViewFragment.f46484A0 : newPlayerQueueViewFragment.f46486C0;
            kotlin.jvm.internal.l.d(fArr);
            float[] fArr2 = new float[fArr.length];
            int length = iArr.length;
            for (int i11 = 0; i11 < length; i11++) {
                Object objEvaluate = this.f46508a.evaluate(animatedFraction, Integer.valueOf(this.f46510c[i11]), Integer.valueOf(iArr[i11]));
                kotlin.jvm.internal.l.e(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
                iArr2[i11] = ((Integer) objEvaluate).intValue();
                Float fEvaluate = this.f46509b.evaluate(animatedFraction, (Number) Float.valueOf(this.f46511d[i11]), (Number) Float.valueOf(fArr[i11]));
                kotlin.jvm.internal.l.f(fEvaluate, "evaluate(...)");
                fArr2[i11] = fEvaluate.floatValue();
            }
            AbstractC6046oa abstractC6046oa = newPlayerQueueViewFragment.f46499r0;
            if (abstractC6046oa == null) {
                kotlin.jvm.internal.l.m("queueSheetBinding");
                throw null;
            }
            abstractC6046oa.f73140d0.b(iArr2, fArr2);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T, R> implements Dh.g {
        public b() {
        }

        @Override // Dh.g
        /* JADX INFO: renamed from: apply */
        public final Object mo3apply(Object obj) {
            if (!((Boolean) obj).booleanValue()) {
                return Boolean.FALSE;
            }
            String str = NewPlayerQueueViewFragment.f46482J0;
            NewPlayerQueueViewFragment newPlayerQueueViewFragment = NewPlayerQueueViewFragment.this;
            MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
            if (mediaLibraryD0 != null) {
                newPlayerQueueViewFragment.f46489F0.c(newPlayerQueueViewFragment.bindToUIAndSubscribeSingle(((com.apple.android.medialibrary.library.a) mediaLibraryD0).k0(), new C1301w(newPlayerQueueViewFragment, 3), new C1302x(newPlayerQueueViewFragment, 5)));
            }
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c<T> implements Dh.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c<T> f46515a = new c<>();

        @Override // Dh.e
        public final /* bridge */ /* synthetic */ void accept(Object obj) {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends ViewOutlineProvider {
        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            kotlin.jvm.internal.l.g(view, "view");
            kotlin.jvm.internal.l.g(outline, "outline");
            float dimension = view.getContext().getResources().getDimension(R.dimen.corner_radius_s);
            outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), dimension);
            view.setTag(R.id.view_outline_radius, Float.valueOf(dimension));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {
        public e() {
            super(0);
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
            return NewPlayerQueueViewFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public f() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return NewPlayerQueueViewFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {
        public g() {
            super(0);
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
            androidx.lifecycle.e0.c defaultViewModelProviderFactory = NewPlayerQueueViewFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public h() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return NewPlayerQueueViewFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ h f46520a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(h hVar) {
            super(0);
            this.f46520a = hVar;
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
            return (androidx.lifecycle.g0) this.f46520a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f46521a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(p020ai.k kVar) {
            super(0);
            this.f46521a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
            return ((androidx.lifecycle.g0) this.f46521a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f46522a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(p020ai.k kVar) {
            super(0);
            this.f46522a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            androidx.lifecycle.g0 g0Var = (androidx.lifecycle.g0) this.f46522a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    public NewPlayerQueueViewFragment() {
        C1260q0 c1260q0 = new C1260q0(this, 4);
        p020ai.k kVarA = p020ai.l.a(p020ai.m.NONE, new i(new h()));
        kotlin.jvm.internal.H h3 = kotlin.jvm.internal.G.f62970a;
        this.f46490G0 = androidx.fragment.app.a0.a(this, h3.b(NewPlayerQueueViewModel.class), new j(kVarA), new k(kVarA), c1260q0);
        this.f46491H0 = androidx.fragment.app.a0.a(this, h3.b(PlayerActivityViewModel.class), new e(), new f(), new g());
        this.f46492I0 = new G8.w(this, 6);
    }

    public static final NewPlayerQueueViewFragment newInstance(Bundle bundle) {
        NewPlayerQueueViewFragment newPlayerQueueViewFragment = new NewPlayerQueueViewFragment();
        newPlayerQueueViewFragment.setArguments(bundle);
        return newPlayerQueueViewFragment;
    }

    @Override // p161ha.e
    public final List<View> D0() {
        AbstractC6046oa abstractC6046oa = this.f46499r0;
        if (abstractC6046oa == null) {
            return p042bi.x.f36258a;
        }
        if (abstractC6046oa == null) {
            kotlin.jvm.internal.l.m("queueSheetBinding");
            throw null;
        }
        AbstractC5858d8 abstractC5858d8 = abstractC6046oa.f73136Z;
        LinearLayout linearLayout = abstractC5858d8.f72152c0;
        if (abstractC6046oa == null) {
            kotlin.jvm.internal.l.m("queueSheetBinding");
            throw null;
        }
        View view = abstractC6046oa.f73137a0.f30564d;
        if (abstractC6046oa == null) {
            kotlin.jvm.internal.l.m("queueSheetBinding");
            throw null;
        }
        ImageView imageView = abstractC5858d8.f72147X;
        if (abstractC6046oa == null) {
            kotlin.jvm.internal.l.m("queueSheetBinding");
            throw null;
        }
        ImageView imageView2 = abstractC5858d8.f72148Y;
        if (abstractC6046oa == null) {
            kotlin.jvm.internal.l.m("queueSheetBinding");
            throw null;
        }
        if (abstractC6046oa == null) {
            kotlin.jvm.internal.l.m("queueSheetBinding");
            throw null;
        }
        if (abstractC6046oa != null) {
            return p042bi.o.t(linearLayout, view, imageView, imageView2, abstractC6046oa.f73141e0, abstractC6046oa.f73140d0, abstractC6046oa.f73135Y);
        }
        kotlin.jvm.internal.l.m("queueSheetBinding");
        throw null;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3902e, com.apple.android.music.player.fragment.AbstractC3918m
    public final void D1() {
        e1 e1Var;
        super.D1();
        if (getActivity() == null || (e1Var = this.f46816a) == null) {
            return;
        }
        AbstractC6046oa abstractC6046oa = this.f46499r0;
        if (abstractC6046oa != null) {
            abstractC6046oa.q0(e1Var);
        } else {
            kotlin.jvm.internal.l.m("queueSheetBinding");
            throw null;
        }
    }

    @Override // p161ha.e
    public final Map<View, String> O(PlayerMainFragment.l destination) {
        kotlin.jvm.internal.l.g(destination, "destination");
        ArrayMap arrayMap = new ArrayMap();
        AbstractC6046oa abstractC6046oa = this.f46499r0;
        if (abstractC6046oa == null) {
            kotlin.jvm.internal.l.m("queueSheetBinding");
            throw null;
        }
        arrayMap.put(abstractC6046oa.f73136Z.f72151b0, destination.g(PlayerMainFragment.m.COVER_ART_CONTAINER));
        AbstractC6046oa abstractC6046oa2 = this.f46499r0;
        if (abstractC6046oa2 == null) {
            kotlin.jvm.internal.l.m("queueSheetBinding");
            throw null;
        }
        arrayMap.put(abstractC6046oa2.f73136Z.f72153d0, destination.g(PlayerMainFragment.m.COVER_ART_IMAGE));
        AbstractC6046oa abstractC6046oa3 = this.f46499r0;
        if (abstractC6046oa3 != null) {
            arrayMap.put(abstractC6046oa3.f73136Z.f72154e0, destination.g(PlayerMainFragment.m.VIDEO_SURFACE));
            return arrayMap;
        }
        kotlin.jvm.internal.l.m("queueSheetBinding");
        throw null;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3902e
    /* JADX INFO: renamed from: P1, reason: from getter */
    public final com.apple.android.music.player.E0 getF46500s0() {
        return this.f46500s0;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3902e
    public final Animator Q1(int i10) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        if (this.f46485B0 != null) {
            if (i10 == 0) {
                valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
            } else {
                valueAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
            }
            valueAnimatorOfFloat.addUpdateListener(new a(i10));
        }
        return valueAnimatorOfFloat;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3902e
    public final View R1() {
        boolean z10 = this.f46817b.f46304a;
        AbstractC6046oa abstractC6046oa = this.f46499r0;
        if (z10) {
            if (abstractC6046oa == null) {
                kotlin.jvm.internal.l.m("queueSheetBinding");
                throw null;
            }
            View view = abstractC6046oa.f73138b0.f73510Y.f30564d;
            kotlin.jvm.internal.l.f(view, "getRoot(...)");
            return view;
        }
        if (abstractC6046oa == null) {
            kotlin.jvm.internal.l.m("queueSheetBinding");
            throw null;
        }
        View view2 = abstractC6046oa.f73138b0.f73519h0.f30564d;
        kotlin.jvm.internal.l.f(view2, "getRoot(...)");
        return view2;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3902e
    public final View S1() {
        AbstractC6046oa abstractC6046oa = this.f46499r0;
        if (abstractC6046oa == null) {
            kotlin.jvm.internal.l.m("queueSheetBinding");
            throw null;
        }
        View view = abstractC6046oa.f73138b0.f30564d;
        kotlin.jvm.internal.l.f(view, "getRoot(...)");
        return view;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3902e
    public final View T1() {
        return null;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3902e
    public final Dh.e<CollectionItemView> U1() {
        return this.f46492I0;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3902e
    public final boolean W1() {
        AbstractC6046oa abstractC6046oa = this.f46499r0;
        if (abstractC6046oa == null) {
            kotlin.jvm.internal.l.m("queueSheetBinding");
            throw null;
        }
        int height = abstractC6046oa.f73134X.getHeight();
        AbstractC6046oa abstractC6046oa2 = this.f46499r0;
        if (abstractC6046oa2 == null) {
            kotlin.jvm.internal.l.m("queueSheetBinding");
            throw null;
        }
        int top = height - abstractC6046oa2.f73135Y.getTop();
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        int dimensionPixelSize = AppleMusicApplication.a.a().getResources().getDimensionPixelSize(R.dimen.queue_bottom_gradient_height);
        int i10 = top + dimensionPixelSize;
        AbstractC6046oa abstractC6046oa3 = this.f46499r0;
        if (abstractC6046oa3 == null) {
            kotlin.jvm.internal.l.m("queueSheetBinding");
            throw null;
        }
        abstractC6046oa3.f73140d0.d(0, i10);
        int[] iArr = {-16777216, 0, 0};
        this.f46507z0 = iArr;
        float[] fArr = {0.0f, dimensionPixelSize / i10, 1.0f};
        this.f46484A0 = fArr;
        AbstractC6046oa abstractC6046oa4 = this.f46499r0;
        if (abstractC6046oa4 == null) {
            kotlin.jvm.internal.l.m("queueSheetBinding");
            throw null;
        }
        abstractC6046oa4.f73140d0.b(iArr, fArr);
        this.f46485B0 = new int[]{-16777216, -16777216, -16777216};
        this.f46486C0 = new float[]{0.0f, 0.5f, 1.0f};
        return height > 0;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
    @Override // com.apple.android.music.player.fragment.AbstractC3902e
    public final void X1(int i10) {
        C1483x mediaBrowser = getMediaBrowser();
        if (mediaBrowser != null) {
            Bundle bundleG = mediaBrowser.g();
            kotlin.jvm.internal.l.f(bundleG, "getSessionExtras(...)");
            boolean z10 = bundleG.getBoolean(MediaSessionConstants.PLAYBACK_STATE_EXTRA_CAN_PREPEND_TO_QUEUE, true);
            Y0 y10 = this.f46817b;
            y10.f46302Y = z10;
            y10.notifyPropertyChanged(67);
            int i11 = bundleG.getInt(MediaSessionConstants.PLAYBACK_STATE_EXTRA_NUM_REPEATABLE_TRACKS);
            NewPlayerQueueViewModel newPlayerQueueViewModelF2 = f2();
            ?? r10 = this.f46818c;
            newPlayerQueueViewModelF2.updateNumberOfMoreSongsTitle(i11, r10 != 0 ? Integer.valueOf(r10.getTrackNumber()) : null);
            f2().updateRepeatModeTitle(e2(), i11);
            this.f46503v0 = true;
            AbstractC6046oa abstractC6046oa = this.f46499r0;
            if (abstractC6046oa != null) {
                abstractC6046oa.r0(this.f46817b);
            } else {
                kotlin.jvm.internal.l.m("queueSheetBinding");
                throw null;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.apple.android.music.player.fragment.AbstractC3902e
    public final void b2(p509z3.y metadata, BaseContentItem baseContentItem, AbstractC3902e.c cVar) {
        kotlin.jvm.internal.l.g(metadata, "metadata");
        BaseContentItem baseContentItem2 = this.f46746Z;
        this.f46488E0 = baseContentItem2 != null ? baseContentItem2.getId() : null;
        super.b2(metadata, baseContentItem, cVar);
        if (cVar.f46761a) {
            AbstractC6046oa abstractC6046oa = this.f46499r0;
            if (abstractC6046oa == 0) {
                kotlin.jvm.internal.l.m("queueSheetBinding");
                throw null;
            }
            abstractC6046oa.p0(this.f46818c);
            AbstractC6046oa abstractC6046oa2 = this.f46499r0;
            if (abstractC6046oa2 == null) {
                kotlin.jvm.internal.l.m("queueSheetBinding");
                throw null;
            }
            abstractC6046oa2.f73136Z.f72148Y.setEnabled(this.f46818c != null);
            AbstractC6046oa abstractC6046oa3 = this.f46499r0;
            if (abstractC6046oa3 == null) {
                kotlin.jvm.internal.l.m("queueSheetBinding");
                throw null;
            }
            abstractC6046oa3.o0(baseContentItem);
            Bundle bundle = metadata.f87167J;
            String string = bundle != null ? bundle.getString(MediaSessionConstants.METADATA_KEY_ARTIST_ID) : null;
            AbstractC6046oa abstractC6046oa4 = this.f46499r0;
            if (abstractC6046oa4 == null) {
                kotlin.jvm.internal.l.m("queueSheetBinding");
                throw null;
            }
            abstractC6046oa4.setArtistId(string);
            AbstractC6046oa abstractC6046oa5 = this.f46499r0;
            if (abstractC6046oa5 == null) {
                kotlin.jvm.internal.l.m("queueSheetBinding");
                throw null;
            }
            abstractC6046oa5.n();
            f2().updateContinuePlayingSubtitle(e2());
        }
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3902e
    public final void c2(p509z3.M m10) {
        final X3.l lVar = new X3.l(this, 1, m10);
        LinkedList linkedList = this.f46497p0;
        if (linkedList != null) {
            linkedList.offer(lVar);
            return;
        }
        RecyclerView.k itemAnimator = getRecyclerView().getItemAnimator();
        if (itemAnimator != null) {
            itemAnimator.h(new RecyclerView.k.a() { // from class: com.apple.android.music.player.fragment.p
                @Override // androidx.recyclerview.widget.RecyclerView.k.a
                public final void a() {
                    String str = NewPlayerQueueViewFragment.f46482J0;
                    this.f46876a.f46813V.post(lVar);
                }
            });
        }
    }

    public final void d2(com.apple.android.medialibrary.results.l lVar) {
        ArrayList arrayList = new ArrayList();
        int itemCount = lVar.getItemCount();
        for (int i10 = 0; i10 < itemCount; i10++) {
            CollectionItemView itemAtIndex = lVar.getItemAtIndex(i10);
            if (itemAtIndex != null) {
                arrayList.add(itemAtIndex);
            }
        }
        lVar.release();
        final C3.h0 h0Var = new C3.h0(this, 2, arrayList);
        LinkedList linkedList = this.f46497p0;
        if (linkedList != null) {
            linkedList.offer(h0Var);
            return;
        }
        RecyclerView.k itemAnimator = getRecyclerView().getItemAnimator();
        if (itemAnimator != null) {
            itemAnimator.h(new RecyclerView.k.a() { // from class: com.apple.android.music.player.fragment.r
                @Override // androidx.recyclerview.widget.RecyclerView.k.a
                public final void a() {
                    String str = NewPlayerQueueViewFragment.f46482J0;
                    this.f46882a.f46813V.post(h0Var);
                }
            });
        }
    }

    public final String e2() {
        if (getActivity() != null) {
            C1483x mediaBrowser = getMediaBrowser();
            Bundle bundleG = mediaBrowser != null ? mediaBrowser.g() : null;
            if (bundleG != null) {
                return bundleG.getString(MediaSessionConstants.PLAYBACK_STATE_EXTRA_SOURCE_CONTAINER_TITLE);
            }
        }
        return null;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public final void f1() {
        View[] viewArr = this.f46487D0;
        if (viewArr != null) {
            PorterDuff.Mode mode = PorterDuff.Mode.ADD;
            f1.k((View[]) Arrays.copyOf(viewArr, viewArr.length));
        }
    }

    public final NewPlayerQueueViewModel f2() {
        return (NewPlayerQueueViewModel) this.f46490G0.getValue();
    }

    public final void g2() {
        ActivityC2871t activity = getActivity();
        TopNavigationActivity topNavigationActivity = activity instanceof TopNavigationActivity ? (TopNavigationActivity) activity : null;
        if (topNavigationActivity != null) {
            BaseActivityFragment baseActivityFragmentY0 = topNavigationActivity.Y0();
            if (baseActivityFragmentY0 == null) {
                this.f46498q0 = true;
                return;
            }
            this.f46498q0 = false;
            com.apple.android.music.metrics.a aVar = new com.apple.android.music.metrics.a("NowPlaying", "UpNext", baseActivityFragmentY0);
            com.apple.android.music.metrics.b bVar = com.apple.android.music.metrics.b.INSTANCE;
            com.apple.android.music.metrics.c.i(aVar, null);
        }
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3902e
    public final RecyclerView getRecyclerView() {
        AbstractC6046oa abstractC6046oa = this.f46499r0;
        if (abstractC6046oa == null) {
            kotlin.jvm.internal.l.m("queueSheetBinding");
            throw null;
        }
        RecyclerView queueMainContent = abstractC6046oa.f73139c0;
        kotlin.jvm.internal.l.f(queueMainContent, "queueMainContent");
        return queueMainContent;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public final PlayerTransitionImageView m1() {
        AbstractC6046oa abstractC6046oa = this.f46499r0;
        if (abstractC6046oa == null) {
            kotlin.jvm.internal.l.m("queueSheetBinding");
            throw null;
        }
        PlayerTransitionImageView thumbnail = abstractC6046oa.f73136Z.f72153d0;
        kotlin.jvm.internal.l.f(thumbnail, "thumbnail");
        return thumbnail;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public final CustomMediaRouteButton n1() {
        AbstractC6046oa abstractC6046oa = this.f46499r0;
        if (abstractC6046oa == null) {
            kotlin.jvm.internal.l.m("queueSheetBinding");
            throw null;
        }
        CustomMediaRouteButton mediaRouteButton = abstractC6046oa.f73138b0.f73511Z;
        kotlin.jvm.internal.l.f(mediaRouteButton, "mediaRouteButton");
        return mediaRouteButton;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    /* JADX INFO: renamed from: o1, reason: from getter */
    public final View[] getF46699k0() {
        return this.f46487D0;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        Ah.a aVar = this.f46489F0;
        if (mediaLibraryD0 != null) {
            MediaLibrary mediaLibraryD1 = com.apple.android.medialibrary.library.a.d0();
            if (mediaLibraryD1 == null) {
                return;
            }
            aVar.c(bindToUIAndSubscribeSingle(((com.apple.android.medialibrary.library.a) mediaLibraryD1).k0(), new C1301w(this, 3), new C1302x(this, 5)));
            return;
        }
        Xh.c cVar = com.apple.android.medialibrary.library.a.f37767F;
        b bVar = new b();
        cVar.getClass();
        aVar.c(new Kh.o(cVar, bVar).j(c.f46515a, new com.apple.android.music.common.D0().a()));
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public final void onBottomSheetSlide(float f10) {
        if (this.f46506y0) {
            AnonymousClass3 anonymousClass3 = this.f46504w0;
            if (anonymousClass3 != null) {
                p100ea.a aVar = this.f46501t0;
                if (aVar == null) {
                    kotlin.jvm.internal.l.m("adapter");
                    throw null;
                }
                anonymousClass3.u1(aVar.f57197n + 1, 0);
            }
            this.f46506y0 = false;
        }
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3902e, com.apple.android.music.player.fragment.AbstractC3918m, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f46816a.f46409d0 = PlayerMainFragment.l.QUEUE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v12, types: [androidx.recyclerview.widget.RecyclerView$n, com.apple.android.music.player.fragment.NewPlayerQueueViewFragment$onCreateView$3] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        int i10 = 2;
        kotlin.jvm.internal.l.g(inflater, "inflater");
        this.f46497p0 = new LinkedList();
        postponeEnterTransition(1L, TimeUnit.SECONDS);
        if (bundle != null) {
            String str = f46482J0;
            if (bundle.containsKey(str)) {
                f46483K0 = bundle.getParcelable(str);
            }
            this.f46493l0 = true;
        } else {
            this.f46493l0 = false;
        }
        this.f46503v0 = false;
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.l.f(contextRequireContext, "requireContext(...)");
        androidx.lifecycle.C viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        e1 viewController = this.f46816a;
        kotlin.jvm.internal.l.f(viewController, "viewController");
        this.f46501t0 = new p100ea.a(contextRequireContext, viewLifecycleOwner, viewController, (PlayerActivityViewModel) this.f46491H0.getValue());
        p100ea.a aVar = this.f46501t0;
        if (aVar == null) {
            kotlin.jvm.internal.l.m("adapter");
            throw null;
        }
        com.apple.android.music.player.E0 e10 = new com.apple.android.music.player.E0(aVar, this.f46816a);
        this.f46500s0 = e10;
        AbstractC6046oa abstractC6046oa = (AbstractC6046oa) androidx.databinding.g.d(inflater, R.layout.new_fragment_player_queue_view, viewGroup, false, e10);
        this.f46499r0 = abstractC6046oa;
        if (abstractC6046oa == null) {
            kotlin.jvm.internal.l.m("queueSheetBinding");
            throw null;
        }
        abstractC6046oa.f73136Z.f72153d0.setOnResourceAction(new C1299u(this));
        AbstractC6046oa abstractC6046oa2 = this.f46499r0;
        if (abstractC6046oa2 == null) {
            kotlin.jvm.internal.l.m("queueSheetBinding");
            throw null;
        }
        abstractC6046oa2.f73136Z.f72153d0.setOnLoadFailedAction(new C1300v(this, 8));
        AbstractC6046oa abstractC6046oa3 = this.f46499r0;
        if (abstractC6046oa3 == null) {
            kotlin.jvm.internal.l.m("queueSheetBinding");
            throw null;
        }
        abstractC6046oa3.r0(this.f46817b);
        AbstractC6046oa abstractC6046oa4 = this.f46499r0;
        if (abstractC6046oa4 == null) {
            kotlin.jvm.internal.l.m("queueSheetBinding");
            throw null;
        }
        abstractC6046oa4.q0(this.f46816a);
        AbstractC6046oa abstractC6046oa5 = this.f46499r0;
        if (abstractC6046oa5 == null) {
            kotlin.jvm.internal.l.m("queueSheetBinding");
            throw null;
        }
        p100ea.a aVar2 = this.f46501t0;
        if (aVar2 == null) {
            kotlin.jvm.internal.l.m("adapter");
            throw null;
        }
        abstractC6046oa5.f73139c0.setAdapter(aVar2);
        getContext();
        ?? r13 = new LinearLayoutManager() { // from class: com.apple.android.music.player.fragment.NewPlayerQueueViewFragment.onCreateView.3
            {
                super(1);
            }

            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
            public final int I0(int i11, RecyclerView.u recycler, RecyclerView.z state) {
                kotlin.jvm.internal.l.g(recycler, "recycler");
                kotlin.jvm.internal.l.g(state, "state");
                int iI0 = super.I0(i11, recycler, state);
                if (i11 - iI0 > 0) {
                    NewPlayerQueueViewFragment newPlayerQueueViewFragment = NewPlayerQueueViewFragment.this;
                    if (newPlayerQueueViewFragment.S1().getAlpha() == 1.0f) {
                        newPlayerQueueViewFragment.N1(4, new int[0]);
                    }
                }
                return iI0;
            }

            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
            public final void t0(RecyclerView.u uVar, RecyclerView.z zVar) {
                try {
                    super.t0(uVar, zVar);
                } catch (IndexOutOfBoundsException unused) {
                    String str2 = NewPlayerQueueViewFragment.f46482J0;
                }
            }
        };
        this.f46504w0 = r13;
        AbstractC6046oa abstractC6046oa6 = this.f46499r0;
        if (abstractC6046oa6 == null) {
            kotlin.jvm.internal.l.m("queueSheetBinding");
            throw null;
        }
        abstractC6046oa6.f73139c0.setLayoutManager(r13);
        AbstractC6046oa abstractC6046oa7 = this.f46499r0;
        if (abstractC6046oa7 == null) {
            kotlin.jvm.internal.l.m("queueSheetBinding");
            throw null;
        }
        abstractC6046oa7.f73136Z.f72148Y.setEnabled(this.f46818c != null);
        AbstractC6046oa abstractC6046oa8 = this.f46499r0;
        if (abstractC6046oa8 == null) {
            kotlin.jvm.internal.l.m("queueSheetBinding");
            throw null;
        }
        ImageView playerQueue = abstractC6046oa8.f73138b0.f73516e0;
        kotlin.jvm.internal.l.f(playerQueue, "playerQueue");
        playerQueue.setSelected(true);
        AbstractC6046oa abstractC6046oa9 = this.f46499r0;
        if (abstractC6046oa9 == null) {
            kotlin.jvm.internal.l.m("queueSheetBinding");
            throw null;
        }
        AbstractC5858d8 abstractC5858d8 = abstractC6046oa9.f73136Z;
        this.f46487D0 = new View[]{abstractC5858d8.f72152c0, abstractC6046oa9.f73137a0.f30564d, abstractC5858d8.f72147X, abstractC5858d8.f72148Y, abstractC6046oa9.f73141e0, abstractC6046oa9.f73138b0.f30564d};
        View[] viewArr = {abstractC5858d8.f72153d0, abstractC5858d8.f72154e0};
        for (int i11 = 0; i11 < 2; i11++) {
            View view = viewArr[i11];
            view.setClipToOutline(true);
            view.setOutlineProvider(new d());
        }
        requireContext().getColor(R.color.player_vibrant_secondary);
        w1();
        Context contextRequireContext2 = requireContext();
        kotlin.jvm.internal.l.f(contextRequireContext2, "requireContext(...)");
        p100ea.a aVar3 = this.f46501t0;
        if (aVar3 == null) {
            kotlin.jvm.internal.l.m("adapter");
            throw null;
        }
        C3884b c3884b = new C3884b(new C3979z0(contextRequireContext2, aVar3, f2()));
        this.f46502u0 = c3884b;
        AbstractC6046oa abstractC6046oa10 = this.f46499r0;
        if (abstractC6046oa10 == null) {
            kotlin.jvm.internal.l.m("queueSheetBinding");
            throw null;
        }
        c3884b.i(abstractC6046oa10.f73139c0);
        e1 e1Var = this.f46816a;
        C3884b c3884b2 = this.f46502u0;
        if (c3884b2 == null) {
            kotlin.jvm.internal.l.m("itemTouchHelper");
            throw null;
        }
        e1Var.f46402W = c3884b2;
        AbstractC6046oa abstractC6046oa11 = this.f46499r0;
        if (abstractC6046oa11 == null) {
            kotlin.jvm.internal.l.m("queueSheetBinding");
            throw null;
        }
        e1Var.f46400U = abstractC6046oa11.f73139c0;
        FrameLayout controls = abstractC6046oa11.f73135Y;
        kotlin.jvm.internal.l.f(controls, "controls");
        if (!controls.isLaidOut() || controls.isLayoutRequested()) {
            controls.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC3925s(this));
        } else {
            AbstractC6046oa abstractC6046oa12 = this.f46499r0;
            if (abstractC6046oa12 == null) {
                kotlin.jvm.internal.l.m("queueSheetBinding");
                throw null;
            }
            RecyclerView queueMainContent = abstractC6046oa12.f73139c0;
            kotlin.jvm.internal.l.f(queueMainContent, "queueMainContent");
            queueMainContent.setPadding(queueMainContent.getPaddingLeft(), queueMainContent.getPaddingTop(), queueMainContent.getPaddingRight(), controls.getHeight());
        }
        Object enterTransition = getEnterTransition();
        p433v5.p pVar = enterTransition instanceof p433v5.p ? (p433v5.p) enterTransition : null;
        if (pVar != null) {
            pVar.a(new C3927u(pVar, this));
        } else {
            this.f46497p0 = null;
        }
        C c10 = new C(this);
        AbstractC6046oa abstractC6046oa13 = this.f46499r0;
        if (abstractC6046oa13 == null) {
            kotlin.jvm.internal.l.m("queueSheetBinding");
            throw null;
        }
        abstractC6046oa13.f73139c0.j(c10);
        p100ea.a aVar4 = this.f46501t0;
        if (aVar4 == null) {
            kotlin.jvm.internal.l.m("adapter");
            throw null;
        }
        aVar4.t(new C3931y(this, c10));
        B b10 = new B(this);
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        Ah.a aVar5 = this.f46489F0;
        if (mediaLibraryD0 != null) {
            ((com.apple.android.medialibrary.library.a) mediaLibraryD0).f37790t.i(Wh.a.f25062c).d(b10);
            aVar5.c(b10);
        } else {
            Xh.c cVar = com.apple.android.medialibrary.library.a.f37767F;
            Zc.c cVar2 = new Zc.c(b10, this);
            cVar.getClass();
            aVar5.c(new Kh.o(cVar, cVar2).j(A.f46426a, new com.apple.android.music.common.D0().a()));
        }
        AbstractC6046oa abstractC6046oa14 = this.f46499r0;
        if (abstractC6046oa14 == null) {
            kotlin.jvm.internal.l.m("queueSheetBinding");
            throw null;
        }
        abstractC6046oa14.f73136Z.f72151b0.setOnClickListener(new p035bb.d(this, i10));
        S1().setOnTouchListener(new ViewOnTouchListenerC3932z(this));
        AbstractC6046oa abstractC6046oa15 = this.f46499r0;
        if (abstractC6046oa15 == null) {
            kotlin.jvm.internal.l.m("queueSheetBinding");
            throw null;
        }
        View view2 = abstractC6046oa15.f30564d;
        kotlin.jvm.internal.l.f(view2, "getRoot(...)");
        return view2;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
        super.onDestroyView();
        this.f46504w0 = null;
        this.f46503v0 = false;
        this.f46489F0.d();
        f2().getDataItems().removeObservers(getViewLifecycleOwner());
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3902e, com.apple.android.music.player.fragment.AbstractC3918m, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onHiddenChanged(boolean z10) {
        super.onHiddenChanged(z10);
        AbstractC6046oa abstractC6046oa = this.f46499r0;
        if (abstractC6046oa == null) {
            kotlin.jvm.internal.l.m("queueSheetBinding");
            throw null;
        }
        abstractC6046oa.f73139c0.setNestedScrollingEnabled(!z10);
        if (z10) {
            this.f46813V.postDelayed(new RunnableC1303y(this, 3), 500L);
        } else if (h1(3)) {
            g2();
        }
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onResume() {
        super.onResume();
        if (!isHidden() && h1(3) && this.f46498q0) {
            g2();
        }
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onSaveInstanceState(Bundle outState) {
        kotlin.jvm.internal.l.g(outState, "outState");
        super.onSaveInstanceState(outState);
        ActivityC2871t activity = getActivity();
        if (kotlin.jvm.internal.l.c(activity != null ? Boolean.valueOf(activity.isChangingConfigurations()) : null, Boolean.TRUE)) {
            AnonymousClass3 anonymousClass3 = this.f46504w0;
            outState.putParcelable(f46482J0, anonymousClass3 != null ? anonymousClass3.w0() : null);
        }
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3902e, com.apple.android.music.player.fragment.AbstractC3918m, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.l.g(view, "view");
        super.onViewCreated(view, bundle);
        f2().getDataItems().observe(getViewLifecycleOwner(), new NewPlayerQueueViewFragment$sam$androidx_lifecycle_Observer$0(new I.E0(this, 6)));
        g2();
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public final N8.e q1() {
        if (!(getActivity() instanceof TopNavigationActivity)) {
            return null;
        }
        ActivityC2871t activity = getActivity();
        kotlin.jvm.internal.l.e(activity, "null cannot be cast to non-null type com.apple.android.music.common.activity.TopNavigationActivity");
        N8.q qVarY0 = ((TopNavigationActivity) activity).Y0();
        if (qVarY0 == null) {
            qVarY0 = new N8.b();
        }
        return new N8.e("UpNext", LocaleUtil.getSystemLyricsLanguage(), null, qVarY0);
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public final CustomTextView s1() {
        AbstractC6046oa abstractC6046oa = this.f46499r0;
        if (abstractC6046oa == null) {
            kotlin.jvm.internal.l.m("queueSheetBinding");
            throw null;
        }
        CustomTextView miniPlayerSubtitle = abstractC6046oa.f73136Z.f72149Z;
        kotlin.jvm.internal.l.f(miniPlayerSubtitle, "miniPlayerSubtitle");
        return miniPlayerSubtitle;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public final CustomTextView t1() {
        AbstractC6046oa abstractC6046oa = this.f46499r0;
        if (abstractC6046oa == null) {
            kotlin.jvm.internal.l.m("queueSheetBinding");
            throw null;
        }
        CustomTextView miniPlayerTitle = abstractC6046oa.f73136Z.f72150a0;
        kotlin.jvm.internal.l.f(miniPlayerTitle, "miniPlayerTitle");
        return miniPlayerTitle;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public final TextureView u1() {
        if (!this.f46821f) {
            return null;
        }
        AbstractC6046oa abstractC6046oa = this.f46499r0;
        if (abstractC6046oa != null) {
            return abstractC6046oa.f73136Z.f72154e0;
        }
        kotlin.jvm.internal.l.m("queueSheetBinding");
        throw null;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public final boolean x1() {
        return true;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3902e, com.apple.android.music.player.fragment.AbstractC3918m
    public final void y1(int i10) {
        super.y1(i10);
        this.f46506y0 = true;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3902e, com.apple.android.music.player.fragment.AbstractC3918m
    public final void z1(int i10) {
        super.z1(i10);
        if (isResumed() && !isHidden() && this.f46498q0) {
            g2();
        }
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3902e
    public final void a2() {
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3902e
    public final void V1(PlaybackFormat playbackFormat) {
    }
}
