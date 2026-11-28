package com.apple.android.music.player.fragment;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Matrix;
import android.os.Bundle;
import android.os.Message;
import android.util.Property;
import android.util.Size;
import android.util.SparseArray;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.playback.PlaybackExtras;
import com.apple.android.music.playback.player.PlaybackFormat;
import com.apple.android.music.player.C13592E0;
import com.apple.android.music.player.C13616P;
import com.apple.android.music.player.C13638Y0;
import com.apple.android.music.player.C13653e;
import com.apple.android.music.player.C13655e1;
import com.apple.android.music.player.C13658f1;
import com.google.android.exoplayer2.C16311C;
import java.util.Arrays;
import p083Dh.InterfaceC0873e;
import p118F9.C1363i;
import p196J4.C2544B;
import p196J4.C2775r4;
import p196J4.C2799v4;
import p196J4.C2806x;
import p533Zf.InterfaceFutureC8297q;
import p671ha.InterfaceC18895e;
import p987z3.AbstractC25712M;
import p987z3.C25721W;
import p987z3.C25738q;
import p987z3.C25746y;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC13774e extends AbstractC13790m implements InterfaceC18895e {

    /* JADX INFO: renamed from: k0 */
    public static final /* synthetic */ int f48017k0 = 0;

    /* JADX INFO: renamed from: Z */
    public BaseContentItem f48018Z;

    /* JADX INFO: renamed from: a0 */
    public byte[] f48019a0;

    /* JADX INFO: renamed from: b0 */
    public AnimatorSet f48020b0;

    /* JADX INFO: renamed from: c0 */
    public Size f48021c0;

    /* JADX INFO: renamed from: d0 */
    public Matrix f48022d0;

    /* JADX INFO: renamed from: e0 */
    public final d f48023e0 = new d();

    /* JADX INFO: renamed from: f0 */
    public final e f48024f0 = new e();

    /* JADX INFO: renamed from: g0 */
    public boolean f48025g0 = false;

    /* JADX INFO: renamed from: h0 */
    public boolean f48026h0 = false;

    /* JADX INFO: renamed from: i0 */
    public int f48027i0 = 0;

    /* JADX INFO: renamed from: j0 */
    public AccessibilityManager f48028j0;

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public boolean f48029a = false;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f48030b;

        public a(int i10) {
            this.f48030b = i10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            this.f48029a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            AbstractC13774e.this.mo17368Y1(this.f48030b, this.f48029a);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            AbstractC13774e abstractC13774e = AbstractC13774e.this;
            if (abstractC13774e.mo17330S1().getAlpha() == 1.0f) {
                abstractC13774e.m17432N1(4, new int[0]);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.e$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c {

        /* JADX INFO: renamed from: a */
        public boolean f48033a;

        /* JADX INFO: renamed from: b */
        public boolean f48034b;

        /* JADX INFO: renamed from: c */
        public boolean f48035c;
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.e$d */
    /* JADX INFO: compiled from: MusicApp */
    public class d implements InterfaceC25705F.c {

        /* JADX INFO: renamed from: a */
        public boolean f48036a;

        public d() {
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onEvents(InterfaceC25705F interfaceC25705F, InterfaceC25705F.b bVar) {
            C25738q c25738q = bVar.f88380a;
            boolean zM32148a = c25738q.m32148a(4, 5);
            AbstractC13774e abstractC13774e = AbstractC13774e.this;
            if (zM32148a) {
                int playbackState = interfaceC25705F.getPlaybackState();
                boolean playWhenReady = interfaceC25705F.getPlayWhenReady();
                this.f48036a = playWhenReady;
                int iM17309b = C13658f1.m17309b(playbackState, playWhenReady);
                C13638Y0 c13638y0 = abstractC13774e.f48089b;
                c13638y0.f47577d = iM17309b;
                c13638y0.notifyPropertyChanged(326);
                abstractC13774e.m17442K1();
                C13658f1.m17317j(interfaceC25705F, abstractC13774e.f48089b);
                abstractC13774e.f48088a.f47672V = abstractC13774e.f48089b;
                if (iM17309b == 0 || iM17309b == 1) {
                    abstractC13774e.f48085V.sendEmptyMessageDelayed(R.id.message_update_progress, 100L);
                }
                abstractC13774e.mo17335X1(playbackState);
                if (iM17309b == 1) {
                    abstractC13774e.m17433O1();
                    abstractC13774e.mo17336a2();
                } else {
                    abstractC13774e.m17433O1();
                }
                C25721W c25721wMo4084O = interfaceC25705F.mo4084O();
                abstractC13774e.m17444M1(c25721wMo4084O.f88620c, c25721wMo4084O.f88618a, c25721wMo4084O.f88619b);
                C2806x mediaBrowser = abstractC13774e.getMediaBrowser();
                if (mediaBrowser != null) {
                    Bundle bundleM4108g = mediaBrowser.m4108g();
                    abstractC13774e.f48089b.m17276k(bundleM4108g.getBoolean(MediaSessionConstants.PLAYBACK_STATE_EXTRA_LIVE_STREAM, false));
                    C13638Y0 c13638y1 = abstractC13774e.f48089b;
                    bundleM4108g.getBoolean(MediaSessionConstants.PLAYBACK_STATE_EXTRA_CAN_SET_RADIO_LIKE_STATE, false);
                    c13638y1.notifyPropertyChanged(C13449BR.likeEnabled);
                    C13638Y0 c13638y2 = abstractC13774e.f48089b;
                    c13638y2.f47566Q = bundleM4108g.getBoolean(MediaSessionConstants.PLAYBACK_STATE_EXTRA_CAN_SET_CONTINUOUS_PLAYBACK, false);
                    c13638y2.notifyPropertyChanged(35);
                    C13638Y0 c13638y3 = abstractC13774e.f48089b;
                    c13638y3.f47564L = bundleM4108g.getInt(MediaSessionConstants.PLAYBACK_STATE_EXTRA_IS_CONTINUOUS_PLAYBACK_ON, 2);
                    c13638y3.notifyPropertyChanged(327);
                }
            }
            if (c25738q.f88763a.get(9)) {
                boolean shuffleModeEnabled = interfaceC25705F.getShuffleModeEnabled();
                C13638Y0 c13638y4 = abstractC13774e.f48089b;
                if (shuffleModeEnabled != c13638y4.f47585x) {
                    c13638y4.f47585x = shuffleModeEnabled;
                }
            }
            if (c25738q.f88763a.get(8)) {
                int repeatMode = interfaceC25705F.getRepeatMode();
                C13638Y0 c13638y5 = abstractC13774e.f48089b;
                if (repeatMode != c13638y5.f47563H) {
                    c13638y5.f47563H = repeatMode;
                }
            }
            if (c25738q.f88763a.get(0)) {
                abstractC13774e.mo17338c2(interfaceC25705F.getCurrentTimeline());
            }
            if (c25738q.m32148a(4, 5, 9, 8, 0)) {
                C13658f1.m17317j(interfaceC25705F, abstractC13774e.f48089b);
            }
        }

        /* JADX WARN: Type inference failed for: r3v1, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
        @Override // p987z3.InterfaceC25705F.c
        public final void onMediaMetadataChanged(C25746y c25746y) {
            AbstractC13774e abstractC13774e = AbstractC13774e.this;
            C2806x mediaBrowser = abstractC13774e.getMediaBrowser();
            Bundle bundle = c25746y.f89108J;
            if (bundle != null) {
                bundle.getString(MediaSessionConstants.METADATA_KEY_MEDIA_ID);
            }
            boolean zM17315h = C13658f1.m17315h(C13616P.m17259b(c25746y), abstractC13774e.f48090c);
            boolean z10 = abstractC13774e.f48089b.f47563H != 0 && this.f48036a;
            this.f48036a = false;
            byte[] bArr = abstractC13774e.f48019a0;
            byte[] bArr2 = c25746y.f89120k;
            boolean zEquals = Arrays.equals(bArr, bArr2);
            boolean z11 = true ^ zEquals;
            if (!zEquals) {
                abstractC13774e.f48019a0 = bArr2;
            }
            if (zM17315h || !zEquals || z10) {
                int i10 = AbstractC13774e.f48017k0;
                c cVar = new c();
                cVar.f48033a = zM17315h;
                cVar.f48034b = z11;
                cVar.f48035c = z10;
                abstractC13774e.mo17337b2(c25746y, C13616P.m17258a(c25746y), cVar);
            }
            if (mediaBrowser != null) {
                abstractC13774e.f48089b.m17276k(mediaBrowser.m4108g().getBoolean(MediaSessionConstants.PLAYBACK_STATE_EXTRA_LIVE_STREAM, false));
                C13658f1.m17317j(mediaBrowser, abstractC13774e.f48089b);
            }
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onVideoSizeChanged(C25721W c25721w) {
            int i10 = c25721w.f88618a;
            int i11 = c25721w.f88619b;
            AbstractC13774e.this.m17444M1(c25721w.f88620c, i10, i11);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.e$e */
    /* JADX INFO: compiled from: MusicApp */
    public class e implements C2806x.a {
        public e() {
        }

        @Override // p196J4.C2544B.a
        /* JADX INFO: renamed from: i */
        public final InterfaceFutureC8297q<C2799v4> mo4140i(C2544B c2544b, C2775r4 c2775r4, Bundle bundle) {
            if (MediaSessionConstants.EVENT_AUDIO_VARIANT_CHANGED.equals(c2775r4.f9098b)) {
                PlaybackFormat playbackFormat = PlaybackExtras.readPlaybackFormat(bundle);
                AbstractC13774e abstractC13774e = AbstractC13774e.this;
                abstractC13774e.mo17333V1(playbackFormat);
                abstractC13774e.m17441J1(bundle);
            }
            return C1363i.m2294e(0);
        }
    }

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
    @Override // com.apple.android.music.player.fragment.AbstractC13790m
    /* JADX INFO: renamed from: D1 */
    public void mo17326D1() {
        C2806x mediaBrowser = getMediaBrowser();
        if (mediaBrowser != null) {
            d dVar = this.f48023e0;
            mediaBrowser.mo4120m(dVar);
            mediaBrowser.mo4094Y(dVar);
            e eVar = this.f48024f0;
            C13653e.m17285H(eVar);
            C13653e.m17283F(eVar);
            dVar.onMediaMetadataChanged(mediaBrowser.mo4113i0());
            dVar.onEvents(mediaBrowser, C13658f1.m17310c(4, 5, 0, 8, 9));
            m17441J1(mediaBrowser.m4108g());
        }
    }

    /* JADX INFO: renamed from: N1 */
    public final void m17432N1(int i10, int... iArr) {
        View viewMo17330S1 = mo17330S1();
        if (this.f48028j0.isTouchExplorationEnabled() && viewMo17330S1.getAlpha() == 1.0f) {
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewMo17330S1, (Property<View, Float>) View.ALPHA, i10 != 0 ? 0.0f : 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        AnimatorSet.Builder builderPlay = animatorSet.play(objectAnimatorOfFloat);
        Animator animatorMo17328Q1 = mo17328Q1(i10);
        if (animatorMo17328Q1 != null) {
            builderPlay.with(animatorMo17328Q1);
        }
        if (i10 == 0) {
            viewMo17330S1.setVisibility(i10);
            objectAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
        } else {
            objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        }
        mo17369Z1(i10);
        animatorSet.setDuration(iArr.length == 0 ? 500L : iArr[0]);
        animatorSet.addListener(new a(i10));
        AnimatorSet animatorSet2 = this.f48020b0;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        this.f48020b0 = animatorSet;
        animatorSet.start();
    }

    /* JADX INFO: renamed from: O1 */
    public final void m17433O1() {
        if (this.f48085V.hasMessages(R.id.message_start_player_controls_fade_timer)) {
            this.f48085V.removeMessages(R.id.message_start_player_controls_fade_timer);
        }
    }

    /* JADX INFO: renamed from: P1 */
    public abstract C13592E0 mo17327P1();

    /* JADX INFO: renamed from: Q1 */
    public abstract Animator mo17328Q1(int i10);

    /* JADX INFO: renamed from: R1 */
    public abstract View mo17329R1();

    /* JADX INFO: renamed from: S1 */
    public abstract View mo17330S1();

    /* JADX INFO: renamed from: T1 */
    public abstract View mo17331T1();

    /* JADX INFO: renamed from: U1 */
    public abstract InterfaceC0873e<CollectionItemView> mo17332U1();

    /* JADX INFO: renamed from: V1 */
    public abstract void mo17333V1(PlaybackFormat playbackFormat);

    /* JADX INFO: renamed from: W1 */
    public abstract boolean mo17334W1();

    /* JADX INFO: renamed from: X1 */
    public abstract void mo17335X1(int i10);

    /* JADX INFO: renamed from: Y1 */
    public void mo17368Y1(int i10, boolean z10) {
        if (i10 == 4 && !z10) {
            mo17330S1().setVisibility(i10);
        } else if (i10 == 0) {
            View viewMo17329R1 = mo17329R1();
            View viewFindViewById = viewMo17329R1 != null ? viewMo17329R1.findViewById(R.id.progress) : null;
            if (viewFindViewById != null) {
                viewFindViewById.setEnabled(true);
            }
        }
        this.f48020b0 = null;
    }

    /* JADX INFO: renamed from: Z1 */
    public void mo17369Z1(int i10) {
        if (i10 == 4) {
            View viewMo17329R1 = mo17329R1();
            View viewFindViewById = viewMo17329R1 != null ? viewMo17329R1.findViewById(R.id.progress) : null;
            if (viewFindViewById != null) {
                viewFindViewById.setEnabled(false);
            }
        }
    }

    /* JADX INFO: renamed from: a2 */
    public void mo17336a2() {
        C2806x mediaBrowser = getMediaBrowser();
        if (mo17330S1().getVisibility() == 0 && mediaBrowser != null && mediaBrowser.isPlaying()) {
            this.f48085V.sendMessageDelayed(this.f48085V.obtainMessage(R.id.message_start_player_controls_fade_timer), 3000L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
    /* JADX WARN: Type inference failed for: r8v1, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
    /* JADX INFO: renamed from: b2 */
    public void mo17337b2(C25746y c25746y, BaseContentItem baseContentItem, c cVar) {
        if (cVar.f48033a) {
            Bundle bundle = c25746y.f89108J;
            if (bundle != null) {
                this.f48089b.f47565M = bundle.getBoolean(MediaSessionConstants.METADATA_KEY_IS_FROM_CONTINUOUS_PLAYBACK);
            }
            C2806x mediaBrowser = getMediaBrowser();
            if (mediaBrowser != null && mediaBrowser.getDuration() != C16311C.TIME_UNSET) {
                C13638Y0 c13638y0 = this.f48089b;
                c13638y0.f47576c = (int) (mediaBrowser.getDuration() / 1000);
                c13638y0.notifyPropertyChanged(122);
                c13638y0.notifyPropertyChanged(C13449BR.totalTime);
                c13638y0.notifyPropertyChanged(C13449BR.elapsedTimeFormatted);
                c13638y0.notifyPropertyChanged(C13449BR.totalTimeFormatted);
            }
            this.f48018Z = C13616P.m17258a(c25746y);
            InterfaceC0873e<CollectionItemView> interfaceC0873eMo17332U1 = mo17332U1();
            if (interfaceC0873eMo17332U1 != null) {
                this.f48090c = (BaseContentItem) C13658f1.m17311d(c25746y, this.f48090c, interfaceC0873eMo17332U1);
            } else {
                this.f48090c = (BaseContentItem) C13616P.m17259b(c25746y);
            }
            C13655e1 c13655e1 = this.f48088a;
            if (c13655e1 != null) {
                BaseContentItem baseContentItem2 = this.f48018Z;
                Bundle bundle2 = c25746y.f89108J;
                if (bundle2 != null) {
                    c13655e1.f47677a0 = bundle2.getInt(MediaSessionConstants.METADATA_KEY_MEDIA_ITEM_TYPE);
                }
                c13655e1.f42895j = baseContentItem2;
            }
            if (m17446h1(3)) {
                m17435C1();
            }
        }
        byte[] bArr = c25746y.f89120k;
        if (cVar.f48034b || bArr == null) {
            m17437F1(mo17327P1(), mo17344m1(), this.f48090c);
        }
    }

    /* JADX INFO: renamed from: c2 */
    public abstract void mo17338c2(AbstractC25712M abstractC25712M);

    public abstract RecyclerView getRecyclerView();

    @Override // com.apple.android.music.player.fragment.AbstractC13790m
    /* JADX INFO: renamed from: i1 */
    public final Size mo17424i1(float f10) {
        float f11 = f10 >= 1.0f ? 1.7777778f : f10;
        int height = this.f48021c0.getHeight();
        Size size = new Size(Math.round(height * f11), height);
        Matrix matrix = new Matrix();
        if (f10 > f11) {
            matrix.setScale(f10 / f11, 1.0f, size.getWidth() / 2.0f, size.getHeight() / 2.0f);
        } else if (f10 < f11) {
            matrix.setScale(1.0f, f11 / f10, size.getWidth() / 2.0f, size.getHeight() / 2.0f);
        } else {
            matrix.setScale(1.0f, 1.0f);
        }
        this.f48022d0.set(matrix);
        mo17350u1().setTransform(matrix);
        return size;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13790m, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.player_thumbnail_height);
        this.f48021c0 = new Size(dimensionPixelSize, dimensionPixelSize);
        Matrix matrix = new Matrix();
        this.f48022d0 = matrix;
        matrix.reset();
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        this.f48028j0 = (AccessibilityManager) AppleMusicApplication.C10541a.m15193a().getSystemService("accessibility");
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13790m, androidx.fragment.app.ComponentCallbacksC9028o
    public void onHiddenChanged(boolean z10) {
        super.onHiddenChanged(z10);
        m17433O1();
        m17432N1(0, new int[0]);
        mo17336a2();
    }

    @Override // com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onStop() {
        super.onStop();
        C2806x mediaBrowser = getMediaBrowser();
        if (mediaBrowser != null) {
            mediaBrowser.mo4120m(this.f48023e0);
        }
        C13653e.m17285H(this.f48024f0);
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13790m, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        getRecyclerView().m13478j(new C13766a(this));
        if (mo17331T1() != null) {
            mo17331T1().setOnClickListener(new ViewOnClickListenerC13768b(this));
            mo17331T1().setOnTouchListener(new ViewOnTouchListenerC13770c(this));
        }
        view.post(new RunnableC13772d(this, 0));
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13790m
    /* JADX INFO: renamed from: p1 */
    public final Size mo17425p1() {
        return this.f48021c0;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13790m
    /* JADX INFO: renamed from: r1 */
    public SparseArray<Runnable> mo17379r1(Message message) {
        SparseArray<Runnable> sparseArray = new SparseArray<>();
        sparseArray.put(R.id.message_start_player_controls_fade_timer, new b());
        return sparseArray;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13790m
    /* JADX INFO: renamed from: v1 */
    public final Matrix mo17426v1() {
        return this.f48022d0;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13790m
    /* JADX INFO: renamed from: y1 */
    public void mo17352y1(int i10) {
        super.mo17352y1(i10);
        if (getContext() == null || this.f48026h0) {
            return;
        }
        this.f48026h0 = mo17334W1();
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13790m
    /* JADX INFO: renamed from: z1 */
    public void mo17353z1(int i10) {
        super.mo17353z1(i10);
        if (getParentFragment() == null || getParentFragment().hashCode() != i10) {
            return;
        }
        m17433O1();
        m17432N1(0, new int[0]);
        mo17336a2();
    }
}
