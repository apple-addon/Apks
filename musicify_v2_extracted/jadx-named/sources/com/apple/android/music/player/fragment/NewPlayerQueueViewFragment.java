package com.apple.android.music.player.fragment;

import ai.C8535l;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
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
import androidx.databinding.C8878g;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bb.ViewOnClickListenerC9910d;
import bi.C10076o;
import bi.C10085x;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.C11497D0;
import com.apple.android.music.common.activity.TopNavigationActivity;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.metrics.C13330a;
import com.apple.android.music.metrics.C13332c;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.playback.player.PlaybackFormat;
import com.apple.android.music.playback.util.LocaleUtil;
import com.apple.android.music.player.C13592E0;
import com.apple.android.music.player.C13638Y0;
import com.apple.android.music.player.C13644b;
import com.apple.android.music.player.C13655e1;
import com.apple.android.music.player.C13658f1;
import com.apple.android.music.player.C13906z0;
import com.apple.android.music.player.PlayerTransitionImageView;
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
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19981l;
import p000A.C0002c;
import p017Ah.C0135a;
import p047C3.RunnableC0527h0;
import p083Dh.InterfaceC0873e;
import p083Dh.InterfaceC0875g;
import p138G8.C1602w;
import p170I.C2050E0;
import p170I.C2141q0;
import p174I3.C2246u;
import p174I3.C2248v;
import p174I3.C2250w;
import p174I3.C2252x;
import p174I3.RunnableC2254y;
import p196J4.C2806x;
import p230Kh.C3334o;
import p282N8.C3930b;
import p282N8.C3933e;
import p282N8.InterfaceC3945q;
import p475Wh.C7482a;
import p481X3.RunnableC7645l;
import p494Xh.C7847c;
import p530Zc.C8270c;
import p620ea.C18261a;
import p803oi.InterfaceC21222a;
import p829q8.AbstractC22373d8;
import p829q8.AbstractC22570oa;
import p865s3.AbstractC23015a;
import p910v5.AbstractC23659p;
import p987z3.AbstractC25712M;
import p987z3.C25746y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;", "Lcom/apple/android/music/player/fragment/e;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class NewPlayerQueueViewFragment extends AbstractC13774e {

    /* JADX INFO: renamed from: J0 */
    public static final String f47753J0 = C0002c.m10d(C19965G.f64588a.mo26494b(NewPlayerQueueViewFragment.class).mo26514h(), ".BUNDLE_RECYCLER_LAYOUT");

    /* JADX INFO: renamed from: K0 */
    public static Parcelable f47754K0;

    /* JADX INFO: renamed from: A0 */
    public float[] f47755A0;

    /* JADX INFO: renamed from: B0 */
    public int[] f47756B0;

    /* JADX INFO: renamed from: C0 */
    public float[] f47757C0;

    /* JADX INFO: renamed from: D0 */
    public View[] f47758D0;

    /* JADX INFO: renamed from: E0 */
    public String f47759E0;

    /* JADX INFO: renamed from: G0 */
    public final C9163d0 f47761G0;

    /* JADX INFO: renamed from: H0 */
    public final C9163d0 f47762H0;

    /* JADX INFO: renamed from: I0 */
    public final C1602w f47763I0;

    /* JADX INFO: renamed from: l0 */
    public boolean f47764l0;

    /* JADX INFO: renamed from: m0 */
    public boolean f47765m0;

    /* JADX INFO: renamed from: n0 */
    public boolean f47766n0;

    /* JADX INFO: renamed from: p0 */
    public LinkedList f47768p0;

    /* JADX INFO: renamed from: q0 */
    public boolean f47769q0;

    /* JADX INFO: renamed from: r0 */
    public AbstractC22570oa f47770r0;

    /* JADX INFO: renamed from: s0 */
    public C13592E0 f47771s0;

    /* JADX INFO: renamed from: t0 */
    public C18261a f47772t0;

    /* JADX INFO: renamed from: u0 */
    public C13644b f47773u0;

    /* JADX INFO: renamed from: v0 */
    public boolean f47774v0;

    /* JADX INFO: renamed from: w0 */
    public C136983 f47775w0;

    /* JADX INFO: renamed from: x0 */
    public boolean f47776x0;

    /* JADX INFO: renamed from: y0 */
    public boolean f47777y0;

    /* JADX INFO: renamed from: z0 */
    public int[] f47778z0;

    /* JADX INFO: renamed from: o0 */
    public Boolean f47767o0 = Boolean.FALSE;

    /* JADX INFO: renamed from: F0 */
    public final C0135a f47760F0 = new C0135a();

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.NewPlayerQueueViewFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13687a implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a */
        public final ArgbEvaluator f47779a = new ArgbEvaluator();

        /* JADX INFO: renamed from: b */
        public final FloatEvaluator f47780b = new FloatEvaluator();

        /* JADX INFO: renamed from: c */
        public final int[] f47781c;

        /* JADX INFO: renamed from: d */
        public final float[] f47782d;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ int f47784f;

        public C13687a(int i10) {
            this.f47784f = i10;
            AbstractC22570oa abstractC22570oa = NewPlayerQueueViewFragment.this.f47770r0;
            if (abstractC22570oa == null) {
                C19981l.m26531m("queueSheetBinding");
                throw null;
            }
            this.f47781c = abstractC22570oa.f74848d0.getBottomFadeColors();
            AbstractC22570oa abstractC22570oa2 = NewPlayerQueueViewFragment.this.f47770r0;
            if (abstractC22570oa2 != null) {
                this.f47782d = abstractC22570oa2.f74848d0.getBottomFadePositions();
            } else {
                C19981l.m26531m("queueSheetBinding");
                throw null;
            }
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator animation) {
            C19981l.m26525g(animation, "animation");
            float animatedFraction = animation.getAnimatedFraction();
            NewPlayerQueueViewFragment newPlayerQueueViewFragment = NewPlayerQueueViewFragment.this;
            int i10 = this.f47784f;
            int[] iArr = i10 == 0 ? newPlayerQueueViewFragment.f47778z0 : newPlayerQueueViewFragment.f47756B0;
            C19981l.m26522d(iArr);
            int[] iArr2 = new int[iArr.length];
            float[] fArr = i10 == 0 ? newPlayerQueueViewFragment.f47755A0 : newPlayerQueueViewFragment.f47757C0;
            C19981l.m26522d(fArr);
            float[] fArr2 = new float[fArr.length];
            int length = iArr.length;
            for (int i11 = 0; i11 < length; i11++) {
                Object objEvaluate = this.f47779a.evaluate(animatedFraction, Integer.valueOf(this.f47781c[i11]), Integer.valueOf(iArr[i11]));
                C19981l.m26523e(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
                iArr2[i11] = ((Integer) objEvaluate).intValue();
                Float fEvaluate = this.f47780b.evaluate(animatedFraction, (Number) Float.valueOf(this.f47782d[i11]), (Number) Float.valueOf(fArr[i11]));
                C19981l.m26524f(fEvaluate, "evaluate(...)");
                fArr2[i11] = fEvaluate.floatValue();
            }
            AbstractC22570oa abstractC22570oa = newPlayerQueueViewFragment.f47770r0;
            if (abstractC22570oa == null) {
                C19981l.m26531m("queueSheetBinding");
                throw null;
            }
            abstractC22570oa.f74848d0.m16110b(iArr2, fArr2);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.NewPlayerQueueViewFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13688b<T, R> implements InterfaceC0875g {
        public C13688b() {
        }

        @Override // p083Dh.InterfaceC0875g
        /* JADX INFO: renamed from: apply */
        public final Object mo32311apply(Object obj) {
            if (!((Boolean) obj).booleanValue()) {
                return Boolean.FALSE;
            }
            String str = NewPlayerQueueViewFragment.f47753J0;
            NewPlayerQueueViewFragment newPlayerQueueViewFragment = NewPlayerQueueViewFragment.this;
            MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
            if (mediaLibraryM15114d0 != null) {
                newPlayerQueueViewFragment.f47760F0.mo316c(newPlayerQueueViewFragment.bindToUIAndSubscribeSingle(((C10503a) mediaLibraryM15114d0).m15129k0(), new C2250w(newPlayerQueueViewFragment, 3), new C2252x(newPlayerQueueViewFragment, 5)));
            }
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.NewPlayerQueueViewFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13689c<T> implements InterfaceC0873e {

        /* JADX INFO: renamed from: a */
        public static final C13689c<T> f47786a = new C13689c<>();

        @Override // p083Dh.InterfaceC0873e
        public final /* bridge */ /* synthetic */ void accept(Object obj) {
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.NewPlayerQueueViewFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13690d extends ViewOutlineProvider {
        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            C19981l.m26525g(view, "view");
            C19981l.m26525g(outline, "outline");
            float dimension = view.getContext().getResources().getDimension(R.dimen.corner_radius_s);
            outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), dimension);
            view.setTag(R.id.view_outline_radius, Float.valueOf(dimension));
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.NewPlayerQueueViewFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13691e extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public C13691e() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return NewPlayerQueueViewFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.NewPlayerQueueViewFragment$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13692f extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public C13692f() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return NewPlayerQueueViewFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.NewPlayerQueueViewFragment$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13693g extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public C13693g() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory = NewPlayerQueueViewFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.NewPlayerQueueViewFragment$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13694h extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C13694h() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return NewPlayerQueueViewFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.NewPlayerQueueViewFragment$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13695i extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C13694h f47791a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C13695i(C13694h c13694h) {
            super(0);
            this.f47791a = c13694h;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f47791a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.NewPlayerQueueViewFragment$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13696j extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f47792a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C13696j(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f47792a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f47792a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.NewPlayerQueueViewFragment$k */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13697k extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f47793a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C13697k(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f47793a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f47793a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    public NewPlayerQueueViewFragment() {
        C2141q0 c2141q0 = new C2141q0(this, 4);
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C13695i(new C13694h()));
        C19966H c19966h = C19965G.f64588a;
        this.f47761G0 = C9009a0.m12306a(this, c19966h.mo26494b(NewPlayerQueueViewModel.class), new C13696j(interfaceC8534kM11030a), new C13697k(interfaceC8534kM11030a), c2141q0);
        this.f47762H0 = C9009a0.m12306a(this, c19966h.mo26494b(PlayerActivityViewModel.class), new C13691e(), new C13692f(), new C13693g());
        this.f47763I0 = new C1602w(this, 6);
    }

    public static final NewPlayerQueueViewFragment newInstance(Bundle bundle) {
        NewPlayerQueueViewFragment newPlayerQueueViewFragment = new NewPlayerQueueViewFragment();
        newPlayerQueueViewFragment.setArguments(bundle);
        return newPlayerQueueViewFragment;
    }

    @Override // p671ha.InterfaceC18895e
    /* JADX INFO: renamed from: D0 */
    public final List<View> mo16018D0() {
        AbstractC22570oa abstractC22570oa = this.f47770r0;
        if (abstractC22570oa == null) {
            return C10085x.f36819a;
        }
        if (abstractC22570oa == null) {
            C19981l.m26531m("queueSheetBinding");
            throw null;
        }
        AbstractC22373d8 abstractC22373d8 = abstractC22570oa.f74844Z;
        LinearLayout linearLayout = abstractC22373d8.f73860c0;
        if (abstractC22570oa == null) {
            C19981l.m26531m("queueSheetBinding");
            throw null;
        }
        View view = abstractC22570oa.f74845a0.f31017d;
        if (abstractC22570oa == null) {
            C19981l.m26531m("queueSheetBinding");
            throw null;
        }
        ImageView imageView = abstractC22373d8.f73855X;
        if (abstractC22570oa == null) {
            C19981l.m26531m("queueSheetBinding");
            throw null;
        }
        ImageView imageView2 = abstractC22373d8.f73856Y;
        if (abstractC22570oa == null) {
            C19981l.m26531m("queueSheetBinding");
            throw null;
        }
        if (abstractC22570oa == null) {
            C19981l.m26531m("queueSheetBinding");
            throw null;
        }
        if (abstractC22570oa != null) {
            return C10076o.m14390t(linearLayout, view, imageView, imageView2, abstractC22570oa.f74849e0, abstractC22570oa.f74848d0, abstractC22570oa.f74843Y);
        }
        C19981l.m26531m("queueSheetBinding");
        throw null;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13774e, com.apple.android.music.player.fragment.AbstractC13790m
    /* JADX INFO: renamed from: D1 */
    public final void mo17326D1() {
        C13655e1 c13655e1;
        super.mo17326D1();
        if (getActivity() == null || (c13655e1 = this.f48088a) == null) {
            return;
        }
        AbstractC22570oa abstractC22570oa = this.f47770r0;
        if (abstractC22570oa != null) {
            abstractC22570oa.mo29012q0(c13655e1);
        } else {
            C19981l.m26531m("queueSheetBinding");
            throw null;
        }
    }

    @Override // p671ha.InterfaceC18895e
    /* JADX INFO: renamed from: O */
    public final Map<View, String> mo16019O(PlayerMainFragment.EnumC13745l destination) {
        C19981l.m26525g(destination, "destination");
        ArrayMap arrayMap = new ArrayMap();
        AbstractC22570oa abstractC22570oa = this.f47770r0;
        if (abstractC22570oa == null) {
            C19981l.m26531m("queueSheetBinding");
            throw null;
        }
        arrayMap.put(abstractC22570oa.f74844Z.f73859b0, destination.m17410g(PlayerMainFragment.EnumC13746m.COVER_ART_CONTAINER));
        AbstractC22570oa abstractC22570oa2 = this.f47770r0;
        if (abstractC22570oa2 == null) {
            C19981l.m26531m("queueSheetBinding");
            throw null;
        }
        arrayMap.put(abstractC22570oa2.f74844Z.f73861d0, destination.m17410g(PlayerMainFragment.EnumC13746m.COVER_ART_IMAGE));
        AbstractC22570oa abstractC22570oa3 = this.f47770r0;
        if (abstractC22570oa3 != null) {
            arrayMap.put(abstractC22570oa3.f74844Z.f73862e0, destination.m17410g(PlayerMainFragment.EnumC13746m.VIDEO_SURFACE));
            return arrayMap;
        }
        C19981l.m26531m("queueSheetBinding");
        throw null;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13774e
    /* JADX INFO: renamed from: P1, reason: from getter */
    public final C13592E0 getF47771s0() {
        return this.f47771s0;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13774e
    /* JADX INFO: renamed from: Q1 */
    public final Animator mo17328Q1(int i10) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        if (this.f47756B0 != null) {
            if (i10 == 0) {
                valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
            } else {
                valueAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
            }
            valueAnimatorOfFloat.addUpdateListener(new C13687a(i10));
        }
        return valueAnimatorOfFloat;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13774e
    /* JADX INFO: renamed from: R1 */
    public final View mo17329R1() {
        boolean z10 = this.f48089b.f47574a;
        AbstractC22570oa abstractC22570oa = this.f47770r0;
        if (z10) {
            if (abstractC22570oa == null) {
                C19981l.m26531m("queueSheetBinding");
                throw null;
            }
            View view = abstractC22570oa.f74846b0.f75218Y.f31017d;
            C19981l.m26524f(view, "getRoot(...)");
            return view;
        }
        if (abstractC22570oa == null) {
            C19981l.m26531m("queueSheetBinding");
            throw null;
        }
        View view2 = abstractC22570oa.f74846b0.f75227h0.f31017d;
        C19981l.m26524f(view2, "getRoot(...)");
        return view2;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13774e
    /* JADX INFO: renamed from: S1 */
    public final View mo17330S1() {
        AbstractC22570oa abstractC22570oa = this.f47770r0;
        if (abstractC22570oa == null) {
            C19981l.m26531m("queueSheetBinding");
            throw null;
        }
        View view = abstractC22570oa.f74846b0.f31017d;
        C19981l.m26524f(view, "getRoot(...)");
        return view;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13774e
    /* JADX INFO: renamed from: T1 */
    public final View mo17331T1() {
        return null;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13774e
    /* JADX INFO: renamed from: U1 */
    public final InterfaceC0873e<CollectionItemView> mo17332U1() {
        return this.f47763I0;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13774e
    /* JADX INFO: renamed from: W1 */
    public final boolean mo17334W1() {
        AbstractC22570oa abstractC22570oa = this.f47770r0;
        if (abstractC22570oa == null) {
            C19981l.m26531m("queueSheetBinding");
            throw null;
        }
        int height = abstractC22570oa.f74842X.getHeight();
        AbstractC22570oa abstractC22570oa2 = this.f47770r0;
        if (abstractC22570oa2 == null) {
            C19981l.m26531m("queueSheetBinding");
            throw null;
        }
        int top = height - abstractC22570oa2.f74843Y.getTop();
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        int dimensionPixelSize = AppleMusicApplication.C10541a.m15193a().getResources().getDimensionPixelSize(R.dimen.queue_bottom_gradient_height);
        int i10 = top + dimensionPixelSize;
        AbstractC22570oa abstractC22570oa3 = this.f47770r0;
        if (abstractC22570oa3 == null) {
            C19981l.m26531m("queueSheetBinding");
            throw null;
        }
        abstractC22570oa3.f74848d0.m16112d(0, i10);
        int[] iArr = {-16777216, 0, 0};
        this.f47778z0 = iArr;
        float[] fArr = {0.0f, dimensionPixelSize / i10, 1.0f};
        this.f47755A0 = fArr;
        AbstractC22570oa abstractC22570oa4 = this.f47770r0;
        if (abstractC22570oa4 == null) {
            C19981l.m26531m("queueSheetBinding");
            throw null;
        }
        abstractC22570oa4.f74848d0.m16110b(iArr, fArr);
        this.f47756B0 = new int[]{-16777216, -16777216, -16777216};
        this.f47757C0 = new float[]{0.0f, 0.5f, 1.0f};
        return height > 0;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
    @Override // com.apple.android.music.player.fragment.AbstractC13774e
    /* JADX INFO: renamed from: X1 */
    public final void mo17335X1(int i10) {
        C2806x mediaBrowser = getMediaBrowser();
        if (mediaBrowser != null) {
            Bundle bundleM4108g = mediaBrowser.m4108g();
            C19981l.m26524f(bundleM4108g, "getSessionExtras(...)");
            boolean z10 = bundleM4108g.getBoolean(MediaSessionConstants.PLAYBACK_STATE_EXTRA_CAN_PREPEND_TO_QUEUE, true);
            C13638Y0 c13638y0 = this.f48089b;
            c13638y0.f47572Y = z10;
            c13638y0.notifyPropertyChanged(67);
            int i11 = bundleM4108g.getInt(MediaSessionConstants.PLAYBACK_STATE_EXTRA_NUM_REPEATABLE_TRACKS);
            NewPlayerQueueViewModel newPlayerQueueViewModelM17342f2 = m17342f2();
            ?? r10 = this.f48090c;
            newPlayerQueueViewModelM17342f2.updateNumberOfMoreSongsTitle(i11, r10 != 0 ? Integer.valueOf(r10.getTrackNumber()) : null);
            m17342f2().updateRepeatModeTitle(m17340e2(), i11);
            this.f47774v0 = true;
            AbstractC22570oa abstractC22570oa = this.f47770r0;
            if (abstractC22570oa != null) {
                abstractC22570oa.mo29013r0(this.f48089b);
            } else {
                C19981l.m26531m("queueSheetBinding");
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
    @Override // com.apple.android.music.player.fragment.AbstractC13774e
    /* JADX INFO: renamed from: b2 */
    public final void mo17337b2(C25746y metadata, BaseContentItem baseContentItem, AbstractC13774e.c cVar) {
        C19981l.m26525g(metadata, "metadata");
        BaseContentItem baseContentItem2 = this.f48018Z;
        this.f47759E0 = baseContentItem2 != null ? baseContentItem2.getId() : null;
        super.mo17337b2(metadata, baseContentItem, cVar);
        if (cVar.f48033a) {
            AbstractC22570oa abstractC22570oa = this.f47770r0;
            if (abstractC22570oa == 0) {
                C19981l.m26531m("queueSheetBinding");
                throw null;
            }
            abstractC22570oa.mo29011p0(this.f48090c);
            AbstractC22570oa abstractC22570oa2 = this.f47770r0;
            if (abstractC22570oa2 == null) {
                C19981l.m26531m("queueSheetBinding");
                throw null;
            }
            abstractC22570oa2.f74844Z.f73856Y.setEnabled(this.f48090c != null);
            AbstractC22570oa abstractC22570oa3 = this.f47770r0;
            if (abstractC22570oa3 == null) {
                C19981l.m26531m("queueSheetBinding");
                throw null;
            }
            abstractC22570oa3.mo29010o0(baseContentItem);
            Bundle bundle = metadata.f89108J;
            String string = bundle != null ? bundle.getString(MediaSessionConstants.METADATA_KEY_ARTIST_ID) : null;
            AbstractC22570oa abstractC22570oa4 = this.f47770r0;
            if (abstractC22570oa4 == null) {
                C19981l.m26531m("queueSheetBinding");
                throw null;
            }
            abstractC22570oa4.setArtistId(string);
            AbstractC22570oa abstractC22570oa5 = this.f47770r0;
            if (abstractC22570oa5 == null) {
                C19981l.m26531m("queueSheetBinding");
                throw null;
            }
            abstractC22570oa5.m11694n();
            m17342f2().updateContinuePlayingSubtitle(m17340e2());
        }
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13774e
    /* JADX INFO: renamed from: c2 */
    public final void mo17338c2(AbstractC25712M abstractC25712M) {
        final RunnableC7645l runnableC7645l = new RunnableC7645l(this, 1, abstractC25712M);
        LinkedList linkedList = this.f47768p0;
        if (linkedList != null) {
            linkedList.offer(runnableC7645l);
            return;
        }
        RecyclerView.AbstractC9410k itemAnimator = getRecyclerView().getItemAnimator();
        if (itemAnimator != null) {
            itemAnimator.m13554h(new RecyclerView.AbstractC9410k.a() { // from class: com.apple.android.music.player.fragment.p
                @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9410k.a
                /* JADX INFO: renamed from: a */
                public final void mo13557a() {
                    String str = NewPlayerQueueViewFragment.f47753J0;
                    this.f48150a.f48085V.post(runnableC7645l);
                }
            });
        }
    }

    /* JADX INFO: renamed from: d2 */
    public final void m17339d2(AbstractC10525l abstractC10525l) {
        ArrayList arrayList = new ArrayList();
        int itemCount = abstractC10525l.getItemCount();
        for (int i10 = 0; i10 < itemCount; i10++) {
            CollectionItemView itemAtIndex = abstractC10525l.getItemAtIndex(i10);
            if (itemAtIndex != null) {
                arrayList.add(itemAtIndex);
            }
        }
        abstractC10525l.release();
        final RunnableC0527h0 runnableC0527h0 = new RunnableC0527h0(this, 2, arrayList);
        LinkedList linkedList = this.f47768p0;
        if (linkedList != null) {
            linkedList.offer(runnableC0527h0);
            return;
        }
        RecyclerView.AbstractC9410k itemAnimator = getRecyclerView().getItemAnimator();
        if (itemAnimator != null) {
            itemAnimator.m13554h(new RecyclerView.AbstractC9410k.a() { // from class: com.apple.android.music.player.fragment.r
                @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9410k.a
                /* JADX INFO: renamed from: a */
                public final void mo13557a() {
                    String str = NewPlayerQueueViewFragment.f47753J0;
                    this.f48156a.f48085V.post(runnableC0527h0);
                }
            });
        }
    }

    /* JADX INFO: renamed from: e2 */
    public final String m17340e2() {
        if (getActivity() != null) {
            C2806x mediaBrowser = getMediaBrowser();
            Bundle bundleM4108g = mediaBrowser != null ? mediaBrowser.m4108g() : null;
            if (bundleM4108g != null) {
                return bundleM4108g.getString(MediaSessionConstants.PLAYBACK_STATE_EXTRA_SOURCE_CONTAINER_TITLE);
            }
        }
        return null;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13790m
    /* JADX INFO: renamed from: f1 */
    public final void mo17341f1() {
        View[] viewArr = this.f47758D0;
        if (viewArr != null) {
            PorterDuff.Mode mode = PorterDuff.Mode.ADD;
            C13658f1.m17318k((View[]) Arrays.copyOf(viewArr, viewArr.length));
        }
    }

    /* JADX INFO: renamed from: f2 */
    public final NewPlayerQueueViewModel m17342f2() {
        return (NewPlayerQueueViewModel) this.f47761G0.getValue();
    }

    /* JADX INFO: renamed from: g2 */
    public final void m17343g2() {
        ActivityC9033t activity = getActivity();
        TopNavigationActivity topNavigationActivity = activity instanceof TopNavigationActivity ? (TopNavigationActivity) activity : null;
        if (topNavigationActivity != null) {
            BaseActivityFragment baseActivityFragmentMo15792Y0 = topNavigationActivity.mo15792Y0();
            if (baseActivityFragmentMo15792Y0 == null) {
                this.f47769q0 = true;
                return;
            }
            this.f47769q0 = false;
            C13330a c13330a = new C13330a("NowPlaying", "UpNext", baseActivityFragmentMo15792Y0);
            EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
            C13332c.m16938i(c13330a, null);
        }
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13774e
    public final RecyclerView getRecyclerView() {
        AbstractC22570oa abstractC22570oa = this.f47770r0;
        if (abstractC22570oa == null) {
            C19981l.m26531m("queueSheetBinding");
            throw null;
        }
        RecyclerView queueMainContent = abstractC22570oa.f74847c0;
        C19981l.m26524f(queueMainContent, "queueMainContent");
        return queueMainContent;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13790m
    /* JADX INFO: renamed from: m1 */
    public final PlayerTransitionImageView mo17344m1() {
        AbstractC22570oa abstractC22570oa = this.f47770r0;
        if (abstractC22570oa == null) {
            C19981l.m26531m("queueSheetBinding");
            throw null;
        }
        PlayerTransitionImageView thumbnail = abstractC22570oa.f74844Z.f73861d0;
        C19981l.m26524f(thumbnail, "thumbnail");
        return thumbnail;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13790m
    /* JADX INFO: renamed from: n1 */
    public final CustomMediaRouteButton mo17345n1() {
        AbstractC22570oa abstractC22570oa = this.f47770r0;
        if (abstractC22570oa == null) {
            C19981l.m26531m("queueSheetBinding");
            throw null;
        }
        CustomMediaRouteButton mediaRouteButton = abstractC22570oa.f74846b0.f75219Z;
        C19981l.m26524f(mediaRouteButton, "mediaRouteButton");
        return mediaRouteButton;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13790m
    /* JADX INFO: renamed from: o1, reason: from getter */
    public final View[] getF47971k0() {
        return this.f47758D0;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        C0135a c0135a = this.f47760F0;
        if (mediaLibraryM15114d0 != null) {
            MediaLibrary mediaLibraryM15114d1 = C10503a.m15114d0();
            if (mediaLibraryM15114d1 == null) {
                return;
            }
            c0135a.mo316c(bindToUIAndSubscribeSingle(((C10503a) mediaLibraryM15114d1).m15129k0(), new C2250w(this, 3), new C2252x(this, 5)));
            return;
        }
        C7847c c7847c = C10503a.f38360F;
        C13688b c13688b = new C13688b();
        c7847c.getClass();
        c0135a.mo316c(new C3334o(c7847c, c13688b).m32279j(C13689c.f47786a, new C11497D0().m15767a()));
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13790m
    public final void onBottomSheetSlide(float f10) {
        if (this.f47777y0) {
            C136983 c136983 = this.f47775w0;
            if (c136983 != null) {
                C18261a c18261a = this.f47772t0;
                if (c18261a == null) {
                    C19981l.m26531m("adapter");
                    throw null;
                }
                c136983.mo13417u1(c18261a.f58713n + 1, 0);
            }
            this.f47777y0 = false;
        }
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13774e, com.apple.android.music.player.fragment.AbstractC13790m, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f48088a.f47680d0 = PlayerMainFragment.EnumC13745l.QUEUE;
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
    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        int i10 = 2;
        C19981l.m26525g(inflater, "inflater");
        this.f47768p0 = new LinkedList();
        postponeEnterTransition(1L, TimeUnit.SECONDS);
        if (bundle != null) {
            String str = f47753J0;
            if (bundle.containsKey(str)) {
                f47754K0 = bundle.getParcelable(str);
            }
            this.f47764l0 = true;
        } else {
            this.f47764l0 = false;
        }
        this.f47774v0 = false;
        Context contextRequireContext = requireContext();
        C19981l.m26524f(contextRequireContext, "requireContext(...)");
        InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C13655e1 viewController = this.f48088a;
        C19981l.m26524f(viewController, "viewController");
        this.f47772t0 = new C18261a(contextRequireContext, viewLifecycleOwner, viewController, (PlayerActivityViewModel) this.f47762H0.getValue());
        C18261a c18261a = this.f47772t0;
        if (c18261a == null) {
            C19981l.m26531m("adapter");
            throw null;
        }
        C13592E0 c13592e0 = new C13592E0(c18261a, this.f48088a);
        this.f47771s0 = c13592e0;
        AbstractC22570oa abstractC22570oa = (AbstractC22570oa) C8878g.m11715d(inflater, R.layout.new_fragment_player_queue_view, viewGroup, false, c13592e0);
        this.f47770r0 = abstractC22570oa;
        if (abstractC22570oa == null) {
            C19981l.m26531m("queueSheetBinding");
            throw null;
        }
        abstractC22570oa.f74844Z.f73861d0.setOnResourceAction(new C2246u(this));
        AbstractC22570oa abstractC22570oa2 = this.f47770r0;
        if (abstractC22570oa2 == null) {
            C19981l.m26531m("queueSheetBinding");
            throw null;
        }
        abstractC22570oa2.f74844Z.f73861d0.setOnLoadFailedAction(new C2248v(this, 8));
        AbstractC22570oa abstractC22570oa3 = this.f47770r0;
        if (abstractC22570oa3 == null) {
            C19981l.m26531m("queueSheetBinding");
            throw null;
        }
        abstractC22570oa3.mo29013r0(this.f48089b);
        AbstractC22570oa abstractC22570oa4 = this.f47770r0;
        if (abstractC22570oa4 == null) {
            C19981l.m26531m("queueSheetBinding");
            throw null;
        }
        abstractC22570oa4.mo29012q0(this.f48088a);
        AbstractC22570oa abstractC22570oa5 = this.f47770r0;
        if (abstractC22570oa5 == null) {
            C19981l.m26531m("queueSheetBinding");
            throw null;
        }
        C18261a c18261a2 = this.f47772t0;
        if (c18261a2 == null) {
            C19981l.m26531m("adapter");
            throw null;
        }
        abstractC22570oa5.f74847c0.setAdapter(c18261a2);
        getContext();
        ?? r13 = new LinearLayoutManager() { // from class: com.apple.android.music.player.fragment.NewPlayerQueueViewFragment.onCreateView.3
            {
                super(1);
            }

            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC9413n
            /* JADX INFO: renamed from: I0 */
            public final int mo13338I0(int i11, RecyclerView.C9420u recycler, RecyclerView.C9425z state) {
                C19981l.m26525g(recycler, "recycler");
                C19981l.m26525g(state, "state");
                int iMo13338I0 = super.mo13338I0(i11, recycler, state);
                if (i11 - iMo13338I0 > 0) {
                    NewPlayerQueueViewFragment newPlayerQueueViewFragment = NewPlayerQueueViewFragment.this;
                    if (newPlayerQueueViewFragment.mo17330S1().getAlpha() == 1.0f) {
                        newPlayerQueueViewFragment.m17432N1(4, new int[0]);
                    }
                }
                return iMo13338I0;
            }

            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC9413n
            /* JADX INFO: renamed from: t0 */
            public final void mo13357t0(RecyclerView.C9420u c9420u, RecyclerView.C9425z c9425z) {
                try {
                    super.mo13357t0(c9420u, c9425z);
                } catch (IndexOutOfBoundsException unused) {
                    String str2 = NewPlayerQueueViewFragment.f47753J0;
                }
            }
        };
        this.f47775w0 = r13;
        AbstractC22570oa abstractC22570oa6 = this.f47770r0;
        if (abstractC22570oa6 == null) {
            C19981l.m26531m("queueSheetBinding");
            throw null;
        }
        abstractC22570oa6.f74847c0.setLayoutManager(r13);
        AbstractC22570oa abstractC22570oa7 = this.f47770r0;
        if (abstractC22570oa7 == null) {
            C19981l.m26531m("queueSheetBinding");
            throw null;
        }
        abstractC22570oa7.f74844Z.f73856Y.setEnabled(this.f48090c != null);
        AbstractC22570oa abstractC22570oa8 = this.f47770r0;
        if (abstractC22570oa8 == null) {
            C19981l.m26531m("queueSheetBinding");
            throw null;
        }
        ImageView playerQueue = abstractC22570oa8.f74846b0.f75224e0;
        C19981l.m26524f(playerQueue, "playerQueue");
        playerQueue.setSelected(true);
        AbstractC22570oa abstractC22570oa9 = this.f47770r0;
        if (abstractC22570oa9 == null) {
            C19981l.m26531m("queueSheetBinding");
            throw null;
        }
        AbstractC22373d8 abstractC22373d8 = abstractC22570oa9.f74844Z;
        this.f47758D0 = new View[]{abstractC22373d8.f73860c0, abstractC22570oa9.f74845a0.f31017d, abstractC22373d8.f73855X, abstractC22373d8.f73856Y, abstractC22570oa9.f74849e0, abstractC22570oa9.f74846b0.f31017d};
        View[] viewArr = {abstractC22373d8.f73861d0, abstractC22373d8.f73862e0};
        for (int i11 = 0; i11 < 2; i11++) {
            View view = viewArr[i11];
            view.setClipToOutline(true);
            view.setOutlineProvider(new C13690d());
        }
        requireContext().getColor(R.color.player_vibrant_secondary);
        m17450w1();
        Context contextRequireContext2 = requireContext();
        C19981l.m26524f(contextRequireContext2, "requireContext(...)");
        C18261a c18261a3 = this.f47772t0;
        if (c18261a3 == null) {
            C19981l.m26531m("adapter");
            throw null;
        }
        C13644b c13644b = new C13644b(new C13906z0(contextRequireContext2, c18261a3, m17342f2()));
        this.f47773u0 = c13644b;
        AbstractC22570oa abstractC22570oa10 = this.f47770r0;
        if (abstractC22570oa10 == null) {
            C19981l.m26531m("queueSheetBinding");
            throw null;
        }
        c13644b.m13752i(abstractC22570oa10.f74847c0);
        C13655e1 c13655e1 = this.f48088a;
        C13644b c13644b2 = this.f47773u0;
        if (c13644b2 == null) {
            C19981l.m26531m("itemTouchHelper");
            throw null;
        }
        c13655e1.f47673W = c13644b2;
        AbstractC22570oa abstractC22570oa11 = this.f47770r0;
        if (abstractC22570oa11 == null) {
            C19981l.m26531m("queueSheetBinding");
            throw null;
        }
        c13655e1.f47671U = abstractC22570oa11.f74847c0;
        FrameLayout controls = abstractC22570oa11.f74843Y;
        C19981l.m26524f(controls, "controls");
        if (!controls.isLaidOut() || controls.isLayoutRequested()) {
            controls.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC13802s(this));
        } else {
            AbstractC22570oa abstractC22570oa12 = this.f47770r0;
            if (abstractC22570oa12 == null) {
                C19981l.m26531m("queueSheetBinding");
                throw null;
            }
            RecyclerView queueMainContent = abstractC22570oa12.f74847c0;
            C19981l.m26524f(queueMainContent, "queueMainContent");
            queueMainContent.setPadding(queueMainContent.getPaddingLeft(), queueMainContent.getPaddingTop(), queueMainContent.getPaddingRight(), controls.getHeight());
        }
        Object enterTransition = getEnterTransition();
        AbstractC23659p abstractC23659p = enterTransition instanceof AbstractC23659p ? (AbstractC23659p) enterTransition : null;
        if (abstractC23659p != null) {
            abstractC23659p.m30017a(new C13806u(abstractC23659p, this));
        } else {
            this.f47768p0 = null;
        }
        C13663C c13663c = new C13663C(this);
        AbstractC22570oa abstractC22570oa13 = this.f47770r0;
        if (abstractC22570oa13 == null) {
            C19981l.m26531m("queueSheetBinding");
            throw null;
        }
        abstractC22570oa13.f74847c0.m13478j(c13663c);
        C18261a c18261a4 = this.f47772t0;
        if (c18261a4 == null) {
            C19981l.m26531m("adapter");
            throw null;
        }
        c18261a4.m13538t(new C13814y(this, c13663c));
        C13661B c13661b = new C13661B(this);
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        C0135a c0135a = this.f47760F0;
        if (mediaLibraryM15114d0 != null) {
            ((C10503a) mediaLibraryM15114d0).f38384t.m32278i(C7482a.f25399c).mo32274d(c13661b);
            c0135a.mo316c(c13661b);
        } else {
            C7847c c7847c = C10503a.f38360F;
            C8270c c8270c = new C8270c(c13661b, this);
            c7847c.getClass();
            c0135a.mo316c(new C3334o(c7847c, c8270c).m32279j(C13659A.f47697a, new C11497D0().m15767a()));
        }
        AbstractC22570oa abstractC22570oa14 = this.f47770r0;
        if (abstractC22570oa14 == null) {
            C19981l.m26531m("queueSheetBinding");
            throw null;
        }
        abstractC22570oa14.f74844Z.f73859b0.setOnClickListener(new ViewOnClickListenerC9910d(this, i10));
        mo17330S1().setOnTouchListener(new ViewOnTouchListenerC13816z(this));
        AbstractC22570oa abstractC22570oa15 = this.f47770r0;
        if (abstractC22570oa15 == null) {
            C19981l.m26531m("queueSheetBinding");
            throw null;
        }
        View view2 = abstractC22570oa15.f31017d;
        C19981l.m26524f(view2, "getRoot(...)");
        return view2;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13790m, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroyView() {
        super.onDestroyView();
        this.f47775w0 = null;
        this.f47774v0 = false;
        this.f47760F0.m317d();
        m17342f2().getDataItems().removeObservers(getViewLifecycleOwner());
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13774e, com.apple.android.music.player.fragment.AbstractC13790m, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onHiddenChanged(boolean z10) {
        super.onHiddenChanged(z10);
        AbstractC22570oa abstractC22570oa = this.f47770r0;
        if (abstractC22570oa == null) {
            C19981l.m26531m("queueSheetBinding");
            throw null;
        }
        abstractC22570oa.f74847c0.setNestedScrollingEnabled(!z10);
        if (z10) {
            this.f48085V.postDelayed(new RunnableC2254y(this, 3), 500L);
        } else if (m17446h1(3)) {
            m17343g2();
        }
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13790m, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onResume() {
        super.onResume();
        if (!isHidden() && m17446h1(3) && this.f47769q0) {
            m17343g2();
        }
    }

    @Override // com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onSaveInstanceState(Bundle outState) {
        C19981l.m26525g(outState, "outState");
        super.onSaveInstanceState(outState);
        ActivityC9033t activity = getActivity();
        if (C19981l.m26521c(activity != null ? Boolean.valueOf(activity.isChangingConfigurations()) : null, Boolean.TRUE)) {
            C136983 c136983 = this.f47775w0;
            outState.putParcelable(f47753J0, c136983 != null ? c136983.mo13422w0() : null);
        }
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13774e, com.apple.android.music.player.fragment.AbstractC13790m, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, bundle);
        m17342f2().getDataItems().observe(getViewLifecycleOwner(), new NewPlayerQueueViewFragment$sam$androidx_lifecycle_Observer$0(new C2050E0(this, 6)));
        m17343g2();
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13790m
    /* JADX INFO: renamed from: q1 */
    public final C3933e mo17347q1() {
        if (!(getActivity() instanceof TopNavigationActivity)) {
            return null;
        }
        ActivityC9033t activity = getActivity();
        C19981l.m26523e(activity, "null cannot be cast to non-null type com.apple.android.music.common.activity.TopNavigationActivity");
        InterfaceC3945q interfaceC3945qMo15792Y0 = ((TopNavigationActivity) activity).mo15792Y0();
        if (interfaceC3945qMo15792Y0 == null) {
            interfaceC3945qMo15792Y0 = new C3930b();
        }
        return new C3933e("UpNext", LocaleUtil.getSystemLyricsLanguage(), null, interfaceC3945qMo15792Y0);
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13790m
    /* JADX INFO: renamed from: s1 */
    public final CustomTextView mo17348s1() {
        AbstractC22570oa abstractC22570oa = this.f47770r0;
        if (abstractC22570oa == null) {
            C19981l.m26531m("queueSheetBinding");
            throw null;
        }
        CustomTextView miniPlayerSubtitle = abstractC22570oa.f74844Z.f73857Z;
        C19981l.m26524f(miniPlayerSubtitle, "miniPlayerSubtitle");
        return miniPlayerSubtitle;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13790m
    /* JADX INFO: renamed from: t1 */
    public final CustomTextView mo17349t1() {
        AbstractC22570oa abstractC22570oa = this.f47770r0;
        if (abstractC22570oa == null) {
            C19981l.m26531m("queueSheetBinding");
            throw null;
        }
        CustomTextView miniPlayerTitle = abstractC22570oa.f74844Z.f73858a0;
        C19981l.m26524f(miniPlayerTitle, "miniPlayerTitle");
        return miniPlayerTitle;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13790m
    /* JADX INFO: renamed from: u1 */
    public final TextureView mo17350u1() {
        if (!this.f48093f) {
            return null;
        }
        AbstractC22570oa abstractC22570oa = this.f47770r0;
        if (abstractC22570oa != null) {
            return abstractC22570oa.f74844Z.f73862e0;
        }
        C19981l.m26531m("queueSheetBinding");
        throw null;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13790m
    /* JADX INFO: renamed from: x1 */
    public final boolean mo17351x1() {
        return true;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13774e, com.apple.android.music.player.fragment.AbstractC13790m
    /* JADX INFO: renamed from: y1 */
    public final void mo17352y1(int i10) {
        super.mo17352y1(i10);
        this.f47777y0 = true;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13774e, com.apple.android.music.player.fragment.AbstractC13790m
    /* JADX INFO: renamed from: z1 */
    public final void mo17353z1(int i10) {
        super.mo17353z1(i10);
        if (isResumed() && !isHidden() && this.f47769q0) {
            m17343g2();
        }
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13774e
    /* JADX INFO: renamed from: a2 */
    public final void mo17336a2() {
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13774e
    /* JADX INFO: renamed from: V1 */
    public final void mo17333V1(PlaybackFormat playbackFormat) {
    }
}
