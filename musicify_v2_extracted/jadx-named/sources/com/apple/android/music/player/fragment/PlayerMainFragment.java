package com.apple.android.music.player.fragment;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.ComposeShader;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.PaintDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RectShape;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import androidx.cardview.widget.CardView;
import androidx.databinding.C8878g;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.AbstractC8989G;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.C9001T;
import androidx.fragment.app.C9008a;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9141K;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.MainActivity;
import com.apple.android.music.common.MainActivityViewModel;
import com.apple.android.music.common.actionsheet.ActionSheetDialogFragment;
import com.apple.android.music.common.activity.PlayerActivity;
import com.apple.android.music.common.activity.PlayerActivity.FlatBottomNavigationHolder;
import com.apple.android.music.common.activity.PlayerActivity.StackedBottomNavigationHolder;
import com.apple.android.music.common.activity.TopNavigationActivity;
import com.apple.android.music.common.behavior.StaticCollapsedBottomSheetBehavior;
import com.apple.android.music.common.fragment.C11883a;
import com.apple.android.music.common.fragment.MusicContentFragment;
import com.apple.android.music.common.fragment.MusicContentFragment.C11855e;
import com.apple.android.music.eventbus.PlayerImageUpdate;
import com.apple.android.music.events.PlayerFragmentCollapsedEvent;
import com.apple.android.music.events.PlayerFragmentExpandedEvent;
import com.apple.android.music.events.PlayerFragmentSlideEvent;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.internals.EditorialVideo;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.metrics.C13332c;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.playback.controller.MediaPlayerController;
import com.apple.android.music.playback.util.LocaleUtil;
import com.apple.android.music.player.C13592E0;
import com.apple.android.music.player.C13606L0;
import com.apple.android.music.player.C13616P;
import com.apple.android.music.player.C13635X;
import com.apple.android.music.player.C13638Y0;
import com.apple.android.music.player.C13653e;
import com.apple.android.music.player.C13655e1;
import com.apple.android.music.player.C13658f1;
import com.apple.android.music.player.C13820g1;
import com.apple.android.music.player.LyricsBackgroundLayerView;
import com.apple.android.music.player.NowPlayingContentView;
import com.apple.android.music.player.PlayerBottomSheetBehavior;
import com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.ttml.javanative.model.SongInfo;
import com.apple.android.music.utils.C15493F;
import com.apple.android.music.utils.C15495G;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.viewmodel.PlayerActivityViewModel;
import com.google.android.exoplayer2.C16311C;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;
import kotlin.jvm.internal.C19981l;
import ni.C20883a;
import p032Ba.C0322j0;
import p032Ba.C0326l0;
import p047C3.C0532k;
import p067D1.C0767v;
import p083Dh.InterfaceC0873e;
import p086Dk.EnumC0910a;
import p087E.C0911a;
import p118F9.C1364j;
import p150H.C1787a;
import p177I6.C2282P;
import p196J4.C2544B;
import p196J4.C2775r4;
import p196J4.C2806x;
import p262M9.AbstractC3660e;
import p282N8.C3930b;
import p282N8.C3933e;
import p282N8.InterfaceC3945q;
import p296O2.AbstractC4310e;
import p361R4.C5013j;
import p389Sb.C6095m0;
import p456Vi.C7230J;
import p456Vi.C7231K;
import p465W7.C7422d;
import p505Y7.TextureViewSurfaceTextureListenerC7945d;
import p527Z9.InterfaceC8251a;
import p603dc.C18088c;
import p658gc.C18715d;
import p671ha.C18896f;
import p671ha.InterfaceC18895e;
import p692ia.C19132a;
import p712ja.C19382I0;
import p712ja.C19441i0;
import p712ja.C19465u0;
import p728k5.InterfaceC19679e;
import p742l2.C20117a;
import p753lh.C20390b;
import p803oi.InterfaceC21222a;
import p829q8.AbstractC22275Xf;
import p829q8.AbstractC22298Z4;
import p890u3.C23411d;
import p910v5.AbstractC23659p;
import p910v5.C23648e;
import p910v5.C23649f;
import p932wc.C24676a;
import p943x2.C24861E;
import p943x2.C24870N;
import p943x2.C24873Q;
import p987z3.C25721W;
import p987z3.C25738q;
import p987z3.C25746y;
import p987z3.InterfaceC25705F;
import vi.InterfaceC23815d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PlayerMainFragment extends C11883a implements C19132a.c {

    /* JADX INFO: renamed from: g0 */
    public static final String f47900g0 = PlayerMainFragment.class.getName().concat(".PLAYER_SONG_FRAGMENT_TAG");

    /* JADX INFO: renamed from: h0 */
    public static final String f47901h0 = PlayerMainFragment.class.getName().concat(".PLAYER_LYRICS_FRAGMENT_TAG");

    /* JADX INFO: renamed from: i0 */
    public static final String f47902i0 = PlayerMainFragment.class.getName().concat(".PLAYER_QUEUE_FRAGMENT_TAG");

    /* JADX INFO: renamed from: j0 */
    public static final String f47903j0 = PlayerMainFragment.class.getName().concat(".MINI_PLAYER_VISIBILITY");

    /* JADX INFO: renamed from: k0 */
    public static final LinkedList f47904k0 = new LinkedList();

    /* JADX INFO: renamed from: H */
    public C13638Y0 f47905H;

    /* JADX INFO: renamed from: L */
    public BaseContentItem f47906L;

    /* JADX INFO: renamed from: M */
    public BaseContentItem f47907M;

    /* JADX INFO: renamed from: Q */
    public int f47908Q;

    /* JADX INFO: renamed from: V */
    public PlayerCoverArtViewModel f47911V;

    /* JADX INFO: renamed from: W */
    public MainActivityViewModel f47912W;

    /* JADX INFO: renamed from: Y */
    public Handler f47914Y;

    /* JADX INFO: renamed from: Z */
    public RunnableC13737d f47915Z;

    /* JADX INFO: renamed from: a */
    public EnumC13745l f47916a;

    /* JADX INFO: renamed from: a0 */
    public C13742i f47917a0;

    /* JADX INFO: renamed from: b */
    public boolean f47918b;

    /* JADX INFO: renamed from: c */
    public BottomSheetBehavior<View> f47920c;

    /* JADX INFO: renamed from: d */
    public AbstractC22298Z4 f47922d;

    /* JADX INFO: renamed from: e */
    public LayerDrawable f47924e;

    /* JADX INFO: renamed from: e0 */
    public C13735b f47925e0;

    /* JADX INFO: renamed from: f0 */
    public ViewTreeObserverOnWindowFocusChangeListenerC13785j0 f47927f0;

    /* JADX INFO: renamed from: j */
    public boolean f47930j;

    /* JADX INFO: renamed from: k */
    public boolean f47931k;

    /* JADX INFO: renamed from: l */
    public boolean f47932l;

    /* JADX INFO: renamed from: x */
    public C13592E0 f47933x;

    /* JADX INFO: renamed from: y */
    public C13655e1 f47934y;

    /* JADX INFO: renamed from: f */
    public int f47926f = -1;

    /* JADX INFO: renamed from: g */
    public int f47928g = -1;

    /* JADX INFO: renamed from: h */
    public int f47929h = -1;

    /* JADX INFO: renamed from: T */
    public final C13744k f47909T = new C13744k();

    /* JADX INFO: renamed from: U */
    public final C13741h f47910U = new C13741h();

    /* JADX INFO: renamed from: X */
    public final MutableLiveData<EnumC13745l> f47913X = new MutableLiveData<>();

    /* JADX INFO: renamed from: b0 */
    public final LinkedList f47919b0 = new LinkedList();

    /* JADX INFO: renamed from: c0 */
    public final C13734a f47921c0 = new C13734a();

    /* JADX INFO: renamed from: d0 */
    public final C13736c f47923d0 = new C13736c();

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.PlayerMainFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C13734a {
        public C13734a() {
        }

        public void onEventMainThread(PlayerFragmentExpandedEvent playerFragmentExpandedEvent) {
            C20390b.m26863b().m26873l(this);
            PlayerMainFragment playerMainFragment = PlayerMainFragment.this;
            PlayerMainFragment.m17390h1(playerMainFragment, playerMainFragment.f47916a == EnumC13745l.SONG, null);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.PlayerMainFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public class C13736c implements InterfaceC0873e<CollectionItemView> {
        public C13736c() {
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
        /* JADX WARN: Type inference failed for: r0v9, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
        @Override // p083Dh.InterfaceC0873e
        public final void accept(CollectionItemView collectionItemView) throws Throwable {
            PlayerMainFragment playerMainFragment;
            ?? r10;
            CollectionItemView collectionItemView2 = collectionItemView;
            if (collectionItemView2 == null || (r10 = (playerMainFragment = PlayerMainFragment.this).f47907M) == 0) {
                return;
            }
            if ((r10.getPersistentId() == 0 || playerMainFragment.f47907M.getPersistentId() != collectionItemView2.getPersistentId()) && (playerMainFragment.f47907M.getId() == null || !playerMainFragment.f47907M.getId().equals(collectionItemView2.getId()))) {
                return;
            }
            playerMainFragment.f47907M.overwriteLibraryDataFrom((BaseContentItem) collectionItemView2);
            playerMainFragment.f47907M.setProgress(-1.0f);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.PlayerMainFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public class RunnableC13737d implements Runnable {
        public RunnableC13737d() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i10;
            PlayerMainFragment playerMainFragment = PlayerMainFragment.this;
            if (playerMainFragment.f47916a == EnumC13745l.SONG && playerMainFragment.f47922d.f73401d0.getVisibility() == 0 && playerMainFragment.isResumed() && (((i10 = playerMainFragment.f47920c.f55859n0) == 3 || i10 == 1) && !playerMainFragment.f47911V.isThermalThrottled() && !C19465u0.m25823e())) {
                View currentView = playerMainFragment.f47922d.f73401d0.getCurrentView();
                DataBinderMapperImpl dataBinderMapperImpl = C8878g.f31038a;
                AbstractC22275Xf abstractC22275Xf = (AbstractC22275Xf) ViewDataBinding.m11676o(currentView);
                if (abstractC22275Xf.f73299a0.getVisibility() != 0) {
                    TextureView textureView = abstractC22275Xf.f73300b0;
                    if ((textureView.getSurfaceTextureListener() instanceof TextureViewSurfaceTextureListenerC7945d) && ((TextureViewSurfaceTextureListenerC7945d) textureView.getSurfaceTextureListener()).mo7364c()) {
                        C13820g1.m17452a(textureView, abstractC22275Xf.f73296X, abstractC22275Xf.f73297Y, null);
                    }
                }
            }
            playerMainFragment.f47914Y.postDelayed(this, 42L);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.PlayerMainFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public class C13738e extends AbstractC13743j {

        /* JADX INFO: renamed from: b */
        public final float f47940b;

        /* JADX INFO: renamed from: c */
        public final float f47941c;

        public C13738e() {
            this.f47957a = 0.0f;
            this.f47940b = PlayerMainFragment.this.f47922d.f73395X.f47321a;
            this.f47941c = PlayerMainFragment.this.getResources().getDimension(R.dimen.corner_radius_s);
        }

        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            String str = PlayerMainFragment.f47900g0;
            boolean zIsTablet = PlayerMainFragment.this.isTablet();
            float f10 = this.f47941c;
            float f11 = this.f47940b;
            if (!zIsTablet || Build.VERSION.SDK_INT < 33) {
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), ((f10 - f11) * this.f47957a) + f11);
                return;
            }
            Path path = new Path();
            float f12 = this.f47957a;
            path.addRoundRect(new RectF(0.0f, 0.0f, view.getWidth(), view.getHeight()), new float[]{((f10 - f11) * f12) + f11, C2282P.m3637a(f10, f11, f12, f11), C2282P.m3637a(f10, f11, f12, f11), C2282P.m3637a(f10, f11, f12, f11), C2282P.m3637a(f10, 0.0f, f12, 0.0f), C2282P.m3637a(f10, 0.0f, f12, 0.0f), C2282P.m3637a(f10, 0.0f, f12, 0.0f), C2282P.m3637a(f10, 0.0f, f12, 0.0f)}, Path.Direction.CW);
            outline.setPath(path);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.PlayerMainFragment$f */
    /* JADX INFO: compiled from: MusicApp */
    public class C13739f extends ShapeDrawable.ShaderFactory {

        /* JADX INFO: renamed from: a */
        public final BitmapShader f47943a;

        /* JADX INFO: renamed from: b */
        public final int[] f47944b;

        /* JADX INFO: renamed from: c */
        public final float[] f47945c;

        public C13739f(PlayerMainFragment playerMainFragment) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(new int[]{playerMainFragment.getContext().getColor(R.color.player_motion_legibility_base)}, 1, 1, Bitmap.Config.ARGB_8888);
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            this.f47943a = new BitmapShader(bitmapCreateBitmap, tileMode, tileMode);
            this.f47944b = new int[]{playerMainFragment.getContext().getColor(R.color.white_alpha_20), 0, -1};
            this.f47945c = new float[]{0.0f, 0.2f, 1.0f};
        }

        @Override // android.graphics.drawable.ShapeDrawable.ShaderFactory
        public final Shader resize(int i10, int i11) {
            return new ComposeShader(new LinearGradient(0.0f, 0.0f, 0.0f, i11, this.f47944b, this.f47945c, Shader.TileMode.CLAMP), this.f47943a, PorterDuff.Mode.SRC_IN);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.PlayerMainFragment$g */
    /* JADX INFO: compiled from: MusicApp */
    public class RunnableC13740g implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C11883a f47946a;

        public RunnableC13740g(C11883a c11883a) {
            this.f47946a = c11883a;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C11883a c11883a = this.f47946a;
            if (c11883a instanceof AbstractC13790m) {
                AbstractC13790m abstractC13790m = (AbstractC13790m) c11883a;
                abstractC13790m.mo17326D1();
                abstractC13790m.f48088a.f47670T = PlayerMainFragment.this.f47920c;
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.PlayerMainFragment$h */
    /* JADX INFO: compiled from: MusicApp */
    public class C13741h implements C2806x.a {
        public C13741h() {
        }

        @Override // p196J4.C2544B.a
        /* JADX INFO: renamed from: u */
        public final void mo4143u(C2544B c2544b, Bundle bundle) {
            String str = PlayerMainFragment.f47900g0;
            if (bundle.containsKey(MediaSessionConstants.EXTRA_REMOTE_PARTY_CONNECTED)) {
                boolean z10 = bundle.getBoolean(MediaSessionConstants.EXTRA_REMOTE_PARTY_CONNECTED);
                PlayerMainFragment.this.m17404v1(bundle.getString(MediaSessionConstants.EXTRA_REMOTE_PARTY_ROUTE_TYPE), Boolean.valueOf(z10));
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.PlayerMainFragment$i */
    /* JADX INFO: compiled from: MusicApp */
    public class C13742i extends BottomSheetBehavior.AbstractC17558c {

        /* JADX INFO: renamed from: e */
        public boolean f47953e;

        /* JADX INFO: renamed from: g */
        public final AbstractC3660e f47955g;

        /* JADX INFO: renamed from: a */
        public View f47949a = null;

        /* JADX INFO: renamed from: b */
        public float f47950b = -1.0f;

        /* JADX INFO: renamed from: c */
        public float f47951c = -1.0f;

        /* JADX INFO: renamed from: d */
        public float f47952d = -1.0f;

        /* JADX INFO: renamed from: f */
        public float f47954f = -2.1474836E9f;

        public C13742i() {
            if (PlayerMainFragment.this.getActivity() instanceof PlayerActivity) {
                PlayerActivity playerActivity = (PlayerActivity) PlayerMainFragment.this.getActivity();
                playerActivity.getClass();
                View viewFindViewById = playerActivity.findViewById(R.id.bottom_navigation_root_stacked);
                viewFindViewById = viewFindViewById == null ? playerActivity.findViewById(R.id.bottom_navigation_root_flat) : viewFindViewById;
                AbstractC3660e flatBottomNavigationHolder = playerActivity.findViewById(R.id.bottom_navigation_root_flat) != null ? playerActivity.new FlatBottomNavigationHolder(viewFindViewById, (StaticCollapsedBottomSheetBehavior) BottomSheetBehavior.m22228D(viewFindViewById), (PlayerBottomSheetBehavior) playerActivity.f42435Z0) : playerActivity.new StackedBottomNavigationHolder(viewFindViewById, (PlayerBottomSheetBehavior) playerActivity.f42435Z0);
                this.f47955g = flatBottomNavigationHolder;
                flatBottomNavigationHolder.f12483b = flatBottomNavigationHolder.mo5661a() ? 0.5f : 1.0f;
                return;
            }
            if (PlayerMainFragment.this.getParentFragment() instanceof MusicContentFragment) {
                MusicContentFragment musicContentFragment = (MusicContentFragment) PlayerMainFragment.this.getParentFragment();
                musicContentFragment.getClass();
                MusicContentFragment.C11855e c11855e = musicContentFragment.new C11855e();
                this.f47955g = c11855e;
                c11855e.f12483b = 1.0f;
            }
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC17558c
        /* JADX INFO: renamed from: b */
        public final void mo15934b(View view, float f10) {
            String resourceName;
            C7422d.m9862a();
            PlayerMainFragment playerMainFragment = PlayerMainFragment.this;
            if (playerMainFragment.getContext() == null || f10 < 0.0f) {
                return;
            }
            float f11 = this.f47954f;
            if (f10 == f11) {
                return;
            }
            float f12 = f10 > f11 ? 0.0f : 0.01f;
            if (f10 <= f12) {
                f10 = Math.max(0.0f, f10);
                String str = PlayerMainFragment.f47900g0;
                SurfaceTexture surfaceTexture = playerMainFragment.f47922d.f73398a0.f73075k0.getVideoDisplay().getSurfaceTexture();
                Surface surface = surfaceTexture != null ? new Surface(surfaceTexture) : null;
                if (surface != null) {
                    playerMainFragment.m17403u1(surface);
                }
            } else if (f10 > f12 && f11 <= f12) {
                String str2 = PlayerMainFragment.f47900g0;
                Surface surfaceM17393k1 = playerMainFragment.m17393k1();
                if (surfaceM17393k1 != null) {
                    playerMainFragment.m17403u1(surfaceM17393k1);
                }
            }
            this.f47954f = f10;
            AbstractC3660e abstractC3660e = this.f47955g;
            if (abstractC3660e != null) {
                if (abstractC3660e.f12482a == null) {
                    abstractC3660e.f12482a = playerMainFragment.f47920c;
                }
                abstractC3660e.mo5662b(f10);
            }
            try {
                m17405d(f10);
            } catch (IllegalArgumentException e10) {
                if (this.f47949a.getId() != -1) {
                    AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                    resourceName = AppleMusicApplication.C10541a.m15193a().getResources().getResourceName(this.f47949a.getId());
                } else {
                    resourceName = "View.NO_ID";
                }
                C18088c.m24076c(new Exception("Current fragment: " + playerMainFragment.f47916a + "   coverArtContainerId: " + resourceName + "   slideOffset: " + f10, e10));
            }
            C20390b c20390bM26863b = C20390b.m26863b();
            PlayerFragmentSlideEvent playerFragmentSlideEvent = new PlayerFragmentSlideEvent();
            playerFragmentSlideEvent.f44297a = f10;
            c20390bM26863b.m26867f(playerFragmentSlideEvent);
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC17558c
        /* JADX INFO: renamed from: c */
        public final void mo15935c(View view, int i10) {
            PlayerMainFragment playerMainFragment = PlayerMainFragment.this;
            PlayerActivity.EnumC11784m enumC11784m = null;
            if (i10 != 2) {
                if (i10 == 3) {
                    mo15934b(view, 1.0f);
                    playerMainFragment.f47934y.getClass();
                    playerMainFragment.f47922d.f73395X.m17254c(false);
                    if (playerMainFragment.isResumed()) {
                        PorterDuff.Mode mode = PorterDuff.Mode.ADD;
                        C13658f1.m17318k(playerMainFragment.f47922d.f73402e0);
                    }
                    playerMainFragment.m17397o1();
                    view.sendAccessibilityEvent(8);
                    C20390b c20390bM26863b = C20390b.m26863b();
                    PlayerFragmentExpandedEvent playerFragmentExpandedEvent = new PlayerFragmentExpandedEvent();
                    playerFragmentExpandedEvent.f44296a = playerMainFragment.hashCode();
                    c20390bM26863b.m26867f(playerFragmentExpandedEvent);
                } else if (i10 == 4) {
                    mo15934b(view, 0.0f);
                    C13655e1 c13655e1 = playerMainFragment.f47934y;
                    Runnable runnable = c13655e1.f47676Z;
                    if (runnable != null) {
                        runnable.run();
                        c13655e1.f47676Z = null;
                    }
                    playerMainFragment.f47922d.f73395X.m17254c(true);
                    C13658f1.m17312e(playerMainFragment.f47922d.f73402e0);
                    EnumC13745l enumC13745l = playerMainFragment.f47916a;
                    if (enumC13745l != null) {
                        C19465u0 c19465u0 = C19465u0.f62547a;
                        C19382I0 c19382i0 = C19382I0.f62053a;
                        AbstractC4310e.a<String> key = C19465u0.f62555i;
                        C19981l.m26525g(key, "key");
                        String strName = enumC13745l.name();
                        C19382I0.f62053a.getClass();
                        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                        AppleMusicApplication.C10541a.m15195c().m15187e().m25683h(key, strName);
                    }
                    playerMainFragment.m17397o1();
                    view.sendAccessibilityEvent(C16311C.DEFAULT_BUFFER_SEGMENT_SIZE);
                    C20390b c20390bM26863b2 = C20390b.m26863b();
                    PlayerFragmentCollapsedEvent playerFragmentCollapsedEvent = new PlayerFragmentCollapsedEvent();
                    playerFragmentCollapsedEvent.f44295a = playerMainFragment.hashCode();
                    c20390bM26863b2.m26867f(playerFragmentCollapsedEvent);
                } else if (i10 == 5) {
                    mo15934b(view, 0.0f);
                    playerMainFragment.m17397o1();
                }
            }
            AbstractC3660e abstractC3660e = this.f47955g;
            if (abstractC3660e != null) {
                abstractC3660e.mo5663c(i10);
            }
            LinkedList linkedList = playerMainFragment.f47919b0;
            if (!linkedList.isEmpty() && i10 != 2 && i10 != 1) {
                while (!linkedList.isEmpty()) {
                    ((Runnable) linkedList.poll()).run();
                }
            }
            if (playerMainFragment.getActivity() instanceof PlayerActivity) {
                PlayerActivity playerActivity = (PlayerActivity) playerMainFragment.getActivity();
                BottomSheetBehavior<FrameLayout> bottomSheetBehavior = playerActivity.f42435Z0;
                if (bottomSheetBehavior == null) {
                    playerActivity.f42428S0 = PlayerActivity.EnumC11784m.HIDE_PLAYER;
                    return;
                }
                int i11 = bottomSheetBehavior.f55859n0;
                if (i11 == 2) {
                    enumC11784m = playerActivity.f42428S0;
                } else if (i11 == 3) {
                    enumC11784m = PlayerActivity.EnumC11784m.EXPAND_PLAYER;
                } else if (i11 == 4) {
                    enumC11784m = PlayerActivity.EnumC11784m.COLLAPSE_PLAYER;
                } else if (i11 == 5) {
                    enumC11784m = PlayerActivity.EnumC11784m.HIDE_PLAYER;
                }
                playerActivity.f42428S0 = enumC11784m;
                if (playerActivity.f42442g1) {
                    playerActivity.f42444i1.run();
                }
            }
        }

        /* JADX INFO: renamed from: d */
        public final void m17405d(float f10) {
            PlayerMainFragment playerMainFragment = PlayerMainFragment.this;
            if (f10 == 0.0f) {
                playerMainFragment.f47922d.f73403f0.setAlpha(0.0f);
                playerMainFragment.f47922d.f73401d0.setVisibility(4);
            } else {
                if (playerMainFragment.f47922d.f73403f0.getAlpha() == 0.0f) {
                    playerMainFragment.f47922d.f73403f0.setAlpha(1.0f);
                }
                if (playerMainFragment.f47922d.f73401d0.getVisibility() != 0) {
                    playerMainFragment.f47922d.f73401d0.setVisibility(0);
                }
            }
            if (this.f47949a == null) {
                this.f47949a = PlayerMainFragment.m17388f1(playerMainFragment);
            }
            View view = this.f47949a;
            if (view == null || view.getWidth() <= 0 || this.f47949a.getHeight() <= 0) {
                return;
            }
            if (this.f47950b == -1.0f) {
                this.f47953e = true;
                m17407f(this.f47949a);
            } else {
                this.f47953e = false;
            }
            Rect rect = new Rect();
            playerMainFragment.f47922d.f73398a0.f73076l0.getDrawingRect(rect);
            AbstractC22298Z4 abstractC22298Z4 = playerMainFragment.f47922d;
            abstractC22298Z4.f73404g0.offsetDescendantRectToMyCoords(abstractC22298Z4.f73398a0.f73076l0, rect);
            int i10 = rect.left;
            int i11 = rect.top;
            int width = playerMainFragment.f47922d.f73398a0.f73076l0.getWidth();
            int height = playerMainFragment.f47922d.f73398a0.f73076l0.getHeight();
            float radius = playerMainFragment.f47922d.f73398a0.f73076l0.getRadius();
            Rect rect2 = new Rect();
            this.f47949a.getDrawingRect(rect2);
            playerMainFragment.f47922d.f73404g0.offsetDescendantRectToMyCoords(this.f47949a, rect2);
            float scaleX = ((1.0f - this.f47949a.getScaleX()) * this.f47949a.getPivotX()) + rect2.left;
            float scaleY = ((1.0f - this.f47949a.getScaleY()) * this.f47949a.getPivotY()) + rect2.top;
            float width2 = this.f47949a.getWidth() * this.f47950b;
            float height2 = this.f47949a.getHeight() * this.f47951c;
            float f11 = i10;
            float f12 = i11;
            float fM3637a = C2282P.m3637a(scaleX, f11, f10, f11) - scaleX;
            float fM3637a2 = C2282P.m3637a(scaleY, f12, f10, f12) - scaleY;
            float f13 = width;
            float fM3637a3 = C2282P.m3637a(width2, f13, f10, f13);
            float f14 = height;
            float fM3637a4 = C2282P.m3637a(height2, f14, f10, f14);
            float width3 = fM3637a3 / this.f47949a.getWidth();
            float height3 = fM3637a4 / this.f47949a.getHeight();
            this.f47949a.setTranslationX(fM3637a);
            this.f47949a.setTranslationY(fM3637a2);
            if (!Float.isInfinite(width3)) {
                this.f47949a.setScaleX(width3);
            }
            if (!Float.isInfinite(height3)) {
                this.f47949a.setScaleY(height3);
            }
            View view2 = this.f47949a;
            if (view2 instanceof CardView) {
                ((CardView) view2).setRadius(C2282P.m3637a(this.f47952d, radius, f10, radius) / width3);
            }
            ComponentCallbacksC9028o componentCallbacksC9028oM17395m1 = playerMainFragment.m17395m1();
            Matrix matrixMo17426v1 = (componentCallbacksC9028oM17395m1 == null || !(componentCallbacksC9028oM17395m1 instanceof AbstractC13790m)) ? null : ((AbstractC13790m) componentCallbacksC9028oM17395m1).getF47967g0();
            if (matrixMo17426v1 != null && playerMainFragment.f47922d.f73398a0.f73075k0.f47355e && PlayerMainFragment.m17389g1(playerMainFragment) != null) {
                float[] fArr = new float[9];
                matrixMo17426v1.getValues(fArr);
                float f15 = fArr[0];
                float f16 = fArr[4];
                float width4 = this.f47949a.getWidth() / this.f47949a.getHeight();
                float width5 = (this.f47949a.getWidth() * width3) / (this.f47949a.getHeight() * height3);
                Matrix matrix = new Matrix();
                if (width4 > width5) {
                    matrix.setScale((width4 / width5) * f15, f16, this.f47949a.getWidth() / 2.0f, this.f47949a.getHeight() / 2.0f);
                } else if (width4 < width5) {
                    matrix.setScale(f15, (width5 / width4) * f16, this.f47949a.getWidth() / 2.0f, this.f47949a.getHeight() / 2.0f);
                } else {
                    matrix.setScale(f15, f16, this.f47949a.getWidth() / 2.0f, this.f47949a.getHeight() / 2.0f);
                }
                PlayerMainFragment.m17389g1(playerMainFragment).setTransform(matrix);
                PlayerMainFragment.m17389g1(playerMainFragment).invalidate();
            }
            if (playerMainFragment.f47916a == EnumC13745l.SONG) {
                int i12 = playerMainFragment.f47929h;
                BottomSheetBehavior<View> bottomSheetBehavior = playerMainFragment.f47920c;
                boolean z10 = bottomSheetBehavior.f55845f;
                float f17 = i12 - (z10 ? -1 : bottomSheetBehavior.f55843e);
                int i13 = playerMainFragment.f47928g;
                float f18 = f17 / (i13 - (z10 ? -1 : bottomSheetBehavior.f55843e));
                float f19 = f10 <= f18 ? f10 / (f18 - 0.0f) : 1.0f;
                float f20 = playerMainFragment.f47926f;
                float fM3637a5 = C2282P.m3637a(0.0f, f11, f19, f11);
                float fM3637a6 = C2282P.m3637a(0.0f, f12, f19, f12) - 0.0f;
                float fM3637a7 = C2282P.m3637a(f20, f13, f19, f13);
                float fM3637a8 = C2282P.m3637a(i13, f14, f19, f14);
                playerMainFragment.f47922d.f73401d0.setTranslationX(fM3637a5 - 0.0f);
                playerMainFragment.f47922d.f73401d0.setTranslationY(fM3637a6);
                ViewGroup.LayoutParams layoutParams = playerMainFragment.f47922d.f73401d0.getLayoutParams();
                layoutParams.width = Math.round(fM3637a7);
                layoutParams.height = Math.round(fM3637a8);
                playerMainFragment.f47922d.f73401d0.setLayoutParams(layoutParams);
                ((AbstractC13743j) playerMainFragment.f47922d.f73401d0.getOutlineProvider()).f47957a = 1.0f - f19;
                playerMainFragment.f47922d.f73401d0.invalidateOutline();
            }
            InterfaceC19679e interfaceC19679eM17395m1 = playerMainFragment.m17395m1();
            if (!this.f47953e || f10 >= 1.0f) {
                float fMax = Math.max(0.0f, ((float) (Math.log(f10) * 0.5d)) + 1.0f);
                if (interfaceC19679eM17395m1 instanceof InterfaceC18895e) {
                    Iterator<View> it = ((InterfaceC18895e) interfaceC19679eM17395m1).mo16018D0().iterator();
                    while (it.hasNext()) {
                        it.next().setAlpha(fMax);
                    }
                }
                playerMainFragment.f47922d.f73395X.setAlpha(fMax);
                float fExp = (float) Math.exp((-300.0f) * f10);
                playerMainFragment.f47922d.f73398a0.f31017d.setAlpha(fExp);
                InterfaceC19679e parentFragment = playerMainFragment.getParentFragment();
                if (parentFragment instanceof InterfaceC18895e) {
                    Iterator<View> it2 = ((InterfaceC18895e) parentFragment).mo16018D0().iterator();
                    while (it2.hasNext()) {
                        it2.next().setAlpha(fExp);
                    }
                }
                if (f10 == 1.0f) {
                    playerMainFragment.f47922d.f73398a0.f73067c0.setVisibility(4);
                    playerMainFragment.f47922d.f73398a0.f31017d.setElevation(0.0f);
                    playerMainFragment.f47922d.f73403f0.setElevation(1.0f);
                } else {
                    if (f10 == 0.0f) {
                        this.f47949a.setVisibility(4);
                        return;
                    }
                    this.f47949a.setVisibility(0);
                    playerMainFragment.f47922d.f73398a0.f73067c0.setVisibility(0);
                    playerMainFragment.f47922d.f73398a0.f31017d.setElevation(1.0f);
                    playerMainFragment.f47922d.f73403f0.setElevation(0.0f);
                }
            }
        }

        /* JADX INFO: renamed from: e */
        public final void m17406e() {
            View view = this.f47949a;
            if (view != null) {
                view.setScaleX(this.f47950b);
                this.f47949a.setScaleY(this.f47951c);
                View view2 = this.f47949a;
                if (view2 instanceof CardView) {
                    ((CardView) view2).setRadius(this.f47952d);
                }
                this.f47949a = null;
                this.f47950b = -1.0f;
                this.f47951c = -1.0f;
                this.f47952d = -1.0f;
            }
        }

        /* JADX INFO: renamed from: f */
        public final void m17407f(View view) {
            this.f47949a = view;
            this.f47950b = view.getScaleX();
            this.f47951c = this.f47949a.getScaleY();
            View view2 = this.f47949a;
            this.f47952d = view2 instanceof CardView ? ((CardView) view2).getRadius() : -1.0f;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.PlayerMainFragment$j */
    /* JADX INFO: compiled from: MusicApp */
    public abstract class AbstractC13743j extends ViewOutlineProvider {

        /* JADX INFO: renamed from: a */
        public float f47957a;
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.PlayerMainFragment$k */
    /* JADX INFO: compiled from: MusicApp */
    public class C13744k implements InterfaceC25705F.c {
        public C13744k() {
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onEvents(InterfaceC25705F interfaceC25705F, InterfaceC25705F.b bVar) {
            C13655e1 c13655e1;
            C25738q c25738q = bVar.f88380a;
            boolean zM32148a = c25738q.m32148a(4, 5);
            PlayerMainFragment playerMainFragment = PlayerMainFragment.this;
            if (zM32148a) {
                int iM17309b = C13658f1.m17309b(interfaceC25705F.getPlaybackState(), interfaceC25705F.getPlayWhenReady());
                boolean z10 = playerMainFragment.f47908Q != iM17309b;
                playerMainFragment.f47908Q = iM17309b;
                C13638Y0 c13638y0 = playerMainFragment.f47905H;
                c13638y0.f47577d = iM17309b;
                c13638y0.notifyPropertyChanged(326);
                C2806x mediaBrowser = playerMainFragment.getMediaBrowser();
                if (mediaBrowser != null && (c13655e1 = playerMainFragment.f47934y) != null) {
                    long currentPosition = mediaBrowser.getCurrentPosition();
                    if (!c13655e1.f47674X) {
                        c13655e1.f47678b0 = currentPosition;
                        C13638Y0 c13638y1 = c13655e1.f47672V;
                        c13638y1.f47575b = ((int) currentPosition) / ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;
                        c13638y1.notifyPropertyChanged(122);
                        c13638y1.notifyPropertyChanged(C13449BR.totalTime);
                        c13638y1.notifyPropertyChanged(C13449BR.elapsedTimeFormatted);
                        c13638y1.notifyPropertyChanged(C13449BR.totalTimeFormatted);
                    }
                }
                C13655e1 c13655e2 = playerMainFragment.f47934y;
                C13638Y0 c13638y2 = playerMainFragment.f47905H;
                c13655e2.f47672V = c13638y2;
                playerMainFragment.f47922d.mo28854s0(c13638y2);
                C13658f1.m17317j(interfaceC25705F, playerMainFragment.f47905H);
                C2806x mediaBrowser2 = playerMainFragment.getMediaBrowser();
                if (mediaBrowser2 != null) {
                    Bundle bundleM4108g = mediaBrowser2.m4108g();
                    playerMainFragment.f47905H.m17276k(bundleM4108g.getBoolean(MediaSessionConstants.PLAYBACK_STATE_EXTRA_LIVE_STREAM, false));
                    C13638Y0 c13638y3 = playerMainFragment.f47905H;
                    bundleM4108g.getBoolean(MediaSessionConstants.PLAYBACK_STATE_EXTRA_CAN_SET_RADIO_LIKE_STATE, false);
                    c13638y3.notifyPropertyChanged(C13449BR.likeEnabled);
                    int i10 = bundleM4108g.getInt(MediaSessionConstants.PLAYBACK_STATE_EXTRA_VOCAL_ATTENUATION_STATE, 3);
                    playerMainFragment.f47905H.f47573Z = i10 == 0 || i10 == 1;
                } else {
                    playerMainFragment.f47905H.m17276k(false);
                    playerMainFragment.f47905H.notifyPropertyChanged(C13449BR.likeEnabled);
                    playerMainFragment.f47905H.f47573Z = false;
                }
                if (z10) {
                    int i11 = playerMainFragment.f47920c.f55859n0;
                    if (i11 == 1 || i11 == 2) {
                        playerMainFragment.f47919b0.add(new RunnableC13805t0(this));
                    } else {
                        playerMainFragment.f47917a0.m17406e();
                    }
                }
            }
            if (c25738q.f88763a.get(9)) {
                boolean shuffleModeEnabled = interfaceC25705F.getShuffleModeEnabled();
                C13638Y0 c13638y4 = playerMainFragment.f47905H;
                if (shuffleModeEnabled != c13638y4.f47585x) {
                    c13638y4.f47585x = shuffleModeEnabled;
                }
            }
            if (c25738q.f88763a.get(8)) {
                int repeatMode = interfaceC25705F.getRepeatMode();
                C13638Y0 c13638y5 = playerMainFragment.f47905H;
                if (repeatMode != c13638y5.f47563H) {
                    c13638y5.f47563H = repeatMode;
                }
            }
            if (c25738q.m32148a(4, 5, 9, 0, 8)) {
                C13658f1.m17317j(interfaceC25705F, playerMainFragment.f47905H);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v4, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
        /* JADX WARN: Type inference failed for: r1v8, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
        /* JADX WARN: Type inference failed for: r2v2, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
        /* JADX WARN: Type inference failed for: r2v8, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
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
        @Override // p987z3.InterfaceC25705F.c
        public final void onMediaMetadataChanged(C25746y c25746y) {
            ActionSheetDialogFragment actionSheetDialogFragment;
            PlayerMainFragment playerMainFragment = PlayerMainFragment.this;
            float playerAspectRatio = playerMainFragment.f47911V.getPlayerAspectRatio();
            PlaybackItem playbackItemM17259b = C13616P.m17259b(c25746y);
            boolean zM17457f = playerAspectRatio > 0.0f ? C13820g1.m17457f(playbackItemM17259b, playerAspectRatio, playerMainFragment.f47907M) : false;
            if (C13658f1.m17315h(playbackItemM17259b, playerMainFragment.f47907M) || zM17457f) {
                BaseContentItem baseContentItemM17258a = C13616P.m17258a(c25746y);
                C2806x mediaBrowser = playerMainFragment.getMediaBrowser();
                if (mediaBrowser != null && mediaBrowser.getDuration() != C16311C.TIME_UNSET) {
                    C13638Y0 c13638y0 = playerMainFragment.f47905H;
                    c13638y0.f47576c = (int) (mediaBrowser.getDuration() / 1000);
                    c13638y0.notifyPropertyChanged(122);
                    c13638y0.notifyPropertyChanged(C13449BR.totalTime);
                    c13638y0.notifyPropertyChanged(C13449BR.elapsedTimeFormatted);
                    c13638y0.notifyPropertyChanged(C13449BR.totalTimeFormatted);
                }
                playerMainFragment.f47906L = C13616P.m17258a(c25746y);
                playerMainFragment.f47907M = (BaseContentItem) C13658f1.m17311d(c25746y, playerMainFragment.f47907M, playerMainFragment.f47923d0);
                C13655e1 c13655e1 = playerMainFragment.f47934y;
                if (c13655e1 != null) {
                    BaseContentItem baseContentItem = playerMainFragment.f47906L;
                    Bundle bundle = c25746y.f89108J;
                    if (bundle != null) {
                        c13655e1.f47677a0 = bundle.getInt(MediaSessionConstants.METADATA_KEY_MEDIA_ITEM_TYPE);
                    }
                    c13655e1.f42895j = baseContentItem;
                }
                AbstractC22298Z4 abstractC22298Z4 = playerMainFragment.f47922d;
                if (abstractC22298Z4 != 0) {
                    abstractC22298Z4.mo28851p0(playerMainFragment.f47907M);
                    BaseContentItem baseContentItem2 = playerMainFragment.f47907M;
                    if (baseContentItem2 != null) {
                        int contentType = baseContentItem2.getContentType();
                        playerMainFragment.f47922d.f73398a0.f73075k0.setVideoThumbnailAspectRatio((contentType == 2 || contentType == 3 || contentType == 4 || contentType == 6) ? 1.7777778f : 1.0f);
                    }
                    playerMainFragment.f47922d.mo28850o0(baseContentItemM17258a);
                    playerMainFragment.f47922d.f73398a0.f73067c0.setContentDescription(String.format(playerMainFragment.f47922d.f73398a0.f73067c0.getContext().getString(R.string.miniplayer_playing), playerMainFragment.f47907M.getTitle()));
                    playerMainFragment.f47922d.m11694n();
                }
                if (playerMainFragment.getActivity() != null && !playerMainFragment.getActivity().isFinishing() && (actionSheetDialogFragment = (ActionSheetDialogFragment) playerMainFragment.getChildFragmentManager().m12158E("actionsheet")) != null) {
                    ExtensionsKt.m19317w(actionSheetDialogFragment);
                }
            }
            C2806x mediaBrowser2 = playerMainFragment.getMediaBrowser();
            if (mediaBrowser2 != null) {
                playerMainFragment.f47905H.m17276k(mediaBrowser2.m4108g().getBoolean(MediaSessionConstants.PLAYBACK_STATE_EXTRA_LIVE_STREAM, false));
                C13658f1.m17317j(mediaBrowser2, playerMainFragment.f47905H);
            }
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onVideoSizeChanged(C25721W c25721w) {
            NowPlayingContentView nowPlayingContentView;
            int i10;
            int i11 = c25721w.f88618a;
            PlayerMainFragment playerMainFragment = PlayerMainFragment.this;
            AbstractC22298Z4 abstractC22298Z4 = playerMainFragment.f47922d;
            if (abstractC22298Z4 == null || (nowPlayingContentView = abstractC22298Z4.f73398a0.f73075k0) == null) {
                return;
            }
            if (i11 == 0 || (i10 = c25721w.f88619b) == 0) {
                nowPlayingContentView.setVideoAspectRatio(1.0f);
                playerMainFragment.f47922d.f73398a0.f73075k0.setVideoEnabled(false);
                return;
            }
            float f10 = (i11 * c25721w.f88620c) / i10;
            float f11 = f10 >= 1.0f ? 1.7777778f : f10;
            float height = nowPlayingContentView.getVideoDisplay().getHeight();
            int iRound = Math.round(height * f11);
            Matrix matrix = new Matrix();
            if (f10 > f11) {
                matrix.setScale(f10 / f11, 1.0f, iRound / 2.0f, height / 2.0f);
            } else if (f10 < f11) {
                matrix.setScale(1.0f, f11 / f10, iRound / 2.0f, height / 2.0f);
            } else {
                matrix.setScale(1.0f, 1.0f);
            }
            playerMainFragment.f47922d.f73398a0.f73075k0.getVideoDisplay().setTransform(matrix);
            playerMainFragment.f47922d.f73398a0.f73075k0.setVideoAspectRatio(f11);
            playerMainFragment.f47922d.f73398a0.f73075k0.setVideoEnabled(true);
            LyricsBackgroundLayerView lyricsBackgroundLayerView = playerMainFragment.f47922d.f73395X;
            Bitmap bitmap = lyricsBackgroundLayerView.f47323b;
            Bitmap bitmap2 = LyricsBackgroundLayerView.f47312d0;
            if (bitmap == bitmap2) {
                return;
            }
            lyricsBackgroundLayerView.setArtwork(bitmap2);
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'SONG' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.PlayerMainFragment$l */
    /* JADX INFO: compiled from: MusicApp */
    public static final class EnumC13745l {
        private static final /* synthetic */ EnumC13745l[] $VALUES;
        public static final EnumC13745l LYRICS;
        public static final EnumC13745l QUEUE;
        public static final EnumC13745l SONG;
        private final Class<? extends AbstractC13790m> mClz;
        private final String mTag;
        private final EnumMap<EnumC13746m, Integer> mWidgetToResMap;

        static {
            String str = PlayerMainFragment.f47900g0;
            EnumC13746m enumC13746m = EnumC13746m.COVER_ART_CONTAINER;
            Pair pair = new Pair(enumC13746m, Integer.valueOf(R.string.player_cover_art_container_transition_name));
            EnumC13746m enumC13746m2 = EnumC13746m.COVER_ART_IMAGE;
            Pair pair2 = new Pair(enumC13746m2, Integer.valueOf(R.string.player_cover_art_image_transition_name));
            EnumC13746m enumC13746m3 = EnumC13746m.VIDEO_SURFACE;
            EnumC13745l enumC13745l = new EnumC13745l("SONG", 0, PlayerSongViewFragment.class, str, pair, pair2, new Pair(enumC13746m3, Integer.valueOf(R.string.player_video_surface_transition_name)));
            SONG = enumC13745l;
            EnumC13745l enumC13745l2 = new EnumC13745l("LYRICS", 1, PlayerLyricsViewFragment.class, PlayerMainFragment.f47901h0, new Pair(enumC13746m, Integer.valueOf(R.string.lyrics_cover_art_container_transition_name)), new Pair(enumC13746m2, Integer.valueOf(R.string.lyrics_cover_art_image_transition_name)), new Pair(enumC13746m3, Integer.valueOf(R.string.lyrics_video_surface_transition_name)));
            LYRICS = enumC13745l2;
            EnumC13745l enumC13745l3 = new EnumC13745l("QUEUE", 2, NewPlayerQueueViewFragment.class, PlayerMainFragment.f47902i0, new Pair(enumC13746m, Integer.valueOf(R.string.queue_cover_art_container_transition_name)), new Pair(enumC13746m2, Integer.valueOf(R.string.queue_cover_art_image_transition_name)), new Pair(enumC13746m3, Integer.valueOf(R.string.queue_video_surface_transition_name)));
            QUEUE = enumC13745l3;
            $VALUES = new EnumC13745l[]{enumC13745l, enumC13745l2, enumC13745l3};
        }

        public EnumC13745l(String str, int i10, Class cls, String str2, Pair... pairArr) {
            super(str, i10);
            this.mWidgetToResMap = new EnumMap<>(EnumC13746m.class);
            this.mClz = cls;
            this.mTag = str2;
            for (Pair pair : pairArr) {
                this.mWidgetToResMap.put((EnumC13746m) pair.first, (Integer) pair.second);
            }
        }

        public static EnumC13745l valueOf(String str) {
            return (EnumC13745l) Enum.valueOf(EnumC13745l.class, str);
        }

        public static EnumC13745l[] values() {
            return (EnumC13745l[]) $VALUES.clone();
        }

        /* JADX INFO: renamed from: a */
        public final C11883a m17408a() {
            try {
                return (C11883a) this.mClz.getMethod("newInstance", Bundle.class).invoke(null, new Bundle());
            } catch (IllegalAccessException e10) {
                String str = PlayerMainFragment.f47900g0;
                this.mClz.getSimpleName();
                throw new RuntimeException(e10);
            } catch (NoSuchMethodException e11) {
                String str2 = PlayerMainFragment.f47900g0;
                this.mClz.getSimpleName();
                throw new RuntimeException(e11);
            } catch (InvocationTargetException e12) {
                String str3 = PlayerMainFragment.f47900g0;
                this.mClz.getSimpleName();
                e12.getMessage();
                throw new RuntimeException(e12);
            }
        }

        /* JADX INFO: renamed from: e */
        public final String m17409e() {
            return this.mTag;
        }

        /* JADX INFO: renamed from: g */
        public final String m17410g(EnumC13746m enumC13746m) {
            if (!this.mWidgetToResMap.containsKey(enumC13746m)) {
                return null;
            }
            Integer num = this.mWidgetToResMap.get(enumC13746m);
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            return AppleMusicApplication.C10541a.m15193a().getString(num.intValue());
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.PlayerMainFragment$m */
    /* JADX INFO: compiled from: MusicApp */
    public static final class EnumC13746m {
        private static final /* synthetic */ EnumC13746m[] $VALUES;
        public static final EnumC13746m COVER_ART_CONTAINER;
        public static final EnumC13746m COVER_ART_IMAGE;
        public static final EnumC13746m VIDEO_SURFACE;

        static {
            EnumC13746m enumC13746m = new EnumC13746m("COVER_ART_CONTAINER", 0);
            COVER_ART_CONTAINER = enumC13746m;
            EnumC13746m enumC13746m2 = new EnumC13746m("COVER_ART_IMAGE", 1);
            COVER_ART_IMAGE = enumC13746m2;
            EnumC13746m enumC13746m3 = new EnumC13746m("VIDEO_SURFACE", 2);
            VIDEO_SURFACE = enumC13746m3;
            $VALUES = new EnumC13746m[]{enumC13746m, enumC13746m2, enumC13746m3};
        }

        public EnumC13746m() {
            throw null;
        }

        public static EnumC13746m valueOf(String str) {
            return (EnumC13746m) Enum.valueOf(EnumC13746m.class, str);
        }

        public static EnumC13746m[] values() {
            return (EnumC13746m[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: f1 */
    public static View m17388f1(PlayerMainFragment playerMainFragment) {
        InterfaceC19679e interfaceC19679eM17395m1 = playerMainFragment.m17395m1();
        if (interfaceC19679eM17395m1 == null || !(interfaceC19679eM17395m1 instanceof InterfaceC18895e)) {
            return null;
        }
        for (Map.Entry<View, String> entry : ((InterfaceC18895e) interfaceC19679eM17395m1).mo16019O(playerMainFragment.f47916a).entrySet()) {
            if (entry.getValue().equals(playerMainFragment.f47916a.m17410g(EnumC13746m.COVER_ART_CONTAINER))) {
                return entry.getKey();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: g1 */
    public static TextureView m17389g1(PlayerMainFragment playerMainFragment) {
        ComponentCallbacksC9028o componentCallbacksC9028oM17395m1 = playerMainFragment.m17395m1();
        if (componentCallbacksC9028oM17395m1 == null || !(componentCallbacksC9028oM17395m1 instanceof AbstractC13790m)) {
            return null;
        }
        return ((AbstractC13790m) componentCallbacksC9028oM17395m1).mo17350u1();
    }

    /* JADX WARN: Type inference failed for: r6v7, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
    /* JADX INFO: renamed from: h1 */
    public static void m17390h1(PlayerMainFragment playerMainFragment, boolean z10, AbstractC23659p abstractC23659p) {
        float y10;
        float f10;
        int i10;
        int i11;
        float f11;
        float x10 = playerMainFragment.f47922d.f73401d0.getX();
        float y11 = playerMainFragment.f47922d.f73401d0.getY();
        int width = playerMainFragment.f47922d.f73401d0.getWidth();
        int height = playerMainFragment.f47922d.f73401d0.getHeight();
        float alpha = playerMainFragment.f47922d.f73401d0.getAlpha();
        if (z10) {
            i10 = playerMainFragment.f47926f;
            i11 = playerMainFragment.f47928g;
            f10 = (C13820g1.m17455d(playerMainFragment.f47907M, playerMainFragment.f47911V.getPlayerAspectRatio(), EditorialVideo.Flavor.DETAIL_TALL) == null || !playerMainFragment.canLoadContent()) ? 0.0f : 1.0f;
            y10 = 0.0f;
            f11 = 0.0f;
        } else {
            float x11 = playerMainFragment.f47922d.f73396Y.getX();
            y10 = playerMainFragment.f47922d.f73397Z.getY();
            int dimensionPixelSize = playerMainFragment.f47922d.f31017d.getResources().getDimensionPixelSize(R.dimen.player_thumbnail_height);
            if (playerMainFragment.f47922d.f31017d.getResources().getBoolean(R.bool.isrtl)) {
                x11 -= dimensionPixelSize;
            }
            f10 = 0.0f;
            i10 = dimensionPixelSize;
            i11 = i10;
            f11 = x11;
        }
        if (abstractC23659p != null) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(abstractC23659p.f79102c);
            valueAnimatorOfFloat.setInterpolator(abstractC23659p.f79103d);
            valueAnimatorOfFloat.addUpdateListener(new C13793n0(playerMainFragment, z10, x10, f11, y11, y10, width, i10, height, i11, alpha, f10));
            abstractC23659p.m30017a(new C13795o0(playerMainFragment, valueAnimatorOfFloat, z10, x10, y11, width, height, alpha));
            return;
        }
        float f12 = y10;
        ((AbstractC13743j) playerMainFragment.f47922d.f73401d0.getOutlineProvider()).f47957a = z10 ? 0.0f : 1.0f;
        playerMainFragment.f47922d.f73401d0.invalidateOutline();
        playerMainFragment.f47922d.f73401d0.setX(f11);
        playerMainFragment.f47922d.f73401d0.setY(f12);
        ViewGroup.LayoutParams layoutParams = playerMainFragment.f47922d.f73401d0.getLayoutParams();
        layoutParams.width = i10;
        layoutParams.height = i11;
        playerMainFragment.f47922d.f73401d0.setLayoutParams(layoutParams);
        playerMainFragment.f47922d.f73401d0.setAlpha(f10);
    }

    /* JADX INFO: renamed from: i1 */
    public final void m17391i1() {
        BagConfig bagConfigM3016b = C1787a.m3016b();
        if (this.f47916a == null && bagConfigM3016b == null) {
            C18715d c18715dM24829d = C18715d.m24829d();
            Context context = getContext();
            c18715dM24829d.getClass();
            if (C18715d.m24831f(context)) {
                C0767v.m1394e().m26792d().awaitBagConfigWithTimeout(C0911a.m1575g(getViewLifecycleOwner()), new C5013j(this, 5), new C6095m0(this, 1));
                return;
            }
        }
        m17392j1(bagConfigM3016b);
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
    /* JADX INFO: renamed from: j1 */
    public final void m17392j1(BagConfig bagConfig) {
        char c10 = 1;
        char c11 = 1;
        if (this.f47916a == null) {
            if (bagConfig == null || !bagConfig.isDefaultLyricsOn()) {
                this.f47916a = EnumC13745l.SONG;
            } else {
                this.f47916a = EnumC13745l.LYRICS;
            }
        }
        EnumC13745l enumC13745l = this.f47916a;
        EnumC13745l enumC13745l2 = EnumC13745l.LYRICS;
        m17398p1(enumC13745l == enumC13745l2);
        this.f47913X.setValue(this.f47916a);
        AbstractC8989G childFragmentManager = getChildFragmentManager();
        childFragmentManager.getClass();
        C9008a c9008a = new C9008a(childFragmentManager);
        C11883a c11883aM17408a = this.f47916a.m17408a();
        c9008a.m12269e(R.id.player_fragments_host, c11883aM17408a, this.f47916a.m17409e());
        c9008a.m12270f(new RunnableC13740g(c11883aM17408a));
        if (!getChildFragmentManager().m12166Q()) {
            c9008a.m12297h(false);
        }
        this.f47918b = false;
        C20390b.m26863b().m26871j(0, this, false);
        this.f47922d.f31017d.post(new RunnableC13801r0(this));
        this.f47922d.f73398a0.f73075k0.getVideoDisplay().setSurfaceTextureListener(new TextureViewSurfaceTextureListenerC13803s0(this));
        this.f47922d.f73398a0.f73075k0.getArtworkView().setOnResourceAction(new C13783i0(this));
        this.f47911V.getCoverArtLiveResult().observe(getViewLifecycleOwner(), new InterfaceC9141K<PlayerCoverArtViewModel.C13890b>() { // from class: com.apple.android.music.player.fragment.PlayerMainFragment.11
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(PlayerCoverArtViewModel.C13890b c13890b) {
                if (c13890b != null) {
                    if (c13890b.f48393a == PlayerCoverArtViewModel.EnumC13891c.ALL_BLACK_BACKGROUND_REQUESTED) {
                        LyricsBackgroundLayerView lyricsBackgroundLayerView = PlayerMainFragment.this.f47922d.f73395X;
                        Bitmap bitmap = lyricsBackgroundLayerView.f47323b;
                        Bitmap bitmap2 = LyricsBackgroundLayerView.f47312d0;
                        if (bitmap == bitmap2) {
                            return;
                        }
                        lyricsBackgroundLayerView.setArtwork(bitmap2);
                        return;
                    }
                    Bitmap bitmap3 = c13890b.f48394b;
                    if (bitmap3 != null && !bitmap3.isRecycled()) {
                        String str = PlayerMainFragment.f47900g0;
                        PlayerMainFragment.this.f47922d.f73395X.setArtwork(bitmap3);
                    } else if (bitmap3.isRecycled()) {
                        String str2 = PlayerMainFragment.f47900g0;
                    }
                }
            }
        });
        this.f47911V.getPlayerBackgroundEnabledResult().observe(getViewLifecycleOwner(), new InterfaceC9141K<Boolean>() { // from class: com.apple.android.music.player.fragment.PlayerMainFragment.12
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(Boolean bool) {
                PlayerMainFragment.this.f47922d.f73395X.setSkipInvalidate(!bool.booleanValue());
            }
        });
        this.f47927f0 = new ViewTreeObserverOnWindowFocusChangeListenerC13785j0(this);
        this.f47922d.f31017d.getViewTreeObserver().addOnWindowFocusChangeListener(this.f47927f0);
        C24870N.m30969a(this.f47922d.f31017d, new C7230J(this, c11 == true ? 1 : 0));
        View currentView = this.f47922d.f73401d0.getCurrentView();
        DataBinderMapperImpl dataBinderMapperImpl = C8878g.f31038a;
        C24870N.m30969a(((AbstractC22275Xf) ViewDataBinding.m11676o(currentView)).f73300b0, new C7231K(this, c10 == true ? 1 : 0));
        C20390b.m26863b().m26871j(0, this.f47921c0, false);
        this.f47922d.f73395X.setReducedEffects(this.f47916a != enumC13745l2);
    }

    /* JADX INFO: renamed from: k1 */
    public final Surface m17393k1() {
        ComponentCallbacksC9028o componentCallbacksC9028oM17395m1 = m17395m1();
        Surface surface = null;
        if (componentCallbacksC9028oM17395m1 instanceof AbstractC13790m) {
            AbstractC13790m abstractC13790m = (AbstractC13790m) componentCallbacksC9028oM17395m1;
            TextureView textureViewMo17350u1 = abstractC13790m.mo17350u1();
            SurfaceTexture surfaceTexture = textureViewMo17350u1 != null ? textureViewMo17350u1.getSurfaceTexture() : null;
            if (surfaceTexture != null) {
                surface = new Surface(surfaceTexture);
                if (!abstractC13790m.f48080L) {
                    abstractC13790m.mo17326D1();
                }
            }
        }
        return surface;
    }

    /* JADX INFO: renamed from: l1 */
    public final InterfaceC3945q m17394l1() {
        if (!(getActivity() instanceof TopNavigationActivity)) {
            return null;
        }
        BaseActivityFragment baseActivityFragmentMo15792Y0 = ((TopNavigationActivity) getActivity()).mo15792Y0();
        return baseActivityFragmentMo15792Y0 != null ? baseActivityFragmentMo15792Y0 : new C3930b();
    }

    /* JADX INFO: renamed from: m1 */
    public final ComponentCallbacksC9028o m17395m1() {
        if (isAdded()) {
            return getChildFragmentManager().m12158E(this.f47916a.m17409e());
        }
        return null;
    }

    /* JADX INFO: renamed from: n1 */
    public final boolean m17396n1() {
        BottomSheetBehavior<View> bottomSheetBehavior = this.f47920c;
        return (bottomSheetBehavior != null ? bottomSheetBehavior.f55859n0 : -1) == 3;
    }

    /* JADX INFO: renamed from: o1 */
    public final void m17397o1() {
        if (this.f47916a != EnumC13745l.LYRICS) {
            C2806x mediaBrowser = getMediaBrowser();
            boolean z10 = false;
            if (!m17396n1() || mediaBrowser == null) {
                C13606L0.m17223R(getActivity(), false);
                return;
            }
            C25721W c25721wMo4084O = mediaBrowser.mo4084O();
            ActivityC9033t activity = getActivity();
            if (c25721wMo4084O.f88618a != 0 && c25721wMo4084O.f88619b != 0 && mediaBrowser.getPlaybackState() != 1) {
                z10 = true;
            }
            C13606L0.m17223R(activity, z10);
        }
    }

    @Override // com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityC9033t owner = requireActivity();
        C19981l.m26525g(owner, "owner");
        C9167f0 viewModelStore = owner.getViewModelStore();
        C9165e0.c defaultViewModelProviderFactory = owner.getDefaultViewModelProviderFactory();
        C23411d c23411dM1027c = C0532k.m1027c(defaultViewModelProviderFactory, "factory", viewModelStore, defaultViewModelProviderFactory, owner.getDefaultViewModelCreationExtras());
        InterfaceC23815d interfaceC23815dM27454k = C20883a.m27454k(PlayerCoverArtViewModel.class);
        String strMo26514h = interfaceC23815dM27454k.mo26514h();
        if (strMo26514h == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.f47911V = (PlayerCoverArtViewModel) c23411dM1027c.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dM27454k);
        ActivityC9033t owner2 = requireActivity();
        C19981l.m26525g(owner2, "owner");
        C9167f0 viewModelStore2 = owner2.getViewModelStore();
        C9165e0.c defaultViewModelProviderFactory2 = owner2.getDefaultViewModelProviderFactory();
        C23411d c23411dM1027c2 = C0532k.m1027c(defaultViewModelProviderFactory2, "factory", viewModelStore2, defaultViewModelProviderFactory2, owner2.getDefaultViewModelCreationExtras());
        InterfaceC23815d interfaceC23815dM27454k2 = C20883a.m27454k(MainActivityViewModel.class);
        String strMo26514h2 = interfaceC23815dM27454k2.mo26514h();
        if (strMo26514h2 == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.f47912W = (MainActivityViewModel) c23411dM1027c2.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h2), interfaceC23815dM27454k2);
        this.f47914Y = new Handler();
        this.f47915Z = new RunnableC13737d();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f47917a0 = new C13742i();
        this.f47905H = new C13638Y0();
        this.f47934y = new C13655e1(getContext(), this.f47905H);
        Enum enumValueOf = null;
        this.f47933x = new C13592E0(null, this.f47934y);
        this.f47920c = BottomSheetBehavior.m22228D(viewGroup);
        AbstractC22298Z4 abstractC22298Z4 = (AbstractC22298Z4) C8878g.m11715d(layoutInflater, R.layout.fragment_player_main, viewGroup, false, this.f47933x);
        this.f47922d = abstractC22298Z4;
        this.f47934y.f47670T = this.f47920c;
        abstractC22298Z4.f73401d0.setClipToOutline(true);
        this.f47922d.f73401d0.setOutlineProvider(new C13738e());
        C13739f c13739f = new C13739f(this);
        AbstractC22298Z4 abstractC22298Z5 = this.f47922d;
        View[] viewArr = {abstractC22298Z5.f73399b0.f73298Z, abstractC22298Z5.f73400c0.f73298Z};
        for (int i10 = 0; i10 < 2; i10++) {
            View view = viewArr[i10];
            PaintDrawable paintDrawable = new PaintDrawable();
            Paint paint = paintDrawable.getPaint();
            paint.setAntiAlias(true);
            paint.setDither(true);
            paintDrawable.setShape(new RectShape());
            paintDrawable.setShaderFactory(c13739f);
            view.setBackground(paintDrawable);
        }
        this.f47914Y.postDelayed(this.f47915Z, 42L);
        this.f47922d.mo28854s0(this.f47905H);
        this.f47922d.mo28852q0(this.f47934y);
        this.f47922d.f73395X.setViewLifecycleOwner(getViewLifecycleOwner());
        Resources resources = getResources();
        if (resources.getBoolean(R.bool.draws_under_system_bars)) {
            this.f47922d.mo11685g0(getViewLifecycleOwner());
            if (getActivity() instanceof PlayerActivity) {
                PlayerActivity playerActivity = (PlayerActivity) getActivity();
                if (resources.getBoolean(R.bool.player_slides_behind_status_bar)) {
                    this.f47922d.mo28855t0(playerActivity.f42432W0);
                }
                this.f47922d.mo28853r0(playerActivity.f42433X0);
            } else if (getActivity() instanceof MainActivity) {
                ActivityC9033t owner = requireActivity();
                C19981l.m26525g(owner, "owner");
                C9167f0 viewModelStore = owner.getViewModelStore();
                C9165e0.c defaultViewModelProviderFactory = owner.getDefaultViewModelProviderFactory();
                C23411d c23411dM1027c = C0532k.m1027c(defaultViewModelProviderFactory, "factory", viewModelStore, defaultViewModelProviderFactory, owner.getDefaultViewModelCreationExtras());
                InterfaceC23815d interfaceC23815dM27454k = C20883a.m27454k(MainActivityViewModel.class);
                String strMo26514h = interfaceC23815dM27454k.mo26514h();
                if (strMo26514h == null) {
                    throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                }
                MainActivityViewModel mainActivityViewModel = (MainActivityViewModel) c23411dM1027c.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dM27454k);
                this.f47922d.mo28855t0(mainActivityViewModel.getLiveStatusBarHeight());
                this.f47922d.mo28853r0(mainActivityViewModel.getLiveNavBarHeight());
            }
        }
        C19465u0 c19465u0 = C19465u0.f62547a;
        C19382I0 c19382i0 = C19382I0.f62053a;
        AbstractC4310e.a<String> key = C19465u0.f62555i;
        C19981l.m26525g(key, "key");
        String strM25685b = C19382I0.m25685b(key);
        if (strM25685b != null && strM25685b.length() != 0) {
            try {
                enumValueOf = Enum.valueOf(EnumC13745l.class, strM25685b);
            } catch (IllegalArgumentException unused) {
            }
        }
        this.f47916a = (EnumC13745l) enumValueOf;
        m17391i1();
        if (bundle != null) {
            String str = f47903j0;
            if (bundle.containsKey(str)) {
                this.f47922d.f73398a0.f73067c0.setVisibility(bundle.getInt(str));
            }
        }
        Drawable background = this.f47922d.f73398a0.f73067c0.getBackground();
        if (background instanceof LayerDrawable) {
            this.f47924e = (LayerDrawable) background.mutate();
        }
        if (this.f47924e != null) {
            this.f47912W.getFloatingElementColorScheme().observe(getViewLifecycleOwner(), new InterfaceC9141K<C0326l0>() { // from class: com.apple.android.music.player.fragment.PlayerMainFragment.6
                @Override // androidx.lifecycle.InterfaceC9141K
                public void onChanged(C0326l0 c0326l0) {
                    Integer numValueOf;
                    Integer numValueOf2;
                    ColorStateList colorStateListM26662b;
                    C0322j0.m543c(PlayerMainFragment.this.f47924e, c0326l0);
                    Context context = PlayerMainFragment.this.f47922d.f31017d.getContext();
                    if (C0326l0.f1142c.equals(c0326l0)) {
                        numValueOf = null;
                        colorStateListM26662b = null;
                        numValueOf2 = null;
                    } else {
                        InterfaceC21222a<Integer> interfaceC21222a = c0326l0.f1144b;
                        if (c0326l0.f1143a) {
                            numValueOf = Integer.valueOf(context.getColor(R.color.label_color_dark));
                            numValueOf2 = Integer.valueOf(C15493F.m19321a(interfaceC21222a.invoke().intValue(), context.getColor(R.color.secondary_label_color_dark), true));
                            colorStateListM26662b = C20117a.m26662b(context, R.color.player_button_selector_dark);
                        } else {
                            numValueOf = Integer.valueOf(context.getColor(R.color.label_color_light));
                            numValueOf2 = Integer.valueOf(C15493F.m19321a(interfaceC21222a.invoke().intValue(), context.getColor(R.color.secondary_label_color_light), false));
                            colorStateListM26662b = C20117a.m26662b(context, R.color.player_button_selector_light);
                        }
                    }
                    PlayerMainFragment.this.f47922d.f73398a0.mo28811r0(numValueOf);
                    PlayerMainFragment.this.f47922d.f73398a0.mo28815v0(numValueOf2);
                    PlayerMainFragment.this.f47922d.f73398a0.mo28816w0(colorStateListM26662b);
                }
            });
        }
        return this.f47922d.f31017d;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroy() {
        super.onDestroy();
        this.f47914Y = null;
    }

    @Override // com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroyView() {
        InterfaceC8251a interfaceC8251aM17274b;
        AbstractC22298Z4 abstractC22298Z4;
        super.onDestroyView();
        this.f47907M = null;
        BottomSheetBehavior<View> bottomSheetBehavior = this.f47920c;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.m22235I(this.f47917a0);
        }
        if (this.f47927f0 != null && (abstractC22298Z4 = this.f47922d) != null) {
            abstractC22298Z4.f31017d.getViewTreeObserver().removeOnWindowFocusChangeListener(this.f47927f0);
            this.f47927f0 = null;
        }
        this.f47914Y.removeCallbacksAndMessages(null);
        C13820g1.m17453b(this.f47922d.f73399b0.f73300b0);
        C13820g1.m17453b(this.f47922d.f73400c0.f73300b0);
        this.f47911V.resetPlayerSize();
        C20390b.m26863b().m26873l(this);
        C20390b.m26863b().m26873l(this.f47921c0);
        this.f47918b = false;
        if (this.f47925e0 == null || (interfaceC8251aM17274b = C13635X.m17273a().m17274b()) == null) {
            return;
        }
        interfaceC8251aM17274b.mo10798f(this.f47925e0);
        this.f47925e0 = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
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
    public void onEventMainThread(PlayerImageUpdate playerImageUpdate) {
        ?? r10 = this.f47907M;
        if (r10 != 0) {
            this.f47922d.mo28851p0(r10);
            this.f47922d.mo28850o0(this.f47906L);
            this.f47922d.m11694n();
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onPause() {
        super.onPause();
        C13606L0.m17223R(getActivity(), false);
        if (this.f47932l) {
            this.f47932l = false;
            BottomSheetBehavior<View> bottomSheetBehavior = this.f47920c;
            if ((bottomSheetBehavior != null ? bottomSheetBehavior.f55859n0 : -1) == 4) {
                m17403u1(null);
            }
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onResume() {
        SurfaceTexture surfaceTexture;
        Object obj = this.f47922d;
        if (obj == null) {
            obj = "null";
        }
        Objects.toString(obj);
        super.onResume();
        while (true) {
            LinkedList linkedList = f47904k0;
            if (linkedList.isEmpty()) {
                break;
            } else {
                ((SurfaceTexture) linkedList.remove()).release();
            }
        }
        if (!this.f47932l && (surfaceTexture = this.f47922d.f73398a0.f73075k0.getVideoDisplay().getSurfaceTexture()) != null) {
            this.f47932l = true;
            BottomSheetBehavior<View> bottomSheetBehavior = this.f47920c;
            if ((bottomSheetBehavior != null ? bottomSheetBehavior.f55859n0 : -1) == 4) {
                m17403u1(new Surface(surfaceTexture));
            }
        }
        if (this.f47922d != null) {
            m17402t1();
        }
        m17404v1(C13635X.m17273a().m17274b().mo10795c(), Boolean.valueOf(C13635X.m17273a().m17274b().mo10799k()));
    }

    @Override // com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        AbstractC22298Z4 abstractC22298Z4 = this.f47922d;
        if (abstractC22298Z4 != null) {
            bundle.putInt(f47903j0, abstractC22298Z4.f73398a0.f73067c0.getVisibility());
        }
    }

    @Override // com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onStart() {
        super.onStart();
        C13653e.m17282E(this.f47909T);
        C13653e.m17283F(this.f47910U);
        m17400r1();
        if (this.f47918b) {
            m17391i1();
        }
        if (m17396n1()) {
            PorterDuff.Mode mode = PorterDuff.Mode.ADD;
            C13658f1.m17318k(this.f47922d.f73402e0);
        }
    }

    @Override // com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onStop() {
        super.onStop();
        C13653e.m17284G(this.f47909T);
        C13653e.m17285H(this.f47910U);
        EnumC13745l enumC13745l = this.f47916a;
        if (enumC13745l != null) {
            C19465u0 c19465u0 = C19465u0.f62547a;
            C19382I0 c19382i0 = C19382I0.f62053a;
            AbstractC4310e.a<String> key = C19465u0.f62555i;
            C19981l.m26525g(key, "key");
            String strName = enumC13745l.name();
            C19382I0.f62053a.getClass();
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            AppleMusicApplication.C10541a.m15195c().m15187e().m25683h(key, strName);
        }
        C13658f1.m17312e(this.f47922d.f73402e0);
    }

    /* JADX INFO: renamed from: p1 */
    public final void m17398p1(boolean z10) {
        C2806x mediaBrowser = getMediaBrowser();
        if (mediaBrowser != null) {
            Bundle bundle = new Bundle();
            bundle.putBoolean(MediaSessionConstants.COMMAND_ARGUMENT_LYRICS_DISPLAYED, z10);
            mediaBrowser.m4128q0(new C2775r4(MediaSessionConstants.COMMAND_LYRICS_DISPLAYED, Bundle.EMPTY), bundle);
        }
    }

    /* JADX INFO: renamed from: q1 */
    public final void m17399q1(ComponentCallbacksC9028o componentCallbacksC9028o, ArrayList arrayList) {
        C18896f c18896f = new C18896f();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            C23648e c23648e = c18896f.f60678k0;
            ArrayList<String> arrayList2 = c23648e.f79106g;
            if (str != null) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>();
                }
                if (!arrayList2.contains(str)) {
                    arrayList2.add(str);
                }
            }
            c23648e.f79106g = arrayList2;
        }
        c18896f.m30038K(new C13797p0(this));
        componentCallbacksC9028o.setSharedElementEnterTransition(c18896f);
        C23649f c23649f = new C23649f();
        c23649f.f79102c = 500L;
        c23649f.f79103d = C15495G.f52489h;
        c23649f.m30017a(new C13799q0(this));
        componentCallbacksC9028o.setEnterTransition(c23649f);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x009f  */
    /* JADX INFO: renamed from: r1 */
    public final void m17400r1() {
        int i10;
        Surface surfaceM17393k1;
        C2806x mediaBrowser = getMediaBrowser();
        if (mediaBrowser == null || (i10 = this.f47920c.f55859n0) == 1 || i10 == 2) {
            return;
        }
        for (EnumC13745l enumC13745l : EnumC13745l.values()) {
            ComponentCallbacksC9028o componentCallbacksC9028oM12158E = getChildFragmentManager().m12158E(enumC13745l.m17409e());
            if (componentCallbacksC9028oM12158E instanceof AbstractC13790m) {
                AbstractC13790m abstractC13790m = (AbstractC13790m) componentCallbacksC9028oM12158E;
                abstractC13790m.f48088a.f47670T = this.f47920c;
                abstractC13790m.mo17326D1();
            }
        }
        m17398p1(this.f47916a == EnumC13745l.LYRICS);
        C13744k c13744k = this.f47909T;
        C13653e.m17284G(c13744k);
        C13653e.m17282E(c13744k);
        C13741h c13741h = this.f47910U;
        C13653e.m17285H(c13741h);
        C13653e.m17283F(c13741h);
        c13744k.onMediaMetadataChanged(mediaBrowser.mo4113i0());
        c13744k.onEvents(mediaBrowser, C13658f1.m17310c(4, 0, 8, 9));
        c13744k.onVideoSizeChanged(mediaBrowser.mo4084O());
        m17397o1();
        if (m17396n1()) {
            surfaceM17393k1 = m17393k1();
        } else {
            BottomSheetBehavior<View> bottomSheetBehavior = this.f47920c;
            if ((bottomSheetBehavior != null ? bottomSheetBehavior.f55859n0 : -1) == 1) {
                surfaceM17393k1 = m17393k1();
            } else {
                SurfaceTexture surfaceTexture = this.f47922d.f73398a0.f73075k0.getVideoDisplay().getSurfaceTexture();
                surfaceM17393k1 = surfaceTexture != null ? new Surface(surfaceTexture) : null;
            }
        }
        if (surfaceM17393k1 != null && surfaceM17393k1.isValid() && isResumed()) {
            m17403u1(surfaceM17393k1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:117:0x0285  */
    /* JADX WARN: Code duplicated, block: B:146:0x032e  */
    /* JADX WARN: Code duplicated, block: B:149:0x0334  */
    /* JADX WARN: Code duplicated, block: B:161:0x0374  */
    /* JADX WARN: Code duplicated, block: B:163:0x037e  */
    /* JADX WARN: Code duplicated, block: B:165:0x0387  */
    /* JADX WARN: Code duplicated, block: B:167:0x0393  */
    /* JADX WARN: Code duplicated, block: B:169:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:174:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:175:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:179:0x03de  */
    /* JADX WARN: Code duplicated, block: B:182:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:183:0x03ed  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: s1 */
    public final void m17401s1(EnumC13745l enumC13745l, Bundle bundle) {
        Handler handler;
        ComponentCallbacksC9028o componentCallbacksC9028o;
        AbstractC8989G abstractC8989G;
        ComponentCallbacksC9028o componentCallbacksC9028o2;
        boolean z10;
        C9008a c9008a;
        AbstractC8989G abstractC8989G2;
        Object obj;
        C11883a c11883aM17408a;
        boolean z11;
        boolean z12;
        Bundle arguments;
        boolean z13;
        if (this.f47930j || this.f47931k) {
            if (bundle != null) {
                String str = C15495G.f52492k;
                if (bundle.containsKey(str) && R.string.no_lyrics_message == bundle.getInt(str) && (handler = this.f47914Y) != null) {
                    handler.postDelayed(new RunnableC13787k0(this, enumC13745l, bundle), 500L);
                    return;
                }
                return;
            }
            return;
        }
        this.f47931k = true;
        this.f47930j = true;
        this.f47917a0.m17406e();
        AbstractC8989G childFragmentManager = getChildFragmentManager();
        ComponentCallbacksC9028o componentCallbacksC9028oM12158E = childFragmentManager.m12158E(this.f47916a.m17409e());
        EnumC13745l enumC13745l2 = this.f47916a;
        ArrayList arrayList = new ArrayList();
        EnumC13745l enumC13745l3 = this.f47916a;
        EnumC13746m enumC13746m = EnumC13746m.COVER_ART_IMAGE;
        arrayList.add(enumC13745l3.m17410g(enumC13746m));
        EnumC13745l enumC13745l4 = this.f47916a;
        EnumC13746m enumC13746m2 = EnumC13746m.VIDEO_SURFACE;
        arrayList.add(enumC13745l4.m17410g(enumC13746m2));
        EnumC13745l enumC13745l5 = this.f47916a;
        if (enumC13745l5 == enumC13745l) {
            Objects.toString(enumC13745l5);
            this.f47916a = EnumC13745l.SONG;
            if (enumC13745l == EnumC13745l.LYRICS) {
                m17398p1(false);
            }
        } else {
            Objects.toString(enumC13745l);
            this.f47916a = enumC13745l;
            EnumC13745l enumC13745l6 = EnumC13745l.LYRICS;
            if (enumC13745l2 == enumC13745l6 || enumC13745l == enumC13745l6) {
                m17398p1(enumC13745l == enumC13745l6);
            }
        }
        this.f47913X.setValue(this.f47916a);
        ComponentCallbacksC9028o componentCallbacksC9028oM12158E2 = childFragmentManager.m12158E(this.f47916a.m17409e());
        if (bundle == null || (!(bundle.getBoolean(C15495G.f52494m, false) || bundle.getBoolean(C15495G.f52495n, false)) || m17394l1() == null || this.f47907M == null)) {
            componentCallbacksC9028o = componentCallbacksC9028oM12158E2;
            abstractC8989G = childFragmentManager;
            componentCallbacksC9028o2 = componentCallbacksC9028oM12158E;
        } else {
            EnumC13745l enumC13745l7 = this.f47916a;
            EnumC13745l enumC13745l8 = EnumC13745l.LYRICS;
            componentCallbacksC9028o = componentCallbacksC9028oM12158E2;
            if (enumC13745l7 == enumC13745l8) {
                if (componentCallbacksC9028o != null) {
                    SongInfo.SongInfoPtr songInfoPtr = ((PlayerLyricsViewFragment) componentCallbacksC9028o).f47831f1;
                    SongInfo.SongInfoNative songInfoNative = songInfoPtr != null ? songInfoPtr.get() : null;
                    if (songInfoNative != null && Long.toString(songInfoNative.getAdamId()).equals(this.f47907M.getId())) {
                        boolean zM17319l = C13658f1.m17319l(this.f47905H, songInfoNative, this.f47906L);
                        int iM25790b = C19441i0.m25790b();
                        componentCallbacksC9028o2 = componentCallbacksC9028oM12158E;
                        abstractC8989G = childFragmentManager;
                        C3933e c3933e = new C3933e(zM17319l ? "LyricsStatic" : (songInfoNative.getAvailableTiming() == EnumC0910a.Word && (iM25790b == 2 || (iM25790b == 1 && C19465u0.m25825g()))) ? "LyricsSyllable" : "LyricsTimeSync", songInfoNative.getLanguage(), Boolean.valueOf(zM17319l), m17394l1());
                        HashMap map = new HashMap();
                        String str2 = c3933e.f13427d;
                        str2.getClass();
                        map.put("lyricsType", str2.equals("LyricsStatic") ? "static" : !str2.equals("LyricsSyllable") ? "timeSync" : "syllable");
                        map.put("kind", Relationship.SONG_RELATIONSHIP_KEY);
                        String str3 = componentCallbacksC9028o2 != null ? ((AbstractC13790m) componentCallbacksC9028o2).mo17347q1().f13427d : null;
                        ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.button;
                        ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.NAVIGATE;
                        boolean z14 = this.f47905H.f47573Z;
                        C13332c.m16936g(c3933e, clickTargetType, clickActionType, "showLyrics", null, null, map, null, EnumC13331b.ACTION_CONTEXT_BUTTON, C3933e.m6041a("NowPlaying", str3));
                    }
                    arrayList.add(this.f47916a.m17410g(enumC13746m));
                    arrayList.add(this.f47916a.m17410g(enumC13746m2));
                    abstractC8989G2 = abstractC8989G;
                    c9008a = new C9008a(abstractC8989G2);
                    c9008a.f31454p = true;
                    if (componentCallbacksC9028o2 == null && m17396n1()) {
                        ComponentCallbacksC9028o componentCallbacksC9028o3 = componentCallbacksC9028o2;
                        if (componentCallbacksC9028o3 instanceof InterfaceC18895e) {
                            for (Map.Entry<View, String> entry : ((InterfaceC18895e) componentCallbacksC9028o3).mo16019O(this.f47916a).entrySet()) {
                                View key = entry.getKey();
                                String value = entry.getValue();
                                if (C9001T.f31465a != null || C9001T.f31466b != null) {
                                    WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                                    String strM30936e = C24861E.d.m30936e(key);
                                    if (strM30936e == null) {
                                        throw new IllegalArgumentException("Unique transitionNames are required for all sharedElements");
                                    }
                                    if (c9008a.f31452n == null) {
                                        c9008a.f31452n = new ArrayList<>();
                                        c9008a.f31453o = new ArrayList<>();
                                    } else {
                                        if (c9008a.f31453o.contains(value)) {
                                            throw new IllegalArgumentException(C1364j.m2297c("A shared element with the target name '", value, "' has already been added to the transaction."));
                                        }
                                        if (c9008a.f31452n.contains(strM30936e)) {
                                            throw new IllegalArgumentException(C1364j.m2297c("A shared element with the source name '", strM30936e, "' has already been added to the transaction."));
                                        }
                                    }
                                    c9008a.f31452n.add(strM30936e);
                                    c9008a.f31453o.add(value);
                                }
                            }
                            C23649f c23649f = new C23649f();
                            c23649f.f79102c = 500L;
                            c23649f.f79103d = C15495G.f52489h;
                            componentCallbacksC9028o3.setExitTransition(c23649f);
                        }
                        c9008a.m12301l(componentCallbacksC9028o3);
                        obj = componentCallbacksC9028o3;
                    } else {
                        obj = componentCallbacksC9028o2;
                    }
                    if (componentCallbacksC9028o == null && m17396n1()) {
                        if (bundle != null) {
                            componentCallbacksC9028o.getArguments().putAll(bundle);
                        }
                        if (z10) {
                            Bundle arguments2 = componentCallbacksC9028o.getArguments();
                            arguments2.putBoolean(C15495G.f52496o, true);
                            if (obj != null) {
                                arguments2.putString("ARGS_METRICS_METRICS_PAGE_ID", ((AbstractC13790m) obj).mo17347q1().f13427d);
                            }
                        }
                        ComponentCallbacksC9028o componentCallbacksC9028o4 = componentCallbacksC9028o;
                        if (obj != null) {
                            m17399q1(componentCallbacksC9028o4, arrayList);
                        }
                        c9008a.m12305p(componentCallbacksC9028o4);
                        c9008a.m12270f(new RunnableC13789l0(this, componentCallbacksC9028o4, enumC13745l2));
                        z11 = false;
                        z12 = true;
                    } else {
                        c11883aM17408a = this.f47916a.m17408a();
                        if (bundle != null) {
                            c11883aM17408a.getArguments().putAll(bundle);
                        }
                        if (z10) {
                            arguments = c11883aM17408a.getArguments();
                            arguments.putBoolean(C15495G.f52496o, true);
                            if (obj != null) {
                                arguments.putString("ARGS_METRICS_METRICS_PAGE_ID", ((AbstractC13790m) obj).mo17347q1().f13427d);
                            }
                        }
                        if (obj != null && m17396n1()) {
                            m17399q1(c11883aM17408a, arrayList);
                        }
                        if (m17396n1()) {
                            z12 = true;
                            c9008a.mo12268d(R.id.player_fragments_host, c11883aM17408a, this.f47916a.m17409e(), 1);
                            z11 = false;
                        } else {
                            z11 = false;
                            z12 = true;
                            c9008a.f31454p = false;
                            c9008a.m12269e(R.id.player_fragments_host, c11883aM17408a, this.f47916a.m17409e());
                            this.f47930j = false;
                            this.f47931k = false;
                        }
                        c9008a.m12270f(new RunnableC13791m0(this, c11883aM17408a, enumC13745l2));
                    }
                    if (!abstractC8989G2.m12166Q()) {
                        c9008a.m12297h(z11);
                    }
                    LyricsBackgroundLayerView lyricsBackgroundLayerView = this.f47922d.f73395X;
                    if (this.f47916a != EnumC13745l.LYRICS) {
                        z13 = z12;
                    } else {
                        z13 = z11;
                    }
                    lyricsBackgroundLayerView.setReducedEffects(z13);
                }
                abstractC8989G = childFragmentManager;
                componentCallbacksC9028o2 = componentCallbacksC9028oM12158E;
                z10 = true;
                arrayList.add(this.f47916a.m17410g(enumC13746m));
                arrayList.add(this.f47916a.m17410g(enumC13746m2));
                abstractC8989G2 = abstractC8989G;
                c9008a = new C9008a(abstractC8989G2);
                c9008a.f31454p = true;
                if (componentCallbacksC9028o2 == null) {
                    obj = componentCallbacksC9028o2;
                } else {
                    obj = componentCallbacksC9028o2;
                }
                if (componentCallbacksC9028o == null) {
                    c11883aM17408a = this.f47916a.m17408a();
                    if (bundle != null) {
                        c11883aM17408a.getArguments().putAll(bundle);
                    }
                    if (z10) {
                        arguments = c11883aM17408a.getArguments();
                        arguments.putBoolean(C15495G.f52496o, true);
                        if (obj != null) {
                            arguments.putString("ARGS_METRICS_METRICS_PAGE_ID", ((AbstractC13790m) obj).mo17347q1().f13427d);
                        }
                    }
                    if (obj != null) {
                        m17399q1(c11883aM17408a, arrayList);
                    }
                    if (m17396n1()) {
                        z12 = true;
                        c9008a.mo12268d(R.id.player_fragments_host, c11883aM17408a, this.f47916a.m17409e(), 1);
                        z11 = false;
                    } else {
                        z11 = false;
                        z12 = true;
                        c9008a.f31454p = false;
                        c9008a.m12269e(R.id.player_fragments_host, c11883aM17408a, this.f47916a.m17409e());
                        this.f47930j = false;
                        this.f47931k = false;
                    }
                    c9008a.m12270f(new RunnableC13791m0(this, c11883aM17408a, enumC13745l2));
                } else {
                    c11883aM17408a = this.f47916a.m17408a();
                    if (bundle != null) {
                        c11883aM17408a.getArguments().putAll(bundle);
                    }
                    if (z10) {
                        arguments = c11883aM17408a.getArguments();
                        arguments.putBoolean(C15495G.f52496o, true);
                        if (obj != null) {
                            arguments.putString("ARGS_METRICS_METRICS_PAGE_ID", ((AbstractC13790m) obj).mo17347q1().f13427d);
                        }
                    }
                    if (obj != null) {
                        m17399q1(c11883aM17408a, arrayList);
                    }
                    if (m17396n1()) {
                        z12 = true;
                        c9008a.mo12268d(R.id.player_fragments_host, c11883aM17408a, this.f47916a.m17409e(), 1);
                        z11 = false;
                    } else {
                        z11 = false;
                        z12 = true;
                        c9008a.f31454p = false;
                        c9008a.m12269e(R.id.player_fragments_host, c11883aM17408a, this.f47916a.m17409e());
                        this.f47930j = false;
                        this.f47931k = false;
                    }
                    c9008a.m12270f(new RunnableC13791m0(this, c11883aM17408a, enumC13745l2));
                }
                if (!abstractC8989G2.m12166Q()) {
                    c9008a.m12297h(z11);
                }
                LyricsBackgroundLayerView lyricsBackgroundLayerView2 = this.f47922d.f73395X;
                if (this.f47916a != EnumC13745l.LYRICS) {
                    z13 = z12;
                } else {
                    z13 = z11;
                }
                lyricsBackgroundLayerView2.setReducedEffects(z13);
            }
            abstractC8989G = childFragmentManager;
            componentCallbacksC9028o2 = componentCallbacksC9028oM12158E;
            EnumC13745l enumC13745l9 = EnumC13745l.QUEUE;
            if (enumC13745l7 == enumC13745l9) {
                String str4 = ((AbstractC13790m) componentCallbacksC9028o2).mo17347q1().f13427d;
                m17394l1();
                EnumC13331b.m16921t(getContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "showUpNext", null, null, null);
            } else if (enumC13745l2 == enumC13745l8 && enumC13745l7 == EnumC13745l.SONG) {
                SongInfo.SongInfoPtr songInfoPtr2 = ((PlayerLyricsViewFragment) componentCallbacksC9028o2).f47831f1;
                SongInfo.SongInfoNative songInfoNative2 = songInfoPtr2 != null ? songInfoPtr2.get() : null;
                boolean zM17319l2 = songInfoNative2 != null ? C13658f1.m17319l(this.f47905H, songInfoNative2, this.f47906L) : true;
                int iM25790b2 = C19441i0.m25790b();
                C3933e c3933e2 = new C3933e(zM17319l2 ? "LyricsStatic" : (songInfoNative2.getAvailableTiming() == EnumC0910a.Word && (iM25790b2 == 2 || (iM25790b2 == 1 && C19465u0.m25825g()))) ? "LyricsSyllable" : "LyricsTimeSync", songInfoNative2 != null ? songInfoNative2.getLanguage() : LocaleUtil.getSystemLyricsLanguage(), Boolean.valueOf(zM17319l2), m17394l1());
                String str5 = c3933e2.f13427d;
                HashMap map2 = new HashMap();
                str5.getClass();
                map2.put("lyricsType", str5.equals("LyricsStatic") ? "static" : !str5.equals("LyricsSyllable") ? "timeSync" : "syllable");
                map2.put("kind", Relationship.SONG_RELATIONSHIP_KEY);
                ClickEvent.ClickTargetType clickTargetType2 = ClickEvent.ClickTargetType.button;
                ClickEvent.ClickActionType clickActionType2 = ClickEvent.ClickActionType.NAVIGATE;
                boolean z15 = this.f47905H.f47573Z;
                C13332c.m16936g(c3933e2, clickTargetType2, clickActionType2, "hideLyrics", null, null, map2, null, EnumC13331b.ACTION_CONTEXT_BUTTON, C3933e.m6041a("NowPlaying", str5));
            } else if (enumC13745l2 == enumC13745l9 && enumC13745l7 == EnumC13745l.SONG) {
                m17394l1();
                EnumC13331b.m16921t(getContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "hideUpNext", null, null, null);
            }
        }
        z10 = false;
        arrayList.add(this.f47916a.m17410g(enumC13746m));
        arrayList.add(this.f47916a.m17410g(enumC13746m2));
        abstractC8989G2 = abstractC8989G;
        c9008a = new C9008a(abstractC8989G2);
        c9008a.f31454p = true;
        if (componentCallbacksC9028o2 == null) {
            obj = componentCallbacksC9028o2;
        } else {
            obj = componentCallbacksC9028o2;
        }
        if (componentCallbacksC9028o == null) {
            c11883aM17408a = this.f47916a.m17408a();
            if (bundle != null) {
                c11883aM17408a.getArguments().putAll(bundle);
            }
            if (z10) {
                arguments = c11883aM17408a.getArguments();
                arguments.putBoolean(C15495G.f52496o, true);
                if (obj != null) {
                    arguments.putString("ARGS_METRICS_METRICS_PAGE_ID", ((AbstractC13790m) obj).mo17347q1().f13427d);
                }
            }
            if (obj != null) {
                m17399q1(c11883aM17408a, arrayList);
            }
            if (m17396n1()) {
                z12 = true;
                c9008a.mo12268d(R.id.player_fragments_host, c11883aM17408a, this.f47916a.m17409e(), 1);
                z11 = false;
            } else {
                z11 = false;
                z12 = true;
                c9008a.f31454p = false;
                c9008a.m12269e(R.id.player_fragments_host, c11883aM17408a, this.f47916a.m17409e());
                this.f47930j = false;
                this.f47931k = false;
            }
            c9008a.m12270f(new RunnableC13791m0(this, c11883aM17408a, enumC13745l2));
        } else {
            c11883aM17408a = this.f47916a.m17408a();
            if (bundle != null) {
                c11883aM17408a.getArguments().putAll(bundle);
            }
            if (z10) {
                arguments = c11883aM17408a.getArguments();
                arguments.putBoolean(C15495G.f52496o, true);
                if (obj != null) {
                    arguments.putString("ARGS_METRICS_METRICS_PAGE_ID", ((AbstractC13790m) obj).mo17347q1().f13427d);
                }
            }
            if (obj != null) {
                m17399q1(c11883aM17408a, arrayList);
            }
            if (m17396n1()) {
                z12 = true;
                c9008a.mo12268d(R.id.player_fragments_host, c11883aM17408a, this.f47916a.m17409e(), 1);
                z11 = false;
            } else {
                z11 = false;
                z12 = true;
                c9008a.f31454p = false;
                c9008a.m12269e(R.id.player_fragments_host, c11883aM17408a, this.f47916a.m17409e());
                this.f47930j = false;
                this.f47931k = false;
            }
            c9008a.m12270f(new RunnableC13791m0(this, c11883aM17408a, enumC13745l2));
        }
        if (!abstractC8989G2.m12166Q()) {
            c9008a.m12297h(z11);
        }
        LyricsBackgroundLayerView lyricsBackgroundLayerView3 = this.f47922d.f73395X;
        if (this.f47916a != EnumC13745l.LYRICS) {
            z13 = z12;
        } else {
            z13 = z11;
        }
        lyricsBackgroundLayerView3.setReducedEffects(z13);
    }

    /* JADX INFO: renamed from: t1 */
    public final void m17402t1() {
        ActivityC9033t owner = getActivity();
        C19981l.m26525g(owner, "owner");
        C9167f0 viewModelStore = owner.getViewModelStore();
        C9165e0.c defaultViewModelProviderFactory = owner.getDefaultViewModelProviderFactory();
        C23411d c23411dM1027c = C0532k.m1027c(defaultViewModelProviderFactory, "factory", viewModelStore, defaultViewModelProviderFactory, owner.getDefaultViewModelCreationExtras());
        InterfaceC23815d interfaceC23815dM27454k = C20883a.m27454k(PlayerActivityViewModel.class);
        String strMo26514h = interfaceC23815dM27454k.mo26514h();
        if (strMo26514h == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        PlayerActivityViewModel playerActivityViewModel = (PlayerActivityViewModel) c23411dM1027c.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dM27454k);
        if (playerActivityViewModel.getSharePlayConnected()) {
            C24676a[] c24676aArrMo10796d = C13635X.m17273a().m17274b().mo10796d();
            int length = c24676aArrMo10796d.length;
            if (c24676aArrMo10796d.length > 0) {
                String strValueOf = String.valueOf(c24676aArrMo10796d.length);
                for (C24676a c24676a : c24676aArrMo10796d) {
                    if (c24676a.f84146e) {
                        String routeTypeString = playerActivityViewModel.getRouteTypeString(getContext());
                        boolean zIsEmpty = routeTypeString.isEmpty();
                        String str = c24676a.f84145d;
                        this.f47922d.f73398a0.mo28812s0(!zIsEmpty ? getString(R.string.shareplay_miniplayer_participants_label, strValueOf, str, routeTypeString) : getString(R.string.shareplay_miniplayer_participants_label_alternative, strValueOf, str));
                        this.f47922d.f73398a0.mo28813t0(getString(R.string.number_participants, Integer.valueOf(c24676aArrMo10796d.length)));
                        return;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: u1 */
    public final void m17403u1(Surface surface) {
        MediaPlayerController mediaPlayerController;
        if (getMediaBrowser() == null || (mediaPlayerController = C13635X.m17273a().f47560b) == null) {
            return;
        }
        mediaPlayerController.setVideoOutputSurface(surface);
    }

    /* JADX INFO: renamed from: v1 */
    public final void m17404v1(String str, Boolean bool) {
        InterfaceC8251a interfaceC8251aM17274b;
        ActivityC9033t activity = getActivity();
        if (activity == null || activity.isFinishing() || activity.m12337M().m12166Q()) {
            return;
        }
        ActivityC9033t owner = requireActivity();
        C19981l.m26525g(owner, "owner");
        C9167f0 viewModelStore = owner.getViewModelStore();
        C9165e0.c defaultViewModelProviderFactory = owner.getDefaultViewModelProviderFactory();
        C23411d c23411dM1027c = C0532k.m1027c(defaultViewModelProviderFactory, "factory", viewModelStore, defaultViewModelProviderFactory, owner.getDefaultViewModelCreationExtras());
        InterfaceC23815d interfaceC23815dM27454k = C20883a.m27454k(PlayerActivityViewModel.class);
        String strMo26514h = interfaceC23815dM27454k.mo26514h();
        if (strMo26514h == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        PlayerActivityViewModel playerActivityViewModel = (PlayerActivityViewModel) c23411dM1027c.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dM27454k);
        playerActivityViewModel.setIsSharePlayConnected(bool.booleanValue());
        playerActivityViewModel.setRouteType(str);
        boolean zBooleanValue = bool.booleanValue();
        int i10 = 0;
        if (!zBooleanValue) {
            this.f47922d.f73398a0.mo28812s0(null);
            if (this.f47925e0 != null && (interfaceC8251aM17274b = C13635X.m17273a().m17274b()) != null) {
                Objects.toString(this.f47925e0);
                interfaceC8251aM17274b.toString();
                interfaceC8251aM17274b.mo10798f(this.f47925e0);
                this.f47925e0 = null;
            }
            EnumC13745l[] enumC13745lArrValues = EnumC13745l.values();
            int length = enumC13745lArrValues.length;
            while (i10 < length) {
                ComponentCallbacksC9028o componentCallbacksC9028oM12158E = getChildFragmentManager().m12158E(enumC13745lArrValues[i10].m17409e());
                if (componentCallbacksC9028oM12158E != null) {
                    componentCallbacksC9028oM12158E.toString();
                }
                if (componentCallbacksC9028oM12158E instanceof PlayerSongViewFragment) {
                    ((PlayerSongViewFragment) componentCallbacksC9028oM12158E).m17434B1();
                    return;
                } else {
                    if (componentCallbacksC9028oM12158E instanceof AbstractC13790m) {
                        Objects.toString(componentCallbacksC9028oM12158E);
                        ((AbstractC13790m) componentCallbacksC9028oM12158E).m17434B1();
                        return;
                    }
                    i10++;
                }
            }
            return;
        }
        EnumC13745l[] enumC13745lArrValues2 = EnumC13745l.values();
        int length2 = enumC13745lArrValues2.length;
        while (i10 < length2) {
            ComponentCallbacksC9028o componentCallbacksC9028oM12158E2 = getChildFragmentManager().m12158E(enumC13745lArrValues2[i10].m17409e());
            if (componentCallbacksC9028oM12158E2 != null) {
                componentCallbacksC9028oM12158E2.toString();
            }
            if (componentCallbacksC9028oM12158E2 instanceof PlayerSongViewFragment) {
                componentCallbacksC9028oM12158E2.toString();
                ((PlayerSongViewFragment) componentCallbacksC9028oM12158E2).m17447j1();
                break;
            } else {
                if (componentCallbacksC9028oM12158E2 instanceof AbstractC13790m) {
                    componentCallbacksC9028oM12158E2.toString();
                    ((AbstractC13790m) componentCallbacksC9028oM12158E2).m17447j1();
                    break;
                }
                i10++;
            }
        }
        InterfaceC8251a interfaceC8251aM17274b2 = C13635X.m17273a().m17274b();
        Object obj = this.f47925e0;
        if (obj == null) {
            obj = "null";
        }
        Objects.toString(obj);
        if (interfaceC8251aM17274b2 != null) {
            interfaceC8251aM17274b2.toString();
        }
        C13735b c13735b = this.f47925e0;
        if (c13735b == null) {
            C13735b c13735b2 = new C13735b(playerActivityViewModel);
            this.f47925e0 = c13735b2;
            interfaceC8251aM17274b2.mo10793a(c13735b2);
            Objects.toString(this.f47925e0);
        } else {
            Objects.toString(c13735b);
            Objects.toString(interfaceC8251aM17274b2);
        }
        m17402t1();
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.PlayerMainFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public class C13735b implements InterfaceC8251a.a {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ PlayerActivityViewModel f47936a;

        public C13735b(PlayerActivityViewModel playerActivityViewModel) {
            this.f47936a = playerActivityViewModel;
        }

        @Override // p527Z9.InterfaceC8251a.a
        /* JADX INFO: renamed from: b */
        public final void mo9879b(C24676a[] c24676aArr, C24676a[] c24676aArr2) {
            String str;
            PlayerMainFragment playerMainFragment = PlayerMainFragment.this;
            if (playerMainFragment.getContext() != null) {
                int length = c24676aArr2.length;
                int i10 = 0;
                while (true) {
                    if (i10 >= length) {
                        str = "";
                        break;
                    }
                    C24676a c24676a = c24676aArr2[i10];
                    if (c24676a.f84146e) {
                        str = c24676a.f84145d;
                        break;
                    }
                    i10++;
                }
                String routeTypeString = this.f47936a.getRouteTypeString(playerMainFragment.getContext());
                playerMainFragment.f47922d.f73398a0.mo28812s0(!routeTypeString.isEmpty() ? playerMainFragment.getString(R.string.shareplay_miniplayer_participants_label, String.valueOf(c24676aArr2.length), str, routeTypeString) : playerMainFragment.getString(R.string.shareplay_miniplayer_participants_label_alternative, String.valueOf(c24676aArr2.length), str));
                playerMainFragment.f47922d.f73398a0.mo28813t0(playerMainFragment.getString(R.string.number_participants, Integer.valueOf(c24676aArr2.length)));
            }
        }

        @Override // p527Z9.InterfaceC8251a.a
        /* JADX INFO: renamed from: a */
        public final void mo9878a() {
        }
    }
}
