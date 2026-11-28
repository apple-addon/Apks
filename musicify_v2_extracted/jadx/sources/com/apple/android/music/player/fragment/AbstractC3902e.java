package com.apple.android.music.player.fragment;

import J4.C1483x;
import J4.r4;
import J4.v4;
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
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.playback.PlaybackExtras;
import com.apple.android.music.playback.player.PlaybackFormat;
import com.apple.android.music.player.C3890e;
import com.apple.android.music.player.Y0;
import com.apple.android.music.player.e1;
import com.apple.android.music.player.f1;
import java.util.Arrays;
import p509z3.C7054q;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3902e extends AbstractC3918m implements p161ha.e {

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final /* synthetic */ int f46745k0 = 0;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public BaseContentItem f46746Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public byte[] f46747a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public AnimatorSet f46748b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public Size f46749c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public Matrix f46750d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final d f46751e0 = new d();

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final C0552e f46752f0 = new C0552e();

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f46753g0 = false;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public boolean f46754h0 = false;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public int f46755i0 = 0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public AccessibilityManager f46756j0;

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f46757a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f46758b;

        public a(int i10) {
            this.f46758b = i10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            this.f46757a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            AbstractC3902e.this.Y1(this.f46758b, this.f46757a);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            AbstractC3902e abstractC3902e = AbstractC3902e.this;
            if (abstractC3902e.S1().getAlpha() == 1.0f) {
                abstractC3902e.N1(4, new int[0]);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.e$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f46761a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f46762b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f46763c;
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.e$d */
    /* JADX INFO: compiled from: MusicApp */
    public class d implements z3.F.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f46764a;

        public d() {
        }

        @Override // z3.F.c
        public final void onEvents(p509z3.F f10, z3.F.b bVar) {
            C7054q c7054q = bVar.f86462a;
            boolean zA = c7054q.a(4, 5);
            AbstractC3902e abstractC3902e = AbstractC3902e.this;
            if (zA) {
                int playbackState = f10.getPlaybackState();
                boolean playWhenReady = f10.getPlayWhenReady();
                this.f46764a = playWhenReady;
                int iB = f1.b(playbackState, playWhenReady);
                Y0 y10 = abstractC3902e.f46817b;
                y10.f46307d = iB;
                y10.notifyPropertyChanged(326);
                abstractC3902e.K1();
                f1.j(f10, abstractC3902e.f46817b);
                abstractC3902e.f46816a.f46401V = abstractC3902e.f46817b;
                if (iB == 0 || iB == 1) {
                    abstractC3902e.f46813V.sendEmptyMessageDelayed(R.id.message_update_progress, 100L);
                }
                abstractC3902e.X1(playbackState);
                if (iB == 1) {
                    abstractC3902e.O1();
                    abstractC3902e.a2();
                } else {
                    abstractC3902e.O1();
                }
                p509z3.W wO = f10.O();
                abstractC3902e.M1(wO.f86694c, wO.f86692a, wO.f86693b);
                C1483x mediaBrowser = abstractC3902e.getMediaBrowser();
                if (mediaBrowser != null) {
                    Bundle bundleG = mediaBrowser.g();
                    abstractC3902e.f46817b.k(bundleG.getBoolean(MediaSessionConstants.PLAYBACK_STATE_EXTRA_LIVE_STREAM, false));
                    Y0 y11 = abstractC3902e.f46817b;
                    bundleG.getBoolean(MediaSessionConstants.PLAYBACK_STATE_EXTRA_CAN_SET_RADIO_LIKE_STATE, false);
                    y11.notifyPropertyChanged(BR.likeEnabled);
                    Y0 y12 = abstractC3902e.f46817b;
                    y12.f46296Q = bundleG.getBoolean(MediaSessionConstants.PLAYBACK_STATE_EXTRA_CAN_SET_CONTINUOUS_PLAYBACK, false);
                    y12.notifyPropertyChanged(35);
                    Y0 y13 = abstractC3902e.f46817b;
                    y13.f46294L = bundleG.getInt(MediaSessionConstants.PLAYBACK_STATE_EXTRA_IS_CONTINUOUS_PLAYBACK_ON, 2);
                    y13.notifyPropertyChanged(327);
                }
            }
            if (c7054q.f86832a.get(9)) {
                boolean shuffleModeEnabled = f10.getShuffleModeEnabled();
                Y0 y14 = abstractC3902e.f46817b;
                if (shuffleModeEnabled != y14.f46314x) {
                    y14.f46314x = shuffleModeEnabled;
                }
            }
            if (c7054q.f86832a.get(8)) {
                int repeatMode = f10.getRepeatMode();
                Y0 y15 = abstractC3902e.f46817b;
                if (repeatMode != y15.f46293H) {
                    y15.f46293H = repeatMode;
                }
            }
            if (c7054q.f86832a.get(0)) {
                abstractC3902e.c2(f10.getCurrentTimeline());
            }
            if (c7054q.a(4, 5, 9, 8, 0)) {
                f1.j(f10, abstractC3902e.f46817b);
            }
        }

        /* JADX WARN: Type inference failed for: r3v1, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
        @Override // z3.F.c
        public final void onMediaMetadataChanged(p509z3.y yVar) {
            AbstractC3902e abstractC3902e = AbstractC3902e.this;
            C1483x mediaBrowser = abstractC3902e.getMediaBrowser();
            Bundle bundle = yVar.f87167J;
            if (bundle != null) {
                bundle.getString(MediaSessionConstants.METADATA_KEY_MEDIA_ID);
            }
            boolean zH = f1.h(com.apple.android.music.player.P.b(yVar), abstractC3902e.f46818c);
            boolean z10 = abstractC3902e.f46817b.f46293H != 0 && this.f46764a;
            this.f46764a = false;
            byte[] bArr = abstractC3902e.f46747a0;
            byte[] bArr2 = yVar.f87179k;
            boolean zEquals = Arrays.equals(bArr, bArr2);
            boolean z11 = true ^ zEquals;
            if (!zEquals) {
                abstractC3902e.f46747a0 = bArr2;
            }
            if (zH || !zEquals || z10) {
                int i10 = AbstractC3902e.f46745k0;
                c cVar = new c();
                cVar.f46761a = zH;
                cVar.f46762b = z11;
                cVar.f46763c = z10;
                abstractC3902e.b2(yVar, com.apple.android.music.player.P.a(yVar), cVar);
            }
            if (mediaBrowser != null) {
                abstractC3902e.f46817b.k(mediaBrowser.g().getBoolean(MediaSessionConstants.PLAYBACK_STATE_EXTRA_LIVE_STREAM, false));
                f1.j(mediaBrowser, abstractC3902e.f46817b);
            }
        }

        @Override // z3.F.c
        public final void onVideoSizeChanged(p509z3.W w) {
            int i10 = w.f86692a;
            int i11 = w.f86693b;
            AbstractC3902e.this.M1(w.f86694c, i10, i11);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0552e implements C1483x.a {
        public C0552e() {
        }

        @Override // J4.B.a
        public final Zf.q<v4> i(J4.B b10, r4 r4Var, Bundle bundle) {
            if (MediaSessionConstants.EVENT_AUDIO_VARIANT_CHANGED.equals(r4Var.f8990b)) {
                PlaybackFormat playbackFormat = PlaybackExtras.readPlaybackFormat(bundle);
                AbstractC3902e abstractC3902e = AbstractC3902e.this;
                abstractC3902e.V1(playbackFormat);
                abstractC3902e.J1(bundle);
            }
            return F9.i.e(0);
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
    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public void D1() {
        C1483x mediaBrowser = getMediaBrowser();
        if (mediaBrowser != null) {
            d dVar = this.f46751e0;
            mediaBrowser.m(dVar);
            mediaBrowser.Y(dVar);
            C0552e c0552e = this.f46752f0;
            C3890e.H(c0552e);
            C3890e.F(c0552e);
            dVar.onMediaMetadataChanged(mediaBrowser.i0());
            dVar.onEvents(mediaBrowser, f1.c(4, 5, 0, 8, 9));
            J1(mediaBrowser.g());
        }
    }

    public final void N1(int i10, int... iArr) {
        View viewS1 = S1();
        if (this.f46756j0.isTouchExplorationEnabled() && viewS1.getAlpha() == 1.0f) {
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewS1, (Property<View, Float>) View.ALPHA, i10 != 0 ? 0.0f : 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        AnimatorSet.Builder builderPlay = animatorSet.play(objectAnimatorOfFloat);
        Animator animatorQ1 = Q1(i10);
        if (animatorQ1 != null) {
            builderPlay.with(animatorQ1);
        }
        if (i10 == 0) {
            viewS1.setVisibility(i10);
            objectAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
        } else {
            objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        }
        Z1(i10);
        animatorSet.setDuration(iArr.length == 0 ? 500L : iArr[0]);
        animatorSet.addListener(new a(i10));
        AnimatorSet animatorSet2 = this.f46748b0;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        this.f46748b0 = animatorSet;
        animatorSet.start();
    }

    public final void O1() {
        if (this.f46813V.hasMessages(R.id.message_start_player_controls_fade_timer)) {
            this.f46813V.removeMessages(R.id.message_start_player_controls_fade_timer);
        }
    }

    public abstract com.apple.android.music.player.E0 P1();

    public abstract Animator Q1(int i10);

    public abstract View R1();

    public abstract View S1();

    public abstract View T1();

    public abstract Dh.e<CollectionItemView> U1();

    public abstract void V1(PlaybackFormat playbackFormat);

    public abstract boolean W1();

    public abstract void X1(int i10);

    public void Y1(int i10, boolean z10) {
        if (i10 == 4 && !z10) {
            S1().setVisibility(i10);
        } else if (i10 == 0) {
            View viewR1 = R1();
            View viewFindViewById = viewR1 != null ? viewR1.findViewById(R.id.progress) : null;
            if (viewFindViewById != null) {
                viewFindViewById.setEnabled(true);
            }
        }
        this.f46748b0 = null;
    }

    public void Z1(int i10) {
        if (i10 == 4) {
            View viewR1 = R1();
            View viewFindViewById = viewR1 != null ? viewR1.findViewById(R.id.progress) : null;
            if (viewFindViewById != null) {
                viewFindViewById.setEnabled(false);
            }
        }
    }

    public void a2() {
        C1483x mediaBrowser = getMediaBrowser();
        if (S1().getVisibility() == 0 && mediaBrowser != null && mediaBrowser.isPlaying()) {
            this.f46813V.sendMessageDelayed(this.f46813V.obtainMessage(R.id.message_start_player_controls_fade_timer), 3000L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
    /* JADX WARN: Type inference failed for: r8v1, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
    public void b2(p509z3.y yVar, BaseContentItem baseContentItem, c cVar) {
        if (cVar.f46761a) {
            Bundle bundle = yVar.f87167J;
            if (bundle != null) {
                this.f46817b.f46295M = bundle.getBoolean(MediaSessionConstants.METADATA_KEY_IS_FROM_CONTINUOUS_PLAYBACK);
            }
            C1483x mediaBrowser = getMediaBrowser();
            if (mediaBrowser != null && mediaBrowser.getDuration() != com.google.android.exoplayer2.C.TIME_UNSET) {
                Y0 y10 = this.f46817b;
                y10.f46306c = (int) (mediaBrowser.getDuration() / 1000);
                y10.notifyPropertyChanged(122);
                y10.notifyPropertyChanged(BR.totalTime);
                y10.notifyPropertyChanged(BR.elapsedTimeFormatted);
                y10.notifyPropertyChanged(BR.totalTimeFormatted);
            }
            this.f46746Z = com.apple.android.music.player.P.a(yVar);
            Dh.e<CollectionItemView> eVarU1 = U1();
            if (eVarU1 != null) {
                this.f46818c = (BaseContentItem) f1.d(yVar, this.f46818c, eVarU1);
            } else {
                this.f46818c = (BaseContentItem) com.apple.android.music.player.P.b(yVar);
            }
            e1 e1Var = this.f46816a;
            if (e1Var != null) {
                BaseContentItem baseContentItem2 = this.f46746Z;
                Bundle bundle2 = yVar.f87167J;
                if (bundle2 != null) {
                    e1Var.f46406a0 = bundle2.getInt(MediaSessionConstants.METADATA_KEY_MEDIA_ITEM_TYPE);
                }
                e1Var.f41702j = baseContentItem2;
            }
            if (h1(3)) {
                C1();
            }
        }
        byte[] bArr = yVar.f87179k;
        if (cVar.f46762b || bArr == null) {
            F1(P1(), m1(), this.f46818c);
        }
    }

    public abstract void c2(p509z3.M m10);

    public abstract RecyclerView getRecyclerView();

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public final Size i1(float f10) {
        float f11 = f10 >= 1.0f ? 1.7777778f : f10;
        int height = this.f46749c0.getHeight();
        Size size = new Size(Math.round(height * f11), height);
        Matrix matrix = new Matrix();
        if (f10 > f11) {
            matrix.setScale(f10 / f11, 1.0f, size.getWidth() / 2.0f, size.getHeight() / 2.0f);
        } else if (f10 < f11) {
            matrix.setScale(1.0f, f11 / f10, size.getWidth() / 2.0f, size.getHeight() / 2.0f);
        } else {
            matrix.setScale(1.0f, 1.0f);
        }
        this.f46750d0.set(matrix);
        u1().setTransform(matrix);
        return size;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.player_thumbnail_height);
        this.f46749c0 = new Size(dimensionPixelSize, dimensionPixelSize);
        Matrix matrix = new Matrix();
        this.f46750d0 = matrix;
        matrix.reset();
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        this.f46756j0 = (AccessibilityManager) AppleMusicApplication.a.a().getSystemService("accessibility");
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m, androidx.fragment.app.ComponentCallbacksC2867o
    public void onHiddenChanged(boolean z10) {
        super.onHiddenChanged(z10);
        O1();
        N1(0, new int[0]);
        a2();
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStop() {
        super.onStop();
        C1483x mediaBrowser = getMediaBrowser();
        if (mediaBrowser != null) {
            mediaBrowser.m(this.f46751e0);
        }
        C3890e.H(this.f46752f0);
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        getRecyclerView().j(new C3894a(this));
        if (T1() != null) {
            T1().setOnClickListener(new ViewOnClickListenerC3896b(this));
            T1().setOnTouchListener(new ViewOnTouchListenerC3898c(this));
        }
        view.post(new RunnableC3900d(this, 0));
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public final Size p1() {
        return this.f46749c0;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public SparseArray<Runnable> r1(Message message) {
        SparseArray<Runnable> sparseArray = new SparseArray<>();
        sparseArray.put(R.id.message_start_player_controls_fade_timer, new b());
        return sparseArray;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public final Matrix v1() {
        return this.f46750d0;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public void y1(int i10) {
        super.y1(i10);
        if (getContext() == null || this.f46754h0) {
            return;
        }
        this.f46754h0 = W1();
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public void z1(int i10) {
        super.z1(i10);
        if (getParentFragment() == null || getParentFragment().hashCode() != i10) {
            return;
        }
        O1();
        N1(0, new int[0]);
        a2();
    }
}
