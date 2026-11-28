package com.apple.android.music;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.Space;
import android.widget.ViewSwitcher;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.appcompat.widget.SwitchCompat;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentContainerView;
import androidx.media3.ui.SubtitleView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.airbnb.epoxy.Carousel;
import com.airbnb.epoxy.EpoxyRecyclerView;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.SwipingTrackActionButton;
import com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView;
import com.apple.android.music.common.recyclerview.SafeRecyclerView;
import com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView;
import com.apple.android.music.common.views.AlphaGradientFrameLayout;
import com.apple.android.music.common.views.AutosizeTextView;
import com.apple.android.music.common.views.ContentArtDancingBarView;
import com.apple.android.music.common.views.CustomCheckBox;
import com.apple.android.music.common.views.CustomEditText;
import com.apple.android.music.common.views.CustomSearchView;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.common.views.CustomTextToggleButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.EditorsTextParagraph;
import com.apple.android.music.common.views.ExpandCollapseTextView;
import com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.common.views.MaskingView;
import com.apple.android.music.common.views.Monogram;
import com.apple.android.music.common.views.NestedCoordinatorLayout;
import com.apple.android.music.common.views.RoundedRectangleMaskingFrameLayout;
import com.apple.android.music.common.views.TintableImageView;
import com.apple.android.music.connect.activity.ReportConcernViewModel;
import com.apple.android.music.data.emoji.db.entities.EmojiClass;
import com.apple.android.music.library.FastScroller;
import com.apple.android.music.mediaapi.models.Recommendation;
import com.apple.android.music.mediaapi.models.internals.ContentRating;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.model.FcKind;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.model.PlaybackSource;
import com.apple.android.music.player.LyricsBackgroundLayerView;
import com.apple.android.music.player.NowPlayingContentView;
import com.apple.android.music.player.PlayerTransitionImageView;
import com.apple.android.music.player.viewmodel.EmojiBar;
import com.apple.android.music.profiles.BaseProfileEpoxyController;
import com.apple.android.music.settings.view.DividerView;
import com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel;
import com.apple.mediaservices.amskit.AMSException;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.flexbox.FlexboxLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import com.google.android.material.tabs.TabLayout;
import com.google.firebase.messaging.Constants;
import eightbitlab.com.blurview.BlurTarget;
import eightbitlab.com.blurview.BlurView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import p338q8.A2;
import p338q8.A3;
import p338q8.A4;
import p338q8.A5;
import p338q8.A6;
import p338q8.A7;
import p338q8.Ab;
import p338q8.AbstractC5858d8;
import p338q8.AbstractC5885f1;
import p338q8.AbstractC5888f4;
import p338q8.AbstractC5919h1;
import p338q8.AbstractC5922h4;
import p338q8.AbstractC5926h8;
import p338q8.AbstractC5949ie;
import p338q8.AbstractC5955j4;
import p338q8.AbstractC5957j6;
import p338q8.AbstractC5993l8;
import p338q8.AbstractC5997lc;
import p338q8.AbstractC6020n1;
import p338q8.AbstractC6027n8;
import p338q8.AbstractC6093r7;
import p338q8.AbstractC6121t1;
import p338q8.AbstractC6122t2;
import p338q8.AbstractC6145u8;
import p338q8.AbstractC6189x1;
import p338q8.AbstractC6219ye;
import p338q8.AbstractC6223z1;
import p338q8.Ac;
import p338q8.Ad;
import p338q8.Af;
import p338q8.B2;
import p338q8.B7;
import p338q8.B8;
import p338q8.B9;
import p338q8.Ba;
import p338q8.Be;
import p338q8.Bf;
import p338q8.C3;
import p338q8.C4;
import p338q8.C5;
import p338q8.C5799a0;
import p338q8.C5800a1;
import p338q8.C5802a3;
import p338q8.C5803a4;
import p338q8.C5804a5;
import p338q8.C5807a8;
import p338q8.C5810ab;
import p338q8.C5811ac;
import p338q8.C5812ad;
import p338q8.C5813ae;
import p338q8.C5815b;
import p338q8.C5818b2;
import p338q8.C5820b4;
import p338q8.C5822b6;
import p338q8.C5823b7;
import p338q8.C5825b9;
import p338q8.C5826ba;
import p338q8.C5827bb;
import p338q8.C5828bc;
import p338q8.C5829bd;
import p338q8.C5830be;
import p338q8.C5831bf;
import p338q8.C5833c0;
import p338q8.C5834c1;
import p338q8.C5835c2;
import p338q8.C5836c3;
import p338q8.C5838c5;
import p338q8.C5839c6;
import p338q8.C5840c7;
import p338q8.C5841c8;
import p338q8.C5846cd;
import p338q8.C5847ce;
import p338q8.C5849d;
import p338q8.C5853d3;
import p338q8.C5854d4;
import p338q8.C5856d6;
import p338q8.C5859d9;
import p338q8.C5860da;
import p338q8.C5861db;
import p338q8.C5862dc;
import p338q8.C5865df;
import p338q8.C5867e0;
import p338q8.C5868e1;
import p338q8.C5869e2;
import p338q8.C5871e4;
import p338q8.C5872e5;
import p338q8.C5873e6;
import p338q8.C5874e7;
import p338q8.C5875e8;
import p338q8.C5877ea;
import p338q8.C5879ec;
import p338q8.C5880ed;
import p338q8.C5881ee;
import p338q8.C5883f;
import p338q8.C5886f2;
import p338q8.C5887f3;
import p338q8.C5890f6;
import p338q8.C5891f7;
import p338q8.C5893f9;
import p338q8.C5895fb;
import p338q8.C5898fe;
import p338q8.C5899ff;
import p338q8.C5901g0;
import p338q8.C5902g1;
import p338q8.C5903g2;
import p338q8.C5905g4;
import p338q8.C5906g5;
import p338q8.C5907g6;
import p338q8.C5909g8;
import p338q8.C5911ga;
import p338q8.C5913gc;
import p338q8.C5914gd;
import p338q8.C5917h;
import p338q8.C5918h0;
import p338q8.C5920h2;
import p338q8.C5921h3;
import p338q8.C5923h5;
import p338q8.C5925h7;
import p338q8.C5927h9;
import p338q8.C5928ha;
import p338q8.C5929hb;
import p338q8.C5931hd;
import p338q8.C5932he;
import p338q8.C5933hf;
import p338q8.C5936i1;
import p338q8.C5937i2;
import p338q8.C5938i3;
import p338q8.C5939i4;
import p338q8.C5941i6;
import p338q8.C5943i8;
import p338q8.C5946ib;
import p338q8.C5947ic;
import p338q8.C5950j;
import p338q8.C5951j0;
import p338q8.C5953j2;
import p338q8.C5956j5;
import p338q8.C5958j7;
import p338q8.C5960j9;
import p338q8.C5961ja;
import p338q8.C5962jb;
import p338q8.C5964jd;
import p338q8.C5965je;
import p338q8.C5968k0;
import p338q8.C5969k1;
import p338q8.C5970k2;
import p338q8.C5971k3;
import p338q8.C5972k4;
import p338q8.C5974k6;
import p338q8.C5975k7;
import p338q8.C5976k8;
import p338q8.C5978ka;
import p338q8.C5980kc;
import p338q8.C5981kd;
import p338q8.C5982ke;
import p338q8.C5983kf;
import p338q8.C5984l;
import p338q8.C5990l5;
import p338q8.C5991l6;
import p338q8.C5994l9;
import p338q8.C5999le;
import p338q8.C6;
import p338q8.C6000lf;
import p338q8.C6002m0;
import p338q8.C6003m1;
import p338q8.C6004m2;
import p338q8.C6005m3;
import p338q8.C6006m4;
import p338q8.C6009m7;
import p338q8.C6010m8;
import p338q8.C6012ma;
import p338q8.C6013mb;
import p338q8.C6014mc;
import p338q8.C6015md;
import p338q8.C6018n;
import p338q8.C6021n2;
import p338q8.C6024n5;
import p338q8.C6025n6;
import p338q8.C6026n7;
import p338q8.C6028n9;
import p338q8.C6029na;
import p338q8.C6031nc;
import p338q8.C6033ne;
import p338q8.C6034nf;
import p338q8.C6036o0;
import p338q8.C6037o1;
import p338q8.C6038o2;
import p338q8.C6039o3;
import p338q8.C6040o4;
import p338q8.C6041o5;
import p338q8.C6044o8;
import p338q8.C6047ob;
import p338q8.C6048oc;
import p338q8.C6049od;
import p338q8.C6050oe;
import p338q8.C6052p;
import p338q8.C6055p2;
import p338q8.C6057p4;
import p338q8.C6059p6;
import p338q8.C6060p7;
import p338q8.C6061p8;
import p338q8.C6062p9;
import p338q8.C6063pa;
import p338q8.C6065pc;
import p338q8.C6066pd;
import p338q8.C6068pf;
import p338q8.C6070q0;
import p338q8.C6071q1;
import p338q8.C6073q3;
import p338q8.C6075q5;
import p338q8.C6077q7;
import p338q8.C6078q8;
import p338q8.C6081qb;
import p338q8.C6084qe;
import p338q8.C6088r2;
import p338q8.C6089r3;
import p338q8.C6090r4;
import p338q8.C6091r5;
import p338q8.C6092r6;
import p338q8.C6094r8;
import p338q8.C6095r9;
import p338q8.C6096ra;
import p338q8.C6098rc;
import p338q8.C6099rd;
import p338q8.C6101rf;
import p338q8.C6103s0;
import p338q8.C6104s1;
import p338q8.C6107s4;
import p338q8.C6110s7;
import p338q8.C6114sb;
import p338q8.C6117se;
import p338q8.C6118sf;
import p338q8.C6119t;
import p338q8.C6123t3;
import p338q8.C6125t5;
import p338q8.C6126t6;
import p338q8.C6127t7;
import p338q8.C6128t8;
import p338q8.C6129t9;
import p338q8.C6130ta;
import p338q8.C6132tc;
import p338q8.C6133td;
import p338q8.C6134te;
import p338q8.C6137u0;
import p338q8.C6138u1;
import p338q8.C6139u2;
import p338q8.C6141u4;
import p338q8.C6143u6;
import p338q8.C6148ub;
import p338q8.C6149uc;
import p338q8.C6150ud;
import p338q8.C6152uf;
import p338q8.C6153v;
import p338q8.C6154v0;
import p338q8.C6156v2;
import p338q8.C6157v3;
import p338q8.C6158v4;
import p338q8.C6159v5;
import p338q8.C6161v7;
import p338q8.C6162v8;
import p338q8.C6163v9;
import p338q8.C6164va;
import p338q8.C6166vc;
import p338q8.C6168ve;
import p338q8.C6169vf;
import p338q8.C6170w;
import p338q8.C6172w1;
import p338q8.C6177w6;
import p338q8.C6178w7;
import p338q8.C6179w8;
import p338q8.C6182wb;
import p338q8.C6183wc;
import p338q8.C6184wd;
import p338q8.C6186wf;
import p338q8.C6187x;
import p338q8.C6190x2;
import p338q8.C6191x3;
import p338q8.C6192x4;
import p338q8.C6193x5;
import p338q8.C6194x6;
import p338q8.C6196x8;
import p338q8.C6197x9;
import p338q8.C6198xa;
import p338q8.C6202xe;
import p338q8.C6203xf;
import p338q8.C6204y;
import p338q8.C6205y0;
import p338q8.C6206y1;
import p338q8.C6208y3;
import p338q8.C6209y4;
import p338q8.C6210y5;
import p338q8.C6212y7;
import p338q8.C6216yb;
import p338q8.C6217yc;
import p338q8.C6218yd;
import p338q8.C6221z;
import p338q8.C6222z0;
import p338q8.C6224z2;
import p338q8.C6227z5;
import p338q8.C6228z6;
import p338q8.C6230z8;
import p338q8.C6231z9;
import p338q8.C6232za;
import p338q8.C6236ze;
import p338q8.C6237zf;
import p338q8.C8;
import p338q8.Cb;
import p338q8.Cc;
import p338q8.Cd;
import p338q8.Cif;
import p338q8.D2;
import p338q8.D7;
import p338q8.D9;
import p338q8.Da;
import p338q8.Db;
import p338q8.De;
import p338q8.Df;
import p338q8.E3;
import p338q8.E4;
import p338q8.E5;
import p338q8.E6;
import p338q8.E7;
import p338q8.Eb;
import p338q8.Ec;
import p338q8.Ed;
import p338q8.F2;
import p338q8.F5;
import p338q8.F8;
import p338q8.F9;
import p338q8.Fa;
import p338q8.Fb;
import p338q8.Fc;
import p338q8.Fe;
import p338q8.Ff;
import p338q8.G3;
import p338q8.G4;
import p338q8.G5;
import p338q8.G6;
import p338q8.G7;
import p338q8.Ga;
import p338q8.Gd;
import p338q8.H2;
import p338q8.H3;
import p338q8.H8;
import p338q8.H9;
import p338q8.Ha;
import p338q8.Hb;
import p338q8.Hc;
import p338q8.Hd;
import p338q8.He;
import p338q8.Hf;
import p338q8.I3;
import p338q8.I4;
import p338q8.I5;
import p338q8.I6;
import p338q8.Id;
import p338q8.Ie;
import p338q8.InterfaceC6171w0;
import p338q8.J2;
import p338q8.J5;
import p338q8.J7;
import p338q8.J9;
import p338q8.Ja;
import p338q8.Jb;
import p338q8.Jc;
import p338q8.Je;
import p338q8.Jf;
import p338q8.K3;
import p338q8.K4;
import p338q8.K6;
import p338q8.K8;
import p338q8.Ka;
import p338q8.Kd;
import p338q8.Kf;
import p338q8.L2;
import p338q8.L3;
import p338q8.L7;
import p338q8.L8;
import p338q8.L9;
import p338q8.La;
import p338q8.Lb;
import p338q8.Lc;
import p338q8.Ld;
import p338q8.Le;
import p338q8.Lf;
import p338q8.M4;
import p338q8.M6;
import p338q8.Ma;
import p338q8.Md;
import p338q8.N1;
import p338q8.N3;
import p338q8.N5;
import p338q8.N7;
import p338q8.N8;
import p338q8.N9;
import p338q8.Nb;
import p338q8.Nc;
import p338q8.Ne;
import p338q8.Nf;
import p338q8.O4;
import p338q8.O5;
import p338q8.O6;
import p338q8.O8;
import p338q8.O9;
import p338q8.Oa;
import p338q8.Od;
import p338q8.Of;
import p338q8.P1;
import p338q8.P3;
import p338q8.P4;
import p338q8.P5;
import p338q8.P6;
import p338q8.P7;
import p338q8.Pb;
import p338q8.Pc;
import p338q8.Pe;
import p338q8.Q1;
import p338q8.Q5;
import p338q8.Q8;
import p338q8.Q9;
import p338q8.Qa;
import p338q8.Qd;
import p338q8.Qf;
import p338q8.R3;
import p338q8.R4;
import p338q8.R5;
import p338q8.R6;
import p338q8.R7;
import p338q8.R8;
import p338q8.Rb;
import p338q8.Rc;
import p338q8.Rd;
import p338q8.Re;
import p338q8.S1;
import p338q8.S4;
import p338q8.S5;
import p338q8.S9;
import p338q8.Sa;
import p338q8.Sc;
import p338q8.Sd;
import p338q8.Sf;
import p338q8.T3;
import p338q8.T5;
import p338q8.T6;
import p338q8.T7;
import p338q8.T8;
import p338q8.Ta;
import p338q8.Tb;
import p338q8.Tc;
import p338q8.Td;
import p338q8.Te;
import p338q8.U4;
import p338q8.U5;
import p338q8.U8;
import p338q8.U9;
import p338q8.Uc;
import p338q8.Ud;
import p338q8.Uf;
import p338q8.V1;
import p338q8.V3;
import p338q8.V5;
import p338q8.V6;
import p338q8.V7;
import p338q8.V9;
import p338q8.Va;
import p338q8.Vb;
import p338q8.Vc;
import p338q8.Vd;
import p338q8.Ve;
import p338q8.Vf;
import p338q8.W3;
import p338q8.W4;
import p338q8.W5;
import p338q8.W7;
import p338q8.W8;
import p338q8.W9;
import p338q8.Wb;
import p338q8.Wd;
import p338q8.Wf;
import p338q8.X1;
import p338q8.X5;
import p338q8.X6;
import p338q8.X9;
import p338q8.Xa;
import p338q8.Xc;
import p338q8.Xe;
import p338q8.Xf;
import p338q8.Y2;
import p338q8.Y3;
import p338q8.Y4;
import p338q8.Y5;
import p338q8.Y6;
import p338q8.Y7;
import p338q8.Y8;
import p338q8.Y9;
import p338q8.Yb;
import p338q8.Yc;
import p338q8.Yd;
import p338q8.Ye;
import p338q8.Yf;
import p338q8.Z1;
import p338q8.Z3;
import p338q8.Z5;
import p338q8.Z6;
import p338q8.Z8;
import p338q8.Z9;
import p338q8.Za;
import p338q8.Zd;
import p338q8.Ze;
import p338q8.Zf;
import p338q8.ag;
import p338q8.bg;
import p338q8.dg;
import p338q8.fg;
import p338q8.hg;
import p338q8.ig;
import p338q8.jg;
import p338q8.kg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class DataBinderMapperImpl extends androidx.databinding.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f37954a;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final SparseArray<String> f37955a;

        static {
            SparseArray<String> sparseArray = new SparseArray<>(463);
            f37955a = sparseArray;
            sparseArray.put(0, "_all");
            sparseArray.put(1, "accessibilityDesc");
            sparseArray.put(2, "actionBarHeight");
            sparseArray.put(3, "actionBarMainTitleTextSize");
            sparseArray.put(4, "actionBarTitle");
            sparseArray.put(5, "actionBarTitleColor");
            sparseArray.put(6, "actionBarTitleTranslationY");
            sparseArray.put(7, "actionButtonState");
            sparseArray.put(8, "actionClickListener");
            sparseArray.put(9, "actionLabel");
            sparseArray.put(10, "actionModeItemDrawable");
            sparseArray.put(11, "actionModeToolbarTitle");
            sparseArray.put(12, "actionText");
            sparseArray.put(13, "addMusicToPlaylistMode");
            sparseArray.put(14, "additionalTopPadding");
            sparseArray.put(15, "alignLeft");
            sparseArray.put(16, "alternateSubtitle");
            sparseArray.put(17, "alternateTitle");
            sparseArray.put(18, "appIconDrawable");
            sparseArray.put(19, "appName");
            sparseArray.put(20, "artistBadge");
            sparseArray.put(21, ReportConcernViewModel.REQUEST_PARAM_CREDITS_ARTIST_ID);
            sparseArray.put(22, "artistImagePlaceHolderId");
            sparseArray.put(23, "artistImageUrl");
            sparseArray.put(24, "artistsShowsSetting");
            sparseArray.put(25, "artwork");
            sparseArray.put(26, "artworkBGColor");
            sparseArray.put(27, "artworkBgColor");
            sparseArray.put(28, "artworkShapeType");
            sparseArray.put(29, "artworkUrl");
            sparseArray.put(30, "audioBitDepth");
            sparseArray.put(31, "audioSampleRate");
            sparseArray.put(32, "audioTraits");
            sparseArray.put(33, "audioVariant");
            sparseArray.put(34, "authenticated");
            sparseArray.put(35, "autoplayActionAllowed");
            sparseArray.put(36, "autoplayStarted");
            sparseArray.put(37, "background");
            sparseArray.put(38, TtmlNode.ATTR_TTS_BACKGROUND_COLOR);
            sparseArray.put(39, "backgroundDrawable");
            sparseArray.put(40, "badgePlatterTint");
            sparseArray.put(41, "badgeProfileAttributesList");
            sparseArray.put(42, "badgeTint");
            sparseArray.put(43, "badgeUrl");
            sparseArray.put(44, "band");
            sparseArray.put(45, "bindingComponent");
            sparseArray.put(46, "bookMarkPercentage");
            sparseArray.put(47, "bornDate");
            sparseArray.put(48, "bottomBody");
            sparseArray.put(49, "bottomDividerGone");
            sparseArray.put(50, "bottomMarginOverride");
            sparseArray.put(51, "bottomNavigationColorStates");
            sparseArray.put(52, "bottomPadding");
            sparseArray.put(53, "bottomTitle");
            sparseArray.put(54, "button1Text");
            sparseArray.put(55, "button2Text");
            sparseArray.put(56, "buttonDownloadState");
            sparseArray.put(57, "buttonEnabled");
            sparseArray.put(58, "buttonGraphic");
            sparseArray.put(59, "buttonHeaderGraphic");
            sparseArray.put(60, "buttonHeaderGraphicResId");
            sparseArray.put(61, "buttonIconState");
            sparseArray.put(62, "buttonLabel");
            sparseArray.put(63, "buttonPadding");
            sparseArray.put(64, "buttonShow");
            sparseArray.put(65, "buttonText");
            sparseArray.put(66, "calendarBGColor");
            sparseArray.put(67, "canAddToPlaybackQueue");
            sparseArray.put(68, "caption");
            sparseArray.put(69, "caption1");
            sparseArray.put(70, "caption2");
            sparseArray.put(71, "captionVisibility");
            sparseArray.put(72, "cardBGColor");
            sparseArray.put(73, "centerLevelText");
            sparseArray.put(74, "characters");
            sparseArray.put(75, "checkBoxContentItem");
            sparseArray.put(76, "checkBoxPosition");
            sparseArray.put(77, "checkBoxVisibility");
            sparseArray.put(78, "checkedChangeListener");
            sparseArray.put(79, "clickListener");
            sparseArray.put(80, "cloudLibraryId");
            sparseArray.put(81, "codecMimeType");
            sparseArray.put(82, "collapsingHeaderTopPadding");
            sparseArray.put(83, "collapsingScrollFlags");
            sparseArray.put(84, "collectionArtworkBGColor");
            sparseArray.put(85, "collectionItemList");
            sparseArray.put(86, "colors");
            sparseArray.put(87, "commentCount");
            sparseArray.put(88, "concertShowsSetting");
            sparseArray.put(89, "conditionalConstraintBottomToBottomOf");
            sparseArray.put(90, "conditionalConstraintBottomToTopOf");
            sparseArray.put(91, "containerContentItem");
            sparseArray.put(92, "contentItem");
            sparseArray.put(93, "contentType");
            sparseArray.put(94, "contrastGradientColor");
            sparseArray.put(95, "controller");
            sparseArray.put(96, "copyright");
            sparseArray.put(97, "cornerRadius");
            sparseArray.put(98, "creditSectionItemViews");
            sparseArray.put(99, Relationship.CREDITS_RELATIONSHIP_KEY);
            sparseArray.put(100, "cta");
            sparseArray.put(101, "currentLocationCity");
            sparseArray.put(102, "customImages");
            sparseArray.put(103, "day");
            sparseArray.put(104, "dayTextColor");
            sparseArray.put(105, "defaultArtistsSetting");
            sparseArray.put(106, "defaultConcertSetting");
            sparseArray.put(107, "defaultFriendsSetting");
            sparseArray.put(108, AMSException.ErrorDescription);
            sparseArray.put(109, "dimensionRatio");
            sparseArray.put(110, "disclaimer");
            sparseArray.put(111, "disclaimerIcon");
            sparseArray.put(112, "dismissClickListener");
            sparseArray.put(113, "displayLegibilityGradient");
            sparseArray.put(114, "displayText");
            sparseArray.put(115, "displayTextSubTitle");
            sparseArray.put(BR.displayTextTitle, "displayTextTitle");
            sparseArray.put(BR.downloaded, PlaybackSource.DOWNLOADED);
            sparseArray.put(BR.drawableResId, "drawableResId");
            sparseArray.put(BR.duration, "duration");
            sparseArray.put(120, "editModeHeaderOnly");
            sparseArray.put(121, "editable");
            sparseArray.put(122, "elapsedTime");
            sparseArray.put(BR.elapsedTimeFormatted, "elapsedTimeFormatted");
            sparseArray.put(124, "ellipsizeEnabled");
            sparseArray.put(125, EmojiClass.TABLE_NAME);
            sparseArray.put(126, "emojiString");
            sparseArray.put(127, "enabled");
            sparseArray.put(128, "encodingData");
            sparseArray.put(129, "endMargin");
            sparseArray.put(130, "endTime");
            sparseArray.put(131, "entityType");
            sparseArray.put(132, "errorButtonMessage");
            sparseArray.put(BR.errorMode, "errorMode");
            sparseArray.put(134, "expandCollapseListener");
            sparseArray.put(135, "expiryString");
            sparseArray.put(BR.explanation, Recommendation.DisplayDecoration.EXPLANATION);
            sparseArray.put(BR.explicit, ContentRating.EXPLICIT_VALUE);
            sparseArray.put(138, "explicitDescription");
            sparseArray.put(BR.extendGradientColor, "extendGradientColor");
            sparseArray.put(140, "extendGradientHeightPercent");
            sparseArray.put(141, "eyebrow");
            sparseArray.put(142, "followRequestCount");
            sparseArray.put(143, SocialProfileRoomViewModel.ATTRIBUTE_FOLLOW_STATE);
            sparseArray.put(144, "following");
            sparseArray.put(BR.footerAction, "footerAction");
            sparseArray.put(BR.footnote, "footnote");
            sparseArray.put(BR.forceLyricsButtonEnabled, "forceLyricsButtonEnabled");
            sparseArray.put(BR.foregroundDrawable, "foregroundDrawable");
            sparseArray.put(BR.frequencyTxt, "frequencyTxt");
            sparseArray.put(BR.friendsSetting, "friendsSetting");
            sparseArray.put(BR.fullName, "fullName");
            sparseArray.put(BR.genre, "genre");
            sparseArray.put(BR.gradientColorOverride, "gradientColorOverride");
            sparseArray.put(BR.hasArtistLink, "hasArtistLink");
            sparseArray.put(BR.hasCollab, "hasCollab");
            sparseArray.put(BR.hasNext, "hasNext");
            sparseArray.put(BR.hasOwnerRequestedToFollow, "hasOwnerRequestedToFollow");
            sparseArray.put(BR.hasPrevious, "hasPrevious");
            sparseArray.put(BR.hasProfile, "hasProfile");
            sparseArray.put(BR.hasVariation, "hasVariation");
            sparseArray.put(BR.height, "height");
            sparseArray.put(BR.heroArtwork, "heroArtwork");
            sparseArray.put(BR.heroBGColor, "heroBGColor");
            sparseArray.put(BR.heroImageUrl, "heroImageUrl");
            sparseArray.put(BR.heroOverlayDesc, "heroOverlayDesc");
            sparseArray.put(BR.heroOverlayTitle, "heroOverlayTitle");
            sparseArray.put(BR.hiddenOnSocialProfile, "hiddenOnSocialProfile");
            sparseArray.put(BR.hideDescription, "hideDescription");
            sparseArray.put(BR.hideDivider, "hideDivider");
            sparseArray.put(BR.hideEllipse, "hideEllipse");
            sparseArray.put(BR.hideEndMargin, "hideEndMargin");
            sparseArray.put(172, "hidePlayButton");
            sparseArray.put(BR.hideSchedule, "hideSchedule");
            sparseArray.put(BR.hideSeparator, "hideSeparator");
            sparseArray.put(BR.hideSeparatorItemAtPosition, "hideSeparatorItemAtPosition");
            sparseArray.put(BR.hideTitle, "hideTitle");
            sparseArray.put(BR.highlightScale, "highlightScale");
            sparseArray.put(BR.highlighted, "highlighted");
            sparseArray.put(BR.hometown, "hometown");
            sparseArray.put(BR.horizontalMargin, "horizontalMargin");
            sparseArray.put(BR.horizontalMarginOverride, "horizontalMarginOverride");
            sparseArray.put(BR.horizontalPadding, "horizontalPadding");
            sparseArray.put(BR.horizontalPaddingOverride, "horizontalPaddingOverride");
            sparseArray.put(BR.icon, "icon");
            sparseArray.put(BR.iconDrawable, "iconDrawable");
            sparseArray.put(BR.imageAspectRatio, "imageAspectRatio");
            sparseArray.put(BR.imageHeight, "imageHeight");
            sparseArray.put(188, "imageSrc");
            sparseArray.put(189, "imageTint");
            sparseArray.put(BR.imageUrl, "imageUrl");
            sparseArray.put(BR.imageUrls, "imageUrls");
            sparseArray.put(192, "imageViewVisible");
            sparseArray.put(BR.imageWidth, "imageWidth");
            sparseArray.put(BR.impressionIds, "impressionIds");
            sparseArray.put(BR.inLibrary, "inLibrary");
            sparseArray.put(BR.includedLayoutMargins, "includedLayoutMargins");
            sparseArray.put(BR.indicatorColor, "indicatorColor");
            sparseArray.put(BR.initials, "initials");
            sparseArray.put(BR.invitee_first_name, "invitee_first_name");
            sparseArray.put(200, "invitee_last_name");
            sparseArray.put(BR.inviter_email_id, "inviter_email_id");
            sparseArray.put(BR.isActionDisabled, "isActionDisabled");
            sparseArray.put(BR.isActionModeActive, "isActionModeActive");
            sparseArray.put(BR.isActivated, "isActivated");
            sparseArray.put(BR.isAddMusicMode, "isAddMusicMode");
            sparseArray.put(BR.isAvailable, "isAvailable");
            sparseArray.put(207, "isBottomMarginBare");
            sparseArray.put(BR.isButtonEnabled, "isButtonEnabled");
            sparseArray.put(BR.isCloudIdUniversal, "isCloudIdUniversal");
            sparseArray.put(BR.isCollaborative, "isCollaborative");
            sparseArray.put(BR.isDarkArtwork, "isDarkArtwork");
            sparseArray.put(BR.isDarkBG, "isDarkBG");
            sparseArray.put(BR.isDarkBackground, "isDarkBackground");
            sparseArray.put(BR.isDescriptionEnabled, "isDescriptionEnabled");
            sparseArray.put(BR.isDescriptionVisible, "isDescriptionVisible");
            sparseArray.put(BR.isDigitalMaster, "isDigitalMaster");
            sparseArray.put(BR.isDividerVisible, "isDividerVisible");
            sparseArray.put(BR.isDownloading, "isDownloading");
            sparseArray.put(219, "isEditMode");
            sparseArray.put(BR.isEnabled, "isEnabled");
            sparseArray.put(BR.isExpanded, "isExpanded");
            sparseArray.put(BR.isExplanationVisible, "isExplanationVisible");
            sparseArray.put(BR.isExplicit, "isExplicit");
            sparseArray.put(224, "isFavorite");
            sparseArray.put(BR.isFirst, "isFirst");
            sparseArray.put(BR.isFloatingSearchBarHidden, "isFloatingSearchBarHidden");
            sparseArray.put(BR.isFollowButtonInactive, "isFollowButtonInactive");
            sparseArray.put(BR.isGreyedOut, "isGreyedOut");
            sparseArray.put(BR.isGroup, "isGroup");
            sparseArray.put(BR.isHidden, "isHidden");
            sparseArray.put(BR.isInUberHeader, "isInUberHeader");
            sparseArray.put(BR.isInitialized, "isInitialized");
            sparseArray.put(BR.isItemSelected, "isItemSelected");
            sparseArray.put(BR.isLast, "isLast");
            sparseArray.put(BR.isLaunchAsLibraryItem, "isLaunchAsLibraryItem");
            sparseArray.put(BR.isLive, "isLive");
            sparseArray.put(BR.isLoading, "isLoading");
            sparseArray.put(BR.isLyricRtl, "isLyricRtl");
            sparseArray.put(BR.isMadeForYou, "isMadeForYou");
            sparseArray.put(240, "isNowPlaying");
            sparseArray.put(BR.isPageHeader, "isPageHeader");
            sparseArray.put(BR.isPiP, "isPiP");
            sparseArray.put(BR.isPlayerVisible, "isPlayerVisible");
            sparseArray.put(BR.isPlaying, "isPlaying");
            sparseArray.put(BR.isPlaylist, "isPlaylist");
            sparseArray.put(BR.isPointerOnTop, "isPointerOnTop");
            sparseArray.put(BR.isPreviewPlaying, "isPreviewPlaying");
            sparseArray.put(BR.isProfileEditMode, "isProfileEditMode");
            sparseArray.put(BR.isPronunciationRtl, "isPronunciationRtl");
            sparseArray.put(BR.isSeeAllInvisible, "isSeeAllInvisible");
            sparseArray.put(BR.isSeeAllVisible, "isSeeAllVisible");
            sparseArray.put(BR.isSelectAllChecked, "isSelectAllChecked");
            sparseArray.put(BR.isSelected, "isSelected");
            sparseArray.put(BR.isShowOffYourPlaylistMode, "isShowOffYourPlaylistMode");
            sparseArray.put(255, "isSocial");
            sparseArray.put(256, "isSocialEnabled");
            sparseArray.put(BR.isSwipingActionSupported, "isSwipingActionSupported");
            sparseArray.put(BR.isTableTopPosture, "isTableTopPosture");
            sparseArray.put(BR.isTabletPortrait, "isTabletPortrait");
            sparseArray.put(BR.isTitleEditable, "isTitleEditable");
            sparseArray.put(BR.isTitleVisible, "isTitleVisible");
            sparseArray.put(BR.isTrackActionVisible, "isTrackActionVisible");
            sparseArray.put(BR.isUberHeader, "isUberHeader");
            sparseArray.put(BR.isUsedInSwipingLists, "isUsedInSwipingLists");
            sparseArray.put(BR.itemChecked, "itemChecked");
            sparseArray.put(BR.label, Constants.ScionAnalytics.PARAM_LABEL);
            sparseArray.put(BR.labelColor, "labelColor");
            sparseArray.put(BR.labelViews, "labelViews");
            sparseArray.put(BR.likeCount, "likeCount");
            sparseArray.put(BR.likeEnabled, "likeEnabled");
            sparseArray.put(BR.likeState, "likeState");
            sparseArray.put(BR.lineSpacing, "lineSpacing");
            sparseArray.put(BR.lineText, "lineText");
            sparseArray.put(BR.lines, "lines");
            sparseArray.put(BR.live, "live");
            sparseArray.put(BR.loaderMessage, "loaderMessage");
            sparseArray.put(BR.loading, "loading");
            sparseArray.put(BR.lyrics, "lyrics");
            sparseArray.put(BR.lyricsButtonOnClickListener, "lyricsButtonOnClickListener");
            sparseArray.put(BR.margin, "margin");
            sparseArray.put(BR.marginTop, "marginTop");
            sparseArray.put(BR.maskCornerRadiusBottom, "maskCornerRadiusBottom");
            sparseArray.put(BR.maskCornerRadiusTop, "maskCornerRadiusTop");
            sparseArray.put(BR.maskResource, "maskResource");
            sparseArray.put(BR.maskShapeAppearanceOverlayResource, "maskShapeAppearanceOverlayResource");
            sparseArray.put(BR.maxLevelText, "maxLevelText");
            sparseArray.put(BR.memoryUsageString, "memoryUsageString");
            sparseArray.put(BR.menuAction, "menuAction");
            sparseArray.put(BR.menuIcon, "menuIcon");
            sparseArray.put(BR.menuItem, "menuItem");
            sparseArray.put(BR.message, "message");
            sparseArray.put(BR.minHeightCollapsingToolbar, "minHeightCollapsingToolbar");
            sparseArray.put(BR.minLevelText, "minLevelText");
            sparseArray.put(BR.moduleFcKind, "moduleFcKind");
            sparseArray.put(BR.month, "month");
            sparseArray.put(BR.monthTextColor, "monthTextColor");
            sparseArray.put(BR.navBarHeight, "navBarHeight");
            sparseArray.put(BR.navTabsHeight, "navTabsHeight");
            sparseArray.put(BR.needsInputCode, "needsInputCode");
            sparseArray.put(BR.negativeOptionDrawable, "negativeOptionDrawable");
            sparseArray.put(BR.networkBadgeUrl, "networkBadgeUrl");
            sparseArray.put(BR.networkBadgeVisible, "networkBadgeVisible");
            sparseArray.put(BR.nonProfileFollowButtonText, "nonProfileFollowButtonText");
            sparseArray.put(BR.normalScale, "normalScale");
            sparseArray.put(BR.notes, BaseProfileEpoxyController.ABOUT_SECTION_IMPRESSION_METRIC_ID);
            sparseArray.put(BR.nrPlayShareParticipants, "nrPlayShareParticipants");
            sparseArray.put(BR.nrPlayShareParticipantsText, "nrPlayShareParticipantsText");
            sparseArray.put(BR.numOfItems, "numOfItems");
            sparseArray.put(BR.numberSongs, "numberSongs");
            sparseArray.put(BR.offline, "offline");
            sparseArray.put(BR.onClickListener, "onClickListener");
            sparseArray.put(BR.onHeaderClickListener, "onHeaderClickListener");
            sparseArray.put(BR.outOfSync, "outOfSync");
            sparseArray.put(BR.outlineResource, "outlineResource");
            sparseArray.put(315, "overlayStyle");
            sparseArray.put(316, "pageLauncherButtonColorStates");
            sparseArray.put(317, "pageMessage");
            sparseArray.put(318, "pageTitle");
            sparseArray.put(319, "page_header");
            sparseArray.put(320, "persistentId");
            sparseArray.put(321, "pinnedItems");
            sparseArray.put(322, "pinnedStartIndex");
            sparseArray.put(323, "placeholderId");
            sparseArray.put(324, "playButtonTint");
            sparseArray.put(325, "playShareHostDeviceName");
            sparseArray.put(326, "playbackState");
            sparseArray.put(327, "playerAutoplayState");
            sparseArray.put(328, "playerRepeatModeState");
            sparseArray.put(329, "playerShuffleState");
            sparseArray.put(330, "playerState");
            sparseArray.put(331, "playlistCollaborator");
            sparseArray.put(332, "playlistName");
            sparseArray.put(BR.pointerCenterX, "pointerCenterX");
            sparseArray.put(BR.pointerHeight, "pointerHeight");
            sparseArray.put(BR.popular, "popular");
            sparseArray.put(336, "position");
            sparseArray.put(337, "positiveOptionDrawable");
            sparseArray.put(338, "previewProgress");
            sparseArray.put(339, "profileAttributesList");
            sparseArray.put(340, "profileImage");
            sparseArray.put(341, "profileImageUrl");
            sparseArray.put(BR.profileUserName, "profileUserName");
            sparseArray.put(BR.progress, "progress");
            sparseArray.put(BR.progressContentItem, "progressContentItem");
            sparseArray.put(345, "promptMessage");
            sparseArray.put(BR.querySummarizationLink, "querySummarizationLink");
            sparseArray.put(347, "querySummarizationSource");
            sparseArray.put(BR.querySummarizationText, "querySummarizationText");
            sparseArray.put(BR.querySummarizationTitle, "querySummarizationTitle");
            sparseArray.put(BR.queueItem, "queueItem");
            sparseArray.put(BR.radioLikeState, "radioLikeState");
            sparseArray.put(BR.reaction, "reaction");
            sparseArray.put(353, "reactionBackground");
            sparseArray.put(354, "reactionSliceBackground");
            sparseArray.put(355, "reactionStringTop");
            sparseArray.put(356, "reactionsNumber");
            sparseArray.put(BR.recyclerViewPool, "recyclerViewPool");
            sparseArray.put(BR.releaseDate, "releaseDate");
            sparseArray.put(BR.removeThreeDotsIcon, "removeThreeDotsIcon");
            sparseArray.put(BR.repeatActionAllowed, "repeatActionAllowed");
            sparseArray.put(BR.retryClickListener, "retryClickListener");
            sparseArray.put(BR.reverseFollowState, "reverseFollowState");
            sparseArray.put(BR.rootPaddingTop, "rootPaddingTop");
            sparseArray.put(BR.rtlMirror, "rtlMirror");
            sparseArray.put(BR.screenshots, "screenshots");
            sparseArray.put(BR.searchHint, "searchHint");
            sparseArray.put(367, "searchTileViews");
            sparseArray.put(368, "secondaryImageUrl");
            sparseArray.put(BR.secondaryLabelColor, "secondaryLabelColor");
            sparseArray.put(BR.secondarySubTitle, "secondarySubTitle");
            sparseArray.put(BR.secondarySubtitle, "secondarySubtitle");
            sparseArray.put(BR.section, "section");
            sparseArray.put(BR.seekBarChangeListener, "seekBarChangeListener");
            sparseArray.put(BR.seekBarHorizontalPadding, "seekBarHorizontalPadding");
            sparseArray.put(BR.seekable, "seekable");
            sparseArray.put(BR.seeking, "seeking");
            sparseArray.put(BR.shareCount, "shareCount");
            sparseArray.put(BR.sharedPlaylist, "sharedPlaylist");
            sparseArray.put(BR.sharingCharLimit, "sharingCharLimit");
            sparseArray.put(BR.showBottomMargin, "showBottomMargin");
            sparseArray.put(BR.showButton, "showButton");
            sparseArray.put(382, "showButtons");
            sparseArray.put(383, "showCloseButton");
            sparseArray.put(BR.showDescription, "showDescription");
            sparseArray.put(385, "showDivider");
            sparseArray.put(386, "showFollowButton");
            sparseArray.put(387, "showHost");
            sparseArray.put(388, "showLogo");
            sparseArray.put(389, "showMemoryUsagePrefValue");
            sparseArray.put(BR.showMoreOptionsButton, "showMoreOptionsButton");
            sparseArray.put(391, "showProviderName");
            sparseArray.put(BR.showProviderVisibility, "showProviderVisibility");
            sparseArray.put(BR.showShareButtons, "showShareButtons");
            sparseArray.put(394, "showTitle");
            sparseArray.put(BR.showcaseFootnote, "showcaseFootnote");
            sparseArray.put(BR.showcaseFootnoteVisibility, "showcaseFootnoteVisibility");
            sparseArray.put(BR.showcaseTimeCaption, "showcaseTimeCaption");
            sparseArray.put(BR.shuffleActionAllowed, "shuffleActionAllowed");
            sparseArray.put(BR.sideImage, "sideImage");
            sparseArray.put(BR.sidePadding, "sidePadding");
            sparseArray.put(401, "skipPadding");
            sparseArray.put(402, "skipStation");
            sparseArray.put(BR.skipTopPadding, "skipTopPadding");
            sparseArray.put(404, "socialProfileFollowStatus");
            sparseArray.put(405, "socialProfileId");
            sparseArray.put(BR.softKeyboardHeight, "softKeyboardHeight");
            sparseArray.put(407, "songDuration");
            sparseArray.put(BR.sortOrdering, "sortOrdering");
            sparseArray.put(BR.sourceData, "sourceData");
            sparseArray.put(410, "spacerPaddingBottom");
            sparseArray.put(BR.spotlightSubtitle, "spotlightSubtitle");
            sparseArray.put(BR.spotlightTitle, "spotlightTitle");
            sparseArray.put(BR.startMargin, "startMargin");
            sparseArray.put(BR.startTime, "startTime");
            sparseArray.put(BR.stationProviderName, "stationProviderName");
            sparseArray.put(BR.stationSubTitle, "stationSubTitle");
            sparseArray.put(BR.stationTitle, "stationTitle");
            sparseArray.put(BR.statusBarHeight, "statusBarHeight");
            sparseArray.put(BR.statusMessage, "statusMessage");
            sparseArray.put(BR.structureController, "structureController");
            sparseArray.put(BR.subImageUrl, "subImageUrl");
            sparseArray.put(BR.subText, "subText");
            sparseArray.put(BR.subTitle, "subTitle");
            sparseArray.put(BR.subtitle, "subtitle");
            sparseArray.put(BR.subtitle2, "subtitle2");
            sparseArray.put(BR.subtitleResId, "subtitleResId");
            sparseArray.put(BR.subtitleVisibility, "subtitleVisibility");
            sparseArray.put(BR.symbolImageRes, "symbolImageRes");
            sparseArray.put(BR.tagline, "tagline");
            sparseArray.put(BR.text, MimeTypes.BASE_TYPE_TEXT);
            sparseArray.put(BR.textColor, "textColor");
            sparseArray.put(BR.textColorOverride, "textColorOverride");
            sparseArray.put(BR.thumbnailBGColor, "thumbnailBGColor");
            sparseArray.put(BR.thumbnailImageUrl, "thumbnailImageUrl");
            sparseArray.put(BR.tileBG, "tileBG");
            sparseArray.put(BR.tileDescription, "tileDescription");
            sparseArray.put(BR.tileTitle, "tileTitle");
            sparseArray.put(BR.tileUrl, "tileUrl");
            sparseArray.put(BR.tilesPerRow, "tilesPerRow");
            sparseArray.put(BR.timeCaption, "timeCaption");
            sparseArray.put(BR.title, "title");
            sparseArray.put(BR.titleExistsInImage, "titleExistsInImage");
            sparseArray.put(BR.titleResId, "titleResId");
            sparseArray.put(BR.topBody, "topBody");
            sparseArray.put(BR.topImage, "topImage");
            sparseArray.put(BR.topPadding, "topPadding");
            sparseArray.put(BR.topTitle, "topTitle");
            sparseArray.put(BR.totalTime, "totalTime");
            sparseArray.put(BR.totalTimeFormatted, "totalTimeFormatted");
            sparseArray.put(BR.trackProfileOwner, "trackProfileOwner");
            sparseArray.put(BR.tracklistGradientVisible, "tracklistGradientVisible");
            sparseArray.put(BR.translation, "translation");
            sparseArray.put(BR.transportButtonColorStates, "transportButtonColorStates");
            sparseArray.put(BR.upcomingTime, "upcomingTime");
            sparseArray.put(BR.upsellTitle, "upsellTitle");
            sparseArray.put(BR.useBigFont, "useBigFont");
            sparseArray.put(BR.useKnockout, "useKnockout");
            sparseArray.put(BR.useWidePointer, "useWidePointer");
            sparseArray.put(BR.userName, "userName");
            sparseArray.put(BR.videoAssetUrl, "videoAssetUrl");
            sparseArray.put(BR.warningMessage, "warningMessage");
            sparseArray.put(BR.widthPercent, "widthPercent");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final HashMap<String, Integer> f37956a;

        static {
            HashMap<String, Integer> map = new HashMap<>(524);
            f37956a = map;
            Integer numValueOf = Integer.valueOf(R.layout.about_paragraph_horizontal);
            HashMap<String, Integer> map2 = f37956a;
            A.c.e(map2, "layout/about_paragraph_horizontal_0", numValueOf, R.layout.about_paragraph_vertical, "layout/about_paragraph_vertical_0");
            A.b.f(R.layout.action_banner, map2, "layout/action_banner_0", R.layout.action_sheet, "layout/action_sheet_0");
            A.b.f(R.layout.action_sheet_header, map2, "layout/action_sheet_header_0", R.layout.actionsheet_dialog_recyclerview_fragment, "layout/actionsheet_dialog_recyclerview_fragment_0");
            A.b.f(R.layout.activity_account, map2, "layout/activity_account_0", R.layout.activity_account_notifications, "layout/activity_account_notifications_0");
            A.b.f(R.layout.activity_account_settings_subscription, map2, "layout/activity_account_settings_subscription_0", R.layout.activity_add_family_member, "layout/activity_add_family_member_0");
            A.b.f(R.layout.activity_child_account_birthday, map2, "layout/activity_child_account_birthday_0", R.layout.activity_child_account_email, "layout/activity_child_account_email_0");
            A.b.f(R.layout.activity_child_account_name, map2, "layout/activity_child_account_name_0", R.layout.activity_child_account_password, "layout/activity_child_account_password_0");
            A.b.f(R.layout.activity_child_account_questions, map2, "layout/activity_child_account_questions_0", R.layout.activity_child_account_start, "layout/activity_child_account_start_0");
            A.b.f(R.layout.activity_child_ask_buy, map2, "layout/activity_child_ask_buy_0", R.layout.activity_child_terms_conditions, "layout/activity_child_terms_conditions_0");
            A.b.f(R.layout.activity_family_invite, map2, "layout/activity_family_invite_0", R.layout.activity_familymembers_info, "layout/activity_familymembers_info_0");
            A.b.f(R.layout.activity_full_screen_video, map2, "layout/activity_full_screen_video_0", R.layout.activity_grid, "layout/activity_grid_0");
            A.b.f(R.layout.activity_icloud_cvv, map2, "layout/activity_icloud_cvv_0", R.layout.activity_icloud_invitation_options, "layout/activity_icloud_invitation_options_0");
            A.b.f(R.layout.activity_icloudmember_enter_password, map2, "layout/activity_icloudmember_enter_password_0", R.layout.activity_import_contacts_layout, "layout-w400dp/activity_import_contacts_layout_0");
            Integer numValueOf2 = Integer.valueOf(R.layout.activity_library);
            map2.put("layout/activity_library_0", numValueOf2);
            map2.put("layout-sw600dp/activity_library_0", numValueOf2);
            Integer numValueOf3 = Integer.valueOf(R.layout.activity_main);
            map2.put("layout/activity_main_0", numValueOf3);
            A.c.e(map2, "layout-w600dp/activity_main_0", numValueOf3, R.layout.activity_main_content_layout, "layout/activity_main_content_layout_0");
            A.b.f(R.layout.activity_multiroom, map2, "layout/activity_multiroom_0", R.layout.activity_notifications_upsell, "layout/activity_notifications_upsell_0");
            A.b.f(R.layout.activity_offboarded_notifications, map2, "layout/activity_offboarded_notifications_0", R.layout.activity_room_new, "layout/activity_room_new_0");
            A.b.f(R.layout.activity_setup_family, map2, "layout/activity_setup_family_0", R.layout.activity_show_library_details, "layout/activity_show_library_details_0");
            A.b.f(R.layout.activity_social_introduction, map2, "layout/activity_social_introduction_0", R.layout.activity_social_share_playlist, "layout-w400dp/activity_social_share_playlist_0");
            A.b.f(R.layout.activity_sonos_layout, map2, "layout/activity_sonos_layout_0", R.layout.added_music_collection_page_header, "layout/added_music_collection_page_header_0");
            A.b.f(R.layout.album_fragment_main_view, map2, "layout/album_fragment_main_view_0", R.layout.album_page_footer, "layout/album_page_footer_0");
            A.b.f(R.layout.album_recordlabel_view, map2, "layout/album_recordlabel_view_0", R.layout.amf_profile_edit_main, "layout/amf_profile_edit_main_0");
            A.b.f(R.layout.apple_offers, map2, "layout/apple_offers_0", R.layout.apple_offers_headless, "layout/apple_offers_headless_0");
            A.b.f(R.layout.artist_main_about_horizontal, map2, "layout/artist_main_about_horizontal_0", R.layout.artwork_view, "layout/artwork_view_0");
            map2.put("layout/base_profile_main_view_0", Integer.valueOf(R.layout.base_profile_main_view));
            Integer numValueOf4 = Integer.valueOf(R.layout.bottom_navigation);
            map2.put("layout-w600dp-land/bottom_navigation_0", numValueOf4);
            map2.put("layout-w600dp-port/bottom_navigation_0", numValueOf4);
            A.c.e(map2, "layout/bottom_navigation_0", numValueOf4, R.layout.bubble_tip_actionable, "layout/bubble_tip_actionable_0");
            A.b.f(R.layout.bubble_tip_empty, map2, "layout/bubble_tip_empty_0", R.layout.bubble_tip_standard, "layout/bubble_tip_standard_0");
            A.b.f(R.layout.button_a, map2, "layout/button_a_0", R.layout.button_a_inverse, "layout/button_a_inverse_0");
            A.b.f(R.layout.button_a_inverse_subtext, map2, "layout/button_a_inverse_subtext_0", R.layout.button_a_multiroom, "layout/button_a_multiroom_0");
            A.b.f(R.layout.button_add_to_queue, map2, "layout/button_add_to_queue_0", R.layout.button_b, "layout/button_b_0");
            A.b.f(R.layout.button_b_knockout, map2, "layout/button_b_knockout_0", R.layout.button_c, "layout/button_c_0");
            A.b.f(R.layout.button_checkbox, map2, "layout/button_checkbox_0", R.layout.button_group_play_shuffle, "layout/button_group_play_shuffle_0");
            A.b.f(R.layout.button_group_play_shuffle_action_buttons, map2, "layout/button_group_play_shuffle_action_buttons_0", R.layout.button_group_play_shuffle_button_uber_header, "layout/button_group_play_shuffle_button_uber_header_0");
            A.b.f(R.layout.button_group_play_shuffle_buttons, map2, "layout/button_group_play_shuffle_buttons_0", R.layout.button_group_play_shuffle_collection, "layout/button_group_play_shuffle_collection_0");
            A.b.f(R.layout.calendar_badge_extra_small, map2, "layout/calendar_badge_extra_small_0", R.layout.calendar_badge_large, "layout/calendar_badge_large_0");
            A.b.f(R.layout.cancel_all, map2, "layout/cancel_all_0", R.layout.cast_controller_dialog, "layout/cast_controller_dialog_0");
            A.b.f(R.layout.closed_captions_header_item, map2, "layout/closed_captions_header_item_0", R.layout.closed_captions_list_item, "layout/closed_captions_list_item_0");
            A.b.f(R.layout.collab_upsell_insert_approve_collaborator, map2, "layout/collab_upsell_insert_approve_collaborator_0", R.layout.collab_upsell_insert_approve_switch, "layout/collab_upsell_insert_approve_switch_0");
            A.b.f(R.layout.collection_activity, map2, "layout/collection_activity_0", R.layout.collection_listitem_work, "layout/collection_listitem_work_0");
            Integer numValueOf5 = Integer.valueOf(R.layout.collection_notes_dialog);
            map2.put("layout-w600dp/collection_notes_dialog_0", numValueOf5);
            map2.put("layout/collection_notes_dialog_0", numValueOf5);
            A.c.e(map2, "layout/collection_search_layout_0", Integer.valueOf(R.layout.collection_search_layout), R.layout.colors_circles_container, "layout/colors_circles_container_0");
            A.b.f(R.layout.completion_banner, map2, "layout/completion_banner_0", R.layout.concert_layout_item, "layout/concert_layout_item_0");
            A.b.f(R.layout.concerts_tooltip_layout, map2, "layout/concerts_tooltip_layout_0", R.layout.connect_content_type_a, "layout/connect_content_type_a_0");
            A.b.f(R.layout.connect_content_type_b, map2, "layout/connect_content_type_b_0", R.layout.connect_content_type_c_e, "layout/connect_content_type_c_e_0");
            A.b.f(R.layout.connect_content_type_f, map2, "layout/connect_content_type_f_0", R.layout.connect_content_type_g, "layout/connect_content_type_g_0");
            A.b.f(R.layout.connect_content_type_h, map2, "layout/connect_content_type_h_0", R.layout.connect_detail_page_footer, "layout/connect_detail_page_footer_0");
            A.b.f(R.layout.connect_detail_page_layout, map2, "layout/connect_detail_page_layout_0", R.layout.connect_footer_a, "layout/connect_footer_a_0");
            A.b.f(R.layout.connect_header, map2, "layout/connect_header_0", R.layout.connect_list_a, "layout/connect_list_a_0");
            A.b.f(R.layout.connect_post, map2, "layout/connect_post_0", R.layout.connect_post_detail_view, "layout/connect_post_detail_view_0");
            A.b.f(R.layout.constraint_player_media_controls, map2, "layout/constraint_player_media_controls_0", R.layout.container_bottom_searching_more_animation, "layout/container_bottom_searching_more_animation_0");
            A.b.f(R.layout.container_no_search_results, map2, "layout/container_no_search_results_0", R.layout.content_based_linked_header, "layout/content_based_linked_header_0");
            A.b.f(R.layout.content_layout_library_section, map2, "layout/content_layout_library_section_0", R.layout.content_layout_search2_results, "layout/content_layout_search2_results_0");
            A.b.f(R.layout.cover_expression_holder, map2, "layout/cover_expression_holder_0", R.layout.credits_lyrics_button, "layout/credits_lyrics_button_0");
            A.b.f(R.layout.credits_section, map2, "layout/credits_section_0", R.layout.credits_section_item, "layout/credits_section_item_0");
            A.b.f(R.layout.dialog_quality_disclosure, map2, "layout/dialog_quality_disclosure_0", R.layout.divider_line, "layout/divider_line_0");
            A.b.f(R.layout.download_progress_button, map2, "layout/download_progress_button_0", R.layout.downloaded_content_page, "layout/downloaded_content_page_0");
            A.b.f(R.layout.drawer_nav_footer_active_account_monogram, map2, "layout/drawer_nav_footer_active_account_monogram_0", R.layout.drawer_nav_footer_active_account_profile_image, "layout/drawer_nav_footer_active_account_profile_image_0");
            A.b.f(R.layout.drawer_nav_footer_sign_in, map2, "layout/drawer_nav_footer_sign_in_0", R.layout.drawer_nav_header, "layout/drawer_nav_header_0");
            A.b.f(R.layout.edit_playlist_artwork_viewpager, map2, "layout/edit_playlist_artwork_viewpager_0", R.layout.emoji_key, "layout/emoji_key_0");
            A.b.f(R.layout.emoji_subgroup_title, map2, "layout/emoji_subgroup_title_0", R.layout.emojibar_emoji_item, "layout/emojibar_emoji_item_0");
            A.b.f(R.layout.emojicategories_fragment, map2, "layout/emojicategories_fragment_0", R.layout.emojikeyboard_layout, "layout/emojikeyboard_layout_0");
            A.b.f(R.layout.emojikeyboard_search, map2, "layout/emojikeyboard_search_0", R.layout.empty_large_list_item, "layout/empty_large_list_item_0");
            A.b.f(R.layout.empty_layout, map2, "layout/empty_layout_0", R.layout.empty_upnext_message, "layout/empty_upnext_message_0");
            A.b.f(R.layout.entitled_upcoming_badge, map2, "layout/entitled_upcoming_badge_0", R.layout.episodes_swiping_grid, "layout/episodes_swiping_grid_0");
            map2.put("layout/epoxy_layout_collection_page_footer_0", Integer.valueOf(R.layout.epoxy_layout_collection_page_footer));
            Integer numValueOf6 = Integer.valueOf(R.layout.epoxy_layout_collection_page_header);
            map2.put("layout/epoxy_layout_collection_page_header_0", numValueOf6);
            A.c.e(map2, "layout-w600dp/epoxy_layout_collection_page_header_0", numValueOf6, R.layout.epoxy_layout_collection_page_uber_header, "layout/epoxy_layout_collection_page_uber_header_0");
            A.b.f(R.layout.epoxy_layout_small_list_f_item, map2, "layout/epoxy_layout_small_list_f_item_0", R.layout.epoxy_link_block_multiroom, "layout/epoxy_link_block_multiroom_0");
            A.b.f(R.layout.epoxy_recyclerview_layout, map2, "layout/epoxy_recyclerview_layout_0", R.layout.error_page, "layout/error_page_0");
            A.b.f(R.layout.family_member_details_fragment, map2, "layout/family_member_details_fragment_0", R.layout.favorite_container_empty_message, "layout/favorite_container_empty_message_0");
            A.b.f(R.layout.feature_b, map2, "layout/feature_b_0", R.layout.feature_b_vertical, "layout/feature_b_vertical_0");
            A.b.f(R.layout.feature_j, map2, "layout/feature_j_0", R.layout.feature_list_b, "layout/feature_list_b_0");
            A.b.f(R.layout.fragment_account, map2, "layout/fragment_account_0", R.layout.fragment_amplify_code_loading, "layout/fragment_amplify_code_loading_0");
            A.b.f(R.layout.fragment_amplify_code_loading_with_code_input, map2, "layout/fragment_amplify_code_loading_with_code_input_0", R.layout.fragment_amplify_dialog_error, "layout/fragment_amplify_dialog_error_0");
            A.b.f(R.layout.fragment_amplify_redeem_code, map2, "layout/fragment_amplify_redeem_code_0", R.layout.fragment_base_media_api_room, "layout/fragment_base_media_api_room_0");
            A.b.f(R.layout.fragment_base_show_library_details, map2, "layout/fragment_base_show_library_details_0", R.layout.fragment_dialog_host, "layout/fragment_dialog_host_0");
            A.b.f(R.layout.fragment_downloading, map2, "layout/fragment_downloading_0", R.layout.fragment_edit_playlist, "layout/fragment_edit_playlist_0");
            map2.put("layout/fragment_edit_profile_settings_0", Integer.valueOf(R.layout.fragment_edit_profile_settings));
            Integer numValueOf7 = Integer.valueOf(R.layout.fragment_global_search);
            map2.put("layout/fragment_global_search_0", numValueOf7);
            A.c.e(map2, "layout-sw600dp/fragment_global_search_0", numValueOf7, R.layout.fragment_grouping, "layout/fragment_grouping_0");
            A.b.f(R.layout.fragment_landing_search, map2, "layout/fragment_landing_search_0", R.layout.fragment_library_edit, "layout/fragment_library_edit_0");
            A.b.f(R.layout.fragment_library_recycler, map2, "layout/fragment_library_recycler_0", R.layout.fragment_library_tabbed, "layout/fragment_library_tabbed_0");
            A.b.f(R.layout.fragment_library_upsell, map2, "layout/fragment_library_upsell_0", R.layout.fragment_listen_now, "layout/fragment_listen_now_0");
            A.b.f(R.layout.fragment_manage_collaborators, map2, "layout/fragment_manage_collaborators_0", R.layout.fragment_manage_download_content, "layout/fragment_manage_download_content_0");
            Integer numValueOf8 = Integer.valueOf(R.layout.fragment_music_content);
            map2.put("layout/fragment_music_content_0", numValueOf8);
            map2.put("layout-w600dp/fragment_music_content_0", numValueOf8);
            A.c.e(map2, "layout/fragment_nav_host_container_0", Integer.valueOf(R.layout.fragment_nav_host_container), R.layout.fragment_notifications_settings, "layout/fragment_notifications_settings_0");
            A.b.f(R.layout.fragment_player_lyrics_sheet, map2, "layout/fragment_player_lyrics_sheet_0", R.layout.fragment_player_main, "layout/fragment_player_main_0");
            A.b.f(R.layout.fragment_player_queue_sheet, map2, "layout/fragment_player_queue_sheet_0", R.layout.fragment_popup_dynamic_content_layout, "layout/fragment_popup_dynamic_content_layout_0");
            A.b.f(R.layout.fragment_qrcode, map2, "layout/fragment_qrcode_0", R.layout.fragment_radio, "layout/fragment_radio_0");
            map2.put("layout/fragment_reactions_viewpager_0", Integer.valueOf(R.layout.fragment_reactions_viewpager));
            Integer numValueOf9 = Integer.valueOf(R.layout.fragment_search);
            map2.put("layout/fragment_search_0", numValueOf9);
            A.c.e(map2, "layout-sw600dp/fragment_search_0", numValueOf9, R.layout.fragment_search2_view_pager, "layout/fragment_search2_view_pager_0");
            Integer numValueOf10 = Integer.valueOf(R.layout.fragment_search_library);
            map2.put("layout-sw600dp/fragment_search_library_0", numValueOf10);
            map2.put("layout/fragment_search_library_0", numValueOf10);
            A.c.e(map2, "layout/fragment_select_playlist_0", Integer.valueOf(R.layout.fragment_select_playlist), R.layout.fragment_share_action_sheet, "layout/fragment_share_action_sheet_0");
            A.b.f(R.layout.fragment_share_lyrics_action_sheet, map2, "layout/fragment_share_lyrics_action_sheet_0", R.layout.fragment_shareoption_sheet, "layout/fragment_shareoption_sheet_0");
            A.b.f(R.layout.fragment_signin, map2, "layout/fragment_signin_0", R.layout.fragment_social_onboarding, "layout/fragment_social_onboarding_0");
            A.b.f(R.layout.fragment_static_lyrics, map2, "layout/fragment_static_lyrics_0", R.layout.fragment_suggested_picker, "layout/fragment_suggested_picker_0");
            A.b.f(R.layout.fragment_user_follow, map2, "layout/fragment_user_follow_0", R.layout.fragment_user_follow_recommendation, "layout/fragment_user_follow_recommendation_0");
            A.b.f(R.layout.gift_card_redeem_dialog_fragment, map2, "layout/gift_card_redeem_dialog_fragment_0", R.layout.glide_upsell, "layout/glide_upsell_0");
            A.b.f(R.layout.grid_a_c, map2, "layout/grid_a_c_0", R.layout.grid_b, "layout/grid_b_0");
            A.b.f(R.layout.grid_b_square, map2, "layout/grid_b_square_0", R.layout.grid_d, "layout/grid_d_0");
            A.b.f(R.layout.grid_d2, map2, "layout/grid_d2_0", R.layout.grouping_view_fragment, "layout/grouping_view_fragment_0");
            A.b.f(R.layout.header_a_large_list_a, map2, "layout/header_a_large_list_a_0", R.layout.header_a_large_list_d_room, "layout/header_a_large_list_d_room_0");
            A.b.f(R.layout.header_a_multiroom_default_tablet, map2, "layout/header_a_multiroom_default_tablet_0", R.layout.header_a_multiroom_exclusive_tablet, "layout/header_a_multiroom_exclusive_tablet_0");
            A.b.f(R.layout.header_a_multiroom_grid_tablet, map2, "layout/header_a_multiroom_grid_tablet_0", R.layout.header_a_multiroom_spotlight_tablet, "layout/header_a_multiroom_spotlight_tablet_0");
            A.b.f(R.layout.header_a_stacked_grid_a, map2, "layout/header_a_stacked_grid_a_0", R.layout.header_a_swiping_grid_a, "layout/header_a_swiping_grid_a_0");
            A.b.f(R.layout.header_a_swiping_grid_b, map2, "layout/header_a_swiping_grid_b_0", R.layout.header_a_swiping_grid_b_square, "layout/header_a_swiping_grid_b_square_0");
            A.b.f(R.layout.header_a_swiping_grid_c_video, map2, "layout/header_a_swiping_grid_c_video_0", R.layout.header_a_swiping_grid_radio_recent, "layout/header_a_swiping_grid_radio_recent_0");
            A.b.f(R.layout.header_b2_swiping_grid_c, map2, "layout/header_b2_swiping_grid_c_0", R.layout.header_b_artwork, "layout/header_b_artwork_0");
            A.b.f(R.layout.header_b_common, map2, "layout/header_b_common_0", R.layout.header_page_b_artwork, "layout/header_page_b_artwork_0");
            A.b.f(R.layout.header_page_b_common, map2, "layout/header_page_b_common_0", R.layout.header_page_c_a, "layout/header_page_c_a_0");
            map2.put("layout/header_page_d_0", Integer.valueOf(R.layout.header_page_d));
            Integer numValueOf11 = Integer.valueOf(R.layout.header_page_e);
            map2.put("layout/header_page_e_0", numValueOf11);
            map2.put("layout-w600dp/header_page_e_0", numValueOf11);
            Integer numValueOf12 = Integer.valueOf(R.layout.header_page_f);
            map2.put("layout/header_page_f_0", numValueOf12);
            A.c.e(map2, "layout-w600dp/header_page_f_0", numValueOf12, R.layout.header_page_h_param_basic_types, "layout/header_page_h_param_basic_types_0");
            A.b.f(R.layout.header_page_uber, map2, "layout/header_page_uber_0", R.layout.header_queue_autoplay, "layout/header_queue_autoplay_0");
            A.b.f(R.layout.header_queue_history, map2, "layout/header_queue_history_0", R.layout.header_queue_section, "layout/header_queue_section_0");
            A.b.f(R.layout.header_queue_up_next, map2, "layout/header_queue_up_next_0", R.layout.header_section_a, "layout/header_section_a_0");
            A.b.f(R.layout.header_section_a_library, map2, "layout/header_section_a_library_0", R.layout.header_section_a_listen_now, "layout/header_section_a_listen_now_0");
            A.b.f(R.layout.header_section_a_recently_searched, map2, "layout/header_section_a_recently_searched_0", R.layout.header_section_a_shows, "layout/header_section_a_shows_0");
            A.b.f(R.layout.header_section_b, map2, "layout/header_section_b_0", R.layout.header_section_b2, "layout/header_section_b2_0");
            A.b.f(R.layout.header_section_e, map2, "layout/header_section_e_0", R.layout.header_section_e2, "layout/header_section_e2_0");
            A.b.f(R.layout.header_section_e3, map2, "layout/header_section_e3_0", R.layout.header_section_multiroom, "layout/header_section_multiroom_0");
            A.b.f(R.layout.header_social_onboarding, map2, "layout/header_social_onboarding_0", R.layout.header_swiping_button_b, "layout/header_swiping_button_b_0");
            A.b.f(R.layout.header_swiping_grid_multiroom, map2, "layout/header_swiping_grid_multiroom_0", R.layout.inapp_banner, "layout/inapp_banner_0");
            A.b.f(R.layout.insert_light_identity_layout, map2, "layout/insert_light_identity_layout_0", R.layout.instagram_background, "layout/instagram_background_0");
            A.b.f(R.layout.instagram_lyrics_sticker, map2, "layout/instagram_lyrics_sticker_0", R.layout.instagram_sticker, "layout/instagram_sticker_0");
            A.b.f(R.layout.item_find_contacts, map2, "layout/item_find_contacts_0", R.layout.item_player_action_sheet, "layout/item_player_action_sheet_0");
            A.b.f(R.layout.item_preference_title_description, map2, "layout/item_preference_title_description_0", R.layout.item_preference_user_profile, "layout/item_preference_user_profile_0");
            A.b.f(R.layout.item_share_playlist, map2, "layout/item_share_playlist_0", R.layout.item_sharing_option, "layout/item_sharing_option_0");
            A.b.f(R.layout.item_sort_submenu, map2, "layout/item_sort_submenu_0", R.layout.large_link_list, "layout/large_link_list_0");
            A.b.f(R.layout.large_list_a, map2, "layout/large_list_a_0", R.layout.large_list_a_item, "layout/large_list_a_item_0");
            A.b.f(R.layout.large_list_a_item_library, map2, "layout/large_list_a_item_library_0", R.layout.large_list_b_item, "layout/large_list_b_item_0");
            A.b.f(R.layout.large_list_c2_item, map2, "layout/large_list_c2_item_0", R.layout.large_list_c_item, "layout/large_list_c_item_0");
            A.b.f(R.layout.large_list_d2_station, map2, "layout/large_list_d2_station_0", R.layout.large_list_d2_station_param_basic_types, "layout/large_list_d2_station_param_basic_types_0");
            A.b.f(R.layout.large_list_d3, map2, "layout/large_list_d3_0", R.layout.large_list_d_artist_multiroom, "layout/large_list_d_artist_multiroom_0");
            A.b.f(R.layout.large_list_d_multiroom, map2, "layout/large_list_d_multiroom_0", R.layout.large_list_d_room, "layout/large_list_d_room_0");
            A.b.f(R.layout.large_list_e_item, map2, "layout/large_list_e_item_0", R.layout.large_list_item, "layout/large_list_item_0");
            A.b.f(R.layout.layout_create_new_playlist_button, map2, "layout/layout_create_new_playlist_button_0", R.layout.layout_currently_playing_header, "layout/layout_currently_playing_header_0");
            A.b.f(R.layout.layout_player_button, map2, "layout/layout_player_button_0", R.layout.layout_player_buttons, "layout/layout_player_buttons_0");
            A.b.f(R.layout.layout_upsell, map2, "layout/layout_upsell_0", R.layout.library_artist_details_with_no_content, "layout/library_artist_details_with_no_content_0");
            A.b.f(R.layout.library_button_b, map2, "layout/library_button_b_0", R.layout.library_detail_page, "layout/library_detail_page_0");
            Integer numValueOf13 = Integer.valueOf(R.layout.library_details_header);
            map2.put("layout/library_details_header_0", numValueOf13);
            map2.put("layout-sw600dp/library_details_header_0", numValueOf13);
            A.c.e(map2, "layout/library_details_page_fragment_0", Integer.valueOf(R.layout.library_details_page_fragment), R.layout.library_details_search_bar, "layout/library_details_search_bar_0");
            Integer numValueOf14 = Integer.valueOf(R.layout.library_main);
            map2.put("layout/library_main_0", numValueOf14);
            map2.put("layout-w600dp/library_main_0", numValueOf14);
            A.c.e(map2, "layout/library_search_layout_0", Integer.valueOf(R.layout.library_search_layout), R.layout.library_update_banner, "layout/library_update_banner_0");
            A.b.f(R.layout.library_update_banner_basic_param_types, map2, "layout/library_update_banner_basic_param_types_0", R.layout.link_block_multiroom, "layout/link_block_multiroom_0");
            A.b.f(R.layout.link_item_param_basic_types, map2, "layout/link_item_param_basic_types_0", R.layout.list_item_actionsheet, "layout/list_item_actionsheet_0");
            A.b.f(R.layout.list_item_actionsheet_title, map2, "layout/list_item_actionsheet_title_0", R.layout.list_item_collab_invitee, "layout/list_item_collab_invitee_0");
            A.b.f(R.layout.list_item_collaborator, map2, "layout/list_item_collaborator_0", R.layout.list_item_collaborator_reaction, "layout/list_item_collaborator_reaction_0");
            A.b.f(R.layout.list_item_reactions_summary, map2, "layout/list_item_reactions_summary_0", R.layout.listen_now_page_header_c2_profile, "layout/listen_now_page_header_c2_profile_0");
            A.b.f(R.layout.listitem_manage_sub, map2, "layout/listitem_manage_sub_0", R.layout.live_radio_showcase_header, "layout/live_radio_showcase_header_0");
            A.b.f(R.layout.live_radio_tile, map2, "layout/live_radio_tile_0", R.layout.live_vertical_space, "layout/live_vertical_space_0");
            A.b.f(R.layout.lyrics_bg_translation_line_karaoke, map2, "layout/lyrics_bg_translation_line_karaoke_0", R.layout.lyrics_body, "layout/lyrics_body_0");
            A.b.f(R.layout.lyrics_error, map2, "layout/lyrics_error_0", R.layout.lyrics_header, "layout/lyrics_header_0");
            A.b.f(R.layout.lyrics_karaoke_non_breaking_span, map2, "layout/lyrics_karaoke_non_breaking_span_0", R.layout.lyrics_line, "layout/lyrics_line_0");
            A.b.f(R.layout.lyrics_line_instrumental, map2, "layout/lyrics_line_instrumental_0", R.layout.lyrics_line_karaoke, "layout/lyrics_line_karaoke_0");
            A.b.f(R.layout.lyrics_line_static, map2, "layout/lyrics_line_static_0", R.layout.lyrics_line_static_writers_credits, "layout/lyrics_line_static_writers_credits_0");
            A.b.f(R.layout.lyrics_line_writers_credits, map2, "layout/lyrics_line_writers_credits_0", R.layout.lyrics_pronunciation_mixed_rtl_ltr, "layout/lyrics_pronunciation_mixed_rtl_ltr_0");
            A.b.f(R.layout.lyrics_pronunciation_vertical_group, map2, "layout/lyrics_pronunciation_vertical_group_0", R.layout.lyrics_report_concern, "layout/lyrics_report_concern_0");
            A.b.f(R.layout.lyrics_translation_line_karaoke, map2, "layout/lyrics_translation_line_karaoke_0", R.layout.lyrics_word_karaoke, "layout/lyrics_word_karaoke_0");
            A.b.f(R.layout.lyrics_word_karaoke_bg, map2, "layout/lyrics_word_karaoke_bg_0", R.layout.lyrics_word_pronunciation, "layout/lyrics_word_pronunciation_0");
            A.b.f(R.layout.lyrics_word_pronunciation_bg, map2, "layout/lyrics_word_pronunciation_bg_0", R.layout.manage_collab_header, "layout/manage_collab_header_0");
            A.b.f(R.layout.manage_collab_subheader, map2, "layout/manage_collab_subheader_0", R.layout.medium_list_c3_item, "layout/medium_list_c3_item_0");
            A.b.f(R.layout.medium_list_item, map2, "layout/medium_list_item_0", R.layout.menu_item_lyrics_translations, "layout/menu_item_lyrics_translations_0");
            Integer numValueOf15 = Integer.valueOf(R.layout.mini_player);
            map2.put("layout-w675dp/mini_player_0", numValueOf15);
            map2.put("layout/mini_player_0", numValueOf15);
            map2.put("layout-w735dp/mini_player_0", numValueOf15);
            A.c.e(map2, "layout-w830dp/mini_player_0", numValueOf15, R.layout.mli_page_layout, "layout/mli_page_layout_0");
            A.b.f(R.layout.mli_pw_alert, map2, "layout/mli_pw_alert_0", R.layout.more_emojis_button, "layout/more_emojis_button_0");
            Integer numValueOf16 = Integer.valueOf(R.layout.multiply_radio_showcase);
            map2.put("layout/multiply_radio_showcase_0", numValueOf16);
            map2.put("layout-w600dp/multiply_radio_showcase_0", numValueOf16);
            A.c.e(map2, "layout/multiply_radio_showcase_param_basic_types_0", Integer.valueOf(R.layout.multiply_radio_showcase_param_basic_types), R.layout.music_grid, "layout/music_grid_0");
            A.b.f(R.layout.music_player, map2, "layout/music_player_0", R.layout.music_player, "layout-w600dp/music_player_0");
            A.b.f(R.layout.new_fragment_player_queue_view, map2, "layout/new_fragment_player_queue_view_0", R.layout.new_playlist_add_music, "layout/new_playlist_add_music_0");
            A.b.f(R.layout.new_playlist_header, map2, "layout/new_playlist_header_0", R.layout.new_row_linked_header, "layout/new_row_linked_header_0");
            A.b.f(R.layout.new_row_linked_header_concert, map2, "layout/new_row_linked_header_concert_0", R.layout.new_row_linked_header_non_container, "layout/new_row_linked_header_non_container_0");
            A.b.f(R.layout.nowplaying_emoji_button, map2, "layout/nowplaying_emoji_button_0", R.layout.number_of_song_indicator, "layout/number_of_song_indicator_0");
            A.b.f(R.layout.offer_item, map2, "layout/offer_item_0", R.layout.offers_footer, "layout/offers_footer_0");
            A.b.f(R.layout.offers_header, map2, "layout/offers_header_0", R.layout.offline_banner, "layout/offline_banner_0");
            A.b.f(R.layout.onboard_search_artist_layout, map2, "layout/onboard_search_artist_layout_0", R.layout.onboarding_header_b, "layout/onboarding_header_b_0");
            A.b.f(R.layout.onboarding_list_e, map2, "layout/onboarding_list_e_0", R.layout.option_button_blur, "layout/option_button_blur_0");
            A.b.f(R.layout.paragraph_a2, map2, "layout/paragraph_a2_0", R.layout.paragraph_a2_body, "layout-land/paragraph_a2_body_0");
            A.b.f(R.layout.paragraph_a2_body, map2, "layout/paragraph_a2_body_0", R.layout.paragraph_a2_body_layout, "layout/paragraph_a2_body_layout_0");
            A.b.f(R.layout.paragraph_a2_description, map2, "layout/paragraph_a2_description_0", R.layout.paragraph_a2_description_layout, "layout/paragraph_a2_description_layout_0");
            A.b.f(R.layout.paragraph_a2_horizontal_layout, map2, "layout/paragraph_a2_horizontal_layout_0", R.layout.paragraph_a2_layout, "layout/paragraph_a2_layout_0");
            A.b.f(R.layout.paragraph_a_layout, map2, "layout/paragraph_a_layout_0", R.layout.paragraph_b2_layout, "layout/paragraph_b2_layout_0");
            A.b.f(R.layout.paragraph_b_layout, map2, "layout/paragraph_b_layout_0", R.layout.paragraph_b_layout_multiroom, "layout/paragraph_b_layout_multiroom_0");
            A.b.f(R.layout.paragraph_c_layout, map2, "layout/paragraph_c_layout_0", R.layout.player, "layout/player_0");
            A.b.f(R.layout.player_live_radio_seek_bar, map2, "layout/player_live_radio_seek_bar_0", R.layout.player_progress_seek_bar, "layout/player_progress_seek_bar_0");
            A.b.f(R.layout.playlist_custom_photo_holder, map2, "layout/playlist_custom_photo_holder_0", R.layout.playlist_fragment_main_view, "layout/playlist_fragment_main_view_0");
            A.b.f(R.layout.playlist_page_footer, map2, "layout/playlist_page_footer_0", R.layout.popup_menu_lyrics_translations, "layout/popup_menu_lyrics_translations_0");
            A.b.f(R.layout.power_swoosh_container_a, map2, "layout/power_swoosh_container_a_0", R.layout.power_swoosh_container_b, "layout/power_swoosh_container_b_0");
            A.b.f(R.layout.product_header_audio_badges, map2, "layout-w600dp/product_header_audio_badges_0", R.layout.product_header_audio_badges, "layout/product_header_audio_badges_0");
            A.b.f(R.layout.profile_list_item, map2, "layout/profile_list_item_0", R.layout.profile_list_item_with_margins, "layout/profile_list_item_with_margins_0");
            A.b.f(R.layout.progress_banner, map2, "layout/progress_banner_0", R.layout.query_summarization_search_layout, "layout/query_summarization_search_layout_0");
            A.b.f(R.layout.recently_searched_fragment, map2, "layout/recently_searched_fragment_0", R.layout.recommended_song, "layout/recommended_song_0");
            A.b.f(R.layout.repeat_mode_indicator_message, map2, "layout/repeat_mode_indicator_message_0", R.layout.replay_page_layout, "layout-w720dp/replay_page_layout_0");
            A.b.f(R.layout.replay_page_layout, map2, "layout/replay_page_layout_0", R.layout.room_artist_list_item, "layout/room_artist_list_item_0");
            A.b.f(R.layout.room_large_list_d2_station_param_basic_types, map2, "layout-w600dp/room_large_list_d2_station_param_basic_types_0", R.layout.room_large_list_d2_station_param_basic_types, "layout/room_large_list_d2_station_param_basic_types_0");
            A.b.f(R.layout.room_swiping_chart_list_a2, map2, "layout/room_swiping_chart_list_a2_0", R.layout.room_swiping_chart_list_a2, "layout-w600dp/room_swiping_chart_list_a2_0");
            A.b.f(R.layout.search_custom_no_content_available, map2, "layout/search_custom_no_content_available_0", R.layout.search_landing_row, "layout/search_landing_row_0");
            A.b.f(R.layout.search_landing_tile, map2, "layout/search_landing_tile_0", R.layout.search_layout, "layout/search_layout_0");
            A.b.f(R.layout.search_list_a, map2, "layout/search_list_a_0", R.layout.search_list_a_item, "layout/search_list_a_item_0");
            A.b.f(R.layout.search_list_hint, map2, "layout/search_list_hint_0", R.layout.search_offline_layout, "layout/search_offline_layout_0");
            A.b.f(R.layout.select_playlist_list_item, map2, "layout/select_playlist_list_item_0", R.layout.settings_fragment, "layout/settings_fragment_0");
            A.b.f(R.layout.settings_sub_page, map2, "layout/settings_sub_page_0", R.layout.share_action_sheet_header, "layout/share_action_sheet_header_0");
            A.b.f(R.layout.share_lyrics_line, map2, "layout-v28/share_lyrics_line_0", R.layout.share_lyrics_line_overlay, "layout/share_lyrics_line_overlay_0");
            A.b.f(R.layout.shareplay_session_manager_fragment_layout, map2, "layout/shareplay_session_manager_fragment_layout_0", R.layout.shareplay_session_manager_list_item, "layout/shareplay_session_manager_list_item_0");
            A.b.f(R.layout.show_library_detail_page, map2, "layout/show_library_detail_page_0", R.layout.showcase, "layout/showcase_0");
            A.b.f(R.layout.showcase_hero_list_view, map2, "layout/showcase_hero_list_view_0", R.layout.showcase_param_basic_types, "layout/showcase_param_basic_types_0");
            A.b.f(R.layout.showcase_swiping_grid, map2, "layout/showcase_swiping_grid_0", R.layout.shows_bookmark_bar, "layout/shows_bookmark_bar_0");
            A.b.f(R.layout.shows_header_page_bottom, map2, "layout/shows_header_page_bottom_0", R.layout.shows_item, "layout/shows_item_0");
            A.b.f(R.layout.shows_list, map2, "layout/shows_list_0", R.layout.shows_main_layout, "layout/shows_main_layout_0");
            A.b.f(R.layout.shuffle_all, map2, "layout/shuffle_all_0", R.layout.simple_center_title, "layout/simple_center_title_0");
            A.b.f(R.layout.sleep_timer_dialog_fragment, map2, "layout/sleep_timer_dialog_fragment_0", R.layout.small_list_app_grid, "layout/small_list_app_grid_0");
            A.b.f(R.layout.small_list_app_grid_spacer, map2, "layout/small_list_app_grid_spacer_0", R.layout.small_list_c_item, "layout/small_list_c_item_0");
            A.b.f(R.layout.small_list_d_history_item, map2, "layout/small_list_d_history_item_0", R.layout.small_list_d_item, "layout/small_list_d_item_0");
            A.b.f(R.layout.small_list_d_item, map2, "layout-w600dp/small_list_d_item_0", R.layout.small_list_d_item_collection, "layout/small_list_d_item_collection_0");
            A.b.f(R.layout.small_list_d_item_collection, map2, "layout-w600dp/small_list_d_item_collection_0", R.layout.small_list_d_item_download, "layout/small_list_d_item_download_0");
            A.b.f(R.layout.small_list_d_item_end, map2, "layout-w600dp/small_list_d_item_end_0", R.layout.small_list_d_item_end, "layout-w834dp/small_list_d_item_end_0");
            A.b.f(R.layout.small_list_d_item_extra_padding, map2, "layout/small_list_d_item_extra_padding_0", R.layout.small_list_d_mid, "layout-w834dp/small_list_d_mid_0");
            A.b.f(R.layout.small_list_d_mid, map2, "layout-w600dp/small_list_d_mid_0", R.layout.small_list_d_mid_collection, "layout-w600dp/small_list_d_mid_collection_0");
            A.b.f(R.layout.small_list_d_start, map2, "layout-w600dp/small_list_d_start_0", R.layout.small_list_d_start_collection, "layout-w600dp/small_list_d_start_collection_0");
            A.b.f(R.layout.small_list_d_upnext_item, map2, "layout/small_list_d_upnext_item_0", R.layout.small_list_d_upnext_shareplay_item, "layout/small_list_d_upnext_shareplay_item_0");
            A.b.f(R.layout.small_list_e_item, map2, "layout/small_list_e_item_0", R.layout.small_list_f_item, "layout/small_list_f_item_0");
            A.b.f(R.layout.small_list_footer_item, map2, "layout/small_list_footer_item_0", R.layout.small_list_h_item, "layout/small_list_h_item_0");
            A.b.f(R.layout.small_list_h_item_centered, map2, "layout/small_list_h_item_centered_0", R.layout.small_list_item_no_artwork, "layout/small_list_item_no_artwork_0");
            A.b.f(R.layout.small_switch, map2, "layout/small_switch_0", R.layout.social_badges, "layout/social_badges_0");
            A.b.f(R.layout.social_network_item, map2, "layout/social_network_item_0", R.layout.social_profile_cta, "layout/social_profile_cta_0");
            A.b.f(R.layout.social_swiping_grid_item, map2, "layout/social_swiping_grid_item_0", R.layout.song_credits_fragment, "layout/song_credits_fragment_0");
            A.b.f(R.layout.song_credits_page_header, map2, "layout-sw600dp/song_credits_page_header_0", R.layout.song_credits_page_header, "layout/song_credits_page_header_0");
            A.b.f(R.layout.spacer_upnext_last_item, map2, "layout/spacer_upnext_last_item_0", R.layout.stack_feature_b_vertical, "layout/stack_feature_b_vertical_0");
            A.b.f(R.layout.stacked_grid_b, map2, "layout/stacked_grid_b_0", R.layout.stacked_grid_f, "layout/stacked_grid_f_0");
            A.b.f(R.layout.stacked_grid_f4, map2, "layout/stacked_grid_f4_0", R.layout.stacked_grid_f_video, "layout/stacked_grid_f_video_0");
            A.b.f(R.layout.stacked_reactions, map2, "layout/stacked_reactions_0", R.layout.store_page_layout, "layout/store_page_layout_0");
            A.b.f(R.layout.subheader_with_button, map2, "layout/subheader_with_button_0", R.layout.subscription_upsell_button, "layout/subscription_upsell_button_0");
            A.b.f(R.layout.suggested_songs_bottom_background, map2, "layout/suggested_songs_bottom_background_0", R.layout.suggested_songs_picker_swoosh_header, "layout/suggested_songs_picker_swoosh_header_0");
            A.b.f(R.layout.super_hero_container_a, map2, "layout/super_hero_container_a_0", R.layout.swiping_chart_a2_b, "layout/swiping_chart_a2_b_0");
            A.b.f(R.layout.swiping_chart_expanded, map2, "layout/swiping_chart_expanded_0", R.layout.swiping_chart_item_a2, "layout/swiping_chart_item_a2_0");
            A.b.f(R.layout.swiping_chart_list_a2, map2, "layout/swiping_chart_list_a2_0", R.layout.swiping_download_progress_button, "layout/swiping_download_progress_button_0");
            A.b.f(R.layout.swiping_feature_a_c, map2, "layout/swiping_feature_a_c_0", R.layout.swiping_feature_b, "layout/swiping_feature_b_0");
            A.b.f(R.layout.swiping_feature_b_catalog, map2, "layout/swiping_feature_b_catalog_0", R.layout.swiping_feature_b_j, "layout/swiping_feature_b_j_0");
            A.b.f(R.layout.swiping_feature_d, map2, "layout/swiping_feature_d_0", R.layout.swiping_grid_a_c, "layout/swiping_grid_a_c_0");
            A.b.f(R.layout.swiping_grid_a_catalog_only, map2, "layout/swiping_grid_a_catalog_only_0", R.layout.swiping_grid_a_standard, "layout/swiping_grid_a_standard_0");
            A.b.f(R.layout.swiping_grid_b_multiroom, map2, "layout/swiping_grid_b_multiroom_0", R.layout.swiping_grid_b_standard, "layout/swiping_grid_b_standard_0");
            A.b.f(R.layout.swiping_grid_d, map2, "layout/swiping_grid_d_0", R.layout.swiping_grid_e, "layout/swiping_grid_e_0");
            A.b.f(R.layout.swiping_grid_e7, map2, "layout/swiping_grid_e7_0", R.layout.swiping_grid_expanded, "layout/swiping_grid_expanded_0");
            A.b.f(R.layout.swiping_grid_l_friend, map2, "layout/swiping_grid_l_friend_0", R.layout.swiping_grid_social_profile, "layout/swiping_grid_social_profile_0");
            A.b.f(R.layout.swiping_large_list_d_multiroom, map2, "layout/swiping_large_list_d_multiroom_0", R.layout.swiping_large_list_d_multiroom_spotlight_video, "layout/swiping_large_list_d_multiroom_spotlight_video_0");
            A.b.f(R.layout.swiping_list_feature, map2, "layout/swiping_list_feature_0", R.layout.swiping_multiroom_feature_b, "layout/swiping_multiroom_feature_b_0");
            A.b.f(R.layout.swiping_view_page_header_action_button, map2, "layout/swiping_view_page_header_action_button_0", R.layout.swiping_view_track_action_button, "layout/swiping_view_track_action_button_0");
            A.b.f(R.layout.swiping_view_waiting_ring, map2, "layout/swiping_view_waiting_ring_0", R.layout.swping_large_list_d2_station, "layout/swping_large_list_d2_station_0");
            A.b.f(R.layout.tablet_header_section_b2, map2, "layout/tablet_header_section_b2_0", R.layout.tablet_medium_list_item, "layout/tablet_medium_list_item_0");
            A.b.f(R.layout.text_block_d, map2, "layout/text_block_d_0", R.layout.text_block_d_item, "layout/text_block_d_item_0");
            map2.put("layout/text_block_e_0", Integer.valueOf(R.layout.text_block_e));
            Integer numValueOf17 = Integer.valueOf(R.layout.toolbar_collapsing_actionbar);
            map.put("layout/toolbar_collapsing_actionbar_0", numValueOf17);
            map.put("layout-w600dp/toolbar_collapsing_actionbar_0", numValueOf17);
            A.c.e(map, "layout/toolbar_collapsing_actionbar_with_upsell_0", Integer.valueOf(R.layout.toolbar_collapsing_actionbar_with_upsell), R.layout.unsubscribed_upsell, "layout/unsubscribed_upsell_0");
            A.b.f(R.layout.user_profile_badge, map, "layout/user_profile_badge_0", R.layout.vertical_space, "layout/vertical_space_0");
            A.b.f(R.layout.video_main_layout, map, "layout/video_main_layout_0", R.layout.view_dialog_deauth_social_network, "layout/view_dialog_deauth_social_network_0");
            A.b.f(R.layout.view_divider, map, "layout/view_divider_0", R.layout.view_download_caramella_progress, "layout/view_download_caramella_progress_0");
            A.b.f(R.layout.view_equalizer_band_level_header, map, "layout/view_equalizer_band_level_header_0", R.layout.view_equalizer_band_level_item, "layout/view_equalizer_band_level_item_0");
            A.b.f(R.layout.view_item_download_progress, map, "layout/view_item_download_progress_0", R.layout.view_listen_now_set_up_social_profile_block, "layout/view_listen_now_set_up_social_profile_block_0");
            A.b.f(R.layout.view_loader_include, map, "layout/view_loader_include_0", R.layout.view_motion_container, "layout/view_motion_container_0");
            A.b.f(R.layout.view_page_header_action_button, map, "layout/view_page_header_action_button_0", R.layout.view_search_lyrics_feature, "layout/view_search_lyrics_feature_0");
            A.b.f(R.layout.view_search_lyrics_recently_searched, map, "layout/view_search_lyrics_recently_searched_0", R.layout.view_track_action_button, "layout/view_track_action_button_0");
            A.b.f(R.layout.view_vocal_attenuation, map, "layout/view_vocal_attenuation_0", R.layout.view_waiting_ring, "layout/view_waiting_ring_0");
            A.b.f(R.layout.welcome_contextual_offer, map, "layout/welcome_contextual_offer_0", R.layout.welcome_offer, "layout/welcome_offer_0");
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(494);
        f37954a = sparseIntArray;
        sparseIntArray.put(R.layout.about_paragraph_horizontal, 1);
        sparseIntArray.put(R.layout.about_paragraph_vertical, 2);
        sparseIntArray.put(R.layout.action_banner, 3);
        sparseIntArray.put(R.layout.action_sheet, 4);
        sparseIntArray.put(R.layout.action_sheet_header, 5);
        sparseIntArray.put(R.layout.actionsheet_dialog_recyclerview_fragment, 6);
        sparseIntArray.put(R.layout.activity_account, 7);
        sparseIntArray.put(R.layout.activity_account_notifications, 8);
        sparseIntArray.put(R.layout.activity_account_settings_subscription, 9);
        sparseIntArray.put(R.layout.activity_add_family_member, 10);
        sparseIntArray.put(R.layout.activity_child_account_birthday, 11);
        sparseIntArray.put(R.layout.activity_child_account_email, 12);
        sparseIntArray.put(R.layout.activity_child_account_name, 13);
        sparseIntArray.put(R.layout.activity_child_account_password, 14);
        sparseIntArray.put(R.layout.activity_child_account_questions, 15);
        sparseIntArray.put(R.layout.activity_child_account_start, 16);
        sparseIntArray.put(R.layout.activity_child_ask_buy, 17);
        sparseIntArray.put(R.layout.activity_child_terms_conditions, 18);
        sparseIntArray.put(R.layout.activity_family_invite, 19);
        sparseIntArray.put(R.layout.activity_familymembers_info, 20);
        sparseIntArray.put(R.layout.activity_full_screen_video, 21);
        sparseIntArray.put(R.layout.activity_grid, 22);
        sparseIntArray.put(R.layout.activity_icloud_cvv, 23);
        sparseIntArray.put(R.layout.activity_icloud_invitation_options, 24);
        sparseIntArray.put(R.layout.activity_icloudmember_enter_password, 25);
        sparseIntArray.put(R.layout.activity_import_contacts_layout, 26);
        sparseIntArray.put(R.layout.activity_library, 27);
        sparseIntArray.put(R.layout.activity_main, 28);
        sparseIntArray.put(R.layout.activity_main_content_layout, 29);
        sparseIntArray.put(R.layout.activity_multiroom, 30);
        sparseIntArray.put(R.layout.activity_notifications_upsell, 31);
        sparseIntArray.put(R.layout.activity_offboarded_notifications, 32);
        sparseIntArray.put(R.layout.activity_room_new, 33);
        sparseIntArray.put(R.layout.activity_setup_family, 34);
        sparseIntArray.put(R.layout.activity_show_library_details, 35);
        sparseIntArray.put(R.layout.activity_social_introduction, 36);
        sparseIntArray.put(R.layout.activity_social_share_playlist, 37);
        sparseIntArray.put(R.layout.activity_sonos_layout, 38);
        sparseIntArray.put(R.layout.added_music_collection_page_header, 39);
        sparseIntArray.put(R.layout.album_fragment_main_view, 40);
        sparseIntArray.put(R.layout.album_page_footer, 41);
        sparseIntArray.put(R.layout.album_recordlabel_view, 42);
        sparseIntArray.put(R.layout.amf_profile_edit_main, 43);
        sparseIntArray.put(R.layout.apple_offers, 44);
        sparseIntArray.put(R.layout.apple_offers_headless, 45);
        sparseIntArray.put(R.layout.artist_main_about_horizontal, 46);
        sparseIntArray.put(R.layout.artwork_view, 47);
        sparseIntArray.put(R.layout.base_profile_main_view, 48);
        sparseIntArray.put(R.layout.bottom_navigation, 49);
        sparseIntArray.put(R.layout.bubble_tip_actionable, 50);
        sparseIntArray.put(R.layout.bubble_tip_empty, 51);
        sparseIntArray.put(R.layout.bubble_tip_standard, 52);
        sparseIntArray.put(R.layout.button_a, 53);
        sparseIntArray.put(R.layout.button_a_inverse, 54);
        sparseIntArray.put(R.layout.button_a_inverse_subtext, 55);
        sparseIntArray.put(R.layout.button_a_multiroom, 56);
        sparseIntArray.put(R.layout.button_add_to_queue, 57);
        sparseIntArray.put(R.layout.button_b, 58);
        sparseIntArray.put(R.layout.button_b_knockout, 59);
        sparseIntArray.put(R.layout.button_c, 60);
        sparseIntArray.put(R.layout.button_checkbox, 61);
        sparseIntArray.put(R.layout.button_group_play_shuffle, 62);
        sparseIntArray.put(R.layout.button_group_play_shuffle_action_buttons, 63);
        sparseIntArray.put(R.layout.button_group_play_shuffle_button_uber_header, 64);
        sparseIntArray.put(R.layout.button_group_play_shuffle_buttons, 65);
        sparseIntArray.put(R.layout.button_group_play_shuffle_collection, 66);
        sparseIntArray.put(R.layout.calendar_badge_extra_small, 67);
        sparseIntArray.put(R.layout.calendar_badge_large, 68);
        sparseIntArray.put(R.layout.cancel_all, 69);
        sparseIntArray.put(R.layout.cast_controller_dialog, 70);
        sparseIntArray.put(R.layout.closed_captions_header_item, 71);
        sparseIntArray.put(R.layout.closed_captions_list_item, 72);
        sparseIntArray.put(R.layout.collab_upsell_insert_approve_collaborator, 73);
        sparseIntArray.put(R.layout.collab_upsell_insert_approve_switch, 74);
        sparseIntArray.put(R.layout.collection_activity, 75);
        sparseIntArray.put(R.layout.collection_listitem_work, 76);
        sparseIntArray.put(R.layout.collection_notes_dialog, 77);
        sparseIntArray.put(R.layout.collection_search_layout, 78);
        sparseIntArray.put(R.layout.colors_circles_container, 79);
        sparseIntArray.put(R.layout.completion_banner, 80);
        sparseIntArray.put(R.layout.concert_layout_item, 81);
        sparseIntArray.put(R.layout.concerts_tooltip_layout, 82);
        sparseIntArray.put(R.layout.connect_content_type_a, 83);
        sparseIntArray.put(R.layout.connect_content_type_b, 84);
        sparseIntArray.put(R.layout.connect_content_type_c_e, 85);
        sparseIntArray.put(R.layout.connect_content_type_f, 86);
        sparseIntArray.put(R.layout.connect_content_type_g, 87);
        sparseIntArray.put(R.layout.connect_content_type_h, 88);
        sparseIntArray.put(R.layout.connect_detail_page_footer, 89);
        sparseIntArray.put(R.layout.connect_detail_page_layout, 90);
        sparseIntArray.put(R.layout.connect_footer_a, 91);
        sparseIntArray.put(R.layout.connect_header, 92);
        sparseIntArray.put(R.layout.connect_list_a, 93);
        sparseIntArray.put(R.layout.connect_post, 94);
        sparseIntArray.put(R.layout.connect_post_detail_view, 95);
        sparseIntArray.put(R.layout.constraint_player_media_controls, 96);
        sparseIntArray.put(R.layout.container_bottom_searching_more_animation, 97);
        sparseIntArray.put(R.layout.container_no_search_results, 98);
        sparseIntArray.put(R.layout.content_based_linked_header, 99);
        sparseIntArray.put(R.layout.content_layout_library_section, 100);
        sparseIntArray.put(R.layout.content_layout_search2_results, 101);
        sparseIntArray.put(R.layout.cover_expression_holder, 102);
        sparseIntArray.put(R.layout.credits_lyrics_button, 103);
        sparseIntArray.put(R.layout.credits_section, 104);
        sparseIntArray.put(R.layout.credits_section_item, 105);
        sparseIntArray.put(R.layout.dialog_quality_disclosure, 106);
        sparseIntArray.put(R.layout.divider_line, 107);
        sparseIntArray.put(R.layout.download_progress_button, 108);
        sparseIntArray.put(R.layout.downloaded_content_page, 109);
        sparseIntArray.put(R.layout.drawer_nav_footer_active_account_monogram, 110);
        sparseIntArray.put(R.layout.drawer_nav_footer_active_account_profile_image, 111);
        sparseIntArray.put(R.layout.drawer_nav_footer_sign_in, 112);
        sparseIntArray.put(R.layout.drawer_nav_header, 113);
        sparseIntArray.put(R.layout.edit_playlist_artwork_viewpager, 114);
        sparseIntArray.put(R.layout.emoji_key, 115);
        sparseIntArray.put(R.layout.emoji_subgroup_title, BR.displayTextTitle);
        sparseIntArray.put(R.layout.emojibar_emoji_item, BR.downloaded);
        sparseIntArray.put(R.layout.emojicategories_fragment, BR.drawableResId);
        sparseIntArray.put(R.layout.emojikeyboard_layout, BR.duration);
        sparseIntArray.put(R.layout.emojikeyboard_search, 120);
        sparseIntArray.put(R.layout.empty_large_list_item, 121);
        sparseIntArray.put(R.layout.empty_layout, 122);
        sparseIntArray.put(R.layout.empty_upnext_message, BR.elapsedTimeFormatted);
        sparseIntArray.put(R.layout.entitled_upcoming_badge, 124);
        sparseIntArray.put(R.layout.episodes_swiping_grid, 125);
        sparseIntArray.put(R.layout.epoxy_layout_collection_page_footer, 126);
        sparseIntArray.put(R.layout.epoxy_layout_collection_page_header, 127);
        sparseIntArray.put(R.layout.epoxy_layout_collection_page_uber_header, 128);
        sparseIntArray.put(R.layout.epoxy_layout_small_list_f_item, 129);
        sparseIntArray.put(R.layout.epoxy_link_block_multiroom, 130);
        sparseIntArray.put(R.layout.epoxy_recyclerview_layout, 131);
        sparseIntArray.put(R.layout.error_page, 132);
        sparseIntArray.put(R.layout.family_member_details_fragment, BR.errorMode);
        sparseIntArray.put(R.layout.favorite_container_empty_message, 134);
        sparseIntArray.put(R.layout.feature_b, 135);
        sparseIntArray.put(R.layout.feature_b_vertical, BR.explanation);
        sparseIntArray.put(R.layout.feature_j, BR.explicit);
        sparseIntArray.put(R.layout.feature_list_b, 138);
        sparseIntArray.put(R.layout.fragment_account, BR.extendGradientColor);
        sparseIntArray.put(R.layout.fragment_amplify_code_loading, 140);
        sparseIntArray.put(R.layout.fragment_amplify_code_loading_with_code_input, 141);
        sparseIntArray.put(R.layout.fragment_amplify_dialog_error, 142);
        sparseIntArray.put(R.layout.fragment_amplify_redeem_code, 143);
        sparseIntArray.put(R.layout.fragment_base_media_api_room, 144);
        sparseIntArray.put(R.layout.fragment_base_show_library_details, BR.footerAction);
        sparseIntArray.put(R.layout.fragment_dialog_host, BR.footnote);
        sparseIntArray.put(R.layout.fragment_downloading, BR.forceLyricsButtonEnabled);
        sparseIntArray.put(R.layout.fragment_edit_playlist, BR.foregroundDrawable);
        sparseIntArray.put(R.layout.fragment_edit_profile_settings, BR.frequencyTxt);
        sparseIntArray.put(R.layout.fragment_global_search, BR.friendsSetting);
        sparseIntArray.put(R.layout.fragment_grouping, BR.fullName);
        sparseIntArray.put(R.layout.fragment_landing_search, BR.genre);
        sparseIntArray.put(R.layout.fragment_library_edit, BR.gradientColorOverride);
        sparseIntArray.put(R.layout.fragment_library_recycler, BR.hasArtistLink);
        sparseIntArray.put(R.layout.fragment_library_tabbed, BR.hasCollab);
        sparseIntArray.put(R.layout.fragment_library_upsell, BR.hasNext);
        sparseIntArray.put(R.layout.fragment_listen_now, BR.hasOwnerRequestedToFollow);
        sparseIntArray.put(R.layout.fragment_manage_collaborators, BR.hasPrevious);
        sparseIntArray.put(R.layout.fragment_manage_download_content, BR.hasProfile);
        sparseIntArray.put(R.layout.fragment_music_content, BR.hasVariation);
        sparseIntArray.put(R.layout.fragment_nav_host_container, BR.height);
        sparseIntArray.put(R.layout.fragment_notifications_settings, BR.heroArtwork);
        sparseIntArray.put(R.layout.fragment_player_lyrics_sheet, BR.heroBGColor);
        sparseIntArray.put(R.layout.fragment_player_main, BR.heroImageUrl);
        sparseIntArray.put(R.layout.fragment_player_queue_sheet, BR.heroOverlayDesc);
        sparseIntArray.put(R.layout.fragment_popup_dynamic_content_layout, BR.heroOverlayTitle);
        sparseIntArray.put(R.layout.fragment_qrcode, BR.hiddenOnSocialProfile);
        sparseIntArray.put(R.layout.fragment_radio, BR.hideDescription);
        sparseIntArray.put(R.layout.fragment_reactions_viewpager, BR.hideDivider);
        sparseIntArray.put(R.layout.fragment_search, BR.hideEllipse);
        sparseIntArray.put(R.layout.fragment_search2_view_pager, BR.hideEndMargin);
        sparseIntArray.put(R.layout.fragment_search_library, 172);
        sparseIntArray.put(R.layout.fragment_select_playlist, BR.hideSchedule);
        sparseIntArray.put(R.layout.fragment_share_action_sheet, BR.hideSeparator);
        sparseIntArray.put(R.layout.fragment_share_lyrics_action_sheet, BR.hideSeparatorItemAtPosition);
        sparseIntArray.put(R.layout.fragment_shareoption_sheet, BR.hideTitle);
        sparseIntArray.put(R.layout.fragment_signin, BR.highlightScale);
        sparseIntArray.put(R.layout.fragment_social_onboarding, BR.highlighted);
        sparseIntArray.put(R.layout.fragment_static_lyrics, BR.hometown);
        sparseIntArray.put(R.layout.fragment_suggested_picker, BR.horizontalMargin);
        sparseIntArray.put(R.layout.fragment_user_follow, BR.horizontalMarginOverride);
        sparseIntArray.put(R.layout.fragment_user_follow_recommendation, BR.horizontalPadding);
        sparseIntArray.put(R.layout.gift_card_redeem_dialog_fragment, BR.horizontalPaddingOverride);
        sparseIntArray.put(R.layout.glide_upsell, BR.icon);
        sparseIntArray.put(R.layout.grid_a_c, BR.iconDrawable);
        sparseIntArray.put(R.layout.grid_b, BR.imageAspectRatio);
        sparseIntArray.put(R.layout.grid_b_square, BR.imageHeight);
        sparseIntArray.put(R.layout.grid_d, 188);
        sparseIntArray.put(R.layout.grid_d2, 189);
        sparseIntArray.put(R.layout.grouping_view_fragment, BR.imageUrl);
        sparseIntArray.put(R.layout.header_a_large_list_a, BR.imageUrls);
        sparseIntArray.put(R.layout.header_a_large_list_d_room, 192);
        sparseIntArray.put(R.layout.header_a_multiroom_default_tablet, BR.imageWidth);
        sparseIntArray.put(R.layout.header_a_multiroom_exclusive_tablet, BR.impressionIds);
        sparseIntArray.put(R.layout.header_a_multiroom_grid_tablet, BR.inLibrary);
        sparseIntArray.put(R.layout.header_a_multiroom_spotlight_tablet, BR.includedLayoutMargins);
        sparseIntArray.put(R.layout.header_a_stacked_grid_a, BR.indicatorColor);
        sparseIntArray.put(R.layout.header_a_swiping_grid_a, BR.initials);
        sparseIntArray.put(R.layout.header_a_swiping_grid_b, BR.invitee_first_name);
        sparseIntArray.put(R.layout.header_a_swiping_grid_b_square, 200);
        sparseIntArray.put(R.layout.header_a_swiping_grid_c_video, BR.inviter_email_id);
        sparseIntArray.put(R.layout.header_a_swiping_grid_radio_recent, BR.isActionDisabled);
        sparseIntArray.put(R.layout.header_b2_swiping_grid_c, BR.isActionModeActive);
        sparseIntArray.put(R.layout.header_b_artwork, BR.isActivated);
        sparseIntArray.put(R.layout.header_b_common, BR.isAddMusicMode);
        sparseIntArray.put(R.layout.header_page_b_artwork, BR.isAvailable);
        sparseIntArray.put(R.layout.header_page_b_common, 207);
        sparseIntArray.put(R.layout.header_page_c_a, BR.isButtonEnabled);
        sparseIntArray.put(R.layout.header_page_d, BR.isCloudIdUniversal);
        sparseIntArray.put(R.layout.header_page_e, BR.isCollaborative);
        sparseIntArray.put(R.layout.header_page_f, BR.isDarkArtwork);
        sparseIntArray.put(R.layout.header_page_h_param_basic_types, BR.isDarkBG);
        sparseIntArray.put(R.layout.header_page_uber, BR.isDarkBackground);
        sparseIntArray.put(R.layout.header_queue_autoplay, BR.isDescriptionEnabled);
        sparseIntArray.put(R.layout.header_queue_history, BR.isDescriptionVisible);
        sparseIntArray.put(R.layout.header_queue_section, BR.isDigitalMaster);
        sparseIntArray.put(R.layout.header_queue_up_next, BR.isDividerVisible);
        sparseIntArray.put(R.layout.header_section_a, BR.isDownloading);
        sparseIntArray.put(R.layout.header_section_a_library, 219);
        sparseIntArray.put(R.layout.header_section_a_listen_now, BR.isEnabled);
        sparseIntArray.put(R.layout.header_section_a_recently_searched, BR.isExpanded);
        sparseIntArray.put(R.layout.header_section_a_shows, BR.isExplanationVisible);
        sparseIntArray.put(R.layout.header_section_b, BR.isExplicit);
        sparseIntArray.put(R.layout.header_section_b2, 224);
        sparseIntArray.put(R.layout.header_section_e, BR.isFirst);
        sparseIntArray.put(R.layout.header_section_e2, BR.isFloatingSearchBarHidden);
        sparseIntArray.put(R.layout.header_section_e3, BR.isFollowButtonInactive);
        sparseIntArray.put(R.layout.header_section_multiroom, BR.isGreyedOut);
        sparseIntArray.put(R.layout.header_social_onboarding, BR.isGroup);
        sparseIntArray.put(R.layout.header_swiping_button_b, BR.isHidden);
        sparseIntArray.put(R.layout.header_swiping_grid_multiroom, BR.isInUberHeader);
        sparseIntArray.put(R.layout.inapp_banner, BR.isInitialized);
        sparseIntArray.put(R.layout.insert_light_identity_layout, BR.isItemSelected);
        sparseIntArray.put(R.layout.instagram_background, BR.isLast);
        sparseIntArray.put(R.layout.instagram_lyrics_sticker, BR.isLaunchAsLibraryItem);
        sparseIntArray.put(R.layout.instagram_sticker, BR.isLive);
        sparseIntArray.put(R.layout.item_find_contacts, BR.isLoading);
        sparseIntArray.put(R.layout.item_player_action_sheet, BR.isLyricRtl);
        sparseIntArray.put(R.layout.item_preference_title_description, BR.isMadeForYou);
        sparseIntArray.put(R.layout.item_preference_user_profile, 240);
        sparseIntArray.put(R.layout.item_share_playlist, BR.isPageHeader);
        sparseIntArray.put(R.layout.item_sharing_option, BR.isPiP);
        sparseIntArray.put(R.layout.item_sort_submenu, BR.isPlayerVisible);
        sparseIntArray.put(R.layout.large_link_list, BR.isPlaying);
        sparseIntArray.put(R.layout.large_list_a, BR.isPlaylist);
        sparseIntArray.put(R.layout.large_list_a_item, BR.isPointerOnTop);
        sparseIntArray.put(R.layout.large_list_a_item_library, BR.isPreviewPlaying);
        sparseIntArray.put(R.layout.large_list_b_item, BR.isProfileEditMode);
        sparseIntArray.put(R.layout.large_list_c2_item, BR.isPronunciationRtl);
        sparseIntArray.put(R.layout.large_list_c_item, BR.isSeeAllInvisible);
        sparseIntArray.put(R.layout.large_list_d2_station, BR.isSeeAllVisible);
        sparseIntArray.put(R.layout.large_list_d2_station_param_basic_types, BR.isSelectAllChecked);
        sparseIntArray.put(R.layout.large_list_d3, BR.isSelected);
        sparseIntArray.put(R.layout.large_list_d_artist_multiroom, BR.isShowOffYourPlaylistMode);
        sparseIntArray.put(R.layout.large_list_d_multiroom, 255);
        sparseIntArray.put(R.layout.large_list_d_room, 256);
        sparseIntArray.put(R.layout.large_list_e_item, BR.isSwipingActionSupported);
        sparseIntArray.put(R.layout.large_list_item, BR.isTableTopPosture);
        sparseIntArray.put(R.layout.layout_create_new_playlist_button, BR.isTabletPortrait);
        sparseIntArray.put(R.layout.layout_currently_playing_header, BR.isTitleEditable);
        sparseIntArray.put(R.layout.layout_player_button, BR.isTitleVisible);
        sparseIntArray.put(R.layout.layout_player_buttons, BR.isTrackActionVisible);
        sparseIntArray.put(R.layout.layout_upsell, BR.isUberHeader);
        sparseIntArray.put(R.layout.library_artist_details_with_no_content, BR.isUsedInSwipingLists);
        sparseIntArray.put(R.layout.library_button_b, BR.itemChecked);
        sparseIntArray.put(R.layout.library_detail_page, BR.label);
        sparseIntArray.put(R.layout.library_details_header, BR.labelColor);
        sparseIntArray.put(R.layout.library_details_page_fragment, BR.labelViews);
        sparseIntArray.put(R.layout.library_details_search_bar, BR.likeCount);
        sparseIntArray.put(R.layout.library_main, BR.likeEnabled);
        sparseIntArray.put(R.layout.library_search_layout, BR.likeState);
        sparseIntArray.put(R.layout.library_update_banner, BR.lineSpacing);
        sparseIntArray.put(R.layout.library_update_banner_basic_param_types, BR.lineText);
        sparseIntArray.put(R.layout.link_block_multiroom, BR.lines);
        sparseIntArray.put(R.layout.link_item_param_basic_types, BR.live);
        sparseIntArray.put(R.layout.list_item_actionsheet, BR.loaderMessage);
        sparseIntArray.put(R.layout.list_item_actionsheet_title, BR.loading);
        sparseIntArray.put(R.layout.list_item_collab_invitee, BR.lyrics);
        sparseIntArray.put(R.layout.list_item_collaborator, BR.lyricsButtonOnClickListener);
        sparseIntArray.put(R.layout.list_item_collaborator_reaction, BR.margin);
        sparseIntArray.put(R.layout.list_item_reactions_summary, BR.marginTop);
        sparseIntArray.put(R.layout.listen_now_page_header_c2_profile, BR.maskCornerRadiusBottom);
        sparseIntArray.put(R.layout.listitem_manage_sub, BR.maskCornerRadiusTop);
        sparseIntArray.put(R.layout.live_radio_showcase_header, BR.maskResource);
        sparseIntArray.put(R.layout.live_radio_tile, BR.maskShapeAppearanceOverlayResource);
        sparseIntArray.put(R.layout.live_vertical_space, BR.maxLevelText);
        sparseIntArray.put(R.layout.lyrics_bg_translation_line_karaoke, BR.memoryUsageString);
        sparseIntArray.put(R.layout.lyrics_body, BR.menuAction);
        sparseIntArray.put(R.layout.lyrics_error, BR.menuIcon);
        sparseIntArray.put(R.layout.lyrics_header, BR.menuItem);
        sparseIntArray.put(R.layout.lyrics_karaoke_non_breaking_span, BR.message);
        sparseIntArray.put(R.layout.lyrics_line, BR.minHeightCollapsingToolbar);
        sparseIntArray.put(R.layout.lyrics_line_instrumental, BR.minLevelText);
        sparseIntArray.put(R.layout.lyrics_line_karaoke, BR.moduleFcKind);
        sparseIntArray.put(R.layout.lyrics_line_static, BR.month);
        sparseIntArray.put(R.layout.lyrics_line_static_writers_credits, BR.monthTextColor);
        sparseIntArray.put(R.layout.lyrics_line_writers_credits, BR.navBarHeight);
        sparseIntArray.put(R.layout.lyrics_pronunciation_mixed_rtl_ltr, BR.navTabsHeight);
        sparseIntArray.put(R.layout.lyrics_pronunciation_vertical_group, BR.needsInputCode);
        sparseIntArray.put(R.layout.lyrics_report_concern, BR.negativeOptionDrawable);
        sparseIntArray.put(R.layout.lyrics_translation_line_karaoke, BR.networkBadgeUrl);
        sparseIntArray.put(R.layout.lyrics_word_karaoke, BR.networkBadgeVisible);
        sparseIntArray.put(R.layout.lyrics_word_karaoke_bg, BR.nonProfileFollowButtonText);
        sparseIntArray.put(R.layout.lyrics_word_pronunciation, BR.normalScale);
        sparseIntArray.put(R.layout.lyrics_word_pronunciation_bg, BR.notes);
        sparseIntArray.put(R.layout.manage_collab_header, BR.nrPlayShareParticipants);
        sparseIntArray.put(R.layout.manage_collab_subheader, BR.nrPlayShareParticipantsText);
        sparseIntArray.put(R.layout.medium_list_c3_item, BR.numOfItems);
        sparseIntArray.put(R.layout.medium_list_item, BR.numberSongs);
        sparseIntArray.put(R.layout.menu_item_lyrics_translations, BR.offline);
        sparseIntArray.put(R.layout.mini_player, BR.onClickListener);
        sparseIntArray.put(R.layout.mli_page_layout, BR.onHeaderClickListener);
        sparseIntArray.put(R.layout.mli_pw_alert, BR.outOfSync);
        sparseIntArray.put(R.layout.more_emojis_button, BR.outlineResource);
        sparseIntArray.put(R.layout.multiply_radio_showcase, 315);
        sparseIntArray.put(R.layout.multiply_radio_showcase_param_basic_types, 316);
        sparseIntArray.put(R.layout.music_grid, 317);
        sparseIntArray.put(R.layout.music_player, 318);
        sparseIntArray.put(R.layout.new_fragment_player_queue_view, 319);
        sparseIntArray.put(R.layout.new_playlist_add_music, 320);
        sparseIntArray.put(R.layout.new_playlist_header, 321);
        sparseIntArray.put(R.layout.new_row_linked_header, 322);
        sparseIntArray.put(R.layout.new_row_linked_header_concert, 323);
        sparseIntArray.put(R.layout.new_row_linked_header_non_container, 324);
        sparseIntArray.put(R.layout.nowplaying_emoji_button, 325);
        sparseIntArray.put(R.layout.number_of_song_indicator, 326);
        sparseIntArray.put(R.layout.offer_item, 327);
        sparseIntArray.put(R.layout.offers_footer, 328);
        sparseIntArray.put(R.layout.offers_header, 329);
        sparseIntArray.put(R.layout.offline_banner, 330);
        sparseIntArray.put(R.layout.onboard_search_artist_layout, 331);
        sparseIntArray.put(R.layout.onboarding_header_b, 332);
        sparseIntArray.put(R.layout.onboarding_list_e, BR.pointerCenterX);
        sparseIntArray.put(R.layout.option_button_blur, BR.pointerHeight);
        sparseIntArray.put(R.layout.paragraph_a2, BR.popular);
        sparseIntArray.put(R.layout.paragraph_a2_body, 336);
        sparseIntArray.put(R.layout.paragraph_a2_body_layout, 337);
        sparseIntArray.put(R.layout.paragraph_a2_description, 338);
        sparseIntArray.put(R.layout.paragraph_a2_description_layout, 339);
        sparseIntArray.put(R.layout.paragraph_a2_horizontal_layout, 340);
        sparseIntArray.put(R.layout.paragraph_a2_layout, 341);
        sparseIntArray.put(R.layout.paragraph_a_layout, BR.profileUserName);
        sparseIntArray.put(R.layout.paragraph_b2_layout, BR.progress);
        sparseIntArray.put(R.layout.paragraph_b_layout, BR.progressContentItem);
        sparseIntArray.put(R.layout.paragraph_b_layout_multiroom, 345);
        sparseIntArray.put(R.layout.paragraph_c_layout, BR.querySummarizationLink);
        sparseIntArray.put(R.layout.player, 347);
        sparseIntArray.put(R.layout.player_live_radio_seek_bar, BR.querySummarizationText);
        sparseIntArray.put(R.layout.player_progress_seek_bar, BR.querySummarizationTitle);
        sparseIntArray.put(R.layout.playlist_custom_photo_holder, BR.queueItem);
        sparseIntArray.put(R.layout.playlist_fragment_main_view, BR.radioLikeState);
        sparseIntArray.put(R.layout.playlist_page_footer, BR.reaction);
        sparseIntArray.put(R.layout.popup_menu_lyrics_translations, 353);
        sparseIntArray.put(R.layout.power_swoosh_container_a, 354);
        sparseIntArray.put(R.layout.power_swoosh_container_b, 355);
        sparseIntArray.put(R.layout.product_header_audio_badges, 356);
        sparseIntArray.put(R.layout.profile_list_item, BR.recyclerViewPool);
        sparseIntArray.put(R.layout.profile_list_item_with_margins, BR.releaseDate);
        sparseIntArray.put(R.layout.progress_banner, BR.removeThreeDotsIcon);
        sparseIntArray.put(R.layout.query_summarization_search_layout, BR.repeatActionAllowed);
        sparseIntArray.put(R.layout.recently_searched_fragment, BR.retryClickListener);
        sparseIntArray.put(R.layout.recommended_song, BR.reverseFollowState);
        sparseIntArray.put(R.layout.repeat_mode_indicator_message, BR.rootPaddingTop);
        sparseIntArray.put(R.layout.replay_page_layout, BR.rtlMirror);
        sparseIntArray.put(R.layout.room_artist_list_item, BR.screenshots);
        sparseIntArray.put(R.layout.room_large_list_d2_station_param_basic_types, BR.searchHint);
        sparseIntArray.put(R.layout.room_swiping_chart_list_a2, 367);
        sparseIntArray.put(R.layout.search_custom_no_content_available, 368);
        sparseIntArray.put(R.layout.search_landing_row, BR.secondaryLabelColor);
        sparseIntArray.put(R.layout.search_landing_tile, BR.secondarySubTitle);
        sparseIntArray.put(R.layout.search_layout, BR.secondarySubtitle);
        sparseIntArray.put(R.layout.search_list_a, BR.section);
        sparseIntArray.put(R.layout.search_list_a_item, BR.seekBarChangeListener);
        sparseIntArray.put(R.layout.search_list_hint, BR.seekBarHorizontalPadding);
        sparseIntArray.put(R.layout.search_offline_layout, BR.seekable);
        sparseIntArray.put(R.layout.select_playlist_list_item, BR.seeking);
        sparseIntArray.put(R.layout.settings_fragment, BR.shareCount);
        sparseIntArray.put(R.layout.settings_sub_page, BR.sharedPlaylist);
        sparseIntArray.put(R.layout.share_action_sheet_header, BR.sharingCharLimit);
        sparseIntArray.put(R.layout.share_lyrics_line, BR.showBottomMargin);
        sparseIntArray.put(R.layout.share_lyrics_line_overlay, BR.showButton);
        sparseIntArray.put(R.layout.shareplay_session_manager_fragment_layout, 382);
        sparseIntArray.put(R.layout.shareplay_session_manager_list_item, 383);
        sparseIntArray.put(R.layout.show_library_detail_page, BR.showDescription);
        sparseIntArray.put(R.layout.showcase, 385);
        sparseIntArray.put(R.layout.showcase_hero_list_view, 386);
        sparseIntArray.put(R.layout.showcase_param_basic_types, 387);
        sparseIntArray.put(R.layout.showcase_swiping_grid, 388);
        sparseIntArray.put(R.layout.shows_bookmark_bar, 389);
        sparseIntArray.put(R.layout.shows_header_page_bottom, BR.showMoreOptionsButton);
        sparseIntArray.put(R.layout.shows_item, 391);
        sparseIntArray.put(R.layout.shows_list, BR.showProviderVisibility);
        sparseIntArray.put(R.layout.shows_main_layout, BR.showShareButtons);
        sparseIntArray.put(R.layout.shuffle_all, 394);
        sparseIntArray.put(R.layout.simple_center_title, BR.showcaseFootnote);
        sparseIntArray.put(R.layout.sleep_timer_dialog_fragment, BR.showcaseFootnoteVisibility);
        sparseIntArray.put(R.layout.small_list_app_grid, BR.showcaseTimeCaption);
        sparseIntArray.put(R.layout.small_list_app_grid_spacer, BR.shuffleActionAllowed);
        sparseIntArray.put(R.layout.small_list_c_item, BR.sideImage);
        sparseIntArray.put(R.layout.small_list_d_history_item, BR.sidePadding);
        sparseIntArray.put(R.layout.small_list_d_item, 401);
        sparseIntArray.put(R.layout.small_list_d_item_collection, 402);
        sparseIntArray.put(R.layout.small_list_d_item_download, BR.skipTopPadding);
        sparseIntArray.put(R.layout.small_list_d_item_end, 404);
        sparseIntArray.put(R.layout.small_list_d_item_extra_padding, 405);
        sparseIntArray.put(R.layout.small_list_d_mid, BR.softKeyboardHeight);
        sparseIntArray.put(R.layout.small_list_d_mid_collection, 407);
        sparseIntArray.put(R.layout.small_list_d_start, BR.sortOrdering);
        sparseIntArray.put(R.layout.small_list_d_start_collection, BR.sourceData);
        sparseIntArray.put(R.layout.small_list_d_upnext_item, 410);
        sparseIntArray.put(R.layout.small_list_d_upnext_shareplay_item, BR.spotlightSubtitle);
        sparseIntArray.put(R.layout.small_list_e_item, BR.spotlightTitle);
        sparseIntArray.put(R.layout.small_list_f_item, BR.startMargin);
        sparseIntArray.put(R.layout.small_list_footer_item, BR.startTime);
        sparseIntArray.put(R.layout.small_list_h_item, BR.stationProviderName);
        sparseIntArray.put(R.layout.small_list_h_item_centered, BR.stationSubTitle);
        sparseIntArray.put(R.layout.small_list_item_no_artwork, BR.stationTitle);
        sparseIntArray.put(R.layout.small_switch, BR.statusBarHeight);
        sparseIntArray.put(R.layout.social_badges, BR.statusMessage);
        sparseIntArray.put(R.layout.social_network_item, BR.structureController);
        sparseIntArray.put(R.layout.social_profile_cta, BR.subImageUrl);
        sparseIntArray.put(R.layout.social_swiping_grid_item, BR.subText);
        sparseIntArray.put(R.layout.song_credits_fragment, BR.subTitle);
        sparseIntArray.put(R.layout.song_credits_page_header, BR.subtitle);
        sparseIntArray.put(R.layout.spacer_upnext_last_item, BR.subtitle2);
        sparseIntArray.put(R.layout.stack_feature_b_vertical, BR.subtitleResId);
        sparseIntArray.put(R.layout.stacked_grid_b, BR.subtitleVisibility);
        sparseIntArray.put(R.layout.stacked_grid_f, BR.symbolImageRes);
        sparseIntArray.put(R.layout.stacked_grid_f4, BR.tagline);
        sparseIntArray.put(R.layout.stacked_grid_f_video, BR.text);
        sparseIntArray.put(R.layout.stacked_reactions, BR.textColor);
        sparseIntArray.put(R.layout.store_page_layout, BR.textColorOverride);
        sparseIntArray.put(R.layout.subheader_with_button, BR.thumbnailBGColor);
        sparseIntArray.put(R.layout.subscription_upsell_button, BR.thumbnailImageUrl);
        sparseIntArray.put(R.layout.suggested_songs_bottom_background, BR.tileBG);
        sparseIntArray.put(R.layout.suggested_songs_picker_swoosh_header, BR.tileDescription);
        sparseIntArray.put(R.layout.super_hero_container_a, BR.tileTitle);
        sparseIntArray.put(R.layout.swiping_chart_a2_b, BR.tileUrl);
        sparseIntArray.put(R.layout.swiping_chart_expanded, BR.tilesPerRow);
        sparseIntArray.put(R.layout.swiping_chart_item_a2, BR.timeCaption);
        sparseIntArray.put(R.layout.swiping_chart_list_a2, BR.title);
        sparseIntArray.put(R.layout.swiping_download_progress_button, BR.titleExistsInImage);
        sparseIntArray.put(R.layout.swiping_feature_a_c, BR.titleResId);
        sparseIntArray.put(R.layout.swiping_feature_b, BR.topBody);
        sparseIntArray.put(R.layout.swiping_feature_b_catalog, BR.topImage);
        sparseIntArray.put(R.layout.swiping_feature_b_j, BR.topPadding);
        sparseIntArray.put(R.layout.swiping_feature_d, BR.topTitle);
        sparseIntArray.put(R.layout.swiping_grid_a_c, BR.totalTime);
        sparseIntArray.put(R.layout.swiping_grid_a_catalog_only, BR.totalTimeFormatted);
        sparseIntArray.put(R.layout.swiping_grid_a_standard, BR.trackProfileOwner);
        sparseIntArray.put(R.layout.swiping_grid_b_multiroom, BR.tracklistGradientVisible);
        sparseIntArray.put(R.layout.swiping_grid_b_standard, BR.translation);
        sparseIntArray.put(R.layout.swiping_grid_d, BR.transportButtonColorStates);
        sparseIntArray.put(R.layout.swiping_grid_e, BR.upcomingTime);
        sparseIntArray.put(R.layout.swiping_grid_e7, BR.upsellTitle);
        sparseIntArray.put(R.layout.swiping_grid_expanded, BR.useBigFont);
        sparseIntArray.put(R.layout.swiping_grid_l_friend, BR.useKnockout);
        sparseIntArray.put(R.layout.swiping_grid_social_profile, BR.useWidePointer);
        sparseIntArray.put(R.layout.swiping_large_list_d_multiroom, BR.userName);
        sparseIntArray.put(R.layout.swiping_large_list_d_multiroom_spotlight_video, BR.videoAssetUrl);
        sparseIntArray.put(R.layout.swiping_list_feature, BR.warningMessage);
        sparseIntArray.put(R.layout.swiping_multiroom_feature_b, BR.widthPercent);
        sparseIntArray.put(R.layout.swiping_view_page_header_action_button, 463);
        sparseIntArray.put(R.layout.swiping_view_track_action_button, 464);
        sparseIntArray.put(R.layout.swiping_view_waiting_ring, 465);
        sparseIntArray.put(R.layout.swping_large_list_d2_station, 466);
        sparseIntArray.put(R.layout.tablet_header_section_b2, 467);
        sparseIntArray.put(R.layout.tablet_medium_list_item, 468);
        sparseIntArray.put(R.layout.text_block_d, 469);
        sparseIntArray.put(R.layout.text_block_d_item, 470);
        sparseIntArray.put(R.layout.text_block_e, 471);
        sparseIntArray.put(R.layout.toolbar_collapsing_actionbar, 472);
        sparseIntArray.put(R.layout.toolbar_collapsing_actionbar_with_upsell, 473);
        sparseIntArray.put(R.layout.unsubscribed_upsell, 474);
        sparseIntArray.put(R.layout.user_profile_badge, 475);
        sparseIntArray.put(R.layout.vertical_space, 476);
        sparseIntArray.put(R.layout.video_main_layout, 477);
        sparseIntArray.put(R.layout.view_dialog_deauth_social_network, 478);
        sparseIntArray.put(R.layout.view_divider, 479);
        sparseIntArray.put(R.layout.view_download_caramella_progress, 480);
        sparseIntArray.put(R.layout.view_equalizer_band_level_header, 481);
        sparseIntArray.put(R.layout.view_equalizer_band_level_item, 482);
        sparseIntArray.put(R.layout.view_item_download_progress, 483);
        sparseIntArray.put(R.layout.view_listen_now_set_up_social_profile_block, 484);
        sparseIntArray.put(R.layout.view_loader_include, 485);
        sparseIntArray.put(R.layout.view_motion_container, 486);
        sparseIntArray.put(R.layout.view_page_header_action_button, 487);
        sparseIntArray.put(R.layout.view_search_lyrics_feature, FcKind.MULTIPLY_RADIO_LIST);
        sparseIntArray.put(R.layout.view_search_lyrics_recently_searched, FcKind.MULTIPLY_RADIO_LIVE_SHOW);
        sparseIntArray.put(R.layout.view_track_action_button, 490);
        sparseIntArray.put(R.layout.view_vocal_attenuation, 491);
        sparseIntArray.put(R.layout.view_waiting_ring, 492);
        sparseIntArray.put(R.layout.welcome_contextual_offer, 493);
        sparseIntArray.put(R.layout.welcome_offer, 494);
    }

    public static ViewDataBinding a(androidx.databinding.f fVar, View view, int i10, Object obj) {
        switch (i10) {
            case 1:
                if ("layout/about_paragraph_horizontal_0".equals(obj)) {
                    return new C5815b(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for about_paragraph_horizontal is invalid. Received: "));
            case 2:
                if ("layout/about_paragraph_vertical_0".equals(obj)) {
                    return new C5849d(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for about_paragraph_vertical is invalid. Received: "));
            case 3:
                if ("layout/action_banner_0".equals(obj)) {
                    return new C5883f(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for action_banner is invalid. Received: "));
            case 4:
                if (!"layout/action_sheet_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for action_sheet is invalid. Received: "));
                }
                Object[] objArrC = ViewDataBinding.C(fVar, view, 8, C5917h.f72493k0, C5917h.f72494l0);
                C5917h c5917h = new C5917h(fVar, view, (LinearLayout) objArrC[6], (LinearLayout) objArrC[1], (Ld) objArrC[2], (Ld) objArrC[3], (ImageView) objArrC[7], (CoordinatorLayout) objArrC[0], (ExclusiveViewPoolEpoxyRecyclerView) objArrC[5], (View) objArrC[4]);
                c5917h.f72495j0 = -1L;
                c5917h.f72391Y.setTag(null);
                Ld ld = c5917h.f72392Z;
                if (ld != null) {
                    ld.l = c5917h;
                }
                Ld ld2 = c5917h.f72393a0;
                if (ld2 != null) {
                    ld2.l = c5917h;
                }
                c5917h.f72395c0.setTag(null);
                view.setTag(R.id.dataBinding, c5917h);
                c5917h.x();
                return c5917h;
            case 5:
                if ("layout/action_sheet_header_0".equals(obj)) {
                    return new C5950j(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for action_sheet_header is invalid. Received: "));
            case 6:
                if (!"layout/actionsheet_dialog_recyclerview_fragment_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for actionsheet_dialog_recyclerview_fragment is invalid. Received: "));
                }
                Object[] objArrC2 = ViewDataBinding.C(fVar, view, 4, null, C5984l.f72823a0);
                C5984l c5984l = new C5984l(fVar, view, (ScrollInterceptingEpoxyRecyclerView) objArrC2[3], (View) objArrC2[1]);
                c5984l.f72824Z = -1L;
                ((ConstraintLayout) objArrC2[0]).setTag(null);
                view.setTag(R.id.dataBinding, c5984l);
                c5984l.x();
                return c5984l;
            case 7:
                if (!"layout/activity_account_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for activity_account is invalid. Received: "));
                }
                Object[] objArrC3 = ViewDataBinding.C(fVar, view, 6, null, C6018n.f73003Z);
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) objArrC3[0];
                C6018n c6018n = new C6018n(fVar, view, coordinatorLayout);
                c6018n.f73004Y = -1L;
                c6018n.f72929X.setTag(null);
                ((FrameLayout) objArrC3[1]).setTag(null);
                view.setTag(R.id.dataBinding, c6018n);
                c6018n.x();
                return c6018n;
            case 8:
                if (!"layout/activity_account_notifications_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for activity_account_notifications is invalid. Received: "));
                }
                Object[] objArrC4 = ViewDataBinding.C(fVar, view, 2, null, null);
                LinearLayout linearLayout = (LinearLayout) objArrC4[1];
                FrameLayout frameLayout = (FrameLayout) objArrC4[0];
                C6052p c6052p = new C6052p(fVar, view, 1);
                c6052p.f73092X = linearLayout;
                c6052p.f73093Y = frameLayout;
                c6052p.f73162b0 = -1L;
                ((LinearLayout) c6052p.f73092X).setTag(null);
                ((FrameLayout) c6052p.f73093Y).setTag(null);
                view.setTag(R.id.dataBinding, c6052p);
                c6052p.x();
                return c6052p;
            case 9:
                if (!"layout/activity_account_settings_subscription_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for activity_account_settings_subscription is invalid. Received: "));
                }
                Object[] objArrC5 = ViewDataBinding.C(fVar, view, 15, p338q8.r.f73331f0, p338q8.r.f73332g0);
                View view2 = (View) objArrC5[3];
                LinearLayout linearLayout2 = (LinearLayout) objArrC5[1];
                FrameLayout frameLayout2 = (FrameLayout) objArrC5[0];
                View view3 = (View) objArrC5[2];
                AbstractC6093r7 abstractC6093r7 = (AbstractC6093r7) objArrC5[4];
                p338q8.r rVar = new p338q8.r(fVar, view, view2, linearLayout2, frameLayout2, view3, abstractC6093r7);
                rVar.f73333e0 = -1L;
                ((LinearLayout) rVar.f73226X).setTag(null);
                ((FrameLayout) rVar.f73231c0).setTag(null);
                AbstractC6093r7 abstractC6093r8 = (AbstractC6093r7) rVar.f73232d0;
                if (abstractC6093r8 != null) {
                    abstractC6093r8.l = rVar;
                }
                view.setTag(R.id.dataBinding, rVar);
                rVar.x();
                return rVar;
            case 10:
                if (!"layout/activity_add_family_member_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for activity_add_family_member is invalid. Received: "));
                }
                Object[] objArrC6 = ViewDataBinding.C(fVar, view, 7, null, C6119t.f73495Z);
                View view4 = (View) objArrC6[3];
                C6119t c6119t = new C6119t(fVar, view, view4);
                c6119t.f73496Y = -1L;
                ((FrameLayout) objArrC6[0]).setTag(null);
                view.setTag(R.id.dataBinding, c6119t);
                c6119t.x();
                return c6119t;
            case 11:
                if (!"layout/activity_child_account_birthday_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for activity_child_account_birthday is invalid. Received: "));
                }
                Object[] objArrC7 = ViewDataBinding.C(fVar, view, 3, null, C6153v.f73668Y);
                C6153v c6153v = new C6153v(fVar, view, 0);
                c6153v.f73669X = -1L;
                ((LinearLayout) objArrC7[0]).setTag(null);
                view.setTag(R.id.dataBinding, c6153v);
                c6153v.x();
                return c6153v;
            case 12:
                if (!"layout/activity_child_account_email_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for activity_child_account_email is invalid. Received: "));
                }
                Object[] objArrC8 = ViewDataBinding.C(fVar, view, 4, null, C6170w.f73725Y);
                C6170w c6170w = new C6170w(fVar, view, 0);
                c6170w.f73726X = -1L;
                ((FrameLayout) objArrC8[0]).setTag(null);
                view.setTag(R.id.dataBinding, c6170w);
                c6170w.x();
                return c6170w;
            case 13:
                if (!"layout/activity_child_account_name_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for activity_child_account_name is invalid. Received: "));
                }
                Object[] objArrC9 = ViewDataBinding.C(fVar, view, 3, null, C6187x.f73811Y);
                C6187x c6187x = new C6187x(fVar, view, 0);
                c6187x.f73812X = -1L;
                ((LinearLayout) objArrC9[0]).setTag(null);
                view.setTag(R.id.dataBinding, c6187x);
                c6187x.x();
                return c6187x;
            case 14:
                if (!"layout/activity_child_account_password_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for activity_child_account_password is invalid. Received: "));
                }
                Object[] objArrC10 = ViewDataBinding.C(fVar, view, 4, null, C6204y.f73891Y);
                C6204y c6204y = new C6204y(fVar, view, 0);
                c6204y.f73892X = -1L;
                ((LinearLayout) objArrC10[0]).setTag(null);
                view.setTag(R.id.dataBinding, c6204y);
                c6204y.x();
                return c6204y;
            case 15:
                if (!"layout/activity_child_account_questions_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for activity_child_account_questions is invalid. Received: "));
                }
                Object[] objArrC11 = ViewDataBinding.C(fVar, view, 3, null, C6221z.f74010Y);
                C6221z c6221z = new C6221z(fVar, view, 0);
                c6221z.f74011X = -1L;
                ((LinearLayout) objArrC11[0]).setTag(null);
                view.setTag(R.id.dataBinding, c6221z);
                c6221z.x();
                return c6221z;
            case 16:
                if (!"layout/activity_child_account_start_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for activity_child_account_start is invalid. Received: "));
                }
                Object[] objArrC12 = ViewDataBinding.C(fVar, view, 2, null, p338q8.A.f69518Y);
                p338q8.A a10 = new p338q8.A(fVar, view, 0);
                a10.f69519X = -1L;
                ((LinearLayout) objArrC12[0]).setTag(null);
                view.setTag(R.id.dataBinding, a10);
                a10.x();
                return a10;
            case 17:
                if ("layout/activity_child_ask_buy_0".equals(obj)) {
                    return new p338q8.C(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for activity_child_ask_buy is invalid. Received: "));
            case 18:
                if ("layout/activity_child_terms_conditions_0".equals(obj)) {
                    return new p338q8.D(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for activity_child_terms_conditions is invalid. Received: "));
            case 19:
                if (!"layout/activity_family_invite_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for activity_family_invite is invalid. Received: "));
                }
                Object[] objArrC13 = ViewDataBinding.C(fVar, view, 6, null, p338q8.E.f69823c0);
                CustomTextView customTextView = (CustomTextView) objArrC13[1];
                p338q8.E e10 = new p338q8.E(fVar, view, 0);
                e10.f73092X = customTextView;
                e10.f69824b0 = -1L;
                ((CustomTextView) e10.f73092X).setTag(null);
                ((FrameLayout) objArrC13[0]).setTag(null);
                view.setTag(R.id.dataBinding, e10);
                e10.x();
                return e10;
            case 20:
                if ("layout/activity_familymembers_info_0".equals(obj)) {
                    return new p338q8.F(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for activity_familymembers_info is invalid. Received: "));
            case 21:
                if (!"layout/activity_full_screen_video_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for activity_full_screen_video is invalid. Received: "));
                }
                Object[] objArrC14 = ViewDataBinding.C(fVar, view, 5, null, p338q8.H.f70059g0);
                p338q8.H h3 = new p338q8.H(fVar, view, (ConstraintLayout) objArrC14[0], (ComposeView) objArrC14[3], (SubtitleView) objArrC14[4], (ConstraintLayout) objArrC14[1], (SurfaceView) objArrC14[2]);
                h3.f70060f0 = -1L;
                h3.f69963X.setTag(null);
                h3.f69964Y.setTag(null);
                h3.f69966a0.setTag(null);
                h3.f69967b0.setTag(null);
                view.setTag(R.id.dataBinding, h3);
                h3.x();
                return h3;
            case 22:
                if ("layout/activity_grid_0".equals(obj)) {
                    return new p338q8.I(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for activity_grid is invalid. Received: "));
            case 23:
                if ("layout/activity_icloud_cvv_0".equals(obj)) {
                    return new p338q8.J(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for activity_icloud_cvv is invalid. Received: "));
            case 24:
                if (!"layout/activity_icloud_invitation_options_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for activity_icloud_invitation_options is invalid. Received: "));
                }
                Object[] objArrC15 = ViewDataBinding.C(fVar, view, 8, null, p338q8.K.f70308Y);
                p338q8.K k10 = new p338q8.K(fVar, view, 0);
                k10.f70309X = -1L;
                ((FrameLayout) objArrC15[0]).setTag(null);
                view.setTag(R.id.dataBinding, k10);
                k10.x();
                return k10;
            case 25:
                if ("layout/activity_icloudmember_enter_password_0".equals(obj)) {
                    return new p338q8.M(fVar, new View[]{view});
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for activity_icloudmember_enter_password is invalid. Received: "));
            case 26:
                if (!"layout-w400dp/activity_import_contacts_layout_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for activity_import_contacts_layout is invalid. Received: "));
                }
                Object[] objArrC16 = ViewDataBinding.C(fVar, view, 11, p338q8.O.f70680c0, p338q8.O.f70681d0);
                p338q8.V0 v9 = (p338q8.V0) objArrC16[4];
                View view5 = (View) objArrC16[3];
                p338q8.O o10 = new p338q8.O(fVar, view, v9, view5);
                o10.f70682b0 = -1L;
                p338q8.V0 v10 = o10.f70610X;
                if (v10 != null) {
                    v10.l = o10;
                }
                ((FrameLayout) objArrC16[0]).setTag(null);
                ((RelativeLayout) objArrC16[1]).setTag(null);
                ((FrameLayout) objArrC16[2]).setTag(null);
                view.setTag(R.id.dataBinding, o10);
                o10.x();
                return o10;
            case 27:
                if ("layout/activity_library_0".equals(obj)) {
                    Object[] objArrC17 = ViewDataBinding.C(fVar, view, 3, null, p338q8.P.f70788Z);
                    CoordinatorLayout coordinatorLayout2 = (CoordinatorLayout) objArrC17[0];
                    p338q8.P p8 = new p338q8.P(fVar, view, coordinatorLayout2);
                    p8.f70789Y = -1L;
                    p8.f72929X.setTag(null);
                    view.setTag(R.id.dataBinding, p8);
                    p8.x();
                    return p8;
                }
                if (!"layout-sw600dp/activity_library_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for activity_library is invalid. Received: "));
                }
                Object[] objArrC18 = ViewDataBinding.C(fVar, view, 3, null, p338q8.Q.f70858Z);
                p338q8.Q q2 = new p338q8.Q(fVar, view, null);
                q2.f70859Y = -1L;
                ((FrameLayout) objArrC18[0]).setTag(null);
                view.setTag(R.id.dataBinding, q2);
                q2.x();
                return q2;
            case 28:
                if (!"layout/activity_main_0".equals(obj)) {
                    if ("layout-w600dp/activity_main_0".equals(obj)) {
                        return new p338q8.U(fVar, view);
                    }
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for activity_main is invalid. Received: "));
                }
                Object[] objArrC19 = ViewDataBinding.C(fVar, view, 6, null, p338q8.T.f71142q0);
                p338q8.T t9 = new p338q8.T(fVar, view, null, (ComposeView) objArrC19[5], null, null, null, null, (View) objArrC19[0], (CustomTextView) objArrC19[2], (Toolbar) objArrC19[1], (FragmentContainerView) objArrC19[3], (ComposeView) objArrC19[4]);
                t9.f71143p0 = -1L;
                t9.f71053d0.setTag(null);
                t9.f71054e0.setTag(null);
                t9.f71055f0.setTag(null);
                view.setTag(R.id.dataBinding, t9);
                t9.x();
                return t9;
            case 29:
                if ("layout/activity_main_content_layout_0".equals(obj)) {
                    return new p338q8.W(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for activity_main_content_layout is invalid. Received: "));
            case 30:
                if ("layout/activity_multiroom_0".equals(obj)) {
                    return new p338q8.Y(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for activity_multiroom is invalid. Received: "));
            case 31:
                if (!"layout/activity_notifications_upsell_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for activity_notifications_upsell is invalid. Received: "));
                }
                Object[] objArrC20 = ViewDataBinding.C(fVar, view, 7, null, C5799a0.f71791c0);
                TintableImageView tintableImageView = (TintableImageView) objArrC20[1];
                CustomTextButton customTextButton = (CustomTextButton) objArrC20[6];
                C5799a0 c5799a0 = new C5799a0(fVar, view, tintableImageView, customTextButton, (CustomTextButton) objArrC20[5], (ConstraintLayout) objArrC20[0]);
                c5799a0.f71792b0 = -1L;
                c5799a0.f71666a0.setTag(null);
                view.setTag(R.id.dataBinding, c5799a0);
                c5799a0.x();
                return c5799a0;
            case 32:
                if ("layout/activity_offboarded_notifications_0".equals(obj)) {
                    return new C5833c0(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for activity_offboarded_notifications is invalid. Received: "));
            case 33:
                if ("layout/activity_room_new_0".equals(obj)) {
                    return new C5867e0(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for activity_room_new is invalid. Received: "));
            case 34:
                if (!"layout/activity_setup_family_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for activity_setup_family is invalid. Received: "));
                }
                Object[] objArrC21 = ViewDataBinding.C(fVar, view, 10, null, C5901g0.f72401k0);
                CustomTextButton customTextButton2 = (CustomTextButton) objArrC21[5];
                CustomTextButton customTextButton3 = (CustomTextButton) objArrC21[6];
                CustomTextView customTextView2 = (CustomTextView) objArrC21[4];
                CustomTextView customTextView3 = (CustomTextView) objArrC21[3];
                C5901g0 c5901g0 = new C5901g0(fVar, view, customTextButton2, customTextButton3, customTextView2, customTextView3, (CustomTextView) objArrC21[2], (CustomTextView) objArrC21[1]);
                c5901g0.f72402j0 = -1L;
                c5901g0.f72278X.setTag(null);
                c5901g0.f72279Y.setTag(null);
                c5901g0.f72280Z.setTag(null);
                c5901g0.f72281a0.setTag(null);
                ((ConstraintLayout) objArrC21[0]).setTag(null);
                c5901g0.f72282b0.setTag(null);
                c5901g0.f72283c0.setTag(null);
                view.setTag(R.id.dataBinding, c5901g0);
                c5901g0.x();
                return c5901g0;
            case 35:
                if (!"layout/activity_show_library_details_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for activity_show_library_details is invalid. Received: "));
                }
                Object[] objArrC22 = ViewDataBinding.C(fVar, view, 2, null, C5918h0.f72496Y);
                C5918h0 c5918h0 = new C5918h0(fVar, view, 0);
                c5918h0.f72497X = -1L;
                ((LinearLayout) objArrC22[0]).setTag(null);
                view.setTag(R.id.dataBinding, c5918h0);
                c5918h0.x();
                return c5918h0;
            case 36:
                if (!"layout/activity_social_introduction_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for activity_social_introduction is invalid. Received: "));
                }
                Object[] objArrC23 = ViewDataBinding.C(fVar, view, 4, C5951j0.f72677b0, C5951j0.f72678c0);
                p338q8.X0 x10 = (p338q8.X0) objArrC23[2];
                p338q8.V0 v11 = (p338q8.V0) objArrC23[1];
                RelativeLayout relativeLayout = (RelativeLayout) objArrC23[0];
                C5951j0 c5951j0 = new C5951j0(fVar, view, 2);
                c5951j0.f72574X = x10;
                c5951j0.f72575Y = v11;
                c5951j0.f72576Z = relativeLayout;
                c5951j0.f72679a0 = -1L;
                p338q8.X0 x11 = (p338q8.X0) c5951j0.f72574X;
                if (x11 != null) {
                    x11.l = c5951j0;
                }
                p338q8.V0 v12 = (p338q8.V0) c5951j0.f72575Y;
                if (v12 != null) {
                    v12.l = c5951j0;
                }
                ((RelativeLayout) c5951j0.f72576Z).setTag(null);
                view.setTag(R.id.dataBinding, c5951j0);
                c5951j0.x();
                return c5951j0;
            case 37:
                if ("layout-w400dp/activity_social_share_playlist_0".equals(obj)) {
                    return new C5968k0(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for activity_social_share_playlist is invalid. Received: "));
            case 38:
                if (!"layout/activity_sonos_layout_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for activity_sonos_layout is invalid. Received: "));
                }
                Object[] objArrC24 = ViewDataBinding.C(fVar, view, 4, C6002m0.f72930b0, C6002m0.f72931c0);
                CoordinatorLayout coordinatorLayout3 = (CoordinatorLayout) objArrC24[0];
                C6002m0 c6002m0 = new C6002m0(fVar, view, coordinatorLayout3, (Vf) objArrC24[1], (jg) objArrC24[2]);
                c6002m0.f72932a0 = -1L;
                c6002m0.f72825X.setTag(null);
                Vf vf2 = c6002m0.f72826Y;
                if (vf2 != null) {
                    vf2.l = c6002m0;
                }
                jg jgVar = c6002m0.f72827Z;
                if (jgVar != null) {
                    jgVar.l = c6002m0;
                }
                view.setTag(R.id.dataBinding, c6002m0);
                c6002m0.x();
                return c6002m0;
            case 39:
                if (!"layout/added_music_collection_page_header_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for added_music_collection_page_header is invalid. Received: "));
                }
                Object[] objArrC25 = ViewDataBinding.C(fVar, view, 8, null, C6036o0.f73096n0);
                CustomTextView customTextView4 = (CustomTextView) objArrC25[3];
                CustomImageView customImageView = (CustomImageView) objArrC25[1];
                CustomTextView customTextView5 = (CustomTextView) objArrC25[2];
                ConstraintLayout constraintLayout = (ConstraintLayout) objArrC25[0];
                View view6 = (View) objArrC25[7];
                CustomCheckBox customCheckBox = (CustomCheckBox) objArrC25[5];
                CustomTextView customTextView6 = (CustomTextView) objArrC25[4];
                C6036o0 c6036o0 = new C6036o0(fVar, view, customTextView4, customImageView, customTextView5, constraintLayout, view6, customCheckBox, customTextView6);
                c6036o0.f73097m0 = -1L;
                c6036o0.f73005X.setTag(null);
                c6036o0.f73006Y.setTag(null);
                c6036o0.f73007Z.setTag(null);
                c6036o0.f73008a0.setTag(null);
                c6036o0.f73010c0.setTag(null);
                c6036o0.f73011d0.setTag(null);
                view.setTag(R.id.dataBinding, c6036o0);
                c6036o0.x();
                return c6036o0;
            case 40:
                if ("layout/album_fragment_main_view_0".equals(obj)) {
                    return new C6070q0(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for album_fragment_main_view is invalid. Received: "));
            case 41:
                if (!"layout/album_page_footer_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for album_page_footer is invalid. Received: "));
                }
                Object[] objArrC26 = ViewDataBinding.C(fVar, view, 4, C6103s0.f73411k0, null);
                C6103s0 c6103s0 = new C6103s0(fVar, view, (LinearLayout) objArrC26[0], (CustomTextView) objArrC26[1], (H3) objArrC26[3], (ConstraintLayout) objArrC26[2]);
                c6103s0.f73412j0 = -1L;
                c6103s0.f73334X.setTag(null);
                c6103s0.f73335Y.setTag(null);
                H3 h10 = c6103s0.f73336Z;
                if (h10 != null) {
                    h10.l = c6103s0;
                }
                c6103s0.f73337a0.setTag(null);
                view.setTag(R.id.dataBinding, c6103s0);
                c6103s0.x();
                return c6103s0;
            case 42:
                if (!"layout/album_recordlabel_view_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for album_recordlabel_view is invalid. Received: "));
                }
                Object[] objArrC27 = ViewDataBinding.C(fVar, view, 2, null, null);
                C6137u0 c6137u0 = new C6137u0(fVar, view, (CustomTextView) objArrC27[1]);
                c6137u0.f73592b0 = -1L;
                ((LinearLayout) objArrC27[0]).setTag(null);
                c6137u0.f73497X.setTag(null);
                view.setTag(R.id.dataBinding, c6137u0);
                c6137u0.x();
                return c6137u0;
            case 43:
                if (!"layout/amf_profile_edit_main_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for amf_profile_edit_main is invalid. Received: "));
                }
                Object[] objArrC28 = ViewDataBinding.C(fVar, view, 9, null, C6154v0.f73670Y);
                C6154v0 c6154v0 = new C6154v0(fVar, view, 0);
                c6154v0.f73671X = -1L;
                ((LinearLayout) objArrC28[0]).setTag(null);
                view.setTag(R.id.dataBinding, c6154v0);
                c6154v0.x();
                return c6154v0;
            case 44:
                if (!"layout/apple_offers_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for apple_offers is invalid. Received: "));
                }
                Object[] objArrC29 = ViewDataBinding.C(fVar, view, 5, null, C6205y0.f73893Z);
                ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrC29[0];
                C6205y0 c6205y0 = new C6205y0(fVar, view, constraintLayout2);
                c6205y0.f73894Y = -1L;
                c6205y0.f73813X.setTag(null);
                view.setTag(R.id.dataBinding, c6205y0);
                c6205y0.x();
                return c6205y0;
            case 45:
                if (!"layout/apple_offers_headless_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for apple_offers_headless is invalid. Received: "));
                }
                Object[] objArrC30 = ViewDataBinding.C(fVar, view, 2, null, C6222z0.f74012Z);
                C6222z0 c6222z0 = new C6222z0(fVar, view, (ConstraintLayout) objArrC30[0]);
                c6222z0.f74013Y = -1L;
                c6222z0.f73813X.setTag(null);
                view.setTag(R.id.dataBinding, c6222z0);
                c6222z0.x();
                return c6222z0;
            case 46:
                if ("layout/artist_main_about_horizontal_0".equals(obj)) {
                    return new p338q8.B0(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for artist_main_about_horizontal is invalid. Received: "));
            case 47:
                if (!"layout/artwork_view_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for artwork_view is invalid. Received: "));
                }
                Object[] objArrC31 = ViewDataBinding.C(fVar, view, 2, null, null);
                CustomImageView customImageView2 = (CustomImageView) objArrC31[1];
                p338q8.C0 c10 = new p338q8.C0(fVar, view, 0);
                c10.f71882X = customImageView2;
                c10.f69684Z = -1L;
                ((FrameLayout) objArrC31[0]).setTag(null);
                ((CustomImageView) c10.f71882X).setTag(null);
                view.setTag(R.id.dataBinding, c10);
                c10.x();
                return c10;
            case 48:
                if ("layout/base_profile_main_view_0".equals(obj)) {
                    return new p338q8.J0(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for base_profile_main_view is invalid. Received: "));
            case 49:
                if ("layout-w600dp-land/bottom_navigation_0".equals(obj)) {
                    return new p338q8.M0(fVar, view);
                }
                if ("layout-w600dp-port/bottom_navigation_0".equals(obj)) {
                    return new p338q8.N0(fVar, view);
                }
                if ("layout/bottom_navigation_0".equals(obj)) {
                    return new p338q8.L0(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for bottom_navigation is invalid. Received: "));
            case 50:
                if (!"layout/bubble_tip_actionable_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for bubble_tip_actionable is invalid. Received: "));
                }
                Object[] objArrC32 = ViewDataBinding.C(fVar, view, 13, null, p338q8.P0.f70790r0);
                MaterialCardView materialCardView = (MaterialCardView) objArrC32[1];
                ImageView imageView = (ImageView) objArrC32[10];
                FrameLayout frameLayout3 = (FrameLayout) objArrC32[0];
                CustomTextView customTextView7 = (CustomTextView) objArrC32[4];
                ImageView imageView2 = (ImageView) objArrC32[2];
                CustomTextView customTextView8 = (CustomTextView) objArrC32[3];
                p338q8.P0 p10 = new p338q8.P0(fVar, view, materialCardView, imageView, frameLayout3, customTextView7, imageView2, customTextView8);
                p10.f70791q0 = -1L;
                p10.f70683X.setTag(null);
                p10.f70685Z.setTag(null);
                p10.f70686a0.setTag(null);
                p10.f70687b0.setTag(null);
                p10.f70688c0.setTag(null);
                view.setTag(R.id.dataBinding, p10);
                p10.x();
                return p10;
            default:
                return null;
        }
    }

    public static ViewDataBinding b(androidx.databinding.f fVar, View view, int i10, Object obj) {
        switch (i10) {
            case 51:
                if (!"layout/bubble_tip_empty_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for bubble_tip_empty is invalid. Received: "));
                }
                Object[] objArrC = ViewDataBinding.C(fVar, view, 2, null, null);
                p338q8.S0 s10 = new p338q8.S0(fVar, view, (MaterialCardView) objArrC[1], (FrameLayout) objArrC[0]);
                s10.f71065f0 = -1L;
                s10.f70969X.setTag(null);
                s10.f70970Y.setTag(null);
                view.setTag(R.id.dataBinding, s10);
                s10.x();
                return s10;
            case 52:
                if (!"layout/bubble_tip_standard_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for bubble_tip_standard is invalid. Received: "));
                }
                Object[] objArrC2 = ViewDataBinding.C(fVar, view, 11, null, p338q8.U0.f71215r0);
                MaterialCardView materialCardView = (MaterialCardView) objArrC2[1];
                ImageView imageView = (ImageView) objArrC2[10];
                FrameLayout frameLayout = (FrameLayout) objArrC2[0];
                CustomTextView customTextView = (CustomTextView) objArrC2[4];
                ImageView imageView2 = (ImageView) objArrC2[2];
                CustomTextView customTextView2 = (CustomTextView) objArrC2[3];
                p338q8.U0 u9 = new p338q8.U0(fVar, view, materialCardView, imageView, frameLayout, customTextView, imageView2, customTextView2);
                u9.f71216q0 = -1L;
                u9.f71144X.setTag(null);
                u9.f71146Z.setTag(null);
                u9.f71147a0.setTag(null);
                u9.f71148b0.setTag(null);
                u9.f71149c0.setTag(null);
                view.setTag(R.id.dataBinding, u9);
                u9.x();
                return u9;
            case 53:
                if ("layout/button_a_0".equals(obj)) {
                    return new p338q8.W0(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for button_a is invalid. Received: "));
            case 54:
                if ("layout/button_a_inverse_0".equals(obj)) {
                    return new p338q8.Y0(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for button_a_inverse is invalid. Received: "));
            case 55:
                if ("layout/button_a_inverse_subtext_0".equals(obj)) {
                    return new C5800a1(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for button_a_inverse_subtext is invalid. Received: "));
            case 56:
                if ("layout/button_a_multiroom_0".equals(obj)) {
                    return new C5834c1(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for button_a_multiroom is invalid. Received: "));
            case 57:
                if ("layout/button_add_to_queue_0".equals(obj)) {
                    return new C5868e1(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for button_add_to_queue is invalid. Received: "));
            case 58:
                if ("layout/button_b_0".equals(obj)) {
                    return new C5902g1(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for button_b is invalid. Received: "));
            case 59:
                if ("layout/button_b_knockout_0".equals(obj)) {
                    return new C5936i1(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for button_b_knockout is invalid. Received: "));
            case 60:
                if ("layout/button_c_0".equals(obj)) {
                    return new C5969k1(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for button_c is invalid. Received: "));
            case 61:
                if ("layout/button_checkbox_0".equals(obj)) {
                    return new C6003m1(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for button_checkbox is invalid. Received: "));
            case 62:
                if ("layout/button_group_play_shuffle_0".equals(obj)) {
                    return new C6071q1(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for button_group_play_shuffle is invalid. Received: "));
            case 63:
                if ("layout/button_group_play_shuffle_action_buttons_0".equals(obj)) {
                    return new C6037o1(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for button_group_play_shuffle_action_buttons is invalid. Received: "));
            case 64:
                if (!"layout/button_group_play_shuffle_button_uber_header_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for button_group_play_shuffle_button_uber_header is invalid. Received: "));
                }
                Object[] objArrC3 = ViewDataBinding.C(fVar, view, 3, C6104s1.f73413d0, null);
                C6104s1 c6104s1 = new C6104s1(fVar, view, (LinearLayout) objArrC3[0], (AbstractC5885f1) objArrC3[1], (AbstractC5885f1) objArrC3[2]);
                c6104s1.f73414c0 = -1L;
                c6104s1.f73346X.setTag(null);
                AbstractC5885f1 abstractC5885f1 = c6104s1.f73347Y;
                if (abstractC5885f1 != null) {
                    abstractC5885f1.l = c6104s1;
                }
                AbstractC5885f1 abstractC5885f2 = c6104s1.f73348Z;
                if (abstractC5885f2 != null) {
                    abstractC5885f2.l = c6104s1;
                }
                view.setTag(R.id.dataBinding, c6104s1);
                c6104s1.x();
                return c6104s1;
            case 65:
                if (!"layout/button_group_play_shuffle_buttons_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for button_group_play_shuffle_buttons is invalid. Received: "));
                }
                Object[] objArrC4 = ViewDataBinding.C(fVar, view, 5, C6138u1.f73593g0, null);
                C6138u1 c6138u1 = new C6138u1(fVar, view, (LinearLayout) objArrC4[0], (AbstractC5885f1) objArrC4[3], (AbstractC5919h1) objArrC4[1], (AbstractC5885f1) objArrC4[4], (AbstractC5919h1) objArrC4[2]);
                c6138u1.f73594f0 = -1L;
                c6138u1.f73501X.setTag(null);
                AbstractC5885f1 abstractC5885f3 = c6138u1.f73502Y;
                if (abstractC5885f3 != null) {
                    abstractC5885f3.l = c6138u1;
                }
                AbstractC5919h1 abstractC5919h1 = c6138u1.f73503Z;
                if (abstractC5919h1 != null) {
                    abstractC5919h1.l = c6138u1;
                }
                AbstractC5885f1 abstractC5885f4 = c6138u1.f73504a0;
                if (abstractC5885f4 != null) {
                    abstractC5885f4.l = c6138u1;
                }
                AbstractC5919h1 abstractC5919h2 = c6138u1.f73505b0;
                if (abstractC5919h2 != null) {
                    abstractC5919h2.l = c6138u1;
                }
                view.setTag(R.id.dataBinding, c6138u1);
                c6138u1.x();
                return c6138u1;
            case 66:
                if ("layout/button_group_play_shuffle_collection_0".equals(obj)) {
                    return new C6172w1(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for button_group_play_shuffle_collection is invalid. Received: "));
            case 67:
                if ("layout/calendar_badge_extra_small_0".equals(obj)) {
                    return new C6206y1(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for calendar_badge_extra_small is invalid. Received: "));
            case 68:
                if ("layout/calendar_badge_large_0".equals(obj)) {
                    return new p338q8.A1(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for calendar_badge_large is invalid. Received: "));
            case 69:
                if ("layout/cancel_all_0".equals(obj)) {
                    return new p338q8.B1(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for cancel_all is invalid. Received: "));
            case 70:
                if ("layout/cast_controller_dialog_0".equals(obj)) {
                    return new p338q8.D1(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for cast_controller_dialog is invalid. Received: "));
            case 71:
                if ("layout/closed_captions_header_item_0".equals(obj)) {
                    return new p338q8.F1(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for closed_captions_header_item is invalid. Received: "));
            case 72:
                if ("layout/closed_captions_list_item_0".equals(obj)) {
                    return new p338q8.H1(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for closed_captions_list_item is invalid. Received: "));
            case 73:
                if (!"layout/collab_upsell_insert_approve_collaborator_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for collab_upsell_insert_approve_collaborator is invalid. Received: "));
                }
                Object[] objArrC5 = ViewDataBinding.C(fVar, view, 5, null, p338q8.J1.f70212c0);
                p338q8.J1 j10 = new p338q8.J1(fVar, view, (Monogram) objArrC5[1], (CustomImageView) objArrC5[2]);
                j10.f70213b0 = -1L;
                ((ConstraintLayout) objArrC5[0]).setTag(null);
                j10.f70136X.setTag(null);
                j10.f70137Y.setTag(null);
                view.setTag(R.id.dataBinding, j10);
                j10.x();
                return j10;
            case 74:
                if (!"layout/collab_upsell_insert_approve_switch_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for collab_upsell_insert_approve_switch is invalid. Received: "));
                }
                Object[] objArrC6 = ViewDataBinding.C(fVar, view, 3, null, p338q8.K1.f70316Z);
                ConstraintLayout constraintLayout = (ConstraintLayout) objArrC6[0];
                p338q8.K1 k10 = new p338q8.K1(fVar, view, constraintLayout);
                k10.f70317Y = -1L;
                k10.f73813X.setTag(null);
                view.setTag(R.id.dataBinding, k10);
                k10.x();
                return k10;
            case 75:
                if ("layout/collection_activity_0".equals(obj)) {
                    return new p338q8.L1(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for collection_activity is invalid. Received: "));
            case 76:
                if (!"layout/collection_listitem_work_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for collection_listitem_work is invalid. Received: "));
                }
                Object[] objArrC7 = ViewDataBinding.C(fVar, view, 4, null, null);
                N1 n10 = new N1(view, (View) objArrC7[3], (ConstraintLayout) objArrC7[0], fVar, (CustomTextView) objArrC7[2], (CustomTextView) objArrC7[1]);
                n10.f70618e0 = -1L;
                n10.f70465X.setTag(null);
                n10.f70466Y.setTag(null);
                n10.f70467Z.setTag(null);
                n10.f70468a0.setTag(null);
                view.setTag(R.id.dataBinding, n10);
                n10.x();
                return n10;
            case 77:
                if ("layout-w600dp/collection_notes_dialog_0".equals(obj)) {
                    Object[] objArrC8 = ViewDataBinding.C(fVar, view, 6, null, Q1.f70860b0);
                    ImageView imageView3 = (ImageView) objArrC8[2];
                    CustomTextView customTextView3 = (CustomTextView) objArrC8[3];
                    CustomTextView customTextView4 = (CustomTextView) objArrC8[5];
                    Q1 q2 = new Q1(fVar, view, imageView3, customTextView3, customTextView4);
                    q2.f70861a0 = -1L;
                    ((LinearLayout) objArrC8[0]).setTag(null);
                    view.setTag(R.id.dataBinding, q2);
                    q2.x();
                    return q2;
                }
                if (!"layout/collection_notes_dialog_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for collection_notes_dialog is invalid. Received: "));
                }
                Object[] objArrC9 = ViewDataBinding.C(fVar, view, 4, null, P1.f70792b0);
                CustomTextView customTextView5 = (CustomTextView) objArrC9[1];
                CustomTextView customTextView6 = (CustomTextView) objArrC9[3];
                P1 p8 = new P1(fVar, view, null, customTextView5, customTextView6);
                p8.f70793a0 = -1L;
                ((LinearLayout) objArrC9[0]).setTag(null);
                view.setTag(R.id.dataBinding, p8);
                p8.x();
                return p8;
            case 78:
                if (!"layout/collection_search_layout_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for collection_search_layout is invalid. Received: "));
                }
                Object[] objArrC10 = ViewDataBinding.C(fVar, view, 5, null, null);
                S1 s11 = new S1(fVar, view, (ConstraintLayout) objArrC10[1], (CustomTextView) objArrC10[4], (ImageView) objArrC10[2], (FrameLayout) objArrC10[0], (CustomSearchView) objArrC10[3]);
                s11.f71066f0 = -1L;
                s11.f70977X.setTag(null);
                s11.f70978Y.setTag(null);
                s11.f70979Z.setTag(null);
                s11.f70980a0.setTag(null);
                s11.f70981b0.setTag(null);
                view.setTag(R.id.dataBinding, s11);
                s11.x();
                return s11;
            case 79:
                if (!"layout/colors_circles_container_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for colors_circles_container is invalid. Received: "));
                }
                V1 v9 = new V1(fVar, view, (LinearLayout) ViewDataBinding.C(fVar, view, 1, null, null)[0]);
                v9.f71301Y = -1L;
                v9.f71473X.setTag(null);
                view.setTag(R.id.dataBinding, v9);
                v9.x();
                return v9;
            case 80:
                if ("layout/completion_banner_0".equals(obj)) {
                    return new X1(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for completion_banner is invalid. Received: "));
            case 81:
                if (!"layout/concert_layout_item_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for concert_layout_item is invalid. Received: "));
                }
                Object[] objArrC11 = ViewDataBinding.C(fVar, view, 8, Z1.f71676j0, Z1.f71677k0);
                AbstractC6223z1 abstractC6223z1 = (AbstractC6223z1) objArrC11[5];
                View view2 = (View) objArrC11[4];
                Z1 z10 = new Z1(fVar, view, abstractC6223z1, view2, (ConstraintLayout) objArrC11[1], (TintableImageView) objArrC11[7], (CustomTextView) objArrC11[3], (CustomTextView) objArrC11[2]);
                z10.f71678i0 = -1L;
                AbstractC6223z1 abstractC6223z2 = z10.f71600X;
                if (abstractC6223z2 != null) {
                    abstractC6223z2.l = z10;
                }
                z10.f71601Y.setTag(null);
                z10.f71602Z.setTag(null);
                ((ConstraintLayout) objArrC11[0]).setTag(null);
                z10.f71604b0.setTag(null);
                z10.f71605c0.setTag(null);
                view.setTag(R.id.dataBinding, z10);
                z10.x();
                return z10;
            case 82:
                if (!"layout/concerts_tooltip_layout_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for concerts_tooltip_layout is invalid. Received: "));
                }
                Object[] objArrC12 = ViewDataBinding.C(fVar, view, 12, null, C5818b2.f71887l0);
                MaterialCardView materialCardView2 = (MaterialCardView) objArrC12[0];
                CustomTextView customTextView7 = (CustomTextView) objArrC12[3];
                ImageView imageView4 = (ImageView) objArrC12[1];
                CustomTextView customTextView8 = (CustomTextView) objArrC12[2];
                CustomTextButton customTextButton = (CustomTextButton) objArrC12[4];
                ImageView imageView5 = (ImageView) objArrC12[5];
                C5818b2 c5818b2 = new C5818b2(fVar, view, materialCardView2, customTextView7, imageView4, customTextView8, customTextButton, imageView5);
                c5818b2.f71888k0 = -1L;
                c5818b2.f71796X.setTag(null);
                c5818b2.f71797Y.setTag(null);
                c5818b2.f71798Z.setTag(null);
                c5818b2.f71799a0.setTag(null);
                c5818b2.f71800b0.setTag(null);
                c5818b2.f71801c0.setTag(null);
                view.setTag(R.id.dataBinding, c5818b2);
                c5818b2.x();
                return c5818b2;
            case 83:
                if ("layout/connect_content_type_a_0".equals(obj)) {
                    return new C5835c2(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for connect_content_type_a is invalid. Received: "));
            case 84:
                if ("layout/connect_content_type_b_0".equals(obj)) {
                    return new C5869e2(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for connect_content_type_b is invalid. Received: "));
            case 85:
                if ("layout/connect_content_type_c_e_0".equals(obj)) {
                    return new C5886f2(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for connect_content_type_c_e is invalid. Received: "));
            case 86:
                if ("layout/connect_content_type_f_0".equals(obj)) {
                    return new C5903g2(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for connect_content_type_f is invalid. Received: "));
            case 87:
                if ("layout/connect_content_type_g_0".equals(obj)) {
                    return new C5920h2(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for connect_content_type_g is invalid. Received: "));
            case 88:
                if (!"layout/connect_content_type_h_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for connect_content_type_h is invalid. Received: "));
                }
                Object[] objArrC13 = ViewDataBinding.C(fVar, view, 2, null, null);
                C5937i2 c5937i2 = new C5937i2(fVar, view, (CustomTextView) objArrC13[1]);
                c5937i2.f72580Z = -1L;
                ((FrameLayout) objArrC13[0]).setTag(null);
                ((CustomTextView) c5937i2.f71882X).setTag(null);
                view.setTag(R.id.dataBinding, c5937i2);
                c5937i2.x();
                return c5937i2;
            case 89:
                if ("layout/connect_detail_page_footer_0".equals(obj)) {
                    return new C5953j2(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for connect_detail_page_footer is invalid. Received: "));
            case 90:
                if ("layout/connect_detail_page_layout_0".equals(obj)) {
                    return new C5970k2(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for connect_detail_page_layout is invalid. Received: "));
            case 91:
                if ("layout/connect_footer_a_0".equals(obj)) {
                    return new C6004m2(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for connect_footer_a is invalid. Received: "));
            case 92:
                if ("layout/connect_header_0".equals(obj)) {
                    return new C6021n2(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for connect_header is invalid. Received: "));
            case 93:
                if ("layout/connect_list_a_0".equals(obj)) {
                    return new C6038o2(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for connect_list_a is invalid. Received: "));
            case 94:
                if ("layout/connect_post_0".equals(obj)) {
                    return new C6055p2(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for connect_post is invalid. Received: "));
            case 95:
                if ("layout/connect_post_detail_view_0".equals(obj)) {
                    return new C6088r2(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for connect_post_detail_view is invalid. Received: "));
            case 96:
                if ("layout/constraint_player_media_controls_0".equals(obj)) {
                    return new C6139u2(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for constraint_player_media_controls is invalid. Received: "));
            case 97:
                if (!"layout/container_bottom_searching_more_animation_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for container_bottom_searching_more_animation is invalid. Received: "));
                }
                Object[] objArrC14 = ViewDataBinding.C(fVar, view, 2, null, C6156v2.f73674Y);
                C6156v2 c6156v2 = new C6156v2(fVar, view, 0);
                c6156v2.f73675X = -1L;
                ((LinearLayout) objArrC14[0]).setTag(null);
                view.setTag(R.id.dataBinding, c6156v2);
                c6156v2.x();
                return c6156v2;
            case 98:
                if (!"layout/container_no_search_results_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for container_no_search_results is invalid. Received: "));
                }
                C6190x2 c6190x2 = new C6190x2(fVar, view, (CustomTextView) ViewDataBinding.C(fVar, view, 1, null, null)[0]);
                c6190x2.f73821a0 = -1L;
                c6190x2.f73732X.setTag(null);
                view.setTag(R.id.dataBinding, c6190x2);
                c6190x2.x();
                return c6190x2;
            case 99:
                if ("layout/content_based_linked_header_0".equals(obj)) {
                    return new C6224z2(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for content_based_linked_header is invalid. Received: "));
            case 100:
                if (!"layout/content_layout_library_section_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for content_layout_library_section is invalid. Received: "));
                }
                Object[] objArrC15 = ViewDataBinding.C(fVar, view, 8, B2.f69592g0, B2.f69593h0);
                B2 b10 = new B2(fVar, view, (AbstractC5993l8) objArrC15[3], (View) objArrC15[2], (FrameLayout) objArrC15[1], (FastScroller) objArrC15[6], (SafeRecyclerView) objArrC15[5], (SwipeRefreshLayout) objArrC15[4], (Loader) objArrC15[7]);
                b10.f69594f0 = -1L;
                AbstractC5993l8 abstractC5993l8 = b10.f69528X;
                if (abstractC5993l8 != null) {
                    abstractC5993l8.l = b10;
                }
                b10.f69530Z.setTag(null);
                ((ConstraintLayout) objArrC15[0]).setTag(null);
                view.setTag(R.id.dataBinding, b10);
                b10.x();
                return b10;
            default:
                return null;
        }
    }

    public static ViewDataBinding c(androidx.databinding.f fVar, View view, int i10, Object obj) {
        switch (i10) {
            case 101:
                if (!"layout/content_layout_search2_results_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for content_layout_search2_results is invalid. Received: "));
                }
                Object[] objArrC = ViewDataBinding.C(fVar, view, 3, null, D2.f69754c0);
                D2 d10 = new D2(fVar, view, (LinearLayout) objArrC[0], (ViewPager2) objArrC[2], (TabLayout) objArrC[1]);
                d10.f69755b0 = -1L;
                d10.f69695X.setTag(null);
                d10.f69697Z.setTag(null);
                view.setTag(R.id.dataBinding, d10);
                d10.x();
                return d10;
            case 102:
                if (!"layout/cover_expression_holder_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for cover_expression_holder is invalid. Received: "));
                }
                Object[] objArrC2 = ViewDataBinding.C(fVar, view, 7, null, F2.f69906l0);
                F2 f10 = new F2(fVar, view, (ImageView) objArrC2[3], (ConstraintLayout) objArrC2[5], (View) objArrC2[2], (CardView) objArrC2[0], (ComposeView) objArrC2[6], (CustomImageView) objArrC2[1], (CustomTextView) objArrC2[4]);
                f10.f69907k0 = -1L;
                f10.f69836X.setTag(null);
                f10.f69838Z.setTag(null);
                f10.f69839a0.setTag(null);
                f10.f69841c0.setTag(null);
                f10.f69842d0.setTag(null);
                view.setTag(R.id.dataBinding, f10);
                f10.x();
                return f10;
            case 103:
                if (!"layout/credits_lyrics_button_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for credits_lyrics_button is invalid. Received: "));
                }
                Object[] objArrC3 = ViewDataBinding.C(fVar, view, 4, null, H2.f70069Z);
                LinearLayout linearLayout = (LinearLayout) objArrC3[0];
                H2 h3 = new H2(fVar, view, linearLayout);
                h3.f70070Y = -1L;
                h3.f69987X.setTag(null);
                view.setTag(R.id.dataBinding, h3);
                h3.x();
                return h3;
            case 104:
                if (!"layout/credits_section_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for credits_section is invalid. Received: "));
                }
                Object[] objArrC4 = ViewDataBinding.C(fVar, view, 3, null, null);
                J2 j10 = new J2(fVar, view, (LinearLayout) objArrC4[0], (LinearLayout) objArrC4[2], (CustomTextView) objArrC4[1]);
                j10.f70214c0 = -1L;
                ((LinearLayout) j10.f70142Z).setTag(null);
                ((LinearLayout) j10.f70143a0).setTag(null);
                ((CustomTextView) j10.f70140X).setTag(null);
                view.setTag(R.id.dataBinding, j10);
                j10.x();
                return j10;
            case 105:
                if (!"layout/credits_section_item_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for credits_section_item is invalid. Received: "));
                }
                Object[] objArrC5 = ViewDataBinding.C(fVar, view, 6, null, null);
                L2 l10 = new L2(fVar, view, (CustomTextView) objArrC5[3], (CustomTextView) objArrC5[2], (CustomImageView) objArrC5[1], (ImageView) objArrC5[4], (ConstraintLayout) objArrC5[0], (View) objArrC5[5]);
                l10.f70411l0 = -1L;
                l10.f70318X.setTag(null);
                l10.f70319Y.setTag(null);
                l10.f70320Z.setTag(null);
                l10.f70321a0.setTag(null);
                l10.f70322b0.setTag(null);
                l10.f70323c0.setTag(null);
                view.setTag(R.id.dataBinding, l10);
                l10.x();
                return l10;
            case 106:
                if (!"layout/dialog_quality_disclosure_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for dialog_quality_disclosure is invalid. Received: "));
                }
                Object[] objArrC6 = ViewDataBinding.C(fVar, view, 5, null, null);
                Y2 y10 = new Y2(view, (ImageView) objArrC6[1], fVar, (CustomTextView) objArrC6[2], (CustomTextView) objArrC6[3], (CustomTextView) objArrC6[4]);
                y10.f71611f0 = -1L;
                y10.f71486X.setTag(null);
                y10.f71487Y.setTag(null);
                y10.f71488Z.setTag(null);
                ((ConstraintLayout) objArrC6[0]).setTag(null);
                y10.f71489a0.setTag(null);
                view.setTag(R.id.dataBinding, y10);
                y10.x();
                return y10;
            case 107:
                if ("layout/divider_line_0".equals(obj)) {
                    return new C5802a3(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for divider_line is invalid. Received: "));
            case 108:
                if ("layout/download_progress_button_0".equals(obj)) {
                    return new C5836c3(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for download_progress_button is invalid. Received: "));
            case 109:
                if ("layout/downloaded_content_page_0".equals(obj)) {
                    return new C5853d3(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for downloaded_content_page is invalid. Received: "));
            case 110:
                if ("layout/drawer_nav_footer_active_account_monogram_0".equals(obj)) {
                    return new C5887f3(fVar, new View[]{view});
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for drawer_nav_footer_active_account_monogram is invalid. Received: "));
            case 111:
                if ("layout/drawer_nav_footer_active_account_profile_image_0".equals(obj)) {
                    return new C5921h3(fVar, new View[]{view});
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for drawer_nav_footer_active_account_profile_image is invalid. Received: "));
            case 112:
                if ("layout/drawer_nav_footer_sign_in_0".equals(obj)) {
                    return new C5938i3(fVar, new View[]{view});
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for drawer_nav_footer_sign_in is invalid. Received: "));
            case 113:
                if ("layout/drawer_nav_header_0".equals(obj)) {
                    return new C5971k3(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for drawer_nav_header is invalid. Received: "));
            case 114:
                if (!"layout/edit_playlist_artwork_viewpager_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for edit_playlist_artwork_viewpager is invalid. Received: "));
                }
                Object[] objArrC7 = ViewDataBinding.C(fVar, view, 3, null, null);
                C6005m3 c6005m3 = new C6005m3(fVar, view, (ViewPager2) objArrC7[1], (TabLayout) objArrC7[2], (ConstraintLayout) objArrC7[0]);
                c6005m3.f72940e0 = -1L;
                c6005m3.f72842X.setTag(null);
                c6005m3.f72843Y.setTag(null);
                c6005m3.f72844Z.setTag(null);
                view.setTag(R.id.dataBinding, c6005m3);
                c6005m3.x();
                return c6005m3;
            case 115:
                if (!"layout/emoji_key_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for emoji_key is invalid. Received: "));
                }
                Object[] objArrC8 = ViewDataBinding.C(fVar, view, 3, null, null);
                C6039o3 c6039o3 = new C6039o3(view, (ImageView) objArrC8[2], (ConstraintLayout) objArrC8[0], fVar, (CustomTextView) objArrC8[1]);
                c6039o3.f73105c0 = -1L;
                c6039o3.f73030X.setTag(null);
                c6039o3.f73031Y.setTag(null);
                c6039o3.f73032Z.setTag(null);
                c6039o3.h0(view);
                c6039o3.x();
                return c6039o3;
            case BR.displayTextTitle /* 116 */:
                if (!"layout/emoji_subgroup_title_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for emoji_subgroup_title is invalid. Received: "));
                }
                C6073q3 c6073q3 = new C6073q3(fVar, view, (CustomTextView) ViewDataBinding.C(fVar, view, 1, null, null)[0]);
                c6073q3.f73243Z = -1L;
                c6073q3.f73176X.setTag(null);
                c6073q3.h0(view);
                c6073q3.x();
                return c6073q3;
            case BR.downloaded /* 117 */:
                if (!"layout/emojibar_emoji_item_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for emojibar_emoji_item is invalid. Received: "));
                }
                Object[] objArrC9 = ViewDataBinding.C(fVar, view, 3, null, null);
                CustomTextView customTextView = (CustomTextView) objArrC9[2];
                ImageView imageView = (ImageView) objArrC9[1];
                C6089r3 c6089r3 = new C6089r3(fVar, view, 0);
                c6089r3.f73092X = customTextView;
                c6089r3.f73093Y = imageView;
                c6089r3.f73353b0 = -1L;
                ((CustomTextView) c6089r3.f73092X).setTag(null);
                ((FrameLayout) objArrC9[0]).setTag(null);
                ((ImageView) c6089r3.f73093Y).setTag(null);
                view.setTag(R.id.dataBinding, c6089r3);
                c6089r3.x();
                return c6089r3;
            case BR.drawableResId /* 118 */:
                if (!"layout/emojicategories_fragment_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for emojicategories_fragment is invalid. Received: "));
                }
                Object[] objArrC10 = ViewDataBinding.C(fVar, view, 3, null, C6123t3.f73536a0);
                C6123t3 c6123t3 = new C6123t3(fVar, view, (EpoxyRecyclerView) objArrC10[1]);
                c6123t3.f73537Z = -1L;
                ((ConstraintLayout) objArrC10[0]).setTag(null);
                view.setTag(R.id.dataBinding, c6123t3);
                c6123t3.x();
                return c6123t3;
            case BR.duration /* 119 */:
                if (!"layout/emojikeyboard_layout_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for emojikeyboard_layout is invalid. Received: "));
                }
                Object[] objArrC11 = ViewDataBinding.C(fVar, view, 4, null, C6157v3.f73676d0);
                C6157v3 c6157v3 = new C6157v3(fVar, view, (ConstraintLayout) objArrC11[0], (CustomSearchView) objArrC11[1], (TabLayout) objArrC11[2], (ViewPager2) objArrC11[3]);
                c6157v3.f73677c0 = -1L;
                c6157v3.f73604X.setTag(null);
                view.setTag(R.id.dataBinding, c6157v3);
                c6157v3.x();
                return c6157v3;
            case 120:
                if (!"layout/emojikeyboard_search_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for emojikeyboard_search is invalid. Received: "));
                }
                Object[] objArrC12 = ViewDataBinding.C(fVar, view, 4, null, C6191x3.f73822a0);
                RecyclerView recyclerView = (RecyclerView) objArrC12[3];
                C6191x3 c6191x3 = new C6191x3(fVar, view, recyclerView);
                c6191x3.f73823Z = -1L;
                ((FrameLayout) objArrC12[0]).setTag(null);
                view.setTag(R.id.dataBinding, c6191x3);
                c6191x3.x();
                return c6191x3;
            case 121:
                if (!"layout/empty_large_list_item_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for empty_large_list_item is invalid. Received: "));
                }
                Object[] objArrC13 = ViewDataBinding.C(fVar, view, 2, null, C6208y3.f73911b0);
                C6208y3 c6208y3 = new C6208y3(fVar, view, (View) objArrC13[1]);
                c6208y3.f73912a0 = -1L;
                ((LinearLayout) objArrC13[0]).setTag(null);
                view.setTag(R.id.dataBinding, c6208y3);
                c6208y3.x();
                return c6208y3;
            case 122:
                if (!"layout/empty_layout_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for empty_layout is invalid. Received: "));
                }
                Object[] objArrC14 = ViewDataBinding.C(fVar, view, 1, null, null);
                A3 a10 = new A3(fVar, view, 1);
                a10.f69536Y = -1L;
                ((Space) objArrC14[0]).setTag(null);
                view.setTag(R.id.dataBinding, a10);
                a10.x();
                return a10;
            case BR.elapsedTimeFormatted /* 123 */:
                if (!"layout/empty_upnext_message_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for empty_upnext_message is invalid. Received: "));
                }
                Object[] objArrC15 = ViewDataBinding.C(fVar, view, 2, null, null);
                C3 c10 = new C3(view, (ConstraintLayout) objArrC15[0], fVar, (CustomTextView) objArrC15[1]);
                c10.f69699a0 = -1L;
                c10.f69595X.setTag(null);
                c10.f69596Y.setTag(null);
                view.setTag(R.id.dataBinding, c10);
                c10.x();
                return c10;
            case 124:
                if (!"layout/entitled_upcoming_badge_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for entitled_upcoming_badge is invalid. Received: "));
                }
                E3 e10 = new E3(fVar, view, (CustomTextView) ViewDataBinding.C(fVar, view, 1, null, null)[0]);
                e10.f69849Z = -1L;
                e10.f69756X.setTag(null);
                view.setTag(R.id.dataBinding, e10);
                e10.x();
                return e10;
            case 125:
                if ("layout/episodes_swiping_grid_0".equals(obj)) {
                    return new G3(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for episodes_swiping_grid is invalid. Received: "));
            case 126:
                if ("layout/epoxy_layout_collection_page_footer_0".equals(obj)) {
                    return new I3(fVar, new View[]{view});
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for epoxy_layout_collection_page_footer is invalid. Received: "));
            case 127:
                if (!"layout/epoxy_layout_collection_page_header_0".equals(obj)) {
                    if (!"layout-w600dp/epoxy_layout_collection_page_header_0".equals(obj)) {
                        throw new IllegalArgumentException(G4.A.b(obj, "The tag for epoxy_layout_collection_page_header is invalid. Received: "));
                    }
                    Object[] objArrC16 = ViewDataBinding.C(fVar, view, 21, L3.f70412H0, L3.f70413I0);
                    View view2 = (View) objArrC16[1];
                    Db db2 = (Db) objArrC16[13];
                    FlexboxLayout flexboxLayout = (FlexboxLayout) objArrC16[7];
                    CustomTextView customTextView2 = (CustomTextView) objArrC16[9];
                    CustomTextView customTextView3 = (CustomTextView) objArrC16[6];
                    CustomTextView customTextView4 = (CustomTextView) objArrC16[8];
                    EditorsTextParagraph editorsTextParagraph = (EditorsTextParagraph) objArrC16[10];
                    CustomImageView customImageView = (CustomImageView) objArrC16[3];
                    CustomTextView customTextView5 = (CustomTextView) objArrC16[5];
                    ConstraintLayout constraintLayout = (ConstraintLayout) objArrC16[0];
                    MaterialCardView materialCardView = (MaterialCardView) objArrC16[2];
                    AbstractC6020n1 abstractC6020n1 = (AbstractC6020n1) objArrC16[15];
                    AbstractC6121t1 abstractC6121t1 = (AbstractC6121t1) objArrC16[14];
                    CustomCheckBox customCheckBox = (CustomCheckBox) objArrC16[11];
                    Rd rd2 = (Rd) objArrC16[12];
                    L3 l11 = new L3(fVar, view, null, view2, db2, null, flexboxLayout, customTextView2, customTextView3, customTextView4, editorsTextParagraph, customImageView, customTextView5, constraintLayout, null, materialCardView, abstractC6020n1, abstractC6121t1, customCheckBox, rd2, (TextureView) objArrC16[4]);
                    l11.f70414G0 = -1L;
                    l11.f70222Y.setTag(null);
                    Db db3 = l11.f70223Z;
                    if (db3 != null) {
                        db3.l = l11;
                    }
                    l11.f70225b0.setTag(null);
                    l11.f70226c0.setTag(null);
                    l11.f70227d0.setTag(null);
                    l11.f70228e0.setTag(null);
                    l11.f70229f0.setTag(null);
                    l11.f70230g0.setTag(null);
                    l11.f70231h0.setTag(null);
                    l11.f70232i0.setTag(null);
                    l11.f70234k0.setTag(null);
                    AbstractC6020n1 abstractC6020n2 = l11.f70235l0;
                    if (abstractC6020n2 != null) {
                        abstractC6020n2.l = l11;
                    }
                    AbstractC6121t1 abstractC6121t2 = l11.f70236m0;
                    if (abstractC6121t2 != null) {
                        abstractC6121t2.l = l11;
                    }
                    l11.f70237n0.setTag(null);
                    Rd rd3 = l11.f70238o0;
                    if (rd3 != null) {
                        rd3.l = l11;
                    }
                    l11.f70239p0.setTag(null);
                    view.setTag(R.id.dataBinding, l11);
                    l11.x();
                    return l11;
                }
                Object[] objArrC17 = ViewDataBinding.C(fVar, view, 26, K3.f70332H0, K3.f70333I0);
                View view3 = (View) objArrC17[1];
                View view4 = (View) objArrC17[2];
                Db db4 = (Db) objArrC17[16];
                CustomTextView customTextView6 = (CustomTextView) objArrC17[9];
                FlexboxLayout flexboxLayout2 = (FlexboxLayout) objArrC17[8];
                CustomTextView customTextView7 = (CustomTextView) objArrC17[11];
                CustomTextView customTextView8 = (CustomTextView) objArrC17[7];
                CustomTextView customTextView9 = (CustomTextView) objArrC17[10];
                EditorsTextParagraph editorsTextParagraph2 = (EditorsTextParagraph) objArrC17[12];
                CustomImageView customImageView2 = (CustomImageView) objArrC17[4];
                CustomTextView customTextView10 = (CustomTextView) objArrC17[6];
                ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrC17[0];
                View view5 = (View) objArrC17[14];
                MaterialCardView materialCardView2 = (MaterialCardView) objArrC17[3];
                AbstractC6020n1 abstractC6020n3 = (AbstractC6020n1) objArrC17[18];
                AbstractC6121t1 abstractC6121t3 = (AbstractC6121t1) objArrC17[17];
                CustomCheckBox customCheckBox2 = (CustomCheckBox) objArrC17[13];
                Rd rd4 = (Rd) objArrC17[15];
                K3 k10 = new K3(fVar, view, view3, view4, db4, customTextView6, flexboxLayout2, customTextView7, customTextView8, customTextView9, editorsTextParagraph2, customImageView2, customTextView10, constraintLayout2, view5, materialCardView2, abstractC6020n3, abstractC6121t3, customCheckBox2, rd4, (TextureView) objArrC17[5]);
                k10.f70334G0 = -1L;
                k10.f70221X.setTag(null);
                k10.f70222Y.setTag(null);
                Db db5 = k10.f70223Z;
                if (db5 != null) {
                    db5.l = k10;
                }
                k10.f70224a0.setTag(null);
                k10.f70225b0.setTag(null);
                k10.f70226c0.setTag(null);
                k10.f70227d0.setTag(null);
                k10.f70228e0.setTag(null);
                k10.f70229f0.setTag(null);
                k10.f70230g0.setTag(null);
                k10.f70231h0.setTag(null);
                k10.f70232i0.setTag(null);
                k10.f70233j0.setTag(null);
                k10.f70234k0.setTag(null);
                AbstractC6020n1 abstractC6020n4 = k10.f70235l0;
                if (abstractC6020n4 != null) {
                    abstractC6020n4.l = k10;
                }
                AbstractC6121t1 abstractC6121t4 = k10.f70236m0;
                if (abstractC6121t4 != null) {
                    abstractC6121t4.l = k10;
                }
                k10.f70237n0.setTag(null);
                Rd rd5 = k10.f70238o0;
                if (rd5 != null) {
                    rd5.l = k10;
                }
                k10.f70239p0.setTag(null);
                view.setTag(R.id.dataBinding, k10);
                k10.x();
                return k10;
            case 128:
                if (!"layout/epoxy_layout_collection_page_uber_header_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for epoxy_layout_collection_page_uber_header is invalid. Received: "));
                }
                Object[] objArrC18 = ViewDataBinding.C(fVar, view, 25, N3.f70620K0, N3.f70621L0);
                Db db6 = (Db) objArrC18[15];
                CustomTextView customTextView11 = (CustomTextView) objArrC18[9];
                FlexboxLayout flexboxLayout3 = (FlexboxLayout) objArrC18[8];
                CustomTextView customTextView12 = (CustomTextView) objArrC18[11];
                CustomTextView customTextView13 = (CustomTextView) objArrC18[7];
                CustomTextView customTextView14 = (CustomTextView) objArrC18[10];
                EditorsTextParagraph editorsTextParagraph3 = (EditorsTextParagraph) objArrC18[12];
                CustomImageView customImageView3 = (CustomImageView) objArrC18[3];
                CustomTextView customTextView15 = (CustomTextView) objArrC18[6];
                ConstraintLayout constraintLayout3 = (ConstraintLayout) objArrC18[0];
                View view6 = (View) objArrC18[13];
                View view7 = (View) objArrC18[2];
                View view8 = (View) objArrC18[5];
                Space space = (Space) objArrC18[1];
                View view9 = (View) objArrC18[22];
                TextureView textureView = (TextureView) objArrC18[4];
                AbstractC6020n1 abstractC6020n5 = (AbstractC6020n1) objArrC18[17];
                AbstractC6121t1 abstractC6121t5 = (AbstractC6121t1) objArrC18[16];
                CustomCheckBox customCheckBox3 = (CustomCheckBox) objArrC18[14];
                N3 n10 = new N3(fVar, view, db6, customTextView11, flexboxLayout3, customTextView12, customTextView13, customTextView14, editorsTextParagraph3, customImageView3, customTextView15, constraintLayout3, view6, view7, view8, space, view9, textureView, abstractC6020n5, abstractC6121t5, customCheckBox3);
                n10.f70622J0 = -1L;
                Db db7 = n10.f70482X;
                if (db7 != null) {
                    db7.l = n10;
                }
                n10.f70483Y.setTag(null);
                n10.f70484Z.setTag(null);
                n10.f70485a0.setTag(null);
                n10.f70486b0.setTag(null);
                n10.f70487c0.setTag(null);
                n10.f70488d0.setTag(null);
                n10.f70489e0.setTag(null);
                n10.f70490f0.setTag(null);
                n10.f70491g0.setTag(null);
                n10.f70492h0.setTag(null);
                n10.f70493i0.setTag(null);
                n10.f70494j0.setTag(null);
                n10.f70495k0.setTag(null);
                n10.f70497m0.setTag(null);
                AbstractC6020n1 abstractC6020n6 = n10.f70498n0;
                if (abstractC6020n6 != null) {
                    abstractC6020n6.l = n10;
                }
                AbstractC6121t1 abstractC6121t6 = n10.f70499o0;
                if (abstractC6121t6 != null) {
                    abstractC6121t6.l = n10;
                }
                n10.f70500p0.setTag(null);
                view.setTag(R.id.dataBinding, n10);
                n10.x();
                return n10;
            case 129:
                if ("layout/epoxy_layout_small_list_f_item_0".equals(obj)) {
                    return new P3(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for epoxy_layout_small_list_f_item is invalid. Received: "));
            case 130:
                if ("layout/epoxy_link_block_multiroom_0".equals(obj)) {
                    return new R3(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for epoxy_link_block_multiroom is invalid. Received: "));
            case 131:
                if (!"layout/epoxy_recyclerview_layout_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for epoxy_recyclerview_layout is invalid. Received: "));
                }
                T3 t9 = new T3(fVar, view, (EpoxyRecyclerView) ViewDataBinding.C(fVar, view, 1, null, null)[0]);
                t9.f71166Z = -1L;
                t9.f71069X.setTag(null);
                view.setTag(R.id.dataBinding, t9);
                t9.x();
                return t9;
            case 132:
                if ("layout/error_page_0".equals(obj)) {
                    return new V3(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for error_page is invalid. Received: "));
            case BR.errorMode /* 133 */:
                if (!"layout/family_member_details_fragment_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for family_member_details_fragment is invalid. Received: "));
                }
                Object[] objArrC19 = ViewDataBinding.C(fVar, view, 5, null, W3.f71417Z);
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) objArrC19[0];
                W3 w10 = new W3(fVar, view, coordinatorLayout);
                w10.f71418Y = -1L;
                w10.f72929X.setTag(null);
                view.setTag(R.id.dataBinding, w10);
                w10.x();
                return w10;
            case 134:
                if (!"layout/favorite_container_empty_message_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for favorite_container_empty_message is invalid. Received: "));
                }
                Object[] objArrC20 = ViewDataBinding.C(fVar, view, 3, null, null);
                Y3 y11 = new Y3(fVar, view, (CustomTextView) objArrC20[2], (CustomTextView) objArrC20[1]);
                y11.f71612b0 = -1L;
                y11.f71494X.setTag(null);
                y11.f71495Y.setTag(null);
                ((LinearLayout) objArrC20[0]).setTag(null);
                view.setTag(R.id.dataBinding, y11);
                y11.x();
                return y11;
            case 135:
                if ("layout/feature_b_0".equals(obj)) {
                    return new Z3(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for feature_b is invalid. Received: "));
            case BR.explanation /* 136 */:
                if ("layout/feature_b_vertical_0".equals(obj)) {
                    return new C5803a4(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for feature_b_vertical is invalid. Received: "));
            case BR.explicit /* 137 */:
                if ("layout/feature_j_0".equals(obj)) {
                    return new C5820b4(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for feature_j is invalid. Received: "));
            case 138:
                if ("layout/feature_list_b_0".equals(obj)) {
                    return new C5854d4(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for feature_list_b is invalid. Received: "));
            case BR.extendGradientColor /* 139 */:
                if (!"layout/fragment_account_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for fragment_account is invalid. Received: "));
                }
                Object[] objArrC21 = ViewDataBinding.C(fVar, view, 5, null, C5871e4.f72226Y);
                C5871e4 c5871e4 = new C5871e4(fVar, view, 0);
                c5871e4.f72227X = -1L;
                ((FrameLayout) objArrC21[0]).setTag(null);
                view.setTag(R.id.dataBinding, c5871e4);
                c5871e4.x();
                return c5871e4;
            case 140:
                if (!"layout/fragment_amplify_code_loading_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for fragment_amplify_code_loading is invalid. Received: "));
                }
                Object[] objArrC22 = ViewDataBinding.C(fVar, view, 6, null, C5905g4.f72414c0);
                C5905g4 c5905g4 = new C5905g4(view, (ConstraintLayout) objArrC22[0], fVar, (CustomTextView) objArrC22[1]);
                c5905g4.f72415b0 = -1L;
                c5905g4.f72307Y.setTag(null);
                view.setTag(R.id.dataBinding, c5905g4);
                c5905g4.x();
                return c5905g4;
            case 141:
                if (!"layout/fragment_amplify_code_loading_with_code_input_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for fragment_amplify_code_loading_with_code_input is invalid. Received: "));
                }
                Object[] objArrC23 = ViewDataBinding.C(fVar, view, 9, null, C5939i4.f72582f0);
                C5939i4 c5939i4 = new C5939i4(fVar, view, (ImageView) objArrC23[2], (View) objArrC23[1], (CustomTextButton) objArrC23[8], (CustomEditText) objArrC23[7], (ConstraintLayout) objArrC23[0]);
                c5939i4.f72583e0 = -1L;
                c5939i4.f72518b0.setTag(null);
                view.setTag(R.id.dataBinding, c5939i4);
                c5939i4.x();
                return c5939i4;
            case 142:
                if ("layout/fragment_amplify_dialog_error_0".equals(obj)) {
                    return new C5972k4(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for fragment_amplify_dialog_error is invalid. Received: "));
            case 143:
                if (!"layout/fragment_amplify_redeem_code_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for fragment_amplify_redeem_code is invalid. Received: "));
                }
                Object[] objArrC24 = ViewDataBinding.C(fVar, view, 5, C6006m4.f72941e0, C6006m4.f72942f0);
                C6006m4 c6006m4 = new C6006m4(fVar, view, (Loader) objArrC24[4], (AbstractC5922h4) objArrC24[2], (AbstractC5955j4) objArrC24[3], (AbstractC5888f4) objArrC24[1]);
                c6006m4.f72943d0 = -1L;
                AbstractC5922h4 abstractC5922h4 = c6006m4.f72850Y;
                if (abstractC5922h4 != null) {
                    abstractC5922h4.l = c6006m4;
                }
                AbstractC5955j4 abstractC5955j4 = c6006m4.f72851Z;
                if (abstractC5955j4 != null) {
                    abstractC5955j4.l = c6006m4;
                }
                ((ConstraintLayout) objArrC24[0]).setTag(null);
                AbstractC5888f4 abstractC5888f4 = c6006m4.f72852a0;
                if (abstractC5888f4 != null) {
                    abstractC5888f4.l = c6006m4;
                }
                view.setTag(R.id.dataBinding, c6006m4);
                c6006m4.x();
                return c6006m4;
            case 144:
                if ("layout/fragment_base_media_api_room_0".equals(obj)) {
                    return new C6040o4(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for fragment_base_media_api_room is invalid. Received: "));
            case BR.footerAction /* 145 */:
                if (!"layout/fragment_base_show_library_details_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for fragment_base_show_library_details is invalid. Received: "));
                }
                Object[] objArrC25 = ViewDataBinding.C(fVar, view, 4, null, C6057p4.f73178Z);
                C6057p4 c6057p4 = new C6057p4(fVar, view, (LinearLayout) objArrC25[0]);
                c6057p4.f73179Y = -1L;
                c6057p4.f71473X.setTag(null);
                view.setTag(R.id.dataBinding, c6057p4);
                c6057p4.x();
                return c6057p4;
            case BR.footnote /* 146 */:
                if (!"layout/fragment_dialog_host_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for fragment_dialog_host is invalid. Received: "));
                }
                Object[] objArrC26 = ViewDataBinding.C(fVar, view, 9, null, C6090r4.f73354m0);
                ConstraintLayout constraintLayout4 = (ConstraintLayout) objArrC26[4];
                ImageView imageView2 = (ImageView) objArrC26[7];
                ImageView imageView3 = (ImageView) objArrC26[6];
                CustomTextView customTextView16 = (CustomTextView) objArrC26[5];
                ConstraintLayout constraintLayout5 = (ConstraintLayout) objArrC26[0];
                C6090r4 c6090r4 = new C6090r4(fVar, view, constraintLayout4, imageView2, imageView3, customTextView16, constraintLayout5, (ImageView) objArrC26[2], (ImageView) objArrC26[3], (CustomTextView) objArrC26[1]);
                c6090r4.f73355l0 = -1L;
                c6090r4.f73244X.setTag(null);
                c6090r4.f73246Z.setTag(null);
                c6090r4.f73247a0.setTag(null);
                c6090r4.f73248b0.setTag(null);
                c6090r4.f73249c0.setTag(null);
                c6090r4.f73250d0.setTag(null);
                c6090r4.f73251e0.setTag(null);
                view.setTag(R.id.dataBinding, c6090r4);
                c6090r4.x();
                return c6090r4;
            case BR.forceLyricsButtonEnabled /* 147 */:
                if ("layout/fragment_downloading_0".equals(obj)) {
                    return new C6107s4(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for fragment_downloading is invalid. Received: "));
            case BR.foregroundDrawable /* 148 */:
                if (!"layout/fragment_edit_playlist_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for fragment_edit_playlist is invalid. Received: "));
                }
                Object[] objArrC27 = ViewDataBinding.C(fVar, view, 3, C6141u4.f73608b0, C6141u4.f73609c0);
                C6141u4 c6141u4 = new C6141u4(fVar, view, (FrameLayout) objArrC27[0], (Vf) objArrC27[1], (ExclusiveViewPoolEpoxyRecyclerView) objArrC27[2]);
                c6141u4.f73610a0 = -1L;
                c6141u4.f73538X.setTag(null);
                Vf vf2 = c6141u4.f73539Y;
                if (vf2 != null) {
                    vf2.l = c6141u4;
                }
                view.setTag(R.id.dataBinding, c6141u4);
                c6141u4.x();
                return c6141u4;
            case BR.frequencyTxt /* 149 */:
                if (!"layout/fragment_edit_profile_settings_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for fragment_edit_profile_settings is invalid. Received: "));
                }
                Object[] objArrC28 = ViewDataBinding.C(fVar, view, 8, null, C6158v4.f73678d0);
                CustomTextButton customTextButton = (CustomTextButton) objArrC28[1];
                androidx.databinding.p pVar = new androidx.databinding.p((ViewStub) objArrC28[5]);
                C6158v4 c6158v4 = new C6158v4(fVar, view, customTextButton, pVar, (CustomTextView) objArrC28[2]);
                c6158v4.f73679c0 = -1L;
                ((CustomTextButton) c6158v4.f70142Z).setTag(null);
                ((androidx.databinding.p) c6158v4.f70143a0).f30598e = c6158v4;
                ((CustomTextView) c6158v4.f70140X).setTag(null);
                ((ScrollView) objArrC28[0]).setTag(null);
                view.setTag(R.id.dataBinding, c6158v4);
                c6158v4.x();
                return c6158v4;
            case BR.friendsSetting /* 150 */:
                if ("layout/fragment_global_search_0".equals(obj)) {
                    Object[] objArrC29 = ViewDataBinding.C(fVar, view, 4, C6192x4.f73824d0, C6192x4.f73825e0);
                    LinearLayout linearLayout2 = (LinearLayout) objArrC29[0];
                    C6192x4 c6192x4 = new C6192x4(fVar, view, linearLayout2, (AbstractC5997lc) objArrC29[1]);
                    c6192x4.f73826c0 = -1L;
                    c6192x4.f73737X.setTag(null);
                    AbstractC5997lc abstractC5997lc = c6192x4.f73738Y;
                    if (abstractC5997lc != null) {
                        abstractC5997lc.l = c6192x4;
                    }
                    view.setTag(R.id.dataBinding, c6192x4);
                    c6192x4.x();
                    return c6192x4;
                }
                if (!"layout-sw600dp/fragment_global_search_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for fragment_global_search is invalid. Received: "));
                }
                Object[] objArrC30 = ViewDataBinding.C(fVar, view, 4, C6209y4.f73913d0, C6209y4.f73914e0);
                LinearLayout linearLayout3 = (LinearLayout) objArrC30[0];
                C6209y4 c6209y4 = new C6209y4(fVar, view, linearLayout3, (AbstractC5997lc) objArrC30[1]);
                c6209y4.f73915c0 = -1L;
                c6209y4.f73737X.setTag(null);
                AbstractC5997lc abstractC5997lc2 = c6209y4.f73738Y;
                if (abstractC5997lc2 != null) {
                    abstractC5997lc2.l = c6209y4;
                }
                view.setTag(R.id.dataBinding, c6209y4);
                c6209y4.x();
                return c6209y4;
            default:
                return null;
        }
    }

    public static ViewDataBinding d(androidx.databinding.f fVar, View view, int i10, Object obj) {
        switch (i10) {
            case BR.fullName /* 151 */:
                if (!"layout/fragment_grouping_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for fragment_grouping is invalid. Received: "));
                }
                Object[] objArrC = ViewDataBinding.C(fVar, view, 5, A4.f69537d0, A4.f69538e0);
                A4 a10 = new A4(fVar, view, (BlurTarget) objArrC[2], (ComposeView) objArrC[4], (FrameLayout) objArrC[0], (ScrollInterceptingEpoxyRecyclerView) objArrC[3], (Vf) objArrC[1]);
                a10.f69539c0 = -1L;
                a10.f74026Z.setTag(null);
                Vf vf2 = a10.f74028b0;
                if (vf2 != null) {
                    vf2.l = a10;
                }
                view.setTag(R.id.dataBinding, a10);
                a10.x();
                return a10;
            case BR.genre /* 152 */:
                if ("layout/fragment_landing_search_0".equals(obj)) {
                    return new C4(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for fragment_landing_search is invalid. Received: "));
            case BR.gradientColorOverride /* 153 */:
                if (!"layout/fragment_library_edit_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for fragment_library_edit is invalid. Received: "));
                }
                Object[] objArrC2 = ViewDataBinding.C(fVar, view, 2, null, E4.f69850a0);
                E4 e10 = new E4(fVar, view, (FrameLayout) objArrC2[0], (ScrollInterceptingEpoxyRecyclerView) objArrC2[1]);
                e10.f69851Z = -1L;
                e10.f69758X.setTag(null);
                view.setTag(R.id.dataBinding, e10);
                e10.x();
                return e10;
            case BR.hasArtistLink /* 154 */:
                if ("layout/fragment_library_recycler_0".equals(obj)) {
                    return new G4(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for fragment_library_recycler is invalid. Received: "));
            case BR.hasCollab /* 155 */:
                if ("layout/fragment_library_tabbed_0".equals(obj)) {
                    return new I4(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for fragment_library_tabbed is invalid. Received: "));
            case BR.hasNext /* 156 */:
                if (!"layout/fragment_library_upsell_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for fragment_library_upsell is invalid. Received: "));
                }
                Object[] objArrC3 = ViewDataBinding.C(fVar, view, 2, null, K4.f70335a0);
                K4 k10 = new K4(fVar, view, (FrameLayout) objArrC3[0], (ScrollInterceptingEpoxyRecyclerView) objArrC3[1]);
                k10.f70336Z = -1L;
                k10.f70250X.setTag(null);
                view.setTag(R.id.dataBinding, k10);
                k10.x();
                return k10;
            case BR.hasOwnerRequestedToFollow /* 157 */:
                if ("layout/fragment_listen_now_0".equals(obj)) {
                    return new M4(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for fragment_listen_now is invalid. Received: "));
            case BR.hasPrevious /* 158 */:
                if (!"layout/fragment_manage_collaborators_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for fragment_manage_collaborators is invalid. Received: "));
                }
                Object[] objArrC4 = ViewDataBinding.C(fVar, view, 8, null, O4.f70715h0);
                O4 o10 = new O4(fVar, view, (BlurTarget) objArrC4[3], (ImageView) objArrC4[4], (View) objArrC4[2], (ComposeView) objArrC4[6], (Loader) objArrC4[7], (AutosizeTextView) objArrC4[1], (FrameLayout) objArrC4[0], (ExclusiveViewPoolEpoxyRecyclerView) objArrC4[5]);
                o10.f70716g0 = -1L;
                o10.f70625Z.setTag(null);
                o10.f70628c0.setTag(null);
                o10.f70629d0.setTag(null);
                view.setTag(R.id.dataBinding, o10);
                o10.x();
                return o10;
            case BR.hasProfile /* 159 */:
                if ("layout/fragment_manage_download_content_0".equals(obj)) {
                    return new P4(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for fragment_manage_download_content is invalid. Received: "));
            case BR.hasVariation /* 160 */:
                if ("layout/fragment_music_content_0".equals(obj)) {
                    Object[] objArrC5 = ViewDataBinding.C(fVar, view, 9, null, R4.f70989m0);
                    BlurTarget blurTarget = (BlurTarget) objArrC5[4];
                    BlurView blurView = (BlurView) objArrC5[2];
                    BottomNavigationView bottomNavigationView = (BottomNavigationView) objArrC5[3];
                    ConstraintLayout constraintLayout = (ConstraintLayout) objArrC5[0];
                    BlurView blurView2 = (BlurView) objArrC5[1];
                    CoordinatorLayout coordinatorLayout = (CoordinatorLayout) objArrC5[7];
                    FragmentContainerView fragmentContainerView = (FragmentContainerView) objArrC5[8];
                    R4 r10 = new R4(fVar, view, blurTarget, blurView, bottomNavigationView, constraintLayout, blurView2, coordinatorLayout, fragmentContainerView, (ComposeView) objArrC5[6], null, null);
                    r10.f70990l0 = -1L;
                    r10.f70866Y.setTag(null);
                    r10.f70867Z.setTag(null);
                    r10.f70868a0.setTag(null);
                    r10.f70869b0.setTag(null);
                    view.setTag(R.id.dataBinding, r10);
                    r10.x();
                    return r10;
                }
                if (!"layout-w600dp/fragment_music_content_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for fragment_music_content is invalid. Received: "));
                }
                Object[] objArrC6 = ViewDataBinding.C(fVar, view, 9, null, S4.f71070m0);
                BlurTarget blurTarget2 = (BlurTarget) objArrC6[4];
                ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrC6[0];
                BlurView blurView3 = (BlurView) objArrC6[2];
                CoordinatorLayout coordinatorLayout2 = (CoordinatorLayout) objArrC6[7];
                FragmentContainerView fragmentContainerView2 = (FragmentContainerView) objArrC6[8];
                S4 s10 = new S4(fVar, view, blurTarget2, null, null, constraintLayout2, blurView3, coordinatorLayout2, fragmentContainerView2, (ComposeView) objArrC6[6], (BlurView) objArrC6[1], (ComposeView) objArrC6[3]);
                s10.f71071l0 = -1L;
                s10.f70868a0.setTag(null);
                s10.f70869b0.setTag(null);
                s10.f70873f0.setTag(null);
                s10.f70874g0.setTag(null);
                view.setTag(R.id.dataBinding, s10);
                s10.x();
                return s10;
            case BR.height /* 161 */:
                if (!"layout/fragment_nav_host_container_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for fragment_nav_host_container is invalid. Received: "));
                }
                Object[] objArrC7 = ViewDataBinding.C(fVar, view, 2, null, U4.f71230Z);
                FrameLayout frameLayout = (FrameLayout) objArrC7[0];
                U4 u9 = new U4(fVar, view, frameLayout);
                u9.f71231Y = -1L;
                u9.f71167X.setTag(null);
                view.setTag(R.id.dataBinding, u9);
                u9.x();
                return u9;
            case BR.heroArtwork /* 162 */:
                if ("layout/fragment_notifications_settings_0".equals(obj)) {
                    return new W4(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for fragment_notifications_settings is invalid. Received: "));
            case BR.heroBGColor /* 163 */:
                if ("layout/fragment_player_lyrics_sheet_0".equals(obj)) {
                    return new Y4(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for fragment_player_lyrics_sheet is invalid. Received: "));
            case BR.heroImageUrl /* 164 */:
                if (!"layout/fragment_player_main_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for fragment_player_main is invalid. Received: "));
                }
                Object[] objArrC8 = ViewDataBinding.C(fVar, view, 11, C5804a5.f71819o0, C5804a5.f71820p0);
                C5804a5 c5804a5 = new C5804a5(fVar, view, (LyricsBackgroundLayerView) objArrC8[9], (Guideline) objArrC8[10], (Guideline) objArrC8[2], (V9) objArrC8[8], (Xf) objArrC8[6], (Xf) objArrC8[7], (ViewSwitcher) objArrC8[3], (View) objArrC8[5], (FrameLayout) objArrC8[4], (ConstraintLayout) objArrC8[1]);
                c5804a5.f71821n0 = -1L;
                c5804a5.f71689Z.setTag(null);
                ((RelativeLayout) objArrC8[0]).setTag(null);
                V9 v9 = c5804a5.f71690a0;
                if (v9 != null) {
                    v9.l = c5804a5;
                }
                Xf xf2 = c5804a5.f71691b0;
                if (xf2 != null) {
                    xf2.l = c5804a5;
                }
                Xf xf3 = c5804a5.f71692c0;
                if (xf3 != null) {
                    xf3.l = c5804a5;
                }
                c5804a5.f71693d0.setTag(null);
                c5804a5.f71694e0.setTag(null);
                c5804a5.f71695f0.setTag(null);
                c5804a5.f71696g0.setTag(null);
                view.setTag(R.id.dataBinding, c5804a5);
                c5804a5.x();
                return c5804a5;
            case BR.heroOverlayDesc /* 165 */:
                if ("layout/fragment_player_queue_sheet_0".equals(obj)) {
                    return new C5838c5(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for fragment_player_queue_sheet is invalid. Received: "));
            case BR.heroOverlayTitle /* 166 */:
                if (!"layout/fragment_popup_dynamic_content_layout_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for fragment_popup_dynamic_content_layout is invalid. Received: "));
                }
                Object[] objArrC9 = ViewDataBinding.C(fVar, view, 13, null, C5872e5.f72228p0);
                ImageView imageView = (ImageView) objArrC9[8];
                LinearLayout linearLayout = (LinearLayout) objArrC9[11];
                FrameLayout frameLayout2 = (FrameLayout) objArrC9[0];
                CustomTextButton customTextButton = (CustomTextButton) objArrC9[5];
                androidx.databinding.p pVar = new androidx.databinding.p((ViewStub) objArrC9[9]);
                C5872e5 c5872e5 = new C5872e5(fVar, view, imageView, linearLayout, frameLayout2, customTextButton, pVar, (CustomTextView) objArrC9[6], new androidx.databinding.p((ViewStub) objArrC9[10]), (CustomTextView) objArrC9[3], (CustomTextView) objArrC9[2], (ImageView) objArrC9[1], (CustomTextView) objArrC9[4]);
                c5872e5.f72229o0 = -1L;
                c5872e5.f72121Z.setTag(null);
                c5872e5.f72122a0.setTag(null);
                c5872e5.f72123b0.f30598e = c5872e5;
                c5872e5.f72124c0.setTag(null);
                c5872e5.f72125d0.f30598e = c5872e5;
                c5872e5.f72126e0.setTag(null);
                c5872e5.f72127f0.setTag(null);
                c5872e5.f72128g0.setTag(null);
                c5872e5.f72129h0.setTag(null);
                view.setTag(R.id.dataBinding, c5872e5);
                c5872e5.x();
                return c5872e5;
            case BR.hiddenOnSocialProfile /* 167 */:
                if (!"layout/fragment_qrcode_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for fragment_qrcode is invalid. Received: "));
                }
                Object[] objArrC10 = ViewDataBinding.C(fVar, view, 5, null, C5906g5.f72416f0);
                C5906g5 c5906g5 = new C5906g5(fVar, view, (Loader) objArrC10[4], (ConstraintLayout) objArrC10[0], (CustomImageView) objArrC10[3], (CustomTextView) objArrC10[2], (CustomTextView) objArrC10[1]);
                c5906g5.f72417e0 = -1L;
                c5906g5.f72311Y.setTag(null);
                c5906g5.f72313a0.setTag(null);
                c5906g5.f72314b0.setTag(null);
                view.setTag(R.id.dataBinding, c5906g5);
                c5906g5.x();
                return c5906g5;
            case BR.hideDescription /* 168 */:
                if ("layout/fragment_radio_0".equals(obj)) {
                    return new C5923h5(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for fragment_radio is invalid. Received: "));
            case BR.hideDivider /* 169 */:
                if (!"layout/fragment_reactions_viewpager_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for fragment_reactions_viewpager is invalid. Received: "));
                }
                Object[] objArrC11 = ViewDataBinding.C(fVar, view, 5, null, C5956j5.f72705c0);
                C5956j5 c5956j5 = new C5956j5(fVar, view, (EmojiBar) objArrC11[2], (ConstraintLayout) objArrC11[1], (ViewPager2) objArrC11[4], (TabLayout) objArrC11[3]);
                c5956j5.f72706b0 = -1L;
                ((CoordinatorLayout) objArrC11[0]).setTag(null);
                view.setTag(R.id.dataBinding, c5956j5);
                c5956j5.x();
                return c5956j5;
            case BR.hideEllipse /* 170 */:
                if ("layout/fragment_search_0".equals(obj)) {
                    return new C6024n5(fVar, view);
                }
                if ("layout-sw600dp/fragment_search_0".equals(obj)) {
                    return new C6041o5(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for fragment_search is invalid. Received: "));
            case BR.hideEndMargin /* 171 */:
                if ("layout/fragment_search2_view_pager_0".equals(obj)) {
                    return new C5990l5(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for fragment_search2_view_pager is invalid. Received: "));
            case 172:
                if ("layout-sw600dp/fragment_search_library_0".equals(obj)) {
                    return new C6091r5(fVar, view);
                }
                if ("layout/fragment_search_library_0".equals(obj)) {
                    return new C6075q5(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for fragment_search_library is invalid. Received: "));
            case BR.hideSchedule /* 173 */:
                if ("layout/fragment_select_playlist_0".equals(obj)) {
                    return new C6125t5(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for fragment_select_playlist is invalid. Received: "));
            case BR.hideSeparator /* 174 */:
                if (!"layout/fragment_share_action_sheet_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for fragment_share_action_sheet is invalid. Received: "));
                }
                Object[] objArrC12 = ViewDataBinding.C(fVar, view, 3, null, C6159v5.f73680b0);
                C6159v5 c6159v5 = new C6159v5(fVar, view, (CoordinatorLayout) objArrC12[0], (ScrollInterceptingEpoxyRecyclerView) objArrC12[2], (View) objArrC12[1]);
                c6159v5.f73681a0 = -1L;
                c6159v5.f73611X.setTag(null);
                view.setTag(R.id.dataBinding, c6159v5);
                c6159v5.x();
                return c6159v5;
            case BR.hideSeparatorItemAtPosition /* 175 */:
                if (!"layout/fragment_share_lyrics_action_sheet_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for fragment_share_lyrics_action_sheet is invalid. Received: "));
                }
                Object[] objArrC13 = ViewDataBinding.C(fVar, view, 21, null, C6193x5.f73827s0);
                CoordinatorLayout coordinatorLayout3 = (CoordinatorLayout) objArrC13[0];
                FrameLayout frameLayout3 = (FrameLayout) objArrC13[6];
                View view2 = (View) objArrC13[5];
                LyricsBackgroundLayerView lyricsBackgroundLayerView = (LyricsBackgroundLayerView) objArrC13[9];
                CustomTextView customTextView = (CustomTextView) objArrC13[4];
                View view3 = (View) objArrC13[13];
                View view4 = (View) objArrC13[19];
                CustomTextView customTextView2 = (CustomTextView) objArrC13[17];
                View view5 = (View) objArrC13[20];
                ScrollInterceptingEpoxyRecyclerView scrollInterceptingEpoxyRecyclerView = (ScrollInterceptingEpoxyRecyclerView) objArrC13[15];
                MaterialCardView materialCardView = (MaterialCardView) objArrC13[1];
                C6193x5 c6193x5 = new C6193x5(fVar, view, coordinatorLayout3, frameLayout3, view2, lyricsBackgroundLayerView, customTextView, view3, view4, customTextView2, view5, scrollInterceptingEpoxyRecyclerView, materialCardView, (CustomTextView) objArrC13[3], (Carousel) objArrC13[16], (EpoxyRecyclerView) objArrC13[18], (PlayerTransitionImageView) objArrC13[2], (View) objArrC13[14]);
                c6193x5.f73828r0 = -1L;
                c6193x5.f73742X.setTag(null);
                c6193x5.f73746b0.setTag(null);
                c6193x5.f73752h0.setTag(null);
                c6193x5.f73753i0.setTag(null);
                c6193x5.f73756l0.setTag(null);
                view.setTag(R.id.dataBinding, c6193x5);
                c6193x5.x();
                return c6193x5;
            case BR.hideTitle /* 176 */:
                if (!"layout/fragment_shareoption_sheet_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for fragment_shareoption_sheet is invalid. Received: "));
                }
                Object[] objArrC14 = ViewDataBinding.C(fVar, view, 5, null, C6210y5.f73916Z);
                CoordinatorLayout coordinatorLayout4 = (CoordinatorLayout) objArrC14[0];
                C6210y5 c6210y5 = new C6210y5(fVar, view, coordinatorLayout4);
                c6210y5.f73917Y = -1L;
                c6210y5.f72929X.setTag(null);
                view.setTag(R.id.dataBinding, c6210y5);
                c6210y5.x();
                return c6210y5;
            case BR.highlightScale /* 177 */:
                if (!"layout/fragment_signin_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for fragment_signin is invalid. Received: "));
                }
                Object[] objArrC15 = ViewDataBinding.C(fVar, view, 21, null, C6227z5.f74029Y);
                C6227z5 c6227z5 = new C6227z5(fVar, view, 0);
                c6227z5.f74030X = -1L;
                ((FrameLayout) objArrC15[0]).setTag(null);
                view.setTag(R.id.dataBinding, c6227z5);
                c6227z5.x();
                return c6227z5;
            case BR.highlighted /* 178 */:
                if (!"layout/fragment_social_onboarding_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for fragment_social_onboarding is invalid. Received: "));
                }
                A5 a11 = new A5(fVar, view, (FrameLayout) ViewDataBinding.C(fVar, view, 1, null, null)[0]);
                a11.f69540Y = -1L;
                a11.f69581X.setTag(null);
                view.setTag(R.id.dataBinding, a11);
                a11.x();
                return a11;
            case BR.hometown /* 179 */:
                if (!"layout/fragment_static_lyrics_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for fragment_static_lyrics is invalid. Received: "));
                }
                Object[] objArrC16 = ViewDataBinding.C(fVar, view, 4, null, C5.f69704a0);
                C5 c10 = new C5(view, (FrameLayout) objArrC16[0], fVar, (RecyclerView) objArrC16[2]);
                c10.f69705Z = -1L;
                c10.f69610Y.setTag(null);
                view.setTag(R.id.dataBinding, c10);
                c10.x();
                return c10;
            case BR.horizontalMargin /* 180 */:
                if ("layout/fragment_suggested_picker_0".equals(obj)) {
                    return new E5(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for fragment_suggested_picker is invalid. Received: "));
            case BR.horizontalMarginOverride /* 181 */:
                if ("layout/fragment_user_follow_0".equals(obj)) {
                    return new F5(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for fragment_user_follow is invalid. Received: "));
            case BR.horizontalPadding /* 182 */:
                if ("layout/fragment_user_follow_recommendation_0".equals(obj)) {
                    return new G5(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for fragment_user_follow_recommendation is invalid. Received: "));
            case BR.horizontalPaddingOverride /* 183 */:
                if (!"layout/gift_card_redeem_dialog_fragment_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for gift_card_redeem_dialog_fragment is invalid. Received: "));
                }
                Object[] objArrC17 = ViewDataBinding.C(fVar, view, 11, null, I5.f70150e0);
                ImageView imageView2 = (ImageView) objArrC17[2];
                View view6 = (View) objArrC17[1];
                CustomTextButton customTextButton2 = (CustomTextButton) objArrC17[8];
                CustomEditText customEditText = (CustomEditText) objArrC17[7];
                ConstraintLayout constraintLayout3 = (ConstraintLayout) objArrC17[0];
                FrameLayout frameLayout4 = (FrameLayout) objArrC17[9];
                I5 i11 = new I5(fVar, view, imageView2, view6, customTextButton2, customEditText, constraintLayout3, frameLayout4);
                i11.f70151d0 = -1L;
                i11.f70091b0.setTag(null);
                view.setTag(R.id.dataBinding, i11);
                i11.x();
                return i11;
            case BR.icon /* 184 */:
                if (!"layout/glide_upsell_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for glide_upsell is invalid. Received: "));
                }
                Object[] objArrC18 = ViewDataBinding.C(fVar, view, 3, null, J5.f70252Y);
                J5 j10 = new J5(fVar, view, 0);
                j10.f70253X = -1L;
                ((ConstraintLayout) objArrC18[0]).setTag(null);
                view.setTag(R.id.dataBinding, j10);
                j10.x();
                return j10;
            case BR.iconDrawable /* 185 */:
                if ("layout/grid_a_c_0".equals(obj)) {
                    return new N5(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for grid_a_c is invalid. Received: "));
            case BR.imageAspectRatio /* 186 */:
                if ("layout/grid_b_0".equals(obj)) {
                    return new O5(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for grid_b is invalid. Received: "));
            case BR.imageHeight /* 187 */:
                if ("layout/grid_b_square_0".equals(obj)) {
                    return new P5(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for grid_b_square is invalid. Received: "));
            case 188:
                if ("layout/grid_d_0".equals(obj)) {
                    return new R5(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for grid_d is invalid. Received: "));
            case 189:
                if ("layout/grid_d2_0".equals(obj)) {
                    return new Q5(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for grid_d2 is invalid. Received: "));
            case BR.imageUrl /* 190 */:
                if ("layout/grouping_view_fragment_0".equals(obj)) {
                    return new S5(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for grouping_view_fragment is invalid. Received: "));
            case BR.imageUrls /* 191 */:
                if ("layout/header_a_large_list_a_0".equals(obj)) {
                    return new T5(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for header_a_large_list_a is invalid. Received: "));
            case 192:
                if ("layout/header_a_large_list_d_room_0".equals(obj)) {
                    return new U5(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for header_a_large_list_d_room is invalid. Received: "));
            case BR.imageWidth /* 193 */:
                if ("layout/header_a_multiroom_default_tablet_0".equals(obj)) {
                    return new V5(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for header_a_multiroom_default_tablet is invalid. Received: "));
            case BR.impressionIds /* 194 */:
                if ("layout/header_a_multiroom_exclusive_tablet_0".equals(obj)) {
                    return new W5(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for header_a_multiroom_exclusive_tablet is invalid. Received: "));
            case BR.inLibrary /* 195 */:
                if ("layout/header_a_multiroom_grid_tablet_0".equals(obj)) {
                    return new X5(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for header_a_multiroom_grid_tablet is invalid. Received: "));
            case BR.includedLayoutMargins /* 196 */:
                if ("layout/header_a_multiroom_spotlight_tablet_0".equals(obj)) {
                    return new Y5(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for header_a_multiroom_spotlight_tablet is invalid. Received: "));
            case BR.indicatorColor /* 197 */:
                if ("layout/header_a_stacked_grid_a_0".equals(obj)) {
                    return new Z5(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for header_a_stacked_grid_a is invalid. Received: "));
            case BR.initials /* 198 */:
                if ("layout/header_a_swiping_grid_a_0".equals(obj)) {
                    return new C5822b6(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for header_a_swiping_grid_a is invalid. Received: "));
            case BR.invitee_first_name /* 199 */:
                if ("layout/header_a_swiping_grid_b_0".equals(obj)) {
                    return new C5839c6(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for header_a_swiping_grid_b is invalid. Received: "));
            case 200:
                if ("layout/header_a_swiping_grid_b_square_0".equals(obj)) {
                    return new C5856d6(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for header_a_swiping_grid_b_square is invalid. Received: "));
            default:
                return null;
        }
    }

    public static ViewDataBinding e(androidx.databinding.f fVar, View view, int i10, Object obj) {
        switch (i10) {
            case BR.inviter_email_id /* 201 */:
                if ("layout/header_a_swiping_grid_c_video_0".equals(obj)) {
                    return new C5873e6(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for header_a_swiping_grid_c_video is invalid. Received: "));
            case BR.isActionDisabled /* 202 */:
                if ("layout/header_a_swiping_grid_radio_recent_0".equals(obj)) {
                    return new C5890f6(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for header_a_swiping_grid_radio_recent is invalid. Received: "));
            case BR.isActionModeActive /* 203 */:
                if ("layout/header_b2_swiping_grid_c_0".equals(obj)) {
                    return new C5907g6(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for header_b2_swiping_grid_c is invalid. Received: "));
            case BR.isActivated /* 204 */:
                if (!"layout/header_b_artwork_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for header_b_artwork is invalid. Received: "));
                }
                Object[] objArrC = ViewDataBinding.C(fVar, view, 6, C5941i6.f72588i0, C5941i6.f72589j0);
                AbstractC5957j6 abstractC5957j6 = (AbstractC5957j6) objArrC[3];
                ConstraintLayout constraintLayout = (ConstraintLayout) objArrC[0];
                CustomImageView customImageView = (CustomImageView) objArrC[2];
                CustomImageView customImageView2 = (CustomImageView) objArrC[1];
                C5941i6 c5941i6 = new C5941i6(fVar, view, abstractC5957j6, constraintLayout, customImageView, customImageView2);
                c5941i6.f72590h0 = -1L;
                AbstractC5957j6 abstractC5957j7 = c5941i6.f72525X;
                if (abstractC5957j7 != null) {
                    abstractC5957j7.l = c5941i6;
                }
                c5941i6.f72526Y.setTag(null);
                c5941i6.f72527Z.setTag(null);
                c5941i6.f72528a0.setTag(null);
                view.setTag(R.id.dataBinding, c5941i6);
                c5941i6.x();
                return c5941i6;
            case BR.isAddMusicMode /* 205 */:
                if (!"layout/header_b_common_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for header_b_common is invalid. Received: "));
                }
                Object[] objArrC2 = ViewDataBinding.C(fVar, view, 4, null, null);
                C5974k6 c5974k6 = new C5974k6(fVar, view, (CustomTextView) objArrC2[3], (ImageView) objArrC2[2], (RelativeLayout) objArrC2[0], (AutosizeTextView) objArrC2[1]);
                c5974k6.f72791f0 = -1L;
                c5974k6.f72707X.setTag(null);
                c5974k6.f72708Y.setTag(null);
                c5974k6.f72709Z.setTag(null);
                c5974k6.f72710a0.setTag(null);
                view.setTag(R.id.dataBinding, c5974k6);
                c5974k6.x();
                return c5974k6;
            case BR.isAvailable /* 206 */:
                if ("layout/header_page_b_artwork_0".equals(obj)) {
                    return new C5991l6(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for header_page_b_artwork is invalid. Received: "));
            case 207:
                if ("layout/header_page_b_common_0".equals(obj)) {
                    return new C6025n6(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for header_page_b_common is invalid. Received: "));
            case BR.isButtonEnabled /* 208 */:
                if ("layout/header_page_c_a_0".equals(obj)) {
                    return new C6059p6(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for header_page_c_a is invalid. Received: "));
            case BR.isCloudIdUniversal /* 209 */:
                if ("layout/header_page_d_0".equals(obj)) {
                    return new C6092r6(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for header_page_d is invalid. Received: "));
            case BR.isCollaborative /* 210 */:
                if ("layout/header_page_e_0".equals(obj)) {
                    return new C6126t6(fVar, view);
                }
                if ("layout-w600dp/header_page_e_0".equals(obj)) {
                    return new C6143u6(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for header_page_e is invalid. Received: "));
            case BR.isDarkArtwork /* 211 */:
                if ("layout/header_page_f_0".equals(obj)) {
                    return new C6177w6(fVar, view);
                }
                if ("layout-w600dp/header_page_f_0".equals(obj)) {
                    return new C6194x6(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for header_page_f is invalid. Received: "));
            case BR.isDarkBG /* 212 */:
                if ("layout/header_page_h_param_basic_types_0".equals(obj)) {
                    return new C6228z6(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for header_page_h_param_basic_types is invalid. Received: "));
            case BR.isDarkBackground /* 213 */:
                if (!"layout/header_page_uber_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for header_page_uber is invalid. Received: "));
                }
                Object[] objArrC3 = ViewDataBinding.C(fVar, view, 2, null, null);
                A6 a10 = new A6(fVar, view, (CustomImageView) objArrC3[1], (LinearLayout) objArrC3[0]);
                a10.f69541a0 = -1L;
                ((CustomImageView) a10.f72574X).setTag(null);
                ((LinearLayout) a10.f72575Y).setTag(null);
                view.setTag(R.id.dataBinding, a10);
                a10.x();
                return a10;
            case BR.isDescriptionEnabled /* 214 */:
                if (!"layout/header_queue_autoplay_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for header_queue_autoplay is invalid. Received: "));
                }
                Object[] objArrC4 = ViewDataBinding.C(fVar, view, 4, null, C6.f69706a0);
                CustomTextView customTextView = (CustomTextView) objArrC4[1];
                C6 c10 = new C6(view, (ConstraintLayout) objArrC4[0], fVar, customTextView);
                c10.f69707Z = -1L;
                c10.f69611X.setTag(null);
                c10.f69612Y.setTag(null);
                view.setTag(R.id.dataBinding, c10);
                c10.x();
                return c10;
            case BR.isDescriptionVisible /* 215 */:
                if ("layout/header_queue_history_0".equals(obj)) {
                    return new E6(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for header_queue_history is invalid. Received: "));
            case BR.isDigitalMaster /* 216 */:
                if ("layout/header_queue_section_0".equals(obj)) {
                    return new G6(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for header_queue_section is invalid. Received: "));
            case BR.isDividerVisible /* 217 */:
                if (!"layout/header_queue_up_next_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for header_queue_up_next is invalid. Received: "));
                }
                Object[] objArrC5 = ViewDataBinding.C(fVar, view, 3, null, I6.f70152b0);
                I6 i11 = new I6(view, (ConstraintLayout) objArrC5[0], fVar, (CustomTextView) objArrC5[1]);
                i11.f70153a0 = -1L;
                i11.f70093X.setTag(null);
                i11.f70094Y.setTag(null);
                view.setTag(R.id.dataBinding, i11);
                i11.x();
                return i11;
            case BR.isDownloading /* 218 */:
                if ("layout/header_section_a_0".equals(obj)) {
                    return new K6(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for header_section_a is invalid. Received: "));
            case 219:
                if ("layout/header_section_a_library_0".equals(obj)) {
                    return new M6(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for header_section_a_library is invalid. Received: "));
            case BR.isEnabled /* 220 */:
                if (!"layout/header_section_a_listen_now_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for header_section_a_listen_now is invalid. Received: "));
                }
                Object[] objArrC6 = ViewDataBinding.C(fVar, view, 4, null, null);
                O6 o10 = new O6(view, (View) objArrC6[1], (ConstraintLayout) objArrC6[0], fVar, (CustomTextView) objArrC6[2], (CustomTextView) objArrC6[3]);
                o10.f70728f0 = -1L;
                o10.f70641X.setTag(null);
                o10.f70642Y.setTag(null);
                o10.f70643Z.setTag(null);
                o10.f70644a0.setTag(null);
                view.setTag(R.id.dataBinding, o10);
                o10.x();
                return o10;
            case BR.isExpanded /* 221 */:
                if (!"layout/header_section_a_recently_searched_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for header_section_a_recently_searched is invalid. Received: "));
                }
                Object[] objArrC7 = ViewDataBinding.C(fVar, view, 4, null, P6.f70814a0);
                View view2 = (View) objArrC7[1];
                ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrC7[0];
                P6 p8 = new P6(fVar, view, view2, constraintLayout2);
                p8.f70815Z = -1L;
                ((ConstraintLayout) p8.f71883Y).setTag(null);
                view.setTag(R.id.dataBinding, p8);
                p8.x();
                return p8;
            case BR.isExplanationVisible /* 222 */:
                if ("layout/header_section_a_shows_0".equals(obj)) {
                    return new R6(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for header_section_a_shows is invalid. Received: "));
            case BR.isExplicit /* 223 */:
                if ("layout/header_section_b_0".equals(obj)) {
                    return new V6(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for header_section_b is invalid. Received: "));
            case 224:
                if ("layout/header_section_b2_0".equals(obj)) {
                    return new T6(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for header_section_b2 is invalid. Received: "));
            case BR.isFirst /* 225 */:
                if (!"layout/header_section_e_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for header_section_e is invalid. Received: "));
                }
                Object[] objArrC8 = ViewDataBinding.C(fVar, view, 3, null, null);
                Z6 z10 = new Z6(fVar, view, (LinearLayout) objArrC8[0], (CustomTextView) objArrC8[2], (View) objArrC8[1]);
                z10.f71707c0 = -1L;
                z10.k(InterfaceC6171w0.class);
                z10.f71430X.setTag(null);
                z10.f71431Y.setTag(null);
                z10.f71432Z.setTag(null);
                view.setTag(R.id.dataBinding, z10);
                z10.x();
                return z10;
            case BR.isFloatingSearchBarHidden /* 226 */:
                if (!"layout/header_section_e2_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for header_section_e2 is invalid. Received: "));
                }
                Object[] objArrC9 = ViewDataBinding.C(fVar, view, 3, null, null);
                X6 x10 = new X6(fVar, view, (LinearLayout) objArrC9[0], (CustomTextView) objArrC9[2], (View) objArrC9[1]);
                x10.f71530c0 = -1L;
                x10.k(InterfaceC6171w0.class);
                x10.f71430X.setTag(null);
                x10.f71431Y.setTag(null);
                x10.f71432Z.setTag(null);
                view.setTag(R.id.dataBinding, x10);
                x10.x();
                return x10;
            case BR.isFollowButtonInactive /* 227 */:
                if (!"layout/header_section_e3_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for header_section_e3 is invalid. Received: "));
                }
                Object[] objArrC10 = ViewDataBinding.C(fVar, view, 3, null, null);
                Y6 y10 = new Y6(fVar, view, (LinearLayout) objArrC10[0], (CustomTextView) objArrC10[2], (View) objArrC10[1]);
                y10.f71624c0 = -1L;
                y10.k(InterfaceC6171w0.class);
                y10.f71430X.setTag(null);
                y10.f71431Y.setTag(null);
                y10.f71432Z.setTag(null);
                view.setTag(R.id.dataBinding, y10);
                y10.x();
                return y10;
            case BR.isGreyedOut /* 228 */:
                if ("layout/header_section_multiroom_0".equals(obj)) {
                    return new C5823b7(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for header_section_multiroom is invalid. Received: "));
            case BR.isGroup /* 229 */:
                if ("layout/header_social_onboarding_0".equals(obj)) {
                    return new C5840c7(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for header_social_onboarding is invalid. Received: "));
            case BR.isHidden /* 230 */:
                if (!"layout/header_swiping_button_b_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for header_swiping_button_b is invalid. Received: "));
                }
                Object[] objArrC11 = ViewDataBinding.C(fVar, view, 3, null, null);
                C5874e7 c5874e7 = new C5874e7(fVar, view, (LinearLayout) objArrC11[0], (ImageView) objArrC11[1], (CustomTextView) objArrC11[2]);
                c5874e7.f72235e0 = -1L;
                c5874e7.f72140X.setTag(null);
                c5874e7.f72141Y.setTag(null);
                c5874e7.f72142Z.setTag(null);
                view.setTag(R.id.dataBinding, c5874e7);
                c5874e7.x();
                return c5874e7;
            case BR.isInUberHeader /* 231 */:
                if ("layout/header_swiping_grid_multiroom_0".equals(obj)) {
                    return new C5891f7(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for header_swiping_grid_multiroom is invalid. Received: "));
            case BR.isInitialized /* 232 */:
                if ("layout/inapp_banner_0".equals(obj)) {
                    return new C5925h7(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for inapp_banner is invalid. Received: "));
            case BR.isItemSelected /* 233 */:
                if (!"layout/insert_light_identity_layout_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for insert_light_identity_layout is invalid. Received: "));
                }
                Object[] objArrC12 = ViewDataBinding.C(fVar, view, 8, null, C5958j7.f72715l0);
                CustomTextView customTextView2 = (CustomTextView) objArrC12[7];
                C5958j7 c5958j7 = new C5958j7(fVar, view, customTextView2, (CustomImageView) objArrC12[3], (LinearLayout) objArrC12[2], (Monogram) objArrC12[4], (CustomTextView) objArrC12[1], (LinearLayout) objArrC12[0], (CustomEditText) objArrC12[5]);
                c5958j7.f72716k0 = -1L;
                c5958j7.f72592Y.setTag(null);
                c5958j7.f72593Z.setTag(null);
                c5958j7.f72594a0.setTag(null);
                c5958j7.f72595b0.setTag(null);
                c5958j7.f72596c0.setTag(null);
                c5958j7.f72597d0.setTag(null);
                view.setTag(R.id.dataBinding, c5958j7);
                c5958j7.x();
                return c5958j7;
            case BR.isLast /* 234 */:
                if (!"layout/instagram_background_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for instagram_background is invalid. Received: "));
                }
                C5975k7 c5975k7 = new C5975k7(fVar, view, (CustomImageView) ViewDataBinding.C(fVar, view, 1, null, null)[0]);
                c5975k7.f72792Z = -1L;
                ((CustomImageView) c5975k7.f71882X).setTag(null);
                view.setTag(R.id.dataBinding, c5975k7);
                c5975k7.x();
                return c5975k7;
            case BR.isLaunchAsLibraryItem /* 235 */:
                if (!"layout/instagram_lyrics_sticker_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for instagram_lyrics_sticker is invalid. Received: "));
                }
                Object[] objArrC13 = ViewDataBinding.C(fVar, view, 11, null, C6009m7.f72955h0);
                CustomTextView customTextView3 = (CustomTextView) objArrC13[5];
                CustomImageView customImageView3 = (CustomImageView) objArrC13[3];
                View view3 = (View) objArrC13[9];
                CustomTextView customTextView4 = (CustomTextView) objArrC13[1];
                CustomTextView customTextView5 = (CustomTextView) objArrC13[2];
                CustomTextView customTextView6 = (CustomTextView) objArrC13[4];
                C6009m7 c6009m7 = new C6009m7(view, view3, fVar, customImageView3, customTextView3, customTextView4, customTextView5, customTextView6);
                c6009m7.f72956g0 = -1L;
                c6009m7.k(InterfaceC6171w0.class);
                c6009m7.f72862X.setTag(null);
                c6009m7.f72863Y.setTag(null);
                c6009m7.f72865a0.setTag(null);
                c6009m7.f72866b0.setTag(null);
                ((ConstraintLayout) objArrC13[0]).setTag(null);
                c6009m7.f72867c0.setTag(null);
                view.setTag(R.id.dataBinding, c6009m7);
                c6009m7.x();
                return c6009m7;
            case BR.isLive /* 236 */:
                if (!"layout/instagram_sticker_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for instagram_sticker is invalid. Received: "));
                }
                Object[] objArrC14 = ViewDataBinding.C(fVar, view, 6, null, C6026n7.f73045c0);
                CustomImageView customImageView4 = (CustomImageView) objArrC14[1];
                CustomTextView customTextView7 = (CustomTextView) objArrC14[2];
                CustomTextView customTextView8 = (CustomTextView) objArrC14[3];
                C6026n7 c6026n7 = new C6026n7(fVar, view, 1);
                c6026n7.f73092X = customImageView4;
                c6026n7.f73093Y = customTextView7;
                c6026n7.f73094Z = customTextView8;
                c6026n7.f73046b0 = -1L;
                c6026n7.k(InterfaceC6171w0.class);
                ((CustomImageView) c6026n7.f73092X).setTag(null);
                ((CustomTextView) c6026n7.f73093Y).setTag(null);
                ((CustomTextView) c6026n7.f73094Z).setTag(null);
                ((FrameLayout) objArrC14[0]).setTag(null);
                view.setTag(R.id.dataBinding, c6026n7);
                c6026n7.x();
                return c6026n7;
            case BR.isLoading /* 237 */:
                if ("layout/item_find_contacts_0".equals(obj)) {
                    return new C6060p7(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for item_find_contacts is invalid. Received: "));
            case BR.isLyricRtl /* 238 */:
                if ("layout/item_player_action_sheet_0".equals(obj)) {
                    return new C6077q7(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for item_player_action_sheet is invalid. Received: "));
            case BR.isMadeForYou /* 239 */:
                if ("layout/item_preference_title_description_0".equals(obj)) {
                    return new C6110s7(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for item_preference_title_description is invalid. Received: "));
            case 240:
                if ("layout/item_preference_user_profile_0".equals(obj)) {
                    return new C6127t7(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for item_preference_user_profile is invalid. Received: "));
            case BR.isPageHeader /* 241 */:
                if ("layout/item_share_playlist_0".equals(obj)) {
                    return new C6161v7(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for item_share_playlist is invalid. Received: "));
            case BR.isPiP /* 242 */:
                if ("layout/item_sharing_option_0".equals(obj)) {
                    return new C6178w7(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for item_sharing_option is invalid. Received: "));
            case BR.isPlayerVisible /* 243 */:
                if ("layout/item_sort_submenu_0".equals(obj)) {
                    return new C6212y7(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for item_sort_submenu is invalid. Received: "));
            case BR.isPlaying /* 244 */:
                if ("layout/large_link_list_0".equals(obj)) {
                    return new A7(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for large_link_list is invalid. Received: "));
            case BR.isPlaylist /* 245 */:
                if ("layout/large_list_a_0".equals(obj)) {
                    return new B7(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for large_list_a is invalid. Received: "));
            case BR.isPointerOnTop /* 246 */:
                if ("layout/large_list_a_item_0".equals(obj)) {
                    return new D7(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for large_list_a_item is invalid. Received: "));
            case BR.isPreviewPlaying /* 247 */:
                if ("layout/large_list_a_item_library_0".equals(obj)) {
                    return new E7(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for large_list_a_item_library is invalid. Received: "));
            case BR.isProfileEditMode /* 248 */:
                if ("layout/large_list_b_item_0".equals(obj)) {
                    return new G7(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for large_list_b_item is invalid. Received: "));
            case BR.isPronunciationRtl /* 249 */:
                if ("layout/large_list_c2_item_0".equals(obj)) {
                    return new J7(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for large_list_c2_item is invalid. Received: "));
            case BR.isSeeAllInvisible /* 250 */:
                if ("layout/large_list_c_item_0".equals(obj)) {
                    return new L7(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for large_list_c_item is invalid. Received: "));
            default:
                return null;
        }
    }

    public static ViewDataBinding f(androidx.databinding.f fVar, View view, int i10, Object obj) {
        switch (i10) {
            case BR.isSeeAllVisible /* 251 */:
                if ("layout/large_list_d2_station_0".equals(obj)) {
                    return new N7(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for large_list_d2_station is invalid. Received: "));
            case BR.isSelectAllChecked /* 252 */:
                if ("layout/large_list_d2_station_param_basic_types_0".equals(obj)) {
                    return new P7(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for large_list_d2_station_param_basic_types is invalid. Received: "));
            case BR.isSelected /* 253 */:
                if (!"layout/large_list_d3_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for large_list_d3 is invalid. Received: "));
                }
                Object[] objArrC = ViewDataBinding.C(fVar, view, 13, null, R7.f71003q0);
                CustomTextView customTextView = (CustomTextView) objArrC[2];
                CustomTextView customTextView2 = (CustomTextView) objArrC[4];
                View view2 = (View) objArrC[6];
                CustomImageView customImageView = (CustomImageView) objArrC[1];
                CustomTextView customTextView3 = (CustomTextView) objArrC[5];
                CustomTextView customTextView4 = (CustomTextView) objArrC[3];
                R7 r10 = new R7(view, view2, fVar, customImageView, customTextView, customTextView2, customTextView3, customTextView4);
                r10.f71004p0 = -1L;
                r10.f70892X.setTag(null);
                r10.f70893Y.setTag(null);
                r10.f70894Z.setTag(null);
                r10.f70895a0.setTag(null);
                ((ConstraintLayout) objArrC[0]).setTag(null);
                r10.f70896b0.setTag(null);
                r10.f70897c0.setTag(null);
                view.setTag(R.id.dataBinding, r10);
                r10.x();
                return r10;
            case BR.isShowOffYourPlaylistMode /* 254 */:
                if ("layout/large_list_d_artist_multiroom_0".equals(obj)) {
                    return new T7(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for large_list_d_artist_multiroom is invalid. Received: "));
            case 255:
                if ("layout/large_list_d_multiroom_0".equals(obj)) {
                    return new V7(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for large_list_d_multiroom is invalid. Received: "));
            case 256:
                if ("layout/large_list_d_room_0".equals(obj)) {
                    return new W7(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for large_list_d_room is invalid. Received: "));
            case BR.isSwipingActionSupported /* 257 */:
                if ("layout/large_list_e_item_0".equals(obj)) {
                    return new Y7(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for large_list_e_item is invalid. Received: "));
            case BR.isTableTopPosture /* 258 */:
                if ("layout/large_list_item_0".equals(obj)) {
                    return new C5807a8(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for large_list_item is invalid. Received: "));
            case BR.isTabletPortrait /* 259 */:
                if (!"layout/layout_create_new_playlist_button_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for layout_create_new_playlist_button is invalid. Received: "));
                }
                Object[] objArrC2 = ViewDataBinding.C(fVar, view, 3, null, C5841c8.f72002a0);
                LinearLayout linearLayout = (LinearLayout) objArrC2[0];
                CustomImageView customImageView2 = (CustomImageView) objArrC2[1];
                C5841c8 c5841c8 = new C5841c8(fVar, view, linearLayout, customImageView2);
                c5841c8.f72003Z = -1L;
                c5841c8.f71927X.setTag(null);
                view.setTag(R.id.dataBinding, c5841c8);
                c5841c8.x();
                return c5841c8;
            case BR.isTitleEditable /* 260 */:
                if ("layout/layout_currently_playing_header_0".equals(obj)) {
                    return new C5875e8(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for layout_currently_playing_header is invalid. Received: "));
            case BR.isTitleVisible /* 261 */:
                if (!"layout/layout_player_button_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for layout_player_button is invalid. Received: "));
                }
                Object[] objArrC3 = ViewDataBinding.C(fVar, view, 4, null, C5909g8.f72427Z);
                MaterialCardView materialCardView = (MaterialCardView) objArrC3[0];
                C5909g8 c5909g8 = new C5909g8(fVar, view, materialCardView);
                c5909g8.f72428Y = -1L;
                c5909g8.f72327X.setTag(null);
                view.setTag(R.id.dataBinding, c5909g8);
                c5909g8.x();
                return c5909g8;
            case BR.isTrackActionVisible /* 262 */:
                if ("layout/layout_player_buttons_0".equals(obj)) {
                    return new C5943i8(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for layout_player_buttons is invalid. Received: "));
            case BR.isUberHeader /* 263 */:
                if ("layout/layout_upsell_0".equals(obj)) {
                    return new C5976k8(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for layout_upsell is invalid. Received: "));
            case BR.isUsedInSwipingLists /* 264 */:
                if (!"layout/library_artist_details_with_no_content_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for library_artist_details_with_no_content is invalid. Received: "));
                }
                Object[] objArrC4 = ViewDataBinding.C(fVar, view, 4, C6010m8.f72957d0, null);
                C6010m8 c6010m8 = new C6010m8(fVar, view, (CustomTextView) objArrC4[2], (LinearLayout) objArrC4[0], (AbstractC6027n8) objArrC4[3]);
                c6010m8.f72958c0 = -1L;
                c6010m8.f72871X.setTag(null);
                c6010m8.f72872Y.setTag(null);
                AbstractC6027n8 abstractC6027n8 = c6010m8.f72873Z;
                if (abstractC6027n8 != null) {
                    abstractC6027n8.l = c6010m8;
                }
                ((LinearLayout) objArrC4[1]).setTag(null);
                view.setTag(R.id.dataBinding, c6010m8);
                c6010m8.x();
                return c6010m8;
            case BR.itemChecked /* 265 */:
                if ("layout/library_button_b_0".equals(obj)) {
                    return new C6044o8(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for library_button_b is invalid. Received: "));
            case BR.label /* 266 */:
                if (!"layout/library_detail_page_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for library_detail_page is invalid. Received: "));
                }
                C6061p8 c6061p8 = new C6061p8(fVar, view, (FrameLayout) ViewDataBinding.C(fVar, view, 1, null, null)[0]);
                c6061p8.f73195Y = -1L;
                c6061p8.f69581X.setTag(null);
                view.setTag(R.id.dataBinding, c6061p8);
                c6061p8.x();
                return c6061p8;
            case BR.labelColor /* 267 */:
                if ("layout/library_details_header_0".equals(obj)) {
                    return new C6078q8(fVar, view);
                }
                if ("layout-sw600dp/library_details_header_0".equals(obj)) {
                    return new C6094r8(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for library_details_header is invalid. Received: "));
            case BR.labelViews /* 268 */:
                if (!"layout/library_details_page_fragment_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for library_details_page_fragment is invalid. Received: "));
                }
                Object[] objArrC5 = ViewDataBinding.C(fVar, view, 15, C6128t8.f73556q0, C6128t8.f73557r0);
                AppBarLayout appBarLayout = (AppBarLayout) objArrC5[12];
                CustomImageView customImageView3 = (CustomImageView) objArrC5[4];
                AbstractC6145u8 abstractC6145u8 = (AbstractC6145u8) objArrC5[6];
                ConstraintLayout constraintLayout = (ConstraintLayout) objArrC5[5];
                NestedCoordinatorLayout nestedCoordinatorLayout = (NestedCoordinatorLayout) objArrC5[1];
                LinearLayout linearLayout2 = (LinearLayout) objArrC5[0];
                A2 a10 = (A2) objArrC5[8];
                C6128t8 c6128t8 = new C6128t8(fVar, view, appBarLayout, customImageView3, abstractC6145u8, constraintLayout, nestedCoordinatorLayout, linearLayout2, a10, (LinearLayoutCompat) objArrC5[13], (AbstractC6145u8) objArrC5[7], (p338q8.T0) objArrC5[9], (CollapsingToolbarLayout) objArrC5[2], (CustomTextView) objArrC5[14]);
                c6128t8.f73558p0 = -1L;
                c6128t8.k(InterfaceC6171w0.class);
                c6128t8.f73438Y.setTag(null);
                AbstractC6145u8 abstractC6145u9 = c6128t8.f73439Z;
                if (abstractC6145u9 != null) {
                    abstractC6145u9.l = c6128t8;
                }
                c6128t8.f73440a0.setTag(null);
                c6128t8.f73441b0.setTag(null);
                c6128t8.f73442c0.setTag(null);
                A2 a11 = c6128t8.f73443d0;
                if (a11 != null) {
                    a11.l = c6128t8;
                }
                AbstractC6145u8 abstractC6145u10 = c6128t8.f73445f0;
                if (abstractC6145u10 != null) {
                    abstractC6145u10.l = c6128t8;
                }
                ((LinearLayoutCompat) objArrC5[3]).setTag(null);
                p338q8.T0 t9 = c6128t8.f73446g0;
                if (t9 != null) {
                    t9.l = c6128t8;
                }
                c6128t8.f73447h0.setTag(null);
                view.setTag(R.id.dataBinding, c6128t8);
                c6128t8.x();
                return c6128t8;
            case BR.likeCount /* 269 */:
                if (!"layout/library_details_search_bar_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for library_details_search_bar is invalid. Received: "));
                }
                Object[] objArrC6 = ViewDataBinding.C(fVar, view, 5, null, C6162v8.f73700c0);
                C6162v8 c6162v8 = new C6162v8(fVar, view, (ConstraintLayout) objArrC6[0], (CustomSearchView) objArrC6[4], (RelativeLayout) objArrC6[1]);
                c6162v8.f73701b0 = -1L;
                c6162v8.f73628X.setTag(null);
                c6162v8.f73630Z.setTag(null);
                view.setTag(R.id.dataBinding, c6162v8);
                c6162v8.x();
                return c6162v8;
            case BR.likeEnabled /* 270 */:
                if ("layout/library_main_0".equals(obj)) {
                    Object[] objArrC7 = ViewDataBinding.C(fVar, view, 6, null, C6179w8.f73774b0);
                    LinearLayout linearLayout3 = (LinearLayout) objArrC7[0];
                    C6179w8 c6179w8 = new C6179w8(fVar, view, linearLayout3, null, null);
                    c6179w8.f73775a0 = -1L;
                    ((LinearLayout) c6179w8.f72574X).setTag(null);
                    view.setTag(R.id.dataBinding, c6179w8);
                    c6179w8.x();
                    return c6179w8;
                }
                if (!"layout-w600dp/library_main_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for library_main is invalid. Received: "));
                }
                Object[] objArrC8 = ViewDataBinding.C(fVar, view, 8, null, C6196x8.f73848b0);
                LinearLayout linearLayout4 = (LinearLayout) objArrC8[2];
                FrameLayout frameLayout = (FrameLayout) objArrC8[0];
                C6196x8 c6196x8 = new C6196x8(fVar, view, linearLayout4, frameLayout, (TabLayout) objArrC8[1]);
                c6196x8.f73849a0 = -1L;
                ((FrameLayout) c6196x8.f72575Y).setTag(null);
                ((TabLayout) c6196x8.f72576Z).setTag(null);
                view.setTag(R.id.dataBinding, c6196x8);
                c6196x8.x();
                return c6196x8;
            case BR.likeState /* 271 */:
                if ("layout/library_search_layout_0".equals(obj)) {
                    return new C6230z8(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for library_search_layout is invalid. Received: "));
            case BR.lineSpacing /* 272 */:
                if ("layout/library_update_banner_0".equals(obj)) {
                    return new C8(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for library_update_banner is invalid. Received: "));
            case BR.lineText /* 273 */:
                if ("layout/library_update_banner_basic_param_types_0".equals(obj)) {
                    return new B8(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for library_update_banner_basic_param_types is invalid. Received: "));
            case BR.lines /* 274 */:
                if ("layout/link_block_multiroom_0".equals(obj)) {
                    return new F8(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for link_block_multiroom is invalid. Received: "));
            case BR.live /* 275 */:
                if (!"layout/link_item_param_basic_types_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for link_item_param_basic_types is invalid. Received: "));
                }
                Object[] objArrC9 = ViewDataBinding.C(fVar, view, 2, null, null);
                H8 h10 = new H8(view, (ConstraintLayout) objArrC9[0], fVar, (CustomTextView) objArrC9[1]);
                h10.f70097a0 = -1L;
                h10.f70011X.setTag(null);
                h10.f70012Y.setTag(null);
                view.setTag(R.id.dataBinding, h10);
                h10.x();
                return h10;
            case BR.loaderMessage /* 276 */:
                if (!"layout/list_item_actionsheet_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for list_item_actionsheet is invalid. Received: "));
                }
                Object[] objArrC10 = ViewDataBinding.C(fVar, view, 4, null, null);
                K8 k10 = new K8(fVar, view, (TintableImageView) objArrC10[1], (LinearLayout) objArrC10[0], (CustomTextView) objArrC10[2], (TintableImageView) objArrC10[3]);
                k10.f70345g0 = -1L;
                k10.f70271X.setTag(null);
                k10.f70272Y.setTag(null);
                k10.f70273Z.setTag(null);
                k10.f70274a0.setTag(null);
                view.setTag(R.id.dataBinding, k10);
                k10.x();
                return k10;
            case BR.loading /* 277 */:
                if (!"layout/list_item_actionsheet_title_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for list_item_actionsheet_title is invalid. Received: "));
                }
                Object[] objArrC11 = ViewDataBinding.C(fVar, view, 2, null, null);
                L8 l10 = new L8(fVar, view, (CustomTextView) objArrC11[1]);
                l10.f70439Z = -1L;
                l10.f73176X.setTag(null);
                ((ConstraintLayout) objArrC11[0]).setTag(null);
                view.setTag(R.id.dataBinding, l10);
                l10.x();
                return l10;
            case BR.lyrics /* 278 */:
                if ("layout/list_item_collab_invitee_0".equals(obj)) {
                    return new N8(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for list_item_collab_invitee is invalid. Received: "));
            case BR.lyricsButtonOnClickListener /* 279 */:
                if (!"layout/list_item_collaborator_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for list_item_collaborator is invalid. Received: "));
                }
                Object[] objArrC12 = ViewDataBinding.C(fVar, view, 5, null, null);
                O8 o10 = new O8(fVar, view, (Monogram) objArrC12[1], (CustomImageView) objArrC12[2], (AutosizeTextView) objArrC12[4], (AutosizeTextView) objArrC12[3]);
                o10.f70753e0 = -1L;
                ((ConstraintLayout) objArrC12[0]).setTag(null);
                ((Monogram) o10.f73229a0).setTag(null);
                ((CustomImageView) o10.f73230b0).setTag(null);
                ((AutosizeTextView) o10.f73226X).setTag(null);
                ((AutosizeTextView) o10.f73231c0).setTag(null);
                view.setTag(R.id.dataBinding, o10);
                o10.x();
                return o10;
            case BR.margin /* 280 */:
                if (!"layout/list_item_collaborator_reaction_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for list_item_collaborator_reaction is invalid. Received: "));
                }
                Object[] objArrC13 = ViewDataBinding.C(fVar, view, 5, null, null);
                Q8 q10 = new Q8(fVar, view, (Monogram) objArrC13[1], (CustomImageView) objArrC13[2], (CustomTextView) objArrC13[4], (AutosizeTextView) objArrC13[3]);
                q10.f70910e0 = -1L;
                ((ConstraintLayout) objArrC13[0]).setTag(null);
                q10.f70820X.setTag(null);
                q10.f70821Y.setTag(null);
                q10.f70822Z.setTag(null);
                q10.f70823a0.setTag(null);
                view.setTag(R.id.dataBinding, q10);
                q10.x();
                return q10;
            case BR.marginTop /* 281 */:
                if (!"layout/list_item_reactions_summary_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for list_item_reactions_summary is invalid. Received: "));
                }
                Object[] objArrC14 = ViewDataBinding.C(fVar, view, 5, null, null);
                R8 r11 = new R8(fVar, view, (Monogram) objArrC14[1], (CustomImageView) objArrC14[2], (CustomTextView) objArrC14[4], (AutosizeTextView) objArrC14[3]);
                r11.f71005e0 = -1L;
                ((ConstraintLayout) objArrC14[0]).setTag(null);
                r11.f70820X.setTag(null);
                r11.f70821Y.setTag(null);
                r11.f70822Z.setTag(null);
                r11.f70823a0.setTag(null);
                view.setTag(R.id.dataBinding, r11);
                r11.x();
                return r11;
            case BR.maskCornerRadiusBottom /* 282 */:
                if (!"layout/listen_now_page_header_c2_profile_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for listen_now_page_header_c2_profile is invalid. Received: "));
                }
                Object[] objArrC15 = ViewDataBinding.C(fVar, view, 5, null, T8.f71183i0);
                T8 t10 = new T8(fVar, view, (ConstraintLayout) objArrC15[0], (AutosizeTextView) objArrC15[1], (View) objArrC15[4], (CustomImageView) objArrC15[2], (Monogram) objArrC15[3]);
                t10.f71184h0 = -1L;
                t10.f71088X.setTag(null);
                t10.f71089Y.setTag(null);
                t10.f71091a0.setTag(null);
                t10.f71092b0.setTag(null);
                view.setTag(R.id.dataBinding, t10);
                t10.x();
                return t10;
            case BR.maskCornerRadiusTop /* 283 */:
                if (!"layout/listitem_manage_sub_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for listitem_manage_sub is invalid. Received: "));
                }
                Object[] objArrC16 = ViewDataBinding.C(fVar, view, 3, null, U8.f71249a0);
                U8 u9 = new U8(fVar, view, (CustomTextView) objArrC16[1]);
                u9.f71250Z = -1L;
                ((ConstraintLayout) objArrC16[0]).setTag(null);
                u9.f73176X.setTag(null);
                view.setTag(R.id.dataBinding, u9);
                u9.x();
                return u9;
            case BR.maskResource /* 284 */:
                if (!"layout/live_radio_showcase_header_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for live_radio_showcase_header is invalid. Received: "));
                }
                Object[] objArrC17 = ViewDataBinding.C(fVar, view, 7, null, W8.f71438f0);
                ImageView imageView = (ImageView) objArrC17[3];
                ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrC17[0];
                CustomTextView customTextView5 = (CustomTextView) objArrC17[2];
                CustomTextView customTextView6 = (CustomTextView) objArrC17[1];
                W8 w10 = new W8(fVar, view, imageView, constraintLayout2, customTextView5, customTextView6);
                w10.f71439e0 = -1L;
                w10.f71347X.setTag(null);
                w10.f71348Y.setTag(null);
                w10.f71349Z.setTag(null);
                w10.f71350a0.setTag(null);
                view.setTag(R.id.dataBinding, w10);
                w10.x();
                return w10;
            case BR.maskShapeAppearanceOverlayResource /* 285 */:
                if (!"layout/live_radio_tile_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for live_radio_tile is invalid. Received: "));
                }
                Object[] objArrC18 = ViewDataBinding.C(fVar, view, 2, null, null);
                Y8 y10 = new Y8(fVar, view, (CustomImageView) objArrC18[1], (MaterialCardView) objArrC18[0]);
                y10.f71635c0 = -1L;
                y10.f71540X.setTag(null);
                y10.f71541Y.setTag(null);
                view.setTag(R.id.dataBinding, y10);
                y10.x();
                return y10;
            case BR.maxLevelText /* 286 */:
                if ("layout/live_vertical_space_0".equals(obj)) {
                    return new Z8(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for live_vertical_space is invalid. Received: "));
            case BR.memoryUsageString /* 287 */:
                if (!"layout/lyrics_bg_translation_line_karaoke_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for lyrics_bg_translation_line_karaoke is invalid. Received: "));
                }
                C5825b9 c5825b9 = new C5825b9(fVar, view, (CustomTextView) ViewDataBinding.C(fVar, view, 1, null, null)[0]);
                c5825b9.f71929Y = -1L;
                c5825b9.f71842X.setTag(null);
                view.setTag(R.id.dataBinding, c5825b9);
                c5825b9.x();
                return c5825b9;
            case BR.menuAction /* 288 */:
                if (!"layout/lyrics_body_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for lyrics_body is invalid. Received: "));
                }
                Object[] objArrC19 = ViewDataBinding.C(fVar, view, 3, null, null);
                C5859d9 c5859d9 = new C5859d9(view, (ConstraintLayout) objArrC19[0], fVar, (CustomTextView) objArrC19[1], (CustomTextView) objArrC19[2]);
                c5859d9.f72159d0 = -1L;
                c5859d9.f72005X.setTag(null);
                c5859d9.f72006Y.setTag(null);
                c5859d9.f72007Z.setTag(null);
                view.setTag(R.id.dataBinding, c5859d9);
                c5859d9.x();
                return c5859d9;
            case BR.menuIcon /* 289 */:
                if (!"layout/lyrics_error_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for lyrics_error is invalid. Received: "));
                }
                C5893f9 c5893f9 = new C5893f9(fVar, view, (CustomTextView) ViewDataBinding.C(fVar, view, 1, null, null)[0]);
                c5893f9.f72328Y = -1L;
                c5893f9.f72241X.setTag(null);
                view.setTag(R.id.dataBinding, c5893f9);
                c5893f9.x();
                return c5893f9;
            case BR.menuItem /* 290 */:
                if (!"layout/lyrics_header_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for lyrics_header is invalid. Received: "));
                }
                Object[] objArrC20 = ViewDataBinding.C(fVar, view, 4, null, null);
                C5927h9 c5927h9 = new C5927h9(fVar, view, (CustomTextView) objArrC20[3], (ConstraintLayout) objArrC20[0], (CustomTextView) objArrC20[2], (NowPlayingContentView) objArrC20[1]);
                c5927h9.f72543d0 = -1L;
                c5927h9.f72430X.setTag(null);
                c5927h9.f72431Y.setTag(null);
                c5927h9.f72432Z.setTag(null);
                c5927h9.f72433a0.setTag(null);
                view.setTag(R.id.dataBinding, c5927h9);
                c5927h9.x();
                return c5927h9;
            case BR.message /* 291 */:
                if (!"layout/lyrics_karaoke_non_breaking_span_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for lyrics_karaoke_non_breaking_span is invalid. Received: "));
                }
                C5960j9 c5960j9 = new C5960j9(fVar, view, (LinearLayout) ViewDataBinding.C(fVar, view, 1, null, null)[0]);
                c5960j9.f72722Y = -1L;
                c5960j9.f72609X.setTag(null);
                view.setTag(R.id.dataBinding, c5960j9);
                c5960j9.x();
                return c5960j9;
            case BR.minHeightCollapsingToolbar /* 292 */:
                if (!"layout/lyrics_line_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for lyrics_line is invalid. Received: "));
                }
                Object[] objArrC21 = ViewDataBinding.C(fVar, view, 4, null, null);
                C5994l9 c5994l9 = new C5994l9(fVar, view, (CustomTextView) objArrC21[2], (CustomTextView) objArrC21[3], (CustomTextView) objArrC21[1], (ConstraintLayout) objArrC21[0]);
                c5994l9.f72876g0 = -1L;
                c5994l9.f72797X.setTag(null);
                c5994l9.f72798Y.setTag(null);
                c5994l9.f72799Z.setTag(null);
                c5994l9.f72800a0.setTag(null);
                view.setTag(R.id.dataBinding, c5994l9);
                c5994l9.x();
                return c5994l9;
            case BR.minLevelText /* 293 */:
                if (!"layout/lyrics_line_instrumental_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for lyrics_line_instrumental is invalid. Received: "));
                }
                Object[] objArrC22 = ViewDataBinding.C(fVar, view, 4, null, C6028n9.f73056c0);
                C6028n9 c6028n9 = new C6028n9(fVar, view, (ImageView) objArrC22[1], (ImageView) objArrC22[2], (ImageView) objArrC22[3], (ConstraintLayout) objArrC22[0]);
                c6028n9.f73057b0 = -1L;
                c6028n9.f72962a0.setTag(null);
                view.setTag(R.id.dataBinding, c6028n9);
                c6028n9.x();
                return c6028n9;
            case BR.moduleFcKind /* 294 */:
                if (!"layout/lyrics_line_karaoke_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for lyrics_line_karaoke is invalid. Received: "));
                }
                Object[] objArrC23 = ViewDataBinding.C(fVar, view, 3, null, C6062p9.f73196e0);
                C6062p9 c6062p9 = new C6062p9(fVar, view, (FullWidthAlphaGradientFlexboxLayout) objArrC23[2], (FullWidthAlphaGradientFlexboxLayout) objArrC23[1], (ConstraintLayout) objArrC23[0]);
                c6062p9.f73197d0 = -1L;
                c6062p9.f73129Y.setTag(null);
                c6062p9.f73130Z.setTag(null);
                view.setTag(R.id.dataBinding, c6062p9);
                c6062p9.x();
                return c6062p9;
            case BR.month /* 295 */:
                if (!"layout/lyrics_line_static_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for lyrics_line_static is invalid. Received: "));
                }
                C6095r9 c6095r9 = new C6095r9(fVar, view, (CustomTextView) ViewDataBinding.C(fVar, view, 1, null, null)[0]);
                c6095r9.f73381Z = -1L;
                c6095r9.f73283X.setTag(null);
                view.setTag(R.id.dataBinding, c6095r9);
                c6095r9.x();
                return c6095r9;
            case BR.monthTextColor /* 296 */:
                if (!"layout/lyrics_line_static_writers_credits_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for lyrics_line_static_writers_credits is invalid. Received: "));
                }
                C6129t9 c6129t9 = new C6129t9(fVar, view, (CustomTextView) ViewDataBinding.C(fVar, view, 1, null, null)[0]);
                c6129t9.f73559Z = -1L;
                c6129t9.f73455X.setTag(null);
                view.setTag(R.id.dataBinding, c6129t9);
                c6129t9.x();
                return c6129t9;
            case BR.navBarHeight /* 297 */:
                if (!"layout/lyrics_line_writers_credits_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for lyrics_line_writers_credits is invalid. Received: "));
                }
                Object[] objArrC24 = ViewDataBinding.C(fVar, view, 4, null, null);
                C6163v9 c6163v9 = new C6163v9(fVar, view, (ImageView) objArrC24[2], (CustomTextView) objArrC24[3], (CustomTextView) objArrC24[1]);
                c6163v9.f73702d0 = -1L;
                c6163v9.f73632X.setTag(null);
                c6163v9.f73633Y.setTag(null);
                ((ConstraintLayout) objArrC24[0]).setTag(null);
                c6163v9.f73634Z.setTag(null);
                view.setTag(R.id.dataBinding, c6163v9);
                c6163v9.x();
                return c6163v9;
            case BR.navTabsHeight /* 298 */:
                if (!"layout/lyrics_pronunciation_mixed_rtl_ltr_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for lyrics_pronunciation_mixed_rtl_ltr is invalid. Received: "));
                }
                Object[] objArrC25 = ViewDataBinding.C(fVar, view, 3, null, null);
                C6197x9 c6197x9 = new C6197x9(fVar, view, (LinearLayout) objArrC25[0], (LinearLayout) objArrC25[1], (LinearLayout) objArrC25[2]);
                c6197x9.f73850c0 = -1L;
                c6197x9.f73776X.setTag(null);
                c6197x9.f73777Y.setTag(null);
                c6197x9.f73778Z.setTag(null);
                view.setTag(R.id.dataBinding, c6197x9);
                c6197x9.x();
                return c6197x9;
            case BR.needsInputCode /* 299 */:
                if (!"layout/lyrics_pronunciation_vertical_group_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for lyrics_pronunciation_vertical_group is invalid. Received: "));
                }
                C6231z9 c6231z9 = new C6231z9(fVar, view, (LinearLayout) ViewDataBinding.C(fVar, view, 1, null, null)[0]);
                c6231z9.f74051Y = -1L;
                c6231z9.f73945X.setTag(null);
                view.setTag(R.id.dataBinding, c6231z9);
                c6231z9.x();
                return c6231z9;
            case BR.negativeOptionDrawable /* 300 */:
                if ("layout/lyrics_report_concern_0".equals(obj)) {
                    return new B9(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for lyrics_report_concern is invalid. Received: "));
            default:
                return null;
        }
    }

    public static ViewDataBinding g(androidx.databinding.f fVar, View view, int i10, Object obj) {
        switch (i10) {
            case BR.networkBadgeUrl /* 301 */:
                if (!"layout/lyrics_translation_line_karaoke_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for lyrics_translation_line_karaoke is invalid. Received: "));
                }
                D9 d10 = new D9(fVar, view, (CustomTextView) ViewDataBinding.C(fVar, view, 1, null, null)[0]);
                d10.f69775Y = -1L;
                d10.f69718X.setTag(null);
                view.setTag(R.id.dataBinding, d10);
                d10.x();
                return d10;
            case BR.networkBadgeVisible /* 302 */:
                if (!"layout/lyrics_word_karaoke_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for lyrics_word_karaoke is invalid. Received: "));
                }
                H9 h10 = new H9(fVar, view, (CustomTextView) ViewDataBinding.C(fVar, view, 1, null, null)[0]);
                h10.f70098Y = -1L;
                h10.f70014X.setTag(null);
                view.setTag(R.id.dataBinding, h10);
                h10.x();
                return h10;
            case BR.nonProfileFollowButtonText /* 303 */:
                if (!"layout/lyrics_word_karaoke_bg_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for lyrics_word_karaoke_bg is invalid. Received: "));
                }
                F9 f10 = new F9(fVar, view, (CustomTextView) ViewDataBinding.C(fVar, view, 1, null, null)[0]);
                f10.f69939Y = -1L;
                f10.f69869X.setTag(null);
                view.setTag(R.id.dataBinding, f10);
                f10.x();
                return f10;
            case BR.normalScale /* 304 */:
                if (!"layout/lyrics_word_pronunciation_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for lyrics_word_pronunciation is invalid. Received: "));
                }
                L9 l10 = new L9(fVar, view, (CustomTextView) ViewDataBinding.C(fVar, view, 1, null, null)[0]);
                l10.f70440Y = -1L;
                l10.f70346X.setTag(null);
                view.setTag(R.id.dataBinding, l10);
                l10.x();
                return l10;
            case BR.notes /* 305 */:
                if (!"layout/lyrics_word_pronunciation_bg_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for lyrics_word_pronunciation_bg is invalid. Received: "));
                }
                J9 j10 = new J9(fVar, view, (CustomTextView) ViewDataBinding.C(fVar, view, 1, null, null)[0]);
                j10.f70280Y = -1L;
                j10.f70160X.setTag(null);
                view.setTag(R.id.dataBinding, j10);
                j10.x();
                return j10;
            case BR.nrPlayShareParticipants /* 306 */:
                if (!"layout/manage_collab_header_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for manage_collab_header is invalid. Received: "));
                }
                Object[] objArrC = ViewDataBinding.C(fVar, view, 8, null, N9.f70657k0);
                CustomImageView customImageView = (CustomImageView) objArrC[1];
                CustomTextButton customTextButton = (CustomTextButton) objArrC[3];
                CustomTextButton customTextButton2 = (CustomTextButton) objArrC[4];
                N9 n10 = new N9(fVar, view, customImageView, customTextButton, customTextButton2, (CustomTextView) objArrC[5], (CustomTextView) objArrC[2]);
                n10.f70658j0 = -1L;
                n10.f70550X.setTag(null);
                n10.f70551Y.setTag(null);
                n10.f70552Z.setTag(null);
                n10.f70553a0.setTag(null);
                ((ConstraintLayout) objArrC[0]).setTag(null);
                n10.f70554b0.setTag(null);
                view.setTag(R.id.dataBinding, n10);
                n10.x();
                return n10;
            case BR.nrPlayShareParticipantsText /* 307 */:
                if (!"layout/manage_collab_subheader_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for manage_collab_subheader is invalid. Received: "));
                }
                O9 o10 = new O9(fVar, view, (CustomTextView) ViewDataBinding.C(fVar, view, 1, null, null)[0]);
                o10.f70754Z = -1L;
                o10.f73176X.setTag(null);
                view.setTag(R.id.dataBinding, o10);
                o10.x();
                return o10;
            case BR.numOfItems /* 308 */:
                if ("layout/medium_list_c3_item_0".equals(obj)) {
                    return new Q9(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for medium_list_c3_item is invalid. Received: "));
            case BR.numberSongs /* 309 */:
                if ("layout/medium_list_item_0".equals(obj)) {
                    return new S9(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for medium_list_item is invalid. Received: "));
            case BR.offline /* 310 */:
                if ("layout/menu_item_lyrics_translations_0".equals(obj)) {
                    return new U9(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for menu_item_lyrics_translations is invalid. Received: "));
            case BR.onClickListener /* 311 */:
                if ("layout-w675dp/mini_player_0".equals(obj)) {
                    return new X9(fVar, view);
                }
                if ("layout/mini_player_0".equals(obj)) {
                    return new W9(fVar, view);
                }
                if ("layout-w735dp/mini_player_0".equals(obj)) {
                    return new Y9(fVar, view);
                }
                if ("layout-w830dp/mini_player_0".equals(obj)) {
                    return new Z9(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for mini_player is invalid. Received: "));
            case BR.onHeaderClickListener /* 312 */:
                if (!"layout/mli_page_layout_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for mli_page_layout is invalid. Received: "));
                }
                Object[] objArrC2 = ViewDataBinding.C(fVar, view, 4, null, C5826ba.f71930b0);
                C5826ba c5826ba = new C5826ba(fVar, view, (FrameLayout) objArrC2[3], (CustomTextView) objArrC2[2], (Toolbar) objArrC2[1]);
                c5826ba.f71931a0 = -1L;
                ((RelativeLayout) objArrC2[0]).setTag(null);
                view.setTag(R.id.dataBinding, c5826ba);
                c5826ba.x();
                return c5826ba;
            case BR.outOfSync /* 313 */:
                if (!"layout/mli_pw_alert_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for mli_pw_alert is invalid. Received: "));
                }
                Object[] objArrC3 = ViewDataBinding.C(fVar, view, 3, null, C5860da.f72160a0);
                C5860da c5860da = new C5860da(fVar, view, (CustomEditText) objArrC3[2], (CustomEditText) objArrC3[1]);
                c5860da.f72161Z = -1L;
                ((LinearLayout) objArrC3[0]).setTag(null);
                view.setTag(R.id.dataBinding, c5860da);
                c5860da.x();
                return c5860da;
            case BR.outlineResource /* 314 */:
                if (!"layout/more_emojis_button_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for more_emojis_button is invalid. Received: "));
                }
                C5877ea c5877ea = new C5877ea(fVar, view, (CustomImageView) ViewDataBinding.C(fVar, view, 1, null, null)[0]);
                c5877ea.f72242Y = -1L;
                ((CustomImageView) c5877ea.f70402X).setTag(null);
                view.setTag(R.id.dataBinding, c5877ea);
                c5877ea.x();
                return c5877ea;
            case 315:
                if ("layout/multiply_radio_showcase_0".equals(obj)) {
                    return new C5911ga(fVar, view);
                }
                if ("layout-w600dp/multiply_radio_showcase_0".equals(obj)) {
                    return new C5928ha(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for multiply_radio_showcase is invalid. Received: "));
            case 316:
                if ("layout/multiply_radio_showcase_param_basic_types_0".equals(obj)) {
                    return new C5961ja(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for multiply_radio_showcase_param_basic_types is invalid. Received: "));
            case 317:
                if ("layout/music_grid_0".equals(obj)) {
                    return new C5978ka(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for music_grid is invalid. Received: "));
            case 318:
                if ("layout/music_player_0".equals(obj)) {
                    return new C6012ma(fVar, view);
                }
                if ("layout-w600dp/music_player_0".equals(obj)) {
                    return new C6029na(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for music_player is invalid. Received: "));
            case 319:
                if (!"layout/new_fragment_player_queue_view_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for new_fragment_player_queue_view is invalid. Received: "));
                }
                Object[] objArrC4 = ViewDataBinding.C(fVar, view, 9, C6063pa.f73198m0, C6063pa.f73199n0);
                C6063pa c6063pa = new C6063pa(fVar, view, (ConstraintLayout) objArrC4[0], (FrameLayout) objArrC4[1], (AbstractC5858d8) objArrC4[2], (AbstractC5926h8) objArrC4[3], (AbstractC6122t2) objArrC4[4], (RecyclerView) objArrC4[8], (AlphaGradientFrameLayout) objArrC4[7], (FrameLayout) objArrC4[5], (FrameLayout) objArrC4[6]);
                c6063pa.f73200l0 = -1L;
                c6063pa.f73134X.setTag(null);
                c6063pa.f73135Y.setTag(null);
                AbstractC5858d8 abstractC5858d8 = c6063pa.f73136Z;
                if (abstractC5858d8 != null) {
                    abstractC5858d8.l = c6063pa;
                }
                AbstractC5926h8 abstractC5926h8 = c6063pa.f73137a0;
                if (abstractC5926h8 != null) {
                    abstractC5926h8.l = c6063pa;
                }
                AbstractC6122t2 abstractC6122t2 = c6063pa.f73138b0;
                if (abstractC6122t2 != null) {
                    abstractC6122t2.l = c6063pa;
                }
                view.setTag(R.id.dataBinding, c6063pa);
                c6063pa.x();
                return c6063pa;
            case 320:
                if ("layout/new_playlist_add_music_0".equals(obj)) {
                    return new C6096ra(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for new_playlist_add_music is invalid. Received: "));
            case 321:
                if (!"layout/new_playlist_header_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for new_playlist_header is invalid. Received: "));
                }
                Object[] objArrC5 = ViewDataBinding.C(fVar, view, 6, null, C6130ta.f73560i0);
                CustomEditText customEditText = (CustomEditText) objArrC5[2];
                CustomEditText customEditText2 = (CustomEditText) objArrC5[1];
                ConstraintLayout constraintLayout = (ConstraintLayout) objArrC5[0];
                View view2 = (View) objArrC5[3];
                View view3 = (View) objArrC5[5];
                C6130ta c6130ta = new C6130ta(fVar, view, customEditText, customEditText2, constraintLayout, view2, view3);
                c6130ta.f73561h0 = -1L;
                c6130ta.f73457X.setTag(null);
                c6130ta.f73458Y.setTag(null);
                c6130ta.f73459Z.setTag(null);
                c6130ta.f73460a0.setTag(null);
                view.setTag(R.id.dataBinding, c6130ta);
                c6130ta.x();
                return c6130ta;
            case 322:
                if ("layout/new_row_linked_header_0".equals(obj)) {
                    return new C6164va(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for new_row_linked_header is invalid. Received: "));
            case 323:
                if ("layout/new_row_linked_header_concert_0".equals(obj)) {
                    return new C6198xa(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for new_row_linked_header_concert is invalid. Received: "));
            case 324:
                if ("layout/new_row_linked_header_non_container_0".equals(obj)) {
                    return new C6232za(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for new_row_linked_header_non_container is invalid. Received: "));
            case 325:
                if (!"layout/nowplaying_emoji_button_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for nowplaying_emoji_button is invalid. Received: "));
                }
                Object[] objArrC6 = ViewDataBinding.C(fVar, view, 3, Ba.f69622d0, null);
                Ba ba2 = new Ba(fVar, view, (ImageView) objArrC6[1], (FrameLayout) objArrC6[0], (AbstractC5949ie) objArrC6[2]);
                ba2.f69623c0 = -1L;
                ba2.f69559X.setTag(null);
                ba2.f69560Y.setTag(null);
                AbstractC5949ie abstractC5949ie = ba2.f69561Z;
                if (abstractC5949ie != null) {
                    abstractC5949ie.l = ba2;
                }
                view.setTag(R.id.dataBinding, ba2);
                ba2.x();
                return ba2;
            case 326:
                if (!"layout/number_of_song_indicator_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for number_of_song_indicator is invalid. Received: "));
                }
                Da da2 = new Da(fVar, view, (CustomTextView) ViewDataBinding.C(fVar, view, 1, null, null)[0]);
                da2.f69776Z = -1L;
                da2.f69719X.setTag(null);
                view.setTag(R.id.dataBinding, da2);
                da2.x();
                return da2;
            case 327:
                if (!"layout/offer_item_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for offer_item is invalid. Received: "));
                }
                Object[] objArrC7 = ViewDataBinding.C(fVar, view, 3, null, null);
                Fa fa2 = new Fa(view, (ConstraintLayout) objArrC7[0], fVar, (CustomTextView) objArrC7[2], (CustomTextView) objArrC7[1]);
                fa2.f69940d0 = -1L;
                fa2.f69870X.setTag(null);
                fa2.f69871Y.setTag(null);
                fa2.f69872Z.setTag(null);
                view.setTag(R.id.dataBinding, fa2);
                fa2.x();
                return fa2;
            case 328:
                if (!"layout/offers_footer_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for offers_footer is invalid. Received: "));
                }
                Object[] objArrC8 = ViewDataBinding.C(fVar, view, 3, null, Ga.f70015Y);
                Ga ga2 = new Ga(fVar, view, 0);
                ga2.f70016X = -1L;
                ((ConstraintLayout) objArrC8[0]).setTag(null);
                view.setTag(R.id.dataBinding, ga2);
                ga2.x();
                return ga2;
            case 329:
                if (!"layout/offers_header_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for offers_header is invalid. Received: "));
                }
                Object[] objArrC9 = ViewDataBinding.C(fVar, view, 6, null, Ha.f70099Z);
                ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrC9[0];
                Ha ha2 = new Ha(fVar, view, constraintLayout2);
                ha2.f70100Y = -1L;
                ha2.f73813X.setTag(null);
                view.setTag(R.id.dataBinding, ha2);
                ha2.x();
                return ha2;
            case 330:
                if (!"layout/offline_banner_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for offline_banner is invalid. Received: "));
                }
                Object[] objArrC10 = ViewDataBinding.C(fVar, view, 9, null, Ja.f70281g0);
                MaterialCardView materialCardView = (MaterialCardView) objArrC10[0];
                CustomTextView customTextView = (CustomTextView) objArrC10[2];
                CustomTextView customTextView2 = (CustomTextView) objArrC10[1];
                LinearProgressIndicator linearProgressIndicator = (LinearProgressIndicator) objArrC10[3];
                Ja ja2 = new Ja(fVar, view, materialCardView, customTextView, customTextView2, linearProgressIndicator);
                ja2.f70282f0 = -1L;
                ja2.f70161X.setTag(null);
                ja2.f70162Y.setTag(null);
                ja2.f70163Z.setTag(null);
                ja2.f70164a0.setTag(null);
                view.setTag(R.id.dataBinding, ja2);
                ja2.x();
                return ja2;
            case 331:
                if ("layout/onboard_search_artist_layout_0".equals(obj)) {
                    return new Ka(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for onboard_search_artist_layout is invalid. Received: "));
            case 332:
                if ("layout/onboarding_header_b_0".equals(obj)) {
                    return new La(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for onboarding_header_b is invalid. Received: "));
            case BR.pointerCenterX /* 333 */:
                if ("layout/onboarding_list_e_0".equals(obj)) {
                    return new Ma(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for onboarding_list_e is invalid. Received: "));
            case BR.pointerHeight /* 334 */:
                if (!"layout/option_button_blur_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for option_button_blur is invalid. Received: "));
                }
                Oa oa2 = new Oa(fVar, view, (BlurView) ViewDataBinding.C(fVar, view, 1, null, null)[0]);
                oa2.f70755Y = -1L;
                oa2.f70659X.setTag(null);
                view.setTag(R.id.dataBinding, oa2);
                oa2.x();
                return oa2;
            case BR.popular /* 335 */:
                if ("layout/paragraph_a2_0".equals(obj)) {
                    return new Qa(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for paragraph_a2 is invalid. Received: "));
            case 336:
                if ("layout-land/paragraph_a2_body_0".equals(obj)) {
                    Object[] objArrC11 = ViewDataBinding.C(fVar, view, 2, null, null);
                    Ta ta2 = new Ta(fVar, view, (ExpandCollapseTextView) objArrC11[1], (ConstraintLayout) objArrC11[0]);
                    ta2.f71191d0 = -1L;
                    ta2.f71017X.setTag(null);
                    ta2.f71018Y.setTag(null);
                    view.setTag(R.id.dataBinding, ta2);
                    ta2.x();
                    return ta2;
                }
                if (!"layout/paragraph_a2_body_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for paragraph_a2_body is invalid. Received: "));
                }
                Sa sa2 = new Sa(fVar, view, (ExpandCollapseTextView) ViewDataBinding.C(fVar, view, 1, null, null)[0], null);
                sa2.f71111d0 = -1L;
                sa2.f71017X.setTag(null);
                view.setTag(R.id.dataBinding, sa2);
                sa2.x();
                return sa2;
            case 337:
                if (!"layout/paragraph_a2_body_layout_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for paragraph_a2_body_layout is invalid. Received: "));
                }
                Va va2 = new Va(fVar, view, (ExpandCollapseTextView) ViewDataBinding.C(fVar, view, 1, null, null)[0]);
                va2.f71378b0 = -1L;
                va2.f71253X.setTag(null);
                view.setTag(R.id.dataBinding, va2);
                va2.x();
                return va2;
            case 338:
                if ("layout/paragraph_a2_description_0".equals(obj)) {
                    return new Xa(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for paragraph_a2_description is invalid. Received: "));
            case 339:
                if ("layout/paragraph_a2_description_layout_0".equals(obj)) {
                    return new Za(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for paragraph_a2_description_layout is invalid. Received: "));
            case 340:
                if ("layout/paragraph_a2_horizontal_layout_0".equals(obj)) {
                    return new C5810ab(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for paragraph_a2_horizontal_layout is invalid. Received: "));
            case 341:
                if ("layout/paragraph_a2_layout_0".equals(obj)) {
                    return new C5827bb(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for paragraph_a2_layout is invalid. Received: "));
            case BR.profileUserName /* 342 */:
                if ("layout/paragraph_a_layout_0".equals(obj)) {
                    return new C5861db(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for paragraph_a_layout is invalid. Received: "));
            case BR.progress /* 343 */:
                if (!"layout/paragraph_b2_layout_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for paragraph_b2_layout is invalid. Received: "));
                }
                Object[] objArrC12 = ViewDataBinding.C(fVar, view, 3, null, null);
                C5895fb c5895fb = new C5895fb(fVar, view, (CustomTextView) objArrC12[2], (CustomTextView) objArrC12[1]);
                c5895fb.f72346c0 = -1L;
                c5895fb.k(InterfaceC6171w0.class);
                ((LinearLayout) objArrC12[0]).setTag(null);
                c5895fb.f72243X.setTag(null);
                c5895fb.f72244Y.setTag(null);
                view.setTag(R.id.dataBinding, c5895fb);
                c5895fb.x();
                return c5895fb;
            case BR.progressContentItem /* 344 */:
                if ("layout/paragraph_b_layout_0".equals(obj)) {
                    return new C5929hb(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for paragraph_b_layout is invalid. Received: "));
            case 345:
                if (!"layout/paragraph_b_layout_multiroom_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for paragraph_b_layout_multiroom is invalid. Received: "));
                }
                Object[] objArrC13 = ViewDataBinding.C(fVar, view, 4, null, null);
                C5946ib c5946ib = new C5946ib(fVar, view, (View) objArrC13[1], (ExpandCollapseTextView) objArrC13[2], (ExpandCollapseTextView) objArrC13[3]);
                c5946ib.f72637e0 = -1L;
                c5946ib.f72012X.setTag(null);
                ((LinearLayout) objArrC13[0]).setTag(null);
                c5946ib.f72013Y.setTag(null);
                ((ExpandCollapseTextView) c5946ib.f72016b0).setTag(null);
                view.setTag(R.id.dataBinding, c5946ib);
                c5946ib.x();
                return c5946ib;
            case BR.querySummarizationLink /* 346 */:
                if (!"layout/paragraph_c_layout_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for paragraph_c_layout is invalid. Received: "));
                }
                Object[] objArrC14 = ViewDataBinding.C(fVar, view, 5, null, null);
                C5962jb c5962jb = new C5962jb(fVar, view, (CustomTextView) objArrC14[4], (CustomTextView) objArrC14[3], (CustomTextView) objArrC14[2], (CustomTextView) objArrC14[1]);
                c5962jb.f72727f0 = -1L;
                ((LinearLayout) objArrC14[0]).setTag(null);
                c5962jb.f73425X.setTag(null);
                ((CustomTextView) c5962jb.f73426Y).setTag(null);
                ((CustomTextView) c5962jb.f73427Z).setTag(null);
                ((CustomTextView) c5962jb.f73428a0).setTag(null);
                view.setTag(R.id.dataBinding, c5962jb);
                c5962jb.x();
                return c5962jb;
            case 347:
                if (!"layout/player_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for player is invalid. Received: "));
                }
                C6013mb c6013mb = new C6013mb(fVar, view, (FrameLayout) ViewDataBinding.C(fVar, view, 1, null, null)[0]);
                c6013mb.f72971Y = -1L;
                c6013mb.f72905X.setTag(null);
                view.setTag(R.id.dataBinding, c6013mb);
                c6013mb.x();
                return c6013mb;
            case BR.querySummarizationText /* 348 */:
                if (!"layout/player_live_radio_seek_bar_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for player_live_radio_seek_bar is invalid. Received: "));
                }
                Object[] objArrC15 = ViewDataBinding.C(fVar, view, 4, null, C6047ob.f73148b0);
                ConstraintLayout constraintLayout3 = (ConstraintLayout) objArrC15[0];
                C6047ob c6047ob = new C6047ob(fVar, view, constraintLayout3);
                c6047ob.f73149a0 = -1L;
                c6047ob.f73066X.setTag(null);
                view.setTag(R.id.dataBinding, c6047ob);
                c6047ob.x();
                return c6047ob;
            case BR.querySummarizationTitle /* 349 */:
                if ("layout/player_progress_seek_bar_0".equals(obj)) {
                    return new C6081qb(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for player_progress_seek_bar is invalid. Received: "));
            case BR.queueItem /* 350 */:
                if ("layout/playlist_custom_photo_holder_0".equals(obj)) {
                    return new C6114sb(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for playlist_custom_photo_holder is invalid. Received: "));
            default:
                return null;
        }
    }

    public static ViewDataBinding h(androidx.databinding.f fVar, View view, int i10, Object obj) {
        switch (i10) {
            case BR.radioLikeState /* 351 */:
                if ("layout/playlist_fragment_main_view_0".equals(obj)) {
                    return new C6148ub(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for playlist_fragment_main_view is invalid. Received: "));
            case BR.reaction /* 352 */:
                if (!"layout/playlist_page_footer_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for playlist_page_footer is invalid. Received: "));
                }
                Object[] objArrC = ViewDataBinding.C(fVar, view, 2, C6182wb.f73792g0, null);
                C6182wb c6182wb = new C6182wb(fVar, view, (H3) objArrC[1], (LinearLayout) objArrC[0]);
                c6182wb.f73793f0 = -1L;
                H3 h3 = c6182wb.f73705X;
                if (h3 != null) {
                    h3.l = c6182wb;
                }
                c6182wb.f73706Y.setTag(null);
                view.setTag(R.id.dataBinding, c6182wb);
                c6182wb.x();
                return c6182wb;
            case 353:
                if (!"layout/popup_menu_lyrics_translations_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for popup_menu_lyrics_translations is invalid. Received: "));
                }
                C6216yb c6216yb = new C6216yb(fVar, view, (LinearLayout) ViewDataBinding.C(fVar, view, 1, null, null)[0]);
                c6216yb.f73957Y = -1L;
                c6216yb.f73855X.setTag(null);
                view.setTag(R.id.dataBinding, c6216yb);
                c6216yb.x();
                return c6216yb;
            case 354:
                if ("layout/power_swoosh_container_a_0".equals(obj)) {
                    return new Ab(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for power_swoosh_container_a is invalid. Received: "));
            case 355:
                if ("layout/power_swoosh_container_b_0".equals(obj)) {
                    return new Cb(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for power_swoosh_container_b is invalid. Received: "));
            case 356:
                if ("layout-w600dp/product_header_audio_badges_0".equals(obj)) {
                    Object[] objArrC2 = ViewDataBinding.C(fVar, view, 5, null, null);
                    Fb fb2 = new Fb(fVar, view, (LinearLayout) objArrC2[0], (ImageView) objArrC2[1], (CustomTextView) objArrC2[3], (CustomTextView) objArrC2[4], (CustomTextView) objArrC2[2]);
                    fb2.f69941f0 = -1L;
                    fb2.f69777X.setTag(null);
                    fb2.f69778Y.setTag(null);
                    fb2.f69779Z.setTag(null);
                    fb2.f69780a0.setTag(null);
                    fb2.f69781b0.setTag(null);
                    view.setTag(R.id.dataBinding, fb2);
                    fb2.x();
                    return fb2;
                }
                if (!"layout/product_header_audio_badges_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for product_header_audio_badges is invalid. Received: "));
                }
                Object[] objArrC3 = ViewDataBinding.C(fVar, view, 5, null, null);
                Eb eb2 = new Eb(fVar, view, (LinearLayout) objArrC3[0], (ImageView) objArrC3[1], (CustomTextView) objArrC3[3], (CustomTextView) objArrC3[4], (CustomTextView) objArrC3[2]);
                eb2.f69876f0 = -1L;
                eb2.f69777X.setTag(null);
                eb2.f69778Y.setTag(null);
                eb2.f69779Z.setTag(null);
                eb2.f69780a0.setTag(null);
                eb2.f69781b0.setTag(null);
                view.setTag(R.id.dataBinding, eb2);
                eb2.x();
                return eb2;
            case BR.recyclerViewPool /* 357 */:
                if ("layout/profile_list_item_0".equals(obj)) {
                    return new Hb(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for profile_list_item is invalid. Received: "));
            case BR.releaseDate /* 358 */:
                if ("layout/profile_list_item_with_margins_0".equals(obj)) {
                    return new Jb(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for profile_list_item_with_margins is invalid. Received: "));
            case BR.removeThreeDotsIcon /* 359 */:
                if (!"layout/progress_banner_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for progress_banner is invalid. Received: "));
                }
                Object[] objArrC4 = ViewDataBinding.C(fVar, view, 8, null, Lb.f70444f0);
                MaterialCardView materialCardView = (MaterialCardView) objArrC4[0];
                CustomTextView customTextView = (CustomTextView) objArrC4[1];
                Lb lb2 = new Lb(fVar, view, materialCardView, customTextView, (LinearProgressIndicator) objArrC4[2]);
                lb2.f70445e0 = -1L;
                lb2.f70350X.setTag(null);
                lb2.f70351Y.setTag(null);
                lb2.f70352Z.setTag(null);
                view.setTag(R.id.dataBinding, lb2);
                lb2.x();
                return lb2;
            case BR.repeatActionAllowed /* 360 */:
                if (!"layout/query_summarization_search_layout_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for query_summarization_search_layout is invalid. Received: "));
                }
                Object[] objArrC5 = ViewDataBinding.C(fVar, view, 5, null, null);
                Nb nb2 = new Nb(fVar, view, (MaterialCardView) objArrC5[0], (CustomTextView) objArrC5[3], (CustomTextView) objArrC5[4], (ExpandCollapseTextView) objArrC5[2], (CustomTextView) objArrC5[1]);
                nb2.f70660h0 = -1L;
                nb2.f70565X.setTag(null);
                nb2.f70566Y.setTag(null);
                nb2.f70567Z.setTag(null);
                nb2.f70568a0.setTag(null);
                nb2.f70569b0.setTag(null);
                view.setTag(R.id.dataBinding, nb2);
                nb2.x();
                return nb2;
            case BR.retryClickListener /* 361 */:
                if (!"layout/recently_searched_fragment_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for recently_searched_fragment is invalid. Received: "));
                }
                Object[] objArrC6 = ViewDataBinding.C(fVar, view, 2, null, Pb.f70840Z);
                Pb pb2 = new Pb(fVar, view, (ExclusiveViewPoolEpoxyRecyclerView) objArrC6[1]);
                pb2.f70841Y = -1L;
                ((LinearLayout) objArrC6[0]).setTag(null);
                view.setTag(R.id.dataBinding, pb2);
                pb2.x();
                return pb2;
            case BR.reverseFollowState /* 362 */:
                if ("layout/recommended_song_0".equals(obj)) {
                    return new Rb(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for recommended_song is invalid. Received: "));
            case BR.rootPaddingTop /* 363 */:
                if ("layout/repeat_mode_indicator_message_0".equals(obj)) {
                    return new Tb(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for repeat_mode_indicator_message is invalid. Received: "));
            case BR.rtlMirror /* 364 */:
                if ("layout-w720dp/replay_page_layout_0".equals(obj)) {
                    Object[] objArrC7 = ViewDataBinding.C(fVar, view, 5, null, Wb.f71450c0);
                    CoordinatorLayout coordinatorLayout = (CoordinatorLayout) objArrC7[0];
                    Wb wb2 = new Wb(fVar, view, coordinatorLayout, (View) objArrC7[1], (FrameLayout) objArrC7[4], (FrameLayout) objArrC7[3]);
                    wb2.f71451b0 = -1L;
                    wb2.f71257X.setTag(null);
                    view.setTag(R.id.dataBinding, wb2);
                    wb2.x();
                    return wb2;
                }
                if (!"layout/replay_page_layout_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for replay_page_layout is invalid. Received: "));
                }
                Object[] objArrC8 = ViewDataBinding.C(fVar, view, 6, null, Vb.f71379c0);
                CoordinatorLayout coordinatorLayout2 = (CoordinatorLayout) objArrC8[0];
                View view2 = (View) objArrC8[1];
                Vb vb2 = new Vb(fVar, view, coordinatorLayout2, view2, (FrameLayout) objArrC8[4], (FrameLayout) objArrC8[3]);
                vb2.f71380b0 = -1L;
                vb2.f71257X.setTag(null);
                view.setTag(R.id.dataBinding, vb2);
                vb2.x();
                return vb2;
            case BR.screenshots /* 365 */:
                if ("layout/room_artist_list_item_0".equals(obj)) {
                    return new Yb(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for room_artist_list_item is invalid. Received: "));
            case BR.searchHint /* 366 */:
                if ("layout-w600dp/room_large_list_d2_station_param_basic_types_0".equals(obj)) {
                    return new C5828bc(fVar, view);
                }
                if ("layout/room_large_list_d2_station_param_basic_types_0".equals(obj)) {
                    return new C5811ac(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for room_large_list_d2_station_param_basic_types is invalid. Received: "));
            case 367:
                if ("layout/room_swiping_chart_list_a2_0".equals(obj)) {
                    Object[] objArrC9 = ViewDataBinding.C(fVar, view, 2, C5862dc.f72166E0, null);
                    C5862dc c5862dc = new C5862dc(fVar, view, (AbstractC6219ye) objArrC9[1], null, null, null, null, null, null, (View) objArrC9[0], null, null, null, null, null, null);
                    c5862dc.f72167D0 = -1L;
                    AbstractC6219ye abstractC6219ye = c5862dc.f72022X;
                    if (abstractC6219ye != null) {
                        abstractC6219ye.l = c5862dc;
                    }
                    c5862dc.f72029e0.setTag(null);
                    view.setTag(R.id.dataBinding, c5862dc);
                    c5862dc.x();
                    return c5862dc;
                }
                if (!"layout-w600dp/room_swiping_chart_list_a2_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for room_swiping_chart_list_a2 is invalid. Received: "));
                }
                Object[] objArrC10 = ViewDataBinding.C(fVar, view, 16, C5879ec.f72248E0, C5879ec.f72249F0);
                View view3 = (View) objArrC10[15];
                C5879ec c5879ec = new C5879ec(fVar, view, null, view3, (CustomImageView) objArrC10[3], (FrameLayout) objArrC10[2], (ContentArtDancingBarView) objArrC10[4], (ImageView) objArrC10[1], (TintableImageView) objArrC10[9], (View) objArrC10[0], (CustomCheckBox) objArrC10[8], (Rd) objArrC10[11], (CustomTextView) objArrC10[6], (SwipingTrackActionButton) objArrC10[7], (CustomTextView) objArrC10[5], (CustomTextView) objArrC10[10]);
                c5879ec.f72250D0 = -1L;
                c5879ec.f72024Z.setTag(null);
                c5879ec.f72025a0.setTag(null);
                c5879ec.f72026b0.setTag(null);
                c5879ec.f72027c0.setTag(null);
                c5879ec.f72028d0.setTag(null);
                c5879ec.f72029e0.setTag(null);
                c5879ec.f72030f0.setTag(null);
                Rd rd2 = c5879ec.f72031g0;
                if (rd2 != null) {
                    rd2.l = c5879ec;
                }
                c5879ec.f72032h0.setTag(null);
                c5879ec.f72033i0.setTag(null);
                c5879ec.f72034j0.setTag(null);
                c5879ec.f72035k0.setTag(null);
                view.setTag(R.id.dataBinding, c5879ec);
                c5879ec.x();
                return c5879ec;
            case 368:
                if (!"layout/search_custom_no_content_available_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for search_custom_no_content_available is invalid. Received: "));
                }
                Object[] objArrC11 = ViewDataBinding.C(fVar, view, 3, null, C5913gc.f72454b0);
                LinearLayout linearLayout = (LinearLayout) objArrC11[0];
                CustomTextView customTextView2 = (CustomTextView) objArrC11[2];
                C5913gc c5913gc = new C5913gc(fVar, view, linearLayout, customTextView2);
                c5913gc.f72455a0 = -1L;
                c5913gc.f72347X.setTag(null);
                view.setTag(R.id.dataBinding, c5913gc);
                c5913gc.x();
                return c5913gc;
            case BR.secondaryLabelColor /* 369 */:
                if ("layout/search_landing_row_0".equals(obj)) {
                    return new C5947ic(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for search_landing_row is invalid. Received: "));
            case BR.secondarySubTitle /* 370 */:
                if (!"layout/search_landing_tile_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for search_landing_tile is invalid. Received: "));
                }
                Object[] objArrC12 = ViewDataBinding.C(fVar, view, 3, null, null);
                C5980kc c5980kc = new C5980kc(fVar, view, (FrameLayout) objArrC12[0], (CustomImageView) objArrC12[1], (CustomTextView) objArrC12[2]);
                c5980kc.f72808g0 = -1L;
                c5980kc.f72728X.setTag(null);
                c5980kc.f72729Y.setTag(null);
                c5980kc.f72730Z.setTag(null);
                view.setTag(R.id.dataBinding, c5980kc);
                c5980kc.x();
                return c5980kc;
            case BR.secondarySubtitle /* 371 */:
                if (!"layout/search_layout_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for search_layout is invalid. Received: "));
                }
                Object[] objArrC13 = ViewDataBinding.C(fVar, view, 7, null, C6014mc.f72972f0);
                ImageButton imageButton = (ImageButton) objArrC13[3];
                ImageButton imageButton2 = (ImageButton) objArrC13[4];
                CustomTextView customTextView3 = (CustomTextView) objArrC13[6];
                RelativeLayout relativeLayout = (RelativeLayout) objArrC13[0];
                RelativeLayout relativeLayout2 = (RelativeLayout) objArrC13[2];
                C6014mc c6014mc = new C6014mc(fVar, view, imageButton, imageButton2, customTextView3, relativeLayout, relativeLayout2, (CustomSearchView) objArrC13[5]);
                c6014mc.f72973e0 = -1L;
                c6014mc.f72909a0.setTag(null);
                view.setTag(R.id.dataBinding, c6014mc);
                c6014mc.x();
                return c6014mc;
            case BR.section /* 372 */:
                if ("layout/search_list_a_0".equals(obj)) {
                    return new C6031nc(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for search_list_a is invalid. Received: "));
            case BR.seekBarChangeListener /* 373 */:
                if ("layout/search_list_a_item_0".equals(obj)) {
                    return new C6048oc(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for search_list_a_item is invalid. Received: "));
            case BR.seekBarHorizontalPadding /* 374 */:
                if ("layout/search_list_hint_0".equals(obj)) {
                    return new C6065pc(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for search_list_hint is invalid. Received: "));
            case BR.seekable /* 375 */:
                if ("layout/search_offline_layout_0".equals(obj)) {
                    return new C6098rc(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for search_offline_layout is invalid. Received: "));
            case BR.seeking /* 376 */:
                if ("layout/select_playlist_list_item_0".equals(obj)) {
                    return new C6132tc(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for select_playlist_list_item is invalid. Received: "));
            case BR.shareCount /* 377 */:
                if ("layout/settings_fragment_0".equals(obj)) {
                    return new C6149uc(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for settings_fragment is invalid. Received: "));
            case BR.sharedPlaylist /* 378 */:
                if (!"layout/settings_sub_page_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for settings_sub_page is invalid. Received: "));
                }
                Object[] objArrC14 = ViewDataBinding.C(fVar, view, 2, null, C6166vc.f73713Z);
                CoordinatorLayout coordinatorLayout3 = (CoordinatorLayout) objArrC14[0];
                C6166vc c6166vc = new C6166vc(fVar, view, coordinatorLayout3);
                c6166vc.f73714Y = -1L;
                c6166vc.f72929X.setTag(null);
                view.setTag(R.id.dataBinding, c6166vc);
                c6166vc.x();
                return c6166vc;
            case BR.sharingCharLimit /* 379 */:
                if ("layout/share_action_sheet_header_0".equals(obj)) {
                    return new C6183wc(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for share_action_sheet_header is invalid. Received: "));
            case BR.showBottomMargin /* 380 */:
                if (!"layout-v28/share_lyrics_line_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for share_lyrics_line is invalid. Received: "));
                }
                Object[] objArrC15 = ViewDataBinding.C(fVar, view, 6, null, C6217yc.f73958m0);
                C6217yc c6217yc = new C6217yc(fVar, view, (View) objArrC15[5], (FrameLayout) objArrC15[0], (MaterialCardView) objArrC15[4], (RoundedRectangleMaskingFrameLayout) objArrC15[3], (CustomTextView) objArrC15[2], (MaterialCardView) objArrC15[1]);
                c6217yc.f73959l0 = -1L;
                c6217yc.f73857Y.setTag(null);
                c6217yc.f73858Z.setTag(null);
                c6217yc.f73859a0.setTag(null);
                c6217yc.f73860b0.setTag(null);
                c6217yc.f73861c0.setTag(null);
                view.setTag(R.id.dataBinding, c6217yc);
                c6217yc.x();
                return c6217yc;
            case BR.showButton /* 381 */:
                if (!"layout/share_lyrics_line_overlay_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for share_lyrics_line_overlay is invalid. Received: "));
                }
                Object[] objArrC16 = ViewDataBinding.C(fVar, view, 4, null, Ac.f69568d0);
                Ac ac2 = new Ac(fVar, view, (ImageView) objArrC16[2], (CustomTextView) objArrC16[1], (CardView) objArrC16[0], (ImageView) objArrC16[3]);
                ac2.f69569c0 = -1L;
                ac2.f74085Y.setTag(null);
                ac2.f74086Z.setTag(null);
                view.setTag(R.id.dataBinding, ac2);
                ac2.x();
                return ac2;
            case 382:
                if (!"layout/shareplay_session_manager_fragment_layout_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for shareplay_session_manager_fragment_layout is invalid. Received: "));
                }
                Object[] objArrC17 = ViewDataBinding.C(fVar, view, 12, null, Cc.f69726d0);
                ImageView imageView = (ImageView) objArrC17[2];
                FrameLayout frameLayout = (FrameLayout) objArrC17[0];
                EpoxyRecyclerView epoxyRecyclerView = (EpoxyRecyclerView) objArrC17[7];
                ImageView imageView2 = (ImageView) objArrC17[11];
                LinearLayout linearLayout2 = (LinearLayout) objArrC17[9];
                Cc cc2 = new Cc(fVar, view, imageView, frameLayout, epoxyRecyclerView, imageView2, linearLayout2);
                cc2.f69727c0 = -1L;
                cc2.f69659Y.setTag(null);
                view.setTag(R.id.dataBinding, cc2);
                cc2.x();
                return cc2;
            case 383:
                if (!"layout/shareplay_session_manager_list_item_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for shareplay_session_manager_list_item is invalid. Received: "));
                }
                Object[] objArrC18 = ViewDataBinding.C(fVar, view, 10, null, Ec.f69877n0);
                DividerView dividerView = (DividerView) objArrC18[7];
                CustomTextButton customTextButton = (CustomTextButton) objArrC18[6];
                Monogram monogram = (Monogram) objArrC18[3];
                CustomImageView customImageView = (CustomImageView) objArrC18[2];
                ImageView imageView3 = (ImageView) objArrC18[1];
                ConstraintLayout constraintLayout = (ConstraintLayout) objArrC18[0];
                CustomTextView customTextView4 = (CustomTextView) objArrC18[5];
                CustomTextView customTextView5 = (CustomTextView) objArrC18[4];
                Ec ec2 = new Ec(fVar, view, dividerView, customTextButton, monogram, customImageView, imageView3, constraintLayout, customTextView4, customTextView5);
                ec2.f69878m0 = -1L;
                ec2.f69785X.setTag(null);
                ec2.f69786Y.setTag(null);
                ec2.f69787Z.setTag(null);
                ec2.f69788a0.setTag(null);
                ec2.f69789b0.setTag(null);
                ec2.f69790c0.setTag(null);
                ec2.f69791d0.setTag(null);
                ec2.f69792e0.setTag(null);
                view.setTag(R.id.dataBinding, ec2);
                ec2.x();
                return ec2;
            case BR.showDescription /* 384 */:
                if (!"layout/show_library_detail_page_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for show_library_detail_page is invalid. Received: "));
                }
                Object[] objArrC19 = ViewDataBinding.C(fVar, view, 7, null, Fc.f69942a0);
                CoordinatorLayout coordinatorLayout4 = (CoordinatorLayout) objArrC19[1];
                View view4 = (View) objArrC19[2];
                Fc fc2 = new Fc(fVar, view, coordinatorLayout4, view4);
                fc2.f69943Z = -1L;
                ((CoordinatorLayout) fc2.f71882X).setTag(null);
                ((LinearLayout) objArrC19[0]).setTag(null);
                view.setTag(R.id.dataBinding, fc2);
                fc2.x();
                return fc2;
            case 385:
                if ("layout/showcase_0".equals(obj)) {
                    return new Hc(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for showcase is invalid. Received: "));
            case 386:
                if ("layout/showcase_hero_list_view_0".equals(obj)) {
                    return new Jc(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for showcase_hero_list_view is invalid. Received: "));
            case 387:
                if (!"layout/showcase_param_basic_types_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for showcase_param_basic_types is invalid. Received: "));
                }
                Object[] objArrC20 = ViewDataBinding.C(fVar, view, 16, null, Lc.f70446t0);
                CustomTextView customTextView6 = (CustomTextView) objArrC20[1];
                CustomImageView customImageView2 = (CustomImageView) objArrC20[4];
                CustomTextView customTextView7 = (CustomTextView) objArrC20[8];
                CustomTextView customTextView8 = (CustomTextView) objArrC20[7];
                View view5 = (View) objArrC20[6];
                ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrC20[0];
                ConstraintLayout constraintLayout3 = (ConstraintLayout) objArrC20[12];
                Lc lc2 = new Lc(fVar, view, customTextView6, customImageView2, customTextView7, customTextView8, view5, constraintLayout2, constraintLayout3, (CustomTextView) objArrC20[3], (CustomImageView) objArrC20[9], (CustomTextView) objArrC20[2], (TextureView) objArrC20[5]);
                lc2.f70447s0 = -1L;
                lc2.f70357X.setTag(null);
                lc2.f70358Y.setTag(null);
                lc2.f70359Z.setTag(null);
                lc2.f70360a0.setTag(null);
                lc2.f70361b0.setTag(null);
                lc2.f70362c0.setTag(null);
                lc2.f70364e0.setTag(null);
                lc2.f70365f0.setTag(null);
                lc2.f70366g0.setTag(null);
                lc2.f70367h0.setTag(null);
                view.setTag(R.id.dataBinding, lc2);
                lc2.x();
                return lc2;
            case 388:
                if ("layout/showcase_swiping_grid_0".equals(obj)) {
                    return new Nc(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for showcase_swiping_grid is invalid. Received: "));
            case 389:
                if ("layout/shows_bookmark_bar_0".equals(obj)) {
                    return new Pc(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for shows_bookmark_bar is invalid. Received: "));
            case BR.showMoreOptionsButton /* 390 */:
                if (!"layout/shows_header_page_bottom_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for shows_header_page_bottom is invalid. Received: "));
                }
                Object[] objArrC21 = ViewDataBinding.C(fVar, view, 6, null, null);
                Rc rc2 = new Rc(fVar, view, (CustomTextView) objArrC21[4], (CustomTextView) objArrC21[5], (CustomTextView) objArrC21[2], (CustomTextView) objArrC21[1], (CustomTextView) objArrC21[3]);
                rc2.f71026d0 = -1L;
                rc2.f70942X.setTag(null);
                rc2.f70943Y.setTag(null);
                rc2.f70944Z.setTag(null);
                ((FlexboxLayout) objArrC21[0]).setTag(null);
                rc2.f70945a0.setTag(null);
                rc2.f70946b0.setTag(null);
                view.setTag(R.id.dataBinding, rc2);
                rc2.x();
                return rc2;
            case 391:
                if ("layout/shows_item_0".equals(obj)) {
                    return new Sc(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for shows_item is invalid. Received: "));
            case BR.showProviderVisibility /* 392 */:
                if ("layout/shows_list_0".equals(obj)) {
                    return new Tc(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for shows_list is invalid. Received: "));
            case BR.showShareButtons /* 393 */:
                if ("layout/shows_main_layout_0".equals(obj)) {
                    return new Uc(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for shows_main_layout is invalid. Received: "));
            case 394:
                if ("layout/shuffle_all_0".equals(obj)) {
                    return new Vc(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for shuffle_all is invalid. Received: "));
            case BR.showcaseFootnote /* 395 */:
                if (!"layout/simple_center_title_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for simple_center_title is invalid. Received: "));
                }
                Xc xc2 = new Xc(fVar, view, (CustomTextView) ViewDataBinding.C(fVar, view, 1, null, null)[0]);
                xc2.f71575Z = -1L;
                xc2.f71452X.setTag(null);
                view.setTag(R.id.dataBinding, xc2);
                xc2.x();
                return xc2;
            case BR.showcaseFootnoteVisibility /* 396 */:
                if (!"layout/sleep_timer_dialog_fragment_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for sleep_timer_dialog_fragment is invalid. Received: "));
                }
                Object[] objArrC22 = ViewDataBinding.C(fVar, view, 4, null, Yc.f71651Z);
                Yc yc2 = new Yc(fVar, view, (View) objArrC22[1]);
                yc2.f71652Y = -1L;
                ((ConstraintLayout) objArrC22[0]).setTag(null);
                view.setTag(R.id.dataBinding, yc2);
                yc2.x();
                return yc2;
            case BR.showcaseTimeCaption /* 397 */:
                if (!"layout/small_list_app_grid_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for small_list_app_grid is invalid. Received: "));
                }
                Object[] objArrC23 = ViewDataBinding.C(fVar, view, 3, null, null);
                C5812ad c5812ad = new C5812ad(view, (ImageView) objArrC23[1], (ConstraintLayout) objArrC23[0], fVar, (CustomTextView) objArrC23[2]);
                c5812ad.f71854c0 = -1L;
                c5812ad.f71765X.setTag(null);
                c5812ad.f71766Y.setTag(null);
                c5812ad.f71767Z.setTag(null);
                view.setTag(R.id.dataBinding, c5812ad);
                c5812ad.x();
                return c5812ad;
            case BR.shuffleActionAllowed /* 398 */:
                if (!"layout/small_list_app_grid_spacer_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for small_list_app_grid_spacer is invalid. Received: "));
                }
                C5829bd c5829bd = new C5829bd(fVar, view, (androidx.legacy.widget.Space) ViewDataBinding.C(fVar, view, 1, null, null)[0]);
                c5829bd.f71941Y = -1L;
                ((androidx.legacy.widget.Space) c5829bd.f70402X).setTag(null);
                view.setTag(R.id.dataBinding, c5829bd);
                c5829bd.x();
                return c5829bd;
            case BR.sideImage /* 399 */:
                if ("layout/small_list_c_item_0".equals(obj)) {
                    return new C5846cd(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for small_list_c_item is invalid. Received: "));
            case BR.sidePadding /* 400 */:
                if (!"layout/small_list_d_history_item_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for small_list_d_history_item is invalid. Received: "));
                }
                Object[] objArrC24 = ViewDataBinding.C(fVar, view, 4, null, null);
                C5880ed c5880ed = new C5880ed(view, (ConstraintLayout) objArrC24[0], fVar, (CustomImageView) objArrC24[1], (CustomTextView) objArrC24[3], (CustomTextView) objArrC24[2]);
                c5880ed.f72251c0 = -1L;
                c5880ed.k(InterfaceC6171w0.class);
                c5880ed.f72168X.setTag(null);
                c5880ed.f72169Y.setTag(null);
                c5880ed.f72170Z.setTag(null);
                c5880ed.f72171a0.setTag(null);
                view.setTag(R.id.dataBinding, c5880ed);
                c5880ed.x();
                return c5880ed;
            default:
                return null;
        }
    }

    public static ViewDataBinding i(androidx.databinding.f fVar, View view, int i10, Object obj) {
        switch (i10) {
            case 401:
                if ("layout/small_list_d_item_0".equals(obj)) {
                    return new C5914gd(fVar, view);
                }
                if ("layout-w600dp/small_list_d_item_0".equals(obj)) {
                    return new C5931hd(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for small_list_d_item is invalid. Received: "));
            case 402:
                if ("layout/small_list_d_item_collection_0".equals(obj)) {
                    return new C5964jd(fVar, view);
                }
                if ("layout-w600dp/small_list_d_item_collection_0".equals(obj)) {
                    return new C5981kd(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for small_list_d_item_collection is invalid. Received: "));
            case BR.skipTopPadding /* 403 */:
                if ("layout/small_list_d_item_download_0".equals(obj)) {
                    return new C6015md(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for small_list_d_item_download is invalid. Received: "));
            case 404:
                if ("layout-w600dp/small_list_d_item_end_0".equals(obj)) {
                    return new C6049od(fVar, view);
                }
                if ("layout-w834dp/small_list_d_item_end_0".equals(obj)) {
                    return new C6066pd(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for small_list_d_item_end is invalid. Received: "));
            case 405:
                if ("layout/small_list_d_item_extra_padding_0".equals(obj)) {
                    return new C6099rd(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for small_list_d_item_extra_padding is invalid. Received: "));
            case BR.softKeyboardHeight /* 406 */:
                if ("layout-w834dp/small_list_d_mid_0".equals(obj)) {
                    Object[] objArrC = ViewDataBinding.C(fVar, view, 2, null, null);
                    C6150ud c6150ud = new C6150ud(fVar, view, (CustomTextView) objArrC[1]);
                    c6150ud.f73658Z = -1L;
                    c6150ud.k(InterfaceC6171w0.class);
                    c6150ud.f73486X.setTag(null);
                    ((FrameLayout) objArrC[0]).setTag(null);
                    view.setTag(R.id.dataBinding, c6150ud);
                    c6150ud.x();
                    return c6150ud;
                }
                if (!"layout-w600dp/small_list_d_mid_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for small_list_d_mid is invalid. Received: "));
                }
                Object[] objArrC2 = ViewDataBinding.C(fVar, view, 1, null, null);
                C6133td c6133td = new C6133td(fVar, view, null);
                c6133td.f73580Z = -1L;
                ((FrameLayout) objArrC2[0]).setTag(null);
                view.setTag(R.id.dataBinding, c6133td);
                c6133td.x();
                return c6133td;
            case 407:
                if (!"layout-w600dp/small_list_d_mid_collection_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for small_list_d_mid_collection is invalid. Received: "));
                }
                Object[] objArrC3 = ViewDataBinding.C(fVar, view, 1, null, null);
                C6184wd c6184wd = new C6184wd(fVar, view, 1);
                c6184wd.f73796Y = -1L;
                ((FrameLayout) objArrC3[0]).setTag(null);
                view.setTag(R.id.dataBinding, c6184wd);
                c6184wd.x();
                return c6184wd;
            case BR.sortOrdering /* 408 */:
                if ("layout-w600dp/small_list_d_start_0".equals(obj)) {
                    return new C6218yd(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for small_list_d_start is invalid. Received: "));
            case BR.sourceData /* 409 */:
                if ("layout-w600dp/small_list_d_start_collection_0".equals(obj)) {
                    return new Ad(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for small_list_d_start_collection is invalid. Received: "));
            case 410:
                if ("layout/small_list_d_upnext_item_0".equals(obj)) {
                    return new Cd(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for small_list_d_upnext_item is invalid. Received: "));
            case BR.spotlightSubtitle /* 411 */:
                if ("layout/small_list_d_upnext_shareplay_item_0".equals(obj)) {
                    return new Ed(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for small_list_d_upnext_shareplay_item is invalid. Received: "));
            case BR.spotlightTitle /* 412 */:
                if ("layout/small_list_e_item_0".equals(obj)) {
                    return new Gd(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for small_list_e_item is invalid. Received: "));
            case BR.startMargin /* 413 */:
                if ("layout/small_list_f_item_0".equals(obj)) {
                    return new Hd(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for small_list_f_item is invalid. Received: "));
            case BR.startTime /* 414 */:
                if ("layout/small_list_footer_item_0".equals(obj)) {
                    return new Id(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for small_list_footer_item is invalid. Received: "));
            case BR.stationProviderName /* 415 */:
                if ("layout/small_list_h_item_0".equals(obj)) {
                    return new Kd(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for small_list_h_item is invalid. Received: "));
            case BR.stationSubTitle /* 416 */:
                if ("layout/small_list_h_item_centered_0".equals(obj)) {
                    return new Md(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for small_list_h_item_centered is invalid. Received: "));
            case BR.stationTitle /* 417 */:
                if ("layout/small_list_item_no_artwork_0".equals(obj)) {
                    return new Od(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for small_list_item_no_artwork is invalid. Received: "));
            case BR.statusBarHeight /* 418 */:
                if ("layout/small_switch_0".equals(obj)) {
                    return new Qd(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for small_switch is invalid. Received: "));
            case BR.statusMessage /* 419 */:
                if (!"layout/social_badges_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for social_badges is invalid. Received: "));
                }
                Object[] objArrC4 = ViewDataBinding.C(fVar, view, 7, null, null);
                Sd sd2 = new Sd(fVar, view, (CustomImageView) objArrC4[1], (CustomImageView) objArrC4[3], (CustomImageView) objArrC4[5], (Monogram) objArrC4[2], (Monogram) objArrC4[4], (Monogram) objArrC4[6], (ConstraintLayout) objArrC4[0]);
                sd2.f71119h0 = -1L;
                sd2.f71027X.setTag(null);
                sd2.f71028Y.setTag(null);
                sd2.f71029Z.setTag(null);
                sd2.f71030a0.setTag(null);
                sd2.f71031b0.setTag(null);
                sd2.f71032c0.setTag(null);
                sd2.f71033d0.setTag(null);
                view.setTag(R.id.dataBinding, sd2);
                sd2.x();
                return sd2;
            case BR.structureController /* 420 */:
                if ("layout/social_network_item_0".equals(obj)) {
                    return new Td(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for social_network_item is invalid. Received: "));
            case BR.subImageUrl /* 421 */:
                if ("layout/social_profile_cta_0".equals(obj)) {
                    return new Ud(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for social_profile_cta is invalid. Received: "));
            case BR.subText /* 422 */:
                if ("layout/social_swiping_grid_item_0".equals(obj)) {
                    return new Vd(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for social_swiping_grid_item is invalid. Received: "));
            case BR.subTitle /* 423 */:
                if ("layout/song_credits_fragment_0".equals(obj)) {
                    return new Wd(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for song_credits_fragment is invalid. Received: "));
            case BR.subtitle /* 424 */:
                if ("layout-sw600dp/song_credits_page_header_0".equals(obj)) {
                    Object[] objArrC5 = ViewDataBinding.C(fVar, view, 9, Zd.f71770i0, Zd.f71771j0);
                    CustomImageView customImageView = (CustomImageView) objArrC5[1];
                    ConstraintLayout constraintLayout = (ConstraintLayout) objArrC5[0];
                    CustomTextView customTextView = (CustomTextView) objArrC5[2];
                    CustomTextView customTextView2 = (CustomTextView) objArrC5[3];
                    Zd zd2 = new Zd(fVar, view, customImageView, constraintLayout, customTextView, customTextView2, (AbstractC5885f1) objArrC5[4]);
                    zd2.f71772h0 = -1L;
                    zd2.f71576X.setTag(null);
                    zd2.f71577Y.setTag(null);
                    zd2.f71578Z.setTag(null);
                    zd2.f71579a0.setTag(null);
                    AbstractC5885f1 abstractC5885f1 = zd2.f71580b0;
                    if (abstractC5885f1 != null) {
                        abstractC5885f1.l = zd2;
                    }
                    view.setTag(R.id.dataBinding, zd2);
                    zd2.x();
                    return zd2;
                }
                if (!"layout/song_credits_page_header_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for song_credits_page_header is invalid. Received: "));
                }
                Object[] objArrC6 = ViewDataBinding.C(fVar, view, 11, Yd.f71653i0, Yd.f71654j0);
                CustomImageView customImageView2 = (CustomImageView) objArrC6[1];
                ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrC6[0];
                CustomTextView customTextView3 = (CustomTextView) objArrC6[2];
                CustomTextView customTextView4 = (CustomTextView) objArrC6[3];
                AbstractC5885f1 abstractC5885f2 = (AbstractC5885f1) objArrC6[4];
                Yd yd2 = new Yd(fVar, view, customImageView2, constraintLayout2, customTextView3, customTextView4, abstractC5885f2);
                yd2.f71655h0 = -1L;
                yd2.f71576X.setTag(null);
                yd2.f71577Y.setTag(null);
                yd2.f71578Z.setTag(null);
                yd2.f71579a0.setTag(null);
                AbstractC5885f1 abstractC5885f3 = yd2.f71580b0;
                if (abstractC5885f3 != null) {
                    abstractC5885f3.l = yd2;
                }
                view.setTag(R.id.dataBinding, yd2);
                yd2.x();
                return yd2;
            case BR.subtitle2 /* 425 */:
                if ("layout/spacer_upnext_last_item_0".equals(obj)) {
                    return new C5813ae(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for spacer_upnext_last_item is invalid. Received: "));
            case BR.subtitleResId /* 426 */:
                if ("layout/stack_feature_b_vertical_0".equals(obj)) {
                    return new C5830be(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for stack_feature_b_vertical is invalid. Received: "));
            case BR.subtitleVisibility /* 427 */:
                if ("layout/stacked_grid_b_0".equals(obj)) {
                    return new C5847ce(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for stacked_grid_b is invalid. Received: "));
            case BR.symbolImageRes /* 428 */:
                if ("layout/stacked_grid_f_0".equals(obj)) {
                    return new C5898fe(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for stacked_grid_f is invalid. Received: "));
            case BR.tagline /* 429 */:
                if ("layout/stacked_grid_f4_0".equals(obj)) {
                    return new C5881ee(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for stacked_grid_f4 is invalid. Received: "));
            case BR.text /* 430 */:
                if (!"layout/stacked_grid_f_video_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for stacked_grid_f_video is invalid. Received: "));
                }
                Object[] objArrC7 = ViewDataBinding.C(fVar, view, 5, null, C5932he.f72561g0);
                CustomTextView customTextView5 = (CustomTextView) objArrC7[3];
                CustomTextView customTextView6 = (CustomTextView) objArrC7[2];
                C5932he c5932he = new C5932he(fVar, view, customTextView5, customTextView6, (CustomImageView) objArrC7[1]);
                c5932he.f72562f0 = -1L;
                c5932he.f72468X.setTag(null);
                c5932he.f72469Y.setTag(null);
                c5932he.f72470Z.setTag(null);
                ((FrameLayout) objArrC7[0]).setTag(null);
                view.setTag(R.id.dataBinding, c5932he);
                c5932he.x();
                return c5932he;
            case BR.textColor /* 431 */:
                if (!"layout/stacked_reactions_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for stacked_reactions is invalid. Received: "));
                }
                Object[] objArrC8 = ViewDataBinding.C(fVar, view, 5, null, null);
                C5965je c5965je = new C5965je(view, (ImageView) objArrC8[3], (ImageView) objArrC8[1], (ImageView) objArrC8[2], (ConstraintLayout) objArrC8[0], fVar, (CustomTextView) objArrC8[4]);
                c5965je.f72740g0 = -1L;
                c5965je.f72652X.setTag(null);
                c5965je.f72653Y.setTag(null);
                c5965je.f72654Z.setTag(null);
                c5965je.f72655a0.setTag(null);
                c5965je.f72656b0.setTag(null);
                view.setTag(R.id.dataBinding, c5965je);
                c5965je.x();
                return c5965je;
            case BR.textColorOverride /* 432 */:
                if (!"layout/store_page_layout_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for store_page_layout is invalid. Received: "));
                }
                Object[] objArrC9 = ViewDataBinding.C(fVar, view, 5, null, C5982ke.f72816Z);
                RelativeLayout relativeLayout = (RelativeLayout) objArrC9[0];
                C5982ke c5982ke = new C5982ke(fVar, view, relativeLayout);
                c5982ke.f72817Y = -1L;
                ((RelativeLayout) c5982ke.f70402X).setTag(null);
                view.setTag(R.id.dataBinding, c5982ke);
                c5982ke.x();
                return c5982ke;
            case BR.thumbnailBGColor /* 433 */:
                if (!"layout/subheader_with_button_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for subheader_with_button is invalid. Received: "));
                }
                Object[] objArrC10 = ViewDataBinding.C(fVar, view, 6, null, C5999le.f72925g0);
                CustomTextButton customTextButton = (CustomTextButton) objArrC10[3];
                View view2 = (View) objArrC10[4];
                C5999le c5999le = new C5999le(fVar, view, customTextButton, view2, (ConstraintLayout) objArrC10[0], (CustomTextView) objArrC10[2], (CustomTextView) objArrC10[1]);
                c5999le.f72926f0 = -1L;
                ((CustomTextButton) c5999le.f73426Y).setTag(null);
                ((ConstraintLayout) c5999le.f73428a0).setTag(null);
                c5999le.f73425X.setTag(null);
                ((CustomTextView) c5999le.f73429b0).setTag(null);
                view.setTag(R.id.dataBinding, c5999le);
                c5999le.x();
                return c5999le;
            case BR.thumbnailImageUrl /* 434 */:
                if (!"layout/subscription_upsell_button_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for subscription_upsell_button is invalid. Received: "));
                }
                Object[] objArrC11 = ViewDataBinding.C(fVar, view, 7, null, C6033ne.f73086g0);
                ImageView imageView = (ImageView) objArrC11[2];
                ImageView imageView2 = (ImageView) objArrC11[1];
                ImageView imageView3 = (ImageView) objArrC11[4];
                C6033ne c6033ne = new C6033ne(view, imageView, imageView2, imageView3, (ConstraintLayout) objArrC11[0], fVar, (CustomTextView) objArrC11[3]);
                c6033ne.f73087f0 = -1L;
                c6033ne.f72980X.setTag(null);
                c6033ne.f72981Y.setTag(null);
                c6033ne.f72982Z.setTag(null);
                c6033ne.f72983a0.setTag(null);
                c6033ne.f72984b0.setTag(null);
                view.setTag(R.id.dataBinding, c6033ne);
                c6033ne.x();
                return c6033ne;
            case BR.tileBG /* 435 */:
                if ("layout/suggested_songs_bottom_background_0".equals(obj)) {
                    return new C6050oe(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for suggested_songs_bottom_background is invalid. Received: "));
            case BR.tileDescription /* 436 */:
                if (!"layout/suggested_songs_picker_swoosh_header_0".equals(obj)) {
                    throw new IllegalArgumentException(G4.A.b(obj, "The tag for suggested_songs_picker_swoosh_header is invalid. Received: "));
                }
                Object[] objArrC12 = ViewDataBinding.C(fVar, view, 5, null, C6084qe.f73314e0);
                C6084qe c6084qe = new C6084qe(fVar, view, (ConstraintLayout) objArrC12[0], (CustomTextView) objArrC12[2], (CustomTextView) objArrC12[1], (TintableImageView) objArrC12[3]);
                c6084qe.f73315d0 = -1L;
                c6084qe.f73219X.setTag(null);
                c6084qe.f73220Y.setTag(null);
                c6084qe.f73221Z.setTag(null);
                c6084qe.f73222a0.setTag(null);
                view.setTag(R.id.dataBinding, c6084qe);
                c6084qe.x();
                return c6084qe;
            case BR.tileTitle /* 437 */:
                if ("layout/super_hero_container_a_0".equals(obj)) {
                    return new C6117se(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for super_hero_container_a is invalid. Received: "));
            case BR.tileUrl /* 438 */:
                if ("layout/swiping_chart_a2_b_0".equals(obj)) {
                    return new C6134te(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for swiping_chart_a2_b is invalid. Received: "));
            case BR.tilesPerRow /* 439 */:
                if ("layout/swiping_chart_expanded_0".equals(obj)) {
                    return new C6168ve(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for swiping_chart_expanded is invalid. Received: "));
            case BR.timeCaption /* 440 */:
                if ("layout/swiping_chart_item_a2_0".equals(obj)) {
                    return new C6202xe(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for swiping_chart_item_a2 is invalid. Received: "));
            case BR.title /* 441 */:
                if ("layout/swiping_chart_list_a2_0".equals(obj)) {
                    return new C6236ze(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for swiping_chart_list_a2 is invalid. Received: "));
            case BR.titleExistsInImage /* 442 */:
                if ("layout/swiping_download_progress_button_0".equals(obj)) {
                    return new Be(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for swiping_download_progress_button is invalid. Received: "));
            case BR.titleResId /* 443 */:
                if ("layout/swiping_feature_a_c_0".equals(obj)) {
                    return new De(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for swiping_feature_a_c is invalid. Received: "));
            case BR.topBody /* 444 */:
                if ("layout/swiping_feature_b_0".equals(obj)) {
                    return new Fe(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for swiping_feature_b is invalid. Received: "));
            case BR.topImage /* 445 */:
                if ("layout/swiping_feature_b_catalog_0".equals(obj)) {
                    return new He(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for swiping_feature_b_catalog is invalid. Received: "));
            case BR.topPadding /* 446 */:
                if ("layout/swiping_feature_b_j_0".equals(obj)) {
                    return new Ie(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for swiping_feature_b_j is invalid. Received: "));
            case BR.topTitle /* 447 */:
                if ("layout/swiping_feature_d_0".equals(obj)) {
                    return new Je(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for swiping_feature_d is invalid. Received: "));
            case BR.totalTime /* 448 */:
                if ("layout/swiping_grid_a_c_0".equals(obj)) {
                    return new Le(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for swiping_grid_a_c is invalid. Received: "));
            case BR.totalTimeFormatted /* 449 */:
                if ("layout/swiping_grid_a_catalog_only_0".equals(obj)) {
                    return new Ne(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for swiping_grid_a_catalog_only is invalid. Received: "));
            case BR.trackProfileOwner /* 450 */:
                if ("layout/swiping_grid_a_standard_0".equals(obj)) {
                    return new Pe(fVar, view);
                }
                throw new IllegalArgumentException(G4.A.b(obj, "The tag for swiping_grid_a_standard is invalid. Received: "));
            default:
                return null;
        }
    }

    @Override // androidx.databinding.e
    public final List<androidx.databinding.e> collectDependencies() {
        ArrayList arrayList = new ArrayList(7);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.airbnb.epoxy.databinding.DataBinderMapperImpl());
        arrayList.add(new com.apple.android.datamodel.DataBinderMapperImpl());
        arrayList.add(new com.apple.android.medialibrary.DataBinderMapperImpl());
        arrayList.add(new com.apple.android.music.figarometrics.DataBinderMapperImpl());
        arrayList.add(new com.apple.android.music.mediaapi.DataBinderMapperImpl());
        arrayList.add(new com.apple.android.music.playback.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.e
    public final String convertBrIdToString(int i10) {
        return a.f37955a.get(i10);
    }

    @Override // androidx.databinding.e
    public final ViewDataBinding getDataBinder(androidx.databinding.f fVar, View view, int i10) {
        int i11 = f37954a.get(i10);
        if (i11 <= 0) {
            return null;
        }
        Object tag = view.getTag();
        if (tag == null) {
            throw new RuntimeException("view must have a tag");
        }
        switch ((i11 - 1) / 50) {
            case 0:
                return a(fVar, view, i11, tag);
            case 1:
                return b(fVar, view, i11, tag);
            case 2:
                return c(fVar, view, i11, tag);
            case 3:
                return d(fVar, view, i11, tag);
            case 4:
                return e(fVar, view, i11, tag);
            case 5:
                return f(fVar, view, i11, tag);
            case 6:
                return g(fVar, view, i11, tag);
            case 7:
                return h(fVar, view, i11, tag);
            case 8:
                return i(fVar, view, i11, tag);
            case 9:
                switch (i11) {
                    case BR.tracklistGradientVisible /* 451 */:
                        if (!"layout/swiping_grid_b_multiroom_0".equals(tag)) {
                            throw new IllegalArgumentException(G4.A.b(tag, "The tag for swiping_grid_b_multiroom is invalid. Received: "));
                        }
                        Object[] objArrC = ViewDataBinding.C(fVar, view, 6, null, Re.f71037o0);
                        CustomTextView customTextView = (CustomTextView) objArrC[4];
                        CustomImageView customImageView = (CustomImageView) objArrC[1];
                        Re re2 = new Re(fVar, view, customTextView, customImageView, (CustomTextView) objArrC[3], (ConstraintLayout) objArrC[0], (CustomTextView) objArrC[2]);
                        re2.f71038n0 = -1L;
                        re2.f70950X.setTag(null);
                        re2.f70951Y.setTag(null);
                        re2.f70952Z.setTag(null);
                        re2.f70953a0.setTag(null);
                        re2.f70954b0.setTag(null);
                        view.setTag(R.id.dataBinding, re2);
                        re2.x();
                        return re2;
                    case BR.translation /* 452 */:
                        if (!"layout/swiping_grid_b_standard_0".equals(tag)) {
                            throw new IllegalArgumentException(G4.A.b(tag, "The tag for swiping_grid_b_standard is invalid. Received: "));
                        }
                        Object[] objArrC2 = ViewDataBinding.C(fVar, view, 7, Te.f71199r0, Te.f71200s0);
                        AbstractC6189x1 abstractC6189x1 = (AbstractC6189x1) objArrC2[5];
                        CustomTextView customTextView2 = (CustomTextView) objArrC2[4];
                        CustomImageView customImageView2 = (CustomImageView) objArrC2[1];
                        Te te2 = new Te(fVar, view, abstractC6189x1, customTextView2, customImageView2, (CustomTextView) objArrC2[3], (ConstraintLayout) objArrC2[0], (CustomTextView) objArrC2[2]);
                        te2.f71201q0 = -1L;
                        AbstractC6189x1 abstractC6189x2 = te2.f71120X;
                        if (abstractC6189x2 != null) {
                            abstractC6189x2.l = te2;
                        }
                        te2.f71121Y.setTag(null);
                        te2.f71122Z.setTag(null);
                        te2.f71123a0.setTag(null);
                        te2.f71124b0.setTag(null);
                        te2.f71125c0.setTag(null);
                        view.setTag(R.id.dataBinding, te2);
                        te2.x();
                        return te2;
                    case BR.transportButtonColorStates /* 453 */:
                        if (!"layout/swiping_grid_d_0".equals(tag)) {
                            throw new IllegalArgumentException(G4.A.b(tag, "The tag for swiping_grid_d is invalid. Received: "));
                        }
                        Object[] objArrC3 = ViewDataBinding.C(fVar, view, 5, null, null);
                        Ve ve2 = new Ve(view, (FrameLayout) objArrC3[1], (ConstraintLayout) objArrC3[0], fVar, (CustomImageView) objArrC3[2], (CustomTextView) objArrC3[3], (CustomTextView) objArrC3[4]);
                        ve2.f71395m0 = -1L;
                        ve2.f71269X.setTag(null);
                        ve2.f71270Y.setTag(null);
                        ve2.f71271Z.setTag(null);
                        ve2.f71272a0.setTag(null);
                        ve2.f71273b0.setTag(null);
                        view.setTag(R.id.dataBinding, ve2);
                        ve2.x();
                        return ve2;
                    case BR.upcomingTime /* 454 */:
                        if ("layout/swiping_grid_e_0".equals(tag)) {
                            return new Ye(fVar, view);
                        }
                        throw new IllegalArgumentException(G4.A.b(tag, "The tag for swiping_grid_e is invalid. Received: "));
                    case BR.upsellTitle /* 455 */:
                        if ("layout/swiping_grid_e7_0".equals(tag)) {
                            return new Xe(fVar, view);
                        }
                        throw new IllegalArgumentException(G4.A.b(tag, "The tag for swiping_grid_e7 is invalid. Received: "));
                    case BR.useBigFont /* 456 */:
                        if ("layout/swiping_grid_expanded_0".equals(tag)) {
                            return new Ze(fVar, view);
                        }
                        throw new IllegalArgumentException(G4.A.b(tag, "The tag for swiping_grid_expanded is invalid. Received: "));
                    case BR.useKnockout /* 457 */:
                        if (!"layout/swiping_grid_l_friend_0".equals(tag)) {
                            throw new IllegalArgumentException(G4.A.b(tag, "The tag for swiping_grid_l_friend is invalid. Received: "));
                        }
                        Object[] objArrC4 = ViewDataBinding.C(fVar, view, 9, null, C5831bf.f71946n0);
                        ImageView imageView = (ImageView) objArrC4[7];
                        CustomTextToggleButton customTextToggleButton = (CustomTextToggleButton) objArrC4[6];
                        CustomImageView customImageView3 = (CustomImageView) objArrC4[1];
                        Monogram monogram = (Monogram) objArrC4[2];
                        MaterialCardView materialCardView = (MaterialCardView) objArrC4[0];
                        ImageView imageView2 = (ImageView) objArrC4[3];
                        CustomTextView customTextView3 = (CustomTextView) objArrC4[5];
                        C5831bf c5831bf = new C5831bf(fVar, view, imageView, customTextToggleButton, customImageView3, monogram, materialCardView, imageView2, customTextView3, (CustomTextView) objArrC4[4]);
                        c5831bf.f71947m0 = -1L;
                        c5831bf.f71858X.setTag(null);
                        c5831bf.f71859Y.setTag(null);
                        c5831bf.f71860Z.setTag(null);
                        c5831bf.f71861a0.setTag(null);
                        c5831bf.f71862b0.setTag(null);
                        c5831bf.f71863c0.setTag(null);
                        c5831bf.f71864d0.setTag(null);
                        c5831bf.f71865e0.setTag(null);
                        view.setTag(R.id.dataBinding, c5831bf);
                        c5831bf.x();
                        return c5831bf;
                    case BR.useWidePointer /* 458 */:
                        if (!"layout/swiping_grid_social_profile_0".equals(tag)) {
                            throw new IllegalArgumentException(G4.A.b(tag, "The tag for swiping_grid_social_profile is invalid. Received: "));
                        }
                        Object[] objArrC5 = ViewDataBinding.C(fVar, view, 6, null, null);
                        C5865df c5865df = new C5865df(fVar, view, (CustomImageView) objArrC5[2], (FrameLayout) objArrC5[1], (Monogram) objArrC5[3], (CustomTextView) objArrC5[5], (ConstraintLayout) objArrC5[0], (CustomTextView) objArrC5[4]);
                        c5865df.f72184n0 = -1L;
                        c5865df.f72063X.setTag(null);
                        c5865df.f72064Y.setTag(null);
                        c5865df.f72065Z.setTag(null);
                        c5865df.f72066a0.setTag(null);
                        c5865df.f72067b0.setTag(null);
                        c5865df.f72068c0.setTag(null);
                        view.setTag(R.id.dataBinding, c5865df);
                        c5865df.x();
                        return c5865df;
                    case BR.userName /* 459 */:
                        if ("layout/swiping_large_list_d_multiroom_0".equals(tag)) {
                            return new C5899ff(fVar, view);
                        }
                        throw new IllegalArgumentException(G4.A.b(tag, "The tag for swiping_large_list_d_multiroom is invalid. Received: "));
                    case BR.videoAssetUrl /* 460 */:
                        if ("layout/swiping_large_list_d_multiroom_spotlight_video_0".equals(tag)) {
                            return new C5933hf(fVar, view);
                        }
                        throw new IllegalArgumentException(G4.A.b(tag, "The tag for swiping_large_list_d_multiroom_spotlight_video is invalid. Received: "));
                    case BR.warningMessage /* 461 */:
                        if ("layout/swiping_list_feature_0".equals(tag)) {
                            return new Cif(fVar, view);
                        }
                        throw new IllegalArgumentException(G4.A.b(tag, "The tag for swiping_list_feature is invalid. Received: "));
                    case BR.widthPercent /* 462 */:
                        if ("layout/swiping_multiroom_feature_b_0".equals(tag)) {
                            return new C5983kf(fVar, view);
                        }
                        throw new IllegalArgumentException(G4.A.b(tag, "The tag for swiping_multiroom_feature_b is invalid. Received: "));
                    case 463:
                        if ("layout/swiping_view_page_header_action_button_0".equals(tag)) {
                            return new C6000lf(fVar, view);
                        }
                        throw new IllegalArgumentException(G4.A.b(tag, "The tag for swiping_view_page_header_action_button is invalid. Received: "));
                    case 464:
                        if ("layout/swiping_view_track_action_button_0".equals(tag)) {
                            return new C6034nf(fVar, view);
                        }
                        throw new IllegalArgumentException(G4.A.b(tag, "The tag for swiping_view_track_action_button is invalid. Received: "));
                    case 465:
                        if (!"layout/swiping_view_waiting_ring_0".equals(tag)) {
                            throw new IllegalArgumentException(G4.A.b(tag, "The tag for swiping_view_waiting_ring is invalid. Received: "));
                        }
                        C6068pf c6068pf = new C6068pf(fVar, view, (TintableImageView) ViewDataBinding.C(fVar, view, 1, null, null)[0]);
                        c6068pf.f73225d0 = -1L;
                        c6068pf.f73156X.setTag(null);
                        view.setTag(R.id.dataBinding, c6068pf);
                        c6068pf.x();
                        return c6068pf;
                    case 466:
                        if (!"layout/swping_large_list_d2_station_0".equals(tag)) {
                            throw new IllegalArgumentException(G4.A.b(tag, "The tag for swping_large_list_d2_station is invalid. Received: "));
                        }
                        Object[] objArrC6 = ViewDataBinding.C(fVar, view, 11, null, C6101rf.f73408n0);
                        CustomTextView customTextView4 = (CustomTextView) objArrC6[2];
                        CustomTextView customTextView5 = (CustomTextView) objArrC6[4];
                        View view2 = (View) objArrC6[6];
                        CustomImageView customImageView4 = (CustomImageView) objArrC6[1];
                        CustomTextView customTextView6 = (CustomTextView) objArrC6[5];
                        CustomTextView customTextView7 = (CustomTextView) objArrC6[3];
                        C6101rf c6101rf = new C6101rf(view, view2, fVar, customImageView4, customTextView4, customTextView5, customTextView6, customTextView7);
                        c6101rf.f73409m0 = -1L;
                        c6101rf.f73316X.setTag(null);
                        c6101rf.f73317Y.setTag(null);
                        c6101rf.f73318Z.setTag(null);
                        c6101rf.f73319a0.setTag(null);
                        ((ConstraintLayout) objArrC6[0]).setTag(null);
                        c6101rf.f73320b0.setTag(null);
                        c6101rf.f73321c0.setTag(null);
                        view.setTag(R.id.dataBinding, c6101rf);
                        c6101rf.x();
                        return c6101rf;
                    case 467:
                        if ("layout/tablet_header_section_b2_0".equals(tag)) {
                            return new C6118sf(fVar, view);
                        }
                        throw new IllegalArgumentException(G4.A.b(tag, "The tag for tablet_header_section_b2 is invalid. Received: "));
                    case 468:
                        if ("layout/tablet_medium_list_item_0".equals(tag)) {
                            return new C6152uf(fVar, view);
                        }
                        throw new IllegalArgumentException(G4.A.b(tag, "The tag for tablet_medium_list_item is invalid. Received: "));
                    case 469:
                        if ("layout/text_block_d_0".equals(tag)) {
                            return new C6169vf(fVar, view);
                        }
                        throw new IllegalArgumentException(G4.A.b(tag, "The tag for text_block_d is invalid. Received: "));
                    case 470:
                        if (!"layout/text_block_d_item_0".equals(tag)) {
                            throw new IllegalArgumentException(G4.A.b(tag, "The tag for text_block_d_item is invalid. Received: "));
                        }
                        Object[] objArrC7 = ViewDataBinding.C(fVar, view, 3, null, null);
                        C6186wf c6186wf = new C6186wf(fVar, view, (AutosizeTextView) objArrC7[1], (CustomTextView) objArrC7[2]);
                        c6186wf.f73810a0 = -1L;
                        ((LinearLayout) objArrC7[0]).setTag(null);
                        ((AutosizeTextView) c6186wf.f72574X).setTag(null);
                        ((CustomTextView) c6186wf.f72575Y).setTag(null);
                        view.setTag(R.id.dataBinding, c6186wf);
                        c6186wf.x();
                        return c6186wf;
                    case 471:
                        if (!"layout/text_block_e_0".equals(tag)) {
                            throw new IllegalArgumentException(G4.A.b(tag, "The tag for text_block_e is invalid. Received: "));
                        }
                        Object[] objArrC8 = ViewDataBinding.C(fVar, view, 4, null, null);
                        C6203xf c6203xf = new C6203xf(fVar, view, (CustomTextView) objArrC8[1], (CustomTextView) objArrC8[2], (CustomTextView) objArrC8[3]);
                        c6203xf.f73890c0 = -1L;
                        ((CustomTextView) c6203xf.f70140X).setTag(null);
                        ((CustomTextView) c6203xf.f70142Z).setTag(null);
                        ((LinearLayout) objArrC8[0]).setTag(null);
                        ((CustomTextView) c6203xf.f70143a0).setTag(null);
                        view.setTag(R.id.dataBinding, c6203xf);
                        c6203xf.x();
                        return c6203xf;
                    case 472:
                        if ("layout/toolbar_collapsing_actionbar_0".equals(tag)) {
                            Object[] objArrC9 = ViewDataBinding.C(fVar, view, 14, null, C6237zf.f74106k0);
                            View view3 = (View) objArrC9[1];
                            View view4 = (View) objArrC9[2];
                            AppBarLayout appBarLayout = (AppBarLayout) objArrC9[0];
                            FrameLayout frameLayout = (FrameLayout) objArrC9[8];
                            CustomTextView customTextView8 = (CustomTextView) objArrC9[6];
                            CollapsingToolbarLayout collapsingToolbarLayout = (CollapsingToolbarLayout) objArrC9[3];
                            RelativeLayout relativeLayout = (RelativeLayout) objArrC9[9];
                            AutosizeTextView autosizeTextView = (AutosizeTextView) objArrC9[11];
                            SwitchCompat switchCompat = (SwitchCompat) objArrC9[12];
                            AutosizeTextView autosizeTextView2 = (AutosizeTextView) objArrC9[10];
                            C6237zf c6237zf = new C6237zf(fVar, view, view3, view4, appBarLayout, frameLayout, customTextView8, collapsingToolbarLayout, relativeLayout, autosizeTextView, switchCompat, autosizeTextView2, (View) objArrC9[13]);
                            c6237zf.f74107j0 = -1L;
                            c6237zf.f74000Z.setTag(null);
                            view.setTag(R.id.dataBinding, c6237zf);
                            c6237zf.x();
                            return c6237zf;
                        }
                        if (!"layout-w600dp/toolbar_collapsing_actionbar_0".equals(tag)) {
                            throw new IllegalArgumentException(G4.A.b(tag, "The tag for toolbar_collapsing_actionbar is invalid. Received: "));
                        }
                        Object[] objArrC10 = ViewDataBinding.C(fVar, view, 14, null, Af.f69579k0);
                        View view5 = (View) objArrC10[2];
                        View view6 = (View) objArrC10[1];
                        AppBarLayout appBarLayout2 = (AppBarLayout) objArrC10[0];
                        FrameLayout frameLayout2 = (FrameLayout) objArrC10[8];
                        CustomTextView customTextView9 = (CustomTextView) objArrC10[6];
                        CollapsingToolbarLayout collapsingToolbarLayout2 = (CollapsingToolbarLayout) objArrC10[3];
                        RelativeLayout relativeLayout2 = (RelativeLayout) objArrC10[9];
                        AutosizeTextView autosizeTextView3 = (AutosizeTextView) objArrC10[11];
                        SwitchCompat switchCompat2 = (SwitchCompat) objArrC10[12];
                        AutosizeTextView autosizeTextView4 = (AutosizeTextView) objArrC10[10];
                        Af af2 = new Af(fVar, view, view5, view6, appBarLayout2, frameLayout2, customTextView9, collapsingToolbarLayout2, relativeLayout2, autosizeTextView3, switchCompat2, autosizeTextView4, (View) objArrC10[13]);
                        af2.f69580j0 = -1L;
                        af2.f74000Z.setTag(null);
                        view.setTag(R.id.dataBinding, af2);
                        af2.x();
                        return af2;
                    case 473:
                        if ("layout/toolbar_collapsing_actionbar_with_upsell_0".equals(tag)) {
                            return new Bf(fVar, view);
                        }
                        throw new IllegalArgumentException(G4.A.b(tag, "The tag for toolbar_collapsing_actionbar_with_upsell is invalid. Received: "));
                    case 474:
                        if (!"layout/unsubscribed_upsell_0".equals(tag)) {
                            throw new IllegalArgumentException(G4.A.b(tag, "The tag for unsubscribed_upsell is invalid. Received: "));
                        }
                        Object[] objArrC11 = ViewDataBinding.C(fVar, view, 7, null, Df.f69821i0);
                        CustomTextView customTextView10 = (CustomTextView) objArrC11[3];
                        View view7 = (View) objArrC11[5];
                        Df df2 = new Df(fVar, view, customTextView10, view7, (CustomTextView) objArrC11[4], (MaterialCardView) objArrC11[0], (CustomTextView) objArrC11[2], (CustomImageView) objArrC11[1]);
                        df2.f69822h0 = -1L;
                        df2.f69736X.setTag(null);
                        df2.f69738Z.setTag(null);
                        df2.f69739a0.setTag(null);
                        df2.f69740b0.setTag(null);
                        df2.f69741c0.setTag(null);
                        view.setTag(R.id.dataBinding, df2);
                        df2.x();
                        return df2;
                    case 475:
                        if ("layout/user_profile_badge_0".equals(tag)) {
                            return new Ff(fVar, view);
                        }
                        throw new IllegalArgumentException(G4.A.b(tag, "The tag for user_profile_badge is invalid. Received: "));
                    case 476:
                        if ("layout/vertical_space_0".equals(tag)) {
                            return new Hf(fVar, view);
                        }
                        throw new IllegalArgumentException(G4.A.b(tag, "The tag for vertical_space is invalid. Received: "));
                    case 477:
                        if ("layout/video_main_layout_0".equals(tag)) {
                            return new Jf(fVar, view);
                        }
                        throw new IllegalArgumentException(G4.A.b(tag, "The tag for video_main_layout is invalid. Received: "));
                    case 478:
                        if ("layout/view_dialog_deauth_social_network_0".equals(tag)) {
                            return new Kf(fVar, view);
                        }
                        throw new IllegalArgumentException(G4.A.b(tag, "The tag for view_dialog_deauth_social_network is invalid. Received: "));
                    case 479:
                        if (!"layout/view_divider_0".equals(tag)) {
                            throw new IllegalArgumentException(G4.A.b(tag, "The tag for view_divider is invalid. Received: "));
                        }
                        Lf lf2 = new Lf(fVar, view, (View) ViewDataBinding.C(fVar, view, 1, null, null)[0]);
                        lf2.f70458Y = -1L;
                        lf2.f73410X.setTag(null);
                        view.setTag(R.id.dataBinding, lf2);
                        lf2.x();
                        return lf2;
                    case 480:
                        if ("layout/view_download_caramella_progress_0".equals(tag)) {
                            return new Nf(fVar, view);
                        }
                        throw new IllegalArgumentException(G4.A.b(tag, "The tag for view_download_caramella_progress is invalid. Received: "));
                    case 481:
                        if ("layout/view_equalizer_band_level_header_0".equals(tag)) {
                            return new Of(fVar, view);
                        }
                        throw new IllegalArgumentException(G4.A.b(tag, "The tag for view_equalizer_band_level_header is invalid. Received: "));
                    case 482:
                        if ("layout/view_equalizer_band_level_item_0".equals(tag)) {
                            return new Qf(fVar, view);
                        }
                        throw new IllegalArgumentException(G4.A.b(tag, "The tag for view_equalizer_band_level_item is invalid. Received: "));
                    case 483:
                        if ("layout/view_item_download_progress_0".equals(tag)) {
                            return new Sf(fVar, view);
                        }
                        throw new IllegalArgumentException(G4.A.b(tag, "The tag for view_item_download_progress is invalid. Received: "));
                    case 484:
                        if (!"layout/view_listen_now_set_up_social_profile_block_0".equals(tag)) {
                            throw new IllegalArgumentException(G4.A.b(tag, "The tag for view_listen_now_set_up_social_profile_block is invalid. Received: "));
                        }
                        Object[] objArrC12 = ViewDataBinding.C(fVar, view, 8, null, Uf.f71284i0);
                        CustomTextButton customTextButton = (CustomTextButton) objArrC12[4];
                        CustomImageView customImageView5 = (CustomImageView) objArrC12[1];
                        ImageView imageView3 = (ImageView) objArrC12[7];
                        CustomTextView customTextView11 = (CustomTextView) objArrC12[3];
                        CustomTextView customTextView12 = (CustomTextView) objArrC12[2];
                        Uf uf2 = new Uf(fVar, view, customTextButton, customImageView5, imageView3, customTextView11, customTextView12);
                        uf2.f71285h0 = -1L;
                        uf2.f71202X.setTag(null);
                        uf2.f71203Y.setTag(null);
                        ((ConstraintLayout) objArrC12[0]).setTag(null);
                        uf2.f71205a0.setTag(null);
                        uf2.f71206b0.setTag(null);
                        view.setTag(R.id.dataBinding, uf2);
                        uf2.x();
                        return uf2;
                    case 485:
                        if (!"layout/view_loader_include_0".equals(tag)) {
                            throw new IllegalArgumentException(G4.A.b(tag, "The tag for view_loader_include is invalid. Received: "));
                        }
                        Wf wf2 = new Wf(fVar, view, (Loader) ViewDataBinding.C(fVar, view, 1, null, null)[0]);
                        wf2.f71472Y = -1L;
                        wf2.f71396X.setTag(null);
                        view.setTag(R.id.dataBinding, wf2);
                        wf2.x();
                        return wf2;
                    case 486:
                        if (!"layout/view_motion_container_0".equals(tag)) {
                            throw new IllegalArgumentException(G4.A.b(tag, "The tag for view_motion_container is invalid. Received: "));
                        }
                        Object[] objArrC13 = ViewDataBinding.C(fVar, view, 7, null, Yf.f71661d0);
                        Yf yf2 = new Yf(fVar, view, (View) objArrC13[5], (View) objArrC13[6], (View) objArrC13[4], (PlayerTransitionImageView) objArrC13[1], (TextureView) objArrC13[2]);
                        yf2.f71662c0 = -1L;
                        ((ConstraintLayout) objArrC13[0]).setTag(null);
                        yf2.f71591a0.setTag(null);
                        view.setTag(R.id.dataBinding, yf2);
                        yf2.x();
                        return yf2;
                    case 487:
                        if ("layout/view_page_header_action_button_0".equals(tag)) {
                            return new Zf(fVar, view);
                        }
                        throw new IllegalArgumentException(G4.A.b(tag, "The tag for view_page_header_action_button is invalid. Received: "));
                    case FcKind.MULTIPLY_RADIO_LIST /* 488 */:
                        if ("layout/view_search_lyrics_feature_0".equals(tag)) {
                            return new ag(fVar, view);
                        }
                        throw new IllegalArgumentException(G4.A.b(tag, "The tag for view_search_lyrics_feature is invalid. Received: "));
                    case FcKind.MULTIPLY_RADIO_LIVE_SHOW /* 489 */:
                        if (!"layout/view_search_lyrics_recently_searched_0".equals(tag)) {
                            throw new IllegalArgumentException(G4.A.b(tag, "The tag for view_search_lyrics_recently_searched is invalid. Received: "));
                        }
                        Object[] objArrC14 = ViewDataBinding.C(fVar, view, 5, null, bg.f71948a0);
                        bg bgVar = new bg(fVar, view, (CustomTextView) objArrC14[2], (FrameLayout) objArrC14[1]);
                        bgVar.f71949Z = -1L;
                        bgVar.k(InterfaceC6171w0.class);
                        ((ConstraintLayout) objArrC14[0]).setTag(null);
                        ((CustomTextView) bgVar.f71882X).setTag(null);
                        ((FrameLayout) bgVar.f71883Y).setTag(null);
                        view.setTag(R.id.dataBinding, bgVar);
                        bgVar.x();
                        return bgVar;
                    case 490:
                        if ("layout/view_track_action_button_0".equals(tag)) {
                            return new dg(fVar, view);
                        }
                        throw new IllegalArgumentException(G4.A.b(tag, "The tag for view_track_action_button is invalid. Received: "));
                    case 491:
                        if (!"layout/view_vocal_attenuation_0".equals(tag)) {
                            throw new IllegalArgumentException(G4.A.b(tag, "The tag for view_vocal_attenuation is invalid. Received: "));
                        }
                        Object[] objArrC15 = ViewDataBinding.C(fVar, view, 4, null, fg.f72387c0);
                        fg fgVar = new fg(fVar, view, (MaterialCardView) objArrC15[0], (ConstraintLayout) objArrC15[2], (ImageView) objArrC15[1], (MaskingView) objArrC15[3]);
                        fgVar.f72388b0 = -1L;
                        fgVar.f72270X.setTag(null);
                        fgVar.f72272Z.setTag(null);
                        view.setTag(R.id.dataBinding, fgVar);
                        fgVar.x();
                        return fgVar;
                    case 492:
                        if (!"layout/view_waiting_ring_0".equals(tag)) {
                            throw new IllegalArgumentException(G4.A.b(tag, "The tag for view_waiting_ring is invalid. Received: "));
                        }
                        hg hgVar = new hg(fVar, view, (TintableImageView) ViewDataBinding.C(fVar, view, 1, null, null)[0]);
                        hgVar.f72569d0 = -1L;
                        hgVar.f72487X.setTag(null);
                        view.setTag(R.id.dataBinding, hgVar);
                        hgVar.x();
                        return hgVar;
                    case 493:
                        if (!"layout/welcome_contextual_offer_0".equals(tag)) {
                            throw new IllegalArgumentException(G4.A.b(tag, "The tag for welcome_contextual_offer is invalid. Received: "));
                        }
                        Object[] objArrC16 = ViewDataBinding.C(fVar, view, 14, null, ig.f72663a0);
                        CustomImageView customImageView6 = (CustomImageView) objArrC16[1];
                        ConstraintLayout constraintLayout = (ConstraintLayout) objArrC16[0];
                        ig igVar = new ig(fVar, view, customImageView6, constraintLayout);
                        igVar.f72664Z = -1L;
                        ((CustomImageView) igVar.f71882X).setTag(null);
                        ((ConstraintLayout) igVar.f71883Y).setTag(null);
                        view.setTag(R.id.dataBinding, igVar);
                        igVar.x();
                        return igVar;
                    case 494:
                        if (!"layout/welcome_offer_0".equals(tag)) {
                            throw new IllegalArgumentException(G4.A.b(tag, "The tag for welcome_offer is invalid. Received: "));
                        }
                        Object[] objArrC17 = ViewDataBinding.C(fVar, view, 15, null, kg.f72821g0);
                        CustomTextView customTextView13 = (CustomTextView) objArrC17[7];
                        ImageView imageView4 = (ImageView) objArrC17[3];
                        CustomTextView customTextView14 = (CustomTextView) objArrC17[9];
                        CustomTextView customTextView15 = (CustomTextView) objArrC17[6];
                        CustomTextButton customTextButton2 = (CustomTextButton) objArrC17[11];
                        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrC17[0];
                        CustomTextView customTextView16 = (CustomTextView) objArrC17[2];
                        kg kgVar = new kg(fVar, view, customTextView13, imageView4, customTextView14, customTextView15, customTextButton2, constraintLayout2, customTextView16, (CustomTextView) objArrC17[5]);
                        kgVar.f72822f0 = -1L;
                        kgVar.f72756c0.setTag(null);
                        view.setTag(R.id.dataBinding, kgVar);
                        kgVar.x();
                        return kgVar;
                    default:
                        return null;
                }
            default:
                return null;
        }
    }

    @Override // androidx.databinding.e
    public final int getLayoutId(String str) {
        Integer num;
        if (str == null || (num = b.f37956a.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }

    @Override // androidx.databinding.e
    public final ViewDataBinding getDataBinder(androidx.databinding.f fVar, View[] viewArr, int i10) {
        int i11;
        if (viewArr != null && viewArr.length != 0 && (i11 = f37954a.get(i10)) > 0) {
            Object tag = viewArr[0].getTag();
            if (tag == null) {
                throw new RuntimeException("view must have a tag");
            }
            if (i11 == 25) {
                if ("layout/activity_icloudmember_enter_password_0".equals(tag)) {
                    return new p338q8.M(fVar, viewArr);
                }
                throw new IllegalArgumentException(G4.A.b(tag, "The tag for activity_icloudmember_enter_password is invalid. Received: "));
            }
            if (i11 != 126) {
                switch (i11) {
                    case 110:
                        if ("layout/drawer_nav_footer_active_account_monogram_0".equals(tag)) {
                            return new C5887f3(fVar, viewArr);
                        }
                        throw new IllegalArgumentException(G4.A.b(tag, "The tag for drawer_nav_footer_active_account_monogram is invalid. Received: "));
                    case 111:
                        if ("layout/drawer_nav_footer_active_account_profile_image_0".equals(tag)) {
                            return new C5921h3(fVar, viewArr);
                        }
                        throw new IllegalArgumentException(G4.A.b(tag, "The tag for drawer_nav_footer_active_account_profile_image is invalid. Received: "));
                    case 112:
                        if ("layout/drawer_nav_footer_sign_in_0".equals(tag)) {
                            return new C5938i3(fVar, viewArr);
                        }
                        throw new IllegalArgumentException(G4.A.b(tag, "The tag for drawer_nav_footer_sign_in is invalid. Received: "));
                }
            }
            if ("layout/epoxy_layout_collection_page_footer_0".equals(tag)) {
                return new I3(fVar, viewArr);
            }
            throw new IllegalArgumentException(G4.A.b(tag, "The tag for epoxy_layout_collection_page_footer is invalid. Received: "));
        }
        return null;
    }
}
