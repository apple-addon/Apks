package com.apple.android.music.player.fragment;

import C3.C0993k;
import H.C1151a;
import J4.C1483x;
import J4.r4;
import Sb.C2237m0;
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
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.C2853a;
import androidx.fragment.app.ComponentCallbacksC2867o;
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
import com.apple.android.music.common.fragment.C3464a;
import com.apple.android.music.common.fragment.MusicContentFragment;
import com.apple.android.music.common.fragment.MusicContentFragment.e;
import com.apple.android.music.eventbus.PlayerImageUpdate;
import com.apple.android.music.events.PlayerFragmentCollapsedEvent;
import com.apple.android.music.events.PlayerFragmentExpandedEvent;
import com.apple.android.music.events.PlayerFragmentSlideEvent;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.internals.EditorialVideo;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.playback.controller.MediaPlayerController;
import com.apple.android.music.playback.util.LocaleUtil;
import com.apple.android.music.player.C3890e;
import com.apple.android.music.player.LyricsBackgroundLayerView;
import com.apple.android.music.player.NowPlayingContentView;
import com.apple.android.music.player.PlayerBottomSheetBehavior;
import com.apple.android.music.player.Y0;
import com.apple.android.music.player.e1;
import com.apple.android.music.player.f1;
import com.apple.android.music.player.g1;
import com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.ttml.javanative.model.SongInfo;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.viewmodel.PlayerActivityViewModel;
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
import p202ja.C5120i0;
import p202ja.C5143u0;
import p338q8.Xf;
import p338q8.Z4;
import p509z3.C7054q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PlayerMainFragment extends C3464a implements ia.a.c {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final String f46629g0 = PlayerMainFragment.class.getName().concat(".PLAYER_SONG_FRAGMENT_TAG");

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final String f46630h0 = PlayerMainFragment.class.getName().concat(".PLAYER_LYRICS_FRAGMENT_TAG");

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final String f46631i0 = PlayerMainFragment.class.getName().concat(".PLAYER_QUEUE_FRAGMENT_TAG");

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final String f46632j0 = PlayerMainFragment.class.getName().concat(".MINI_PLAYER_VISIBILITY");

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final LinkedList f46633k0 = new LinkedList();

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public Y0 f46634H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public BaseContentItem f46635L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public BaseContentItem f46636M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f46637Q;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public PlayerCoverArtViewModel f46640V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public MainActivityViewModel f46641W;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public Handler f46643Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public d f46644Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l f46645a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public i f46646a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f46647b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BottomSheetBehavior<View> f46649c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Z4 f46651d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public LayerDrawable f46653e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public b f46654e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public ViewTreeObserverOnWindowFocusChangeListenerC3913j0 f46656f0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f46659j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f46660k;
    public boolean l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public com.apple.android.music.player.E0 f46661x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public e1 f46662y;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f46655f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f46657g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f46658h = -1;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final k f46638T = new k();

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final h f46639U = new h();

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final MutableLiveData<l> f46642X = new MutableLiveData<>();

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final LinkedList f46648b0 = new LinkedList();

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final a f46650c0 = new a();

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final c f46652d0 = new c();

    /* JADX INFO: compiled from: MusicApp */
    public class a {
        public a() {
        }

        public void onEventMainThread(PlayerFragmentExpandedEvent playerFragmentExpandedEvent) {
            p248lh.b.b().l(this);
            PlayerMainFragment playerMainFragment = PlayerMainFragment.this;
            PlayerMainFragment.h1(playerMainFragment, playerMainFragment.f46645a == l.SONG, null);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c implements Dh.e<CollectionItemView> {
        public c() {
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
        /* JADX WARN: Type inference failed for: r0v9, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
        @Override // Dh.e
        public final void accept(CollectionItemView collectionItemView) throws Throwable {
            PlayerMainFragment playerMainFragment;
            ?? r10;
            CollectionItemView collectionItemView2 = collectionItemView;
            if (collectionItemView2 == null || (r10 = (playerMainFragment = PlayerMainFragment.this).f46636M) == 0) {
                return;
            }
            if ((r10.getPersistentId() == 0 || playerMainFragment.f46636M.getPersistentId() != collectionItemView2.getPersistentId()) && (playerMainFragment.f46636M.getId() == null || !playerMainFragment.f46636M.getId().equals(collectionItemView2.getId()))) {
                return;
            }
            playerMainFragment.f46636M.overwriteLibraryDataFrom((BaseContentItem) collectionItemView2);
            playerMainFragment.f46636M.setProgress(-1.0f);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i10;
            PlayerMainFragment playerMainFragment = PlayerMainFragment.this;
            if (playerMainFragment.f46645a == l.SONG && playerMainFragment.f46651d.f71693d0.getVisibility() == 0 && playerMainFragment.isResumed() && (((i10 = playerMainFragment.f46649c.f54409n0) == 3 || i10 == 1) && !playerMainFragment.f46640V.isThermalThrottled() && !C5143u0.e())) {
                View currentView = playerMainFragment.f46651d.f71693d0.getCurrentView();
                DataBinderMapperImpl dataBinderMapperImpl = androidx.databinding.g.f30584a;
                Xf xf2 = (Xf) ViewDataBinding.o(currentView);
                if (xf2.f71591a0.getVisibility() != 0) {
                    TextureView textureView = xf2.f71592b0;
                    if ((textureView.getSurfaceTextureListener() instanceof Y7.d) && ((Y7.d) textureView.getSurfaceTextureListener()).c()) {
                        g1.a(textureView, xf2.f71588X, xf2.f71589Y, null);
                    }
                }
            }
            playerMainFragment.f46643Y.postDelayed(this, 42L);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class e extends j {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float f46668b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f46669c;

        public e() {
            this.f46685a = 0.0f;
            this.f46668b = PlayerMainFragment.this.f46651d.f71687X.f46055a;
            this.f46669c = PlayerMainFragment.this.getResources().getDimension(R.dimen.corner_radius_s);
        }

        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            String str = PlayerMainFragment.f46629g0;
            boolean zIsTablet = PlayerMainFragment.this.isTablet();
            float f10 = this.f46669c;
            float f11 = this.f46668b;
            if (!zIsTablet || Build.VERSION.SDK_INT < 33) {
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), ((f10 - f11) * this.f46685a) + f11);
                return;
            }
            Path path = new Path();
            float f12 = this.f46685a;
            path.addRoundRect(new RectF(0.0f, 0.0f, view.getWidth(), view.getHeight()), new float[]{((f10 - f11) * f12) + f11, I6.P.a(f10, f11, f12, f11), I6.P.a(f10, f11, f12, f11), I6.P.a(f10, f11, f12, f11), I6.P.a(f10, 0.0f, f12, 0.0f), I6.P.a(f10, 0.0f, f12, 0.0f), I6.P.a(f10, 0.0f, f12, 0.0f), I6.P.a(f10, 0.0f, f12, 0.0f)}, Path.Direction.CW);
            outline.setPath(path);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class f extends ShapeDrawable.ShaderFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final BitmapShader f46671a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f46672b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float[] f46673c;

        public f(PlayerMainFragment playerMainFragment) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(new int[]{playerMainFragment.getContext().getColor(R.color.player_motion_legibility_base)}, 1, 1, Bitmap.Config.ARGB_8888);
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            this.f46671a = new BitmapShader(bitmapCreateBitmap, tileMode, tileMode);
            this.f46672b = new int[]{playerMainFragment.getContext().getColor(R.color.white_alpha_20), 0, -1};
            this.f46673c = new float[]{0.0f, 0.2f, 1.0f};
        }

        @Override // android.graphics.drawable.ShapeDrawable.ShaderFactory
        public final Shader resize(int i10, int i11) {
            return new ComposeShader(new LinearGradient(0.0f, 0.0f, 0.0f, i11, this.f46672b, this.f46673c, Shader.TileMode.CLAMP), this.f46671a, PorterDuff.Mode.SRC_IN);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C3464a f46674a;

        public g(C3464a c3464a) {
            this.f46674a = c3464a;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C3464a c3464a = this.f46674a;
            if (c3464a instanceof AbstractC3918m) {
                AbstractC3918m abstractC3918m = (AbstractC3918m) c3464a;
                abstractC3918m.D1();
                abstractC3918m.f46816a.f46399T = PlayerMainFragment.this.f46649c;
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class h implements C1483x.a {
        public h() {
        }

        @Override // J4.B.a
        public final void u(J4.B b10, Bundle bundle) {
            String str = PlayerMainFragment.f46629g0;
            if (bundle.containsKey(MediaSessionConstants.EXTRA_REMOTE_PARTY_CONNECTED)) {
                boolean z10 = bundle.getBoolean(MediaSessionConstants.EXTRA_REMOTE_PARTY_CONNECTED);
                PlayerMainFragment.this.v1(bundle.getString(MediaSessionConstants.EXTRA_REMOTE_PARTY_ROUTE_TYPE), Boolean.valueOf(z10));
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class i extends BottomSheetBehavior.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f46681e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final M9.e f46683g;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public View f46677a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f46678b = -1.0f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f46679c = -1.0f;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f46680d = -1.0f;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f46682f = -2.1474836E9f;

        public i() {
            if (PlayerMainFragment.this.getActivity() instanceof PlayerActivity) {
                PlayerActivity playerActivity = (PlayerActivity) PlayerMainFragment.this.getActivity();
                playerActivity.getClass();
                View viewFindViewById = playerActivity.findViewById(R.id.bottom_navigation_root_stacked);
                viewFindViewById = viewFindViewById == null ? playerActivity.findViewById(R.id.bottom_navigation_root_flat) : viewFindViewById;
                M9.e flatBottomNavigationHolder = playerActivity.findViewById(R.id.bottom_navigation_root_flat) != null ? playerActivity.new FlatBottomNavigationHolder(viewFindViewById, (StaticCollapsedBottomSheetBehavior) BottomSheetBehavior.D(viewFindViewById), (PlayerBottomSheetBehavior) playerActivity.f41243Z0) : playerActivity.new StackedBottomNavigationHolder(viewFindViewById, (PlayerBottomSheetBehavior) playerActivity.f41243Z0);
                this.f46683g = flatBottomNavigationHolder;
                flatBottomNavigationHolder.f12331b = flatBottomNavigationHolder.a() ? 0.5f : 1.0f;
                return;
            }
            if (PlayerMainFragment.this.getParentFragment() instanceof MusicContentFragment) {
                MusicContentFragment musicContentFragment = (MusicContentFragment) PlayerMainFragment.this.getParentFragment();
                musicContentFragment.getClass();
                MusicContentFragment.e eVar = musicContentFragment.new e();
                this.f46683g = eVar;
                eVar.f12331b = 1.0f;
            }
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.c
        public final void b(View view, float f10) {
            String resourceName;
            W7.d.a();
            PlayerMainFragment playerMainFragment = PlayerMainFragment.this;
            if (playerMainFragment.getContext() == null || f10 < 0.0f) {
                return;
            }
            float f11 = this.f46682f;
            if (f10 == f11) {
                return;
            }
            float f12 = f10 > f11 ? 0.0f : 0.01f;
            if (f10 <= f12) {
                f10 = Math.max(0.0f, f10);
                String str = PlayerMainFragment.f46629g0;
                SurfaceTexture surfaceTexture = playerMainFragment.f46651d.f71690a0.f71367k0.getVideoDisplay().getSurfaceTexture();
                Surface surface = surfaceTexture != null ? new Surface(surfaceTexture) : null;
                if (surface != null) {
                    playerMainFragment.u1(surface);
                }
            } else if (f10 > f12 && f11 <= f12) {
                String str2 = PlayerMainFragment.f46629g0;
                Surface surfaceK1 = playerMainFragment.k1();
                if (surfaceK1 != null) {
                    playerMainFragment.u1(surfaceK1);
                }
            }
            this.f46682f = f10;
            M9.e eVar = this.f46683g;
            if (eVar != null) {
                if (eVar.f12330a == null) {
                    eVar.f12330a = playerMainFragment.f46649c;
                }
                eVar.b(f10);
            }
            try {
                d(f10);
            } catch (IllegalArgumentException e10) {
                if (this.f46677a.getId() != -1) {
                    AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                    resourceName = AppleMusicApplication.a.a().getResources().getResourceName(this.f46677a.getId());
                } else {
                    resourceName = "View.NO_ID";
                }
                p080dc.c.c(new Exception("Current fragment: " + playerMainFragment.f46645a + "   coverArtContainerId: " + resourceName + "   slideOffset: " + f10, e10));
            }
            p248lh.b bVarB = p248lh.b.b();
            PlayerFragmentSlideEvent playerFragmentSlideEvent = new PlayerFragmentSlideEvent();
            playerFragmentSlideEvent.f43085a = f10;
            bVarB.f(playerFragmentSlideEvent);
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.c
        public final void c(View view, int i10) {
            PlayerMainFragment playerMainFragment = PlayerMainFragment.this;
            PlayerActivity.m mVar = null;
            if (i10 != 2) {
                if (i10 == 3) {
                    b(view, 1.0f);
                    playerMainFragment.f46662y.getClass();
                    playerMainFragment.f46651d.f71687X.c(false);
                    if (playerMainFragment.isResumed()) {
                        PorterDuff.Mode mode = PorterDuff.Mode.ADD;
                        f1.k(playerMainFragment.f46651d.f71694e0);
                    }
                    playerMainFragment.o1();
                    view.sendAccessibilityEvent(8);
                    p248lh.b bVarB = p248lh.b.b();
                    PlayerFragmentExpandedEvent playerFragmentExpandedEvent = new PlayerFragmentExpandedEvent();
                    playerFragmentExpandedEvent.f43084a = playerMainFragment.hashCode();
                    bVarB.f(playerFragmentExpandedEvent);
                } else if (i10 == 4) {
                    b(view, 0.0f);
                    e1 e1Var = playerMainFragment.f46662y;
                    Runnable runnable = e1Var.f46405Z;
                    if (runnable != null) {
                        runnable.run();
                        e1Var.f46405Z = null;
                    }
                    playerMainFragment.f46651d.f71687X.c(true);
                    f1.e(playerMainFragment.f46651d.f71694e0);
                    l lVar = playerMainFragment.f46645a;
                    if (lVar != null) {
                        C5143u0 c5143u0 = C5143u0.f60961a;
                        p202ja.I0 i11 = p202ja.I0.f60480a;
                        O2.e.a<String> key = C5143u0.f60969i;
                        kotlin.jvm.internal.l.g(key, "key");
                        String strName = lVar.name();
                        p202ja.I0.f60480a.getClass();
                        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                        AppleMusicApplication.a.c().e().h(key, strName);
                    }
                    playerMainFragment.o1();
                    view.sendAccessibilityEvent(com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE);
                    p248lh.b bVarB2 = p248lh.b.b();
                    PlayerFragmentCollapsedEvent playerFragmentCollapsedEvent = new PlayerFragmentCollapsedEvent();
                    playerFragmentCollapsedEvent.f43083a = playerMainFragment.hashCode();
                    bVarB2.f(playerFragmentCollapsedEvent);
                } else if (i10 == 5) {
                    b(view, 0.0f);
                    playerMainFragment.o1();
                }
            }
            M9.e eVar = this.f46683g;
            if (eVar != null) {
                eVar.c(i10);
            }
            LinkedList linkedList = playerMainFragment.f46648b0;
            if (!linkedList.isEmpty() && i10 != 2 && i10 != 1) {
                while (!linkedList.isEmpty()) {
                    ((Runnable) linkedList.poll()).run();
                }
            }
            if (playerMainFragment.getActivity() instanceof PlayerActivity) {
                PlayerActivity playerActivity = (PlayerActivity) playerMainFragment.getActivity();
                BottomSheetBehavior<FrameLayout> bottomSheetBehavior = playerActivity.f41243Z0;
                if (bottomSheetBehavior == null) {
                    playerActivity.f41236S0 = PlayerActivity.m.HIDE_PLAYER;
                    return;
                }
                int i12 = bottomSheetBehavior.f54409n0;
                if (i12 == 2) {
                    mVar = playerActivity.f41236S0;
                } else if (i12 == 3) {
                    mVar = PlayerActivity.m.EXPAND_PLAYER;
                } else if (i12 == 4) {
                    mVar = PlayerActivity.m.COLLAPSE_PLAYER;
                } else if (i12 == 5) {
                    mVar = PlayerActivity.m.HIDE_PLAYER;
                }
                playerActivity.f41236S0 = mVar;
                if (playerActivity.f41250g1) {
                    playerActivity.f41252i1.run();
                }
            }
        }

        public final void d(float f10) {
            PlayerMainFragment playerMainFragment = PlayerMainFragment.this;
            if (f10 == 0.0f) {
                playerMainFragment.f46651d.f71695f0.setAlpha(0.0f);
                playerMainFragment.f46651d.f71693d0.setVisibility(4);
            } else {
                if (playerMainFragment.f46651d.f71695f0.getAlpha() == 0.0f) {
                    playerMainFragment.f46651d.f71695f0.setAlpha(1.0f);
                }
                if (playerMainFragment.f46651d.f71693d0.getVisibility() != 0) {
                    playerMainFragment.f46651d.f71693d0.setVisibility(0);
                }
            }
            if (this.f46677a == null) {
                this.f46677a = PlayerMainFragment.f1(playerMainFragment);
            }
            View view = this.f46677a;
            if (view == null || view.getWidth() <= 0 || this.f46677a.getHeight() <= 0) {
                return;
            }
            if (this.f46678b == -1.0f) {
                this.f46681e = true;
                f(this.f46677a);
            } else {
                this.f46681e = false;
            }
            Rect rect = new Rect();
            playerMainFragment.f46651d.f71690a0.f71368l0.getDrawingRect(rect);
            Z4 z10 = playerMainFragment.f46651d;
            z10.f71696g0.offsetDescendantRectToMyCoords(z10.f71690a0.f71368l0, rect);
            int i10 = rect.left;
            int i11 = rect.top;
            int width = playerMainFragment.f46651d.f71690a0.f71368l0.getWidth();
            int height = playerMainFragment.f46651d.f71690a0.f71368l0.getHeight();
            float radius = playerMainFragment.f46651d.f71690a0.f71368l0.getRadius();
            Rect rect2 = new Rect();
            this.f46677a.getDrawingRect(rect2);
            playerMainFragment.f46651d.f71696g0.offsetDescendantRectToMyCoords(this.f46677a, rect2);
            float scaleX = ((1.0f - this.f46677a.getScaleX()) * this.f46677a.getPivotX()) + rect2.left;
            float scaleY = ((1.0f - this.f46677a.getScaleY()) * this.f46677a.getPivotY()) + rect2.top;
            float width2 = this.f46677a.getWidth() * this.f46678b;
            float height2 = this.f46677a.getHeight() * this.f46679c;
            float f11 = i10;
            float f12 = i11;
            float fA = I6.P.a(scaleX, f11, f10, f11) - scaleX;
            float fA2 = I6.P.a(scaleY, f12, f10, f12) - scaleY;
            float f13 = width;
            float fA3 = I6.P.a(width2, f13, f10, f13);
            float f14 = height;
            float fA4 = I6.P.a(height2, f14, f10, f14);
            float width3 = fA3 / this.f46677a.getWidth();
            float height3 = fA4 / this.f46677a.getHeight();
            this.f46677a.setTranslationX(fA);
            this.f46677a.setTranslationY(fA2);
            if (!Float.isInfinite(width3)) {
                this.f46677a.setScaleX(width3);
            }
            if (!Float.isInfinite(height3)) {
                this.f46677a.setScaleY(height3);
            }
            View view2 = this.f46677a;
            if (view2 instanceof CardView) {
                ((CardView) view2).setRadius(I6.P.a(this.f46680d, radius, f10, radius) / width3);
            }
            ComponentCallbacksC2867o componentCallbacksC2867oM1 = playerMainFragment.m1();
            Matrix matrixV1 = (componentCallbacksC2867oM1 == null || !(componentCallbacksC2867oM1 instanceof AbstractC3918m)) ? null : ((AbstractC3918m) componentCallbacksC2867oM1).getF46695g0();
            if (matrixV1 != null && playerMainFragment.f46651d.f71690a0.f71367k0.f46087e && PlayerMainFragment.g1(playerMainFragment) != null) {
                float[] fArr = new float[9];
                matrixV1.getValues(fArr);
                float f15 = fArr[0];
                float f16 = fArr[4];
                float width4 = this.f46677a.getWidth() / this.f46677a.getHeight();
                float width5 = (this.f46677a.getWidth() * width3) / (this.f46677a.getHeight() * height3);
                Matrix matrix = new Matrix();
                if (width4 > width5) {
                    matrix.setScale((width4 / width5) * f15, f16, this.f46677a.getWidth() / 2.0f, this.f46677a.getHeight() / 2.0f);
                } else if (width4 < width5) {
                    matrix.setScale(f15, (width5 / width4) * f16, this.f46677a.getWidth() / 2.0f, this.f46677a.getHeight() / 2.0f);
                } else {
                    matrix.setScale(f15, f16, this.f46677a.getWidth() / 2.0f, this.f46677a.getHeight() / 2.0f);
                }
                PlayerMainFragment.g1(playerMainFragment).setTransform(matrix);
                PlayerMainFragment.g1(playerMainFragment).invalidate();
            }
            if (playerMainFragment.f46645a == l.SONG) {
                int i12 = playerMainFragment.f46658h;
                BottomSheetBehavior<View> bottomSheetBehavior = playerMainFragment.f46649c;
                boolean z11 = bottomSheetBehavior.f54396f;
                float f17 = i12 - (z11 ? -1 : bottomSheetBehavior.f54394e);
                int i13 = playerMainFragment.f46657g;
                float f18 = f17 / (i13 - (z11 ? -1 : bottomSheetBehavior.f54394e));
                float f19 = f10 <= f18 ? f10 / (f18 - 0.0f) : 1.0f;
                float f20 = playerMainFragment.f46655f;
                float fA5 = I6.P.a(0.0f, f11, f19, f11);
                float fA6 = I6.P.a(0.0f, f12, f19, f12) - 0.0f;
                float fA7 = I6.P.a(f20, f13, f19, f13);
                float fA8 = I6.P.a(i13, f14, f19, f14);
                playerMainFragment.f46651d.f71693d0.setTranslationX(fA5 - 0.0f);
                playerMainFragment.f46651d.f71693d0.setTranslationY(fA6);
                ViewGroup.LayoutParams layoutParams = playerMainFragment.f46651d.f71693d0.getLayoutParams();
                layoutParams.width = Math.round(fA7);
                layoutParams.height = Math.round(fA8);
                playerMainFragment.f46651d.f71693d0.setLayoutParams(layoutParams);
                ((j) playerMainFragment.f46651d.f71693d0.getOutlineProvider()).f46685a = 1.0f - f19;
                playerMainFragment.f46651d.f71693d0.invalidateOutline();
            }
            p218k5.e eVarM1 = playerMainFragment.m1();
            if (!this.f46681e || f10 >= 1.0f) {
                float fMax = Math.max(0.0f, ((float) (Math.log(f10) * 0.5d)) + 1.0f);
                if (eVarM1 instanceof p161ha.e) {
                    Iterator<View> it = ((p161ha.e) eVarM1).D0().iterator();
                    while (it.hasNext()) {
                        it.next().setAlpha(fMax);
                    }
                }
                playerMainFragment.f46651d.f71687X.setAlpha(fMax);
                float fExp = (float) Math.exp((-300.0f) * f10);
                playerMainFragment.f46651d.f71690a0.f30564d.setAlpha(fExp);
                p218k5.e parentFragment = playerMainFragment.getParentFragment();
                if (parentFragment instanceof p161ha.e) {
                    Iterator<View> it2 = ((p161ha.e) parentFragment).D0().iterator();
                    while (it2.hasNext()) {
                        it2.next().setAlpha(fExp);
                    }
                }
                if (f10 == 1.0f) {
                    playerMainFragment.f46651d.f71690a0.f71359c0.setVisibility(4);
                    playerMainFragment.f46651d.f71690a0.f30564d.setElevation(0.0f);
                    playerMainFragment.f46651d.f71695f0.setElevation(1.0f);
                } else {
                    if (f10 == 0.0f) {
                        this.f46677a.setVisibility(4);
                        return;
                    }
                    this.f46677a.setVisibility(0);
                    playerMainFragment.f46651d.f71690a0.f71359c0.setVisibility(0);
                    playerMainFragment.f46651d.f71690a0.f30564d.setElevation(1.0f);
                    playerMainFragment.f46651d.f71695f0.setElevation(0.0f);
                }
            }
        }

        public final void e() {
            View view = this.f46677a;
            if (view != null) {
                view.setScaleX(this.f46678b);
                this.f46677a.setScaleY(this.f46679c);
                View view2 = this.f46677a;
                if (view2 instanceof CardView) {
                    ((CardView) view2).setRadius(this.f46680d);
                }
                this.f46677a = null;
                this.f46678b = -1.0f;
                this.f46679c = -1.0f;
                this.f46680d = -1.0f;
            }
        }

        public final void f(View view) {
            this.f46677a = view;
            this.f46678b = view.getScaleX();
            this.f46679c = this.f46677a.getScaleY();
            View view2 = this.f46677a;
            this.f46680d = view2 instanceof CardView ? ((CardView) view2).getRadius() : -1.0f;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public abstract class j extends ViewOutlineProvider {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f46685a;
    }

    /* JADX INFO: compiled from: MusicApp */
    public class k implements z3.F.c {
        public k() {
        }

        @Override // z3.F.c
        public final void onEvents(p509z3.F f10, z3.F.b bVar) {
            e1 e1Var;
            C7054q c7054q = bVar.f86462a;
            boolean zA = c7054q.a(4, 5);
            PlayerMainFragment playerMainFragment = PlayerMainFragment.this;
            if (zA) {
                int iB = f1.b(f10.getPlaybackState(), f10.getPlayWhenReady());
                boolean z10 = playerMainFragment.f46637Q != iB;
                playerMainFragment.f46637Q = iB;
                Y0 y10 = playerMainFragment.f46634H;
                y10.f46307d = iB;
                y10.notifyPropertyChanged(326);
                C1483x mediaBrowser = playerMainFragment.getMediaBrowser();
                if (mediaBrowser != null && (e1Var = playerMainFragment.f46662y) != null) {
                    long currentPosition = mediaBrowser.getCurrentPosition();
                    if (!e1Var.f46403X) {
                        e1Var.f46407b0 = currentPosition;
                        Y0 y11 = e1Var.f46401V;
                        y11.f46305b = ((int) currentPosition) / ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;
                        y11.notifyPropertyChanged(122);
                        y11.notifyPropertyChanged(BR.totalTime);
                        y11.notifyPropertyChanged(BR.elapsedTimeFormatted);
                        y11.notifyPropertyChanged(BR.totalTimeFormatted);
                    }
                }
                e1 e1Var2 = playerMainFragment.f46662y;
                Y0 y12 = playerMainFragment.f46634H;
                e1Var2.f46401V = y12;
                playerMainFragment.f46651d.s0(y12);
                f1.j(f10, playerMainFragment.f46634H);
                C1483x mediaBrowser2 = playerMainFragment.getMediaBrowser();
                if (mediaBrowser2 != null) {
                    Bundle bundleG = mediaBrowser2.g();
                    playerMainFragment.f46634H.k(bundleG.getBoolean(MediaSessionConstants.PLAYBACK_STATE_EXTRA_LIVE_STREAM, false));
                    Y0 y13 = playerMainFragment.f46634H;
                    bundleG.getBoolean(MediaSessionConstants.PLAYBACK_STATE_EXTRA_CAN_SET_RADIO_LIKE_STATE, false);
                    y13.notifyPropertyChanged(BR.likeEnabled);
                    int i10 = bundleG.getInt(MediaSessionConstants.PLAYBACK_STATE_EXTRA_VOCAL_ATTENUATION_STATE, 3);
                    playerMainFragment.f46634H.f46303Z = i10 == 0 || i10 == 1;
                } else {
                    playerMainFragment.f46634H.k(false);
                    playerMainFragment.f46634H.notifyPropertyChanged(BR.likeEnabled);
                    playerMainFragment.f46634H.f46303Z = false;
                }
                if (z10) {
                    int i11 = playerMainFragment.f46649c.f54409n0;
                    if (i11 == 1 || i11 == 2) {
                        playerMainFragment.f46648b0.add(new t0(this));
                    } else {
                        playerMainFragment.f46646a0.e();
                    }
                }
            }
            if (c7054q.f86832a.get(9)) {
                boolean shuffleModeEnabled = f10.getShuffleModeEnabled();
                Y0 y14 = playerMainFragment.f46634H;
                if (shuffleModeEnabled != y14.f46314x) {
                    y14.f46314x = shuffleModeEnabled;
                }
            }
            if (c7054q.f86832a.get(8)) {
                int repeatMode = f10.getRepeatMode();
                Y0 y15 = playerMainFragment.f46634H;
                if (repeatMode != y15.f46293H) {
                    y15.f46293H = repeatMode;
                }
            }
            if (c7054q.a(4, 5, 9, 0, 8)) {
                f1.j(f10, playerMainFragment.f46634H);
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
        @Override // z3.F.c
        public final void onMediaMetadataChanged(p509z3.y yVar) {
            ActionSheetDialogFragment actionSheetDialogFragment;
            PlayerMainFragment playerMainFragment = PlayerMainFragment.this;
            float playerAspectRatio = playerMainFragment.f46640V.getPlayerAspectRatio();
            PlaybackItem playbackItemB = com.apple.android.music.player.P.b(yVar);
            boolean zF = playerAspectRatio > 0.0f ? g1.f(playbackItemB, playerAspectRatio, playerMainFragment.f46636M) : false;
            if (f1.h(playbackItemB, playerMainFragment.f46636M) || zF) {
                BaseContentItem baseContentItemA = com.apple.android.music.player.P.a(yVar);
                C1483x mediaBrowser = playerMainFragment.getMediaBrowser();
                if (mediaBrowser != null && mediaBrowser.getDuration() != com.google.android.exoplayer2.C.TIME_UNSET) {
                    Y0 y10 = playerMainFragment.f46634H;
                    y10.f46306c = (int) (mediaBrowser.getDuration() / 1000);
                    y10.notifyPropertyChanged(122);
                    y10.notifyPropertyChanged(BR.totalTime);
                    y10.notifyPropertyChanged(BR.elapsedTimeFormatted);
                    y10.notifyPropertyChanged(BR.totalTimeFormatted);
                }
                playerMainFragment.f46635L = com.apple.android.music.player.P.a(yVar);
                playerMainFragment.f46636M = (BaseContentItem) f1.d(yVar, playerMainFragment.f46636M, playerMainFragment.f46652d0);
                e1 e1Var = playerMainFragment.f46662y;
                if (e1Var != null) {
                    BaseContentItem baseContentItem = playerMainFragment.f46635L;
                    Bundle bundle = yVar.f87167J;
                    if (bundle != null) {
                        e1Var.f46406a0 = bundle.getInt(MediaSessionConstants.METADATA_KEY_MEDIA_ITEM_TYPE);
                    }
                    e1Var.f41702j = baseContentItem;
                }
                Z4 z10 = playerMainFragment.f46651d;
                if (z10 != 0) {
                    z10.p0(playerMainFragment.f46636M);
                    BaseContentItem baseContentItem2 = playerMainFragment.f46636M;
                    if (baseContentItem2 != null) {
                        int contentType = baseContentItem2.getContentType();
                        playerMainFragment.f46651d.f71690a0.f71367k0.setVideoThumbnailAspectRatio((contentType == 2 || contentType == 3 || contentType == 4 || contentType == 6) ? 1.7777778f : 1.0f);
                    }
                    playerMainFragment.f46651d.o0(baseContentItemA);
                    playerMainFragment.f46651d.f71690a0.f71359c0.setContentDescription(String.format(playerMainFragment.f46651d.f71690a0.f71359c0.getContext().getString(R.string.miniplayer_playing), playerMainFragment.f46636M.getTitle()));
                    playerMainFragment.f46651d.n();
                }
                if (playerMainFragment.getActivity() != null && !playerMainFragment.getActivity().isFinishing() && (actionSheetDialogFragment = (ActionSheetDialogFragment) playerMainFragment.getChildFragmentManager().E("actionsheet")) != null) {
                    ExtensionsKt.w(actionSheetDialogFragment);
                }
            }
            C1483x mediaBrowser2 = playerMainFragment.getMediaBrowser();
            if (mediaBrowser2 != null) {
                playerMainFragment.f46634H.k(mediaBrowser2.g().getBoolean(MediaSessionConstants.PLAYBACK_STATE_EXTRA_LIVE_STREAM, false));
                f1.j(mediaBrowser2, playerMainFragment.f46634H);
            }
        }

        @Override // z3.F.c
        public final void onVideoSizeChanged(p509z3.W w) {
            NowPlayingContentView nowPlayingContentView;
            int i10;
            int i11 = w.f86692a;
            PlayerMainFragment playerMainFragment = PlayerMainFragment.this;
            Z4 z10 = playerMainFragment.f46651d;
            if (z10 == null || (nowPlayingContentView = z10.f71690a0.f71367k0) == null) {
                return;
            }
            if (i11 == 0 || (i10 = w.f86693b) == 0) {
                nowPlayingContentView.setVideoAspectRatio(1.0f);
                playerMainFragment.f46651d.f71690a0.f71367k0.setVideoEnabled(false);
                return;
            }
            float f10 = (i11 * w.f86694c) / i10;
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
            playerMainFragment.f46651d.f71690a0.f71367k0.getVideoDisplay().setTransform(matrix);
            playerMainFragment.f46651d.f71690a0.f71367k0.setVideoAspectRatio(f11);
            playerMainFragment.f46651d.f71690a0.f71367k0.setVideoEnabled(true);
            LyricsBackgroundLayerView lyricsBackgroundLayerView = playerMainFragment.f46651d.f71687X;
            Bitmap bitmap = lyricsBackgroundLayerView.f46057b;
            Bitmap bitmap2 = LyricsBackgroundLayerView.f46046d0;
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
    /* JADX INFO: compiled from: MusicApp */
    public static final class l {
        private static final /* synthetic */ l[] $VALUES;
        public static final l LYRICS;
        public static final l QUEUE;
        public static final l SONG;
        private final Class<? extends AbstractC3918m> mClz;
        private final String mTag;
        private final EnumMap<m, Integer> mWidgetToResMap;

        static {
            String str = PlayerMainFragment.f46629g0;
            m mVar = m.COVER_ART_CONTAINER;
            Pair pair = new Pair(mVar, Integer.valueOf(R.string.player_cover_art_container_transition_name));
            m mVar2 = m.COVER_ART_IMAGE;
            Pair pair2 = new Pair(mVar2, Integer.valueOf(R.string.player_cover_art_image_transition_name));
            m mVar3 = m.VIDEO_SURFACE;
            l lVar = new l("SONG", 0, PlayerSongViewFragment.class, str, pair, pair2, new Pair(mVar3, Integer.valueOf(R.string.player_video_surface_transition_name)));
            SONG = lVar;
            l lVar2 = new l("LYRICS", 1, PlayerLyricsViewFragment.class, PlayerMainFragment.f46630h0, new Pair(mVar, Integer.valueOf(R.string.lyrics_cover_art_container_transition_name)), new Pair(mVar2, Integer.valueOf(R.string.lyrics_cover_art_image_transition_name)), new Pair(mVar3, Integer.valueOf(R.string.lyrics_video_surface_transition_name)));
            LYRICS = lVar2;
            l lVar3 = new l("QUEUE", 2, NewPlayerQueueViewFragment.class, PlayerMainFragment.f46631i0, new Pair(mVar, Integer.valueOf(R.string.queue_cover_art_container_transition_name)), new Pair(mVar2, Integer.valueOf(R.string.queue_cover_art_image_transition_name)), new Pair(mVar3, Integer.valueOf(R.string.queue_video_surface_transition_name)));
            QUEUE = lVar3;
            $VALUES = new l[]{lVar, lVar2, lVar3};
        }

        public l(String str, int i10, Class cls, String str2, Pair... pairArr) {
            super(str, i10);
            this.mWidgetToResMap = new EnumMap<>(m.class);
            this.mClz = cls;
            this.mTag = str2;
            for (Pair pair : pairArr) {
                this.mWidgetToResMap.put((m) pair.first, (Integer) pair.second);
            }
        }

        public static l valueOf(String str) {
            return (l) Enum.valueOf(l.class, str);
        }

        public static l[] values() {
            return (l[]) $VALUES.clone();
        }

        public final C3464a a() {
            try {
                return (C3464a) this.mClz.getMethod("newInstance", Bundle.class).invoke(null, new Bundle());
            } catch (IllegalAccessException e10) {
                String str = PlayerMainFragment.f46629g0;
                this.mClz.getSimpleName();
                throw new RuntimeException(e10);
            } catch (NoSuchMethodException e11) {
                String str2 = PlayerMainFragment.f46629g0;
                this.mClz.getSimpleName();
                throw new RuntimeException(e11);
            } catch (InvocationTargetException e12) {
                String str3 = PlayerMainFragment.f46629g0;
                this.mClz.getSimpleName();
                e12.getMessage();
                throw new RuntimeException(e12);
            }
        }

        public final String e() {
            return this.mTag;
        }

        public final String g(m mVar) {
            if (!this.mWidgetToResMap.containsKey(mVar)) {
                return null;
            }
            Integer num = this.mWidgetToResMap.get(mVar);
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            return AppleMusicApplication.a.a().getString(num.intValue());
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class m {
        private static final /* synthetic */ m[] $VALUES;
        public static final m COVER_ART_CONTAINER;
        public static final m COVER_ART_IMAGE;
        public static final m VIDEO_SURFACE;

        static {
            m mVar = new m("COVER_ART_CONTAINER", 0);
            COVER_ART_CONTAINER = mVar;
            m mVar2 = new m("COVER_ART_IMAGE", 1);
            COVER_ART_IMAGE = mVar2;
            m mVar3 = new m("VIDEO_SURFACE", 2);
            VIDEO_SURFACE = mVar3;
            $VALUES = new m[]{mVar, mVar2, mVar3};
        }

        public m() {
            throw null;
        }

        public static m valueOf(String str) {
            return (m) Enum.valueOf(m.class, str);
        }

        public static m[] values() {
            return (m[]) $VALUES.clone();
        }
    }

    public static View f1(PlayerMainFragment playerMainFragment) {
        p218k5.e eVarM1 = playerMainFragment.m1();
        if (eVarM1 == null || !(eVarM1 instanceof p161ha.e)) {
            return null;
        }
        for (Map.Entry<View, String> entry : ((p161ha.e) eVarM1).O(playerMainFragment.f46645a).entrySet()) {
            if (entry.getValue().equals(playerMainFragment.f46645a.g(m.COVER_ART_CONTAINER))) {
                return entry.getKey();
            }
        }
        return null;
    }

    public static TextureView g1(PlayerMainFragment playerMainFragment) {
        ComponentCallbacksC2867o componentCallbacksC2867oM1 = playerMainFragment.m1();
        if (componentCallbacksC2867oM1 == null || !(componentCallbacksC2867oM1 instanceof AbstractC3918m)) {
            return null;
        }
        return ((AbstractC3918m) componentCallbacksC2867oM1).u1();
    }

    /* JADX WARN: Type inference failed for: r6v7, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
    public static void h1(PlayerMainFragment playerMainFragment, boolean z10, p433v5.p pVar) {
        float y10;
        float f10;
        int i10;
        int i11;
        float f11;
        float x10 = playerMainFragment.f46651d.f71693d0.getX();
        float y11 = playerMainFragment.f46651d.f71693d0.getY();
        int width = playerMainFragment.f46651d.f71693d0.getWidth();
        int height = playerMainFragment.f46651d.f71693d0.getHeight();
        float alpha = playerMainFragment.f46651d.f71693d0.getAlpha();
        if (z10) {
            i10 = playerMainFragment.f46655f;
            i11 = playerMainFragment.f46657g;
            f10 = (g1.d(playerMainFragment.f46636M, playerMainFragment.f46640V.getPlayerAspectRatio(), EditorialVideo.Flavor.DETAIL_TALL) == null || !playerMainFragment.canLoadContent()) ? 0.0f : 1.0f;
            y10 = 0.0f;
            f11 = 0.0f;
        } else {
            float x11 = playerMainFragment.f46651d.f71688Y.getX();
            y10 = playerMainFragment.f46651d.f71689Z.getY();
            int dimensionPixelSize = playerMainFragment.f46651d.f30564d.getResources().getDimensionPixelSize(R.dimen.player_thumbnail_height);
            if (playerMainFragment.f46651d.f30564d.getResources().getBoolean(R.bool.isrtl)) {
                x11 -= dimensionPixelSize;
            }
            f10 = 0.0f;
            i10 = dimensionPixelSize;
            i11 = i10;
            f11 = x11;
        }
        if (pVar != null) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(pVar.f77346c);
            valueAnimatorOfFloat.setInterpolator(pVar.f77347d);
            valueAnimatorOfFloat.addUpdateListener(new C3921n0(playerMainFragment, z10, x10, f11, y11, y10, width, i10, height, i11, alpha, f10));
            pVar.a(new o0(playerMainFragment, valueAnimatorOfFloat, z10, x10, y11, width, height, alpha));
            return;
        }
        float f12 = y10;
        ((j) playerMainFragment.f46651d.f71693d0.getOutlineProvider()).f46685a = z10 ? 0.0f : 1.0f;
        playerMainFragment.f46651d.f71693d0.invalidateOutline();
        playerMainFragment.f46651d.f71693d0.setX(f11);
        playerMainFragment.f46651d.f71693d0.setY(f12);
        ViewGroup.LayoutParams layoutParams = playerMainFragment.f46651d.f71693d0.getLayoutParams();
        layoutParams.width = i10;
        layoutParams.height = i11;
        playerMainFragment.f46651d.f71693d0.setLayoutParams(layoutParams);
        playerMainFragment.f46651d.f71693d0.setAlpha(f10);
    }

    public final void i1() {
        BagConfig bagConfigB = C1151a.b();
        if (this.f46645a == null && bagConfigB == null) {
            p144gc.d dVarD = p144gc.d.d();
            Context context = getContext();
            dVarD.getClass();
            if (p144gc.d.f(context)) {
                D1.v.e().d().awaitBagConfigWithTimeout(E.a.g(getViewLifecycleOwner()), new R4.j(this, 5), new C2237m0(this, 1));
                return;
            }
        }
        j1(bagConfigB);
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
    public final void j1(BagConfig bagConfig) {
        char c10 = 1;
        char c11 = 1;
        if (this.f46645a == null) {
            if (bagConfig == null || !bagConfig.isDefaultLyricsOn()) {
                this.f46645a = l.SONG;
            } else {
                this.f46645a = l.LYRICS;
            }
        }
        l lVar = this.f46645a;
        l lVar2 = l.LYRICS;
        p1(lVar == lVar2);
        this.f46642X.setValue(this.f46645a);
        androidx.fragment.app.G childFragmentManager = getChildFragmentManager();
        childFragmentManager.getClass();
        C2853a c2853a = new C2853a(childFragmentManager);
        C3464a c3464aA = this.f46645a.a();
        c2853a.e(R.id.player_fragments_host, c3464aA, this.f46645a.e());
        c2853a.f(new g(c3464aA));
        if (!getChildFragmentManager().Q()) {
            c2853a.h(false);
        }
        this.f46647b = false;
        p248lh.b.b().j(0, this, false);
        this.f46651d.f30564d.post(new r0(this));
        this.f46651d.f71690a0.f71367k0.getVideoDisplay().setSurfaceTextureListener(new s0(this));
        this.f46651d.f71690a0.f71367k0.getArtworkView().setOnResourceAction(new C3911i0(this));
        this.f46640V.getCoverArtLiveResult().observe(getViewLifecycleOwner(), new androidx.lifecycle.K<PlayerCoverArtViewModel.b>() { // from class: com.apple.android.music.player.fragment.PlayerMainFragment.11
            @Override // androidx.lifecycle.K
            public void onChanged(PlayerCoverArtViewModel.b bVar) {
                if (bVar != null) {
                    if (bVar.f47115a == PlayerCoverArtViewModel.c.ALL_BLACK_BACKGROUND_REQUESTED) {
                        LyricsBackgroundLayerView lyricsBackgroundLayerView = PlayerMainFragment.this.f46651d.f71687X;
                        Bitmap bitmap = lyricsBackgroundLayerView.f46057b;
                        Bitmap bitmap2 = LyricsBackgroundLayerView.f46046d0;
                        if (bitmap == bitmap2) {
                            return;
                        }
                        lyricsBackgroundLayerView.setArtwork(bitmap2);
                        return;
                    }
                    Bitmap bitmap3 = bVar.f47116b;
                    if (bitmap3 != null && !bitmap3.isRecycled()) {
                        String str = PlayerMainFragment.f46629g0;
                        PlayerMainFragment.this.f46651d.f71687X.setArtwork(bitmap3);
                    } else if (bitmap3.isRecycled()) {
                        String str2 = PlayerMainFragment.f46629g0;
                    }
                }
            }
        });
        this.f46640V.getPlayerBackgroundEnabledResult().observe(getViewLifecycleOwner(), new androidx.lifecycle.K<Boolean>() { // from class: com.apple.android.music.player.fragment.PlayerMainFragment.12
            @Override // androidx.lifecycle.K
            public void onChanged(Boolean bool) {
                PlayerMainFragment.this.f46651d.f71687X.setSkipInvalidate(!bool.booleanValue());
            }
        });
        this.f46656f0 = new ViewTreeObserverOnWindowFocusChangeListenerC3913j0(this);
        this.f46651d.f30564d.getViewTreeObserver().addOnWindowFocusChangeListener(this.f46656f0);
        p468x2.N.a(this.f46651d.f30564d, new Vi.J(this, c11 == true ? 1 : 0));
        View currentView = this.f46651d.f71693d0.getCurrentView();
        DataBinderMapperImpl dataBinderMapperImpl = androidx.databinding.g.f30584a;
        p468x2.N.a(((Xf) ViewDataBinding.o(currentView)).f71592b0, new Vi.K(this, c10 == true ? 1 : 0));
        p248lh.b.b().j(0, this.f46650c0, false);
        this.f46651d.f71687X.setReducedEffects(this.f46645a != lVar2);
    }

    public final Surface k1() {
        ComponentCallbacksC2867o componentCallbacksC2867oM1 = m1();
        Surface surface = null;
        if (componentCallbacksC2867oM1 instanceof AbstractC3918m) {
            AbstractC3918m abstractC3918m = (AbstractC3918m) componentCallbacksC2867oM1;
            TextureView textureViewU1 = abstractC3918m.u1();
            SurfaceTexture surfaceTexture = textureViewU1 != null ? textureViewU1.getSurfaceTexture() : null;
            if (surfaceTexture != null) {
                surface = new Surface(surfaceTexture);
                if (!abstractC3918m.f46808L) {
                    abstractC3918m.D1();
                }
            }
        }
        return surface;
    }

    public final N8.q l1() {
        if (!(getActivity() instanceof TopNavigationActivity)) {
            return null;
        }
        BaseActivityFragment baseActivityFragmentY0 = ((TopNavigationActivity) getActivity()).Y0();
        return baseActivityFragmentY0 != null ? baseActivityFragmentY0 : new N8.b();
    }

    public final ComponentCallbacksC2867o m1() {
        if (isAdded()) {
            return getChildFragmentManager().E(this.f46645a.e());
        }
        return null;
    }

    public final boolean n1() {
        BottomSheetBehavior<View> bottomSheetBehavior = this.f46649c;
        return (bottomSheetBehavior != null ? bottomSheetBehavior.f54409n0 : -1) == 3;
    }

    public final void o1() {
        if (this.f46645a != l.LYRICS) {
            C1483x mediaBrowser = getMediaBrowser();
            boolean z10 = false;
            if (!n1() || mediaBrowser == null) {
                com.apple.android.music.player.L0.R(getActivity(), false);
                return;
            }
            p509z3.W wO = mediaBrowser.O();
            ActivityC2871t activity = getActivity();
            if (wO.f86692a != 0 && wO.f86693b != 0 && mediaBrowser.getPlaybackState() != 1) {
                z10 = true;
            }
            com.apple.android.music.player.L0.R(activity, z10);
        }
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityC2871t owner = requireActivity();
        kotlin.jvm.internal.l.g(owner, "owner");
        androidx.lifecycle.f0 viewModelStore = owner.getViewModelStore();
        androidx.lifecycle.e0.c defaultViewModelProviderFactory = owner.getDefaultViewModelProviderFactory();
        p413u3.d dVarC = C0993k.c(defaultViewModelProviderFactory, "factory", viewModelStore, defaultViewModelProviderFactory, owner.getDefaultViewModelCreationExtras());
        p445vi.d dVarK = p287ni.a.k(PlayerCoverArtViewModel.class);
        String strH = dVarK.h();
        if (strH == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.f46640V = (PlayerCoverArtViewModel) dVarC.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH), dVarK);
        ActivityC2871t owner2 = requireActivity();
        kotlin.jvm.internal.l.g(owner2, "owner");
        androidx.lifecycle.f0 viewModelStore2 = owner2.getViewModelStore();
        androidx.lifecycle.e0.c defaultViewModelProviderFactory2 = owner2.getDefaultViewModelProviderFactory();
        p413u3.d dVarC2 = C0993k.c(defaultViewModelProviderFactory2, "factory", viewModelStore2, defaultViewModelProviderFactory2, owner2.getDefaultViewModelCreationExtras());
        p445vi.d dVarK2 = p287ni.a.k(MainActivityViewModel.class);
        String strH2 = dVarK2.h();
        if (strH2 == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.f46641W = (MainActivityViewModel) dVarC2.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH2), dVarK2);
        this.f46643Y = new Handler();
        this.f46644Z = new d();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f46646a0 = new i();
        this.f46634H = new Y0();
        this.f46662y = new e1(getContext(), this.f46634H);
        Enum enumValueOf = null;
        this.f46661x = new com.apple.android.music.player.E0(null, this.f46662y);
        this.f46649c = BottomSheetBehavior.D(viewGroup);
        Z4 z10 = (Z4) androidx.databinding.g.d(layoutInflater, R.layout.fragment_player_main, viewGroup, false, this.f46661x);
        this.f46651d = z10;
        this.f46662y.f46399T = this.f46649c;
        z10.f71693d0.setClipToOutline(true);
        this.f46651d.f71693d0.setOutlineProvider(new e());
        f fVar = new f(this);
        Z4 z11 = this.f46651d;
        View[] viewArr = {z11.f71691b0.f71590Z, z11.f71692c0.f71590Z};
        for (int i10 = 0; i10 < 2; i10++) {
            View view = viewArr[i10];
            PaintDrawable paintDrawable = new PaintDrawable();
            Paint paint = paintDrawable.getPaint();
            paint.setAntiAlias(true);
            paint.setDither(true);
            paintDrawable.setShape(new RectShape());
            paintDrawable.setShaderFactory(fVar);
            view.setBackground(paintDrawable);
        }
        this.f46643Y.postDelayed(this.f46644Z, 42L);
        this.f46651d.s0(this.f46634H);
        this.f46651d.q0(this.f46662y);
        this.f46651d.f71687X.setViewLifecycleOwner(getViewLifecycleOwner());
        Resources resources = getResources();
        if (resources.getBoolean(R.bool.draws_under_system_bars)) {
            this.f46651d.g0(getViewLifecycleOwner());
            if (getActivity() instanceof PlayerActivity) {
                PlayerActivity playerActivity = (PlayerActivity) getActivity();
                if (resources.getBoolean(R.bool.player_slides_behind_status_bar)) {
                    this.f46651d.t0(playerActivity.f41240W0);
                }
                this.f46651d.r0(playerActivity.f41241X0);
            } else if (getActivity() instanceof MainActivity) {
                ActivityC2871t owner = requireActivity();
                kotlin.jvm.internal.l.g(owner, "owner");
                androidx.lifecycle.f0 viewModelStore = owner.getViewModelStore();
                androidx.lifecycle.e0.c defaultViewModelProviderFactory = owner.getDefaultViewModelProviderFactory();
                p413u3.d dVarC = C0993k.c(defaultViewModelProviderFactory, "factory", viewModelStore, defaultViewModelProviderFactory, owner.getDefaultViewModelCreationExtras());
                p445vi.d dVarK = p287ni.a.k(MainActivityViewModel.class);
                String strH = dVarK.h();
                if (strH == null) {
                    throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                }
                MainActivityViewModel mainActivityViewModel = (MainActivityViewModel) dVarC.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH), dVarK);
                this.f46651d.t0(mainActivityViewModel.getLiveStatusBarHeight());
                this.f46651d.r0(mainActivityViewModel.getLiveNavBarHeight());
            }
        }
        C5143u0 c5143u0 = C5143u0.f60961a;
        p202ja.I0 i11 = p202ja.I0.f60480a;
        O2.e.a<String> key = C5143u0.f60969i;
        kotlin.jvm.internal.l.g(key, "key");
        String strB = p202ja.I0.b(key);
        if (strB != null && strB.length() != 0) {
            try {
                enumValueOf = Enum.valueOf(l.class, strB);
            } catch (IllegalArgumentException unused) {
            }
        }
        this.f46645a = (l) enumValueOf;
        i1();
        if (bundle != null) {
            String str = f46632j0;
            if (bundle.containsKey(str)) {
                this.f46651d.f71690a0.f71359c0.setVisibility(bundle.getInt(str));
            }
        }
        Drawable background = this.f46651d.f71690a0.f71359c0.getBackground();
        if (background instanceof LayerDrawable) {
            this.f46653e = (LayerDrawable) background.mutate();
        }
        if (this.f46653e != null) {
            this.f46641W.getFloatingElementColorScheme().observe(getViewLifecycleOwner(), new androidx.lifecycle.K<Ba.l0>() { // from class: com.apple.android.music.player.fragment.PlayerMainFragment.6
                @Override // androidx.lifecycle.K
                public void onChanged(Ba.l0 l0Var) {
                    Integer numValueOf;
                    Integer numValueOf2;
                    ColorStateList colorStateListB;
                    Ba.j0.c(PlayerMainFragment.this.f46653e, l0Var);
                    Context context = PlayerMainFragment.this.f46651d.f30564d.getContext();
                    if (Ba.l0.f1160c.equals(l0Var)) {
                        numValueOf = null;
                        colorStateListB = null;
                        numValueOf2 = null;
                    } else {
                        p308oi.a<Integer> aVar = l0Var.f1162b;
                        if (l0Var.f1161a) {
                            numValueOf = Integer.valueOf(context.getColor(R.color.label_color_dark));
                            numValueOf2 = Integer.valueOf(com.apple.android.music.utils.F.a(aVar.invoke().intValue(), context.getColor(R.color.secondary_label_color_dark), true));
                            colorStateListB = p235l2.a.b(context, R.color.player_button_selector_dark);
                        } else {
                            numValueOf = Integer.valueOf(context.getColor(R.color.label_color_light));
                            numValueOf2 = Integer.valueOf(com.apple.android.music.utils.F.a(aVar.invoke().intValue(), context.getColor(R.color.secondary_label_color_light), false));
                            colorStateListB = p235l2.a.b(context, R.color.player_button_selector_light);
                        }
                    }
                    PlayerMainFragment.this.f46651d.f71690a0.r0(numValueOf);
                    PlayerMainFragment.this.f46651d.f71690a0.v0(numValueOf2);
                    PlayerMainFragment.this.f46651d.f71690a0.w0(colorStateListB);
                }
            });
        }
        return this.f46651d.f30564d;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroy() {
        super.onDestroy();
        this.f46643Y = null;
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
        Z9.a aVarB;
        Z4 z10;
        super.onDestroyView();
        this.f46636M = null;
        BottomSheetBehavior<View> bottomSheetBehavior = this.f46649c;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.I(this.f46646a0);
        }
        if (this.f46656f0 != null && (z10 = this.f46651d) != null) {
            z10.f30564d.getViewTreeObserver().removeOnWindowFocusChangeListener(this.f46656f0);
            this.f46656f0 = null;
        }
        this.f46643Y.removeCallbacksAndMessages(null);
        g1.b(this.f46651d.f71691b0.f71592b0);
        g1.b(this.f46651d.f71692c0.f71592b0);
        this.f46640V.resetPlayerSize();
        p248lh.b.b().l(this);
        p248lh.b.b().l(this.f46650c0);
        this.f46647b = false;
        if (this.f46654e0 == null || (aVarB = com.apple.android.music.player.X.a().b()) == null) {
            return;
        }
        aVarB.f(this.f46654e0);
        this.f46654e0 = null;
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
        ?? r10 = this.f46636M;
        if (r10 != 0) {
            this.f46651d.p0(r10);
            this.f46651d.o0(this.f46635L);
            this.f46651d.n();
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onPause() {
        super.onPause();
        com.apple.android.music.player.L0.R(getActivity(), false);
        if (this.l) {
            this.l = false;
            BottomSheetBehavior<View> bottomSheetBehavior = this.f46649c;
            if ((bottomSheetBehavior != null ? bottomSheetBehavior.f54409n0 : -1) == 4) {
                u1(null);
            }
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onResume() {
        SurfaceTexture surfaceTexture;
        Object obj = this.f46651d;
        if (obj == null) {
            obj = "null";
        }
        Objects.toString(obj);
        super.onResume();
        while (true) {
            LinkedList linkedList = f46633k0;
            if (linkedList.isEmpty()) {
                break;
            } else {
                ((SurfaceTexture) linkedList.remove()).release();
            }
        }
        if (!this.l && (surfaceTexture = this.f46651d.f71690a0.f71367k0.getVideoDisplay().getSurfaceTexture()) != null) {
            this.l = true;
            BottomSheetBehavior<View> bottomSheetBehavior = this.f46649c;
            if ((bottomSheetBehavior != null ? bottomSheetBehavior.f54409n0 : -1) == 4) {
                u1(new Surface(surfaceTexture));
            }
        }
        if (this.f46651d != null) {
            t1();
        }
        v1(com.apple.android.music.player.X.a().b().c(), Boolean.valueOf(com.apple.android.music.player.X.a().b().k()));
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        Z4 z10 = this.f46651d;
        if (z10 != null) {
            bundle.putInt(f46632j0, z10.f71690a0.f71359c0.getVisibility());
        }
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
        super.onStart();
        C3890e.E(this.f46638T);
        C3890e.F(this.f46639U);
        r1();
        if (this.f46647b) {
            i1();
        }
        if (n1()) {
            PorterDuff.Mode mode = PorterDuff.Mode.ADD;
            f1.k(this.f46651d.f71694e0);
        }
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStop() {
        super.onStop();
        C3890e.G(this.f46638T);
        C3890e.H(this.f46639U);
        l lVar = this.f46645a;
        if (lVar != null) {
            C5143u0 c5143u0 = C5143u0.f60961a;
            p202ja.I0 i10 = p202ja.I0.f60480a;
            O2.e.a<String> key = C5143u0.f60969i;
            kotlin.jvm.internal.l.g(key, "key");
            String strName = lVar.name();
            p202ja.I0.f60480a.getClass();
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            AppleMusicApplication.a.c().e().h(key, strName);
        }
        f1.e(this.f46651d.f71694e0);
    }

    public final void p1(boolean z10) {
        C1483x mediaBrowser = getMediaBrowser();
        if (mediaBrowser != null) {
            Bundle bundle = new Bundle();
            bundle.putBoolean(MediaSessionConstants.COMMAND_ARGUMENT_LYRICS_DISPLAYED, z10);
            mediaBrowser.q0(new r4(MediaSessionConstants.COMMAND_LYRICS_DISPLAYED, Bundle.EMPTY), bundle);
        }
    }

    public final void q1(ComponentCallbacksC2867o componentCallbacksC2867o, ArrayList arrayList) {
        p161ha.f fVar = new p161ha.f();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            p433v5.e eVar = fVar.f59118k0;
            ArrayList<String> arrayList2 = eVar.f77350g;
            if (str != null) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>();
                }
                if (!arrayList2.contains(str)) {
                    arrayList2.add(str);
                }
            }
            eVar.f77350g = arrayList2;
        }
        fVar.K(new p0(this));
        componentCallbacksC2867o.setSharedElementEnterTransition(fVar);
        p433v5.f fVar2 = new p433v5.f();
        fVar2.f77346c = 500L;
        fVar2.f77347d = com.apple.android.music.utils.G.f51111h;
        fVar2.a(new q0(this));
        componentCallbacksC2867o.setEnterTransition(fVar2);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x009f  */
    public final void r1() {
        int i10;
        Surface surfaceK1;
        C1483x mediaBrowser = getMediaBrowser();
        if (mediaBrowser == null || (i10 = this.f46649c.f54409n0) == 1 || i10 == 2) {
            return;
        }
        for (l lVar : l.values()) {
            ComponentCallbacksC2867o componentCallbacksC2867oE = getChildFragmentManager().E(lVar.e());
            if (componentCallbacksC2867oE instanceof AbstractC3918m) {
                AbstractC3918m abstractC3918m = (AbstractC3918m) componentCallbacksC2867oE;
                abstractC3918m.f46816a.f46399T = this.f46649c;
                abstractC3918m.D1();
            }
        }
        p1(this.f46645a == l.LYRICS);
        k kVar = this.f46638T;
        C3890e.G(kVar);
        C3890e.E(kVar);
        h hVar = this.f46639U;
        C3890e.H(hVar);
        C3890e.F(hVar);
        kVar.onMediaMetadataChanged(mediaBrowser.i0());
        kVar.onEvents(mediaBrowser, f1.c(4, 0, 8, 9));
        kVar.onVideoSizeChanged(mediaBrowser.O());
        o1();
        if (n1()) {
            surfaceK1 = k1();
        } else {
            BottomSheetBehavior<View> bottomSheetBehavior = this.f46649c;
            if ((bottomSheetBehavior != null ? bottomSheetBehavior.f54409n0 : -1) == 1) {
                surfaceK1 = k1();
            } else {
                SurfaceTexture surfaceTexture = this.f46651d.f71690a0.f71367k0.getVideoDisplay().getSurfaceTexture();
                surfaceK1 = surfaceTexture != null ? new Surface(surfaceTexture) : null;
            }
        }
        if (surfaceK1 != null && surfaceK1.isValid() && isResumed()) {
            u1(surfaceK1);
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
    public final void s1(l lVar, Bundle bundle) {
        Handler handler;
        ComponentCallbacksC2867o componentCallbacksC2867o;
        androidx.fragment.app.G g10;
        ComponentCallbacksC2867o componentCallbacksC2867o2;
        boolean z10;
        C2853a c2853a;
        androidx.fragment.app.G g11;
        Object obj;
        C3464a c3464aA;
        boolean z11;
        boolean z12;
        Bundle arguments;
        boolean z13;
        if (this.f46659j || this.f46660k) {
            if (bundle != null) {
                String str = com.apple.android.music.utils.G.f51114k;
                if (bundle.containsKey(str) && R.string.no_lyrics_message == bundle.getInt(str) && (handler = this.f46643Y) != null) {
                    handler.postDelayed(new RunnableC3915k0(this, lVar, bundle), 500L);
                    return;
                }
                return;
            }
            return;
        }
        this.f46660k = true;
        this.f46659j = true;
        this.f46646a0.e();
        androidx.fragment.app.G childFragmentManager = getChildFragmentManager();
        ComponentCallbacksC2867o componentCallbacksC2867oE = childFragmentManager.E(this.f46645a.e());
        l lVar2 = this.f46645a;
        ArrayList arrayList = new ArrayList();
        l lVar3 = this.f46645a;
        m mVar = m.COVER_ART_IMAGE;
        arrayList.add(lVar3.g(mVar));
        l lVar4 = this.f46645a;
        m mVar2 = m.VIDEO_SURFACE;
        arrayList.add(lVar4.g(mVar2));
        l lVar5 = this.f46645a;
        if (lVar5 == lVar) {
            Objects.toString(lVar5);
            this.f46645a = l.SONG;
            if (lVar == l.LYRICS) {
                p1(false);
            }
        } else {
            Objects.toString(lVar);
            this.f46645a = lVar;
            l lVar6 = l.LYRICS;
            if (lVar2 == lVar6 || lVar == lVar6) {
                p1(lVar == lVar6);
            }
        }
        this.f46642X.setValue(this.f46645a);
        ComponentCallbacksC2867o componentCallbacksC2867oE2 = childFragmentManager.E(this.f46645a.e());
        if (bundle == null || (!(bundle.getBoolean(com.apple.android.music.utils.G.f51115m, false) || bundle.getBoolean(com.apple.android.music.utils.G.f51116n, false)) || l1() == null || this.f46636M == null)) {
            componentCallbacksC2867o = componentCallbacksC2867oE2;
            g10 = childFragmentManager;
            componentCallbacksC2867o2 = componentCallbacksC2867oE;
        } else {
            l lVar7 = this.f46645a;
            l lVar8 = l.LYRICS;
            componentCallbacksC2867o = componentCallbacksC2867oE2;
            if (lVar7 == lVar8) {
                if (componentCallbacksC2867o != null) {
                    SongInfo.SongInfoPtr songInfoPtr = ((PlayerLyricsViewFragment) componentCallbacksC2867o).f46560f1;
                    SongInfo.SongInfoNative songInfoNative = songInfoPtr != null ? songInfoPtr.get() : null;
                    if (songInfoNative != null && Long.toString(songInfoNative.getAdamId()).equals(this.f46636M.getId())) {
                        boolean zL = f1.l(this.f46634H, songInfoNative, this.f46635L);
                        int iB = C5120i0.b();
                        componentCallbacksC2867o2 = componentCallbacksC2867oE;
                        g10 = childFragmentManager;
                        N8.e eVar = new N8.e(zL ? "LyricsStatic" : (songInfoNative.getAvailableTiming() == Dk.a.Word && (iB == 2 || (iB == 1 && C5143u0.g()))) ? "LyricsSyllable" : "LyricsTimeSync", songInfoNative.getLanguage(), Boolean.valueOf(zL), l1());
                        HashMap map = new HashMap();
                        String str2 = eVar.f13258d;
                        str2.getClass();
                        map.put("lyricsType", str2.equals("LyricsStatic") ? "static" : !str2.equals("LyricsSyllable") ? "timeSync" : "syllable");
                        map.put("kind", Relationship.SONG_RELATIONSHIP_KEY);
                        String str3 = componentCallbacksC2867o2 != null ? ((AbstractC3918m) componentCallbacksC2867o2).q1().f13258d : null;
                        ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.button;
                        ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.NAVIGATE;
                        boolean z14 = this.f46634H.f46303Z;
                        com.apple.android.music.metrics.c.g(eVar, clickTargetType, clickActionType, "showLyrics", null, null, map, null, com.apple.android.music.metrics.b.ACTION_CONTEXT_BUTTON, N8.e.a("NowPlaying", str3));
                    }
                    arrayList.add(this.f46645a.g(mVar));
                    arrayList.add(this.f46645a.g(mVar2));
                    g11 = g10;
                    c2853a = new C2853a(g11);
                    c2853a.f30993p = true;
                    if (componentCallbacksC2867o2 == null && n1()) {
                        ComponentCallbacksC2867o componentCallbacksC2867o3 = componentCallbacksC2867o2;
                        if (componentCallbacksC2867o3 instanceof p161ha.e) {
                            for (Map.Entry<View, String> entry : ((p161ha.e) componentCallbacksC2867o3).O(this.f46645a).entrySet()) {
                                View key = entry.getKey();
                                String value = entry.getValue();
                                if (androidx.fragment.app.T.f31004a != null || androidx.fragment.app.T.f31005b != null) {
                                    WeakHashMap<View, p468x2.Q> weakHashMap = p468x2.E.f82782a;
                                    String strE = x2.E.d.e(key);
                                    if (strE == null) {
                                        throw new IllegalArgumentException("Unique transitionNames are required for all sharedElements");
                                    }
                                    if (c2853a.f30991n == null) {
                                        c2853a.f30991n = new ArrayList<>();
                                        c2853a.f30992o = new ArrayList<>();
                                    } else {
                                        if (c2853a.f30992o.contains(value)) {
                                            throw new IllegalArgumentException(F9.j.c("A shared element with the target name '", value, "' has already been added to the transaction."));
                                        }
                                        if (c2853a.f30991n.contains(strE)) {
                                            throw new IllegalArgumentException(F9.j.c("A shared element with the source name '", strE, "' has already been added to the transaction."));
                                        }
                                    }
                                    c2853a.f30991n.add(strE);
                                    c2853a.f30992o.add(value);
                                }
                            }
                            p433v5.f fVar = new p433v5.f();
                            fVar.f77346c = 500L;
                            fVar.f77347d = com.apple.android.music.utils.G.f51111h;
                            componentCallbacksC2867o3.setExitTransition(fVar);
                        }
                        c2853a.l(componentCallbacksC2867o3);
                        obj = componentCallbacksC2867o3;
                    } else {
                        obj = componentCallbacksC2867o2;
                    }
                    if (componentCallbacksC2867o == null && n1()) {
                        if (bundle != null) {
                            componentCallbacksC2867o.getArguments().putAll(bundle);
                        }
                        if (z10) {
                            Bundle arguments2 = componentCallbacksC2867o.getArguments();
                            arguments2.putBoolean(com.apple.android.music.utils.G.f51117o, true);
                            if (obj != null) {
                                arguments2.putString("ARGS_METRICS_METRICS_PAGE_ID", ((AbstractC3918m) obj).q1().f13258d);
                            }
                        }
                        ComponentCallbacksC2867o componentCallbacksC2867o4 = componentCallbacksC2867o;
                        if (obj != null) {
                            q1(componentCallbacksC2867o4, arrayList);
                        }
                        c2853a.p(componentCallbacksC2867o4);
                        c2853a.f(new RunnableC3917l0(this, componentCallbacksC2867o4, lVar2));
                        z11 = false;
                        z12 = true;
                    } else {
                        c3464aA = this.f46645a.a();
                        if (bundle != null) {
                            c3464aA.getArguments().putAll(bundle);
                        }
                        if (z10) {
                            arguments = c3464aA.getArguments();
                            arguments.putBoolean(com.apple.android.music.utils.G.f51117o, true);
                            if (obj != null) {
                                arguments.putString("ARGS_METRICS_METRICS_PAGE_ID", ((AbstractC3918m) obj).q1().f13258d);
                            }
                        }
                        if (obj != null && n1()) {
                            q1(c3464aA, arrayList);
                        }
                        if (n1()) {
                            z12 = true;
                            c2853a.d(R.id.player_fragments_host, c3464aA, this.f46645a.e(), 1);
                            z11 = false;
                        } else {
                            z11 = false;
                            z12 = true;
                            c2853a.f30993p = false;
                            c2853a.e(R.id.player_fragments_host, c3464aA, this.f46645a.e());
                            this.f46659j = false;
                            this.f46660k = false;
                        }
                        c2853a.f(new RunnableC3919m0(this, c3464aA, lVar2));
                    }
                    if (!g11.Q()) {
                        c2853a.h(z11);
                    }
                    LyricsBackgroundLayerView lyricsBackgroundLayerView = this.f46651d.f71687X;
                    if (this.f46645a != l.LYRICS) {
                        z13 = z12;
                    } else {
                        z13 = z11;
                    }
                    lyricsBackgroundLayerView.setReducedEffects(z13);
                }
                g10 = childFragmentManager;
                componentCallbacksC2867o2 = componentCallbacksC2867oE;
                z10 = true;
                arrayList.add(this.f46645a.g(mVar));
                arrayList.add(this.f46645a.g(mVar2));
                g11 = g10;
                c2853a = new C2853a(g11);
                c2853a.f30993p = true;
                if (componentCallbacksC2867o2 == null) {
                    obj = componentCallbacksC2867o2;
                } else {
                    obj = componentCallbacksC2867o2;
                }
                if (componentCallbacksC2867o == null) {
                    c3464aA = this.f46645a.a();
                    if (bundle != null) {
                        c3464aA.getArguments().putAll(bundle);
                    }
                    if (z10) {
                        arguments = c3464aA.getArguments();
                        arguments.putBoolean(com.apple.android.music.utils.G.f51117o, true);
                        if (obj != null) {
                            arguments.putString("ARGS_METRICS_METRICS_PAGE_ID", ((AbstractC3918m) obj).q1().f13258d);
                        }
                    }
                    if (obj != null) {
                        q1(c3464aA, arrayList);
                    }
                    if (n1()) {
                        z12 = true;
                        c2853a.d(R.id.player_fragments_host, c3464aA, this.f46645a.e(), 1);
                        z11 = false;
                    } else {
                        z11 = false;
                        z12 = true;
                        c2853a.f30993p = false;
                        c2853a.e(R.id.player_fragments_host, c3464aA, this.f46645a.e());
                        this.f46659j = false;
                        this.f46660k = false;
                    }
                    c2853a.f(new RunnableC3919m0(this, c3464aA, lVar2));
                } else {
                    c3464aA = this.f46645a.a();
                    if (bundle != null) {
                        c3464aA.getArguments().putAll(bundle);
                    }
                    if (z10) {
                        arguments = c3464aA.getArguments();
                        arguments.putBoolean(com.apple.android.music.utils.G.f51117o, true);
                        if (obj != null) {
                            arguments.putString("ARGS_METRICS_METRICS_PAGE_ID", ((AbstractC3918m) obj).q1().f13258d);
                        }
                    }
                    if (obj != null) {
                        q1(c3464aA, arrayList);
                    }
                    if (n1()) {
                        z12 = true;
                        c2853a.d(R.id.player_fragments_host, c3464aA, this.f46645a.e(), 1);
                        z11 = false;
                    } else {
                        z11 = false;
                        z12 = true;
                        c2853a.f30993p = false;
                        c2853a.e(R.id.player_fragments_host, c3464aA, this.f46645a.e());
                        this.f46659j = false;
                        this.f46660k = false;
                    }
                    c2853a.f(new RunnableC3919m0(this, c3464aA, lVar2));
                }
                if (!g11.Q()) {
                    c2853a.h(z11);
                }
                LyricsBackgroundLayerView lyricsBackgroundLayerView2 = this.f46651d.f71687X;
                if (this.f46645a != l.LYRICS) {
                    z13 = z12;
                } else {
                    z13 = z11;
                }
                lyricsBackgroundLayerView2.setReducedEffects(z13);
            }
            g10 = childFragmentManager;
            componentCallbacksC2867o2 = componentCallbacksC2867oE;
            l lVar9 = l.QUEUE;
            if (lVar7 == lVar9) {
                String str4 = ((AbstractC3918m) componentCallbacksC2867o2).q1().f13258d;
                l1();
                com.apple.android.music.metrics.b.t(getContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "showUpNext", null, null, null);
            } else if (lVar2 == lVar8 && lVar7 == l.SONG) {
                SongInfo.SongInfoPtr songInfoPtr2 = ((PlayerLyricsViewFragment) componentCallbacksC2867o2).f46560f1;
                SongInfo.SongInfoNative songInfoNative2 = songInfoPtr2 != null ? songInfoPtr2.get() : null;
                boolean zL2 = songInfoNative2 != null ? f1.l(this.f46634H, songInfoNative2, this.f46635L) : true;
                int iB2 = C5120i0.b();
                N8.e eVar2 = new N8.e(zL2 ? "LyricsStatic" : (songInfoNative2.getAvailableTiming() == Dk.a.Word && (iB2 == 2 || (iB2 == 1 && C5143u0.g()))) ? "LyricsSyllable" : "LyricsTimeSync", songInfoNative2 != null ? songInfoNative2.getLanguage() : LocaleUtil.getSystemLyricsLanguage(), Boolean.valueOf(zL2), l1());
                String str5 = eVar2.f13258d;
                HashMap map2 = new HashMap();
                str5.getClass();
                map2.put("lyricsType", str5.equals("LyricsStatic") ? "static" : !str5.equals("LyricsSyllable") ? "timeSync" : "syllable");
                map2.put("kind", Relationship.SONG_RELATIONSHIP_KEY);
                ClickEvent.ClickTargetType clickTargetType2 = ClickEvent.ClickTargetType.button;
                ClickEvent.ClickActionType clickActionType2 = ClickEvent.ClickActionType.NAVIGATE;
                boolean z15 = this.f46634H.f46303Z;
                com.apple.android.music.metrics.c.g(eVar2, clickTargetType2, clickActionType2, "hideLyrics", null, null, map2, null, com.apple.android.music.metrics.b.ACTION_CONTEXT_BUTTON, N8.e.a("NowPlaying", str5));
            } else if (lVar2 == lVar9 && lVar7 == l.SONG) {
                l1();
                com.apple.android.music.metrics.b.t(getContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "hideUpNext", null, null, null);
            }
        }
        z10 = false;
        arrayList.add(this.f46645a.g(mVar));
        arrayList.add(this.f46645a.g(mVar2));
        g11 = g10;
        c2853a = new C2853a(g11);
        c2853a.f30993p = true;
        if (componentCallbacksC2867o2 == null) {
            obj = componentCallbacksC2867o2;
        } else {
            obj = componentCallbacksC2867o2;
        }
        if (componentCallbacksC2867o == null) {
            c3464aA = this.f46645a.a();
            if (bundle != null) {
                c3464aA.getArguments().putAll(bundle);
            }
            if (z10) {
                arguments = c3464aA.getArguments();
                arguments.putBoolean(com.apple.android.music.utils.G.f51117o, true);
                if (obj != null) {
                    arguments.putString("ARGS_METRICS_METRICS_PAGE_ID", ((AbstractC3918m) obj).q1().f13258d);
                }
            }
            if (obj != null) {
                q1(c3464aA, arrayList);
            }
            if (n1()) {
                z12 = true;
                c2853a.d(R.id.player_fragments_host, c3464aA, this.f46645a.e(), 1);
                z11 = false;
            } else {
                z11 = false;
                z12 = true;
                c2853a.f30993p = false;
                c2853a.e(R.id.player_fragments_host, c3464aA, this.f46645a.e());
                this.f46659j = false;
                this.f46660k = false;
            }
            c2853a.f(new RunnableC3919m0(this, c3464aA, lVar2));
        } else {
            c3464aA = this.f46645a.a();
            if (bundle != null) {
                c3464aA.getArguments().putAll(bundle);
            }
            if (z10) {
                arguments = c3464aA.getArguments();
                arguments.putBoolean(com.apple.android.music.utils.G.f51117o, true);
                if (obj != null) {
                    arguments.putString("ARGS_METRICS_METRICS_PAGE_ID", ((AbstractC3918m) obj).q1().f13258d);
                }
            }
            if (obj != null) {
                q1(c3464aA, arrayList);
            }
            if (n1()) {
                z12 = true;
                c2853a.d(R.id.player_fragments_host, c3464aA, this.f46645a.e(), 1);
                z11 = false;
            } else {
                z11 = false;
                z12 = true;
                c2853a.f30993p = false;
                c2853a.e(R.id.player_fragments_host, c3464aA, this.f46645a.e());
                this.f46659j = false;
                this.f46660k = false;
            }
            c2853a.f(new RunnableC3919m0(this, c3464aA, lVar2));
        }
        if (!g11.Q()) {
            c2853a.h(z11);
        }
        LyricsBackgroundLayerView lyricsBackgroundLayerView3 = this.f46651d.f71687X;
        if (this.f46645a != l.LYRICS) {
            z13 = z12;
        } else {
            z13 = z11;
        }
        lyricsBackgroundLayerView3.setReducedEffects(z13);
    }

    public final void t1() {
        ActivityC2871t owner = getActivity();
        kotlin.jvm.internal.l.g(owner, "owner");
        androidx.lifecycle.f0 viewModelStore = owner.getViewModelStore();
        androidx.lifecycle.e0.c defaultViewModelProviderFactory = owner.getDefaultViewModelProviderFactory();
        p413u3.d dVarC = C0993k.c(defaultViewModelProviderFactory, "factory", viewModelStore, defaultViewModelProviderFactory, owner.getDefaultViewModelCreationExtras());
        p445vi.d dVarK = p287ni.a.k(PlayerActivityViewModel.class);
        String strH = dVarK.h();
        if (strH == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        PlayerActivityViewModel playerActivityViewModel = (PlayerActivityViewModel) dVarC.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH), dVarK);
        if (playerActivityViewModel.getSharePlayConnected()) {
            p458wc.a[] aVarArrD = com.apple.android.music.player.X.a().b().d();
            int length = aVarArrD.length;
            if (aVarArrD.length > 0) {
                String strValueOf = String.valueOf(aVarArrD.length);
                for (p458wc.a aVar : aVarArrD) {
                    if (aVar.f82302e) {
                        String routeTypeString = playerActivityViewModel.getRouteTypeString(getContext());
                        boolean zIsEmpty = routeTypeString.isEmpty();
                        String str = aVar.f82301d;
                        this.f46651d.f71690a0.s0(!zIsEmpty ? getString(R.string.shareplay_miniplayer_participants_label, strValueOf, str, routeTypeString) : getString(R.string.shareplay_miniplayer_participants_label_alternative, strValueOf, str));
                        this.f46651d.f71690a0.t0(getString(R.string.number_participants, Integer.valueOf(aVarArrD.length)));
                        return;
                    }
                }
            }
        }
    }

    public final void u1(Surface surface) {
        MediaPlayerController mediaPlayerController;
        if (getMediaBrowser() == null || (mediaPlayerController = com.apple.android.music.player.X.a().f46290b) == null) {
            return;
        }
        mediaPlayerController.setVideoOutputSurface(surface);
    }

    public final void v1(String str, Boolean bool) {
        Z9.a aVarB;
        ActivityC2871t activity = getActivity();
        if (activity == null || activity.isFinishing() || activity.M().Q()) {
            return;
        }
        ActivityC2871t owner = requireActivity();
        kotlin.jvm.internal.l.g(owner, "owner");
        androidx.lifecycle.f0 viewModelStore = owner.getViewModelStore();
        androidx.lifecycle.e0.c defaultViewModelProviderFactory = owner.getDefaultViewModelProviderFactory();
        p413u3.d dVarC = C0993k.c(defaultViewModelProviderFactory, "factory", viewModelStore, defaultViewModelProviderFactory, owner.getDefaultViewModelCreationExtras());
        p445vi.d dVarK = p287ni.a.k(PlayerActivityViewModel.class);
        String strH = dVarK.h();
        if (strH == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        PlayerActivityViewModel playerActivityViewModel = (PlayerActivityViewModel) dVarC.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH), dVarK);
        playerActivityViewModel.setIsSharePlayConnected(bool.booleanValue());
        playerActivityViewModel.setRouteType(str);
        boolean zBooleanValue = bool.booleanValue();
        int i10 = 0;
        if (!zBooleanValue) {
            this.f46651d.f71690a0.s0(null);
            if (this.f46654e0 != null && (aVarB = com.apple.android.music.player.X.a().b()) != null) {
                Objects.toString(this.f46654e0);
                aVarB.toString();
                aVarB.f(this.f46654e0);
                this.f46654e0 = null;
            }
            l[] lVarArrValues = l.values();
            int length = lVarArrValues.length;
            while (i10 < length) {
                ComponentCallbacksC2867o componentCallbacksC2867oE = getChildFragmentManager().E(lVarArrValues[i10].e());
                if (componentCallbacksC2867oE != null) {
                    componentCallbacksC2867oE.toString();
                }
                if (componentCallbacksC2867oE instanceof PlayerSongViewFragment) {
                    ((PlayerSongViewFragment) componentCallbacksC2867oE).B1();
                    return;
                } else {
                    if (componentCallbacksC2867oE instanceof AbstractC3918m) {
                        Objects.toString(componentCallbacksC2867oE);
                        ((AbstractC3918m) componentCallbacksC2867oE).B1();
                        return;
                    }
                    i10++;
                }
            }
            return;
        }
        l[] lVarArrValues2 = l.values();
        int length2 = lVarArrValues2.length;
        while (i10 < length2) {
            ComponentCallbacksC2867o componentCallbacksC2867oE2 = getChildFragmentManager().E(lVarArrValues2[i10].e());
            if (componentCallbacksC2867oE2 != null) {
                componentCallbacksC2867oE2.toString();
            }
            if (componentCallbacksC2867oE2 instanceof PlayerSongViewFragment) {
                componentCallbacksC2867oE2.toString();
                ((PlayerSongViewFragment) componentCallbacksC2867oE2).j1();
                break;
            } else {
                if (componentCallbacksC2867oE2 instanceof AbstractC3918m) {
                    componentCallbacksC2867oE2.toString();
                    ((AbstractC3918m) componentCallbacksC2867oE2).j1();
                    break;
                }
                i10++;
            }
        }
        Z9.a aVarB2 = com.apple.android.music.player.X.a().b();
        Object obj = this.f46654e0;
        if (obj == null) {
            obj = "null";
        }
        Objects.toString(obj);
        if (aVarB2 != null) {
            aVarB2.toString();
        }
        b bVar = this.f46654e0;
        if (bVar == null) {
            b bVar2 = new b(playerActivityViewModel);
            this.f46654e0 = bVar2;
            aVarB2.a(bVar2);
            Objects.toString(this.f46654e0);
        } else {
            Objects.toString(bVar);
            Objects.toString(aVarB2);
        }
        t1();
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements Z9.a.InterfaceC0318a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ PlayerActivityViewModel f46664a;

        public b(PlayerActivityViewModel playerActivityViewModel) {
            this.f46664a = playerActivityViewModel;
        }

        @Override // Z9.a.InterfaceC0318a
        public final void b(p458wc.a[] aVarArr, p458wc.a[] aVarArr2) {
            String str;
            PlayerMainFragment playerMainFragment = PlayerMainFragment.this;
            if (playerMainFragment.getContext() != null) {
                int length = aVarArr2.length;
                int i10 = 0;
                while (true) {
                    if (i10 >= length) {
                        str = "";
                        break;
                    }
                    p458wc.a aVar = aVarArr2[i10];
                    if (aVar.f82302e) {
                        str = aVar.f82301d;
                        break;
                    }
                    i10++;
                }
                String routeTypeString = this.f46664a.getRouteTypeString(playerMainFragment.getContext());
                playerMainFragment.f46651d.f71690a0.s0(!routeTypeString.isEmpty() ? playerMainFragment.getString(R.string.shareplay_miniplayer_participants_label, String.valueOf(aVarArr2.length), str, routeTypeString) : playerMainFragment.getString(R.string.shareplay_miniplayer_participants_label_alternative, String.valueOf(aVarArr2.length), str));
                playerMainFragment.f46651d.f71690a0.t0(playerMainFragment.getString(R.string.number_participants, Integer.valueOf(aVarArr2.length)));
            }
        }

        @Override // Z9.a.InterfaceC0318a
        public final void a() {
        }
    }
}
