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
import androidx.compose.p555ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.AbstractC8876e;
import androidx.databinding.C8889p;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentContainerView;
import androidx.media3.p556ui.SubtitleView;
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
import com.apple.android.music.data.emoji.p584db.entities.EmojiClass;
import com.apple.android.music.library.FastScroller;
import com.apple.android.music.mediaapi.models.Recommendation;
import com.apple.android.music.mediaapi.models.internals.ContentRating;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.model.FcKind;
import com.apple.android.music.playback.C13449BR;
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
import p000A.C0001b;
import p000A.C0002c;
import p134G4.C1505A;
import p829q8.AbstractC21872A2;
import p829q8.AbstractC21932Db;
import p829q8.AbstractC21992H3;
import p829q8.AbstractC22070Ld;
import p829q8.AbstractC22171Rd;
import p829q8.AbstractC22192T0;
import p829q8.AbstractC22226V0;
import p829q8.AbstractC22235V9;
import p829q8.AbstractC22241Vf;
import p829q8.AbstractC22260X0;
import p829q8.AbstractC22275Xf;
import p829q8.AbstractC22373d8;
import p829q8.AbstractC22402f1;
import p829q8.AbstractC22405f4;
import p829q8.AbstractC22438h1;
import p829q8.AbstractC22441h4;
import p829q8.AbstractC22445h8;
import p829q8.AbstractC22469ie;
import p829q8.AbstractC22477j4;
import p829q8.AbstractC22479j6;
import p829q8.AbstractC22489jg;
import p829q8.AbstractC22517l8;
import p829q8.AbstractC22521lc;
import p829q8.AbstractC22544n1;
import p829q8.AbstractC22551n8;
import p829q8.AbstractC22618r7;
import p829q8.AbstractC22646t1;
import p829q8.AbstractC22647t2;
import p829q8.AbstractC22670u8;
import p829q8.AbstractC22714x1;
import p829q8.AbstractC22744ye;
import p829q8.AbstractC22748z1;
import p829q8.C21869A;
import p829q8.C21871A1;
import p829q8.C21873A3;
import p829q8.C21874A4;
import p829q8.C21875A5;
import p829q8.C21876A6;
import p829q8.C21877A7;
import p829q8.C21881Ab;
import p829q8.C21882Ac;
import p829q8.C21883Ad;
import p829q8.C21885Af;
import p829q8.C21887B0;
import p829q8.C21888B1;
import p829q8.C21889B2;
import p829q8.C21894B7;
import p829q8.C21895B8;
import p829q8.C21896B9;
import p829q8.C21897Ba;
import p829q8.C21901Be;
import p829q8.C21902Bf;
import p829q8.C21903C;
import p829q8.C21904C0;
import p829q8.C21907C3;
import p829q8.C21908C4;
import p829q8.C21909C5;
import p829q8.C21910C6;
import p829q8.C21912C8;
import p829q8.C21915Cb;
import p829q8.C21916Cc;
import p829q8.C21917Cd;
import p829q8.C21920D;
import p829q8.C21922D1;
import p829q8.C21923D2;
import p829q8.C21928D7;
import p829q8.C21930D9;
import p829q8.C21931Da;
import p829q8.C21935De;
import p829q8.C21936Df;
import p829q8.C21937E;
import p829q8.C21941E3;
import p829q8.C21942E4;
import p829q8.C21943E5;
import p829q8.C21944E6;
import p829q8.C21945E7;
import p829q8.C21949Eb;
import p829q8.C21950Ec;
import p829q8.C21951Ed;
import p829q8.C21954F;
import p829q8.C21956F1;
import p829q8.C21957F2;
import p829q8.C21960F5;
import p829q8.C21963F8;
import p829q8.C21964F9;
import p829q8.C21965Fa;
import p829q8.C21966Fb;
import p829q8.C21967Fc;
import p829q8.C21969Fe;
import p829q8.C21970Ff;
import p829q8.C21975G3;
import p829q8.C21976G4;
import p829q8.C21977G5;
import p829q8.C21978G6;
import p829q8.C21979G7;
import p829q8.C21982Ga;
import p829q8.C21985Gd;
import p829q8.C21988H;
import p829q8.C21990H1;
import p829q8.C21991H2;
import p829q8.C21997H8;
import p829q8.C21998H9;
import p829q8.C21999Ha;
import p829q8.C22000Hb;
import p829q8.C22001Hc;
import p829q8.C22002Hd;
import p829q8.C22003He;
import p829q8.C22004Hf;
import p829q8.C22005I;
import p829q8.C22009I3;
import p829q8.C22010I4;
import p829q8.C22011I5;
import p829q8.C22012I6;
import p829q8.C22019Id;
import p829q8.C22020Ie;
import p829q8.C22022J;
import p829q8.C22023J0;
import p829q8.C22024J1;
import p829q8.C22025J2;
import p829q8.C22028J5;
import p829q8.C22030J7;
import p829q8.C22032J9;
import p829q8.C22033Ja;
import p829q8.C22034Jb;
import p829q8.C22035Jc;
import p829q8.C22037Je;
import p829q8.C22038Jf;
import p829q8.C22039K;
import p829q8.C22041K1;
import p829q8.C22043K3;
import p829q8.C22044K4;
import p829q8.C22046K6;
import p829q8.C22048K8;
import p829q8.C22050Ka;
import p829q8.C22053Kd;
import p829q8.C22055Kf;
import p829q8.C22057L0;
import p829q8.C22058L1;
import p829q8.C22059L2;
import p829q8.C22060L3;
import p829q8.C22064L7;
import p829q8.C22065L8;
import p829q8.C22066L9;
import p829q8.C22067La;
import p829q8.C22068Lb;
import p829q8.C22069Lc;
import p829q8.C22071Le;
import p829q8.C22072Lf;
import p829q8.C22073M;
import p829q8.C22074M0;
import p829q8.C22078M4;
import p829q8.C22080M6;
import p829q8.C22084Ma;
import p829q8.C22087Md;
import p829q8.C22091N0;
import p829q8.C22092N1;
import p829q8.C22094N3;
import p829q8.C22096N5;
import p829q8.C22098N7;
import p829q8.C22099N8;
import p829q8.C22100N9;
import p829q8.C22102Nb;
import p829q8.C22103Nc;
import p829q8.C22105Ne;
import p829q8.C22106Nf;
import p829q8.C22107O;
import p829q8.C22112O4;
import p829q8.C22113O5;
import p829q8.C22114O6;
import p829q8.C22116O8;
import p829q8.C22117O9;
import p829q8.C22118Oa;
import p829q8.C22121Od;
import p829q8.C22123Of;
import p829q8.C22124P;
import p829q8.C22125P0;
import p829q8.C22126P1;
import p829q8.C22128P3;
import p829q8.C22129P4;
import p829q8.C22130P5;
import p829q8.C22131P6;
import p829q8.C22132P7;
import p829q8.C22136Pb;
import p829q8.C22137Pc;
import p829q8.C22139Pe;
import p829q8.C22141Q;
import p829q8.C22143Q1;
import p829q8.C22147Q5;
import p829q8.C22150Q8;
import p829q8.C22151Q9;
import p829q8.C22152Qa;
import p829q8.C22155Qd;
import p829q8.C22157Qf;
import p829q8.C22161R3;
import p829q8.C22162R4;
import p829q8.C22163R5;
import p829q8.C22164R6;
import p829q8.C22165R7;
import p829q8.C22166R8;
import p829q8.C22169Rb;
import p829q8.C22170Rc;
import p829q8.C22172Re;
import p829q8.C22175S0;
import p829q8.C22176S1;
import p829q8.C22179S4;
import p829q8.C22180S5;
import p829q8.C22184S9;
import p829q8.C22185Sa;
import p829q8.C22187Sc;
import p829q8.C22188Sd;
import p829q8.C22190Sf;
import p829q8.C22191T;
import p829q8.C22195T3;
import p829q8.C22197T5;
import p829q8.C22198T6;
import p829q8.C22199T7;
import p829q8.C22200T8;
import p829q8.C22202Ta;
import p829q8.C22203Tb;
import p829q8.C22204Tc;
import p829q8.C22205Td;
import p829q8.C22206Te;
import p829q8.C22208U;
import p829q8.C22209U0;
import p829q8.C22213U4;
import p829q8.C22214U5;
import p829q8.C22217U8;
import p829q8.C22218U9;
import p829q8.C22221Uc;
import p829q8.C22222Ud;
import p829q8.C22224Uf;
import p829q8.C22227V1;
import p829q8.C22229V3;
import p829q8.C22231V5;
import p829q8.C22232V6;
import p829q8.C22233V7;
import p829q8.C22236Va;
import p829q8.C22237Vb;
import p829q8.C22238Vc;
import p829q8.C22239Vd;
import p829q8.C22240Ve;
import p829q8.C22242W;
import p829q8.C22243W0;
import p829q8.C22246W3;
import p829q8.C22247W4;
import p829q8.C22248W5;
import p829q8.C22250W7;
import p829q8.C22251W8;
import p829q8.C22252W9;
import p829q8.C22254Wb;
import p829q8.C22256Wd;
import p829q8.C22258Wf;
import p829q8.C22261X1;
import p829q8.C22265X5;
import p829q8.C22266X6;
import p829q8.C22269X9;
import p829q8.C22270Xa;
import p829q8.C22272Xc;
import p829q8.C22274Xe;
import p829q8.C22276Y;
import p829q8.C22277Y0;
import p829q8.C22279Y2;
import p829q8.C22280Y3;
import p829q8.C22281Y4;
import p829q8.C22282Y5;
import p829q8.C22283Y6;
import p829q8.C22284Y7;
import p829q8.C22285Y8;
import p829q8.C22286Y9;
import p829q8.C22288Yb;
import p829q8.C22289Yc;
import p829q8.C22290Yd;
import p829q8.C22291Ye;
import p829q8.C22292Yf;
import p829q8.C22295Z1;
import p829q8.C22297Z3;
import p829q8.C22299Z5;
import p829q8.C22300Z6;
import p829q8.C22302Z8;
import p829q8.C22303Z9;
import p829q8.C22304Za;
import p829q8.C22307Zd;
import p829q8.C22308Ze;
import p829q8.C22309Zf;
import p829q8.C22311a0;
import p829q8.C22312a1;
import p829q8.C22314a3;
import p829q8.C22315a4;
import p829q8.C22316a5;
import p829q8.C22319a8;
import p829q8.C22322ab;
import p829q8.C22323ac;
import p829q8.C22324ad;
import p829q8.C22325ae;
import p829q8.C22327ag;
import p829q8.C22328b;
import p829q8.C22331b2;
import p829q8.C22333b4;
import p829q8.C22335b6;
import p829q8.C22336b7;
import p829q8.C22338b9;
import p829q8.C22339ba;
import p829q8.C22340bb;
import p829q8.C22341bc;
import p829q8.C22342bd;
import p829q8.C22343be;
import p829q8.C22344bf;
import p829q8.C22345bg;
import p829q8.C22347c0;
import p829q8.C22348c1;
import p829q8.C22349c2;
import p829q8.C22350c3;
import p829q8.C22352c5;
import p829q8.C22353c6;
import p829q8.C22354c7;
import p829q8.C22355c8;
import p829q8.C22360cd;
import p829q8.C22361ce;
import p829q8.C22364d;
import p829q8.C22368d3;
import p829q8.C22369d4;
import p829q8.C22371d6;
import p829q8.C22374d9;
import p829q8.C22375da;
import p829q8.C22376db;
import p829q8.C22377dc;
import p829q8.C22380df;
import p829q8.C22381dg;
import p829q8.C22383e0;
import p829q8.C22384e1;
import p829q8.C22385e2;
import p829q8.C22387e4;
import p829q8.C22388e5;
import p829q8.C22389e6;
import p829q8.C22390e7;
import p829q8.C22391e8;
import p829q8.C22393ea;
import p829q8.C22395ec;
import p829q8.C22396ed;
import p829q8.C22397ee;
import p829q8.C22400f;
import p829q8.C22403f2;
import p829q8.C22404f3;
import p829q8.C22407f6;
import p829q8.C22408f7;
import p829q8.C22410f9;
import p829q8.C22412fb;
import p829q8.C22415fe;
import p829q8.C22416ff;
import p829q8.C22417fg;
import p829q8.C22419g0;
import p829q8.C22420g1;
import p829q8.C22421g2;
import p829q8.C22423g4;
import p829q8.C22424g5;
import p829q8.C22425g6;
import p829q8.C22427g8;
import p829q8.C22429ga;
import p829q8.C22431gc;
import p829q8.C22432gd;
import p829q8.C22436h;
import p829q8.C22437h0;
import p829q8.C22439h2;
import p829q8.C22440h3;
import p829q8.C22442h5;
import p829q8.C22444h7;
import p829q8.C22446h9;
import p829q8.C22447ha;
import p829q8.C22448hb;
import p829q8.C22450hd;
import p829q8.C22451he;
import p829q8.C22452hf;
import p829q8.C22453hg;
import p829q8.C22456i1;
import p829q8.C22457i2;
import p829q8.C22458i3;
import p829q8.C22459i4;
import p829q8.C22461i6;
import p829q8.C22463i8;
import p829q8.C22466ib;
import p829q8.C22467ic;
import p829q8.C22470if;
import p829q8.C22471ig;
import p829q8.C22472j;
import p829q8.C22473j0;
import p829q8.C22475j2;
import p829q8.C22478j5;
import p829q8.C22480j7;
import p829q8.C22482j9;
import p829q8.C22483ja;
import p829q8.C22484jb;
import p829q8.C22486jd;
import p829q8.C22487je;
import p829q8.C22491k0;
import p829q8.C22492k1;
import p829q8.C22493k2;
import p829q8.C22494k3;
import p829q8.C22495k4;
import p829q8.C22497k6;
import p829q8.C22498k7;
import p829q8.C22499k8;
import p829q8.C22501ka;
import p829q8.C22503kc;
import p829q8.C22504kd;
import p829q8.C22505ke;
import p829q8.C22506kf;
import p829q8.C22507kg;
import p829q8.C22508l;
import p829q8.C22514l5;
import p829q8.C22515l6;
import p829q8.C22518l9;
import p829q8.C22523le;
import p829q8.C22524lf;
import p829q8.C22526m0;
import p829q8.C22527m1;
import p829q8.C22528m2;
import p829q8.C22529m3;
import p829q8.C22530m4;
import p829q8.C22533m7;
import p829q8.C22534m8;
import p829q8.C22536ma;
import p829q8.C22537mb;
import p829q8.C22538mc;
import p829q8.C22539md;
import p829q8.C22542n;
import p829q8.C22545n2;
import p829q8.C22548n5;
import p829q8.C22549n6;
import p829q8.C22550n7;
import p829q8.C22552n9;
import p829q8.C22553na;
import p829q8.C22555nc;
import p829q8.C22557ne;
import p829q8.C22558nf;
import p829q8.C22560o0;
import p829q8.C22561o1;
import p829q8.C22562o2;
import p829q8.C22563o3;
import p829q8.C22564o4;
import p829q8.C22565o5;
import p829q8.C22568o8;
import p829q8.C22571ob;
import p829q8.C22572oc;
import p829q8.C22573od;
import p829q8.C22574oe;
import p829q8.C22576p;
import p829q8.C22579p2;
import p829q8.C22581p4;
import p829q8.C22583p6;
import p829q8.C22584p7;
import p829q8.C22585p8;
import p829q8.C22586p9;
import p829q8.C22587pa;
import p829q8.C22589pc;
import p829q8.C22590pd;
import p829q8.C22592pf;
import p829q8.C22594q0;
import p829q8.C22595q1;
import p829q8.C22597q3;
import p829q8.C22599q5;
import p829q8.C22601q7;
import p829q8.C22602q8;
import p829q8.C22605qb;
import p829q8.C22608qe;
import p829q8.C22610r;
import p829q8.C22613r2;
import p829q8.C22614r3;
import p829q8.C22615r4;
import p829q8.C22616r5;
import p829q8.C22617r6;
import p829q8.C22619r8;
import p829q8.C22620r9;
import p829q8.C22621ra;
import p829q8.C22623rc;
import p829q8.C22624rd;
import p829q8.C22626rf;
import p829q8.C22628s0;
import p829q8.C22629s1;
import p829q8.C22632s4;
import p829q8.C22635s7;
import p829q8.C22639sb;
import p829q8.C22642se;
import p829q8.C22643sf;
import p829q8.C22644t;
import p829q8.C22648t3;
import p829q8.C22650t5;
import p829q8.C22651t6;
import p829q8.C22652t7;
import p829q8.C22653t8;
import p829q8.C22654t9;
import p829q8.C22655ta;
import p829q8.C22657tc;
import p829q8.C22658td;
import p829q8.C22659te;
import p829q8.C22662u0;
import p829q8.C22663u1;
import p829q8.C22664u2;
import p829q8.C22666u4;
import p829q8.C22668u6;
import p829q8.C22673ub;
import p829q8.C22674uc;
import p829q8.C22675ud;
import p829q8.C22677uf;
import p829q8.C22678v;
import p829q8.C22679v0;
import p829q8.C22681v2;
import p829q8.C22682v3;
import p829q8.C22683v4;
import p829q8.C22684v5;
import p829q8.C22686v7;
import p829q8.C22687v8;
import p829q8.C22688v9;
import p829q8.C22689va;
import p829q8.C22691vc;
import p829q8.C22693ve;
import p829q8.C22694vf;
import p829q8.C22695w;
import p829q8.C22697w1;
import p829q8.C22702w6;
import p829q8.C22703w7;
import p829q8.C22704w8;
import p829q8.C22707wb;
import p829q8.C22708wc;
import p829q8.C22709wd;
import p829q8.C22711wf;
import p829q8.C22712x;
import p829q8.C22715x2;
import p829q8.C22716x3;
import p829q8.C22717x4;
import p829q8.C22718x5;
import p829q8.C22719x6;
import p829q8.C22721x8;
import p829q8.C22722x9;
import p829q8.C22723xa;
import p829q8.C22727xe;
import p829q8.C22728xf;
import p829q8.C22729y;
import p829q8.C22730y0;
import p829q8.C22731y1;
import p829q8.C22733y3;
import p829q8.C22734y4;
import p829q8.C22735y5;
import p829q8.C22737y7;
import p829q8.C22741yb;
import p829q8.C22742yc;
import p829q8.C22743yd;
import p829q8.C22746z;
import p829q8.C22747z0;
import p829q8.C22749z2;
import p829q8.C22752z5;
import p829q8.C22753z6;
import p829q8.C22755z8;
import p829q8.C22756z9;
import p829q8.C22757za;
import p829q8.C22761ze;
import p829q8.C22762zf;
import p829q8.InterfaceC22696w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class DataBinderMapperImpl extends AbstractC8876e {

    /* JADX INFO: renamed from: a */
    public static final SparseIntArray f38557a;

    /* JADX INFO: renamed from: com.apple.android.music.DataBinderMapperImpl$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class C10554a {

        /* JADX INFO: renamed from: a */
        public static final SparseArray<String> f38558a;

        static {
            SparseArray<String> sparseArray = new SparseArray<>(463);
            f38558a = sparseArray;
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
            sparseArray.put(C13449BR.displayTextTitle, "displayTextTitle");
            sparseArray.put(C13449BR.downloaded, PlaybackSource.DOWNLOADED);
            sparseArray.put(C13449BR.drawableResId, "drawableResId");
            sparseArray.put(C13449BR.duration, "duration");
            sparseArray.put(120, "editModeHeaderOnly");
            sparseArray.put(121, "editable");
            sparseArray.put(122, "elapsedTime");
            sparseArray.put(C13449BR.elapsedTimeFormatted, "elapsedTimeFormatted");
            sparseArray.put(124, "ellipsizeEnabled");
            sparseArray.put(125, EmojiClass.TABLE_NAME);
            sparseArray.put(126, "emojiString");
            sparseArray.put(127, "enabled");
            sparseArray.put(128, "encodingData");
            sparseArray.put(129, "endMargin");
            sparseArray.put(130, "endTime");
            sparseArray.put(131, "entityType");
            sparseArray.put(132, "errorButtonMessage");
            sparseArray.put(C13449BR.errorMode, "errorMode");
            sparseArray.put(134, "expandCollapseListener");
            sparseArray.put(135, "expiryString");
            sparseArray.put(C13449BR.explanation, Recommendation.DisplayDecoration.EXPLANATION);
            sparseArray.put(C13449BR.explicit, ContentRating.EXPLICIT_VALUE);
            sparseArray.put(138, "explicitDescription");
            sparseArray.put(C13449BR.extendGradientColor, "extendGradientColor");
            sparseArray.put(140, "extendGradientHeightPercent");
            sparseArray.put(141, "eyebrow");
            sparseArray.put(142, "followRequestCount");
            sparseArray.put(143, SocialProfileRoomViewModel.ATTRIBUTE_FOLLOW_STATE);
            sparseArray.put(144, "following");
            sparseArray.put(C13449BR.footerAction, "footerAction");
            sparseArray.put(C13449BR.footnote, "footnote");
            sparseArray.put(C13449BR.forceLyricsButtonEnabled, "forceLyricsButtonEnabled");
            sparseArray.put(C13449BR.foregroundDrawable, "foregroundDrawable");
            sparseArray.put(C13449BR.frequencyTxt, "frequencyTxt");
            sparseArray.put(C13449BR.friendsSetting, "friendsSetting");
            sparseArray.put(C13449BR.fullName, "fullName");
            sparseArray.put(C13449BR.genre, "genre");
            sparseArray.put(C13449BR.gradientColorOverride, "gradientColorOverride");
            sparseArray.put(C13449BR.hasArtistLink, "hasArtistLink");
            sparseArray.put(C13449BR.hasCollab, "hasCollab");
            sparseArray.put(C13449BR.hasNext, "hasNext");
            sparseArray.put(C13449BR.hasOwnerRequestedToFollow, "hasOwnerRequestedToFollow");
            sparseArray.put(C13449BR.hasPrevious, "hasPrevious");
            sparseArray.put(C13449BR.hasProfile, "hasProfile");
            sparseArray.put(C13449BR.hasVariation, "hasVariation");
            sparseArray.put(C13449BR.height, "height");
            sparseArray.put(C13449BR.heroArtwork, "heroArtwork");
            sparseArray.put(C13449BR.heroBGColor, "heroBGColor");
            sparseArray.put(C13449BR.heroImageUrl, "heroImageUrl");
            sparseArray.put(C13449BR.heroOverlayDesc, "heroOverlayDesc");
            sparseArray.put(C13449BR.heroOverlayTitle, "heroOverlayTitle");
            sparseArray.put(C13449BR.hiddenOnSocialProfile, "hiddenOnSocialProfile");
            sparseArray.put(C13449BR.hideDescription, "hideDescription");
            sparseArray.put(C13449BR.hideDivider, "hideDivider");
            sparseArray.put(C13449BR.hideEllipse, "hideEllipse");
            sparseArray.put(C13449BR.hideEndMargin, "hideEndMargin");
            sparseArray.put(172, "hidePlayButton");
            sparseArray.put(C13449BR.hideSchedule, "hideSchedule");
            sparseArray.put(C13449BR.hideSeparator, "hideSeparator");
            sparseArray.put(C13449BR.hideSeparatorItemAtPosition, "hideSeparatorItemAtPosition");
            sparseArray.put(C13449BR.hideTitle, "hideTitle");
            sparseArray.put(C13449BR.highlightScale, "highlightScale");
            sparseArray.put(C13449BR.highlighted, "highlighted");
            sparseArray.put(C13449BR.hometown, "hometown");
            sparseArray.put(C13449BR.horizontalMargin, "horizontalMargin");
            sparseArray.put(C13449BR.horizontalMarginOverride, "horizontalMarginOverride");
            sparseArray.put(C13449BR.horizontalPadding, "horizontalPadding");
            sparseArray.put(C13449BR.horizontalPaddingOverride, "horizontalPaddingOverride");
            sparseArray.put(C13449BR.icon, "icon");
            sparseArray.put(C13449BR.iconDrawable, "iconDrawable");
            sparseArray.put(C13449BR.imageAspectRatio, "imageAspectRatio");
            sparseArray.put(C13449BR.imageHeight, "imageHeight");
            sparseArray.put(188, "imageSrc");
            sparseArray.put(189, "imageTint");
            sparseArray.put(C13449BR.imageUrl, "imageUrl");
            sparseArray.put(C13449BR.imageUrls, "imageUrls");
            sparseArray.put(192, "imageViewVisible");
            sparseArray.put(C13449BR.imageWidth, "imageWidth");
            sparseArray.put(C13449BR.impressionIds, "impressionIds");
            sparseArray.put(C13449BR.inLibrary, "inLibrary");
            sparseArray.put(C13449BR.includedLayoutMargins, "includedLayoutMargins");
            sparseArray.put(C13449BR.indicatorColor, "indicatorColor");
            sparseArray.put(C13449BR.initials, "initials");
            sparseArray.put(C13449BR.invitee_first_name, "invitee_first_name");
            sparseArray.put(200, "invitee_last_name");
            sparseArray.put(C13449BR.inviter_email_id, "inviter_email_id");
            sparseArray.put(C13449BR.isActionDisabled, "isActionDisabled");
            sparseArray.put(C13449BR.isActionModeActive, "isActionModeActive");
            sparseArray.put(C13449BR.isActivated, "isActivated");
            sparseArray.put(C13449BR.isAddMusicMode, "isAddMusicMode");
            sparseArray.put(C13449BR.isAvailable, "isAvailable");
            sparseArray.put(207, "isBottomMarginBare");
            sparseArray.put(C13449BR.isButtonEnabled, "isButtonEnabled");
            sparseArray.put(C13449BR.isCloudIdUniversal, "isCloudIdUniversal");
            sparseArray.put(C13449BR.isCollaborative, "isCollaborative");
            sparseArray.put(C13449BR.isDarkArtwork, "isDarkArtwork");
            sparseArray.put(C13449BR.isDarkBG, "isDarkBG");
            sparseArray.put(C13449BR.isDarkBackground, "isDarkBackground");
            sparseArray.put(C13449BR.isDescriptionEnabled, "isDescriptionEnabled");
            sparseArray.put(C13449BR.isDescriptionVisible, "isDescriptionVisible");
            sparseArray.put(C13449BR.isDigitalMaster, "isDigitalMaster");
            sparseArray.put(C13449BR.isDividerVisible, "isDividerVisible");
            sparseArray.put(C13449BR.isDownloading, "isDownloading");
            sparseArray.put(219, "isEditMode");
            sparseArray.put(C13449BR.isEnabled, "isEnabled");
            sparseArray.put(C13449BR.isExpanded, "isExpanded");
            sparseArray.put(C13449BR.isExplanationVisible, "isExplanationVisible");
            sparseArray.put(C13449BR.isExplicit, "isExplicit");
            sparseArray.put(224, "isFavorite");
            sparseArray.put(C13449BR.isFirst, "isFirst");
            sparseArray.put(C13449BR.isFloatingSearchBarHidden, "isFloatingSearchBarHidden");
            sparseArray.put(C13449BR.isFollowButtonInactive, "isFollowButtonInactive");
            sparseArray.put(C13449BR.isGreyedOut, "isGreyedOut");
            sparseArray.put(C13449BR.isGroup, "isGroup");
            sparseArray.put(C13449BR.isHidden, "isHidden");
            sparseArray.put(C13449BR.isInUberHeader, "isInUberHeader");
            sparseArray.put(C13449BR.isInitialized, "isInitialized");
            sparseArray.put(C13449BR.isItemSelected, "isItemSelected");
            sparseArray.put(C13449BR.isLast, "isLast");
            sparseArray.put(C13449BR.isLaunchAsLibraryItem, "isLaunchAsLibraryItem");
            sparseArray.put(C13449BR.isLive, "isLive");
            sparseArray.put(C13449BR.isLoading, "isLoading");
            sparseArray.put(C13449BR.isLyricRtl, "isLyricRtl");
            sparseArray.put(C13449BR.isMadeForYou, "isMadeForYou");
            sparseArray.put(240, "isNowPlaying");
            sparseArray.put(C13449BR.isPageHeader, "isPageHeader");
            sparseArray.put(C13449BR.isPiP, "isPiP");
            sparseArray.put(C13449BR.isPlayerVisible, "isPlayerVisible");
            sparseArray.put(C13449BR.isPlaying, "isPlaying");
            sparseArray.put(C13449BR.isPlaylist, "isPlaylist");
            sparseArray.put(C13449BR.isPointerOnTop, "isPointerOnTop");
            sparseArray.put(C13449BR.isPreviewPlaying, "isPreviewPlaying");
            sparseArray.put(C13449BR.isProfileEditMode, "isProfileEditMode");
            sparseArray.put(C13449BR.isPronunciationRtl, "isPronunciationRtl");
            sparseArray.put(C13449BR.isSeeAllInvisible, "isSeeAllInvisible");
            sparseArray.put(C13449BR.isSeeAllVisible, "isSeeAllVisible");
            sparseArray.put(C13449BR.isSelectAllChecked, "isSelectAllChecked");
            sparseArray.put(C13449BR.isSelected, "isSelected");
            sparseArray.put(C13449BR.isShowOffYourPlaylistMode, "isShowOffYourPlaylistMode");
            sparseArray.put(255, "isSocial");
            sparseArray.put(256, "isSocialEnabled");
            sparseArray.put(C13449BR.isSwipingActionSupported, "isSwipingActionSupported");
            sparseArray.put(C13449BR.isTableTopPosture, "isTableTopPosture");
            sparseArray.put(C13449BR.isTabletPortrait, "isTabletPortrait");
            sparseArray.put(C13449BR.isTitleEditable, "isTitleEditable");
            sparseArray.put(C13449BR.isTitleVisible, "isTitleVisible");
            sparseArray.put(C13449BR.isTrackActionVisible, "isTrackActionVisible");
            sparseArray.put(C13449BR.isUberHeader, "isUberHeader");
            sparseArray.put(C13449BR.isUsedInSwipingLists, "isUsedInSwipingLists");
            sparseArray.put(C13449BR.itemChecked, "itemChecked");
            sparseArray.put(C13449BR.label, Constants.ScionAnalytics.PARAM_LABEL);
            sparseArray.put(C13449BR.labelColor, "labelColor");
            sparseArray.put(C13449BR.labelViews, "labelViews");
            sparseArray.put(C13449BR.likeCount, "likeCount");
            sparseArray.put(C13449BR.likeEnabled, "likeEnabled");
            sparseArray.put(C13449BR.likeState, "likeState");
            sparseArray.put(C13449BR.lineSpacing, "lineSpacing");
            sparseArray.put(C13449BR.lineText, "lineText");
            sparseArray.put(C13449BR.lines, "lines");
            sparseArray.put(C13449BR.live, "live");
            sparseArray.put(C13449BR.loaderMessage, "loaderMessage");
            sparseArray.put(C13449BR.loading, "loading");
            sparseArray.put(C13449BR.lyrics, "lyrics");
            sparseArray.put(C13449BR.lyricsButtonOnClickListener, "lyricsButtonOnClickListener");
            sparseArray.put(C13449BR.margin, "margin");
            sparseArray.put(C13449BR.marginTop, "marginTop");
            sparseArray.put(C13449BR.maskCornerRadiusBottom, "maskCornerRadiusBottom");
            sparseArray.put(C13449BR.maskCornerRadiusTop, "maskCornerRadiusTop");
            sparseArray.put(C13449BR.maskResource, "maskResource");
            sparseArray.put(C13449BR.maskShapeAppearanceOverlayResource, "maskShapeAppearanceOverlayResource");
            sparseArray.put(C13449BR.maxLevelText, "maxLevelText");
            sparseArray.put(C13449BR.memoryUsageString, "memoryUsageString");
            sparseArray.put(C13449BR.menuAction, "menuAction");
            sparseArray.put(C13449BR.menuIcon, "menuIcon");
            sparseArray.put(C13449BR.menuItem, "menuItem");
            sparseArray.put(C13449BR.message, "message");
            sparseArray.put(C13449BR.minHeightCollapsingToolbar, "minHeightCollapsingToolbar");
            sparseArray.put(C13449BR.minLevelText, "minLevelText");
            sparseArray.put(C13449BR.moduleFcKind, "moduleFcKind");
            sparseArray.put(C13449BR.month, "month");
            sparseArray.put(C13449BR.monthTextColor, "monthTextColor");
            sparseArray.put(C13449BR.navBarHeight, "navBarHeight");
            sparseArray.put(C13449BR.navTabsHeight, "navTabsHeight");
            sparseArray.put(C13449BR.needsInputCode, "needsInputCode");
            sparseArray.put(C13449BR.negativeOptionDrawable, "negativeOptionDrawable");
            sparseArray.put(C13449BR.networkBadgeUrl, "networkBadgeUrl");
            sparseArray.put(C13449BR.networkBadgeVisible, "networkBadgeVisible");
            sparseArray.put(C13449BR.nonProfileFollowButtonText, "nonProfileFollowButtonText");
            sparseArray.put(C13449BR.normalScale, "normalScale");
            sparseArray.put(C13449BR.notes, BaseProfileEpoxyController.ABOUT_SECTION_IMPRESSION_METRIC_ID);
            sparseArray.put(C13449BR.nrPlayShareParticipants, "nrPlayShareParticipants");
            sparseArray.put(C13449BR.nrPlayShareParticipantsText, "nrPlayShareParticipantsText");
            sparseArray.put(C13449BR.numOfItems, "numOfItems");
            sparseArray.put(C13449BR.numberSongs, "numberSongs");
            sparseArray.put(C13449BR.offline, "offline");
            sparseArray.put(C13449BR.onClickListener, "onClickListener");
            sparseArray.put(C13449BR.onHeaderClickListener, "onHeaderClickListener");
            sparseArray.put(C13449BR.outOfSync, "outOfSync");
            sparseArray.put(C13449BR.outlineResource, "outlineResource");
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
            sparseArray.put(C13449BR.pointerCenterX, "pointerCenterX");
            sparseArray.put(C13449BR.pointerHeight, "pointerHeight");
            sparseArray.put(C13449BR.popular, "popular");
            sparseArray.put(336, "position");
            sparseArray.put(337, "positiveOptionDrawable");
            sparseArray.put(338, "previewProgress");
            sparseArray.put(339, "profileAttributesList");
            sparseArray.put(340, "profileImage");
            sparseArray.put(341, "profileImageUrl");
            sparseArray.put(C13449BR.profileUserName, "profileUserName");
            sparseArray.put(C13449BR.progress, "progress");
            sparseArray.put(C13449BR.progressContentItem, "progressContentItem");
            sparseArray.put(345, "promptMessage");
            sparseArray.put(C13449BR.querySummarizationLink, "querySummarizationLink");
            sparseArray.put(347, "querySummarizationSource");
            sparseArray.put(C13449BR.querySummarizationText, "querySummarizationText");
            sparseArray.put(C13449BR.querySummarizationTitle, "querySummarizationTitle");
            sparseArray.put(C13449BR.queueItem, "queueItem");
            sparseArray.put(C13449BR.radioLikeState, "radioLikeState");
            sparseArray.put(C13449BR.reaction, "reaction");
            sparseArray.put(353, "reactionBackground");
            sparseArray.put(354, "reactionSliceBackground");
            sparseArray.put(355, "reactionStringTop");
            sparseArray.put(356, "reactionsNumber");
            sparseArray.put(C13449BR.recyclerViewPool, "recyclerViewPool");
            sparseArray.put(C13449BR.releaseDate, "releaseDate");
            sparseArray.put(C13449BR.removeThreeDotsIcon, "removeThreeDotsIcon");
            sparseArray.put(C13449BR.repeatActionAllowed, "repeatActionAllowed");
            sparseArray.put(C13449BR.retryClickListener, "retryClickListener");
            sparseArray.put(C13449BR.reverseFollowState, "reverseFollowState");
            sparseArray.put(C13449BR.rootPaddingTop, "rootPaddingTop");
            sparseArray.put(C13449BR.rtlMirror, "rtlMirror");
            sparseArray.put(C13449BR.screenshots, "screenshots");
            sparseArray.put(C13449BR.searchHint, "searchHint");
            sparseArray.put(367, "searchTileViews");
            sparseArray.put(368, "secondaryImageUrl");
            sparseArray.put(C13449BR.secondaryLabelColor, "secondaryLabelColor");
            sparseArray.put(C13449BR.secondarySubTitle, "secondarySubTitle");
            sparseArray.put(C13449BR.secondarySubtitle, "secondarySubtitle");
            sparseArray.put(C13449BR.section, "section");
            sparseArray.put(C13449BR.seekBarChangeListener, "seekBarChangeListener");
            sparseArray.put(C13449BR.seekBarHorizontalPadding, "seekBarHorizontalPadding");
            sparseArray.put(C13449BR.seekable, "seekable");
            sparseArray.put(C13449BR.seeking, "seeking");
            sparseArray.put(C13449BR.shareCount, "shareCount");
            sparseArray.put(C13449BR.sharedPlaylist, "sharedPlaylist");
            sparseArray.put(C13449BR.sharingCharLimit, "sharingCharLimit");
            sparseArray.put(C13449BR.showBottomMargin, "showBottomMargin");
            sparseArray.put(C13449BR.showButton, "showButton");
            sparseArray.put(382, "showButtons");
            sparseArray.put(383, "showCloseButton");
            sparseArray.put(C13449BR.showDescription, "showDescription");
            sparseArray.put(385, "showDivider");
            sparseArray.put(386, "showFollowButton");
            sparseArray.put(387, "showHost");
            sparseArray.put(388, "showLogo");
            sparseArray.put(389, "showMemoryUsagePrefValue");
            sparseArray.put(C13449BR.showMoreOptionsButton, "showMoreOptionsButton");
            sparseArray.put(391, "showProviderName");
            sparseArray.put(C13449BR.showProviderVisibility, "showProviderVisibility");
            sparseArray.put(C13449BR.showShareButtons, "showShareButtons");
            sparseArray.put(394, "showTitle");
            sparseArray.put(C13449BR.showcaseFootnote, "showcaseFootnote");
            sparseArray.put(C13449BR.showcaseFootnoteVisibility, "showcaseFootnoteVisibility");
            sparseArray.put(C13449BR.showcaseTimeCaption, "showcaseTimeCaption");
            sparseArray.put(C13449BR.shuffleActionAllowed, "shuffleActionAllowed");
            sparseArray.put(C13449BR.sideImage, "sideImage");
            sparseArray.put(C13449BR.sidePadding, "sidePadding");
            sparseArray.put(401, "skipPadding");
            sparseArray.put(402, "skipStation");
            sparseArray.put(C13449BR.skipTopPadding, "skipTopPadding");
            sparseArray.put(404, "socialProfileFollowStatus");
            sparseArray.put(405, "socialProfileId");
            sparseArray.put(C13449BR.softKeyboardHeight, "softKeyboardHeight");
            sparseArray.put(407, "songDuration");
            sparseArray.put(C13449BR.sortOrdering, "sortOrdering");
            sparseArray.put(C13449BR.sourceData, "sourceData");
            sparseArray.put(410, "spacerPaddingBottom");
            sparseArray.put(C13449BR.spotlightSubtitle, "spotlightSubtitle");
            sparseArray.put(C13449BR.spotlightTitle, "spotlightTitle");
            sparseArray.put(C13449BR.startMargin, "startMargin");
            sparseArray.put(C13449BR.startTime, "startTime");
            sparseArray.put(C13449BR.stationProviderName, "stationProviderName");
            sparseArray.put(C13449BR.stationSubTitle, "stationSubTitle");
            sparseArray.put(C13449BR.stationTitle, "stationTitle");
            sparseArray.put(C13449BR.statusBarHeight, "statusBarHeight");
            sparseArray.put(C13449BR.statusMessage, "statusMessage");
            sparseArray.put(C13449BR.structureController, "structureController");
            sparseArray.put(C13449BR.subImageUrl, "subImageUrl");
            sparseArray.put(C13449BR.subText, "subText");
            sparseArray.put(C13449BR.subTitle, "subTitle");
            sparseArray.put(C13449BR.subtitle, "subtitle");
            sparseArray.put(C13449BR.subtitle2, "subtitle2");
            sparseArray.put(C13449BR.subtitleResId, "subtitleResId");
            sparseArray.put(C13449BR.subtitleVisibility, "subtitleVisibility");
            sparseArray.put(C13449BR.symbolImageRes, "symbolImageRes");
            sparseArray.put(C13449BR.tagline, "tagline");
            sparseArray.put(C13449BR.text, MimeTypes.BASE_TYPE_TEXT);
            sparseArray.put(C13449BR.textColor, "textColor");
            sparseArray.put(C13449BR.textColorOverride, "textColorOverride");
            sparseArray.put(C13449BR.thumbnailBGColor, "thumbnailBGColor");
            sparseArray.put(C13449BR.thumbnailImageUrl, "thumbnailImageUrl");
            sparseArray.put(C13449BR.tileBG, "tileBG");
            sparseArray.put(C13449BR.tileDescription, "tileDescription");
            sparseArray.put(C13449BR.tileTitle, "tileTitle");
            sparseArray.put(C13449BR.tileUrl, "tileUrl");
            sparseArray.put(C13449BR.tilesPerRow, "tilesPerRow");
            sparseArray.put(C13449BR.timeCaption, "timeCaption");
            sparseArray.put(C13449BR.title, "title");
            sparseArray.put(C13449BR.titleExistsInImage, "titleExistsInImage");
            sparseArray.put(C13449BR.titleResId, "titleResId");
            sparseArray.put(C13449BR.topBody, "topBody");
            sparseArray.put(C13449BR.topImage, "topImage");
            sparseArray.put(C13449BR.topPadding, "topPadding");
            sparseArray.put(C13449BR.topTitle, "topTitle");
            sparseArray.put(C13449BR.totalTime, "totalTime");
            sparseArray.put(C13449BR.totalTimeFormatted, "totalTimeFormatted");
            sparseArray.put(C13449BR.trackProfileOwner, "trackProfileOwner");
            sparseArray.put(C13449BR.tracklistGradientVisible, "tracklistGradientVisible");
            sparseArray.put(C13449BR.translation, "translation");
            sparseArray.put(C13449BR.transportButtonColorStates, "transportButtonColorStates");
            sparseArray.put(C13449BR.upcomingTime, "upcomingTime");
            sparseArray.put(C13449BR.upsellTitle, "upsellTitle");
            sparseArray.put(C13449BR.useBigFont, "useBigFont");
            sparseArray.put(C13449BR.useKnockout, "useKnockout");
            sparseArray.put(C13449BR.useWidePointer, "useWidePointer");
            sparseArray.put(C13449BR.userName, "userName");
            sparseArray.put(C13449BR.videoAssetUrl, "videoAssetUrl");
            sparseArray.put(C13449BR.warningMessage, "warningMessage");
            sparseArray.put(C13449BR.widthPercent, "widthPercent");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.DataBinderMapperImpl$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class C10555b {

        /* JADX INFO: renamed from: a */
        public static final HashMap<String, Integer> f38559a;

        static {
            HashMap<String, Integer> map = new HashMap<>(524);
            f38559a = map;
            Integer numValueOf = Integer.valueOf(R.layout.about_paragraph_horizontal);
            HashMap<String, Integer> map2 = f38559a;
            C0002c.m11e(map2, "layout/about_paragraph_horizontal_0", numValueOf, R.layout.about_paragraph_vertical, "layout/about_paragraph_vertical_0");
            C0001b.m6f(R.layout.action_banner, map2, "layout/action_banner_0", R.layout.action_sheet, "layout/action_sheet_0");
            C0001b.m6f(R.layout.action_sheet_header, map2, "layout/action_sheet_header_0", R.layout.actionsheet_dialog_recyclerview_fragment, "layout/actionsheet_dialog_recyclerview_fragment_0");
            C0001b.m6f(R.layout.activity_account, map2, "layout/activity_account_0", R.layout.activity_account_notifications, "layout/activity_account_notifications_0");
            C0001b.m6f(R.layout.activity_account_settings_subscription, map2, "layout/activity_account_settings_subscription_0", R.layout.activity_add_family_member, "layout/activity_add_family_member_0");
            C0001b.m6f(R.layout.activity_child_account_birthday, map2, "layout/activity_child_account_birthday_0", R.layout.activity_child_account_email, "layout/activity_child_account_email_0");
            C0001b.m6f(R.layout.activity_child_account_name, map2, "layout/activity_child_account_name_0", R.layout.activity_child_account_password, "layout/activity_child_account_password_0");
            C0001b.m6f(R.layout.activity_child_account_questions, map2, "layout/activity_child_account_questions_0", R.layout.activity_child_account_start, "layout/activity_child_account_start_0");
            C0001b.m6f(R.layout.activity_child_ask_buy, map2, "layout/activity_child_ask_buy_0", R.layout.activity_child_terms_conditions, "layout/activity_child_terms_conditions_0");
            C0001b.m6f(R.layout.activity_family_invite, map2, "layout/activity_family_invite_0", R.layout.activity_familymembers_info, "layout/activity_familymembers_info_0");
            C0001b.m6f(R.layout.activity_full_screen_video, map2, "layout/activity_full_screen_video_0", R.layout.activity_grid, "layout/activity_grid_0");
            C0001b.m6f(R.layout.activity_icloud_cvv, map2, "layout/activity_icloud_cvv_0", R.layout.activity_icloud_invitation_options, "layout/activity_icloud_invitation_options_0");
            C0001b.m6f(R.layout.activity_icloudmember_enter_password, map2, "layout/activity_icloudmember_enter_password_0", R.layout.activity_import_contacts_layout, "layout-w400dp/activity_import_contacts_layout_0");
            Integer numValueOf2 = Integer.valueOf(R.layout.activity_library);
            map2.put("layout/activity_library_0", numValueOf2);
            map2.put("layout-sw600dp/activity_library_0", numValueOf2);
            Integer numValueOf3 = Integer.valueOf(R.layout.activity_main);
            map2.put("layout/activity_main_0", numValueOf3);
            C0002c.m11e(map2, "layout-w600dp/activity_main_0", numValueOf3, R.layout.activity_main_content_layout, "layout/activity_main_content_layout_0");
            C0001b.m6f(R.layout.activity_multiroom, map2, "layout/activity_multiroom_0", R.layout.activity_notifications_upsell, "layout/activity_notifications_upsell_0");
            C0001b.m6f(R.layout.activity_offboarded_notifications, map2, "layout/activity_offboarded_notifications_0", R.layout.activity_room_new, "layout/activity_room_new_0");
            C0001b.m6f(R.layout.activity_setup_family, map2, "layout/activity_setup_family_0", R.layout.activity_show_library_details, "layout/activity_show_library_details_0");
            C0001b.m6f(R.layout.activity_social_introduction, map2, "layout/activity_social_introduction_0", R.layout.activity_social_share_playlist, "layout-w400dp/activity_social_share_playlist_0");
            C0001b.m6f(R.layout.activity_sonos_layout, map2, "layout/activity_sonos_layout_0", R.layout.added_music_collection_page_header, "layout/added_music_collection_page_header_0");
            C0001b.m6f(R.layout.album_fragment_main_view, map2, "layout/album_fragment_main_view_0", R.layout.album_page_footer, "layout/album_page_footer_0");
            C0001b.m6f(R.layout.album_recordlabel_view, map2, "layout/album_recordlabel_view_0", R.layout.amf_profile_edit_main, "layout/amf_profile_edit_main_0");
            C0001b.m6f(R.layout.apple_offers, map2, "layout/apple_offers_0", R.layout.apple_offers_headless, "layout/apple_offers_headless_0");
            C0001b.m6f(R.layout.artist_main_about_horizontal, map2, "layout/artist_main_about_horizontal_0", R.layout.artwork_view, "layout/artwork_view_0");
            map2.put("layout/base_profile_main_view_0", Integer.valueOf(R.layout.base_profile_main_view));
            Integer numValueOf4 = Integer.valueOf(R.layout.bottom_navigation);
            map2.put("layout-w600dp-land/bottom_navigation_0", numValueOf4);
            map2.put("layout-w600dp-port/bottom_navigation_0", numValueOf4);
            C0002c.m11e(map2, "layout/bottom_navigation_0", numValueOf4, R.layout.bubble_tip_actionable, "layout/bubble_tip_actionable_0");
            C0001b.m6f(R.layout.bubble_tip_empty, map2, "layout/bubble_tip_empty_0", R.layout.bubble_tip_standard, "layout/bubble_tip_standard_0");
            C0001b.m6f(R.layout.button_a, map2, "layout/button_a_0", R.layout.button_a_inverse, "layout/button_a_inverse_0");
            C0001b.m6f(R.layout.button_a_inverse_subtext, map2, "layout/button_a_inverse_subtext_0", R.layout.button_a_multiroom, "layout/button_a_multiroom_0");
            C0001b.m6f(R.layout.button_add_to_queue, map2, "layout/button_add_to_queue_0", R.layout.button_b, "layout/button_b_0");
            C0001b.m6f(R.layout.button_b_knockout, map2, "layout/button_b_knockout_0", R.layout.button_c, "layout/button_c_0");
            C0001b.m6f(R.layout.button_checkbox, map2, "layout/button_checkbox_0", R.layout.button_group_play_shuffle, "layout/button_group_play_shuffle_0");
            C0001b.m6f(R.layout.button_group_play_shuffle_action_buttons, map2, "layout/button_group_play_shuffle_action_buttons_0", R.layout.button_group_play_shuffle_button_uber_header, "layout/button_group_play_shuffle_button_uber_header_0");
            C0001b.m6f(R.layout.button_group_play_shuffle_buttons, map2, "layout/button_group_play_shuffle_buttons_0", R.layout.button_group_play_shuffle_collection, "layout/button_group_play_shuffle_collection_0");
            C0001b.m6f(R.layout.calendar_badge_extra_small, map2, "layout/calendar_badge_extra_small_0", R.layout.calendar_badge_large, "layout/calendar_badge_large_0");
            C0001b.m6f(R.layout.cancel_all, map2, "layout/cancel_all_0", R.layout.cast_controller_dialog, "layout/cast_controller_dialog_0");
            C0001b.m6f(R.layout.closed_captions_header_item, map2, "layout/closed_captions_header_item_0", R.layout.closed_captions_list_item, "layout/closed_captions_list_item_0");
            C0001b.m6f(R.layout.collab_upsell_insert_approve_collaborator, map2, "layout/collab_upsell_insert_approve_collaborator_0", R.layout.collab_upsell_insert_approve_switch, "layout/collab_upsell_insert_approve_switch_0");
            C0001b.m6f(R.layout.collection_activity, map2, "layout/collection_activity_0", R.layout.collection_listitem_work, "layout/collection_listitem_work_0");
            Integer numValueOf5 = Integer.valueOf(R.layout.collection_notes_dialog);
            map2.put("layout-w600dp/collection_notes_dialog_0", numValueOf5);
            map2.put("layout/collection_notes_dialog_0", numValueOf5);
            C0002c.m11e(map2, "layout/collection_search_layout_0", Integer.valueOf(R.layout.collection_search_layout), R.layout.colors_circles_container, "layout/colors_circles_container_0");
            C0001b.m6f(R.layout.completion_banner, map2, "layout/completion_banner_0", R.layout.concert_layout_item, "layout/concert_layout_item_0");
            C0001b.m6f(R.layout.concerts_tooltip_layout, map2, "layout/concerts_tooltip_layout_0", R.layout.connect_content_type_a, "layout/connect_content_type_a_0");
            C0001b.m6f(R.layout.connect_content_type_b, map2, "layout/connect_content_type_b_0", R.layout.connect_content_type_c_e, "layout/connect_content_type_c_e_0");
            C0001b.m6f(R.layout.connect_content_type_f, map2, "layout/connect_content_type_f_0", R.layout.connect_content_type_g, "layout/connect_content_type_g_0");
            C0001b.m6f(R.layout.connect_content_type_h, map2, "layout/connect_content_type_h_0", R.layout.connect_detail_page_footer, "layout/connect_detail_page_footer_0");
            C0001b.m6f(R.layout.connect_detail_page_layout, map2, "layout/connect_detail_page_layout_0", R.layout.connect_footer_a, "layout/connect_footer_a_0");
            C0001b.m6f(R.layout.connect_header, map2, "layout/connect_header_0", R.layout.connect_list_a, "layout/connect_list_a_0");
            C0001b.m6f(R.layout.connect_post, map2, "layout/connect_post_0", R.layout.connect_post_detail_view, "layout/connect_post_detail_view_0");
            C0001b.m6f(R.layout.constraint_player_media_controls, map2, "layout/constraint_player_media_controls_0", R.layout.container_bottom_searching_more_animation, "layout/container_bottom_searching_more_animation_0");
            C0001b.m6f(R.layout.container_no_search_results, map2, "layout/container_no_search_results_0", R.layout.content_based_linked_header, "layout/content_based_linked_header_0");
            C0001b.m6f(R.layout.content_layout_library_section, map2, "layout/content_layout_library_section_0", R.layout.content_layout_search2_results, "layout/content_layout_search2_results_0");
            C0001b.m6f(R.layout.cover_expression_holder, map2, "layout/cover_expression_holder_0", R.layout.credits_lyrics_button, "layout/credits_lyrics_button_0");
            C0001b.m6f(R.layout.credits_section, map2, "layout/credits_section_0", R.layout.credits_section_item, "layout/credits_section_item_0");
            C0001b.m6f(R.layout.dialog_quality_disclosure, map2, "layout/dialog_quality_disclosure_0", R.layout.divider_line, "layout/divider_line_0");
            C0001b.m6f(R.layout.download_progress_button, map2, "layout/download_progress_button_0", R.layout.downloaded_content_page, "layout/downloaded_content_page_0");
            C0001b.m6f(R.layout.drawer_nav_footer_active_account_monogram, map2, "layout/drawer_nav_footer_active_account_monogram_0", R.layout.drawer_nav_footer_active_account_profile_image, "layout/drawer_nav_footer_active_account_profile_image_0");
            C0001b.m6f(R.layout.drawer_nav_footer_sign_in, map2, "layout/drawer_nav_footer_sign_in_0", R.layout.drawer_nav_header, "layout/drawer_nav_header_0");
            C0001b.m6f(R.layout.edit_playlist_artwork_viewpager, map2, "layout/edit_playlist_artwork_viewpager_0", R.layout.emoji_key, "layout/emoji_key_0");
            C0001b.m6f(R.layout.emoji_subgroup_title, map2, "layout/emoji_subgroup_title_0", R.layout.emojibar_emoji_item, "layout/emojibar_emoji_item_0");
            C0001b.m6f(R.layout.emojicategories_fragment, map2, "layout/emojicategories_fragment_0", R.layout.emojikeyboard_layout, "layout/emojikeyboard_layout_0");
            C0001b.m6f(R.layout.emojikeyboard_search, map2, "layout/emojikeyboard_search_0", R.layout.empty_large_list_item, "layout/empty_large_list_item_0");
            C0001b.m6f(R.layout.empty_layout, map2, "layout/empty_layout_0", R.layout.empty_upnext_message, "layout/empty_upnext_message_0");
            C0001b.m6f(R.layout.entitled_upcoming_badge, map2, "layout/entitled_upcoming_badge_0", R.layout.episodes_swiping_grid, "layout/episodes_swiping_grid_0");
            map2.put("layout/epoxy_layout_collection_page_footer_0", Integer.valueOf(R.layout.epoxy_layout_collection_page_footer));
            Integer numValueOf6 = Integer.valueOf(R.layout.epoxy_layout_collection_page_header);
            map2.put("layout/epoxy_layout_collection_page_header_0", numValueOf6);
            C0002c.m11e(map2, "layout-w600dp/epoxy_layout_collection_page_header_0", numValueOf6, R.layout.epoxy_layout_collection_page_uber_header, "layout/epoxy_layout_collection_page_uber_header_0");
            C0001b.m6f(R.layout.epoxy_layout_small_list_f_item, map2, "layout/epoxy_layout_small_list_f_item_0", R.layout.epoxy_link_block_multiroom, "layout/epoxy_link_block_multiroom_0");
            C0001b.m6f(R.layout.epoxy_recyclerview_layout, map2, "layout/epoxy_recyclerview_layout_0", R.layout.error_page, "layout/error_page_0");
            C0001b.m6f(R.layout.family_member_details_fragment, map2, "layout/family_member_details_fragment_0", R.layout.favorite_container_empty_message, "layout/favorite_container_empty_message_0");
            C0001b.m6f(R.layout.feature_b, map2, "layout/feature_b_0", R.layout.feature_b_vertical, "layout/feature_b_vertical_0");
            C0001b.m6f(R.layout.feature_j, map2, "layout/feature_j_0", R.layout.feature_list_b, "layout/feature_list_b_0");
            C0001b.m6f(R.layout.fragment_account, map2, "layout/fragment_account_0", R.layout.fragment_amplify_code_loading, "layout/fragment_amplify_code_loading_0");
            C0001b.m6f(R.layout.fragment_amplify_code_loading_with_code_input, map2, "layout/fragment_amplify_code_loading_with_code_input_0", R.layout.fragment_amplify_dialog_error, "layout/fragment_amplify_dialog_error_0");
            C0001b.m6f(R.layout.fragment_amplify_redeem_code, map2, "layout/fragment_amplify_redeem_code_0", R.layout.fragment_base_media_api_room, "layout/fragment_base_media_api_room_0");
            C0001b.m6f(R.layout.fragment_base_show_library_details, map2, "layout/fragment_base_show_library_details_0", R.layout.fragment_dialog_host, "layout/fragment_dialog_host_0");
            C0001b.m6f(R.layout.fragment_downloading, map2, "layout/fragment_downloading_0", R.layout.fragment_edit_playlist, "layout/fragment_edit_playlist_0");
            map2.put("layout/fragment_edit_profile_settings_0", Integer.valueOf(R.layout.fragment_edit_profile_settings));
            Integer numValueOf7 = Integer.valueOf(R.layout.fragment_global_search);
            map2.put("layout/fragment_global_search_0", numValueOf7);
            C0002c.m11e(map2, "layout-sw600dp/fragment_global_search_0", numValueOf7, R.layout.fragment_grouping, "layout/fragment_grouping_0");
            C0001b.m6f(R.layout.fragment_landing_search, map2, "layout/fragment_landing_search_0", R.layout.fragment_library_edit, "layout/fragment_library_edit_0");
            C0001b.m6f(R.layout.fragment_library_recycler, map2, "layout/fragment_library_recycler_0", R.layout.fragment_library_tabbed, "layout/fragment_library_tabbed_0");
            C0001b.m6f(R.layout.fragment_library_upsell, map2, "layout/fragment_library_upsell_0", R.layout.fragment_listen_now, "layout/fragment_listen_now_0");
            C0001b.m6f(R.layout.fragment_manage_collaborators, map2, "layout/fragment_manage_collaborators_0", R.layout.fragment_manage_download_content, "layout/fragment_manage_download_content_0");
            Integer numValueOf8 = Integer.valueOf(R.layout.fragment_music_content);
            map2.put("layout/fragment_music_content_0", numValueOf8);
            map2.put("layout-w600dp/fragment_music_content_0", numValueOf8);
            C0002c.m11e(map2, "layout/fragment_nav_host_container_0", Integer.valueOf(R.layout.fragment_nav_host_container), R.layout.fragment_notifications_settings, "layout/fragment_notifications_settings_0");
            C0001b.m6f(R.layout.fragment_player_lyrics_sheet, map2, "layout/fragment_player_lyrics_sheet_0", R.layout.fragment_player_main, "layout/fragment_player_main_0");
            C0001b.m6f(R.layout.fragment_player_queue_sheet, map2, "layout/fragment_player_queue_sheet_0", R.layout.fragment_popup_dynamic_content_layout, "layout/fragment_popup_dynamic_content_layout_0");
            C0001b.m6f(R.layout.fragment_qrcode, map2, "layout/fragment_qrcode_0", R.layout.fragment_radio, "layout/fragment_radio_0");
            map2.put("layout/fragment_reactions_viewpager_0", Integer.valueOf(R.layout.fragment_reactions_viewpager));
            Integer numValueOf9 = Integer.valueOf(R.layout.fragment_search);
            map2.put("layout/fragment_search_0", numValueOf9);
            C0002c.m11e(map2, "layout-sw600dp/fragment_search_0", numValueOf9, R.layout.fragment_search2_view_pager, "layout/fragment_search2_view_pager_0");
            Integer numValueOf10 = Integer.valueOf(R.layout.fragment_search_library);
            map2.put("layout-sw600dp/fragment_search_library_0", numValueOf10);
            map2.put("layout/fragment_search_library_0", numValueOf10);
            C0002c.m11e(map2, "layout/fragment_select_playlist_0", Integer.valueOf(R.layout.fragment_select_playlist), R.layout.fragment_share_action_sheet, "layout/fragment_share_action_sheet_0");
            C0001b.m6f(R.layout.fragment_share_lyrics_action_sheet, map2, "layout/fragment_share_lyrics_action_sheet_0", R.layout.fragment_shareoption_sheet, "layout/fragment_shareoption_sheet_0");
            C0001b.m6f(R.layout.fragment_signin, map2, "layout/fragment_signin_0", R.layout.fragment_social_onboarding, "layout/fragment_social_onboarding_0");
            C0001b.m6f(R.layout.fragment_static_lyrics, map2, "layout/fragment_static_lyrics_0", R.layout.fragment_suggested_picker, "layout/fragment_suggested_picker_0");
            C0001b.m6f(R.layout.fragment_user_follow, map2, "layout/fragment_user_follow_0", R.layout.fragment_user_follow_recommendation, "layout/fragment_user_follow_recommendation_0");
            C0001b.m6f(R.layout.gift_card_redeem_dialog_fragment, map2, "layout/gift_card_redeem_dialog_fragment_0", R.layout.glide_upsell, "layout/glide_upsell_0");
            C0001b.m6f(R.layout.grid_a_c, map2, "layout/grid_a_c_0", R.layout.grid_b, "layout/grid_b_0");
            C0001b.m6f(R.layout.grid_b_square, map2, "layout/grid_b_square_0", R.layout.grid_d, "layout/grid_d_0");
            C0001b.m6f(R.layout.grid_d2, map2, "layout/grid_d2_0", R.layout.grouping_view_fragment, "layout/grouping_view_fragment_0");
            C0001b.m6f(R.layout.header_a_large_list_a, map2, "layout/header_a_large_list_a_0", R.layout.header_a_large_list_d_room, "layout/header_a_large_list_d_room_0");
            C0001b.m6f(R.layout.header_a_multiroom_default_tablet, map2, "layout/header_a_multiroom_default_tablet_0", R.layout.header_a_multiroom_exclusive_tablet, "layout/header_a_multiroom_exclusive_tablet_0");
            C0001b.m6f(R.layout.header_a_multiroom_grid_tablet, map2, "layout/header_a_multiroom_grid_tablet_0", R.layout.header_a_multiroom_spotlight_tablet, "layout/header_a_multiroom_spotlight_tablet_0");
            C0001b.m6f(R.layout.header_a_stacked_grid_a, map2, "layout/header_a_stacked_grid_a_0", R.layout.header_a_swiping_grid_a, "layout/header_a_swiping_grid_a_0");
            C0001b.m6f(R.layout.header_a_swiping_grid_b, map2, "layout/header_a_swiping_grid_b_0", R.layout.header_a_swiping_grid_b_square, "layout/header_a_swiping_grid_b_square_0");
            C0001b.m6f(R.layout.header_a_swiping_grid_c_video, map2, "layout/header_a_swiping_grid_c_video_0", R.layout.header_a_swiping_grid_radio_recent, "layout/header_a_swiping_grid_radio_recent_0");
            C0001b.m6f(R.layout.header_b2_swiping_grid_c, map2, "layout/header_b2_swiping_grid_c_0", R.layout.header_b_artwork, "layout/header_b_artwork_0");
            C0001b.m6f(R.layout.header_b_common, map2, "layout/header_b_common_0", R.layout.header_page_b_artwork, "layout/header_page_b_artwork_0");
            C0001b.m6f(R.layout.header_page_b_common, map2, "layout/header_page_b_common_0", R.layout.header_page_c_a, "layout/header_page_c_a_0");
            map2.put("layout/header_page_d_0", Integer.valueOf(R.layout.header_page_d));
            Integer numValueOf11 = Integer.valueOf(R.layout.header_page_e);
            map2.put("layout/header_page_e_0", numValueOf11);
            map2.put("layout-w600dp/header_page_e_0", numValueOf11);
            Integer numValueOf12 = Integer.valueOf(R.layout.header_page_f);
            map2.put("layout/header_page_f_0", numValueOf12);
            C0002c.m11e(map2, "layout-w600dp/header_page_f_0", numValueOf12, R.layout.header_page_h_param_basic_types, "layout/header_page_h_param_basic_types_0");
            C0001b.m6f(R.layout.header_page_uber, map2, "layout/header_page_uber_0", R.layout.header_queue_autoplay, "layout/header_queue_autoplay_0");
            C0001b.m6f(R.layout.header_queue_history, map2, "layout/header_queue_history_0", R.layout.header_queue_section, "layout/header_queue_section_0");
            C0001b.m6f(R.layout.header_queue_up_next, map2, "layout/header_queue_up_next_0", R.layout.header_section_a, "layout/header_section_a_0");
            C0001b.m6f(R.layout.header_section_a_library, map2, "layout/header_section_a_library_0", R.layout.header_section_a_listen_now, "layout/header_section_a_listen_now_0");
            C0001b.m6f(R.layout.header_section_a_recently_searched, map2, "layout/header_section_a_recently_searched_0", R.layout.header_section_a_shows, "layout/header_section_a_shows_0");
            C0001b.m6f(R.layout.header_section_b, map2, "layout/header_section_b_0", R.layout.header_section_b2, "layout/header_section_b2_0");
            C0001b.m6f(R.layout.header_section_e, map2, "layout/header_section_e_0", R.layout.header_section_e2, "layout/header_section_e2_0");
            C0001b.m6f(R.layout.header_section_e3, map2, "layout/header_section_e3_0", R.layout.header_section_multiroom, "layout/header_section_multiroom_0");
            C0001b.m6f(R.layout.header_social_onboarding, map2, "layout/header_social_onboarding_0", R.layout.header_swiping_button_b, "layout/header_swiping_button_b_0");
            C0001b.m6f(R.layout.header_swiping_grid_multiroom, map2, "layout/header_swiping_grid_multiroom_0", R.layout.inapp_banner, "layout/inapp_banner_0");
            C0001b.m6f(R.layout.insert_light_identity_layout, map2, "layout/insert_light_identity_layout_0", R.layout.instagram_background, "layout/instagram_background_0");
            C0001b.m6f(R.layout.instagram_lyrics_sticker, map2, "layout/instagram_lyrics_sticker_0", R.layout.instagram_sticker, "layout/instagram_sticker_0");
            C0001b.m6f(R.layout.item_find_contacts, map2, "layout/item_find_contacts_0", R.layout.item_player_action_sheet, "layout/item_player_action_sheet_0");
            C0001b.m6f(R.layout.item_preference_title_description, map2, "layout/item_preference_title_description_0", R.layout.item_preference_user_profile, "layout/item_preference_user_profile_0");
            C0001b.m6f(R.layout.item_share_playlist, map2, "layout/item_share_playlist_0", R.layout.item_sharing_option, "layout/item_sharing_option_0");
            C0001b.m6f(R.layout.item_sort_submenu, map2, "layout/item_sort_submenu_0", R.layout.large_link_list, "layout/large_link_list_0");
            C0001b.m6f(R.layout.large_list_a, map2, "layout/large_list_a_0", R.layout.large_list_a_item, "layout/large_list_a_item_0");
            C0001b.m6f(R.layout.large_list_a_item_library, map2, "layout/large_list_a_item_library_0", R.layout.large_list_b_item, "layout/large_list_b_item_0");
            C0001b.m6f(R.layout.large_list_c2_item, map2, "layout/large_list_c2_item_0", R.layout.large_list_c_item, "layout/large_list_c_item_0");
            C0001b.m6f(R.layout.large_list_d2_station, map2, "layout/large_list_d2_station_0", R.layout.large_list_d2_station_param_basic_types, "layout/large_list_d2_station_param_basic_types_0");
            C0001b.m6f(R.layout.large_list_d3, map2, "layout/large_list_d3_0", R.layout.large_list_d_artist_multiroom, "layout/large_list_d_artist_multiroom_0");
            C0001b.m6f(R.layout.large_list_d_multiroom, map2, "layout/large_list_d_multiroom_0", R.layout.large_list_d_room, "layout/large_list_d_room_0");
            C0001b.m6f(R.layout.large_list_e_item, map2, "layout/large_list_e_item_0", R.layout.large_list_item, "layout/large_list_item_0");
            C0001b.m6f(R.layout.layout_create_new_playlist_button, map2, "layout/layout_create_new_playlist_button_0", R.layout.layout_currently_playing_header, "layout/layout_currently_playing_header_0");
            C0001b.m6f(R.layout.layout_player_button, map2, "layout/layout_player_button_0", R.layout.layout_player_buttons, "layout/layout_player_buttons_0");
            C0001b.m6f(R.layout.layout_upsell, map2, "layout/layout_upsell_0", R.layout.library_artist_details_with_no_content, "layout/library_artist_details_with_no_content_0");
            C0001b.m6f(R.layout.library_button_b, map2, "layout/library_button_b_0", R.layout.library_detail_page, "layout/library_detail_page_0");
            Integer numValueOf13 = Integer.valueOf(R.layout.library_details_header);
            map2.put("layout/library_details_header_0", numValueOf13);
            map2.put("layout-sw600dp/library_details_header_0", numValueOf13);
            C0002c.m11e(map2, "layout/library_details_page_fragment_0", Integer.valueOf(R.layout.library_details_page_fragment), R.layout.library_details_search_bar, "layout/library_details_search_bar_0");
            Integer numValueOf14 = Integer.valueOf(R.layout.library_main);
            map2.put("layout/library_main_0", numValueOf14);
            map2.put("layout-w600dp/library_main_0", numValueOf14);
            C0002c.m11e(map2, "layout/library_search_layout_0", Integer.valueOf(R.layout.library_search_layout), R.layout.library_update_banner, "layout/library_update_banner_0");
            C0001b.m6f(R.layout.library_update_banner_basic_param_types, map2, "layout/library_update_banner_basic_param_types_0", R.layout.link_block_multiroom, "layout/link_block_multiroom_0");
            C0001b.m6f(R.layout.link_item_param_basic_types, map2, "layout/link_item_param_basic_types_0", R.layout.list_item_actionsheet, "layout/list_item_actionsheet_0");
            C0001b.m6f(R.layout.list_item_actionsheet_title, map2, "layout/list_item_actionsheet_title_0", R.layout.list_item_collab_invitee, "layout/list_item_collab_invitee_0");
            C0001b.m6f(R.layout.list_item_collaborator, map2, "layout/list_item_collaborator_0", R.layout.list_item_collaborator_reaction, "layout/list_item_collaborator_reaction_0");
            C0001b.m6f(R.layout.list_item_reactions_summary, map2, "layout/list_item_reactions_summary_0", R.layout.listen_now_page_header_c2_profile, "layout/listen_now_page_header_c2_profile_0");
            C0001b.m6f(R.layout.listitem_manage_sub, map2, "layout/listitem_manage_sub_0", R.layout.live_radio_showcase_header, "layout/live_radio_showcase_header_0");
            C0001b.m6f(R.layout.live_radio_tile, map2, "layout/live_radio_tile_0", R.layout.live_vertical_space, "layout/live_vertical_space_0");
            C0001b.m6f(R.layout.lyrics_bg_translation_line_karaoke, map2, "layout/lyrics_bg_translation_line_karaoke_0", R.layout.lyrics_body, "layout/lyrics_body_0");
            C0001b.m6f(R.layout.lyrics_error, map2, "layout/lyrics_error_0", R.layout.lyrics_header, "layout/lyrics_header_0");
            C0001b.m6f(R.layout.lyrics_karaoke_non_breaking_span, map2, "layout/lyrics_karaoke_non_breaking_span_0", R.layout.lyrics_line, "layout/lyrics_line_0");
            C0001b.m6f(R.layout.lyrics_line_instrumental, map2, "layout/lyrics_line_instrumental_0", R.layout.lyrics_line_karaoke, "layout/lyrics_line_karaoke_0");
            C0001b.m6f(R.layout.lyrics_line_static, map2, "layout/lyrics_line_static_0", R.layout.lyrics_line_static_writers_credits, "layout/lyrics_line_static_writers_credits_0");
            C0001b.m6f(R.layout.lyrics_line_writers_credits, map2, "layout/lyrics_line_writers_credits_0", R.layout.lyrics_pronunciation_mixed_rtl_ltr, "layout/lyrics_pronunciation_mixed_rtl_ltr_0");
            C0001b.m6f(R.layout.lyrics_pronunciation_vertical_group, map2, "layout/lyrics_pronunciation_vertical_group_0", R.layout.lyrics_report_concern, "layout/lyrics_report_concern_0");
            C0001b.m6f(R.layout.lyrics_translation_line_karaoke, map2, "layout/lyrics_translation_line_karaoke_0", R.layout.lyrics_word_karaoke, "layout/lyrics_word_karaoke_0");
            C0001b.m6f(R.layout.lyrics_word_karaoke_bg, map2, "layout/lyrics_word_karaoke_bg_0", R.layout.lyrics_word_pronunciation, "layout/lyrics_word_pronunciation_0");
            C0001b.m6f(R.layout.lyrics_word_pronunciation_bg, map2, "layout/lyrics_word_pronunciation_bg_0", R.layout.manage_collab_header, "layout/manage_collab_header_0");
            C0001b.m6f(R.layout.manage_collab_subheader, map2, "layout/manage_collab_subheader_0", R.layout.medium_list_c3_item, "layout/medium_list_c3_item_0");
            C0001b.m6f(R.layout.medium_list_item, map2, "layout/medium_list_item_0", R.layout.menu_item_lyrics_translations, "layout/menu_item_lyrics_translations_0");
            Integer numValueOf15 = Integer.valueOf(R.layout.mini_player);
            map2.put("layout-w675dp/mini_player_0", numValueOf15);
            map2.put("layout/mini_player_0", numValueOf15);
            map2.put("layout-w735dp/mini_player_0", numValueOf15);
            C0002c.m11e(map2, "layout-w830dp/mini_player_0", numValueOf15, R.layout.mli_page_layout, "layout/mli_page_layout_0");
            C0001b.m6f(R.layout.mli_pw_alert, map2, "layout/mli_pw_alert_0", R.layout.more_emojis_button, "layout/more_emojis_button_0");
            Integer numValueOf16 = Integer.valueOf(R.layout.multiply_radio_showcase);
            map2.put("layout/multiply_radio_showcase_0", numValueOf16);
            map2.put("layout-w600dp/multiply_radio_showcase_0", numValueOf16);
            C0002c.m11e(map2, "layout/multiply_radio_showcase_param_basic_types_0", Integer.valueOf(R.layout.multiply_radio_showcase_param_basic_types), R.layout.music_grid, "layout/music_grid_0");
            C0001b.m6f(R.layout.music_player, map2, "layout/music_player_0", R.layout.music_player, "layout-w600dp/music_player_0");
            C0001b.m6f(R.layout.new_fragment_player_queue_view, map2, "layout/new_fragment_player_queue_view_0", R.layout.new_playlist_add_music, "layout/new_playlist_add_music_0");
            C0001b.m6f(R.layout.new_playlist_header, map2, "layout/new_playlist_header_0", R.layout.new_row_linked_header, "layout/new_row_linked_header_0");
            C0001b.m6f(R.layout.new_row_linked_header_concert, map2, "layout/new_row_linked_header_concert_0", R.layout.new_row_linked_header_non_container, "layout/new_row_linked_header_non_container_0");
            C0001b.m6f(R.layout.nowplaying_emoji_button, map2, "layout/nowplaying_emoji_button_0", R.layout.number_of_song_indicator, "layout/number_of_song_indicator_0");
            C0001b.m6f(R.layout.offer_item, map2, "layout/offer_item_0", R.layout.offers_footer, "layout/offers_footer_0");
            C0001b.m6f(R.layout.offers_header, map2, "layout/offers_header_0", R.layout.offline_banner, "layout/offline_banner_0");
            C0001b.m6f(R.layout.onboard_search_artist_layout, map2, "layout/onboard_search_artist_layout_0", R.layout.onboarding_header_b, "layout/onboarding_header_b_0");
            C0001b.m6f(R.layout.onboarding_list_e, map2, "layout/onboarding_list_e_0", R.layout.option_button_blur, "layout/option_button_blur_0");
            C0001b.m6f(R.layout.paragraph_a2, map2, "layout/paragraph_a2_0", R.layout.paragraph_a2_body, "layout-land/paragraph_a2_body_0");
            C0001b.m6f(R.layout.paragraph_a2_body, map2, "layout/paragraph_a2_body_0", R.layout.paragraph_a2_body_layout, "layout/paragraph_a2_body_layout_0");
            C0001b.m6f(R.layout.paragraph_a2_description, map2, "layout/paragraph_a2_description_0", R.layout.paragraph_a2_description_layout, "layout/paragraph_a2_description_layout_0");
            C0001b.m6f(R.layout.paragraph_a2_horizontal_layout, map2, "layout/paragraph_a2_horizontal_layout_0", R.layout.paragraph_a2_layout, "layout/paragraph_a2_layout_0");
            C0001b.m6f(R.layout.paragraph_a_layout, map2, "layout/paragraph_a_layout_0", R.layout.paragraph_b2_layout, "layout/paragraph_b2_layout_0");
            C0001b.m6f(R.layout.paragraph_b_layout, map2, "layout/paragraph_b_layout_0", R.layout.paragraph_b_layout_multiroom, "layout/paragraph_b_layout_multiroom_0");
            C0001b.m6f(R.layout.paragraph_c_layout, map2, "layout/paragraph_c_layout_0", R.layout.player, "layout/player_0");
            C0001b.m6f(R.layout.player_live_radio_seek_bar, map2, "layout/player_live_radio_seek_bar_0", R.layout.player_progress_seek_bar, "layout/player_progress_seek_bar_0");
            C0001b.m6f(R.layout.playlist_custom_photo_holder, map2, "layout/playlist_custom_photo_holder_0", R.layout.playlist_fragment_main_view, "layout/playlist_fragment_main_view_0");
            C0001b.m6f(R.layout.playlist_page_footer, map2, "layout/playlist_page_footer_0", R.layout.popup_menu_lyrics_translations, "layout/popup_menu_lyrics_translations_0");
            C0001b.m6f(R.layout.power_swoosh_container_a, map2, "layout/power_swoosh_container_a_0", R.layout.power_swoosh_container_b, "layout/power_swoosh_container_b_0");
            C0001b.m6f(R.layout.product_header_audio_badges, map2, "layout-w600dp/product_header_audio_badges_0", R.layout.product_header_audio_badges, "layout/product_header_audio_badges_0");
            C0001b.m6f(R.layout.profile_list_item, map2, "layout/profile_list_item_0", R.layout.profile_list_item_with_margins, "layout/profile_list_item_with_margins_0");
            C0001b.m6f(R.layout.progress_banner, map2, "layout/progress_banner_0", R.layout.query_summarization_search_layout, "layout/query_summarization_search_layout_0");
            C0001b.m6f(R.layout.recently_searched_fragment, map2, "layout/recently_searched_fragment_0", R.layout.recommended_song, "layout/recommended_song_0");
            C0001b.m6f(R.layout.repeat_mode_indicator_message, map2, "layout/repeat_mode_indicator_message_0", R.layout.replay_page_layout, "layout-w720dp/replay_page_layout_0");
            C0001b.m6f(R.layout.replay_page_layout, map2, "layout/replay_page_layout_0", R.layout.room_artist_list_item, "layout/room_artist_list_item_0");
            C0001b.m6f(R.layout.room_large_list_d2_station_param_basic_types, map2, "layout-w600dp/room_large_list_d2_station_param_basic_types_0", R.layout.room_large_list_d2_station_param_basic_types, "layout/room_large_list_d2_station_param_basic_types_0");
            C0001b.m6f(R.layout.room_swiping_chart_list_a2, map2, "layout/room_swiping_chart_list_a2_0", R.layout.room_swiping_chart_list_a2, "layout-w600dp/room_swiping_chart_list_a2_0");
            C0001b.m6f(R.layout.search_custom_no_content_available, map2, "layout/search_custom_no_content_available_0", R.layout.search_landing_row, "layout/search_landing_row_0");
            C0001b.m6f(R.layout.search_landing_tile, map2, "layout/search_landing_tile_0", R.layout.search_layout, "layout/search_layout_0");
            C0001b.m6f(R.layout.search_list_a, map2, "layout/search_list_a_0", R.layout.search_list_a_item, "layout/search_list_a_item_0");
            C0001b.m6f(R.layout.search_list_hint, map2, "layout/search_list_hint_0", R.layout.search_offline_layout, "layout/search_offline_layout_0");
            C0001b.m6f(R.layout.select_playlist_list_item, map2, "layout/select_playlist_list_item_0", R.layout.settings_fragment, "layout/settings_fragment_0");
            C0001b.m6f(R.layout.settings_sub_page, map2, "layout/settings_sub_page_0", R.layout.share_action_sheet_header, "layout/share_action_sheet_header_0");
            C0001b.m6f(R.layout.share_lyrics_line, map2, "layout-v28/share_lyrics_line_0", R.layout.share_lyrics_line_overlay, "layout/share_lyrics_line_overlay_0");
            C0001b.m6f(R.layout.shareplay_session_manager_fragment_layout, map2, "layout/shareplay_session_manager_fragment_layout_0", R.layout.shareplay_session_manager_list_item, "layout/shareplay_session_manager_list_item_0");
            C0001b.m6f(R.layout.show_library_detail_page, map2, "layout/show_library_detail_page_0", R.layout.showcase, "layout/showcase_0");
            C0001b.m6f(R.layout.showcase_hero_list_view, map2, "layout/showcase_hero_list_view_0", R.layout.showcase_param_basic_types, "layout/showcase_param_basic_types_0");
            C0001b.m6f(R.layout.showcase_swiping_grid, map2, "layout/showcase_swiping_grid_0", R.layout.shows_bookmark_bar, "layout/shows_bookmark_bar_0");
            C0001b.m6f(R.layout.shows_header_page_bottom, map2, "layout/shows_header_page_bottom_0", R.layout.shows_item, "layout/shows_item_0");
            C0001b.m6f(R.layout.shows_list, map2, "layout/shows_list_0", R.layout.shows_main_layout, "layout/shows_main_layout_0");
            C0001b.m6f(R.layout.shuffle_all, map2, "layout/shuffle_all_0", R.layout.simple_center_title, "layout/simple_center_title_0");
            C0001b.m6f(R.layout.sleep_timer_dialog_fragment, map2, "layout/sleep_timer_dialog_fragment_0", R.layout.small_list_app_grid, "layout/small_list_app_grid_0");
            C0001b.m6f(R.layout.small_list_app_grid_spacer, map2, "layout/small_list_app_grid_spacer_0", R.layout.small_list_c_item, "layout/small_list_c_item_0");
            C0001b.m6f(R.layout.small_list_d_history_item, map2, "layout/small_list_d_history_item_0", R.layout.small_list_d_item, "layout/small_list_d_item_0");
            C0001b.m6f(R.layout.small_list_d_item, map2, "layout-w600dp/small_list_d_item_0", R.layout.small_list_d_item_collection, "layout/small_list_d_item_collection_0");
            C0001b.m6f(R.layout.small_list_d_item_collection, map2, "layout-w600dp/small_list_d_item_collection_0", R.layout.small_list_d_item_download, "layout/small_list_d_item_download_0");
            C0001b.m6f(R.layout.small_list_d_item_end, map2, "layout-w600dp/small_list_d_item_end_0", R.layout.small_list_d_item_end, "layout-w834dp/small_list_d_item_end_0");
            C0001b.m6f(R.layout.small_list_d_item_extra_padding, map2, "layout/small_list_d_item_extra_padding_0", R.layout.small_list_d_mid, "layout-w834dp/small_list_d_mid_0");
            C0001b.m6f(R.layout.small_list_d_mid, map2, "layout-w600dp/small_list_d_mid_0", R.layout.small_list_d_mid_collection, "layout-w600dp/small_list_d_mid_collection_0");
            C0001b.m6f(R.layout.small_list_d_start, map2, "layout-w600dp/small_list_d_start_0", R.layout.small_list_d_start_collection, "layout-w600dp/small_list_d_start_collection_0");
            C0001b.m6f(R.layout.small_list_d_upnext_item, map2, "layout/small_list_d_upnext_item_0", R.layout.small_list_d_upnext_shareplay_item, "layout/small_list_d_upnext_shareplay_item_0");
            C0001b.m6f(R.layout.small_list_e_item, map2, "layout/small_list_e_item_0", R.layout.small_list_f_item, "layout/small_list_f_item_0");
            C0001b.m6f(R.layout.small_list_footer_item, map2, "layout/small_list_footer_item_0", R.layout.small_list_h_item, "layout/small_list_h_item_0");
            C0001b.m6f(R.layout.small_list_h_item_centered, map2, "layout/small_list_h_item_centered_0", R.layout.small_list_item_no_artwork, "layout/small_list_item_no_artwork_0");
            C0001b.m6f(R.layout.small_switch, map2, "layout/small_switch_0", R.layout.social_badges, "layout/social_badges_0");
            C0001b.m6f(R.layout.social_network_item, map2, "layout/social_network_item_0", R.layout.social_profile_cta, "layout/social_profile_cta_0");
            C0001b.m6f(R.layout.social_swiping_grid_item, map2, "layout/social_swiping_grid_item_0", R.layout.song_credits_fragment, "layout/song_credits_fragment_0");
            C0001b.m6f(R.layout.song_credits_page_header, map2, "layout-sw600dp/song_credits_page_header_0", R.layout.song_credits_page_header, "layout/song_credits_page_header_0");
            C0001b.m6f(R.layout.spacer_upnext_last_item, map2, "layout/spacer_upnext_last_item_0", R.layout.stack_feature_b_vertical, "layout/stack_feature_b_vertical_0");
            C0001b.m6f(R.layout.stacked_grid_b, map2, "layout/stacked_grid_b_0", R.layout.stacked_grid_f, "layout/stacked_grid_f_0");
            C0001b.m6f(R.layout.stacked_grid_f4, map2, "layout/stacked_grid_f4_0", R.layout.stacked_grid_f_video, "layout/stacked_grid_f_video_0");
            C0001b.m6f(R.layout.stacked_reactions, map2, "layout/stacked_reactions_0", R.layout.store_page_layout, "layout/store_page_layout_0");
            C0001b.m6f(R.layout.subheader_with_button, map2, "layout/subheader_with_button_0", R.layout.subscription_upsell_button, "layout/subscription_upsell_button_0");
            C0001b.m6f(R.layout.suggested_songs_bottom_background, map2, "layout/suggested_songs_bottom_background_0", R.layout.suggested_songs_picker_swoosh_header, "layout/suggested_songs_picker_swoosh_header_0");
            C0001b.m6f(R.layout.super_hero_container_a, map2, "layout/super_hero_container_a_0", R.layout.swiping_chart_a2_b, "layout/swiping_chart_a2_b_0");
            C0001b.m6f(R.layout.swiping_chart_expanded, map2, "layout/swiping_chart_expanded_0", R.layout.swiping_chart_item_a2, "layout/swiping_chart_item_a2_0");
            C0001b.m6f(R.layout.swiping_chart_list_a2, map2, "layout/swiping_chart_list_a2_0", R.layout.swiping_download_progress_button, "layout/swiping_download_progress_button_0");
            C0001b.m6f(R.layout.swiping_feature_a_c, map2, "layout/swiping_feature_a_c_0", R.layout.swiping_feature_b, "layout/swiping_feature_b_0");
            C0001b.m6f(R.layout.swiping_feature_b_catalog, map2, "layout/swiping_feature_b_catalog_0", R.layout.swiping_feature_b_j, "layout/swiping_feature_b_j_0");
            C0001b.m6f(R.layout.swiping_feature_d, map2, "layout/swiping_feature_d_0", R.layout.swiping_grid_a_c, "layout/swiping_grid_a_c_0");
            C0001b.m6f(R.layout.swiping_grid_a_catalog_only, map2, "layout/swiping_grid_a_catalog_only_0", R.layout.swiping_grid_a_standard, "layout/swiping_grid_a_standard_0");
            C0001b.m6f(R.layout.swiping_grid_b_multiroom, map2, "layout/swiping_grid_b_multiroom_0", R.layout.swiping_grid_b_standard, "layout/swiping_grid_b_standard_0");
            C0001b.m6f(R.layout.swiping_grid_d, map2, "layout/swiping_grid_d_0", R.layout.swiping_grid_e, "layout/swiping_grid_e_0");
            C0001b.m6f(R.layout.swiping_grid_e7, map2, "layout/swiping_grid_e7_0", R.layout.swiping_grid_expanded, "layout/swiping_grid_expanded_0");
            C0001b.m6f(R.layout.swiping_grid_l_friend, map2, "layout/swiping_grid_l_friend_0", R.layout.swiping_grid_social_profile, "layout/swiping_grid_social_profile_0");
            C0001b.m6f(R.layout.swiping_large_list_d_multiroom, map2, "layout/swiping_large_list_d_multiroom_0", R.layout.swiping_large_list_d_multiroom_spotlight_video, "layout/swiping_large_list_d_multiroom_spotlight_video_0");
            C0001b.m6f(R.layout.swiping_list_feature, map2, "layout/swiping_list_feature_0", R.layout.swiping_multiroom_feature_b, "layout/swiping_multiroom_feature_b_0");
            C0001b.m6f(R.layout.swiping_view_page_header_action_button, map2, "layout/swiping_view_page_header_action_button_0", R.layout.swiping_view_track_action_button, "layout/swiping_view_track_action_button_0");
            C0001b.m6f(R.layout.swiping_view_waiting_ring, map2, "layout/swiping_view_waiting_ring_0", R.layout.swping_large_list_d2_station, "layout/swping_large_list_d2_station_0");
            C0001b.m6f(R.layout.tablet_header_section_b2, map2, "layout/tablet_header_section_b2_0", R.layout.tablet_medium_list_item, "layout/tablet_medium_list_item_0");
            C0001b.m6f(R.layout.text_block_d, map2, "layout/text_block_d_0", R.layout.text_block_d_item, "layout/text_block_d_item_0");
            map2.put("layout/text_block_e_0", Integer.valueOf(R.layout.text_block_e));
            Integer numValueOf17 = Integer.valueOf(R.layout.toolbar_collapsing_actionbar);
            map.put("layout/toolbar_collapsing_actionbar_0", numValueOf17);
            map.put("layout-w600dp/toolbar_collapsing_actionbar_0", numValueOf17);
            C0002c.m11e(map, "layout/toolbar_collapsing_actionbar_with_upsell_0", Integer.valueOf(R.layout.toolbar_collapsing_actionbar_with_upsell), R.layout.unsubscribed_upsell, "layout/unsubscribed_upsell_0");
            C0001b.m6f(R.layout.user_profile_badge, map, "layout/user_profile_badge_0", R.layout.vertical_space, "layout/vertical_space_0");
            C0001b.m6f(R.layout.video_main_layout, map, "layout/video_main_layout_0", R.layout.view_dialog_deauth_social_network, "layout/view_dialog_deauth_social_network_0");
            C0001b.m6f(R.layout.view_divider, map, "layout/view_divider_0", R.layout.view_download_caramella_progress, "layout/view_download_caramella_progress_0");
            C0001b.m6f(R.layout.view_equalizer_band_level_header, map, "layout/view_equalizer_band_level_header_0", R.layout.view_equalizer_band_level_item, "layout/view_equalizer_band_level_item_0");
            C0001b.m6f(R.layout.view_item_download_progress, map, "layout/view_item_download_progress_0", R.layout.view_listen_now_set_up_social_profile_block, "layout/view_listen_now_set_up_social_profile_block_0");
            C0001b.m6f(R.layout.view_loader_include, map, "layout/view_loader_include_0", R.layout.view_motion_container, "layout/view_motion_container_0");
            C0001b.m6f(R.layout.view_page_header_action_button, map, "layout/view_page_header_action_button_0", R.layout.view_search_lyrics_feature, "layout/view_search_lyrics_feature_0");
            C0001b.m6f(R.layout.view_search_lyrics_recently_searched, map, "layout/view_search_lyrics_recently_searched_0", R.layout.view_track_action_button, "layout/view_track_action_button_0");
            C0001b.m6f(R.layout.view_vocal_attenuation, map, "layout/view_vocal_attenuation_0", R.layout.view_waiting_ring, "layout/view_waiting_ring_0");
            C0001b.m6f(R.layout.welcome_contextual_offer, map, "layout/welcome_contextual_offer_0", R.layout.welcome_offer, "layout/welcome_offer_0");
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(494);
        f38557a = sparseIntArray;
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
        sparseIntArray.put(R.layout.emoji_subgroup_title, C13449BR.displayTextTitle);
        sparseIntArray.put(R.layout.emojibar_emoji_item, C13449BR.downloaded);
        sparseIntArray.put(R.layout.emojicategories_fragment, C13449BR.drawableResId);
        sparseIntArray.put(R.layout.emojikeyboard_layout, C13449BR.duration);
        sparseIntArray.put(R.layout.emojikeyboard_search, 120);
        sparseIntArray.put(R.layout.empty_large_list_item, 121);
        sparseIntArray.put(R.layout.empty_layout, 122);
        sparseIntArray.put(R.layout.empty_upnext_message, C13449BR.elapsedTimeFormatted);
        sparseIntArray.put(R.layout.entitled_upcoming_badge, 124);
        sparseIntArray.put(R.layout.episodes_swiping_grid, 125);
        sparseIntArray.put(R.layout.epoxy_layout_collection_page_footer, 126);
        sparseIntArray.put(R.layout.epoxy_layout_collection_page_header, 127);
        sparseIntArray.put(R.layout.epoxy_layout_collection_page_uber_header, 128);
        sparseIntArray.put(R.layout.epoxy_layout_small_list_f_item, 129);
        sparseIntArray.put(R.layout.epoxy_link_block_multiroom, 130);
        sparseIntArray.put(R.layout.epoxy_recyclerview_layout, 131);
        sparseIntArray.put(R.layout.error_page, 132);
        sparseIntArray.put(R.layout.family_member_details_fragment, C13449BR.errorMode);
        sparseIntArray.put(R.layout.favorite_container_empty_message, 134);
        sparseIntArray.put(R.layout.feature_b, 135);
        sparseIntArray.put(R.layout.feature_b_vertical, C13449BR.explanation);
        sparseIntArray.put(R.layout.feature_j, C13449BR.explicit);
        sparseIntArray.put(R.layout.feature_list_b, 138);
        sparseIntArray.put(R.layout.fragment_account, C13449BR.extendGradientColor);
        sparseIntArray.put(R.layout.fragment_amplify_code_loading, 140);
        sparseIntArray.put(R.layout.fragment_amplify_code_loading_with_code_input, 141);
        sparseIntArray.put(R.layout.fragment_amplify_dialog_error, 142);
        sparseIntArray.put(R.layout.fragment_amplify_redeem_code, 143);
        sparseIntArray.put(R.layout.fragment_base_media_api_room, 144);
        sparseIntArray.put(R.layout.fragment_base_show_library_details, C13449BR.footerAction);
        sparseIntArray.put(R.layout.fragment_dialog_host, C13449BR.footnote);
        sparseIntArray.put(R.layout.fragment_downloading, C13449BR.forceLyricsButtonEnabled);
        sparseIntArray.put(R.layout.fragment_edit_playlist, C13449BR.foregroundDrawable);
        sparseIntArray.put(R.layout.fragment_edit_profile_settings, C13449BR.frequencyTxt);
        sparseIntArray.put(R.layout.fragment_global_search, C13449BR.friendsSetting);
        sparseIntArray.put(R.layout.fragment_grouping, C13449BR.fullName);
        sparseIntArray.put(R.layout.fragment_landing_search, C13449BR.genre);
        sparseIntArray.put(R.layout.fragment_library_edit, C13449BR.gradientColorOverride);
        sparseIntArray.put(R.layout.fragment_library_recycler, C13449BR.hasArtistLink);
        sparseIntArray.put(R.layout.fragment_library_tabbed, C13449BR.hasCollab);
        sparseIntArray.put(R.layout.fragment_library_upsell, C13449BR.hasNext);
        sparseIntArray.put(R.layout.fragment_listen_now, C13449BR.hasOwnerRequestedToFollow);
        sparseIntArray.put(R.layout.fragment_manage_collaborators, C13449BR.hasPrevious);
        sparseIntArray.put(R.layout.fragment_manage_download_content, C13449BR.hasProfile);
        sparseIntArray.put(R.layout.fragment_music_content, C13449BR.hasVariation);
        sparseIntArray.put(R.layout.fragment_nav_host_container, C13449BR.height);
        sparseIntArray.put(R.layout.fragment_notifications_settings, C13449BR.heroArtwork);
        sparseIntArray.put(R.layout.fragment_player_lyrics_sheet, C13449BR.heroBGColor);
        sparseIntArray.put(R.layout.fragment_player_main, C13449BR.heroImageUrl);
        sparseIntArray.put(R.layout.fragment_player_queue_sheet, C13449BR.heroOverlayDesc);
        sparseIntArray.put(R.layout.fragment_popup_dynamic_content_layout, C13449BR.heroOverlayTitle);
        sparseIntArray.put(R.layout.fragment_qrcode, C13449BR.hiddenOnSocialProfile);
        sparseIntArray.put(R.layout.fragment_radio, C13449BR.hideDescription);
        sparseIntArray.put(R.layout.fragment_reactions_viewpager, C13449BR.hideDivider);
        sparseIntArray.put(R.layout.fragment_search, C13449BR.hideEllipse);
        sparseIntArray.put(R.layout.fragment_search2_view_pager, C13449BR.hideEndMargin);
        sparseIntArray.put(R.layout.fragment_search_library, 172);
        sparseIntArray.put(R.layout.fragment_select_playlist, C13449BR.hideSchedule);
        sparseIntArray.put(R.layout.fragment_share_action_sheet, C13449BR.hideSeparator);
        sparseIntArray.put(R.layout.fragment_share_lyrics_action_sheet, C13449BR.hideSeparatorItemAtPosition);
        sparseIntArray.put(R.layout.fragment_shareoption_sheet, C13449BR.hideTitle);
        sparseIntArray.put(R.layout.fragment_signin, C13449BR.highlightScale);
        sparseIntArray.put(R.layout.fragment_social_onboarding, C13449BR.highlighted);
        sparseIntArray.put(R.layout.fragment_static_lyrics, C13449BR.hometown);
        sparseIntArray.put(R.layout.fragment_suggested_picker, C13449BR.horizontalMargin);
        sparseIntArray.put(R.layout.fragment_user_follow, C13449BR.horizontalMarginOverride);
        sparseIntArray.put(R.layout.fragment_user_follow_recommendation, C13449BR.horizontalPadding);
        sparseIntArray.put(R.layout.gift_card_redeem_dialog_fragment, C13449BR.horizontalPaddingOverride);
        sparseIntArray.put(R.layout.glide_upsell, C13449BR.icon);
        sparseIntArray.put(R.layout.grid_a_c, C13449BR.iconDrawable);
        sparseIntArray.put(R.layout.grid_b, C13449BR.imageAspectRatio);
        sparseIntArray.put(R.layout.grid_b_square, C13449BR.imageHeight);
        sparseIntArray.put(R.layout.grid_d, 188);
        sparseIntArray.put(R.layout.grid_d2, 189);
        sparseIntArray.put(R.layout.grouping_view_fragment, C13449BR.imageUrl);
        sparseIntArray.put(R.layout.header_a_large_list_a, C13449BR.imageUrls);
        sparseIntArray.put(R.layout.header_a_large_list_d_room, 192);
        sparseIntArray.put(R.layout.header_a_multiroom_default_tablet, C13449BR.imageWidth);
        sparseIntArray.put(R.layout.header_a_multiroom_exclusive_tablet, C13449BR.impressionIds);
        sparseIntArray.put(R.layout.header_a_multiroom_grid_tablet, C13449BR.inLibrary);
        sparseIntArray.put(R.layout.header_a_multiroom_spotlight_tablet, C13449BR.includedLayoutMargins);
        sparseIntArray.put(R.layout.header_a_stacked_grid_a, C13449BR.indicatorColor);
        sparseIntArray.put(R.layout.header_a_swiping_grid_a, C13449BR.initials);
        sparseIntArray.put(R.layout.header_a_swiping_grid_b, C13449BR.invitee_first_name);
        sparseIntArray.put(R.layout.header_a_swiping_grid_b_square, 200);
        sparseIntArray.put(R.layout.header_a_swiping_grid_c_video, C13449BR.inviter_email_id);
        sparseIntArray.put(R.layout.header_a_swiping_grid_radio_recent, C13449BR.isActionDisabled);
        sparseIntArray.put(R.layout.header_b2_swiping_grid_c, C13449BR.isActionModeActive);
        sparseIntArray.put(R.layout.header_b_artwork, C13449BR.isActivated);
        sparseIntArray.put(R.layout.header_b_common, C13449BR.isAddMusicMode);
        sparseIntArray.put(R.layout.header_page_b_artwork, C13449BR.isAvailable);
        sparseIntArray.put(R.layout.header_page_b_common, 207);
        sparseIntArray.put(R.layout.header_page_c_a, C13449BR.isButtonEnabled);
        sparseIntArray.put(R.layout.header_page_d, C13449BR.isCloudIdUniversal);
        sparseIntArray.put(R.layout.header_page_e, C13449BR.isCollaborative);
        sparseIntArray.put(R.layout.header_page_f, C13449BR.isDarkArtwork);
        sparseIntArray.put(R.layout.header_page_h_param_basic_types, C13449BR.isDarkBG);
        sparseIntArray.put(R.layout.header_page_uber, C13449BR.isDarkBackground);
        sparseIntArray.put(R.layout.header_queue_autoplay, C13449BR.isDescriptionEnabled);
        sparseIntArray.put(R.layout.header_queue_history, C13449BR.isDescriptionVisible);
        sparseIntArray.put(R.layout.header_queue_section, C13449BR.isDigitalMaster);
        sparseIntArray.put(R.layout.header_queue_up_next, C13449BR.isDividerVisible);
        sparseIntArray.put(R.layout.header_section_a, C13449BR.isDownloading);
        sparseIntArray.put(R.layout.header_section_a_library, 219);
        sparseIntArray.put(R.layout.header_section_a_listen_now, C13449BR.isEnabled);
        sparseIntArray.put(R.layout.header_section_a_recently_searched, C13449BR.isExpanded);
        sparseIntArray.put(R.layout.header_section_a_shows, C13449BR.isExplanationVisible);
        sparseIntArray.put(R.layout.header_section_b, C13449BR.isExplicit);
        sparseIntArray.put(R.layout.header_section_b2, 224);
        sparseIntArray.put(R.layout.header_section_e, C13449BR.isFirst);
        sparseIntArray.put(R.layout.header_section_e2, C13449BR.isFloatingSearchBarHidden);
        sparseIntArray.put(R.layout.header_section_e3, C13449BR.isFollowButtonInactive);
        sparseIntArray.put(R.layout.header_section_multiroom, C13449BR.isGreyedOut);
        sparseIntArray.put(R.layout.header_social_onboarding, C13449BR.isGroup);
        sparseIntArray.put(R.layout.header_swiping_button_b, C13449BR.isHidden);
        sparseIntArray.put(R.layout.header_swiping_grid_multiroom, C13449BR.isInUberHeader);
        sparseIntArray.put(R.layout.inapp_banner, C13449BR.isInitialized);
        sparseIntArray.put(R.layout.insert_light_identity_layout, C13449BR.isItemSelected);
        sparseIntArray.put(R.layout.instagram_background, C13449BR.isLast);
        sparseIntArray.put(R.layout.instagram_lyrics_sticker, C13449BR.isLaunchAsLibraryItem);
        sparseIntArray.put(R.layout.instagram_sticker, C13449BR.isLive);
        sparseIntArray.put(R.layout.item_find_contacts, C13449BR.isLoading);
        sparseIntArray.put(R.layout.item_player_action_sheet, C13449BR.isLyricRtl);
        sparseIntArray.put(R.layout.item_preference_title_description, C13449BR.isMadeForYou);
        sparseIntArray.put(R.layout.item_preference_user_profile, 240);
        sparseIntArray.put(R.layout.item_share_playlist, C13449BR.isPageHeader);
        sparseIntArray.put(R.layout.item_sharing_option, C13449BR.isPiP);
        sparseIntArray.put(R.layout.item_sort_submenu, C13449BR.isPlayerVisible);
        sparseIntArray.put(R.layout.large_link_list, C13449BR.isPlaying);
        sparseIntArray.put(R.layout.large_list_a, C13449BR.isPlaylist);
        sparseIntArray.put(R.layout.large_list_a_item, C13449BR.isPointerOnTop);
        sparseIntArray.put(R.layout.large_list_a_item_library, C13449BR.isPreviewPlaying);
        sparseIntArray.put(R.layout.large_list_b_item, C13449BR.isProfileEditMode);
        sparseIntArray.put(R.layout.large_list_c2_item, C13449BR.isPronunciationRtl);
        sparseIntArray.put(R.layout.large_list_c_item, C13449BR.isSeeAllInvisible);
        sparseIntArray.put(R.layout.large_list_d2_station, C13449BR.isSeeAllVisible);
        sparseIntArray.put(R.layout.large_list_d2_station_param_basic_types, C13449BR.isSelectAllChecked);
        sparseIntArray.put(R.layout.large_list_d3, C13449BR.isSelected);
        sparseIntArray.put(R.layout.large_list_d_artist_multiroom, C13449BR.isShowOffYourPlaylistMode);
        sparseIntArray.put(R.layout.large_list_d_multiroom, 255);
        sparseIntArray.put(R.layout.large_list_d_room, 256);
        sparseIntArray.put(R.layout.large_list_e_item, C13449BR.isSwipingActionSupported);
        sparseIntArray.put(R.layout.large_list_item, C13449BR.isTableTopPosture);
        sparseIntArray.put(R.layout.layout_create_new_playlist_button, C13449BR.isTabletPortrait);
        sparseIntArray.put(R.layout.layout_currently_playing_header, C13449BR.isTitleEditable);
        sparseIntArray.put(R.layout.layout_player_button, C13449BR.isTitleVisible);
        sparseIntArray.put(R.layout.layout_player_buttons, C13449BR.isTrackActionVisible);
        sparseIntArray.put(R.layout.layout_upsell, C13449BR.isUberHeader);
        sparseIntArray.put(R.layout.library_artist_details_with_no_content, C13449BR.isUsedInSwipingLists);
        sparseIntArray.put(R.layout.library_button_b, C13449BR.itemChecked);
        sparseIntArray.put(R.layout.library_detail_page, C13449BR.label);
        sparseIntArray.put(R.layout.library_details_header, C13449BR.labelColor);
        sparseIntArray.put(R.layout.library_details_page_fragment, C13449BR.labelViews);
        sparseIntArray.put(R.layout.library_details_search_bar, C13449BR.likeCount);
        sparseIntArray.put(R.layout.library_main, C13449BR.likeEnabled);
        sparseIntArray.put(R.layout.library_search_layout, C13449BR.likeState);
        sparseIntArray.put(R.layout.library_update_banner, C13449BR.lineSpacing);
        sparseIntArray.put(R.layout.library_update_banner_basic_param_types, C13449BR.lineText);
        sparseIntArray.put(R.layout.link_block_multiroom, C13449BR.lines);
        sparseIntArray.put(R.layout.link_item_param_basic_types, C13449BR.live);
        sparseIntArray.put(R.layout.list_item_actionsheet, C13449BR.loaderMessage);
        sparseIntArray.put(R.layout.list_item_actionsheet_title, C13449BR.loading);
        sparseIntArray.put(R.layout.list_item_collab_invitee, C13449BR.lyrics);
        sparseIntArray.put(R.layout.list_item_collaborator, C13449BR.lyricsButtonOnClickListener);
        sparseIntArray.put(R.layout.list_item_collaborator_reaction, C13449BR.margin);
        sparseIntArray.put(R.layout.list_item_reactions_summary, C13449BR.marginTop);
        sparseIntArray.put(R.layout.listen_now_page_header_c2_profile, C13449BR.maskCornerRadiusBottom);
        sparseIntArray.put(R.layout.listitem_manage_sub, C13449BR.maskCornerRadiusTop);
        sparseIntArray.put(R.layout.live_radio_showcase_header, C13449BR.maskResource);
        sparseIntArray.put(R.layout.live_radio_tile, C13449BR.maskShapeAppearanceOverlayResource);
        sparseIntArray.put(R.layout.live_vertical_space, C13449BR.maxLevelText);
        sparseIntArray.put(R.layout.lyrics_bg_translation_line_karaoke, C13449BR.memoryUsageString);
        sparseIntArray.put(R.layout.lyrics_body, C13449BR.menuAction);
        sparseIntArray.put(R.layout.lyrics_error, C13449BR.menuIcon);
        sparseIntArray.put(R.layout.lyrics_header, C13449BR.menuItem);
        sparseIntArray.put(R.layout.lyrics_karaoke_non_breaking_span, C13449BR.message);
        sparseIntArray.put(R.layout.lyrics_line, C13449BR.minHeightCollapsingToolbar);
        sparseIntArray.put(R.layout.lyrics_line_instrumental, C13449BR.minLevelText);
        sparseIntArray.put(R.layout.lyrics_line_karaoke, C13449BR.moduleFcKind);
        sparseIntArray.put(R.layout.lyrics_line_static, C13449BR.month);
        sparseIntArray.put(R.layout.lyrics_line_static_writers_credits, C13449BR.monthTextColor);
        sparseIntArray.put(R.layout.lyrics_line_writers_credits, C13449BR.navBarHeight);
        sparseIntArray.put(R.layout.lyrics_pronunciation_mixed_rtl_ltr, C13449BR.navTabsHeight);
        sparseIntArray.put(R.layout.lyrics_pronunciation_vertical_group, C13449BR.needsInputCode);
        sparseIntArray.put(R.layout.lyrics_report_concern, C13449BR.negativeOptionDrawable);
        sparseIntArray.put(R.layout.lyrics_translation_line_karaoke, C13449BR.networkBadgeUrl);
        sparseIntArray.put(R.layout.lyrics_word_karaoke, C13449BR.networkBadgeVisible);
        sparseIntArray.put(R.layout.lyrics_word_karaoke_bg, C13449BR.nonProfileFollowButtonText);
        sparseIntArray.put(R.layout.lyrics_word_pronunciation, C13449BR.normalScale);
        sparseIntArray.put(R.layout.lyrics_word_pronunciation_bg, C13449BR.notes);
        sparseIntArray.put(R.layout.manage_collab_header, C13449BR.nrPlayShareParticipants);
        sparseIntArray.put(R.layout.manage_collab_subheader, C13449BR.nrPlayShareParticipantsText);
        sparseIntArray.put(R.layout.medium_list_c3_item, C13449BR.numOfItems);
        sparseIntArray.put(R.layout.medium_list_item, C13449BR.numberSongs);
        sparseIntArray.put(R.layout.menu_item_lyrics_translations, C13449BR.offline);
        sparseIntArray.put(R.layout.mini_player, C13449BR.onClickListener);
        sparseIntArray.put(R.layout.mli_page_layout, C13449BR.onHeaderClickListener);
        sparseIntArray.put(R.layout.mli_pw_alert, C13449BR.outOfSync);
        sparseIntArray.put(R.layout.more_emojis_button, C13449BR.outlineResource);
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
        sparseIntArray.put(R.layout.onboarding_list_e, C13449BR.pointerCenterX);
        sparseIntArray.put(R.layout.option_button_blur, C13449BR.pointerHeight);
        sparseIntArray.put(R.layout.paragraph_a2, C13449BR.popular);
        sparseIntArray.put(R.layout.paragraph_a2_body, 336);
        sparseIntArray.put(R.layout.paragraph_a2_body_layout, 337);
        sparseIntArray.put(R.layout.paragraph_a2_description, 338);
        sparseIntArray.put(R.layout.paragraph_a2_description_layout, 339);
        sparseIntArray.put(R.layout.paragraph_a2_horizontal_layout, 340);
        sparseIntArray.put(R.layout.paragraph_a2_layout, 341);
        sparseIntArray.put(R.layout.paragraph_a_layout, C13449BR.profileUserName);
        sparseIntArray.put(R.layout.paragraph_b2_layout, C13449BR.progress);
        sparseIntArray.put(R.layout.paragraph_b_layout, C13449BR.progressContentItem);
        sparseIntArray.put(R.layout.paragraph_b_layout_multiroom, 345);
        sparseIntArray.put(R.layout.paragraph_c_layout, C13449BR.querySummarizationLink);
        sparseIntArray.put(R.layout.player, 347);
        sparseIntArray.put(R.layout.player_live_radio_seek_bar, C13449BR.querySummarizationText);
        sparseIntArray.put(R.layout.player_progress_seek_bar, C13449BR.querySummarizationTitle);
        sparseIntArray.put(R.layout.playlist_custom_photo_holder, C13449BR.queueItem);
        sparseIntArray.put(R.layout.playlist_fragment_main_view, C13449BR.radioLikeState);
        sparseIntArray.put(R.layout.playlist_page_footer, C13449BR.reaction);
        sparseIntArray.put(R.layout.popup_menu_lyrics_translations, 353);
        sparseIntArray.put(R.layout.power_swoosh_container_a, 354);
        sparseIntArray.put(R.layout.power_swoosh_container_b, 355);
        sparseIntArray.put(R.layout.product_header_audio_badges, 356);
        sparseIntArray.put(R.layout.profile_list_item, C13449BR.recyclerViewPool);
        sparseIntArray.put(R.layout.profile_list_item_with_margins, C13449BR.releaseDate);
        sparseIntArray.put(R.layout.progress_banner, C13449BR.removeThreeDotsIcon);
        sparseIntArray.put(R.layout.query_summarization_search_layout, C13449BR.repeatActionAllowed);
        sparseIntArray.put(R.layout.recently_searched_fragment, C13449BR.retryClickListener);
        sparseIntArray.put(R.layout.recommended_song, C13449BR.reverseFollowState);
        sparseIntArray.put(R.layout.repeat_mode_indicator_message, C13449BR.rootPaddingTop);
        sparseIntArray.put(R.layout.replay_page_layout, C13449BR.rtlMirror);
        sparseIntArray.put(R.layout.room_artist_list_item, C13449BR.screenshots);
        sparseIntArray.put(R.layout.room_large_list_d2_station_param_basic_types, C13449BR.searchHint);
        sparseIntArray.put(R.layout.room_swiping_chart_list_a2, 367);
        sparseIntArray.put(R.layout.search_custom_no_content_available, 368);
        sparseIntArray.put(R.layout.search_landing_row, C13449BR.secondaryLabelColor);
        sparseIntArray.put(R.layout.search_landing_tile, C13449BR.secondarySubTitle);
        sparseIntArray.put(R.layout.search_layout, C13449BR.secondarySubtitle);
        sparseIntArray.put(R.layout.search_list_a, C13449BR.section);
        sparseIntArray.put(R.layout.search_list_a_item, C13449BR.seekBarChangeListener);
        sparseIntArray.put(R.layout.search_list_hint, C13449BR.seekBarHorizontalPadding);
        sparseIntArray.put(R.layout.search_offline_layout, C13449BR.seekable);
        sparseIntArray.put(R.layout.select_playlist_list_item, C13449BR.seeking);
        sparseIntArray.put(R.layout.settings_fragment, C13449BR.shareCount);
        sparseIntArray.put(R.layout.settings_sub_page, C13449BR.sharedPlaylist);
        sparseIntArray.put(R.layout.share_action_sheet_header, C13449BR.sharingCharLimit);
        sparseIntArray.put(R.layout.share_lyrics_line, C13449BR.showBottomMargin);
        sparseIntArray.put(R.layout.share_lyrics_line_overlay, C13449BR.showButton);
        sparseIntArray.put(R.layout.shareplay_session_manager_fragment_layout, 382);
        sparseIntArray.put(R.layout.shareplay_session_manager_list_item, 383);
        sparseIntArray.put(R.layout.show_library_detail_page, C13449BR.showDescription);
        sparseIntArray.put(R.layout.showcase, 385);
        sparseIntArray.put(R.layout.showcase_hero_list_view, 386);
        sparseIntArray.put(R.layout.showcase_param_basic_types, 387);
        sparseIntArray.put(R.layout.showcase_swiping_grid, 388);
        sparseIntArray.put(R.layout.shows_bookmark_bar, 389);
        sparseIntArray.put(R.layout.shows_header_page_bottom, C13449BR.showMoreOptionsButton);
        sparseIntArray.put(R.layout.shows_item, 391);
        sparseIntArray.put(R.layout.shows_list, C13449BR.showProviderVisibility);
        sparseIntArray.put(R.layout.shows_main_layout, C13449BR.showShareButtons);
        sparseIntArray.put(R.layout.shuffle_all, 394);
        sparseIntArray.put(R.layout.simple_center_title, C13449BR.showcaseFootnote);
        sparseIntArray.put(R.layout.sleep_timer_dialog_fragment, C13449BR.showcaseFootnoteVisibility);
        sparseIntArray.put(R.layout.small_list_app_grid, C13449BR.showcaseTimeCaption);
        sparseIntArray.put(R.layout.small_list_app_grid_spacer, C13449BR.shuffleActionAllowed);
        sparseIntArray.put(R.layout.small_list_c_item, C13449BR.sideImage);
        sparseIntArray.put(R.layout.small_list_d_history_item, C13449BR.sidePadding);
        sparseIntArray.put(R.layout.small_list_d_item, 401);
        sparseIntArray.put(R.layout.small_list_d_item_collection, 402);
        sparseIntArray.put(R.layout.small_list_d_item_download, C13449BR.skipTopPadding);
        sparseIntArray.put(R.layout.small_list_d_item_end, 404);
        sparseIntArray.put(R.layout.small_list_d_item_extra_padding, 405);
        sparseIntArray.put(R.layout.small_list_d_mid, C13449BR.softKeyboardHeight);
        sparseIntArray.put(R.layout.small_list_d_mid_collection, 407);
        sparseIntArray.put(R.layout.small_list_d_start, C13449BR.sortOrdering);
        sparseIntArray.put(R.layout.small_list_d_start_collection, C13449BR.sourceData);
        sparseIntArray.put(R.layout.small_list_d_upnext_item, 410);
        sparseIntArray.put(R.layout.small_list_d_upnext_shareplay_item, C13449BR.spotlightSubtitle);
        sparseIntArray.put(R.layout.small_list_e_item, C13449BR.spotlightTitle);
        sparseIntArray.put(R.layout.small_list_f_item, C13449BR.startMargin);
        sparseIntArray.put(R.layout.small_list_footer_item, C13449BR.startTime);
        sparseIntArray.put(R.layout.small_list_h_item, C13449BR.stationProviderName);
        sparseIntArray.put(R.layout.small_list_h_item_centered, C13449BR.stationSubTitle);
        sparseIntArray.put(R.layout.small_list_item_no_artwork, C13449BR.stationTitle);
        sparseIntArray.put(R.layout.small_switch, C13449BR.statusBarHeight);
        sparseIntArray.put(R.layout.social_badges, C13449BR.statusMessage);
        sparseIntArray.put(R.layout.social_network_item, C13449BR.structureController);
        sparseIntArray.put(R.layout.social_profile_cta, C13449BR.subImageUrl);
        sparseIntArray.put(R.layout.social_swiping_grid_item, C13449BR.subText);
        sparseIntArray.put(R.layout.song_credits_fragment, C13449BR.subTitle);
        sparseIntArray.put(R.layout.song_credits_page_header, C13449BR.subtitle);
        sparseIntArray.put(R.layout.spacer_upnext_last_item, C13449BR.subtitle2);
        sparseIntArray.put(R.layout.stack_feature_b_vertical, C13449BR.subtitleResId);
        sparseIntArray.put(R.layout.stacked_grid_b, C13449BR.subtitleVisibility);
        sparseIntArray.put(R.layout.stacked_grid_f, C13449BR.symbolImageRes);
        sparseIntArray.put(R.layout.stacked_grid_f4, C13449BR.tagline);
        sparseIntArray.put(R.layout.stacked_grid_f_video, C13449BR.text);
        sparseIntArray.put(R.layout.stacked_reactions, C13449BR.textColor);
        sparseIntArray.put(R.layout.store_page_layout, C13449BR.textColorOverride);
        sparseIntArray.put(R.layout.subheader_with_button, C13449BR.thumbnailBGColor);
        sparseIntArray.put(R.layout.subscription_upsell_button, C13449BR.thumbnailImageUrl);
        sparseIntArray.put(R.layout.suggested_songs_bottom_background, C13449BR.tileBG);
        sparseIntArray.put(R.layout.suggested_songs_picker_swoosh_header, C13449BR.tileDescription);
        sparseIntArray.put(R.layout.super_hero_container_a, C13449BR.tileTitle);
        sparseIntArray.put(R.layout.swiping_chart_a2_b, C13449BR.tileUrl);
        sparseIntArray.put(R.layout.swiping_chart_expanded, C13449BR.tilesPerRow);
        sparseIntArray.put(R.layout.swiping_chart_item_a2, C13449BR.timeCaption);
        sparseIntArray.put(R.layout.swiping_chart_list_a2, C13449BR.title);
        sparseIntArray.put(R.layout.swiping_download_progress_button, C13449BR.titleExistsInImage);
        sparseIntArray.put(R.layout.swiping_feature_a_c, C13449BR.titleResId);
        sparseIntArray.put(R.layout.swiping_feature_b, C13449BR.topBody);
        sparseIntArray.put(R.layout.swiping_feature_b_catalog, C13449BR.topImage);
        sparseIntArray.put(R.layout.swiping_feature_b_j, C13449BR.topPadding);
        sparseIntArray.put(R.layout.swiping_feature_d, C13449BR.topTitle);
        sparseIntArray.put(R.layout.swiping_grid_a_c, C13449BR.totalTime);
        sparseIntArray.put(R.layout.swiping_grid_a_catalog_only, C13449BR.totalTimeFormatted);
        sparseIntArray.put(R.layout.swiping_grid_a_standard, C13449BR.trackProfileOwner);
        sparseIntArray.put(R.layout.swiping_grid_b_multiroom, C13449BR.tracklistGradientVisible);
        sparseIntArray.put(R.layout.swiping_grid_b_standard, C13449BR.translation);
        sparseIntArray.put(R.layout.swiping_grid_d, C13449BR.transportButtonColorStates);
        sparseIntArray.put(R.layout.swiping_grid_e, C13449BR.upcomingTime);
        sparseIntArray.put(R.layout.swiping_grid_e7, C13449BR.upsellTitle);
        sparseIntArray.put(R.layout.swiping_grid_expanded, C13449BR.useBigFont);
        sparseIntArray.put(R.layout.swiping_grid_l_friend, C13449BR.useKnockout);
        sparseIntArray.put(R.layout.swiping_grid_social_profile, C13449BR.useWidePointer);
        sparseIntArray.put(R.layout.swiping_large_list_d_multiroom, C13449BR.userName);
        sparseIntArray.put(R.layout.swiping_large_list_d_multiroom_spotlight_video, C13449BR.videoAssetUrl);
        sparseIntArray.put(R.layout.swiping_list_feature, C13449BR.warningMessage);
        sparseIntArray.put(R.layout.swiping_multiroom_feature_b, C13449BR.widthPercent);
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

    /* JADX INFO: renamed from: a */
    public static ViewDataBinding m15202a(InterfaceC8877f interfaceC8877f, View view, int i10, Object obj) {
        switch (i10) {
            case 1:
                if ("layout/about_paragraph_horizontal_0".equals(obj)) {
                    return new C22328b(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for about_paragraph_horizontal is invalid. Received: "));
            case 2:
                if ("layout/about_paragraph_vertical_0".equals(obj)) {
                    return new C22364d(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for about_paragraph_vertical is invalid. Received: "));
            case 3:
                if ("layout/action_banner_0".equals(obj)) {
                    return new C22400f(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for action_banner is invalid. Received: "));
            case 4:
                if (!"layout/action_sheet_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for action_sheet is invalid. Received: "));
                }
                Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 8, C22436h.f74201k0, C22436h.f74202l0);
                C22436h c22436h = new C22436h(interfaceC8877f, view, (LinearLayout) objArrM11671C[6], (LinearLayout) objArrM11671C[1], (AbstractC22070Ld) objArrM11671C[2], (AbstractC22070Ld) objArrM11671C[3], (ImageView) objArrM11671C[7], (CoordinatorLayout) objArrM11671C[0], (ExclusiveViewPoolEpoxyRecyclerView) objArrM11671C[5], (View) objArrM11671C[4]);
                c22436h.f74203j0 = -1L;
                c22436h.f74099Y.setTag(null);
                AbstractC22070Ld abstractC22070Ld = c22436h.f74100Z;
                if (abstractC22070Ld != null) {
                    abstractC22070Ld.f31024l = c22436h;
                }
                AbstractC22070Ld abstractC22070Ld2 = c22436h.f74101a0;
                if (abstractC22070Ld2 != null) {
                    abstractC22070Ld2.f31024l = c22436h;
                }
                c22436h.f74103c0.setTag(null);
                view.setTag(R.id.dataBinding, c22436h);
                c22436h.mo11697x();
                return c22436h;
            case 5:
                if ("layout/action_sheet_header_0".equals(obj)) {
                    return new C22472j(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for action_sheet_header is invalid. Received: "));
            case 6:
                if (!"layout/actionsheet_dialog_recyclerview_fragment_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for actionsheet_dialog_recyclerview_fragment is invalid. Received: "));
                }
                Object[] objArrM11671C2 = ViewDataBinding.m11671C(interfaceC8877f, view, 4, null, C22508l.f74531a0);
                C22508l c22508l = new C22508l(interfaceC8877f, view, (ScrollInterceptingEpoxyRecyclerView) objArrM11671C2[3], (View) objArrM11671C2[1]);
                c22508l.f74532Z = -1L;
                ((ConstraintLayout) objArrM11671C2[0]).setTag(null);
                view.setTag(R.id.dataBinding, c22508l);
                c22508l.mo11697x();
                return c22508l;
            case 7:
                if (!"layout/activity_account_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for activity_account is invalid. Received: "));
                }
                Object[] objArrM11671C3 = ViewDataBinding.m11671C(interfaceC8877f, view, 6, null, C22542n.f74711Z);
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) objArrM11671C3[0];
                C22542n c22542n = new C22542n(interfaceC8877f, view, coordinatorLayout);
                c22542n.f74712Y = -1L;
                c22542n.f74637X.setTag(null);
                ((FrameLayout) objArrM11671C3[1]).setTag(null);
                view.setTag(R.id.dataBinding, c22542n);
                c22542n.mo11697x();
                return c22542n;
            case 8:
                if (!"layout/activity_account_notifications_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for activity_account_notifications is invalid. Received: "));
                }
                Object[] objArrM11671C4 = ViewDataBinding.m11671C(interfaceC8877f, view, 2, null, null);
                LinearLayout linearLayout = (LinearLayout) objArrM11671C4[1];
                FrameLayout frameLayout = (FrameLayout) objArrM11671C4[0];
                C22576p c22576p = new C22576p(interfaceC8877f, view, 1);
                c22576p.f74800X = linearLayout;
                c22576p.f74801Y = frameLayout;
                c22576p.f74870b0 = -1L;
                ((LinearLayout) c22576p.f74800X).setTag(null);
                ((FrameLayout) c22576p.f74801Y).setTag(null);
                view.setTag(R.id.dataBinding, c22576p);
                c22576p.mo11697x();
                return c22576p;
            case 9:
                if (!"layout/activity_account_settings_subscription_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for activity_account_settings_subscription is invalid. Received: "));
                }
                Object[] objArrM11671C5 = ViewDataBinding.m11671C(interfaceC8877f, view, 15, C22610r.f75039f0, C22610r.f75040g0);
                View view2 = (View) objArrM11671C5[3];
                LinearLayout linearLayout2 = (LinearLayout) objArrM11671C5[1];
                FrameLayout frameLayout2 = (FrameLayout) objArrM11671C5[0];
                View view3 = (View) objArrM11671C5[2];
                AbstractC22618r7 abstractC22618r7 = (AbstractC22618r7) objArrM11671C5[4];
                C22610r c22610r = new C22610r(interfaceC8877f, view, view2, linearLayout2, frameLayout2, view3, abstractC22618r7);
                c22610r.f75041e0 = -1L;
                ((LinearLayout) c22610r.f74934X).setTag(null);
                ((FrameLayout) c22610r.f74939c0).setTag(null);
                AbstractC22618r7 abstractC22618r8 = (AbstractC22618r7) c22610r.f74940d0;
                if (abstractC22618r8 != null) {
                    abstractC22618r8.f31024l = c22610r;
                }
                view.setTag(R.id.dataBinding, c22610r);
                c22610r.mo11697x();
                return c22610r;
            case 10:
                if (!"layout/activity_add_family_member_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for activity_add_family_member is invalid. Received: "));
                }
                Object[] objArrM11671C6 = ViewDataBinding.m11671C(interfaceC8877f, view, 7, null, C22644t.f75203Z);
                View view4 = (View) objArrM11671C6[3];
                C22644t c22644t = new C22644t(interfaceC8877f, view, view4);
                c22644t.f75204Y = -1L;
                ((FrameLayout) objArrM11671C6[0]).setTag(null);
                view.setTag(R.id.dataBinding, c22644t);
                c22644t.mo11697x();
                return c22644t;
            case 11:
                if (!"layout/activity_child_account_birthday_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for activity_child_account_birthday is invalid. Received: "));
                }
                Object[] objArrM11671C7 = ViewDataBinding.m11671C(interfaceC8877f, view, 3, null, C22678v.f75376Y);
                C22678v c22678v = new C22678v(interfaceC8877f, view, 0);
                c22678v.f75377X = -1L;
                ((LinearLayout) objArrM11671C7[0]).setTag(null);
                view.setTag(R.id.dataBinding, c22678v);
                c22678v.mo11697x();
                return c22678v;
            case 12:
                if (!"layout/activity_child_account_email_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for activity_child_account_email is invalid. Received: "));
                }
                Object[] objArrM11671C8 = ViewDataBinding.m11671C(interfaceC8877f, view, 4, null, C22695w.f75433Y);
                C22695w c22695w = new C22695w(interfaceC8877f, view, 0);
                c22695w.f75434X = -1L;
                ((FrameLayout) objArrM11671C8[0]).setTag(null);
                view.setTag(R.id.dataBinding, c22695w);
                c22695w.mo11697x();
                return c22695w;
            case 13:
                if (!"layout/activity_child_account_name_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for activity_child_account_name is invalid. Received: "));
                }
                Object[] objArrM11671C9 = ViewDataBinding.m11671C(interfaceC8877f, view, 3, null, C22712x.f75519Y);
                C22712x c22712x = new C22712x(interfaceC8877f, view, 0);
                c22712x.f75520X = -1L;
                ((LinearLayout) objArrM11671C9[0]).setTag(null);
                view.setTag(R.id.dataBinding, c22712x);
                c22712x.mo11697x();
                return c22712x;
            case 14:
                if (!"layout/activity_child_account_password_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for activity_child_account_password is invalid. Received: "));
                }
                Object[] objArrM11671C10 = ViewDataBinding.m11671C(interfaceC8877f, view, 4, null, C22729y.f75599Y);
                C22729y c22729y = new C22729y(interfaceC8877f, view, 0);
                c22729y.f75600X = -1L;
                ((LinearLayout) objArrM11671C10[0]).setTag(null);
                view.setTag(R.id.dataBinding, c22729y);
                c22729y.mo11697x();
                return c22729y;
            case 15:
                if (!"layout/activity_child_account_questions_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for activity_child_account_questions is invalid. Received: "));
                }
                Object[] objArrM11671C11 = ViewDataBinding.m11671C(interfaceC8877f, view, 3, null, C22746z.f75718Y);
                C22746z c22746z = new C22746z(interfaceC8877f, view, 0);
                c22746z.f75719X = -1L;
                ((LinearLayout) objArrM11671C11[0]).setTag(null);
                view.setTag(R.id.dataBinding, c22746z);
                c22746z.mo11697x();
                return c22746z;
            case 16:
                if (!"layout/activity_child_account_start_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for activity_child_account_start is invalid. Received: "));
                }
                Object[] objArrM11671C12 = ViewDataBinding.m11671C(interfaceC8877f, view, 2, null, C21869A.f71226Y);
                C21869A c21869a = new C21869A(interfaceC8877f, view, 0);
                c21869a.f71227X = -1L;
                ((LinearLayout) objArrM11671C12[0]).setTag(null);
                view.setTag(R.id.dataBinding, c21869a);
                c21869a.mo11697x();
                return c21869a;
            case 17:
                if ("layout/activity_child_ask_buy_0".equals(obj)) {
                    return new C21903C(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for activity_child_ask_buy is invalid. Received: "));
            case 18:
                if ("layout/activity_child_terms_conditions_0".equals(obj)) {
                    return new C21920D(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for activity_child_terms_conditions is invalid. Received: "));
            case 19:
                if (!"layout/activity_family_invite_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for activity_family_invite is invalid. Received: "));
                }
                Object[] objArrM11671C13 = ViewDataBinding.m11671C(interfaceC8877f, view, 6, null, C21937E.f71531c0);
                CustomTextView customTextView = (CustomTextView) objArrM11671C13[1];
                C21937E c21937e = new C21937E(interfaceC8877f, view, 0);
                c21937e.f74800X = customTextView;
                c21937e.f71532b0 = -1L;
                ((CustomTextView) c21937e.f74800X).setTag(null);
                ((FrameLayout) objArrM11671C13[0]).setTag(null);
                view.setTag(R.id.dataBinding, c21937e);
                c21937e.mo11697x();
                return c21937e;
            case 20:
                if ("layout/activity_familymembers_info_0".equals(obj)) {
                    return new C21954F(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for activity_familymembers_info is invalid. Received: "));
            case 21:
                if (!"layout/activity_full_screen_video_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for activity_full_screen_video is invalid. Received: "));
                }
                Object[] objArrM11671C14 = ViewDataBinding.m11671C(interfaceC8877f, view, 5, null, C21988H.f71767g0);
                C21988H c21988h = new C21988H(interfaceC8877f, view, (ConstraintLayout) objArrM11671C14[0], (ComposeView) objArrM11671C14[3], (SubtitleView) objArrM11671C14[4], (ConstraintLayout) objArrM11671C14[1], (SurfaceView) objArrM11671C14[2]);
                c21988h.f71768f0 = -1L;
                c21988h.f71671X.setTag(null);
                c21988h.f71672Y.setTag(null);
                c21988h.f71674a0.setTag(null);
                c21988h.f71675b0.setTag(null);
                view.setTag(R.id.dataBinding, c21988h);
                c21988h.mo11697x();
                return c21988h;
            case 22:
                if ("layout/activity_grid_0".equals(obj)) {
                    return new C22005I(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for activity_grid is invalid. Received: "));
            case 23:
                if ("layout/activity_icloud_cvv_0".equals(obj)) {
                    return new C22022J(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for activity_icloud_cvv is invalid. Received: "));
            case 24:
                if (!"layout/activity_icloud_invitation_options_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for activity_icloud_invitation_options is invalid. Received: "));
                }
                Object[] objArrM11671C15 = ViewDataBinding.m11671C(interfaceC8877f, view, 8, null, C22039K.f72016Y);
                C22039K c22039k = new C22039K(interfaceC8877f, view, 0);
                c22039k.f72017X = -1L;
                ((FrameLayout) objArrM11671C15[0]).setTag(null);
                view.setTag(R.id.dataBinding, c22039k);
                c22039k.mo11697x();
                return c22039k;
            case 25:
                if ("layout/activity_icloudmember_enter_password_0".equals(obj)) {
                    return new C22073M(interfaceC8877f, new View[]{view});
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for activity_icloudmember_enter_password is invalid. Received: "));
            case 26:
                if (!"layout-w400dp/activity_import_contacts_layout_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for activity_import_contacts_layout is invalid. Received: "));
                }
                Object[] objArrM11671C16 = ViewDataBinding.m11671C(interfaceC8877f, view, 11, C22107O.f72388c0, C22107O.f72389d0);
                AbstractC22226V0 abstractC22226V0 = (AbstractC22226V0) objArrM11671C16[4];
                View view5 = (View) objArrM11671C16[3];
                C22107O c22107o = new C22107O(interfaceC8877f, view, abstractC22226V0, view5);
                c22107o.f72390b0 = -1L;
                AbstractC22226V0 abstractC22226V1 = c22107o.f72318X;
                if (abstractC22226V1 != null) {
                    abstractC22226V1.f31024l = c22107o;
                }
                ((FrameLayout) objArrM11671C16[0]).setTag(null);
                ((RelativeLayout) objArrM11671C16[1]).setTag(null);
                ((FrameLayout) objArrM11671C16[2]).setTag(null);
                view.setTag(R.id.dataBinding, c22107o);
                c22107o.mo11697x();
                return c22107o;
            case 27:
                if ("layout/activity_library_0".equals(obj)) {
                    Object[] objArrM11671C17 = ViewDataBinding.m11671C(interfaceC8877f, view, 3, null, C22124P.f72496Z);
                    CoordinatorLayout coordinatorLayout2 = (CoordinatorLayout) objArrM11671C17[0];
                    C22124P c22124p = new C22124P(interfaceC8877f, view, coordinatorLayout2);
                    c22124p.f72497Y = -1L;
                    c22124p.f74637X.setTag(null);
                    view.setTag(R.id.dataBinding, c22124p);
                    c22124p.mo11697x();
                    return c22124p;
                }
                if (!"layout-sw600dp/activity_library_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for activity_library is invalid. Received: "));
                }
                Object[] objArrM11671C18 = ViewDataBinding.m11671C(interfaceC8877f, view, 3, null, C22141Q.f72566Z);
                C22141Q c22141q = new C22141Q(interfaceC8877f, view, null);
                c22141q.f72567Y = -1L;
                ((FrameLayout) objArrM11671C18[0]).setTag(null);
                view.setTag(R.id.dataBinding, c22141q);
                c22141q.mo11697x();
                return c22141q;
            case 28:
                if (!"layout/activity_main_0".equals(obj)) {
                    if ("layout-w600dp/activity_main_0".equals(obj)) {
                        return new C22208U(interfaceC8877f, view);
                    }
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for activity_main is invalid. Received: "));
                }
                Object[] objArrM11671C19 = ViewDataBinding.m11671C(interfaceC8877f, view, 6, null, C22191T.f72850q0);
                C22191T c22191t = new C22191T(interfaceC8877f, view, null, (ComposeView) objArrM11671C19[5], null, null, null, null, (View) objArrM11671C19[0], (CustomTextView) objArrM11671C19[2], (Toolbar) objArrM11671C19[1], (FragmentContainerView) objArrM11671C19[3], (ComposeView) objArrM11671C19[4]);
                c22191t.f72851p0 = -1L;
                c22191t.f72761d0.setTag(null);
                c22191t.f72762e0.setTag(null);
                c22191t.f72763f0.setTag(null);
                view.setTag(R.id.dataBinding, c22191t);
                c22191t.mo11697x();
                return c22191t;
            case 29:
                if ("layout/activity_main_content_layout_0".equals(obj)) {
                    return new C22242W(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for activity_main_content_layout is invalid. Received: "));
            case 30:
                if ("layout/activity_multiroom_0".equals(obj)) {
                    return new C22276Y(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for activity_multiroom is invalid. Received: "));
            case 31:
                if (!"layout/activity_notifications_upsell_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for activity_notifications_upsell is invalid. Received: "));
                }
                Object[] objArrM11671C20 = ViewDataBinding.m11671C(interfaceC8877f, view, 7, null, C22311a0.f73499c0);
                TintableImageView tintableImageView = (TintableImageView) objArrM11671C20[1];
                CustomTextButton customTextButton = (CustomTextButton) objArrM11671C20[6];
                C22311a0 c22311a0 = new C22311a0(interfaceC8877f, view, tintableImageView, customTextButton, (CustomTextButton) objArrM11671C20[5], (ConstraintLayout) objArrM11671C20[0]);
                c22311a0.f73500b0 = -1L;
                c22311a0.f73374a0.setTag(null);
                view.setTag(R.id.dataBinding, c22311a0);
                c22311a0.mo11697x();
                return c22311a0;
            case 32:
                if ("layout/activity_offboarded_notifications_0".equals(obj)) {
                    return new C22347c0(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for activity_offboarded_notifications is invalid. Received: "));
            case 33:
                if ("layout/activity_room_new_0".equals(obj)) {
                    return new C22383e0(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for activity_room_new is invalid. Received: "));
            case 34:
                if (!"layout/activity_setup_family_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for activity_setup_family is invalid. Received: "));
                }
                Object[] objArrM11671C21 = ViewDataBinding.m11671C(interfaceC8877f, view, 10, null, C22419g0.f74109k0);
                CustomTextButton customTextButton2 = (CustomTextButton) objArrM11671C21[5];
                CustomTextButton customTextButton3 = (CustomTextButton) objArrM11671C21[6];
                CustomTextView customTextView2 = (CustomTextView) objArrM11671C21[4];
                CustomTextView customTextView3 = (CustomTextView) objArrM11671C21[3];
                C22419g0 c22419g0 = new C22419g0(interfaceC8877f, view, customTextButton2, customTextButton3, customTextView2, customTextView3, (CustomTextView) objArrM11671C21[2], (CustomTextView) objArrM11671C21[1]);
                c22419g0.f74110j0 = -1L;
                c22419g0.f73986X.setTag(null);
                c22419g0.f73987Y.setTag(null);
                c22419g0.f73988Z.setTag(null);
                c22419g0.f73989a0.setTag(null);
                ((ConstraintLayout) objArrM11671C21[0]).setTag(null);
                c22419g0.f73990b0.setTag(null);
                c22419g0.f73991c0.setTag(null);
                view.setTag(R.id.dataBinding, c22419g0);
                c22419g0.mo11697x();
                return c22419g0;
            case 35:
                if (!"layout/activity_show_library_details_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for activity_show_library_details is invalid. Received: "));
                }
                Object[] objArrM11671C22 = ViewDataBinding.m11671C(interfaceC8877f, view, 2, null, C22437h0.f74204Y);
                C22437h0 c22437h0 = new C22437h0(interfaceC8877f, view, 0);
                c22437h0.f74205X = -1L;
                ((LinearLayout) objArrM11671C22[0]).setTag(null);
                view.setTag(R.id.dataBinding, c22437h0);
                c22437h0.mo11697x();
                return c22437h0;
            case 36:
                if (!"layout/activity_social_introduction_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for activity_social_introduction is invalid. Received: "));
                }
                Object[] objArrM11671C23 = ViewDataBinding.m11671C(interfaceC8877f, view, 4, C22473j0.f74385b0, C22473j0.f74386c0);
                AbstractC22260X0 abstractC22260X0 = (AbstractC22260X0) objArrM11671C23[2];
                AbstractC22226V0 abstractC22226V2 = (AbstractC22226V0) objArrM11671C23[1];
                RelativeLayout relativeLayout = (RelativeLayout) objArrM11671C23[0];
                C22473j0 c22473j0 = new C22473j0(interfaceC8877f, view, 2);
                c22473j0.f74282X = abstractC22260X0;
                c22473j0.f74283Y = abstractC22226V2;
                c22473j0.f74284Z = relativeLayout;
                c22473j0.f74387a0 = -1L;
                AbstractC22260X0 abstractC22260X1 = (AbstractC22260X0) c22473j0.f74282X;
                if (abstractC22260X1 != null) {
                    abstractC22260X1.f31024l = c22473j0;
                }
                AbstractC22226V0 abstractC22226V3 = (AbstractC22226V0) c22473j0.f74283Y;
                if (abstractC22226V3 != null) {
                    abstractC22226V3.f31024l = c22473j0;
                }
                ((RelativeLayout) c22473j0.f74284Z).setTag(null);
                view.setTag(R.id.dataBinding, c22473j0);
                c22473j0.mo11697x();
                return c22473j0;
            case 37:
                if ("layout-w400dp/activity_social_share_playlist_0".equals(obj)) {
                    return new C22491k0(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for activity_social_share_playlist is invalid. Received: "));
            case 38:
                if (!"layout/activity_sonos_layout_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for activity_sonos_layout is invalid. Received: "));
                }
                Object[] objArrM11671C24 = ViewDataBinding.m11671C(interfaceC8877f, view, 4, C22526m0.f74638b0, C22526m0.f74639c0);
                CoordinatorLayout coordinatorLayout3 = (CoordinatorLayout) objArrM11671C24[0];
                C22526m0 c22526m0 = new C22526m0(interfaceC8877f, view, coordinatorLayout3, (AbstractC22241Vf) objArrM11671C24[1], (AbstractC22489jg) objArrM11671C24[2]);
                c22526m0.f74640a0 = -1L;
                c22526m0.f74533X.setTag(null);
                AbstractC22241Vf abstractC22241Vf = c22526m0.f74534Y;
                if (abstractC22241Vf != null) {
                    abstractC22241Vf.f31024l = c22526m0;
                }
                AbstractC22489jg abstractC22489jg = c22526m0.f74535Z;
                if (abstractC22489jg != null) {
                    abstractC22489jg.f31024l = c22526m0;
                }
                view.setTag(R.id.dataBinding, c22526m0);
                c22526m0.mo11697x();
                return c22526m0;
            case 39:
                if (!"layout/added_music_collection_page_header_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for added_music_collection_page_header is invalid. Received: "));
                }
                Object[] objArrM11671C25 = ViewDataBinding.m11671C(interfaceC8877f, view, 8, null, C22560o0.f74804n0);
                CustomTextView customTextView4 = (CustomTextView) objArrM11671C25[3];
                CustomImageView customImageView = (CustomImageView) objArrM11671C25[1];
                CustomTextView customTextView5 = (CustomTextView) objArrM11671C25[2];
                ConstraintLayout constraintLayout = (ConstraintLayout) objArrM11671C25[0];
                View view6 = (View) objArrM11671C25[7];
                CustomCheckBox customCheckBox = (CustomCheckBox) objArrM11671C25[5];
                CustomTextView customTextView6 = (CustomTextView) objArrM11671C25[4];
                C22560o0 c22560o0 = new C22560o0(interfaceC8877f, view, customTextView4, customImageView, customTextView5, constraintLayout, view6, customCheckBox, customTextView6);
                c22560o0.f74805m0 = -1L;
                c22560o0.f74713X.setTag(null);
                c22560o0.f74714Y.setTag(null);
                c22560o0.f74715Z.setTag(null);
                c22560o0.f74716a0.setTag(null);
                c22560o0.f74718c0.setTag(null);
                c22560o0.f74719d0.setTag(null);
                view.setTag(R.id.dataBinding, c22560o0);
                c22560o0.mo11697x();
                return c22560o0;
            case 40:
                if ("layout/album_fragment_main_view_0".equals(obj)) {
                    return new C22594q0(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for album_fragment_main_view is invalid. Received: "));
            case 41:
                if (!"layout/album_page_footer_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for album_page_footer is invalid. Received: "));
                }
                Object[] objArrM11671C26 = ViewDataBinding.m11671C(interfaceC8877f, view, 4, C22628s0.f75119k0, null);
                C22628s0 c22628s0 = new C22628s0(interfaceC8877f, view, (LinearLayout) objArrM11671C26[0], (CustomTextView) objArrM11671C26[1], (AbstractC21992H3) objArrM11671C26[3], (ConstraintLayout) objArrM11671C26[2]);
                c22628s0.f75120j0 = -1L;
                c22628s0.f75042X.setTag(null);
                c22628s0.f75043Y.setTag(null);
                AbstractC21992H3 abstractC21992H3 = c22628s0.f75044Z;
                if (abstractC21992H3 != null) {
                    abstractC21992H3.f31024l = c22628s0;
                }
                c22628s0.f75045a0.setTag(null);
                view.setTag(R.id.dataBinding, c22628s0);
                c22628s0.mo11697x();
                return c22628s0;
            case 42:
                if (!"layout/album_recordlabel_view_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for album_recordlabel_view is invalid. Received: "));
                }
                Object[] objArrM11671C27 = ViewDataBinding.m11671C(interfaceC8877f, view, 2, null, null);
                C22662u0 c22662u0 = new C22662u0(interfaceC8877f, view, (CustomTextView) objArrM11671C27[1]);
                c22662u0.f75300b0 = -1L;
                ((LinearLayout) objArrM11671C27[0]).setTag(null);
                c22662u0.f75205X.setTag(null);
                view.setTag(R.id.dataBinding, c22662u0);
                c22662u0.mo11697x();
                return c22662u0;
            case 43:
                if (!"layout/amf_profile_edit_main_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for amf_profile_edit_main is invalid. Received: "));
                }
                Object[] objArrM11671C28 = ViewDataBinding.m11671C(interfaceC8877f, view, 9, null, C22679v0.f75378Y);
                C22679v0 c22679v0 = new C22679v0(interfaceC8877f, view, 0);
                c22679v0.f75379X = -1L;
                ((LinearLayout) objArrM11671C28[0]).setTag(null);
                view.setTag(R.id.dataBinding, c22679v0);
                c22679v0.mo11697x();
                return c22679v0;
            case 44:
                if (!"layout/apple_offers_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for apple_offers is invalid. Received: "));
                }
                Object[] objArrM11671C29 = ViewDataBinding.m11671C(interfaceC8877f, view, 5, null, C22730y0.f75601Z);
                ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrM11671C29[0];
                C22730y0 c22730y0 = new C22730y0(interfaceC8877f, view, constraintLayout2);
                c22730y0.f75602Y = -1L;
                c22730y0.f75521X.setTag(null);
                view.setTag(R.id.dataBinding, c22730y0);
                c22730y0.mo11697x();
                return c22730y0;
            case 45:
                if (!"layout/apple_offers_headless_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for apple_offers_headless is invalid. Received: "));
                }
                Object[] objArrM11671C30 = ViewDataBinding.m11671C(interfaceC8877f, view, 2, null, C22747z0.f75720Z);
                C22747z0 c22747z0 = new C22747z0(interfaceC8877f, view, (ConstraintLayout) objArrM11671C30[0]);
                c22747z0.f75721Y = -1L;
                c22747z0.f75521X.setTag(null);
                view.setTag(R.id.dataBinding, c22747z0);
                c22747z0.mo11697x();
                return c22747z0;
            case 46:
                if ("layout/artist_main_about_horizontal_0".equals(obj)) {
                    return new C21887B0(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for artist_main_about_horizontal is invalid. Received: "));
            case 47:
                if (!"layout/artwork_view_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for artwork_view is invalid. Received: "));
                }
                Object[] objArrM11671C31 = ViewDataBinding.m11671C(interfaceC8877f, view, 2, null, null);
                CustomImageView customImageView2 = (CustomImageView) objArrM11671C31[1];
                C21904C0 c21904c0 = new C21904C0(interfaceC8877f, view, 0);
                c21904c0.f73590X = customImageView2;
                c21904c0.f71392Z = -1L;
                ((FrameLayout) objArrM11671C31[0]).setTag(null);
                ((CustomImageView) c21904c0.f73590X).setTag(null);
                view.setTag(R.id.dataBinding, c21904c0);
                c21904c0.mo11697x();
                return c21904c0;
            case 48:
                if ("layout/base_profile_main_view_0".equals(obj)) {
                    return new C22023J0(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for base_profile_main_view is invalid. Received: "));
            case 49:
                if ("layout-w600dp-land/bottom_navigation_0".equals(obj)) {
                    return new C22074M0(interfaceC8877f, view);
                }
                if ("layout-w600dp-port/bottom_navigation_0".equals(obj)) {
                    return new C22091N0(interfaceC8877f, view);
                }
                if ("layout/bottom_navigation_0".equals(obj)) {
                    return new C22057L0(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for bottom_navigation is invalid. Received: "));
            case 50:
                if (!"layout/bubble_tip_actionable_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for bubble_tip_actionable is invalid. Received: "));
                }
                Object[] objArrM11671C32 = ViewDataBinding.m11671C(interfaceC8877f, view, 13, null, C22125P0.f72498r0);
                MaterialCardView materialCardView = (MaterialCardView) objArrM11671C32[1];
                ImageView imageView = (ImageView) objArrM11671C32[10];
                FrameLayout frameLayout3 = (FrameLayout) objArrM11671C32[0];
                CustomTextView customTextView7 = (CustomTextView) objArrM11671C32[4];
                ImageView imageView2 = (ImageView) objArrM11671C32[2];
                CustomTextView customTextView8 = (CustomTextView) objArrM11671C32[3];
                C22125P0 c22125p0 = new C22125P0(interfaceC8877f, view, materialCardView, imageView, frameLayout3, customTextView7, imageView2, customTextView8);
                c22125p0.f72499q0 = -1L;
                c22125p0.f72391X.setTag(null);
                c22125p0.f72393Z.setTag(null);
                c22125p0.f72394a0.setTag(null);
                c22125p0.f72395b0.setTag(null);
                c22125p0.f72396c0.setTag(null);
                view.setTag(R.id.dataBinding, c22125p0);
                c22125p0.mo11697x();
                return c22125p0;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static ViewDataBinding m15203b(InterfaceC8877f interfaceC8877f, View view, int i10, Object obj) {
        switch (i10) {
            case 51:
                if (!"layout/bubble_tip_empty_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for bubble_tip_empty is invalid. Received: "));
                }
                Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 2, null, null);
                C22175S0 c22175s0 = new C22175S0(interfaceC8877f, view, (MaterialCardView) objArrM11671C[1], (FrameLayout) objArrM11671C[0]);
                c22175s0.f72773f0 = -1L;
                c22175s0.f72677X.setTag(null);
                c22175s0.f72678Y.setTag(null);
                view.setTag(R.id.dataBinding, c22175s0);
                c22175s0.mo11697x();
                return c22175s0;
            case 52:
                if (!"layout/bubble_tip_standard_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for bubble_tip_standard is invalid. Received: "));
                }
                Object[] objArrM11671C2 = ViewDataBinding.m11671C(interfaceC8877f, view, 11, null, C22209U0.f72923r0);
                MaterialCardView materialCardView = (MaterialCardView) objArrM11671C2[1];
                ImageView imageView = (ImageView) objArrM11671C2[10];
                FrameLayout frameLayout = (FrameLayout) objArrM11671C2[0];
                CustomTextView customTextView = (CustomTextView) objArrM11671C2[4];
                ImageView imageView2 = (ImageView) objArrM11671C2[2];
                CustomTextView customTextView2 = (CustomTextView) objArrM11671C2[3];
                C22209U0 c22209u0 = new C22209U0(interfaceC8877f, view, materialCardView, imageView, frameLayout, customTextView, imageView2, customTextView2);
                c22209u0.f72924q0 = -1L;
                c22209u0.f72852X.setTag(null);
                c22209u0.f72854Z.setTag(null);
                c22209u0.f72855a0.setTag(null);
                c22209u0.f72856b0.setTag(null);
                c22209u0.f72857c0.setTag(null);
                view.setTag(R.id.dataBinding, c22209u0);
                c22209u0.mo11697x();
                return c22209u0;
            case 53:
                if ("layout/button_a_0".equals(obj)) {
                    return new C22243W0(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for button_a is invalid. Received: "));
            case 54:
                if ("layout/button_a_inverse_0".equals(obj)) {
                    return new C22277Y0(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for button_a_inverse is invalid. Received: "));
            case 55:
                if ("layout/button_a_inverse_subtext_0".equals(obj)) {
                    return new C22312a1(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for button_a_inverse_subtext is invalid. Received: "));
            case 56:
                if ("layout/button_a_multiroom_0".equals(obj)) {
                    return new C22348c1(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for button_a_multiroom is invalid. Received: "));
            case 57:
                if ("layout/button_add_to_queue_0".equals(obj)) {
                    return new C22384e1(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for button_add_to_queue is invalid. Received: "));
            case 58:
                if ("layout/button_b_0".equals(obj)) {
                    return new C22420g1(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for button_b is invalid. Received: "));
            case 59:
                if ("layout/button_b_knockout_0".equals(obj)) {
                    return new C22456i1(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for button_b_knockout is invalid. Received: "));
            case 60:
                if ("layout/button_c_0".equals(obj)) {
                    return new C22492k1(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for button_c is invalid. Received: "));
            case 61:
                if ("layout/button_checkbox_0".equals(obj)) {
                    return new C22527m1(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for button_checkbox is invalid. Received: "));
            case 62:
                if ("layout/button_group_play_shuffle_0".equals(obj)) {
                    return new C22595q1(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for button_group_play_shuffle is invalid. Received: "));
            case 63:
                if ("layout/button_group_play_shuffle_action_buttons_0".equals(obj)) {
                    return new C22561o1(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for button_group_play_shuffle_action_buttons is invalid. Received: "));
            case 64:
                if (!"layout/button_group_play_shuffle_button_uber_header_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for button_group_play_shuffle_button_uber_header is invalid. Received: "));
                }
                Object[] objArrM11671C3 = ViewDataBinding.m11671C(interfaceC8877f, view, 3, C22629s1.f75121d0, null);
                C22629s1 c22629s1 = new C22629s1(interfaceC8877f, view, (LinearLayout) objArrM11671C3[0], (AbstractC22402f1) objArrM11671C3[1], (AbstractC22402f1) objArrM11671C3[2]);
                c22629s1.f75122c0 = -1L;
                c22629s1.f75054X.setTag(null);
                AbstractC22402f1 abstractC22402f1 = c22629s1.f75055Y;
                if (abstractC22402f1 != null) {
                    abstractC22402f1.f31024l = c22629s1;
                }
                AbstractC22402f1 abstractC22402f2 = c22629s1.f75056Z;
                if (abstractC22402f2 != null) {
                    abstractC22402f2.f31024l = c22629s1;
                }
                view.setTag(R.id.dataBinding, c22629s1);
                c22629s1.mo11697x();
                return c22629s1;
            case 65:
                if (!"layout/button_group_play_shuffle_buttons_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for button_group_play_shuffle_buttons is invalid. Received: "));
                }
                Object[] objArrM11671C4 = ViewDataBinding.m11671C(interfaceC8877f, view, 5, C22663u1.f75301g0, null);
                C22663u1 c22663u1 = new C22663u1(interfaceC8877f, view, (LinearLayout) objArrM11671C4[0], (AbstractC22402f1) objArrM11671C4[3], (AbstractC22438h1) objArrM11671C4[1], (AbstractC22402f1) objArrM11671C4[4], (AbstractC22438h1) objArrM11671C4[2]);
                c22663u1.f75302f0 = -1L;
                c22663u1.f75209X.setTag(null);
                AbstractC22402f1 abstractC22402f3 = c22663u1.f75210Y;
                if (abstractC22402f3 != null) {
                    abstractC22402f3.f31024l = c22663u1;
                }
                AbstractC22438h1 abstractC22438h1 = c22663u1.f75211Z;
                if (abstractC22438h1 != null) {
                    abstractC22438h1.f31024l = c22663u1;
                }
                AbstractC22402f1 abstractC22402f4 = c22663u1.f75212a0;
                if (abstractC22402f4 != null) {
                    abstractC22402f4.f31024l = c22663u1;
                }
                AbstractC22438h1 abstractC22438h2 = c22663u1.f75213b0;
                if (abstractC22438h2 != null) {
                    abstractC22438h2.f31024l = c22663u1;
                }
                view.setTag(R.id.dataBinding, c22663u1);
                c22663u1.mo11697x();
                return c22663u1;
            case 66:
                if ("layout/button_group_play_shuffle_collection_0".equals(obj)) {
                    return new C22697w1(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for button_group_play_shuffle_collection is invalid. Received: "));
            case 67:
                if ("layout/calendar_badge_extra_small_0".equals(obj)) {
                    return new C22731y1(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for calendar_badge_extra_small is invalid. Received: "));
            case 68:
                if ("layout/calendar_badge_large_0".equals(obj)) {
                    return new C21871A1(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for calendar_badge_large is invalid. Received: "));
            case 69:
                if ("layout/cancel_all_0".equals(obj)) {
                    return new C21888B1(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for cancel_all is invalid. Received: "));
            case 70:
                if ("layout/cast_controller_dialog_0".equals(obj)) {
                    return new C21922D1(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for cast_controller_dialog is invalid. Received: "));
            case 71:
                if ("layout/closed_captions_header_item_0".equals(obj)) {
                    return new C21956F1(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for closed_captions_header_item is invalid. Received: "));
            case 72:
                if ("layout/closed_captions_list_item_0".equals(obj)) {
                    return new C21990H1(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for closed_captions_list_item is invalid. Received: "));
            case 73:
                if (!"layout/collab_upsell_insert_approve_collaborator_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for collab_upsell_insert_approve_collaborator is invalid. Received: "));
                }
                Object[] objArrM11671C5 = ViewDataBinding.m11671C(interfaceC8877f, view, 5, null, C22024J1.f71920c0);
                C22024J1 c22024j1 = new C22024J1(interfaceC8877f, view, (Monogram) objArrM11671C5[1], (CustomImageView) objArrM11671C5[2]);
                c22024j1.f71921b0 = -1L;
                ((ConstraintLayout) objArrM11671C5[0]).setTag(null);
                c22024j1.f71844X.setTag(null);
                c22024j1.f71845Y.setTag(null);
                view.setTag(R.id.dataBinding, c22024j1);
                c22024j1.mo11697x();
                return c22024j1;
            case 74:
                if (!"layout/collab_upsell_insert_approve_switch_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for collab_upsell_insert_approve_switch is invalid. Received: "));
                }
                Object[] objArrM11671C6 = ViewDataBinding.m11671C(interfaceC8877f, view, 3, null, C22041K1.f72024Z);
                ConstraintLayout constraintLayout = (ConstraintLayout) objArrM11671C6[0];
                C22041K1 c22041k1 = new C22041K1(interfaceC8877f, view, constraintLayout);
                c22041k1.f72025Y = -1L;
                c22041k1.f75521X.setTag(null);
                view.setTag(R.id.dataBinding, c22041k1);
                c22041k1.mo11697x();
                return c22041k1;
            case 75:
                if ("layout/collection_activity_0".equals(obj)) {
                    return new C22058L1(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for collection_activity is invalid. Received: "));
            case 76:
                if (!"layout/collection_listitem_work_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for collection_listitem_work is invalid. Received: "));
                }
                Object[] objArrM11671C7 = ViewDataBinding.m11671C(interfaceC8877f, view, 4, null, null);
                C22092N1 c22092n1 = new C22092N1(view, (View) objArrM11671C7[3], (ConstraintLayout) objArrM11671C7[0], interfaceC8877f, (CustomTextView) objArrM11671C7[2], (CustomTextView) objArrM11671C7[1]);
                c22092n1.f72326e0 = -1L;
                c22092n1.f72173X.setTag(null);
                c22092n1.f72174Y.setTag(null);
                c22092n1.f72175Z.setTag(null);
                c22092n1.f72176a0.setTag(null);
                view.setTag(R.id.dataBinding, c22092n1);
                c22092n1.mo11697x();
                return c22092n1;
            case 77:
                if ("layout-w600dp/collection_notes_dialog_0".equals(obj)) {
                    Object[] objArrM11671C8 = ViewDataBinding.m11671C(interfaceC8877f, view, 6, null, C22143Q1.f72568b0);
                    ImageView imageView3 = (ImageView) objArrM11671C8[2];
                    CustomTextView customTextView3 = (CustomTextView) objArrM11671C8[3];
                    CustomTextView customTextView4 = (CustomTextView) objArrM11671C8[5];
                    C22143Q1 c22143q1 = new C22143Q1(interfaceC8877f, view, imageView3, customTextView3, customTextView4);
                    c22143q1.f72569a0 = -1L;
                    ((LinearLayout) objArrM11671C8[0]).setTag(null);
                    view.setTag(R.id.dataBinding, c22143q1);
                    c22143q1.mo11697x();
                    return c22143q1;
                }
                if (!"layout/collection_notes_dialog_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for collection_notes_dialog is invalid. Received: "));
                }
                Object[] objArrM11671C9 = ViewDataBinding.m11671C(interfaceC8877f, view, 4, null, C22126P1.f72500b0);
                CustomTextView customTextView5 = (CustomTextView) objArrM11671C9[1];
                CustomTextView customTextView6 = (CustomTextView) objArrM11671C9[3];
                C22126P1 c22126p1 = new C22126P1(interfaceC8877f, view, null, customTextView5, customTextView6);
                c22126p1.f72501a0 = -1L;
                ((LinearLayout) objArrM11671C9[0]).setTag(null);
                view.setTag(R.id.dataBinding, c22126p1);
                c22126p1.mo11697x();
                return c22126p1;
            case 78:
                if (!"layout/collection_search_layout_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for collection_search_layout is invalid. Received: "));
                }
                Object[] objArrM11671C10 = ViewDataBinding.m11671C(interfaceC8877f, view, 5, null, null);
                C22176S1 c22176s1 = new C22176S1(interfaceC8877f, view, (ConstraintLayout) objArrM11671C10[1], (CustomTextView) objArrM11671C10[4], (ImageView) objArrM11671C10[2], (FrameLayout) objArrM11671C10[0], (CustomSearchView) objArrM11671C10[3]);
                c22176s1.f72774f0 = -1L;
                c22176s1.f72685X.setTag(null);
                c22176s1.f72686Y.setTag(null);
                c22176s1.f72687Z.setTag(null);
                c22176s1.f72688a0.setTag(null);
                c22176s1.f72689b0.setTag(null);
                view.setTag(R.id.dataBinding, c22176s1);
                c22176s1.mo11697x();
                return c22176s1;
            case 79:
                if (!"layout/colors_circles_container_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for colors_circles_container is invalid. Received: "));
                }
                C22227V1 c22227v1 = new C22227V1(interfaceC8877f, view, (LinearLayout) ViewDataBinding.m11671C(interfaceC8877f, view, 1, null, null)[0]);
                c22227v1.f73009Y = -1L;
                c22227v1.f73181X.setTag(null);
                view.setTag(R.id.dataBinding, c22227v1);
                c22227v1.mo11697x();
                return c22227v1;
            case 80:
                if ("layout/completion_banner_0".equals(obj)) {
                    return new C22261X1(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for completion_banner is invalid. Received: "));
            case 81:
                if (!"layout/concert_layout_item_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for concert_layout_item is invalid. Received: "));
                }
                Object[] objArrM11671C11 = ViewDataBinding.m11671C(interfaceC8877f, view, 8, C22295Z1.f73384j0, C22295Z1.f73385k0);
                AbstractC22748z1 abstractC22748z1 = (AbstractC22748z1) objArrM11671C11[5];
                View view2 = (View) objArrM11671C11[4];
                C22295Z1 c22295z1 = new C22295Z1(interfaceC8877f, view, abstractC22748z1, view2, (ConstraintLayout) objArrM11671C11[1], (TintableImageView) objArrM11671C11[7], (CustomTextView) objArrM11671C11[3], (CustomTextView) objArrM11671C11[2]);
                c22295z1.f73386i0 = -1L;
                AbstractC22748z1 abstractC22748z2 = c22295z1.f73308X;
                if (abstractC22748z2 != null) {
                    abstractC22748z2.f31024l = c22295z1;
                }
                c22295z1.f73309Y.setTag(null);
                c22295z1.f73310Z.setTag(null);
                ((ConstraintLayout) objArrM11671C11[0]).setTag(null);
                c22295z1.f73312b0.setTag(null);
                c22295z1.f73313c0.setTag(null);
                view.setTag(R.id.dataBinding, c22295z1);
                c22295z1.mo11697x();
                return c22295z1;
            case 82:
                if (!"layout/concerts_tooltip_layout_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for concerts_tooltip_layout is invalid. Received: "));
                }
                Object[] objArrM11671C12 = ViewDataBinding.m11671C(interfaceC8877f, view, 12, null, C22331b2.f73595l0);
                MaterialCardView materialCardView2 = (MaterialCardView) objArrM11671C12[0];
                CustomTextView customTextView7 = (CustomTextView) objArrM11671C12[3];
                ImageView imageView4 = (ImageView) objArrM11671C12[1];
                CustomTextView customTextView8 = (CustomTextView) objArrM11671C12[2];
                CustomTextButton customTextButton = (CustomTextButton) objArrM11671C12[4];
                ImageView imageView5 = (ImageView) objArrM11671C12[5];
                C22331b2 c22331b2 = new C22331b2(interfaceC8877f, view, materialCardView2, customTextView7, imageView4, customTextView8, customTextButton, imageView5);
                c22331b2.f73596k0 = -1L;
                c22331b2.f73504X.setTag(null);
                c22331b2.f73505Y.setTag(null);
                c22331b2.f73506Z.setTag(null);
                c22331b2.f73507a0.setTag(null);
                c22331b2.f73508b0.setTag(null);
                c22331b2.f73509c0.setTag(null);
                view.setTag(R.id.dataBinding, c22331b2);
                c22331b2.mo11697x();
                return c22331b2;
            case 83:
                if ("layout/connect_content_type_a_0".equals(obj)) {
                    return new C22349c2(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for connect_content_type_a is invalid. Received: "));
            case 84:
                if ("layout/connect_content_type_b_0".equals(obj)) {
                    return new C22385e2(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for connect_content_type_b is invalid. Received: "));
            case 85:
                if ("layout/connect_content_type_c_e_0".equals(obj)) {
                    return new C22403f2(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for connect_content_type_c_e is invalid. Received: "));
            case 86:
                if ("layout/connect_content_type_f_0".equals(obj)) {
                    return new C22421g2(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for connect_content_type_f is invalid. Received: "));
            case 87:
                if ("layout/connect_content_type_g_0".equals(obj)) {
                    return new C22439h2(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for connect_content_type_g is invalid. Received: "));
            case 88:
                if (!"layout/connect_content_type_h_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for connect_content_type_h is invalid. Received: "));
                }
                Object[] objArrM11671C13 = ViewDataBinding.m11671C(interfaceC8877f, view, 2, null, null);
                C22457i2 c22457i2 = new C22457i2(interfaceC8877f, view, (CustomTextView) objArrM11671C13[1]);
                c22457i2.f74288Z = -1L;
                ((FrameLayout) objArrM11671C13[0]).setTag(null);
                ((CustomTextView) c22457i2.f73590X).setTag(null);
                view.setTag(R.id.dataBinding, c22457i2);
                c22457i2.mo11697x();
                return c22457i2;
            case 89:
                if ("layout/connect_detail_page_footer_0".equals(obj)) {
                    return new C22475j2(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for connect_detail_page_footer is invalid. Received: "));
            case 90:
                if ("layout/connect_detail_page_layout_0".equals(obj)) {
                    return new C22493k2(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for connect_detail_page_layout is invalid. Received: "));
            case 91:
                if ("layout/connect_footer_a_0".equals(obj)) {
                    return new C22528m2(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for connect_footer_a is invalid. Received: "));
            case 92:
                if ("layout/connect_header_0".equals(obj)) {
                    return new C22545n2(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for connect_header is invalid. Received: "));
            case 93:
                if ("layout/connect_list_a_0".equals(obj)) {
                    return new C22562o2(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for connect_list_a is invalid. Received: "));
            case 94:
                if ("layout/connect_post_0".equals(obj)) {
                    return new C22579p2(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for connect_post is invalid. Received: "));
            case 95:
                if ("layout/connect_post_detail_view_0".equals(obj)) {
                    return new C22613r2(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for connect_post_detail_view is invalid. Received: "));
            case 96:
                if ("layout/constraint_player_media_controls_0".equals(obj)) {
                    return new C22664u2(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for constraint_player_media_controls is invalid. Received: "));
            case 97:
                if (!"layout/container_bottom_searching_more_animation_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for container_bottom_searching_more_animation is invalid. Received: "));
                }
                Object[] objArrM11671C14 = ViewDataBinding.m11671C(interfaceC8877f, view, 2, null, C22681v2.f75382Y);
                C22681v2 c22681v2 = new C22681v2(interfaceC8877f, view, 0);
                c22681v2.f75383X = -1L;
                ((LinearLayout) objArrM11671C14[0]).setTag(null);
                view.setTag(R.id.dataBinding, c22681v2);
                c22681v2.mo11697x();
                return c22681v2;
            case 98:
                if (!"layout/container_no_search_results_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for container_no_search_results is invalid. Received: "));
                }
                C22715x2 c22715x2 = new C22715x2(interfaceC8877f, view, (CustomTextView) ViewDataBinding.m11671C(interfaceC8877f, view, 1, null, null)[0]);
                c22715x2.f75529a0 = -1L;
                c22715x2.f75440X.setTag(null);
                view.setTag(R.id.dataBinding, c22715x2);
                c22715x2.mo11697x();
                return c22715x2;
            case 99:
                if ("layout/content_based_linked_header_0".equals(obj)) {
                    return new C22749z2(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for content_based_linked_header is invalid. Received: "));
            case 100:
                if (!"layout/content_layout_library_section_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for content_layout_library_section is invalid. Received: "));
                }
                Object[] objArrM11671C15 = ViewDataBinding.m11671C(interfaceC8877f, view, 8, C21889B2.f71300g0, C21889B2.f71301h0);
                C21889B2 c21889b2 = new C21889B2(interfaceC8877f, view, (AbstractC22517l8) objArrM11671C15[3], (View) objArrM11671C15[2], (FrameLayout) objArrM11671C15[1], (FastScroller) objArrM11671C15[6], (SafeRecyclerView) objArrM11671C15[5], (SwipeRefreshLayout) objArrM11671C15[4], (Loader) objArrM11671C15[7]);
                c21889b2.f71302f0 = -1L;
                AbstractC22517l8 abstractC22517l8 = c21889b2.f71236X;
                if (abstractC22517l8 != null) {
                    abstractC22517l8.f31024l = c21889b2;
                }
                c21889b2.f71238Z.setTag(null);
                ((ConstraintLayout) objArrM11671C15[0]).setTag(null);
                view.setTag(R.id.dataBinding, c21889b2);
                c21889b2.mo11697x();
                return c21889b2;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static ViewDataBinding m15204c(InterfaceC8877f interfaceC8877f, View view, int i10, Object obj) {
        switch (i10) {
            case 101:
                if (!"layout/content_layout_search2_results_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for content_layout_search2_results is invalid. Received: "));
                }
                Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 3, null, C21923D2.f71462c0);
                C21923D2 c21923d2 = new C21923D2(interfaceC8877f, view, (LinearLayout) objArrM11671C[0], (ViewPager2) objArrM11671C[2], (TabLayout) objArrM11671C[1]);
                c21923d2.f71463b0 = -1L;
                c21923d2.f71403X.setTag(null);
                c21923d2.f71405Z.setTag(null);
                view.setTag(R.id.dataBinding, c21923d2);
                c21923d2.mo11697x();
                return c21923d2;
            case 102:
                if (!"layout/cover_expression_holder_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for cover_expression_holder is invalid. Received: "));
                }
                Object[] objArrM11671C2 = ViewDataBinding.m11671C(interfaceC8877f, view, 7, null, C21957F2.f71614l0);
                C21957F2 c21957f2 = new C21957F2(interfaceC8877f, view, (ImageView) objArrM11671C2[3], (ConstraintLayout) objArrM11671C2[5], (View) objArrM11671C2[2], (CardView) objArrM11671C2[0], (ComposeView) objArrM11671C2[6], (CustomImageView) objArrM11671C2[1], (CustomTextView) objArrM11671C2[4]);
                c21957f2.f71615k0 = -1L;
                c21957f2.f71544X.setTag(null);
                c21957f2.f71546Z.setTag(null);
                c21957f2.f71547a0.setTag(null);
                c21957f2.f71549c0.setTag(null);
                c21957f2.f71550d0.setTag(null);
                view.setTag(R.id.dataBinding, c21957f2);
                c21957f2.mo11697x();
                return c21957f2;
            case 103:
                if (!"layout/credits_lyrics_button_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for credits_lyrics_button is invalid. Received: "));
                }
                Object[] objArrM11671C3 = ViewDataBinding.m11671C(interfaceC8877f, view, 4, null, C21991H2.f71777Z);
                LinearLayout linearLayout = (LinearLayout) objArrM11671C3[0];
                C21991H2 c21991h2 = new C21991H2(interfaceC8877f, view, linearLayout);
                c21991h2.f71778Y = -1L;
                c21991h2.f71695X.setTag(null);
                view.setTag(R.id.dataBinding, c21991h2);
                c21991h2.mo11697x();
                return c21991h2;
            case 104:
                if (!"layout/credits_section_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for credits_section is invalid. Received: "));
                }
                Object[] objArrM11671C4 = ViewDataBinding.m11671C(interfaceC8877f, view, 3, null, null);
                C22025J2 c22025j2 = new C22025J2(interfaceC8877f, view, (LinearLayout) objArrM11671C4[0], (LinearLayout) objArrM11671C4[2], (CustomTextView) objArrM11671C4[1]);
                c22025j2.f71922c0 = -1L;
                ((LinearLayout) c22025j2.f71850Z).setTag(null);
                ((LinearLayout) c22025j2.f71851a0).setTag(null);
                ((CustomTextView) c22025j2.f71848X).setTag(null);
                view.setTag(R.id.dataBinding, c22025j2);
                c22025j2.mo11697x();
                return c22025j2;
            case 105:
                if (!"layout/credits_section_item_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for credits_section_item is invalid. Received: "));
                }
                Object[] objArrM11671C5 = ViewDataBinding.m11671C(interfaceC8877f, view, 6, null, null);
                C22059L2 c22059l2 = new C22059L2(interfaceC8877f, view, (CustomTextView) objArrM11671C5[3], (CustomTextView) objArrM11671C5[2], (CustomImageView) objArrM11671C5[1], (ImageView) objArrM11671C5[4], (ConstraintLayout) objArrM11671C5[0], (View) objArrM11671C5[5]);
                c22059l2.f72119l0 = -1L;
                c22059l2.f72026X.setTag(null);
                c22059l2.f72027Y.setTag(null);
                c22059l2.f72028Z.setTag(null);
                c22059l2.f72029a0.setTag(null);
                c22059l2.f72030b0.setTag(null);
                c22059l2.f72031c0.setTag(null);
                view.setTag(R.id.dataBinding, c22059l2);
                c22059l2.mo11697x();
                return c22059l2;
            case 106:
                if (!"layout/dialog_quality_disclosure_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for dialog_quality_disclosure is invalid. Received: "));
                }
                Object[] objArrM11671C6 = ViewDataBinding.m11671C(interfaceC8877f, view, 5, null, null);
                C22279Y2 c22279y2 = new C22279Y2(view, (ImageView) objArrM11671C6[1], interfaceC8877f, (CustomTextView) objArrM11671C6[2], (CustomTextView) objArrM11671C6[3], (CustomTextView) objArrM11671C6[4]);
                c22279y2.f73319f0 = -1L;
                c22279y2.f73194X.setTag(null);
                c22279y2.f73195Y.setTag(null);
                c22279y2.f73196Z.setTag(null);
                ((ConstraintLayout) objArrM11671C6[0]).setTag(null);
                c22279y2.f73197a0.setTag(null);
                view.setTag(R.id.dataBinding, c22279y2);
                c22279y2.mo11697x();
                return c22279y2;
            case 107:
                if ("layout/divider_line_0".equals(obj)) {
                    return new C22314a3(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for divider_line is invalid. Received: "));
            case 108:
                if ("layout/download_progress_button_0".equals(obj)) {
                    return new C22350c3(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for download_progress_button is invalid. Received: "));
            case 109:
                if ("layout/downloaded_content_page_0".equals(obj)) {
                    return new C22368d3(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for downloaded_content_page is invalid. Received: "));
            case 110:
                if ("layout/drawer_nav_footer_active_account_monogram_0".equals(obj)) {
                    return new C22404f3(interfaceC8877f, new View[]{view});
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for drawer_nav_footer_active_account_monogram is invalid. Received: "));
            case 111:
                if ("layout/drawer_nav_footer_active_account_profile_image_0".equals(obj)) {
                    return new C22440h3(interfaceC8877f, new View[]{view});
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for drawer_nav_footer_active_account_profile_image is invalid. Received: "));
            case 112:
                if ("layout/drawer_nav_footer_sign_in_0".equals(obj)) {
                    return new C22458i3(interfaceC8877f, new View[]{view});
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for drawer_nav_footer_sign_in is invalid. Received: "));
            case 113:
                if ("layout/drawer_nav_header_0".equals(obj)) {
                    return new C22494k3(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for drawer_nav_header is invalid. Received: "));
            case 114:
                if (!"layout/edit_playlist_artwork_viewpager_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for edit_playlist_artwork_viewpager is invalid. Received: "));
                }
                Object[] objArrM11671C7 = ViewDataBinding.m11671C(interfaceC8877f, view, 3, null, null);
                C22529m3 c22529m3 = new C22529m3(interfaceC8877f, view, (ViewPager2) objArrM11671C7[1], (TabLayout) objArrM11671C7[2], (ConstraintLayout) objArrM11671C7[0]);
                c22529m3.f74648e0 = -1L;
                c22529m3.f74550X.setTag(null);
                c22529m3.f74551Y.setTag(null);
                c22529m3.f74552Z.setTag(null);
                view.setTag(R.id.dataBinding, c22529m3);
                c22529m3.mo11697x();
                return c22529m3;
            case 115:
                if (!"layout/emoji_key_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for emoji_key is invalid. Received: "));
                }
                Object[] objArrM11671C8 = ViewDataBinding.m11671C(interfaceC8877f, view, 3, null, null);
                C22563o3 c22563o3 = new C22563o3(view, (ImageView) objArrM11671C8[2], (ConstraintLayout) objArrM11671C8[0], interfaceC8877f, (CustomTextView) objArrM11671C8[1]);
                c22563o3.f74813c0 = -1L;
                c22563o3.f74738X.setTag(null);
                c22563o3.f74739Y.setTag(null);
                c22563o3.f74740Z.setTag(null);
                c22563o3.m11686h0(view);
                c22563o3.mo11697x();
                return c22563o3;
            case C13449BR.displayTextTitle /* 116 */:
                if (!"layout/emoji_subgroup_title_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for emoji_subgroup_title is invalid. Received: "));
                }
                C22597q3 c22597q3 = new C22597q3(interfaceC8877f, view, (CustomTextView) ViewDataBinding.m11671C(interfaceC8877f, view, 1, null, null)[0]);
                c22597q3.f74951Z = -1L;
                c22597q3.f74884X.setTag(null);
                c22597q3.m11686h0(view);
                c22597q3.mo11697x();
                return c22597q3;
            case C13449BR.downloaded /* 117 */:
                if (!"layout/emojibar_emoji_item_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for emojibar_emoji_item is invalid. Received: "));
                }
                Object[] objArrM11671C9 = ViewDataBinding.m11671C(interfaceC8877f, view, 3, null, null);
                CustomTextView customTextView = (CustomTextView) objArrM11671C9[2];
                ImageView imageView = (ImageView) objArrM11671C9[1];
                C22614r3 c22614r3 = new C22614r3(interfaceC8877f, view, 0);
                c22614r3.f74800X = customTextView;
                c22614r3.f74801Y = imageView;
                c22614r3.f75061b0 = -1L;
                ((CustomTextView) c22614r3.f74800X).setTag(null);
                ((FrameLayout) objArrM11671C9[0]).setTag(null);
                ((ImageView) c22614r3.f74801Y).setTag(null);
                view.setTag(R.id.dataBinding, c22614r3);
                c22614r3.mo11697x();
                return c22614r3;
            case C13449BR.drawableResId /* 118 */:
                if (!"layout/emojicategories_fragment_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for emojicategories_fragment is invalid. Received: "));
                }
                Object[] objArrM11671C10 = ViewDataBinding.m11671C(interfaceC8877f, view, 3, null, C22648t3.f75244a0);
                C22648t3 c22648t3 = new C22648t3(interfaceC8877f, view, (EpoxyRecyclerView) objArrM11671C10[1]);
                c22648t3.f75245Z = -1L;
                ((ConstraintLayout) objArrM11671C10[0]).setTag(null);
                view.setTag(R.id.dataBinding, c22648t3);
                c22648t3.mo11697x();
                return c22648t3;
            case C13449BR.duration /* 119 */:
                if (!"layout/emojikeyboard_layout_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for emojikeyboard_layout is invalid. Received: "));
                }
                Object[] objArrM11671C11 = ViewDataBinding.m11671C(interfaceC8877f, view, 4, null, C22682v3.f75384d0);
                C22682v3 c22682v3 = new C22682v3(interfaceC8877f, view, (ConstraintLayout) objArrM11671C11[0], (CustomSearchView) objArrM11671C11[1], (TabLayout) objArrM11671C11[2], (ViewPager2) objArrM11671C11[3]);
                c22682v3.f75385c0 = -1L;
                c22682v3.f75312X.setTag(null);
                view.setTag(R.id.dataBinding, c22682v3);
                c22682v3.mo11697x();
                return c22682v3;
            case 120:
                if (!"layout/emojikeyboard_search_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for emojikeyboard_search is invalid. Received: "));
                }
                Object[] objArrM11671C12 = ViewDataBinding.m11671C(interfaceC8877f, view, 4, null, C22716x3.f75530a0);
                RecyclerView recyclerView = (RecyclerView) objArrM11671C12[3];
                C22716x3 c22716x3 = new C22716x3(interfaceC8877f, view, recyclerView);
                c22716x3.f75531Z = -1L;
                ((FrameLayout) objArrM11671C12[0]).setTag(null);
                view.setTag(R.id.dataBinding, c22716x3);
                c22716x3.mo11697x();
                return c22716x3;
            case 121:
                if (!"layout/empty_large_list_item_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for empty_large_list_item is invalid. Received: "));
                }
                Object[] objArrM11671C13 = ViewDataBinding.m11671C(interfaceC8877f, view, 2, null, C22733y3.f75619b0);
                C22733y3 c22733y3 = new C22733y3(interfaceC8877f, view, (View) objArrM11671C13[1]);
                c22733y3.f75620a0 = -1L;
                ((LinearLayout) objArrM11671C13[0]).setTag(null);
                view.setTag(R.id.dataBinding, c22733y3);
                c22733y3.mo11697x();
                return c22733y3;
            case 122:
                if (!"layout/empty_layout_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for empty_layout is invalid. Received: "));
                }
                Object[] objArrM11671C14 = ViewDataBinding.m11671C(interfaceC8877f, view, 1, null, null);
                C21873A3 c21873a3 = new C21873A3(interfaceC8877f, view, 1);
                c21873a3.f71244Y = -1L;
                ((Space) objArrM11671C14[0]).setTag(null);
                view.setTag(R.id.dataBinding, c21873a3);
                c21873a3.mo11697x();
                return c21873a3;
            case C13449BR.elapsedTimeFormatted /* 123 */:
                if (!"layout/empty_upnext_message_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for empty_upnext_message is invalid. Received: "));
                }
                Object[] objArrM11671C15 = ViewDataBinding.m11671C(interfaceC8877f, view, 2, null, null);
                C21907C3 c21907c3 = new C21907C3(view, (ConstraintLayout) objArrM11671C15[0], interfaceC8877f, (CustomTextView) objArrM11671C15[1]);
                c21907c3.f71407a0 = -1L;
                c21907c3.f71303X.setTag(null);
                c21907c3.f71304Y.setTag(null);
                view.setTag(R.id.dataBinding, c21907c3);
                c21907c3.mo11697x();
                return c21907c3;
            case 124:
                if (!"layout/entitled_upcoming_badge_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for entitled_upcoming_badge is invalid. Received: "));
                }
                C21941E3 c21941e3 = new C21941E3(interfaceC8877f, view, (CustomTextView) ViewDataBinding.m11671C(interfaceC8877f, view, 1, null, null)[0]);
                c21941e3.f71557Z = -1L;
                c21941e3.f71464X.setTag(null);
                view.setTag(R.id.dataBinding, c21941e3);
                c21941e3.mo11697x();
                return c21941e3;
            case 125:
                if ("layout/episodes_swiping_grid_0".equals(obj)) {
                    return new C21975G3(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for episodes_swiping_grid is invalid. Received: "));
            case 126:
                if ("layout/epoxy_layout_collection_page_footer_0".equals(obj)) {
                    return new C22009I3(interfaceC8877f, new View[]{view});
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for epoxy_layout_collection_page_footer is invalid. Received: "));
            case 127:
                if (!"layout/epoxy_layout_collection_page_header_0".equals(obj)) {
                    if (!"layout-w600dp/epoxy_layout_collection_page_header_0".equals(obj)) {
                        throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for epoxy_layout_collection_page_header is invalid. Received: "));
                    }
                    Object[] objArrM11671C16 = ViewDataBinding.m11671C(interfaceC8877f, view, 21, C22060L3.f72120H0, C22060L3.f72121I0);
                    View view2 = (View) objArrM11671C16[1];
                    AbstractC21932Db abstractC21932Db = (AbstractC21932Db) objArrM11671C16[13];
                    FlexboxLayout flexboxLayout = (FlexboxLayout) objArrM11671C16[7];
                    CustomTextView customTextView2 = (CustomTextView) objArrM11671C16[9];
                    CustomTextView customTextView3 = (CustomTextView) objArrM11671C16[6];
                    CustomTextView customTextView4 = (CustomTextView) objArrM11671C16[8];
                    EditorsTextParagraph editorsTextParagraph = (EditorsTextParagraph) objArrM11671C16[10];
                    CustomImageView customImageView = (CustomImageView) objArrM11671C16[3];
                    CustomTextView customTextView5 = (CustomTextView) objArrM11671C16[5];
                    ConstraintLayout constraintLayout = (ConstraintLayout) objArrM11671C16[0];
                    MaterialCardView materialCardView = (MaterialCardView) objArrM11671C16[2];
                    AbstractC22544n1 abstractC22544n1 = (AbstractC22544n1) objArrM11671C16[15];
                    AbstractC22646t1 abstractC22646t1 = (AbstractC22646t1) objArrM11671C16[14];
                    CustomCheckBox customCheckBox = (CustomCheckBox) objArrM11671C16[11];
                    AbstractC22171Rd abstractC22171Rd = (AbstractC22171Rd) objArrM11671C16[12];
                    C22060L3 c22060l3 = new C22060L3(interfaceC8877f, view, null, view2, abstractC21932Db, null, flexboxLayout, customTextView2, customTextView3, customTextView4, editorsTextParagraph, customImageView, customTextView5, constraintLayout, null, materialCardView, abstractC22544n1, abstractC22646t1, customCheckBox, abstractC22171Rd, (TextureView) objArrM11671C16[4]);
                    c22060l3.f72122G0 = -1L;
                    c22060l3.f71930Y.setTag(null);
                    AbstractC21932Db abstractC21932Db2 = c22060l3.f71931Z;
                    if (abstractC21932Db2 != null) {
                        abstractC21932Db2.f31024l = c22060l3;
                    }
                    c22060l3.f71933b0.setTag(null);
                    c22060l3.f71934c0.setTag(null);
                    c22060l3.f71935d0.setTag(null);
                    c22060l3.f71936e0.setTag(null);
                    c22060l3.f71937f0.setTag(null);
                    c22060l3.f71938g0.setTag(null);
                    c22060l3.f71939h0.setTag(null);
                    c22060l3.f71940i0.setTag(null);
                    c22060l3.f71942k0.setTag(null);
                    AbstractC22544n1 abstractC22544n2 = c22060l3.f71943l0;
                    if (abstractC22544n2 != null) {
                        abstractC22544n2.f31024l = c22060l3;
                    }
                    AbstractC22646t1 abstractC22646t2 = c22060l3.f71944m0;
                    if (abstractC22646t2 != null) {
                        abstractC22646t2.f31024l = c22060l3;
                    }
                    c22060l3.f71945n0.setTag(null);
                    AbstractC22171Rd abstractC22171Rd2 = c22060l3.f71946o0;
                    if (abstractC22171Rd2 != null) {
                        abstractC22171Rd2.f31024l = c22060l3;
                    }
                    c22060l3.f71947p0.setTag(null);
                    view.setTag(R.id.dataBinding, c22060l3);
                    c22060l3.mo11697x();
                    return c22060l3;
                }
                Object[] objArrM11671C17 = ViewDataBinding.m11671C(interfaceC8877f, view, 26, C22043K3.f72040H0, C22043K3.f72041I0);
                View view3 = (View) objArrM11671C17[1];
                View view4 = (View) objArrM11671C17[2];
                AbstractC21932Db abstractC21932Db3 = (AbstractC21932Db) objArrM11671C17[16];
                CustomTextView customTextView6 = (CustomTextView) objArrM11671C17[9];
                FlexboxLayout flexboxLayout2 = (FlexboxLayout) objArrM11671C17[8];
                CustomTextView customTextView7 = (CustomTextView) objArrM11671C17[11];
                CustomTextView customTextView8 = (CustomTextView) objArrM11671C17[7];
                CustomTextView customTextView9 = (CustomTextView) objArrM11671C17[10];
                EditorsTextParagraph editorsTextParagraph2 = (EditorsTextParagraph) objArrM11671C17[12];
                CustomImageView customImageView2 = (CustomImageView) objArrM11671C17[4];
                CustomTextView customTextView10 = (CustomTextView) objArrM11671C17[6];
                ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrM11671C17[0];
                View view5 = (View) objArrM11671C17[14];
                MaterialCardView materialCardView2 = (MaterialCardView) objArrM11671C17[3];
                AbstractC22544n1 abstractC22544n3 = (AbstractC22544n1) objArrM11671C17[18];
                AbstractC22646t1 abstractC22646t3 = (AbstractC22646t1) objArrM11671C17[17];
                CustomCheckBox customCheckBox2 = (CustomCheckBox) objArrM11671C17[13];
                AbstractC22171Rd abstractC22171Rd3 = (AbstractC22171Rd) objArrM11671C17[15];
                C22043K3 c22043k3 = new C22043K3(interfaceC8877f, view, view3, view4, abstractC21932Db3, customTextView6, flexboxLayout2, customTextView7, customTextView8, customTextView9, editorsTextParagraph2, customImageView2, customTextView10, constraintLayout2, view5, materialCardView2, abstractC22544n3, abstractC22646t3, customCheckBox2, abstractC22171Rd3, (TextureView) objArrM11671C17[5]);
                c22043k3.f72042G0 = -1L;
                c22043k3.f71929X.setTag(null);
                c22043k3.f71930Y.setTag(null);
                AbstractC21932Db abstractC21932Db4 = c22043k3.f71931Z;
                if (abstractC21932Db4 != null) {
                    abstractC21932Db4.f31024l = c22043k3;
                }
                c22043k3.f71932a0.setTag(null);
                c22043k3.f71933b0.setTag(null);
                c22043k3.f71934c0.setTag(null);
                c22043k3.f71935d0.setTag(null);
                c22043k3.f71936e0.setTag(null);
                c22043k3.f71937f0.setTag(null);
                c22043k3.f71938g0.setTag(null);
                c22043k3.f71939h0.setTag(null);
                c22043k3.f71940i0.setTag(null);
                c22043k3.f71941j0.setTag(null);
                c22043k3.f71942k0.setTag(null);
                AbstractC22544n1 abstractC22544n4 = c22043k3.f71943l0;
                if (abstractC22544n4 != null) {
                    abstractC22544n4.f31024l = c22043k3;
                }
                AbstractC22646t1 abstractC22646t4 = c22043k3.f71944m0;
                if (abstractC22646t4 != null) {
                    abstractC22646t4.f31024l = c22043k3;
                }
                c22043k3.f71945n0.setTag(null);
                AbstractC22171Rd abstractC22171Rd4 = c22043k3.f71946o0;
                if (abstractC22171Rd4 != null) {
                    abstractC22171Rd4.f31024l = c22043k3;
                }
                c22043k3.f71947p0.setTag(null);
                view.setTag(R.id.dataBinding, c22043k3);
                c22043k3.mo11697x();
                return c22043k3;
            case 128:
                if (!"layout/epoxy_layout_collection_page_uber_header_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for epoxy_layout_collection_page_uber_header is invalid. Received: "));
                }
                Object[] objArrM11671C18 = ViewDataBinding.m11671C(interfaceC8877f, view, 25, C22094N3.f72328K0, C22094N3.f72329L0);
                AbstractC21932Db abstractC21932Db5 = (AbstractC21932Db) objArrM11671C18[15];
                CustomTextView customTextView11 = (CustomTextView) objArrM11671C18[9];
                FlexboxLayout flexboxLayout3 = (FlexboxLayout) objArrM11671C18[8];
                CustomTextView customTextView12 = (CustomTextView) objArrM11671C18[11];
                CustomTextView customTextView13 = (CustomTextView) objArrM11671C18[7];
                CustomTextView customTextView14 = (CustomTextView) objArrM11671C18[10];
                EditorsTextParagraph editorsTextParagraph3 = (EditorsTextParagraph) objArrM11671C18[12];
                CustomImageView customImageView3 = (CustomImageView) objArrM11671C18[3];
                CustomTextView customTextView15 = (CustomTextView) objArrM11671C18[6];
                ConstraintLayout constraintLayout3 = (ConstraintLayout) objArrM11671C18[0];
                View view6 = (View) objArrM11671C18[13];
                View view7 = (View) objArrM11671C18[2];
                View view8 = (View) objArrM11671C18[5];
                Space space = (Space) objArrM11671C18[1];
                View view9 = (View) objArrM11671C18[22];
                TextureView textureView = (TextureView) objArrM11671C18[4];
                AbstractC22544n1 abstractC22544n5 = (AbstractC22544n1) objArrM11671C18[17];
                AbstractC22646t1 abstractC22646t5 = (AbstractC22646t1) objArrM11671C18[16];
                CustomCheckBox customCheckBox3 = (CustomCheckBox) objArrM11671C18[14];
                C22094N3 c22094n3 = new C22094N3(interfaceC8877f, view, abstractC21932Db5, customTextView11, flexboxLayout3, customTextView12, customTextView13, customTextView14, editorsTextParagraph3, customImageView3, customTextView15, constraintLayout3, view6, view7, view8, space, view9, textureView, abstractC22544n5, abstractC22646t5, customCheckBox3);
                c22094n3.f72330J0 = -1L;
                AbstractC21932Db abstractC21932Db6 = c22094n3.f72190X;
                if (abstractC21932Db6 != null) {
                    abstractC21932Db6.f31024l = c22094n3;
                }
                c22094n3.f72191Y.setTag(null);
                c22094n3.f72192Z.setTag(null);
                c22094n3.f72193a0.setTag(null);
                c22094n3.f72194b0.setTag(null);
                c22094n3.f72195c0.setTag(null);
                c22094n3.f72196d0.setTag(null);
                c22094n3.f72197e0.setTag(null);
                c22094n3.f72198f0.setTag(null);
                c22094n3.f72199g0.setTag(null);
                c22094n3.f72200h0.setTag(null);
                c22094n3.f72201i0.setTag(null);
                c22094n3.f72202j0.setTag(null);
                c22094n3.f72203k0.setTag(null);
                c22094n3.f72205m0.setTag(null);
                AbstractC22544n1 abstractC22544n6 = c22094n3.f72206n0;
                if (abstractC22544n6 != null) {
                    abstractC22544n6.f31024l = c22094n3;
                }
                AbstractC22646t1 abstractC22646t6 = c22094n3.f72207o0;
                if (abstractC22646t6 != null) {
                    abstractC22646t6.f31024l = c22094n3;
                }
                c22094n3.f72208p0.setTag(null);
                view.setTag(R.id.dataBinding, c22094n3);
                c22094n3.mo11697x();
                return c22094n3;
            case 129:
                if ("layout/epoxy_layout_small_list_f_item_0".equals(obj)) {
                    return new C22128P3(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for epoxy_layout_small_list_f_item is invalid. Received: "));
            case 130:
                if ("layout/epoxy_link_block_multiroom_0".equals(obj)) {
                    return new C22161R3(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for epoxy_link_block_multiroom is invalid. Received: "));
            case 131:
                if (!"layout/epoxy_recyclerview_layout_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for epoxy_recyclerview_layout is invalid. Received: "));
                }
                C22195T3 c22195t3 = new C22195T3(interfaceC8877f, view, (EpoxyRecyclerView) ViewDataBinding.m11671C(interfaceC8877f, view, 1, null, null)[0]);
                c22195t3.f72874Z = -1L;
                c22195t3.f72777X.setTag(null);
                view.setTag(R.id.dataBinding, c22195t3);
                c22195t3.mo11697x();
                return c22195t3;
            case 132:
                if ("layout/error_page_0".equals(obj)) {
                    return new C22229V3(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for error_page is invalid. Received: "));
            case C13449BR.errorMode /* 133 */:
                if (!"layout/family_member_details_fragment_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for family_member_details_fragment is invalid. Received: "));
                }
                Object[] objArrM11671C19 = ViewDataBinding.m11671C(interfaceC8877f, view, 5, null, C22246W3.f73125Z);
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) objArrM11671C19[0];
                C22246W3 c22246w3 = new C22246W3(interfaceC8877f, view, coordinatorLayout);
                c22246w3.f73126Y = -1L;
                c22246w3.f74637X.setTag(null);
                view.setTag(R.id.dataBinding, c22246w3);
                c22246w3.mo11697x();
                return c22246w3;
            case 134:
                if (!"layout/favorite_container_empty_message_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for favorite_container_empty_message is invalid. Received: "));
                }
                Object[] objArrM11671C20 = ViewDataBinding.m11671C(interfaceC8877f, view, 3, null, null);
                C22280Y3 c22280y3 = new C22280Y3(interfaceC8877f, view, (CustomTextView) objArrM11671C20[2], (CustomTextView) objArrM11671C20[1]);
                c22280y3.f73320b0 = -1L;
                c22280y3.f73202X.setTag(null);
                c22280y3.f73203Y.setTag(null);
                ((LinearLayout) objArrM11671C20[0]).setTag(null);
                view.setTag(R.id.dataBinding, c22280y3);
                c22280y3.mo11697x();
                return c22280y3;
            case 135:
                if ("layout/feature_b_0".equals(obj)) {
                    return new C22297Z3(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for feature_b is invalid. Received: "));
            case C13449BR.explanation /* 136 */:
                if ("layout/feature_b_vertical_0".equals(obj)) {
                    return new C22315a4(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for feature_b_vertical is invalid. Received: "));
            case C13449BR.explicit /* 137 */:
                if ("layout/feature_j_0".equals(obj)) {
                    return new C22333b4(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for feature_j is invalid. Received: "));
            case 138:
                if ("layout/feature_list_b_0".equals(obj)) {
                    return new C22369d4(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for feature_list_b is invalid. Received: "));
            case C13449BR.extendGradientColor /* 139 */:
                if (!"layout/fragment_account_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for fragment_account is invalid. Received: "));
                }
                Object[] objArrM11671C21 = ViewDataBinding.m11671C(interfaceC8877f, view, 5, null, C22387e4.f73934Y);
                C22387e4 c22387e4 = new C22387e4(interfaceC8877f, view, 0);
                c22387e4.f73935X = -1L;
                ((FrameLayout) objArrM11671C21[0]).setTag(null);
                view.setTag(R.id.dataBinding, c22387e4);
                c22387e4.mo11697x();
                return c22387e4;
            case 140:
                if (!"layout/fragment_amplify_code_loading_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for fragment_amplify_code_loading is invalid. Received: "));
                }
                Object[] objArrM11671C22 = ViewDataBinding.m11671C(interfaceC8877f, view, 6, null, C22423g4.f74122c0);
                C22423g4 c22423g4 = new C22423g4(view, (ConstraintLayout) objArrM11671C22[0], interfaceC8877f, (CustomTextView) objArrM11671C22[1]);
                c22423g4.f74123b0 = -1L;
                c22423g4.f74015Y.setTag(null);
                view.setTag(R.id.dataBinding, c22423g4);
                c22423g4.mo11697x();
                return c22423g4;
            case 141:
                if (!"layout/fragment_amplify_code_loading_with_code_input_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for fragment_amplify_code_loading_with_code_input is invalid. Received: "));
                }
                Object[] objArrM11671C23 = ViewDataBinding.m11671C(interfaceC8877f, view, 9, null, C22459i4.f74290f0);
                C22459i4 c22459i4 = new C22459i4(interfaceC8877f, view, (ImageView) objArrM11671C23[2], (View) objArrM11671C23[1], (CustomTextButton) objArrM11671C23[8], (CustomEditText) objArrM11671C23[7], (ConstraintLayout) objArrM11671C23[0]);
                c22459i4.f74291e0 = -1L;
                c22459i4.f74226b0.setTag(null);
                view.setTag(R.id.dataBinding, c22459i4);
                c22459i4.mo11697x();
                return c22459i4;
            case 142:
                if ("layout/fragment_amplify_dialog_error_0".equals(obj)) {
                    return new C22495k4(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for fragment_amplify_dialog_error is invalid. Received: "));
            case 143:
                if (!"layout/fragment_amplify_redeem_code_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for fragment_amplify_redeem_code is invalid. Received: "));
                }
                Object[] objArrM11671C24 = ViewDataBinding.m11671C(interfaceC8877f, view, 5, C22530m4.f74649e0, C22530m4.f74650f0);
                C22530m4 c22530m4 = new C22530m4(interfaceC8877f, view, (Loader) objArrM11671C24[4], (AbstractC22441h4) objArrM11671C24[2], (AbstractC22477j4) objArrM11671C24[3], (AbstractC22405f4) objArrM11671C24[1]);
                c22530m4.f74651d0 = -1L;
                AbstractC22441h4 abstractC22441h4 = c22530m4.f74558Y;
                if (abstractC22441h4 != null) {
                    abstractC22441h4.f31024l = c22530m4;
                }
                AbstractC22477j4 abstractC22477j4 = c22530m4.f74559Z;
                if (abstractC22477j4 != null) {
                    abstractC22477j4.f31024l = c22530m4;
                }
                ((ConstraintLayout) objArrM11671C24[0]).setTag(null);
                AbstractC22405f4 abstractC22405f4 = c22530m4.f74560a0;
                if (abstractC22405f4 != null) {
                    abstractC22405f4.f31024l = c22530m4;
                }
                view.setTag(R.id.dataBinding, c22530m4);
                c22530m4.mo11697x();
                return c22530m4;
            case 144:
                if ("layout/fragment_base_media_api_room_0".equals(obj)) {
                    return new C22564o4(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for fragment_base_media_api_room is invalid. Received: "));
            case C13449BR.footerAction /* 145 */:
                if (!"layout/fragment_base_show_library_details_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for fragment_base_show_library_details is invalid. Received: "));
                }
                Object[] objArrM11671C25 = ViewDataBinding.m11671C(interfaceC8877f, view, 4, null, C22581p4.f74886Z);
                C22581p4 c22581p4 = new C22581p4(interfaceC8877f, view, (LinearLayout) objArrM11671C25[0]);
                c22581p4.f74887Y = -1L;
                c22581p4.f73181X.setTag(null);
                view.setTag(R.id.dataBinding, c22581p4);
                c22581p4.mo11697x();
                return c22581p4;
            case C13449BR.footnote /* 146 */:
                if (!"layout/fragment_dialog_host_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for fragment_dialog_host is invalid. Received: "));
                }
                Object[] objArrM11671C26 = ViewDataBinding.m11671C(interfaceC8877f, view, 9, null, C22615r4.f75062m0);
                ConstraintLayout constraintLayout4 = (ConstraintLayout) objArrM11671C26[4];
                ImageView imageView2 = (ImageView) objArrM11671C26[7];
                ImageView imageView3 = (ImageView) objArrM11671C26[6];
                CustomTextView customTextView16 = (CustomTextView) objArrM11671C26[5];
                ConstraintLayout constraintLayout5 = (ConstraintLayout) objArrM11671C26[0];
                C22615r4 c22615r4 = new C22615r4(interfaceC8877f, view, constraintLayout4, imageView2, imageView3, customTextView16, constraintLayout5, (ImageView) objArrM11671C26[2], (ImageView) objArrM11671C26[3], (CustomTextView) objArrM11671C26[1]);
                c22615r4.f75063l0 = -1L;
                c22615r4.f74952X.setTag(null);
                c22615r4.f74954Z.setTag(null);
                c22615r4.f74955a0.setTag(null);
                c22615r4.f74956b0.setTag(null);
                c22615r4.f74957c0.setTag(null);
                c22615r4.f74958d0.setTag(null);
                c22615r4.f74959e0.setTag(null);
                view.setTag(R.id.dataBinding, c22615r4);
                c22615r4.mo11697x();
                return c22615r4;
            case C13449BR.forceLyricsButtonEnabled /* 147 */:
                if ("layout/fragment_downloading_0".equals(obj)) {
                    return new C22632s4(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for fragment_downloading is invalid. Received: "));
            case C13449BR.foregroundDrawable /* 148 */:
                if (!"layout/fragment_edit_playlist_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for fragment_edit_playlist is invalid. Received: "));
                }
                Object[] objArrM11671C27 = ViewDataBinding.m11671C(interfaceC8877f, view, 3, C22666u4.f75316b0, C22666u4.f75317c0);
                C22666u4 c22666u4 = new C22666u4(interfaceC8877f, view, (FrameLayout) objArrM11671C27[0], (AbstractC22241Vf) objArrM11671C27[1], (ExclusiveViewPoolEpoxyRecyclerView) objArrM11671C27[2]);
                c22666u4.f75318a0 = -1L;
                c22666u4.f75246X.setTag(null);
                AbstractC22241Vf abstractC22241Vf = c22666u4.f75247Y;
                if (abstractC22241Vf != null) {
                    abstractC22241Vf.f31024l = c22666u4;
                }
                view.setTag(R.id.dataBinding, c22666u4);
                c22666u4.mo11697x();
                return c22666u4;
            case C13449BR.frequencyTxt /* 149 */:
                if (!"layout/fragment_edit_profile_settings_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for fragment_edit_profile_settings is invalid. Received: "));
                }
                Object[] objArrM11671C28 = ViewDataBinding.m11671C(interfaceC8877f, view, 8, null, C22683v4.f75386d0);
                CustomTextButton customTextButton = (CustomTextButton) objArrM11671C28[1];
                C8889p c8889p = new C8889p((ViewStub) objArrM11671C28[5]);
                C22683v4 c22683v4 = new C22683v4(interfaceC8877f, view, customTextButton, c8889p, (CustomTextView) objArrM11671C28[2]);
                c22683v4.f75387c0 = -1L;
                ((CustomTextButton) c22683v4.f71850Z).setTag(null);
                ((C8889p) c22683v4.f71851a0).f31052e = c22683v4;
                ((CustomTextView) c22683v4.f71848X).setTag(null);
                ((ScrollView) objArrM11671C28[0]).setTag(null);
                view.setTag(R.id.dataBinding, c22683v4);
                c22683v4.mo11697x();
                return c22683v4;
            case C13449BR.friendsSetting /* 150 */:
                if ("layout/fragment_global_search_0".equals(obj)) {
                    Object[] objArrM11671C29 = ViewDataBinding.m11671C(interfaceC8877f, view, 4, C22717x4.f75532d0, C22717x4.f75533e0);
                    LinearLayout linearLayout2 = (LinearLayout) objArrM11671C29[0];
                    C22717x4 c22717x4 = new C22717x4(interfaceC8877f, view, linearLayout2, (AbstractC22521lc) objArrM11671C29[1]);
                    c22717x4.f75534c0 = -1L;
                    c22717x4.f75445X.setTag(null);
                    AbstractC22521lc abstractC22521lc = c22717x4.f75446Y;
                    if (abstractC22521lc != null) {
                        abstractC22521lc.f31024l = c22717x4;
                    }
                    view.setTag(R.id.dataBinding, c22717x4);
                    c22717x4.mo11697x();
                    return c22717x4;
                }
                if (!"layout-sw600dp/fragment_global_search_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for fragment_global_search is invalid. Received: "));
                }
                Object[] objArrM11671C30 = ViewDataBinding.m11671C(interfaceC8877f, view, 4, C22734y4.f75621d0, C22734y4.f75622e0);
                LinearLayout linearLayout3 = (LinearLayout) objArrM11671C30[0];
                C22734y4 c22734y4 = new C22734y4(interfaceC8877f, view, linearLayout3, (AbstractC22521lc) objArrM11671C30[1]);
                c22734y4.f75623c0 = -1L;
                c22734y4.f75445X.setTag(null);
                AbstractC22521lc abstractC22521lc2 = c22734y4.f75446Y;
                if (abstractC22521lc2 != null) {
                    abstractC22521lc2.f31024l = c22734y4;
                }
                view.setTag(R.id.dataBinding, c22734y4);
                c22734y4.mo11697x();
                return c22734y4;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static ViewDataBinding m15205d(InterfaceC8877f interfaceC8877f, View view, int i10, Object obj) {
        switch (i10) {
            case C13449BR.fullName /* 151 */:
                if (!"layout/fragment_grouping_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for fragment_grouping is invalid. Received: "));
                }
                Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 5, C21874A4.f71245d0, C21874A4.f71246e0);
                C21874A4 c21874a4 = new C21874A4(interfaceC8877f, view, (BlurTarget) objArrM11671C[2], (ComposeView) objArrM11671C[4], (FrameLayout) objArrM11671C[0], (ScrollInterceptingEpoxyRecyclerView) objArrM11671C[3], (AbstractC22241Vf) objArrM11671C[1]);
                c21874a4.f71247c0 = -1L;
                c21874a4.f75734Z.setTag(null);
                AbstractC22241Vf abstractC22241Vf = c21874a4.f75736b0;
                if (abstractC22241Vf != null) {
                    abstractC22241Vf.f31024l = c21874a4;
                }
                view.setTag(R.id.dataBinding, c21874a4);
                c21874a4.mo11697x();
                return c21874a4;
            case C13449BR.genre /* 152 */:
                if ("layout/fragment_landing_search_0".equals(obj)) {
                    return new C21908C4(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for fragment_landing_search is invalid. Received: "));
            case C13449BR.gradientColorOverride /* 153 */:
                if (!"layout/fragment_library_edit_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for fragment_library_edit is invalid. Received: "));
                }
                Object[] objArrM11671C2 = ViewDataBinding.m11671C(interfaceC8877f, view, 2, null, C21942E4.f71558a0);
                C21942E4 c21942e4 = new C21942E4(interfaceC8877f, view, (FrameLayout) objArrM11671C2[0], (ScrollInterceptingEpoxyRecyclerView) objArrM11671C2[1]);
                c21942e4.f71559Z = -1L;
                c21942e4.f71466X.setTag(null);
                view.setTag(R.id.dataBinding, c21942e4);
                c21942e4.mo11697x();
                return c21942e4;
            case C13449BR.hasArtistLink /* 154 */:
                if ("layout/fragment_library_recycler_0".equals(obj)) {
                    return new C21976G4(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for fragment_library_recycler is invalid. Received: "));
            case C13449BR.hasCollab /* 155 */:
                if ("layout/fragment_library_tabbed_0".equals(obj)) {
                    return new C22010I4(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for fragment_library_tabbed is invalid. Received: "));
            case C13449BR.hasNext /* 156 */:
                if (!"layout/fragment_library_upsell_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for fragment_library_upsell is invalid. Received: "));
                }
                Object[] objArrM11671C3 = ViewDataBinding.m11671C(interfaceC8877f, view, 2, null, C22044K4.f72043a0);
                C22044K4 c22044k4 = new C22044K4(interfaceC8877f, view, (FrameLayout) objArrM11671C3[0], (ScrollInterceptingEpoxyRecyclerView) objArrM11671C3[1]);
                c22044k4.f72044Z = -1L;
                c22044k4.f71958X.setTag(null);
                view.setTag(R.id.dataBinding, c22044k4);
                c22044k4.mo11697x();
                return c22044k4;
            case C13449BR.hasOwnerRequestedToFollow /* 157 */:
                if ("layout/fragment_listen_now_0".equals(obj)) {
                    return new C22078M4(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for fragment_listen_now is invalid. Received: "));
            case C13449BR.hasPrevious /* 158 */:
                if (!"layout/fragment_manage_collaborators_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for fragment_manage_collaborators is invalid. Received: "));
                }
                Object[] objArrM11671C4 = ViewDataBinding.m11671C(interfaceC8877f, view, 8, null, C22112O4.f72423h0);
                C22112O4 c22112o4 = new C22112O4(interfaceC8877f, view, (BlurTarget) objArrM11671C4[3], (ImageView) objArrM11671C4[4], (View) objArrM11671C4[2], (ComposeView) objArrM11671C4[6], (Loader) objArrM11671C4[7], (AutosizeTextView) objArrM11671C4[1], (FrameLayout) objArrM11671C4[0], (ExclusiveViewPoolEpoxyRecyclerView) objArrM11671C4[5]);
                c22112o4.f72424g0 = -1L;
                c22112o4.f72333Z.setTag(null);
                c22112o4.f72336c0.setTag(null);
                c22112o4.f72337d0.setTag(null);
                view.setTag(R.id.dataBinding, c22112o4);
                c22112o4.mo11697x();
                return c22112o4;
            case C13449BR.hasProfile /* 159 */:
                if ("layout/fragment_manage_download_content_0".equals(obj)) {
                    return new C22129P4(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for fragment_manage_download_content is invalid. Received: "));
            case C13449BR.hasVariation /* 160 */:
                if ("layout/fragment_music_content_0".equals(obj)) {
                    Object[] objArrM11671C5 = ViewDataBinding.m11671C(interfaceC8877f, view, 9, null, C22162R4.f72697m0);
                    BlurTarget blurTarget = (BlurTarget) objArrM11671C5[4];
                    BlurView blurView = (BlurView) objArrM11671C5[2];
                    BottomNavigationView bottomNavigationView = (BottomNavigationView) objArrM11671C5[3];
                    ConstraintLayout constraintLayout = (ConstraintLayout) objArrM11671C5[0];
                    BlurView blurView2 = (BlurView) objArrM11671C5[1];
                    CoordinatorLayout coordinatorLayout = (CoordinatorLayout) objArrM11671C5[7];
                    FragmentContainerView fragmentContainerView = (FragmentContainerView) objArrM11671C5[8];
                    C22162R4 c22162r4 = new C22162R4(interfaceC8877f, view, blurTarget, blurView, bottomNavigationView, constraintLayout, blurView2, coordinatorLayout, fragmentContainerView, (ComposeView) objArrM11671C5[6], null, null);
                    c22162r4.f72698l0 = -1L;
                    c22162r4.f72574Y.setTag(null);
                    c22162r4.f72575Z.setTag(null);
                    c22162r4.f72576a0.setTag(null);
                    c22162r4.f72577b0.setTag(null);
                    view.setTag(R.id.dataBinding, c22162r4);
                    c22162r4.mo11697x();
                    return c22162r4;
                }
                if (!"layout-w600dp/fragment_music_content_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for fragment_music_content is invalid. Received: "));
                }
                Object[] objArrM11671C6 = ViewDataBinding.m11671C(interfaceC8877f, view, 9, null, C22179S4.f72778m0);
                BlurTarget blurTarget2 = (BlurTarget) objArrM11671C6[4];
                ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrM11671C6[0];
                BlurView blurView3 = (BlurView) objArrM11671C6[2];
                CoordinatorLayout coordinatorLayout2 = (CoordinatorLayout) objArrM11671C6[7];
                FragmentContainerView fragmentContainerView2 = (FragmentContainerView) objArrM11671C6[8];
                C22179S4 c22179s4 = new C22179S4(interfaceC8877f, view, blurTarget2, null, null, constraintLayout2, blurView3, coordinatorLayout2, fragmentContainerView2, (ComposeView) objArrM11671C6[6], (BlurView) objArrM11671C6[1], (ComposeView) objArrM11671C6[3]);
                c22179s4.f72779l0 = -1L;
                c22179s4.f72576a0.setTag(null);
                c22179s4.f72577b0.setTag(null);
                c22179s4.f72581f0.setTag(null);
                c22179s4.f72582g0.setTag(null);
                view.setTag(R.id.dataBinding, c22179s4);
                c22179s4.mo11697x();
                return c22179s4;
            case C13449BR.height /* 161 */:
                if (!"layout/fragment_nav_host_container_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for fragment_nav_host_container is invalid. Received: "));
                }
                Object[] objArrM11671C7 = ViewDataBinding.m11671C(interfaceC8877f, view, 2, null, C22213U4.f72938Z);
                FrameLayout frameLayout = (FrameLayout) objArrM11671C7[0];
                C22213U4 c22213u4 = new C22213U4(interfaceC8877f, view, frameLayout);
                c22213u4.f72939Y = -1L;
                c22213u4.f72875X.setTag(null);
                view.setTag(R.id.dataBinding, c22213u4);
                c22213u4.mo11697x();
                return c22213u4;
            case C13449BR.heroArtwork /* 162 */:
                if ("layout/fragment_notifications_settings_0".equals(obj)) {
                    return new C22247W4(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for fragment_notifications_settings is invalid. Received: "));
            case C13449BR.heroBGColor /* 163 */:
                if ("layout/fragment_player_lyrics_sheet_0".equals(obj)) {
                    return new C22281Y4(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for fragment_player_lyrics_sheet is invalid. Received: "));
            case C13449BR.heroImageUrl /* 164 */:
                if (!"layout/fragment_player_main_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for fragment_player_main is invalid. Received: "));
                }
                Object[] objArrM11671C8 = ViewDataBinding.m11671C(interfaceC8877f, view, 11, C22316a5.f73527o0, C22316a5.f73528p0);
                C22316a5 c22316a5 = new C22316a5(interfaceC8877f, view, (LyricsBackgroundLayerView) objArrM11671C8[9], (Guideline) objArrM11671C8[10], (Guideline) objArrM11671C8[2], (AbstractC22235V9) objArrM11671C8[8], (AbstractC22275Xf) objArrM11671C8[6], (AbstractC22275Xf) objArrM11671C8[7], (ViewSwitcher) objArrM11671C8[3], (View) objArrM11671C8[5], (FrameLayout) objArrM11671C8[4], (ConstraintLayout) objArrM11671C8[1]);
                c22316a5.f73529n0 = -1L;
                c22316a5.f73397Z.setTag(null);
                ((RelativeLayout) objArrM11671C8[0]).setTag(null);
                AbstractC22235V9 abstractC22235V9 = c22316a5.f73398a0;
                if (abstractC22235V9 != null) {
                    abstractC22235V9.f31024l = c22316a5;
                }
                AbstractC22275Xf abstractC22275Xf = c22316a5.f73399b0;
                if (abstractC22275Xf != null) {
                    abstractC22275Xf.f31024l = c22316a5;
                }
                AbstractC22275Xf abstractC22275Xf2 = c22316a5.f73400c0;
                if (abstractC22275Xf2 != null) {
                    abstractC22275Xf2.f31024l = c22316a5;
                }
                c22316a5.f73401d0.setTag(null);
                c22316a5.f73402e0.setTag(null);
                c22316a5.f73403f0.setTag(null);
                c22316a5.f73404g0.setTag(null);
                view.setTag(R.id.dataBinding, c22316a5);
                c22316a5.mo11697x();
                return c22316a5;
            case C13449BR.heroOverlayDesc /* 165 */:
                if ("layout/fragment_player_queue_sheet_0".equals(obj)) {
                    return new C22352c5(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for fragment_player_queue_sheet is invalid. Received: "));
            case C13449BR.heroOverlayTitle /* 166 */:
                if (!"layout/fragment_popup_dynamic_content_layout_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for fragment_popup_dynamic_content_layout is invalid. Received: "));
                }
                Object[] objArrM11671C9 = ViewDataBinding.m11671C(interfaceC8877f, view, 13, null, C22388e5.f73936p0);
                ImageView imageView = (ImageView) objArrM11671C9[8];
                LinearLayout linearLayout = (LinearLayout) objArrM11671C9[11];
                FrameLayout frameLayout2 = (FrameLayout) objArrM11671C9[0];
                CustomTextButton customTextButton = (CustomTextButton) objArrM11671C9[5];
                C8889p c8889p = new C8889p((ViewStub) objArrM11671C9[9]);
                C22388e5 c22388e5 = new C22388e5(interfaceC8877f, view, imageView, linearLayout, frameLayout2, customTextButton, c8889p, (CustomTextView) objArrM11671C9[6], new C8889p((ViewStub) objArrM11671C9[10]), (CustomTextView) objArrM11671C9[3], (CustomTextView) objArrM11671C9[2], (ImageView) objArrM11671C9[1], (CustomTextView) objArrM11671C9[4]);
                c22388e5.f73937o0 = -1L;
                c22388e5.f73829Z.setTag(null);
                c22388e5.f73830a0.setTag(null);
                c22388e5.f73831b0.f31052e = c22388e5;
                c22388e5.f73832c0.setTag(null);
                c22388e5.f73833d0.f31052e = c22388e5;
                c22388e5.f73834e0.setTag(null);
                c22388e5.f73835f0.setTag(null);
                c22388e5.f73836g0.setTag(null);
                c22388e5.f73837h0.setTag(null);
                view.setTag(R.id.dataBinding, c22388e5);
                c22388e5.mo11697x();
                return c22388e5;
            case C13449BR.hiddenOnSocialProfile /* 167 */:
                if (!"layout/fragment_qrcode_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for fragment_qrcode is invalid. Received: "));
                }
                Object[] objArrM11671C10 = ViewDataBinding.m11671C(interfaceC8877f, view, 5, null, C22424g5.f74124f0);
                C22424g5 c22424g5 = new C22424g5(interfaceC8877f, view, (Loader) objArrM11671C10[4], (ConstraintLayout) objArrM11671C10[0], (CustomImageView) objArrM11671C10[3], (CustomTextView) objArrM11671C10[2], (CustomTextView) objArrM11671C10[1]);
                c22424g5.f74125e0 = -1L;
                c22424g5.f74019Y.setTag(null);
                c22424g5.f74021a0.setTag(null);
                c22424g5.f74022b0.setTag(null);
                view.setTag(R.id.dataBinding, c22424g5);
                c22424g5.mo11697x();
                return c22424g5;
            case C13449BR.hideDescription /* 168 */:
                if ("layout/fragment_radio_0".equals(obj)) {
                    return new C22442h5(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for fragment_radio is invalid. Received: "));
            case C13449BR.hideDivider /* 169 */:
                if (!"layout/fragment_reactions_viewpager_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for fragment_reactions_viewpager is invalid. Received: "));
                }
                Object[] objArrM11671C11 = ViewDataBinding.m11671C(interfaceC8877f, view, 5, null, C22478j5.f74413c0);
                C22478j5 c22478j5 = new C22478j5(interfaceC8877f, view, (EmojiBar) objArrM11671C11[2], (ConstraintLayout) objArrM11671C11[1], (ViewPager2) objArrM11671C11[4], (TabLayout) objArrM11671C11[3]);
                c22478j5.f74414b0 = -1L;
                ((CoordinatorLayout) objArrM11671C11[0]).setTag(null);
                view.setTag(R.id.dataBinding, c22478j5);
                c22478j5.mo11697x();
                return c22478j5;
            case C13449BR.hideEllipse /* 170 */:
                if ("layout/fragment_search_0".equals(obj)) {
                    return new C22548n5(interfaceC8877f, view);
                }
                if ("layout-sw600dp/fragment_search_0".equals(obj)) {
                    return new C22565o5(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for fragment_search is invalid. Received: "));
            case C13449BR.hideEndMargin /* 171 */:
                if ("layout/fragment_search2_view_pager_0".equals(obj)) {
                    return new C22514l5(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for fragment_search2_view_pager is invalid. Received: "));
            case 172:
                if ("layout-sw600dp/fragment_search_library_0".equals(obj)) {
                    return new C22616r5(interfaceC8877f, view);
                }
                if ("layout/fragment_search_library_0".equals(obj)) {
                    return new C22599q5(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for fragment_search_library is invalid. Received: "));
            case C13449BR.hideSchedule /* 173 */:
                if ("layout/fragment_select_playlist_0".equals(obj)) {
                    return new C22650t5(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for fragment_select_playlist is invalid. Received: "));
            case C13449BR.hideSeparator /* 174 */:
                if (!"layout/fragment_share_action_sheet_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for fragment_share_action_sheet is invalid. Received: "));
                }
                Object[] objArrM11671C12 = ViewDataBinding.m11671C(interfaceC8877f, view, 3, null, C22684v5.f75388b0);
                C22684v5 c22684v5 = new C22684v5(interfaceC8877f, view, (CoordinatorLayout) objArrM11671C12[0], (ScrollInterceptingEpoxyRecyclerView) objArrM11671C12[2], (View) objArrM11671C12[1]);
                c22684v5.f75389a0 = -1L;
                c22684v5.f75319X.setTag(null);
                view.setTag(R.id.dataBinding, c22684v5);
                c22684v5.mo11697x();
                return c22684v5;
            case C13449BR.hideSeparatorItemAtPosition /* 175 */:
                if (!"layout/fragment_share_lyrics_action_sheet_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for fragment_share_lyrics_action_sheet is invalid. Received: "));
                }
                Object[] objArrM11671C13 = ViewDataBinding.m11671C(interfaceC8877f, view, 21, null, C22718x5.f75535s0);
                CoordinatorLayout coordinatorLayout3 = (CoordinatorLayout) objArrM11671C13[0];
                FrameLayout frameLayout3 = (FrameLayout) objArrM11671C13[6];
                View view2 = (View) objArrM11671C13[5];
                LyricsBackgroundLayerView lyricsBackgroundLayerView = (LyricsBackgroundLayerView) objArrM11671C13[9];
                CustomTextView customTextView = (CustomTextView) objArrM11671C13[4];
                View view3 = (View) objArrM11671C13[13];
                View view4 = (View) objArrM11671C13[19];
                CustomTextView customTextView2 = (CustomTextView) objArrM11671C13[17];
                View view5 = (View) objArrM11671C13[20];
                ScrollInterceptingEpoxyRecyclerView scrollInterceptingEpoxyRecyclerView = (ScrollInterceptingEpoxyRecyclerView) objArrM11671C13[15];
                MaterialCardView materialCardView = (MaterialCardView) objArrM11671C13[1];
                C22718x5 c22718x5 = new C22718x5(interfaceC8877f, view, coordinatorLayout3, frameLayout3, view2, lyricsBackgroundLayerView, customTextView, view3, view4, customTextView2, view5, scrollInterceptingEpoxyRecyclerView, materialCardView, (CustomTextView) objArrM11671C13[3], (Carousel) objArrM11671C13[16], (EpoxyRecyclerView) objArrM11671C13[18], (PlayerTransitionImageView) objArrM11671C13[2], (View) objArrM11671C13[14]);
                c22718x5.f75536r0 = -1L;
                c22718x5.f75450X.setTag(null);
                c22718x5.f75454b0.setTag(null);
                c22718x5.f75460h0.setTag(null);
                c22718x5.f75461i0.setTag(null);
                c22718x5.f75464l0.setTag(null);
                view.setTag(R.id.dataBinding, c22718x5);
                c22718x5.mo11697x();
                return c22718x5;
            case C13449BR.hideTitle /* 176 */:
                if (!"layout/fragment_shareoption_sheet_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for fragment_shareoption_sheet is invalid. Received: "));
                }
                Object[] objArrM11671C14 = ViewDataBinding.m11671C(interfaceC8877f, view, 5, null, C22735y5.f75624Z);
                CoordinatorLayout coordinatorLayout4 = (CoordinatorLayout) objArrM11671C14[0];
                C22735y5 c22735y5 = new C22735y5(interfaceC8877f, view, coordinatorLayout4);
                c22735y5.f75625Y = -1L;
                c22735y5.f74637X.setTag(null);
                view.setTag(R.id.dataBinding, c22735y5);
                c22735y5.mo11697x();
                return c22735y5;
            case C13449BR.highlightScale /* 177 */:
                if (!"layout/fragment_signin_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for fragment_signin is invalid. Received: "));
                }
                Object[] objArrM11671C15 = ViewDataBinding.m11671C(interfaceC8877f, view, 21, null, C22752z5.f75737Y);
                C22752z5 c22752z5 = new C22752z5(interfaceC8877f, view, 0);
                c22752z5.f75738X = -1L;
                ((FrameLayout) objArrM11671C15[0]).setTag(null);
                view.setTag(R.id.dataBinding, c22752z5);
                c22752z5.mo11697x();
                return c22752z5;
            case C13449BR.highlighted /* 178 */:
                if (!"layout/fragment_social_onboarding_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for fragment_social_onboarding is invalid. Received: "));
                }
                C21875A5 c21875a5 = new C21875A5(interfaceC8877f, view, (FrameLayout) ViewDataBinding.m11671C(interfaceC8877f, view, 1, null, null)[0]);
                c21875a5.f71248Y = -1L;
                c21875a5.f71289X.setTag(null);
                view.setTag(R.id.dataBinding, c21875a5);
                c21875a5.mo11697x();
                return c21875a5;
            case C13449BR.hometown /* 179 */:
                if (!"layout/fragment_static_lyrics_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for fragment_static_lyrics is invalid. Received: "));
                }
                Object[] objArrM11671C16 = ViewDataBinding.m11671C(interfaceC8877f, view, 4, null, C21909C5.f71412a0);
                C21909C5 c21909c5 = new C21909C5(view, (FrameLayout) objArrM11671C16[0], interfaceC8877f, (RecyclerView) objArrM11671C16[2]);
                c21909c5.f71413Z = -1L;
                c21909c5.f71318Y.setTag(null);
                view.setTag(R.id.dataBinding, c21909c5);
                c21909c5.mo11697x();
                return c21909c5;
            case C13449BR.horizontalMargin /* 180 */:
                if ("layout/fragment_suggested_picker_0".equals(obj)) {
                    return new C21943E5(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for fragment_suggested_picker is invalid. Received: "));
            case C13449BR.horizontalMarginOverride /* 181 */:
                if ("layout/fragment_user_follow_0".equals(obj)) {
                    return new C21960F5(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for fragment_user_follow is invalid. Received: "));
            case C13449BR.horizontalPadding /* 182 */:
                if ("layout/fragment_user_follow_recommendation_0".equals(obj)) {
                    return new C21977G5(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for fragment_user_follow_recommendation is invalid. Received: "));
            case C13449BR.horizontalPaddingOverride /* 183 */:
                if (!"layout/gift_card_redeem_dialog_fragment_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for gift_card_redeem_dialog_fragment is invalid. Received: "));
                }
                Object[] objArrM11671C17 = ViewDataBinding.m11671C(interfaceC8877f, view, 11, null, C22011I5.f71858e0);
                ImageView imageView2 = (ImageView) objArrM11671C17[2];
                View view6 = (View) objArrM11671C17[1];
                CustomTextButton customTextButton2 = (CustomTextButton) objArrM11671C17[8];
                CustomEditText customEditText = (CustomEditText) objArrM11671C17[7];
                ConstraintLayout constraintLayout3 = (ConstraintLayout) objArrM11671C17[0];
                FrameLayout frameLayout4 = (FrameLayout) objArrM11671C17[9];
                C22011I5 c22011i5 = new C22011I5(interfaceC8877f, view, imageView2, view6, customTextButton2, customEditText, constraintLayout3, frameLayout4);
                c22011i5.f71859d0 = -1L;
                c22011i5.f71799b0.setTag(null);
                view.setTag(R.id.dataBinding, c22011i5);
                c22011i5.mo11697x();
                return c22011i5;
            case C13449BR.icon /* 184 */:
                if (!"layout/glide_upsell_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for glide_upsell is invalid. Received: "));
                }
                Object[] objArrM11671C18 = ViewDataBinding.m11671C(interfaceC8877f, view, 3, null, C22028J5.f71960Y);
                C22028J5 c22028j5 = new C22028J5(interfaceC8877f, view, 0);
                c22028j5.f71961X = -1L;
                ((ConstraintLayout) objArrM11671C18[0]).setTag(null);
                view.setTag(R.id.dataBinding, c22028j5);
                c22028j5.mo11697x();
                return c22028j5;
            case C13449BR.iconDrawable /* 185 */:
                if ("layout/grid_a_c_0".equals(obj)) {
                    return new C22096N5(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for grid_a_c is invalid. Received: "));
            case C13449BR.imageAspectRatio /* 186 */:
                if ("layout/grid_b_0".equals(obj)) {
                    return new C22113O5(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for grid_b is invalid. Received: "));
            case C13449BR.imageHeight /* 187 */:
                if ("layout/grid_b_square_0".equals(obj)) {
                    return new C22130P5(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for grid_b_square is invalid. Received: "));
            case 188:
                if ("layout/grid_d_0".equals(obj)) {
                    return new C22163R5(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for grid_d is invalid. Received: "));
            case 189:
                if ("layout/grid_d2_0".equals(obj)) {
                    return new C22147Q5(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for grid_d2 is invalid. Received: "));
            case C13449BR.imageUrl /* 190 */:
                if ("layout/grouping_view_fragment_0".equals(obj)) {
                    return new C22180S5(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for grouping_view_fragment is invalid. Received: "));
            case C13449BR.imageUrls /* 191 */:
                if ("layout/header_a_large_list_a_0".equals(obj)) {
                    return new C22197T5(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for header_a_large_list_a is invalid. Received: "));
            case 192:
                if ("layout/header_a_large_list_d_room_0".equals(obj)) {
                    return new C22214U5(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for header_a_large_list_d_room is invalid. Received: "));
            case C13449BR.imageWidth /* 193 */:
                if ("layout/header_a_multiroom_default_tablet_0".equals(obj)) {
                    return new C22231V5(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for header_a_multiroom_default_tablet is invalid. Received: "));
            case C13449BR.impressionIds /* 194 */:
                if ("layout/header_a_multiroom_exclusive_tablet_0".equals(obj)) {
                    return new C22248W5(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for header_a_multiroom_exclusive_tablet is invalid. Received: "));
            case C13449BR.inLibrary /* 195 */:
                if ("layout/header_a_multiroom_grid_tablet_0".equals(obj)) {
                    return new C22265X5(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for header_a_multiroom_grid_tablet is invalid. Received: "));
            case C13449BR.includedLayoutMargins /* 196 */:
                if ("layout/header_a_multiroom_spotlight_tablet_0".equals(obj)) {
                    return new C22282Y5(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for header_a_multiroom_spotlight_tablet is invalid. Received: "));
            case C13449BR.indicatorColor /* 197 */:
                if ("layout/header_a_stacked_grid_a_0".equals(obj)) {
                    return new C22299Z5(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for header_a_stacked_grid_a is invalid. Received: "));
            case C13449BR.initials /* 198 */:
                if ("layout/header_a_swiping_grid_a_0".equals(obj)) {
                    return new C22335b6(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for header_a_swiping_grid_a is invalid. Received: "));
            case C13449BR.invitee_first_name /* 199 */:
                if ("layout/header_a_swiping_grid_b_0".equals(obj)) {
                    return new C22353c6(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for header_a_swiping_grid_b is invalid. Received: "));
            case 200:
                if ("layout/header_a_swiping_grid_b_square_0".equals(obj)) {
                    return new C22371d6(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for header_a_swiping_grid_b_square is invalid. Received: "));
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static ViewDataBinding m15206e(InterfaceC8877f interfaceC8877f, View view, int i10, Object obj) {
        switch (i10) {
            case C13449BR.inviter_email_id /* 201 */:
                if ("layout/header_a_swiping_grid_c_video_0".equals(obj)) {
                    return new C22389e6(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for header_a_swiping_grid_c_video is invalid. Received: "));
            case C13449BR.isActionDisabled /* 202 */:
                if ("layout/header_a_swiping_grid_radio_recent_0".equals(obj)) {
                    return new C22407f6(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for header_a_swiping_grid_radio_recent is invalid. Received: "));
            case C13449BR.isActionModeActive /* 203 */:
                if ("layout/header_b2_swiping_grid_c_0".equals(obj)) {
                    return new C22425g6(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for header_b2_swiping_grid_c is invalid. Received: "));
            case C13449BR.isActivated /* 204 */:
                if (!"layout/header_b_artwork_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for header_b_artwork is invalid. Received: "));
                }
                Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 6, C22461i6.f74296i0, C22461i6.f74297j0);
                AbstractC22479j6 abstractC22479j6 = (AbstractC22479j6) objArrM11671C[3];
                ConstraintLayout constraintLayout = (ConstraintLayout) objArrM11671C[0];
                CustomImageView customImageView = (CustomImageView) objArrM11671C[2];
                CustomImageView customImageView2 = (CustomImageView) objArrM11671C[1];
                C22461i6 c22461i6 = new C22461i6(interfaceC8877f, view, abstractC22479j6, constraintLayout, customImageView, customImageView2);
                c22461i6.f74298h0 = -1L;
                AbstractC22479j6 abstractC22479j7 = c22461i6.f74233X;
                if (abstractC22479j7 != null) {
                    abstractC22479j7.f31024l = c22461i6;
                }
                c22461i6.f74234Y.setTag(null);
                c22461i6.f74235Z.setTag(null);
                c22461i6.f74236a0.setTag(null);
                view.setTag(R.id.dataBinding, c22461i6);
                c22461i6.mo11697x();
                return c22461i6;
            case C13449BR.isAddMusicMode /* 205 */:
                if (!"layout/header_b_common_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for header_b_common is invalid. Received: "));
                }
                Object[] objArrM11671C2 = ViewDataBinding.m11671C(interfaceC8877f, view, 4, null, null);
                C22497k6 c22497k6 = new C22497k6(interfaceC8877f, view, (CustomTextView) objArrM11671C2[3], (ImageView) objArrM11671C2[2], (RelativeLayout) objArrM11671C2[0], (AutosizeTextView) objArrM11671C2[1]);
                c22497k6.f74499f0 = -1L;
                c22497k6.f74415X.setTag(null);
                c22497k6.f74416Y.setTag(null);
                c22497k6.f74417Z.setTag(null);
                c22497k6.f74418a0.setTag(null);
                view.setTag(R.id.dataBinding, c22497k6);
                c22497k6.mo11697x();
                return c22497k6;
            case C13449BR.isAvailable /* 206 */:
                if ("layout/header_page_b_artwork_0".equals(obj)) {
                    return new C22515l6(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for header_page_b_artwork is invalid. Received: "));
            case 207:
                if ("layout/header_page_b_common_0".equals(obj)) {
                    return new C22549n6(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for header_page_b_common is invalid. Received: "));
            case C13449BR.isButtonEnabled /* 208 */:
                if ("layout/header_page_c_a_0".equals(obj)) {
                    return new C22583p6(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for header_page_c_a is invalid. Received: "));
            case C13449BR.isCloudIdUniversal /* 209 */:
                if ("layout/header_page_d_0".equals(obj)) {
                    return new C22617r6(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for header_page_d is invalid. Received: "));
            case C13449BR.isCollaborative /* 210 */:
                if ("layout/header_page_e_0".equals(obj)) {
                    return new C22651t6(interfaceC8877f, view);
                }
                if ("layout-w600dp/header_page_e_0".equals(obj)) {
                    return new C22668u6(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for header_page_e is invalid. Received: "));
            case C13449BR.isDarkArtwork /* 211 */:
                if ("layout/header_page_f_0".equals(obj)) {
                    return new C22702w6(interfaceC8877f, view);
                }
                if ("layout-w600dp/header_page_f_0".equals(obj)) {
                    return new C22719x6(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for header_page_f is invalid. Received: "));
            case C13449BR.isDarkBG /* 212 */:
                if ("layout/header_page_h_param_basic_types_0".equals(obj)) {
                    return new C22753z6(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for header_page_h_param_basic_types is invalid. Received: "));
            case C13449BR.isDarkBackground /* 213 */:
                if (!"layout/header_page_uber_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for header_page_uber is invalid. Received: "));
                }
                Object[] objArrM11671C3 = ViewDataBinding.m11671C(interfaceC8877f, view, 2, null, null);
                C21876A6 c21876a6 = new C21876A6(interfaceC8877f, view, (CustomImageView) objArrM11671C3[1], (LinearLayout) objArrM11671C3[0]);
                c21876a6.f71249a0 = -1L;
                ((CustomImageView) c21876a6.f74282X).setTag(null);
                ((LinearLayout) c21876a6.f74283Y).setTag(null);
                view.setTag(R.id.dataBinding, c21876a6);
                c21876a6.mo11697x();
                return c21876a6;
            case C13449BR.isDescriptionEnabled /* 214 */:
                if (!"layout/header_queue_autoplay_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for header_queue_autoplay is invalid. Received: "));
                }
                Object[] objArrM11671C4 = ViewDataBinding.m11671C(interfaceC8877f, view, 4, null, C21910C6.f71414a0);
                CustomTextView customTextView = (CustomTextView) objArrM11671C4[1];
                C21910C6 c21910c6 = new C21910C6(view, (ConstraintLayout) objArrM11671C4[0], interfaceC8877f, customTextView);
                c21910c6.f71415Z = -1L;
                c21910c6.f71319X.setTag(null);
                c21910c6.f71320Y.setTag(null);
                view.setTag(R.id.dataBinding, c21910c6);
                c21910c6.mo11697x();
                return c21910c6;
            case C13449BR.isDescriptionVisible /* 215 */:
                if ("layout/header_queue_history_0".equals(obj)) {
                    return new C21944E6(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for header_queue_history is invalid. Received: "));
            case C13449BR.isDigitalMaster /* 216 */:
                if ("layout/header_queue_section_0".equals(obj)) {
                    return new C21978G6(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for header_queue_section is invalid. Received: "));
            case C13449BR.isDividerVisible /* 217 */:
                if (!"layout/header_queue_up_next_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for header_queue_up_next is invalid. Received: "));
                }
                Object[] objArrM11671C5 = ViewDataBinding.m11671C(interfaceC8877f, view, 3, null, C22012I6.f71860b0);
                C22012I6 c22012i6 = new C22012I6(view, (ConstraintLayout) objArrM11671C5[0], interfaceC8877f, (CustomTextView) objArrM11671C5[1]);
                c22012i6.f71861a0 = -1L;
                c22012i6.f71801X.setTag(null);
                c22012i6.f71802Y.setTag(null);
                view.setTag(R.id.dataBinding, c22012i6);
                c22012i6.mo11697x();
                return c22012i6;
            case C13449BR.isDownloading /* 218 */:
                if ("layout/header_section_a_0".equals(obj)) {
                    return new C22046K6(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for header_section_a is invalid. Received: "));
            case 219:
                if ("layout/header_section_a_library_0".equals(obj)) {
                    return new C22080M6(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for header_section_a_library is invalid. Received: "));
            case C13449BR.isEnabled /* 220 */:
                if (!"layout/header_section_a_listen_now_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for header_section_a_listen_now is invalid. Received: "));
                }
                Object[] objArrM11671C6 = ViewDataBinding.m11671C(interfaceC8877f, view, 4, null, null);
                C22114O6 c22114o6 = new C22114O6(view, (View) objArrM11671C6[1], (ConstraintLayout) objArrM11671C6[0], interfaceC8877f, (CustomTextView) objArrM11671C6[2], (CustomTextView) objArrM11671C6[3]);
                c22114o6.f72436f0 = -1L;
                c22114o6.f72349X.setTag(null);
                c22114o6.f72350Y.setTag(null);
                c22114o6.f72351Z.setTag(null);
                c22114o6.f72352a0.setTag(null);
                view.setTag(R.id.dataBinding, c22114o6);
                c22114o6.mo11697x();
                return c22114o6;
            case C13449BR.isExpanded /* 221 */:
                if (!"layout/header_section_a_recently_searched_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for header_section_a_recently_searched is invalid. Received: "));
                }
                Object[] objArrM11671C7 = ViewDataBinding.m11671C(interfaceC8877f, view, 4, null, C22131P6.f72522a0);
                View view2 = (View) objArrM11671C7[1];
                ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrM11671C7[0];
                C22131P6 c22131p6 = new C22131P6(interfaceC8877f, view, view2, constraintLayout2);
                c22131p6.f72523Z = -1L;
                ((ConstraintLayout) c22131p6.f73591Y).setTag(null);
                view.setTag(R.id.dataBinding, c22131p6);
                c22131p6.mo11697x();
                return c22131p6;
            case C13449BR.isExplanationVisible /* 222 */:
                if ("layout/header_section_a_shows_0".equals(obj)) {
                    return new C22164R6(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for header_section_a_shows is invalid. Received: "));
            case C13449BR.isExplicit /* 223 */:
                if ("layout/header_section_b_0".equals(obj)) {
                    return new C22232V6(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for header_section_b is invalid. Received: "));
            case 224:
                if ("layout/header_section_b2_0".equals(obj)) {
                    return new C22198T6(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for header_section_b2 is invalid. Received: "));
            case C13449BR.isFirst /* 225 */:
                if (!"layout/header_section_e_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for header_section_e is invalid. Received: "));
                }
                Object[] objArrM11671C8 = ViewDataBinding.m11671C(interfaceC8877f, view, 3, null, null);
                C22300Z6 c22300z6 = new C22300Z6(interfaceC8877f, view, (LinearLayout) objArrM11671C8[0], (CustomTextView) objArrM11671C8[2], (View) objArrM11671C8[1]);
                c22300z6.f73415c0 = -1L;
                c22300z6.m11689k(InterfaceC22696w0.class);
                c22300z6.f73138X.setTag(null);
                c22300z6.f73139Y.setTag(null);
                c22300z6.f73140Z.setTag(null);
                view.setTag(R.id.dataBinding, c22300z6);
                c22300z6.mo11697x();
                return c22300z6;
            case C13449BR.isFloatingSearchBarHidden /* 226 */:
                if (!"layout/header_section_e2_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for header_section_e2 is invalid. Received: "));
                }
                Object[] objArrM11671C9 = ViewDataBinding.m11671C(interfaceC8877f, view, 3, null, null);
                C22266X6 c22266x6 = new C22266X6(interfaceC8877f, view, (LinearLayout) objArrM11671C9[0], (CustomTextView) objArrM11671C9[2], (View) objArrM11671C9[1]);
                c22266x6.f73238c0 = -1L;
                c22266x6.m11689k(InterfaceC22696w0.class);
                c22266x6.f73138X.setTag(null);
                c22266x6.f73139Y.setTag(null);
                c22266x6.f73140Z.setTag(null);
                view.setTag(R.id.dataBinding, c22266x6);
                c22266x6.mo11697x();
                return c22266x6;
            case C13449BR.isFollowButtonInactive /* 227 */:
                if (!"layout/header_section_e3_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for header_section_e3 is invalid. Received: "));
                }
                Object[] objArrM11671C10 = ViewDataBinding.m11671C(interfaceC8877f, view, 3, null, null);
                C22283Y6 c22283y6 = new C22283Y6(interfaceC8877f, view, (LinearLayout) objArrM11671C10[0], (CustomTextView) objArrM11671C10[2], (View) objArrM11671C10[1]);
                c22283y6.f73332c0 = -1L;
                c22283y6.m11689k(InterfaceC22696w0.class);
                c22283y6.f73138X.setTag(null);
                c22283y6.f73139Y.setTag(null);
                c22283y6.f73140Z.setTag(null);
                view.setTag(R.id.dataBinding, c22283y6);
                c22283y6.mo11697x();
                return c22283y6;
            case C13449BR.isGreyedOut /* 228 */:
                if ("layout/header_section_multiroom_0".equals(obj)) {
                    return new C22336b7(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for header_section_multiroom is invalid. Received: "));
            case C13449BR.isGroup /* 229 */:
                if ("layout/header_social_onboarding_0".equals(obj)) {
                    return new C22354c7(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for header_social_onboarding is invalid. Received: "));
            case C13449BR.isHidden /* 230 */:
                if (!"layout/header_swiping_button_b_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for header_swiping_button_b is invalid. Received: "));
                }
                Object[] objArrM11671C11 = ViewDataBinding.m11671C(interfaceC8877f, view, 3, null, null);
                C22390e7 c22390e7 = new C22390e7(interfaceC8877f, view, (LinearLayout) objArrM11671C11[0], (ImageView) objArrM11671C11[1], (CustomTextView) objArrM11671C11[2]);
                c22390e7.f73943e0 = -1L;
                c22390e7.f73848X.setTag(null);
                c22390e7.f73849Y.setTag(null);
                c22390e7.f73850Z.setTag(null);
                view.setTag(R.id.dataBinding, c22390e7);
                c22390e7.mo11697x();
                return c22390e7;
            case C13449BR.isInUberHeader /* 231 */:
                if ("layout/header_swiping_grid_multiroom_0".equals(obj)) {
                    return new C22408f7(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for header_swiping_grid_multiroom is invalid. Received: "));
            case C13449BR.isInitialized /* 232 */:
                if ("layout/inapp_banner_0".equals(obj)) {
                    return new C22444h7(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for inapp_banner is invalid. Received: "));
            case C13449BR.isItemSelected /* 233 */:
                if (!"layout/insert_light_identity_layout_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for insert_light_identity_layout is invalid. Received: "));
                }
                Object[] objArrM11671C12 = ViewDataBinding.m11671C(interfaceC8877f, view, 8, null, C22480j7.f74423l0);
                CustomTextView customTextView2 = (CustomTextView) objArrM11671C12[7];
                C22480j7 c22480j7 = new C22480j7(interfaceC8877f, view, customTextView2, (CustomImageView) objArrM11671C12[3], (LinearLayout) objArrM11671C12[2], (Monogram) objArrM11671C12[4], (CustomTextView) objArrM11671C12[1], (LinearLayout) objArrM11671C12[0], (CustomEditText) objArrM11671C12[5]);
                c22480j7.f74424k0 = -1L;
                c22480j7.f74300Y.setTag(null);
                c22480j7.f74301Z.setTag(null);
                c22480j7.f74302a0.setTag(null);
                c22480j7.f74303b0.setTag(null);
                c22480j7.f74304c0.setTag(null);
                c22480j7.f74305d0.setTag(null);
                view.setTag(R.id.dataBinding, c22480j7);
                c22480j7.mo11697x();
                return c22480j7;
            case C13449BR.isLast /* 234 */:
                if (!"layout/instagram_background_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for instagram_background is invalid. Received: "));
                }
                C22498k7 c22498k7 = new C22498k7(interfaceC8877f, view, (CustomImageView) ViewDataBinding.m11671C(interfaceC8877f, view, 1, null, null)[0]);
                c22498k7.f74500Z = -1L;
                ((CustomImageView) c22498k7.f73590X).setTag(null);
                view.setTag(R.id.dataBinding, c22498k7);
                c22498k7.mo11697x();
                return c22498k7;
            case C13449BR.isLaunchAsLibraryItem /* 235 */:
                if (!"layout/instagram_lyrics_sticker_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for instagram_lyrics_sticker is invalid. Received: "));
                }
                Object[] objArrM11671C13 = ViewDataBinding.m11671C(interfaceC8877f, view, 11, null, C22533m7.f74663h0);
                CustomTextView customTextView3 = (CustomTextView) objArrM11671C13[5];
                CustomImageView customImageView3 = (CustomImageView) objArrM11671C13[3];
                View view3 = (View) objArrM11671C13[9];
                CustomTextView customTextView4 = (CustomTextView) objArrM11671C13[1];
                CustomTextView customTextView5 = (CustomTextView) objArrM11671C13[2];
                CustomTextView customTextView6 = (CustomTextView) objArrM11671C13[4];
                C22533m7 c22533m7 = new C22533m7(view, view3, interfaceC8877f, customImageView3, customTextView3, customTextView4, customTextView5, customTextView6);
                c22533m7.f74664g0 = -1L;
                c22533m7.m11689k(InterfaceC22696w0.class);
                c22533m7.f74570X.setTag(null);
                c22533m7.f74571Y.setTag(null);
                c22533m7.f74573a0.setTag(null);
                c22533m7.f74574b0.setTag(null);
                ((ConstraintLayout) objArrM11671C13[0]).setTag(null);
                c22533m7.f74575c0.setTag(null);
                view.setTag(R.id.dataBinding, c22533m7);
                c22533m7.mo11697x();
                return c22533m7;
            case C13449BR.isLive /* 236 */:
                if (!"layout/instagram_sticker_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for instagram_sticker is invalid. Received: "));
                }
                Object[] objArrM11671C14 = ViewDataBinding.m11671C(interfaceC8877f, view, 6, null, C22550n7.f74753c0);
                CustomImageView customImageView4 = (CustomImageView) objArrM11671C14[1];
                CustomTextView customTextView7 = (CustomTextView) objArrM11671C14[2];
                CustomTextView customTextView8 = (CustomTextView) objArrM11671C14[3];
                C22550n7 c22550n7 = new C22550n7(interfaceC8877f, view, 1);
                c22550n7.f74800X = customImageView4;
                c22550n7.f74801Y = customTextView7;
                c22550n7.f74802Z = customTextView8;
                c22550n7.f74754b0 = -1L;
                c22550n7.m11689k(InterfaceC22696w0.class);
                ((CustomImageView) c22550n7.f74800X).setTag(null);
                ((CustomTextView) c22550n7.f74801Y).setTag(null);
                ((CustomTextView) c22550n7.f74802Z).setTag(null);
                ((FrameLayout) objArrM11671C14[0]).setTag(null);
                view.setTag(R.id.dataBinding, c22550n7);
                c22550n7.mo11697x();
                return c22550n7;
            case C13449BR.isLoading /* 237 */:
                if ("layout/item_find_contacts_0".equals(obj)) {
                    return new C22584p7(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for item_find_contacts is invalid. Received: "));
            case C13449BR.isLyricRtl /* 238 */:
                if ("layout/item_player_action_sheet_0".equals(obj)) {
                    return new C22601q7(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for item_player_action_sheet is invalid. Received: "));
            case C13449BR.isMadeForYou /* 239 */:
                if ("layout/item_preference_title_description_0".equals(obj)) {
                    return new C22635s7(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for item_preference_title_description is invalid. Received: "));
            case 240:
                if ("layout/item_preference_user_profile_0".equals(obj)) {
                    return new C22652t7(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for item_preference_user_profile is invalid. Received: "));
            case C13449BR.isPageHeader /* 241 */:
                if ("layout/item_share_playlist_0".equals(obj)) {
                    return new C22686v7(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for item_share_playlist is invalid. Received: "));
            case C13449BR.isPiP /* 242 */:
                if ("layout/item_sharing_option_0".equals(obj)) {
                    return new C22703w7(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for item_sharing_option is invalid. Received: "));
            case C13449BR.isPlayerVisible /* 243 */:
                if ("layout/item_sort_submenu_0".equals(obj)) {
                    return new C22737y7(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for item_sort_submenu is invalid. Received: "));
            case C13449BR.isPlaying /* 244 */:
                if ("layout/large_link_list_0".equals(obj)) {
                    return new C21877A7(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for large_link_list is invalid. Received: "));
            case C13449BR.isPlaylist /* 245 */:
                if ("layout/large_list_a_0".equals(obj)) {
                    return new C21894B7(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for large_list_a is invalid. Received: "));
            case C13449BR.isPointerOnTop /* 246 */:
                if ("layout/large_list_a_item_0".equals(obj)) {
                    return new C21928D7(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for large_list_a_item is invalid. Received: "));
            case C13449BR.isPreviewPlaying /* 247 */:
                if ("layout/large_list_a_item_library_0".equals(obj)) {
                    return new C21945E7(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for large_list_a_item_library is invalid. Received: "));
            case C13449BR.isProfileEditMode /* 248 */:
                if ("layout/large_list_b_item_0".equals(obj)) {
                    return new C21979G7(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for large_list_b_item is invalid. Received: "));
            case C13449BR.isPronunciationRtl /* 249 */:
                if ("layout/large_list_c2_item_0".equals(obj)) {
                    return new C22030J7(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for large_list_c2_item is invalid. Received: "));
            case C13449BR.isSeeAllInvisible /* 250 */:
                if ("layout/large_list_c_item_0".equals(obj)) {
                    return new C22064L7(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for large_list_c_item is invalid. Received: "));
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: f */
    public static ViewDataBinding m15207f(InterfaceC8877f interfaceC8877f, View view, int i10, Object obj) {
        switch (i10) {
            case C13449BR.isSeeAllVisible /* 251 */:
                if ("layout/large_list_d2_station_0".equals(obj)) {
                    return new C22098N7(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for large_list_d2_station is invalid. Received: "));
            case C13449BR.isSelectAllChecked /* 252 */:
                if ("layout/large_list_d2_station_param_basic_types_0".equals(obj)) {
                    return new C22132P7(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for large_list_d2_station_param_basic_types is invalid. Received: "));
            case C13449BR.isSelected /* 253 */:
                if (!"layout/large_list_d3_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for large_list_d3 is invalid. Received: "));
                }
                Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 13, null, C22165R7.f72711q0);
                CustomTextView customTextView = (CustomTextView) objArrM11671C[2];
                CustomTextView customTextView2 = (CustomTextView) objArrM11671C[4];
                View view2 = (View) objArrM11671C[6];
                CustomImageView customImageView = (CustomImageView) objArrM11671C[1];
                CustomTextView customTextView3 = (CustomTextView) objArrM11671C[5];
                CustomTextView customTextView4 = (CustomTextView) objArrM11671C[3];
                C22165R7 c22165r7 = new C22165R7(view, view2, interfaceC8877f, customImageView, customTextView, customTextView2, customTextView3, customTextView4);
                c22165r7.f72712p0 = -1L;
                c22165r7.f72600X.setTag(null);
                c22165r7.f72601Y.setTag(null);
                c22165r7.f72602Z.setTag(null);
                c22165r7.f72603a0.setTag(null);
                ((ConstraintLayout) objArrM11671C[0]).setTag(null);
                c22165r7.f72604b0.setTag(null);
                c22165r7.f72605c0.setTag(null);
                view.setTag(R.id.dataBinding, c22165r7);
                c22165r7.mo11697x();
                return c22165r7;
            case C13449BR.isShowOffYourPlaylistMode /* 254 */:
                if ("layout/large_list_d_artist_multiroom_0".equals(obj)) {
                    return new C22199T7(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for large_list_d_artist_multiroom is invalid. Received: "));
            case 255:
                if ("layout/large_list_d_multiroom_0".equals(obj)) {
                    return new C22233V7(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for large_list_d_multiroom is invalid. Received: "));
            case 256:
                if ("layout/large_list_d_room_0".equals(obj)) {
                    return new C22250W7(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for large_list_d_room is invalid. Received: "));
            case C13449BR.isSwipingActionSupported /* 257 */:
                if ("layout/large_list_e_item_0".equals(obj)) {
                    return new C22284Y7(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for large_list_e_item is invalid. Received: "));
            case C13449BR.isTableTopPosture /* 258 */:
                if ("layout/large_list_item_0".equals(obj)) {
                    return new C22319a8(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for large_list_item is invalid. Received: "));
            case C13449BR.isTabletPortrait /* 259 */:
                if (!"layout/layout_create_new_playlist_button_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for layout_create_new_playlist_button is invalid. Received: "));
                }
                Object[] objArrM11671C2 = ViewDataBinding.m11671C(interfaceC8877f, view, 3, null, C22355c8.f73710a0);
                LinearLayout linearLayout = (LinearLayout) objArrM11671C2[0];
                CustomImageView customImageView2 = (CustomImageView) objArrM11671C2[1];
                C22355c8 c22355c8 = new C22355c8(interfaceC8877f, view, linearLayout, customImageView2);
                c22355c8.f73711Z = -1L;
                c22355c8.f73635X.setTag(null);
                view.setTag(R.id.dataBinding, c22355c8);
                c22355c8.mo11697x();
                return c22355c8;
            case C13449BR.isTitleEditable /* 260 */:
                if ("layout/layout_currently_playing_header_0".equals(obj)) {
                    return new C22391e8(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for layout_currently_playing_header is invalid. Received: "));
            case C13449BR.isTitleVisible /* 261 */:
                if (!"layout/layout_player_button_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for layout_player_button is invalid. Received: "));
                }
                Object[] objArrM11671C3 = ViewDataBinding.m11671C(interfaceC8877f, view, 4, null, C22427g8.f74135Z);
                MaterialCardView materialCardView = (MaterialCardView) objArrM11671C3[0];
                C22427g8 c22427g8 = new C22427g8(interfaceC8877f, view, materialCardView);
                c22427g8.f74136Y = -1L;
                c22427g8.f74035X.setTag(null);
                view.setTag(R.id.dataBinding, c22427g8);
                c22427g8.mo11697x();
                return c22427g8;
            case C13449BR.isTrackActionVisible /* 262 */:
                if ("layout/layout_player_buttons_0".equals(obj)) {
                    return new C22463i8(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for layout_player_buttons is invalid. Received: "));
            case C13449BR.isUberHeader /* 263 */:
                if ("layout/layout_upsell_0".equals(obj)) {
                    return new C22499k8(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for layout_upsell is invalid. Received: "));
            case C13449BR.isUsedInSwipingLists /* 264 */:
                if (!"layout/library_artist_details_with_no_content_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for library_artist_details_with_no_content is invalid. Received: "));
                }
                Object[] objArrM11671C4 = ViewDataBinding.m11671C(interfaceC8877f, view, 4, C22534m8.f74665d0, null);
                C22534m8 c22534m8 = new C22534m8(interfaceC8877f, view, (CustomTextView) objArrM11671C4[2], (LinearLayout) objArrM11671C4[0], (AbstractC22551n8) objArrM11671C4[3]);
                c22534m8.f74666c0 = -1L;
                c22534m8.f74579X.setTag(null);
                c22534m8.f74580Y.setTag(null);
                AbstractC22551n8 abstractC22551n8 = c22534m8.f74581Z;
                if (abstractC22551n8 != null) {
                    abstractC22551n8.f31024l = c22534m8;
                }
                ((LinearLayout) objArrM11671C4[1]).setTag(null);
                view.setTag(R.id.dataBinding, c22534m8);
                c22534m8.mo11697x();
                return c22534m8;
            case C13449BR.itemChecked /* 265 */:
                if ("layout/library_button_b_0".equals(obj)) {
                    return new C22568o8(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for library_button_b is invalid. Received: "));
            case C13449BR.label /* 266 */:
                if (!"layout/library_detail_page_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for library_detail_page is invalid. Received: "));
                }
                C22585p8 c22585p8 = new C22585p8(interfaceC8877f, view, (FrameLayout) ViewDataBinding.m11671C(interfaceC8877f, view, 1, null, null)[0]);
                c22585p8.f74903Y = -1L;
                c22585p8.f71289X.setTag(null);
                view.setTag(R.id.dataBinding, c22585p8);
                c22585p8.mo11697x();
                return c22585p8;
            case C13449BR.labelColor /* 267 */:
                if ("layout/library_details_header_0".equals(obj)) {
                    return new C22602q8(interfaceC8877f, view);
                }
                if ("layout-sw600dp/library_details_header_0".equals(obj)) {
                    return new C22619r8(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for library_details_header is invalid. Received: "));
            case C13449BR.labelViews /* 268 */:
                if (!"layout/library_details_page_fragment_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for library_details_page_fragment is invalid. Received: "));
                }
                Object[] objArrM11671C5 = ViewDataBinding.m11671C(interfaceC8877f, view, 15, C22653t8.f75264q0, C22653t8.f75265r0);
                AppBarLayout appBarLayout = (AppBarLayout) objArrM11671C5[12];
                CustomImageView customImageView3 = (CustomImageView) objArrM11671C5[4];
                AbstractC22670u8 abstractC22670u8 = (AbstractC22670u8) objArrM11671C5[6];
                ConstraintLayout constraintLayout = (ConstraintLayout) objArrM11671C5[5];
                NestedCoordinatorLayout nestedCoordinatorLayout = (NestedCoordinatorLayout) objArrM11671C5[1];
                LinearLayout linearLayout2 = (LinearLayout) objArrM11671C5[0];
                AbstractC21872A2 abstractC21872A2 = (AbstractC21872A2) objArrM11671C5[8];
                C22653t8 c22653t8 = new C22653t8(interfaceC8877f, view, appBarLayout, customImageView3, abstractC22670u8, constraintLayout, nestedCoordinatorLayout, linearLayout2, abstractC21872A2, (LinearLayoutCompat) objArrM11671C5[13], (AbstractC22670u8) objArrM11671C5[7], (AbstractC22192T0) objArrM11671C5[9], (CollapsingToolbarLayout) objArrM11671C5[2], (CustomTextView) objArrM11671C5[14]);
                c22653t8.f75266p0 = -1L;
                c22653t8.m11689k(InterfaceC22696w0.class);
                c22653t8.f75146Y.setTag(null);
                AbstractC22670u8 abstractC22670u9 = c22653t8.f75147Z;
                if (abstractC22670u9 != null) {
                    abstractC22670u9.f31024l = c22653t8;
                }
                c22653t8.f75148a0.setTag(null);
                c22653t8.f75149b0.setTag(null);
                c22653t8.f75150c0.setTag(null);
                AbstractC21872A2 abstractC21872A3 = c22653t8.f75151d0;
                if (abstractC21872A3 != null) {
                    abstractC21872A3.f31024l = c22653t8;
                }
                AbstractC22670u8 abstractC22670u10 = c22653t8.f75153f0;
                if (abstractC22670u10 != null) {
                    abstractC22670u10.f31024l = c22653t8;
                }
                ((LinearLayoutCompat) objArrM11671C5[3]).setTag(null);
                AbstractC22192T0 abstractC22192T0 = c22653t8.f75154g0;
                if (abstractC22192T0 != null) {
                    abstractC22192T0.f31024l = c22653t8;
                }
                c22653t8.f75155h0.setTag(null);
                view.setTag(R.id.dataBinding, c22653t8);
                c22653t8.mo11697x();
                return c22653t8;
            case C13449BR.likeCount /* 269 */:
                if (!"layout/library_details_search_bar_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for library_details_search_bar is invalid. Received: "));
                }
                Object[] objArrM11671C6 = ViewDataBinding.m11671C(interfaceC8877f, view, 5, null, C22687v8.f75408c0);
                C22687v8 c22687v8 = new C22687v8(interfaceC8877f, view, (ConstraintLayout) objArrM11671C6[0], (CustomSearchView) objArrM11671C6[4], (RelativeLayout) objArrM11671C6[1]);
                c22687v8.f75409b0 = -1L;
                c22687v8.f75336X.setTag(null);
                c22687v8.f75338Z.setTag(null);
                view.setTag(R.id.dataBinding, c22687v8);
                c22687v8.mo11697x();
                return c22687v8;
            case C13449BR.likeEnabled /* 270 */:
                if ("layout/library_main_0".equals(obj)) {
                    Object[] objArrM11671C7 = ViewDataBinding.m11671C(interfaceC8877f, view, 6, null, C22704w8.f75482b0);
                    LinearLayout linearLayout3 = (LinearLayout) objArrM11671C7[0];
                    C22704w8 c22704w8 = new C22704w8(interfaceC8877f, view, linearLayout3, null, null);
                    c22704w8.f75483a0 = -1L;
                    ((LinearLayout) c22704w8.f74282X).setTag(null);
                    view.setTag(R.id.dataBinding, c22704w8);
                    c22704w8.mo11697x();
                    return c22704w8;
                }
                if (!"layout-w600dp/library_main_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for library_main is invalid. Received: "));
                }
                Object[] objArrM11671C8 = ViewDataBinding.m11671C(interfaceC8877f, view, 8, null, C22721x8.f75556b0);
                LinearLayout linearLayout4 = (LinearLayout) objArrM11671C8[2];
                FrameLayout frameLayout = (FrameLayout) objArrM11671C8[0];
                C22721x8 c22721x8 = new C22721x8(interfaceC8877f, view, linearLayout4, frameLayout, (TabLayout) objArrM11671C8[1]);
                c22721x8.f75557a0 = -1L;
                ((FrameLayout) c22721x8.f74283Y).setTag(null);
                ((TabLayout) c22721x8.f74284Z).setTag(null);
                view.setTag(R.id.dataBinding, c22721x8);
                c22721x8.mo11697x();
                return c22721x8;
            case C13449BR.likeState /* 271 */:
                if ("layout/library_search_layout_0".equals(obj)) {
                    return new C22755z8(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for library_search_layout is invalid. Received: "));
            case C13449BR.lineSpacing /* 272 */:
                if ("layout/library_update_banner_0".equals(obj)) {
                    return new C21912C8(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for library_update_banner is invalid. Received: "));
            case C13449BR.lineText /* 273 */:
                if ("layout/library_update_banner_basic_param_types_0".equals(obj)) {
                    return new C21895B8(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for library_update_banner_basic_param_types is invalid. Received: "));
            case C13449BR.lines /* 274 */:
                if ("layout/link_block_multiroom_0".equals(obj)) {
                    return new C21963F8(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for link_block_multiroom is invalid. Received: "));
            case C13449BR.live /* 275 */:
                if (!"layout/link_item_param_basic_types_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for link_item_param_basic_types is invalid. Received: "));
                }
                Object[] objArrM11671C9 = ViewDataBinding.m11671C(interfaceC8877f, view, 2, null, null);
                C21997H8 c21997h8 = new C21997H8(view, (ConstraintLayout) objArrM11671C9[0], interfaceC8877f, (CustomTextView) objArrM11671C9[1]);
                c21997h8.f71805a0 = -1L;
                c21997h8.f71719X.setTag(null);
                c21997h8.f71720Y.setTag(null);
                view.setTag(R.id.dataBinding, c21997h8);
                c21997h8.mo11697x();
                return c21997h8;
            case C13449BR.loaderMessage /* 276 */:
                if (!"layout/list_item_actionsheet_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for list_item_actionsheet is invalid. Received: "));
                }
                Object[] objArrM11671C10 = ViewDataBinding.m11671C(interfaceC8877f, view, 4, null, null);
                C22048K8 c22048k8 = new C22048K8(interfaceC8877f, view, (TintableImageView) objArrM11671C10[1], (LinearLayout) objArrM11671C10[0], (CustomTextView) objArrM11671C10[2], (TintableImageView) objArrM11671C10[3]);
                c22048k8.f72053g0 = -1L;
                c22048k8.f71979X.setTag(null);
                c22048k8.f71980Y.setTag(null);
                c22048k8.f71981Z.setTag(null);
                c22048k8.f71982a0.setTag(null);
                view.setTag(R.id.dataBinding, c22048k8);
                c22048k8.mo11697x();
                return c22048k8;
            case C13449BR.loading /* 277 */:
                if (!"layout/list_item_actionsheet_title_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for list_item_actionsheet_title is invalid. Received: "));
                }
                Object[] objArrM11671C11 = ViewDataBinding.m11671C(interfaceC8877f, view, 2, null, null);
                C22065L8 c22065l8 = new C22065L8(interfaceC8877f, view, (CustomTextView) objArrM11671C11[1]);
                c22065l8.f72147Z = -1L;
                c22065l8.f74884X.setTag(null);
                ((ConstraintLayout) objArrM11671C11[0]).setTag(null);
                view.setTag(R.id.dataBinding, c22065l8);
                c22065l8.mo11697x();
                return c22065l8;
            case C13449BR.lyrics /* 278 */:
                if ("layout/list_item_collab_invitee_0".equals(obj)) {
                    return new C22099N8(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for list_item_collab_invitee is invalid. Received: "));
            case C13449BR.lyricsButtonOnClickListener /* 279 */:
                if (!"layout/list_item_collaborator_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for list_item_collaborator is invalid. Received: "));
                }
                Object[] objArrM11671C12 = ViewDataBinding.m11671C(interfaceC8877f, view, 5, null, null);
                C22116O8 c22116o8 = new C22116O8(interfaceC8877f, view, (Monogram) objArrM11671C12[1], (CustomImageView) objArrM11671C12[2], (AutosizeTextView) objArrM11671C12[4], (AutosizeTextView) objArrM11671C12[3]);
                c22116o8.f72461e0 = -1L;
                ((ConstraintLayout) objArrM11671C12[0]).setTag(null);
                ((Monogram) c22116o8.f74937a0).setTag(null);
                ((CustomImageView) c22116o8.f74938b0).setTag(null);
                ((AutosizeTextView) c22116o8.f74934X).setTag(null);
                ((AutosizeTextView) c22116o8.f74939c0).setTag(null);
                view.setTag(R.id.dataBinding, c22116o8);
                c22116o8.mo11697x();
                return c22116o8;
            case C13449BR.margin /* 280 */:
                if (!"layout/list_item_collaborator_reaction_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for list_item_collaborator_reaction is invalid. Received: "));
                }
                Object[] objArrM11671C13 = ViewDataBinding.m11671C(interfaceC8877f, view, 5, null, null);
                C22150Q8 c22150q8 = new C22150Q8(interfaceC8877f, view, (Monogram) objArrM11671C13[1], (CustomImageView) objArrM11671C13[2], (CustomTextView) objArrM11671C13[4], (AutosizeTextView) objArrM11671C13[3]);
                c22150q8.f72618e0 = -1L;
                ((ConstraintLayout) objArrM11671C13[0]).setTag(null);
                c22150q8.f72528X.setTag(null);
                c22150q8.f72529Y.setTag(null);
                c22150q8.f72530Z.setTag(null);
                c22150q8.f72531a0.setTag(null);
                view.setTag(R.id.dataBinding, c22150q8);
                c22150q8.mo11697x();
                return c22150q8;
            case C13449BR.marginTop /* 281 */:
                if (!"layout/list_item_reactions_summary_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for list_item_reactions_summary is invalid. Received: "));
                }
                Object[] objArrM11671C14 = ViewDataBinding.m11671C(interfaceC8877f, view, 5, null, null);
                C22166R8 c22166r8 = new C22166R8(interfaceC8877f, view, (Monogram) objArrM11671C14[1], (CustomImageView) objArrM11671C14[2], (CustomTextView) objArrM11671C14[4], (AutosizeTextView) objArrM11671C14[3]);
                c22166r8.f72713e0 = -1L;
                ((ConstraintLayout) objArrM11671C14[0]).setTag(null);
                c22166r8.f72528X.setTag(null);
                c22166r8.f72529Y.setTag(null);
                c22166r8.f72530Z.setTag(null);
                c22166r8.f72531a0.setTag(null);
                view.setTag(R.id.dataBinding, c22166r8);
                c22166r8.mo11697x();
                return c22166r8;
            case C13449BR.maskCornerRadiusBottom /* 282 */:
                if (!"layout/listen_now_page_header_c2_profile_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for listen_now_page_header_c2_profile is invalid. Received: "));
                }
                Object[] objArrM11671C15 = ViewDataBinding.m11671C(interfaceC8877f, view, 5, null, C22200T8.f72891i0);
                C22200T8 c22200t8 = new C22200T8(interfaceC8877f, view, (ConstraintLayout) objArrM11671C15[0], (AutosizeTextView) objArrM11671C15[1], (View) objArrM11671C15[4], (CustomImageView) objArrM11671C15[2], (Monogram) objArrM11671C15[3]);
                c22200t8.f72892h0 = -1L;
                c22200t8.f72796X.setTag(null);
                c22200t8.f72797Y.setTag(null);
                c22200t8.f72799a0.setTag(null);
                c22200t8.f72800b0.setTag(null);
                view.setTag(R.id.dataBinding, c22200t8);
                c22200t8.mo11697x();
                return c22200t8;
            case C13449BR.maskCornerRadiusTop /* 283 */:
                if (!"layout/listitem_manage_sub_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for listitem_manage_sub is invalid. Received: "));
                }
                Object[] objArrM11671C16 = ViewDataBinding.m11671C(interfaceC8877f, view, 3, null, C22217U8.f72957a0);
                C22217U8 c22217u8 = new C22217U8(interfaceC8877f, view, (CustomTextView) objArrM11671C16[1]);
                c22217u8.f72958Z = -1L;
                ((ConstraintLayout) objArrM11671C16[0]).setTag(null);
                c22217u8.f74884X.setTag(null);
                view.setTag(R.id.dataBinding, c22217u8);
                c22217u8.mo11697x();
                return c22217u8;
            case C13449BR.maskResource /* 284 */:
                if (!"layout/live_radio_showcase_header_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for live_radio_showcase_header is invalid. Received: "));
                }
                Object[] objArrM11671C17 = ViewDataBinding.m11671C(interfaceC8877f, view, 7, null, C22251W8.f73146f0);
                ImageView imageView = (ImageView) objArrM11671C17[3];
                ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrM11671C17[0];
                CustomTextView customTextView5 = (CustomTextView) objArrM11671C17[2];
                CustomTextView customTextView6 = (CustomTextView) objArrM11671C17[1];
                C22251W8 c22251w8 = new C22251W8(interfaceC8877f, view, imageView, constraintLayout2, customTextView5, customTextView6);
                c22251w8.f73147e0 = -1L;
                c22251w8.f73055X.setTag(null);
                c22251w8.f73056Y.setTag(null);
                c22251w8.f73057Z.setTag(null);
                c22251w8.f73058a0.setTag(null);
                view.setTag(R.id.dataBinding, c22251w8);
                c22251w8.mo11697x();
                return c22251w8;
            case C13449BR.maskShapeAppearanceOverlayResource /* 285 */:
                if (!"layout/live_radio_tile_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for live_radio_tile is invalid. Received: "));
                }
                Object[] objArrM11671C18 = ViewDataBinding.m11671C(interfaceC8877f, view, 2, null, null);
                C22285Y8 c22285y8 = new C22285Y8(interfaceC8877f, view, (CustomImageView) objArrM11671C18[1], (MaterialCardView) objArrM11671C18[0]);
                c22285y8.f73343c0 = -1L;
                c22285y8.f73248X.setTag(null);
                c22285y8.f73249Y.setTag(null);
                view.setTag(R.id.dataBinding, c22285y8);
                c22285y8.mo11697x();
                return c22285y8;
            case C13449BR.maxLevelText /* 286 */:
                if ("layout/live_vertical_space_0".equals(obj)) {
                    return new C22302Z8(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for live_vertical_space is invalid. Received: "));
            case C13449BR.memoryUsageString /* 287 */:
                if (!"layout/lyrics_bg_translation_line_karaoke_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for lyrics_bg_translation_line_karaoke is invalid. Received: "));
                }
                C22338b9 c22338b9 = new C22338b9(interfaceC8877f, view, (CustomTextView) ViewDataBinding.m11671C(interfaceC8877f, view, 1, null, null)[0]);
                c22338b9.f73637Y = -1L;
                c22338b9.f73550X.setTag(null);
                view.setTag(R.id.dataBinding, c22338b9);
                c22338b9.mo11697x();
                return c22338b9;
            case C13449BR.menuAction /* 288 */:
                if (!"layout/lyrics_body_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for lyrics_body is invalid. Received: "));
                }
                Object[] objArrM11671C19 = ViewDataBinding.m11671C(interfaceC8877f, view, 3, null, null);
                C22374d9 c22374d9 = new C22374d9(view, (ConstraintLayout) objArrM11671C19[0], interfaceC8877f, (CustomTextView) objArrM11671C19[1], (CustomTextView) objArrM11671C19[2]);
                c22374d9.f73867d0 = -1L;
                c22374d9.f73713X.setTag(null);
                c22374d9.f73714Y.setTag(null);
                c22374d9.f73715Z.setTag(null);
                view.setTag(R.id.dataBinding, c22374d9);
                c22374d9.mo11697x();
                return c22374d9;
            case C13449BR.menuIcon /* 289 */:
                if (!"layout/lyrics_error_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for lyrics_error is invalid. Received: "));
                }
                C22410f9 c22410f9 = new C22410f9(interfaceC8877f, view, (CustomTextView) ViewDataBinding.m11671C(interfaceC8877f, view, 1, null, null)[0]);
                c22410f9.f74036Y = -1L;
                c22410f9.f73949X.setTag(null);
                view.setTag(R.id.dataBinding, c22410f9);
                c22410f9.mo11697x();
                return c22410f9;
            case C13449BR.menuItem /* 290 */:
                if (!"layout/lyrics_header_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for lyrics_header is invalid. Received: "));
                }
                Object[] objArrM11671C20 = ViewDataBinding.m11671C(interfaceC8877f, view, 4, null, null);
                C22446h9 c22446h9 = new C22446h9(interfaceC8877f, view, (CustomTextView) objArrM11671C20[3], (ConstraintLayout) objArrM11671C20[0], (CustomTextView) objArrM11671C20[2], (NowPlayingContentView) objArrM11671C20[1]);
                c22446h9.f74251d0 = -1L;
                c22446h9.f74138X.setTag(null);
                c22446h9.f74139Y.setTag(null);
                c22446h9.f74140Z.setTag(null);
                c22446h9.f74141a0.setTag(null);
                view.setTag(R.id.dataBinding, c22446h9);
                c22446h9.mo11697x();
                return c22446h9;
            case C13449BR.message /* 291 */:
                if (!"layout/lyrics_karaoke_non_breaking_span_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for lyrics_karaoke_non_breaking_span is invalid. Received: "));
                }
                C22482j9 c22482j9 = new C22482j9(interfaceC8877f, view, (LinearLayout) ViewDataBinding.m11671C(interfaceC8877f, view, 1, null, null)[0]);
                c22482j9.f74430Y = -1L;
                c22482j9.f74317X.setTag(null);
                view.setTag(R.id.dataBinding, c22482j9);
                c22482j9.mo11697x();
                return c22482j9;
            case C13449BR.minHeightCollapsingToolbar /* 292 */:
                if (!"layout/lyrics_line_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for lyrics_line is invalid. Received: "));
                }
                Object[] objArrM11671C21 = ViewDataBinding.m11671C(interfaceC8877f, view, 4, null, null);
                C22518l9 c22518l9 = new C22518l9(interfaceC8877f, view, (CustomTextView) objArrM11671C21[2], (CustomTextView) objArrM11671C21[3], (CustomTextView) objArrM11671C21[1], (ConstraintLayout) objArrM11671C21[0]);
                c22518l9.f74584g0 = -1L;
                c22518l9.f74505X.setTag(null);
                c22518l9.f74506Y.setTag(null);
                c22518l9.f74507Z.setTag(null);
                c22518l9.f74508a0.setTag(null);
                view.setTag(R.id.dataBinding, c22518l9);
                c22518l9.mo11697x();
                return c22518l9;
            case C13449BR.minLevelText /* 293 */:
                if (!"layout/lyrics_line_instrumental_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for lyrics_line_instrumental is invalid. Received: "));
                }
                Object[] objArrM11671C22 = ViewDataBinding.m11671C(interfaceC8877f, view, 4, null, C22552n9.f74764c0);
                C22552n9 c22552n9 = new C22552n9(interfaceC8877f, view, (ImageView) objArrM11671C22[1], (ImageView) objArrM11671C22[2], (ImageView) objArrM11671C22[3], (ConstraintLayout) objArrM11671C22[0]);
                c22552n9.f74765b0 = -1L;
                c22552n9.f74670a0.setTag(null);
                view.setTag(R.id.dataBinding, c22552n9);
                c22552n9.mo11697x();
                return c22552n9;
            case C13449BR.moduleFcKind /* 294 */:
                if (!"layout/lyrics_line_karaoke_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for lyrics_line_karaoke is invalid. Received: "));
                }
                Object[] objArrM11671C23 = ViewDataBinding.m11671C(interfaceC8877f, view, 3, null, C22586p9.f74904e0);
                C22586p9 c22586p9 = new C22586p9(interfaceC8877f, view, (FullWidthAlphaGradientFlexboxLayout) objArrM11671C23[2], (FullWidthAlphaGradientFlexboxLayout) objArrM11671C23[1], (ConstraintLayout) objArrM11671C23[0]);
                c22586p9.f74905d0 = -1L;
                c22586p9.f74837Y.setTag(null);
                c22586p9.f74838Z.setTag(null);
                view.setTag(R.id.dataBinding, c22586p9);
                c22586p9.mo11697x();
                return c22586p9;
            case C13449BR.month /* 295 */:
                if (!"layout/lyrics_line_static_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for lyrics_line_static is invalid. Received: "));
                }
                C22620r9 c22620r9 = new C22620r9(interfaceC8877f, view, (CustomTextView) ViewDataBinding.m11671C(interfaceC8877f, view, 1, null, null)[0]);
                c22620r9.f75089Z = -1L;
                c22620r9.f74991X.setTag(null);
                view.setTag(R.id.dataBinding, c22620r9);
                c22620r9.mo11697x();
                return c22620r9;
            case C13449BR.monthTextColor /* 296 */:
                if (!"layout/lyrics_line_static_writers_credits_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for lyrics_line_static_writers_credits is invalid. Received: "));
                }
                C22654t9 c22654t9 = new C22654t9(interfaceC8877f, view, (CustomTextView) ViewDataBinding.m11671C(interfaceC8877f, view, 1, null, null)[0]);
                c22654t9.f75267Z = -1L;
                c22654t9.f75163X.setTag(null);
                view.setTag(R.id.dataBinding, c22654t9);
                c22654t9.mo11697x();
                return c22654t9;
            case C13449BR.navBarHeight /* 297 */:
                if (!"layout/lyrics_line_writers_credits_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for lyrics_line_writers_credits is invalid. Received: "));
                }
                Object[] objArrM11671C24 = ViewDataBinding.m11671C(interfaceC8877f, view, 4, null, null);
                C22688v9 c22688v9 = new C22688v9(interfaceC8877f, view, (ImageView) objArrM11671C24[2], (CustomTextView) objArrM11671C24[3], (CustomTextView) objArrM11671C24[1]);
                c22688v9.f75410d0 = -1L;
                c22688v9.f75340X.setTag(null);
                c22688v9.f75341Y.setTag(null);
                ((ConstraintLayout) objArrM11671C24[0]).setTag(null);
                c22688v9.f75342Z.setTag(null);
                view.setTag(R.id.dataBinding, c22688v9);
                c22688v9.mo11697x();
                return c22688v9;
            case C13449BR.navTabsHeight /* 298 */:
                if (!"layout/lyrics_pronunciation_mixed_rtl_ltr_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for lyrics_pronunciation_mixed_rtl_ltr is invalid. Received: "));
                }
                Object[] objArrM11671C25 = ViewDataBinding.m11671C(interfaceC8877f, view, 3, null, null);
                C22722x9 c22722x9 = new C22722x9(interfaceC8877f, view, (LinearLayout) objArrM11671C25[0], (LinearLayout) objArrM11671C25[1], (LinearLayout) objArrM11671C25[2]);
                c22722x9.f75558c0 = -1L;
                c22722x9.f75484X.setTag(null);
                c22722x9.f75485Y.setTag(null);
                c22722x9.f75486Z.setTag(null);
                view.setTag(R.id.dataBinding, c22722x9);
                c22722x9.mo11697x();
                return c22722x9;
            case C13449BR.needsInputCode /* 299 */:
                if (!"layout/lyrics_pronunciation_vertical_group_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for lyrics_pronunciation_vertical_group is invalid. Received: "));
                }
                C22756z9 c22756z9 = new C22756z9(interfaceC8877f, view, (LinearLayout) ViewDataBinding.m11671C(interfaceC8877f, view, 1, null, null)[0]);
                c22756z9.f75759Y = -1L;
                c22756z9.f75653X.setTag(null);
                view.setTag(R.id.dataBinding, c22756z9);
                c22756z9.mo11697x();
                return c22756z9;
            case C13449BR.negativeOptionDrawable /* 300 */:
                if ("layout/lyrics_report_concern_0".equals(obj)) {
                    return new C21896B9(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for lyrics_report_concern is invalid. Received: "));
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: g */
    public static ViewDataBinding m15208g(InterfaceC8877f interfaceC8877f, View view, int i10, Object obj) {
        switch (i10) {
            case C13449BR.networkBadgeUrl /* 301 */:
                if (!"layout/lyrics_translation_line_karaoke_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for lyrics_translation_line_karaoke is invalid. Received: "));
                }
                C21930D9 c21930d9 = new C21930D9(interfaceC8877f, view, (CustomTextView) ViewDataBinding.m11671C(interfaceC8877f, view, 1, null, null)[0]);
                c21930d9.f71483Y = -1L;
                c21930d9.f71426X.setTag(null);
                view.setTag(R.id.dataBinding, c21930d9);
                c21930d9.mo11697x();
                return c21930d9;
            case C13449BR.networkBadgeVisible /* 302 */:
                if (!"layout/lyrics_word_karaoke_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for lyrics_word_karaoke is invalid. Received: "));
                }
                C21998H9 c21998h9 = new C21998H9(interfaceC8877f, view, (CustomTextView) ViewDataBinding.m11671C(interfaceC8877f, view, 1, null, null)[0]);
                c21998h9.f71806Y = -1L;
                c21998h9.f71722X.setTag(null);
                view.setTag(R.id.dataBinding, c21998h9);
                c21998h9.mo11697x();
                return c21998h9;
            case C13449BR.nonProfileFollowButtonText /* 303 */:
                if (!"layout/lyrics_word_karaoke_bg_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for lyrics_word_karaoke_bg is invalid. Received: "));
                }
                C21964F9 c21964f9 = new C21964F9(interfaceC8877f, view, (CustomTextView) ViewDataBinding.m11671C(interfaceC8877f, view, 1, null, null)[0]);
                c21964f9.f71647Y = -1L;
                c21964f9.f71577X.setTag(null);
                view.setTag(R.id.dataBinding, c21964f9);
                c21964f9.mo11697x();
                return c21964f9;
            case C13449BR.normalScale /* 304 */:
                if (!"layout/lyrics_word_pronunciation_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for lyrics_word_pronunciation is invalid. Received: "));
                }
                C22066L9 c22066l9 = new C22066L9(interfaceC8877f, view, (CustomTextView) ViewDataBinding.m11671C(interfaceC8877f, view, 1, null, null)[0]);
                c22066l9.f72148Y = -1L;
                c22066l9.f72054X.setTag(null);
                view.setTag(R.id.dataBinding, c22066l9);
                c22066l9.mo11697x();
                return c22066l9;
            case C13449BR.notes /* 305 */:
                if (!"layout/lyrics_word_pronunciation_bg_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for lyrics_word_pronunciation_bg is invalid. Received: "));
                }
                C22032J9 c22032j9 = new C22032J9(interfaceC8877f, view, (CustomTextView) ViewDataBinding.m11671C(interfaceC8877f, view, 1, null, null)[0]);
                c22032j9.f71988Y = -1L;
                c22032j9.f71868X.setTag(null);
                view.setTag(R.id.dataBinding, c22032j9);
                c22032j9.mo11697x();
                return c22032j9;
            case C13449BR.nrPlayShareParticipants /* 306 */:
                if (!"layout/manage_collab_header_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for manage_collab_header is invalid. Received: "));
                }
                Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 8, null, C22100N9.f72365k0);
                CustomImageView customImageView = (CustomImageView) objArrM11671C[1];
                CustomTextButton customTextButton = (CustomTextButton) objArrM11671C[3];
                CustomTextButton customTextButton2 = (CustomTextButton) objArrM11671C[4];
                C22100N9 c22100n9 = new C22100N9(interfaceC8877f, view, customImageView, customTextButton, customTextButton2, (CustomTextView) objArrM11671C[5], (CustomTextView) objArrM11671C[2]);
                c22100n9.f72366j0 = -1L;
                c22100n9.f72258X.setTag(null);
                c22100n9.f72259Y.setTag(null);
                c22100n9.f72260Z.setTag(null);
                c22100n9.f72261a0.setTag(null);
                ((ConstraintLayout) objArrM11671C[0]).setTag(null);
                c22100n9.f72262b0.setTag(null);
                view.setTag(R.id.dataBinding, c22100n9);
                c22100n9.mo11697x();
                return c22100n9;
            case C13449BR.nrPlayShareParticipantsText /* 307 */:
                if (!"layout/manage_collab_subheader_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for manage_collab_subheader is invalid. Received: "));
                }
                C22117O9 c22117o9 = new C22117O9(interfaceC8877f, view, (CustomTextView) ViewDataBinding.m11671C(interfaceC8877f, view, 1, null, null)[0]);
                c22117o9.f72462Z = -1L;
                c22117o9.f74884X.setTag(null);
                view.setTag(R.id.dataBinding, c22117o9);
                c22117o9.mo11697x();
                return c22117o9;
            case C13449BR.numOfItems /* 308 */:
                if ("layout/medium_list_c3_item_0".equals(obj)) {
                    return new C22151Q9(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for medium_list_c3_item is invalid. Received: "));
            case C13449BR.numberSongs /* 309 */:
                if ("layout/medium_list_item_0".equals(obj)) {
                    return new C22184S9(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for medium_list_item is invalid. Received: "));
            case C13449BR.offline /* 310 */:
                if ("layout/menu_item_lyrics_translations_0".equals(obj)) {
                    return new C22218U9(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for menu_item_lyrics_translations is invalid. Received: "));
            case C13449BR.onClickListener /* 311 */:
                if ("layout-w675dp/mini_player_0".equals(obj)) {
                    return new C22269X9(interfaceC8877f, view);
                }
                if ("layout/mini_player_0".equals(obj)) {
                    return new C22252W9(interfaceC8877f, view);
                }
                if ("layout-w735dp/mini_player_0".equals(obj)) {
                    return new C22286Y9(interfaceC8877f, view);
                }
                if ("layout-w830dp/mini_player_0".equals(obj)) {
                    return new C22303Z9(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for mini_player is invalid. Received: "));
            case C13449BR.onHeaderClickListener /* 312 */:
                if (!"layout/mli_page_layout_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for mli_page_layout is invalid. Received: "));
                }
                Object[] objArrM11671C2 = ViewDataBinding.m11671C(interfaceC8877f, view, 4, null, C22339ba.f73638b0);
                C22339ba c22339ba = new C22339ba(interfaceC8877f, view, (FrameLayout) objArrM11671C2[3], (CustomTextView) objArrM11671C2[2], (Toolbar) objArrM11671C2[1]);
                c22339ba.f73639a0 = -1L;
                ((RelativeLayout) objArrM11671C2[0]).setTag(null);
                view.setTag(R.id.dataBinding, c22339ba);
                c22339ba.mo11697x();
                return c22339ba;
            case C13449BR.outOfSync /* 313 */:
                if (!"layout/mli_pw_alert_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for mli_pw_alert is invalid. Received: "));
                }
                Object[] objArrM11671C3 = ViewDataBinding.m11671C(interfaceC8877f, view, 3, null, C22375da.f73868a0);
                C22375da c22375da = new C22375da(interfaceC8877f, view, (CustomEditText) objArrM11671C3[2], (CustomEditText) objArrM11671C3[1]);
                c22375da.f73869Z = -1L;
                ((LinearLayout) objArrM11671C3[0]).setTag(null);
                view.setTag(R.id.dataBinding, c22375da);
                c22375da.mo11697x();
                return c22375da;
            case C13449BR.outlineResource /* 314 */:
                if (!"layout/more_emojis_button_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for more_emojis_button is invalid. Received: "));
                }
                C22393ea c22393ea = new C22393ea(interfaceC8877f, view, (CustomImageView) ViewDataBinding.m11671C(interfaceC8877f, view, 1, null, null)[0]);
                c22393ea.f73950Y = -1L;
                ((CustomImageView) c22393ea.f72110X).setTag(null);
                view.setTag(R.id.dataBinding, c22393ea);
                c22393ea.mo11697x();
                return c22393ea;
            case 315:
                if ("layout/multiply_radio_showcase_0".equals(obj)) {
                    return new C22429ga(interfaceC8877f, view);
                }
                if ("layout-w600dp/multiply_radio_showcase_0".equals(obj)) {
                    return new C22447ha(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for multiply_radio_showcase is invalid. Received: "));
            case 316:
                if ("layout/multiply_radio_showcase_param_basic_types_0".equals(obj)) {
                    return new C22483ja(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for multiply_radio_showcase_param_basic_types is invalid. Received: "));
            case 317:
                if ("layout/music_grid_0".equals(obj)) {
                    return new C22501ka(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for music_grid is invalid. Received: "));
            case 318:
                if ("layout/music_player_0".equals(obj)) {
                    return new C22536ma(interfaceC8877f, view);
                }
                if ("layout-w600dp/music_player_0".equals(obj)) {
                    return new C22553na(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for music_player is invalid. Received: "));
            case 319:
                if (!"layout/new_fragment_player_queue_view_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for new_fragment_player_queue_view is invalid. Received: "));
                }
                Object[] objArrM11671C4 = ViewDataBinding.m11671C(interfaceC8877f, view, 9, C22587pa.f74906m0, C22587pa.f74907n0);
                C22587pa c22587pa = new C22587pa(interfaceC8877f, view, (ConstraintLayout) objArrM11671C4[0], (FrameLayout) objArrM11671C4[1], (AbstractC22373d8) objArrM11671C4[2], (AbstractC22445h8) objArrM11671C4[3], (AbstractC22647t2) objArrM11671C4[4], (RecyclerView) objArrM11671C4[8], (AlphaGradientFrameLayout) objArrM11671C4[7], (FrameLayout) objArrM11671C4[5], (FrameLayout) objArrM11671C4[6]);
                c22587pa.f74908l0 = -1L;
                c22587pa.f74842X.setTag(null);
                c22587pa.f74843Y.setTag(null);
                AbstractC22373d8 abstractC22373d8 = c22587pa.f74844Z;
                if (abstractC22373d8 != null) {
                    abstractC22373d8.f31024l = c22587pa;
                }
                AbstractC22445h8 abstractC22445h8 = c22587pa.f74845a0;
                if (abstractC22445h8 != null) {
                    abstractC22445h8.f31024l = c22587pa;
                }
                AbstractC22647t2 abstractC22647t2 = c22587pa.f74846b0;
                if (abstractC22647t2 != null) {
                    abstractC22647t2.f31024l = c22587pa;
                }
                view.setTag(R.id.dataBinding, c22587pa);
                c22587pa.mo11697x();
                return c22587pa;
            case 320:
                if ("layout/new_playlist_add_music_0".equals(obj)) {
                    return new C22621ra(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for new_playlist_add_music is invalid. Received: "));
            case 321:
                if (!"layout/new_playlist_header_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for new_playlist_header is invalid. Received: "));
                }
                Object[] objArrM11671C5 = ViewDataBinding.m11671C(interfaceC8877f, view, 6, null, C22655ta.f75268i0);
                CustomEditText customEditText = (CustomEditText) objArrM11671C5[2];
                CustomEditText customEditText2 = (CustomEditText) objArrM11671C5[1];
                ConstraintLayout constraintLayout = (ConstraintLayout) objArrM11671C5[0];
                View view2 = (View) objArrM11671C5[3];
                View view3 = (View) objArrM11671C5[5];
                C22655ta c22655ta = new C22655ta(interfaceC8877f, view, customEditText, customEditText2, constraintLayout, view2, view3);
                c22655ta.f75269h0 = -1L;
                c22655ta.f75165X.setTag(null);
                c22655ta.f75166Y.setTag(null);
                c22655ta.f75167Z.setTag(null);
                c22655ta.f75168a0.setTag(null);
                view.setTag(R.id.dataBinding, c22655ta);
                c22655ta.mo11697x();
                return c22655ta;
            case 322:
                if ("layout/new_row_linked_header_0".equals(obj)) {
                    return new C22689va(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for new_row_linked_header is invalid. Received: "));
            case 323:
                if ("layout/new_row_linked_header_concert_0".equals(obj)) {
                    return new C22723xa(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for new_row_linked_header_concert is invalid. Received: "));
            case 324:
                if ("layout/new_row_linked_header_non_container_0".equals(obj)) {
                    return new C22757za(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for new_row_linked_header_non_container is invalid. Received: "));
            case 325:
                if (!"layout/nowplaying_emoji_button_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for nowplaying_emoji_button is invalid. Received: "));
                }
                Object[] objArrM11671C6 = ViewDataBinding.m11671C(interfaceC8877f, view, 3, C21897Ba.f71330d0, null);
                C21897Ba c21897Ba = new C21897Ba(interfaceC8877f, view, (ImageView) objArrM11671C6[1], (FrameLayout) objArrM11671C6[0], (AbstractC22469ie) objArrM11671C6[2]);
                c21897Ba.f71331c0 = -1L;
                c21897Ba.f71267X.setTag(null);
                c21897Ba.f71268Y.setTag(null);
                AbstractC22469ie abstractC22469ie = c21897Ba.f71269Z;
                if (abstractC22469ie != null) {
                    abstractC22469ie.f31024l = c21897Ba;
                }
                view.setTag(R.id.dataBinding, c21897Ba);
                c21897Ba.mo11697x();
                return c21897Ba;
            case 326:
                if (!"layout/number_of_song_indicator_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for number_of_song_indicator is invalid. Received: "));
                }
                C21931Da c21931Da = new C21931Da(interfaceC8877f, view, (CustomTextView) ViewDataBinding.m11671C(interfaceC8877f, view, 1, null, null)[0]);
                c21931Da.f71484Z = -1L;
                c21931Da.f71427X.setTag(null);
                view.setTag(R.id.dataBinding, c21931Da);
                c21931Da.mo11697x();
                return c21931Da;
            case 327:
                if (!"layout/offer_item_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for offer_item is invalid. Received: "));
                }
                Object[] objArrM11671C7 = ViewDataBinding.m11671C(interfaceC8877f, view, 3, null, null);
                C21965Fa c21965Fa = new C21965Fa(view, (ConstraintLayout) objArrM11671C7[0], interfaceC8877f, (CustomTextView) objArrM11671C7[2], (CustomTextView) objArrM11671C7[1]);
                c21965Fa.f71648d0 = -1L;
                c21965Fa.f71578X.setTag(null);
                c21965Fa.f71579Y.setTag(null);
                c21965Fa.f71580Z.setTag(null);
                view.setTag(R.id.dataBinding, c21965Fa);
                c21965Fa.mo11697x();
                return c21965Fa;
            case 328:
                if (!"layout/offers_footer_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for offers_footer is invalid. Received: "));
                }
                Object[] objArrM11671C8 = ViewDataBinding.m11671C(interfaceC8877f, view, 3, null, C21982Ga.f71723Y);
                C21982Ga c21982Ga = new C21982Ga(interfaceC8877f, view, 0);
                c21982Ga.f71724X = -1L;
                ((ConstraintLayout) objArrM11671C8[0]).setTag(null);
                view.setTag(R.id.dataBinding, c21982Ga);
                c21982Ga.mo11697x();
                return c21982Ga;
            case 329:
                if (!"layout/offers_header_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for offers_header is invalid. Received: "));
                }
                Object[] objArrM11671C9 = ViewDataBinding.m11671C(interfaceC8877f, view, 6, null, C21999Ha.f71807Z);
                ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrM11671C9[0];
                C21999Ha c21999Ha = new C21999Ha(interfaceC8877f, view, constraintLayout2);
                c21999Ha.f71808Y = -1L;
                c21999Ha.f75521X.setTag(null);
                view.setTag(R.id.dataBinding, c21999Ha);
                c21999Ha.mo11697x();
                return c21999Ha;
            case 330:
                if (!"layout/offline_banner_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for offline_banner is invalid. Received: "));
                }
                Object[] objArrM11671C10 = ViewDataBinding.m11671C(interfaceC8877f, view, 9, null, C22033Ja.f71989g0);
                MaterialCardView materialCardView = (MaterialCardView) objArrM11671C10[0];
                CustomTextView customTextView = (CustomTextView) objArrM11671C10[2];
                CustomTextView customTextView2 = (CustomTextView) objArrM11671C10[1];
                LinearProgressIndicator linearProgressIndicator = (LinearProgressIndicator) objArrM11671C10[3];
                C22033Ja c22033Ja = new C22033Ja(interfaceC8877f, view, materialCardView, customTextView, customTextView2, linearProgressIndicator);
                c22033Ja.f71990f0 = -1L;
                c22033Ja.f71869X.setTag(null);
                c22033Ja.f71870Y.setTag(null);
                c22033Ja.f71871Z.setTag(null);
                c22033Ja.f71872a0.setTag(null);
                view.setTag(R.id.dataBinding, c22033Ja);
                c22033Ja.mo11697x();
                return c22033Ja;
            case 331:
                if ("layout/onboard_search_artist_layout_0".equals(obj)) {
                    return new C22050Ka(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for onboard_search_artist_layout is invalid. Received: "));
            case 332:
                if ("layout/onboarding_header_b_0".equals(obj)) {
                    return new C22067La(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for onboarding_header_b is invalid. Received: "));
            case C13449BR.pointerCenterX /* 333 */:
                if ("layout/onboarding_list_e_0".equals(obj)) {
                    return new C22084Ma(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for onboarding_list_e is invalid. Received: "));
            case C13449BR.pointerHeight /* 334 */:
                if (!"layout/option_button_blur_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for option_button_blur is invalid. Received: "));
                }
                C22118Oa c22118Oa = new C22118Oa(interfaceC8877f, view, (BlurView) ViewDataBinding.m11671C(interfaceC8877f, view, 1, null, null)[0]);
                c22118Oa.f72463Y = -1L;
                c22118Oa.f72367X.setTag(null);
                view.setTag(R.id.dataBinding, c22118Oa);
                c22118Oa.mo11697x();
                return c22118Oa;
            case C13449BR.popular /* 335 */:
                if ("layout/paragraph_a2_0".equals(obj)) {
                    return new C22152Qa(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for paragraph_a2 is invalid. Received: "));
            case 336:
                if ("layout-land/paragraph_a2_body_0".equals(obj)) {
                    Object[] objArrM11671C11 = ViewDataBinding.m11671C(interfaceC8877f, view, 2, null, null);
                    C22202Ta c22202Ta = new C22202Ta(interfaceC8877f, view, (ExpandCollapseTextView) objArrM11671C11[1], (ConstraintLayout) objArrM11671C11[0]);
                    c22202Ta.f72899d0 = -1L;
                    c22202Ta.f72725X.setTag(null);
                    c22202Ta.f72726Y.setTag(null);
                    view.setTag(R.id.dataBinding, c22202Ta);
                    c22202Ta.mo11697x();
                    return c22202Ta;
                }
                if (!"layout/paragraph_a2_body_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for paragraph_a2_body is invalid. Received: "));
                }
                C22185Sa c22185Sa = new C22185Sa(interfaceC8877f, view, (ExpandCollapseTextView) ViewDataBinding.m11671C(interfaceC8877f, view, 1, null, null)[0], null);
                c22185Sa.f72819d0 = -1L;
                c22185Sa.f72725X.setTag(null);
                view.setTag(R.id.dataBinding, c22185Sa);
                c22185Sa.mo11697x();
                return c22185Sa;
            case 337:
                if (!"layout/paragraph_a2_body_layout_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for paragraph_a2_body_layout is invalid. Received: "));
                }
                C22236Va c22236Va = new C22236Va(interfaceC8877f, view, (ExpandCollapseTextView) ViewDataBinding.m11671C(interfaceC8877f, view, 1, null, null)[0]);
                c22236Va.f73086b0 = -1L;
                c22236Va.f72961X.setTag(null);
                view.setTag(R.id.dataBinding, c22236Va);
                c22236Va.mo11697x();
                return c22236Va;
            case 338:
                if ("layout/paragraph_a2_description_0".equals(obj)) {
                    return new C22270Xa(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for paragraph_a2_description is invalid. Received: "));
            case 339:
                if ("layout/paragraph_a2_description_layout_0".equals(obj)) {
                    return new C22304Za(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for paragraph_a2_description_layout is invalid. Received: "));
            case 340:
                if ("layout/paragraph_a2_horizontal_layout_0".equals(obj)) {
                    return new C22322ab(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for paragraph_a2_horizontal_layout is invalid. Received: "));
            case 341:
                if ("layout/paragraph_a2_layout_0".equals(obj)) {
                    return new C22340bb(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for paragraph_a2_layout is invalid. Received: "));
            case C13449BR.profileUserName /* 342 */:
                if ("layout/paragraph_a_layout_0".equals(obj)) {
                    return new C22376db(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for paragraph_a_layout is invalid. Received: "));
            case C13449BR.progress /* 343 */:
                if (!"layout/paragraph_b2_layout_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for paragraph_b2_layout is invalid. Received: "));
                }
                Object[] objArrM11671C12 = ViewDataBinding.m11671C(interfaceC8877f, view, 3, null, null);
                C22412fb c22412fb = new C22412fb(interfaceC8877f, view, (CustomTextView) objArrM11671C12[2], (CustomTextView) objArrM11671C12[1]);
                c22412fb.f74054c0 = -1L;
                c22412fb.m11689k(InterfaceC22696w0.class);
                ((LinearLayout) objArrM11671C12[0]).setTag(null);
                c22412fb.f73951X.setTag(null);
                c22412fb.f73952Y.setTag(null);
                view.setTag(R.id.dataBinding, c22412fb);
                c22412fb.mo11697x();
                return c22412fb;
            case C13449BR.progressContentItem /* 344 */:
                if ("layout/paragraph_b_layout_0".equals(obj)) {
                    return new C22448hb(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for paragraph_b_layout is invalid. Received: "));
            case 345:
                if (!"layout/paragraph_b_layout_multiroom_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for paragraph_b_layout_multiroom is invalid. Received: "));
                }
                Object[] objArrM11671C13 = ViewDataBinding.m11671C(interfaceC8877f, view, 4, null, null);
                C22466ib c22466ib = new C22466ib(interfaceC8877f, view, (View) objArrM11671C13[1], (ExpandCollapseTextView) objArrM11671C13[2], (ExpandCollapseTextView) objArrM11671C13[3]);
                c22466ib.f74345e0 = -1L;
                c22466ib.f73720X.setTag(null);
                ((LinearLayout) objArrM11671C13[0]).setTag(null);
                c22466ib.f73721Y.setTag(null);
                ((ExpandCollapseTextView) c22466ib.f73724b0).setTag(null);
                view.setTag(R.id.dataBinding, c22466ib);
                c22466ib.mo11697x();
                return c22466ib;
            case C13449BR.querySummarizationLink /* 346 */:
                if (!"layout/paragraph_c_layout_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for paragraph_c_layout is invalid. Received: "));
                }
                Object[] objArrM11671C14 = ViewDataBinding.m11671C(interfaceC8877f, view, 5, null, null);
                C22484jb c22484jb = new C22484jb(interfaceC8877f, view, (CustomTextView) objArrM11671C14[4], (CustomTextView) objArrM11671C14[3], (CustomTextView) objArrM11671C14[2], (CustomTextView) objArrM11671C14[1]);
                c22484jb.f74435f0 = -1L;
                ((LinearLayout) objArrM11671C14[0]).setTag(null);
                c22484jb.f75133X.setTag(null);
                ((CustomTextView) c22484jb.f75134Y).setTag(null);
                ((CustomTextView) c22484jb.f75135Z).setTag(null);
                ((CustomTextView) c22484jb.f75136a0).setTag(null);
                view.setTag(R.id.dataBinding, c22484jb);
                c22484jb.mo11697x();
                return c22484jb;
            case 347:
                if (!"layout/player_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for player is invalid. Received: "));
                }
                C22537mb c22537mb = new C22537mb(interfaceC8877f, view, (FrameLayout) ViewDataBinding.m11671C(interfaceC8877f, view, 1, null, null)[0]);
                c22537mb.f74679Y = -1L;
                c22537mb.f74613X.setTag(null);
                view.setTag(R.id.dataBinding, c22537mb);
                c22537mb.mo11697x();
                return c22537mb;
            case C13449BR.querySummarizationText /* 348 */:
                if (!"layout/player_live_radio_seek_bar_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for player_live_radio_seek_bar is invalid. Received: "));
                }
                Object[] objArrM11671C15 = ViewDataBinding.m11671C(interfaceC8877f, view, 4, null, C22571ob.f74856b0);
                ConstraintLayout constraintLayout3 = (ConstraintLayout) objArrM11671C15[0];
                C22571ob c22571ob = new C22571ob(interfaceC8877f, view, constraintLayout3);
                c22571ob.f74857a0 = -1L;
                c22571ob.f74774X.setTag(null);
                view.setTag(R.id.dataBinding, c22571ob);
                c22571ob.mo11697x();
                return c22571ob;
            case C13449BR.querySummarizationTitle /* 349 */:
                if ("layout/player_progress_seek_bar_0".equals(obj)) {
                    return new C22605qb(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for player_progress_seek_bar is invalid. Received: "));
            case C13449BR.queueItem /* 350 */:
                if ("layout/playlist_custom_photo_holder_0".equals(obj)) {
                    return new C22639sb(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for playlist_custom_photo_holder is invalid. Received: "));
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: h */
    public static ViewDataBinding m15209h(InterfaceC8877f interfaceC8877f, View view, int i10, Object obj) {
        switch (i10) {
            case C13449BR.radioLikeState /* 351 */:
                if ("layout/playlist_fragment_main_view_0".equals(obj)) {
                    return new C22673ub(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for playlist_fragment_main_view is invalid. Received: "));
            case C13449BR.reaction /* 352 */:
                if (!"layout/playlist_page_footer_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for playlist_page_footer is invalid. Received: "));
                }
                Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 2, C22707wb.f75500g0, null);
                C22707wb c22707wb = new C22707wb(interfaceC8877f, view, (AbstractC21992H3) objArrM11671C[1], (LinearLayout) objArrM11671C[0]);
                c22707wb.f75501f0 = -1L;
                AbstractC21992H3 abstractC21992H3 = c22707wb.f75413X;
                if (abstractC21992H3 != null) {
                    abstractC21992H3.f31024l = c22707wb;
                }
                c22707wb.f75414Y.setTag(null);
                view.setTag(R.id.dataBinding, c22707wb);
                c22707wb.mo11697x();
                return c22707wb;
            case 353:
                if (!"layout/popup_menu_lyrics_translations_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for popup_menu_lyrics_translations is invalid. Received: "));
                }
                C22741yb c22741yb = new C22741yb(interfaceC8877f, view, (LinearLayout) ViewDataBinding.m11671C(interfaceC8877f, view, 1, null, null)[0]);
                c22741yb.f75665Y = -1L;
                c22741yb.f75563X.setTag(null);
                view.setTag(R.id.dataBinding, c22741yb);
                c22741yb.mo11697x();
                return c22741yb;
            case 354:
                if ("layout/power_swoosh_container_a_0".equals(obj)) {
                    return new C21881Ab(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for power_swoosh_container_a is invalid. Received: "));
            case 355:
                if ("layout/power_swoosh_container_b_0".equals(obj)) {
                    return new C21915Cb(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for power_swoosh_container_b is invalid. Received: "));
            case 356:
                if ("layout-w600dp/product_header_audio_badges_0".equals(obj)) {
                    Object[] objArrM11671C2 = ViewDataBinding.m11671C(interfaceC8877f, view, 5, null, null);
                    C21966Fb c21966Fb = new C21966Fb(interfaceC8877f, view, (LinearLayout) objArrM11671C2[0], (ImageView) objArrM11671C2[1], (CustomTextView) objArrM11671C2[3], (CustomTextView) objArrM11671C2[4], (CustomTextView) objArrM11671C2[2]);
                    c21966Fb.f71649f0 = -1L;
                    c21966Fb.f71485X.setTag(null);
                    c21966Fb.f71486Y.setTag(null);
                    c21966Fb.f71487Z.setTag(null);
                    c21966Fb.f71488a0.setTag(null);
                    c21966Fb.f71489b0.setTag(null);
                    view.setTag(R.id.dataBinding, c21966Fb);
                    c21966Fb.mo11697x();
                    return c21966Fb;
                }
                if (!"layout/product_header_audio_badges_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for product_header_audio_badges is invalid. Received: "));
                }
                Object[] objArrM11671C3 = ViewDataBinding.m11671C(interfaceC8877f, view, 5, null, null);
                C21949Eb c21949Eb = new C21949Eb(interfaceC8877f, view, (LinearLayout) objArrM11671C3[0], (ImageView) objArrM11671C3[1], (CustomTextView) objArrM11671C3[3], (CustomTextView) objArrM11671C3[4], (CustomTextView) objArrM11671C3[2]);
                c21949Eb.f71584f0 = -1L;
                c21949Eb.f71485X.setTag(null);
                c21949Eb.f71486Y.setTag(null);
                c21949Eb.f71487Z.setTag(null);
                c21949Eb.f71488a0.setTag(null);
                c21949Eb.f71489b0.setTag(null);
                view.setTag(R.id.dataBinding, c21949Eb);
                c21949Eb.mo11697x();
                return c21949Eb;
            case C13449BR.recyclerViewPool /* 357 */:
                if ("layout/profile_list_item_0".equals(obj)) {
                    return new C22000Hb(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for profile_list_item is invalid. Received: "));
            case C13449BR.releaseDate /* 358 */:
                if ("layout/profile_list_item_with_margins_0".equals(obj)) {
                    return new C22034Jb(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for profile_list_item_with_margins is invalid. Received: "));
            case C13449BR.removeThreeDotsIcon /* 359 */:
                if (!"layout/progress_banner_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for progress_banner is invalid. Received: "));
                }
                Object[] objArrM11671C4 = ViewDataBinding.m11671C(interfaceC8877f, view, 8, null, C22068Lb.f72152f0);
                MaterialCardView materialCardView = (MaterialCardView) objArrM11671C4[0];
                CustomTextView customTextView = (CustomTextView) objArrM11671C4[1];
                C22068Lb c22068Lb = new C22068Lb(interfaceC8877f, view, materialCardView, customTextView, (LinearProgressIndicator) objArrM11671C4[2]);
                c22068Lb.f72153e0 = -1L;
                c22068Lb.f72058X.setTag(null);
                c22068Lb.f72059Y.setTag(null);
                c22068Lb.f72060Z.setTag(null);
                view.setTag(R.id.dataBinding, c22068Lb);
                c22068Lb.mo11697x();
                return c22068Lb;
            case C13449BR.repeatActionAllowed /* 360 */:
                if (!"layout/query_summarization_search_layout_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for query_summarization_search_layout is invalid. Received: "));
                }
                Object[] objArrM11671C5 = ViewDataBinding.m11671C(interfaceC8877f, view, 5, null, null);
                C22102Nb c22102Nb = new C22102Nb(interfaceC8877f, view, (MaterialCardView) objArrM11671C5[0], (CustomTextView) objArrM11671C5[3], (CustomTextView) objArrM11671C5[4], (ExpandCollapseTextView) objArrM11671C5[2], (CustomTextView) objArrM11671C5[1]);
                c22102Nb.f72368h0 = -1L;
                c22102Nb.f72273X.setTag(null);
                c22102Nb.f72274Y.setTag(null);
                c22102Nb.f72275Z.setTag(null);
                c22102Nb.f72276a0.setTag(null);
                c22102Nb.f72277b0.setTag(null);
                view.setTag(R.id.dataBinding, c22102Nb);
                c22102Nb.mo11697x();
                return c22102Nb;
            case C13449BR.retryClickListener /* 361 */:
                if (!"layout/recently_searched_fragment_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for recently_searched_fragment is invalid. Received: "));
                }
                Object[] objArrM11671C6 = ViewDataBinding.m11671C(interfaceC8877f, view, 2, null, C22136Pb.f72548Z);
                C22136Pb c22136Pb = new C22136Pb(interfaceC8877f, view, (ExclusiveViewPoolEpoxyRecyclerView) objArrM11671C6[1]);
                c22136Pb.f72549Y = -1L;
                ((LinearLayout) objArrM11671C6[0]).setTag(null);
                view.setTag(R.id.dataBinding, c22136Pb);
                c22136Pb.mo11697x();
                return c22136Pb;
            case C13449BR.reverseFollowState /* 362 */:
                if ("layout/recommended_song_0".equals(obj)) {
                    return new C22169Rb(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for recommended_song is invalid. Received: "));
            case C13449BR.rootPaddingTop /* 363 */:
                if ("layout/repeat_mode_indicator_message_0".equals(obj)) {
                    return new C22203Tb(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for repeat_mode_indicator_message is invalid. Received: "));
            case C13449BR.rtlMirror /* 364 */:
                if ("layout-w720dp/replay_page_layout_0".equals(obj)) {
                    Object[] objArrM11671C7 = ViewDataBinding.m11671C(interfaceC8877f, view, 5, null, C22254Wb.f73158c0);
                    CoordinatorLayout coordinatorLayout = (CoordinatorLayout) objArrM11671C7[0];
                    C22254Wb c22254Wb = new C22254Wb(interfaceC8877f, view, coordinatorLayout, (View) objArrM11671C7[1], (FrameLayout) objArrM11671C7[4], (FrameLayout) objArrM11671C7[3]);
                    c22254Wb.f73159b0 = -1L;
                    c22254Wb.f72965X.setTag(null);
                    view.setTag(R.id.dataBinding, c22254Wb);
                    c22254Wb.mo11697x();
                    return c22254Wb;
                }
                if (!"layout/replay_page_layout_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for replay_page_layout is invalid. Received: "));
                }
                Object[] objArrM11671C8 = ViewDataBinding.m11671C(interfaceC8877f, view, 6, null, C22237Vb.f73087c0);
                CoordinatorLayout coordinatorLayout2 = (CoordinatorLayout) objArrM11671C8[0];
                View view2 = (View) objArrM11671C8[1];
                C22237Vb c22237Vb = new C22237Vb(interfaceC8877f, view, coordinatorLayout2, view2, (FrameLayout) objArrM11671C8[4], (FrameLayout) objArrM11671C8[3]);
                c22237Vb.f73088b0 = -1L;
                c22237Vb.f72965X.setTag(null);
                view.setTag(R.id.dataBinding, c22237Vb);
                c22237Vb.mo11697x();
                return c22237Vb;
            case C13449BR.screenshots /* 365 */:
                if ("layout/room_artist_list_item_0".equals(obj)) {
                    return new C22288Yb(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for room_artist_list_item is invalid. Received: "));
            case C13449BR.searchHint /* 366 */:
                if ("layout-w600dp/room_large_list_d2_station_param_basic_types_0".equals(obj)) {
                    return new C22341bc(interfaceC8877f, view);
                }
                if ("layout/room_large_list_d2_station_param_basic_types_0".equals(obj)) {
                    return new C22323ac(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for room_large_list_d2_station_param_basic_types is invalid. Received: "));
            case 367:
                if ("layout/room_swiping_chart_list_a2_0".equals(obj)) {
                    Object[] objArrM11671C9 = ViewDataBinding.m11671C(interfaceC8877f, view, 2, C22377dc.f73874E0, null);
                    C22377dc c22377dc = new C22377dc(interfaceC8877f, view, (AbstractC22744ye) objArrM11671C9[1], null, null, null, null, null, null, (View) objArrM11671C9[0], null, null, null, null, null, null);
                    c22377dc.f73875D0 = -1L;
                    AbstractC22744ye abstractC22744ye = c22377dc.f73730X;
                    if (abstractC22744ye != null) {
                        abstractC22744ye.f31024l = c22377dc;
                    }
                    c22377dc.f73737e0.setTag(null);
                    view.setTag(R.id.dataBinding, c22377dc);
                    c22377dc.mo11697x();
                    return c22377dc;
                }
                if (!"layout-w600dp/room_swiping_chart_list_a2_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for room_swiping_chart_list_a2 is invalid. Received: "));
                }
                Object[] objArrM11671C10 = ViewDataBinding.m11671C(interfaceC8877f, view, 16, C22395ec.f73956E0, C22395ec.f73957F0);
                View view3 = (View) objArrM11671C10[15];
                C22395ec c22395ec = new C22395ec(interfaceC8877f, view, null, view3, (CustomImageView) objArrM11671C10[3], (FrameLayout) objArrM11671C10[2], (ContentArtDancingBarView) objArrM11671C10[4], (ImageView) objArrM11671C10[1], (TintableImageView) objArrM11671C10[9], (View) objArrM11671C10[0], (CustomCheckBox) objArrM11671C10[8], (AbstractC22171Rd) objArrM11671C10[11], (CustomTextView) objArrM11671C10[6], (SwipingTrackActionButton) objArrM11671C10[7], (CustomTextView) objArrM11671C10[5], (CustomTextView) objArrM11671C10[10]);
                c22395ec.f73958D0 = -1L;
                c22395ec.f73732Z.setTag(null);
                c22395ec.f73733a0.setTag(null);
                c22395ec.f73734b0.setTag(null);
                c22395ec.f73735c0.setTag(null);
                c22395ec.f73736d0.setTag(null);
                c22395ec.f73737e0.setTag(null);
                c22395ec.f73738f0.setTag(null);
                AbstractC22171Rd abstractC22171Rd = c22395ec.f73739g0;
                if (abstractC22171Rd != null) {
                    abstractC22171Rd.f31024l = c22395ec;
                }
                c22395ec.f73740h0.setTag(null);
                c22395ec.f73741i0.setTag(null);
                c22395ec.f73742j0.setTag(null);
                c22395ec.f73743k0.setTag(null);
                view.setTag(R.id.dataBinding, c22395ec);
                c22395ec.mo11697x();
                return c22395ec;
            case 368:
                if (!"layout/search_custom_no_content_available_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for search_custom_no_content_available is invalid. Received: "));
                }
                Object[] objArrM11671C11 = ViewDataBinding.m11671C(interfaceC8877f, view, 3, null, C22431gc.f74162b0);
                LinearLayout linearLayout = (LinearLayout) objArrM11671C11[0];
                CustomTextView customTextView2 = (CustomTextView) objArrM11671C11[2];
                C22431gc c22431gc = new C22431gc(interfaceC8877f, view, linearLayout, customTextView2);
                c22431gc.f74163a0 = -1L;
                c22431gc.f74055X.setTag(null);
                view.setTag(R.id.dataBinding, c22431gc);
                c22431gc.mo11697x();
                return c22431gc;
            case C13449BR.secondaryLabelColor /* 369 */:
                if ("layout/search_landing_row_0".equals(obj)) {
                    return new C22467ic(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for search_landing_row is invalid. Received: "));
            case C13449BR.secondarySubTitle /* 370 */:
                if (!"layout/search_landing_tile_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for search_landing_tile is invalid. Received: "));
                }
                Object[] objArrM11671C12 = ViewDataBinding.m11671C(interfaceC8877f, view, 3, null, null);
                C22503kc c22503kc = new C22503kc(interfaceC8877f, view, (FrameLayout) objArrM11671C12[0], (CustomImageView) objArrM11671C12[1], (CustomTextView) objArrM11671C12[2]);
                c22503kc.f74516g0 = -1L;
                c22503kc.f74436X.setTag(null);
                c22503kc.f74437Y.setTag(null);
                c22503kc.f74438Z.setTag(null);
                view.setTag(R.id.dataBinding, c22503kc);
                c22503kc.mo11697x();
                return c22503kc;
            case C13449BR.secondarySubtitle /* 371 */:
                if (!"layout/search_layout_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for search_layout is invalid. Received: "));
                }
                Object[] objArrM11671C13 = ViewDataBinding.m11671C(interfaceC8877f, view, 7, null, C22538mc.f74680f0);
                ImageButton imageButton = (ImageButton) objArrM11671C13[3];
                ImageButton imageButton2 = (ImageButton) objArrM11671C13[4];
                CustomTextView customTextView3 = (CustomTextView) objArrM11671C13[6];
                RelativeLayout relativeLayout = (RelativeLayout) objArrM11671C13[0];
                RelativeLayout relativeLayout2 = (RelativeLayout) objArrM11671C13[2];
                C22538mc c22538mc = new C22538mc(interfaceC8877f, view, imageButton, imageButton2, customTextView3, relativeLayout, relativeLayout2, (CustomSearchView) objArrM11671C13[5]);
                c22538mc.f74681e0 = -1L;
                c22538mc.f74617a0.setTag(null);
                view.setTag(R.id.dataBinding, c22538mc);
                c22538mc.mo11697x();
                return c22538mc;
            case C13449BR.section /* 372 */:
                if ("layout/search_list_a_0".equals(obj)) {
                    return new C22555nc(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for search_list_a is invalid. Received: "));
            case C13449BR.seekBarChangeListener /* 373 */:
                if ("layout/search_list_a_item_0".equals(obj)) {
                    return new C22572oc(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for search_list_a_item is invalid. Received: "));
            case C13449BR.seekBarHorizontalPadding /* 374 */:
                if ("layout/search_list_hint_0".equals(obj)) {
                    return new C22589pc(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for search_list_hint is invalid. Received: "));
            case C13449BR.seekable /* 375 */:
                if ("layout/search_offline_layout_0".equals(obj)) {
                    return new C22623rc(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for search_offline_layout is invalid. Received: "));
            case C13449BR.seeking /* 376 */:
                if ("layout/select_playlist_list_item_0".equals(obj)) {
                    return new C22657tc(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for select_playlist_list_item is invalid. Received: "));
            case C13449BR.shareCount /* 377 */:
                if ("layout/settings_fragment_0".equals(obj)) {
                    return new C22674uc(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for settings_fragment is invalid. Received: "));
            case C13449BR.sharedPlaylist /* 378 */:
                if (!"layout/settings_sub_page_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for settings_sub_page is invalid. Received: "));
                }
                Object[] objArrM11671C14 = ViewDataBinding.m11671C(interfaceC8877f, view, 2, null, C22691vc.f75421Z);
                CoordinatorLayout coordinatorLayout3 = (CoordinatorLayout) objArrM11671C14[0];
                C22691vc c22691vc = new C22691vc(interfaceC8877f, view, coordinatorLayout3);
                c22691vc.f75422Y = -1L;
                c22691vc.f74637X.setTag(null);
                view.setTag(R.id.dataBinding, c22691vc);
                c22691vc.mo11697x();
                return c22691vc;
            case C13449BR.sharingCharLimit /* 379 */:
                if ("layout/share_action_sheet_header_0".equals(obj)) {
                    return new C22708wc(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for share_action_sheet_header is invalid. Received: "));
            case C13449BR.showBottomMargin /* 380 */:
                if (!"layout-v28/share_lyrics_line_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for share_lyrics_line is invalid. Received: "));
                }
                Object[] objArrM11671C15 = ViewDataBinding.m11671C(interfaceC8877f, view, 6, null, C22742yc.f75666m0);
                C22742yc c22742yc = new C22742yc(interfaceC8877f, view, (View) objArrM11671C15[5], (FrameLayout) objArrM11671C15[0], (MaterialCardView) objArrM11671C15[4], (RoundedRectangleMaskingFrameLayout) objArrM11671C15[3], (CustomTextView) objArrM11671C15[2], (MaterialCardView) objArrM11671C15[1]);
                c22742yc.f75667l0 = -1L;
                c22742yc.f75565Y.setTag(null);
                c22742yc.f75566Z.setTag(null);
                c22742yc.f75567a0.setTag(null);
                c22742yc.f75568b0.setTag(null);
                c22742yc.f75569c0.setTag(null);
                view.setTag(R.id.dataBinding, c22742yc);
                c22742yc.mo11697x();
                return c22742yc;
            case C13449BR.showButton /* 381 */:
                if (!"layout/share_lyrics_line_overlay_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for share_lyrics_line_overlay is invalid. Received: "));
                }
                Object[] objArrM11671C16 = ViewDataBinding.m11671C(interfaceC8877f, view, 4, null, C21882Ac.f71276d0);
                C21882Ac c21882Ac = new C21882Ac(interfaceC8877f, view, (ImageView) objArrM11671C16[2], (CustomTextView) objArrM11671C16[1], (CardView) objArrM11671C16[0], (ImageView) objArrM11671C16[3]);
                c21882Ac.f71277c0 = -1L;
                c21882Ac.f75793Y.setTag(null);
                c21882Ac.f75794Z.setTag(null);
                view.setTag(R.id.dataBinding, c21882Ac);
                c21882Ac.mo11697x();
                return c21882Ac;
            case 382:
                if (!"layout/shareplay_session_manager_fragment_layout_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for shareplay_session_manager_fragment_layout is invalid. Received: "));
                }
                Object[] objArrM11671C17 = ViewDataBinding.m11671C(interfaceC8877f, view, 12, null, C21916Cc.f71434d0);
                ImageView imageView = (ImageView) objArrM11671C17[2];
                FrameLayout frameLayout = (FrameLayout) objArrM11671C17[0];
                EpoxyRecyclerView epoxyRecyclerView = (EpoxyRecyclerView) objArrM11671C17[7];
                ImageView imageView2 = (ImageView) objArrM11671C17[11];
                LinearLayout linearLayout2 = (LinearLayout) objArrM11671C17[9];
                C21916Cc c21916Cc = new C21916Cc(interfaceC8877f, view, imageView, frameLayout, epoxyRecyclerView, imageView2, linearLayout2);
                c21916Cc.f71435c0 = -1L;
                c21916Cc.f71367Y.setTag(null);
                view.setTag(R.id.dataBinding, c21916Cc);
                c21916Cc.mo11697x();
                return c21916Cc;
            case 383:
                if (!"layout/shareplay_session_manager_list_item_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for shareplay_session_manager_list_item is invalid. Received: "));
                }
                Object[] objArrM11671C18 = ViewDataBinding.m11671C(interfaceC8877f, view, 10, null, C21950Ec.f71585n0);
                DividerView dividerView = (DividerView) objArrM11671C18[7];
                CustomTextButton customTextButton = (CustomTextButton) objArrM11671C18[6];
                Monogram monogram = (Monogram) objArrM11671C18[3];
                CustomImageView customImageView = (CustomImageView) objArrM11671C18[2];
                ImageView imageView3 = (ImageView) objArrM11671C18[1];
                ConstraintLayout constraintLayout = (ConstraintLayout) objArrM11671C18[0];
                CustomTextView customTextView4 = (CustomTextView) objArrM11671C18[5];
                CustomTextView customTextView5 = (CustomTextView) objArrM11671C18[4];
                C21950Ec c21950Ec = new C21950Ec(interfaceC8877f, view, dividerView, customTextButton, monogram, customImageView, imageView3, constraintLayout, customTextView4, customTextView5);
                c21950Ec.f71586m0 = -1L;
                c21950Ec.f71493X.setTag(null);
                c21950Ec.f71494Y.setTag(null);
                c21950Ec.f71495Z.setTag(null);
                c21950Ec.f71496a0.setTag(null);
                c21950Ec.f71497b0.setTag(null);
                c21950Ec.f71498c0.setTag(null);
                c21950Ec.f71499d0.setTag(null);
                c21950Ec.f71500e0.setTag(null);
                view.setTag(R.id.dataBinding, c21950Ec);
                c21950Ec.mo11697x();
                return c21950Ec;
            case C13449BR.showDescription /* 384 */:
                if (!"layout/show_library_detail_page_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for show_library_detail_page is invalid. Received: "));
                }
                Object[] objArrM11671C19 = ViewDataBinding.m11671C(interfaceC8877f, view, 7, null, C21967Fc.f71650a0);
                CoordinatorLayout coordinatorLayout4 = (CoordinatorLayout) objArrM11671C19[1];
                View view4 = (View) objArrM11671C19[2];
                C21967Fc c21967Fc = new C21967Fc(interfaceC8877f, view, coordinatorLayout4, view4);
                c21967Fc.f71651Z = -1L;
                ((CoordinatorLayout) c21967Fc.f73590X).setTag(null);
                ((LinearLayout) objArrM11671C19[0]).setTag(null);
                view.setTag(R.id.dataBinding, c21967Fc);
                c21967Fc.mo11697x();
                return c21967Fc;
            case 385:
                if ("layout/showcase_0".equals(obj)) {
                    return new C22001Hc(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for showcase is invalid. Received: "));
            case 386:
                if ("layout/showcase_hero_list_view_0".equals(obj)) {
                    return new C22035Jc(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for showcase_hero_list_view is invalid. Received: "));
            case 387:
                if (!"layout/showcase_param_basic_types_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for showcase_param_basic_types is invalid. Received: "));
                }
                Object[] objArrM11671C20 = ViewDataBinding.m11671C(interfaceC8877f, view, 16, null, C22069Lc.f72154t0);
                CustomTextView customTextView6 = (CustomTextView) objArrM11671C20[1];
                CustomImageView customImageView2 = (CustomImageView) objArrM11671C20[4];
                CustomTextView customTextView7 = (CustomTextView) objArrM11671C20[8];
                CustomTextView customTextView8 = (CustomTextView) objArrM11671C20[7];
                View view5 = (View) objArrM11671C20[6];
                ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrM11671C20[0];
                ConstraintLayout constraintLayout3 = (ConstraintLayout) objArrM11671C20[12];
                C22069Lc c22069Lc = new C22069Lc(interfaceC8877f, view, customTextView6, customImageView2, customTextView7, customTextView8, view5, constraintLayout2, constraintLayout3, (CustomTextView) objArrM11671C20[3], (CustomImageView) objArrM11671C20[9], (CustomTextView) objArrM11671C20[2], (TextureView) objArrM11671C20[5]);
                c22069Lc.f72155s0 = -1L;
                c22069Lc.f72065X.setTag(null);
                c22069Lc.f72066Y.setTag(null);
                c22069Lc.f72067Z.setTag(null);
                c22069Lc.f72068a0.setTag(null);
                c22069Lc.f72069b0.setTag(null);
                c22069Lc.f72070c0.setTag(null);
                c22069Lc.f72072e0.setTag(null);
                c22069Lc.f72073f0.setTag(null);
                c22069Lc.f72074g0.setTag(null);
                c22069Lc.f72075h0.setTag(null);
                view.setTag(R.id.dataBinding, c22069Lc);
                c22069Lc.mo11697x();
                return c22069Lc;
            case 388:
                if ("layout/showcase_swiping_grid_0".equals(obj)) {
                    return new C22103Nc(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for showcase_swiping_grid is invalid. Received: "));
            case 389:
                if ("layout/shows_bookmark_bar_0".equals(obj)) {
                    return new C22137Pc(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for shows_bookmark_bar is invalid. Received: "));
            case C13449BR.showMoreOptionsButton /* 390 */:
                if (!"layout/shows_header_page_bottom_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for shows_header_page_bottom is invalid. Received: "));
                }
                Object[] objArrM11671C21 = ViewDataBinding.m11671C(interfaceC8877f, view, 6, null, null);
                C22170Rc c22170Rc = new C22170Rc(interfaceC8877f, view, (CustomTextView) objArrM11671C21[4], (CustomTextView) objArrM11671C21[5], (CustomTextView) objArrM11671C21[2], (CustomTextView) objArrM11671C21[1], (CustomTextView) objArrM11671C21[3]);
                c22170Rc.f72734d0 = -1L;
                c22170Rc.f72650X.setTag(null);
                c22170Rc.f72651Y.setTag(null);
                c22170Rc.f72652Z.setTag(null);
                ((FlexboxLayout) objArrM11671C21[0]).setTag(null);
                c22170Rc.f72653a0.setTag(null);
                c22170Rc.f72654b0.setTag(null);
                view.setTag(R.id.dataBinding, c22170Rc);
                c22170Rc.mo11697x();
                return c22170Rc;
            case 391:
                if ("layout/shows_item_0".equals(obj)) {
                    return new C22187Sc(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for shows_item is invalid. Received: "));
            case C13449BR.showProviderVisibility /* 392 */:
                if ("layout/shows_list_0".equals(obj)) {
                    return new C22204Tc(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for shows_list is invalid. Received: "));
            case C13449BR.showShareButtons /* 393 */:
                if ("layout/shows_main_layout_0".equals(obj)) {
                    return new C22221Uc(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for shows_main_layout is invalid. Received: "));
            case 394:
                if ("layout/shuffle_all_0".equals(obj)) {
                    return new C22238Vc(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for shuffle_all is invalid. Received: "));
            case C13449BR.showcaseFootnote /* 395 */:
                if (!"layout/simple_center_title_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for simple_center_title is invalid. Received: "));
                }
                C22272Xc c22272Xc = new C22272Xc(interfaceC8877f, view, (CustomTextView) ViewDataBinding.m11671C(interfaceC8877f, view, 1, null, null)[0]);
                c22272Xc.f73283Z = -1L;
                c22272Xc.f73160X.setTag(null);
                view.setTag(R.id.dataBinding, c22272Xc);
                c22272Xc.mo11697x();
                return c22272Xc;
            case C13449BR.showcaseFootnoteVisibility /* 396 */:
                if (!"layout/sleep_timer_dialog_fragment_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for sleep_timer_dialog_fragment is invalid. Received: "));
                }
                Object[] objArrM11671C22 = ViewDataBinding.m11671C(interfaceC8877f, view, 4, null, C22289Yc.f73359Z);
                C22289Yc c22289Yc = new C22289Yc(interfaceC8877f, view, (View) objArrM11671C22[1]);
                c22289Yc.f73360Y = -1L;
                ((ConstraintLayout) objArrM11671C22[0]).setTag(null);
                view.setTag(R.id.dataBinding, c22289Yc);
                c22289Yc.mo11697x();
                return c22289Yc;
            case C13449BR.showcaseTimeCaption /* 397 */:
                if (!"layout/small_list_app_grid_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for small_list_app_grid is invalid. Received: "));
                }
                Object[] objArrM11671C23 = ViewDataBinding.m11671C(interfaceC8877f, view, 3, null, null);
                C22324ad c22324ad = new C22324ad(view, (ImageView) objArrM11671C23[1], (ConstraintLayout) objArrM11671C23[0], interfaceC8877f, (CustomTextView) objArrM11671C23[2]);
                c22324ad.f73562c0 = -1L;
                c22324ad.f73473X.setTag(null);
                c22324ad.f73474Y.setTag(null);
                c22324ad.f73475Z.setTag(null);
                view.setTag(R.id.dataBinding, c22324ad);
                c22324ad.mo11697x();
                return c22324ad;
            case C13449BR.shuffleActionAllowed /* 398 */:
                if (!"layout/small_list_app_grid_spacer_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for small_list_app_grid_spacer is invalid. Received: "));
                }
                C22342bd c22342bd = new C22342bd(interfaceC8877f, view, (androidx.legacy.widget.Space) ViewDataBinding.m11671C(interfaceC8877f, view, 1, null, null)[0]);
                c22342bd.f73649Y = -1L;
                ((androidx.legacy.widget.Space) c22342bd.f72110X).setTag(null);
                view.setTag(R.id.dataBinding, c22342bd);
                c22342bd.mo11697x();
                return c22342bd;
            case C13449BR.sideImage /* 399 */:
                if ("layout/small_list_c_item_0".equals(obj)) {
                    return new C22360cd(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for small_list_c_item is invalid. Received: "));
            case C13449BR.sidePadding /* 400 */:
                if (!"layout/small_list_d_history_item_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for small_list_d_history_item is invalid. Received: "));
                }
                Object[] objArrM11671C24 = ViewDataBinding.m11671C(interfaceC8877f, view, 4, null, null);
                C22396ed c22396ed = new C22396ed(view, (ConstraintLayout) objArrM11671C24[0], interfaceC8877f, (CustomImageView) objArrM11671C24[1], (CustomTextView) objArrM11671C24[3], (CustomTextView) objArrM11671C24[2]);
                c22396ed.f73959c0 = -1L;
                c22396ed.m11689k(InterfaceC22696w0.class);
                c22396ed.f73876X.setTag(null);
                c22396ed.f73877Y.setTag(null);
                c22396ed.f73878Z.setTag(null);
                c22396ed.f73879a0.setTag(null);
                view.setTag(R.id.dataBinding, c22396ed);
                c22396ed.mo11697x();
                return c22396ed;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: i */
    public static ViewDataBinding m15210i(InterfaceC8877f interfaceC8877f, View view, int i10, Object obj) {
        switch (i10) {
            case 401:
                if ("layout/small_list_d_item_0".equals(obj)) {
                    return new C22432gd(interfaceC8877f, view);
                }
                if ("layout-w600dp/small_list_d_item_0".equals(obj)) {
                    return new C22450hd(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for small_list_d_item is invalid. Received: "));
            case 402:
                if ("layout/small_list_d_item_collection_0".equals(obj)) {
                    return new C22486jd(interfaceC8877f, view);
                }
                if ("layout-w600dp/small_list_d_item_collection_0".equals(obj)) {
                    return new C22504kd(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for small_list_d_item_collection is invalid. Received: "));
            case C13449BR.skipTopPadding /* 403 */:
                if ("layout/small_list_d_item_download_0".equals(obj)) {
                    return new C22539md(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for small_list_d_item_download is invalid. Received: "));
            case 404:
                if ("layout-w600dp/small_list_d_item_end_0".equals(obj)) {
                    return new C22573od(interfaceC8877f, view);
                }
                if ("layout-w834dp/small_list_d_item_end_0".equals(obj)) {
                    return new C22590pd(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for small_list_d_item_end is invalid. Received: "));
            case 405:
                if ("layout/small_list_d_item_extra_padding_0".equals(obj)) {
                    return new C22624rd(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for small_list_d_item_extra_padding is invalid. Received: "));
            case C13449BR.softKeyboardHeight /* 406 */:
                if ("layout-w834dp/small_list_d_mid_0".equals(obj)) {
                    Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 2, null, null);
                    C22675ud c22675ud = new C22675ud(interfaceC8877f, view, (CustomTextView) objArrM11671C[1]);
                    c22675ud.f75366Z = -1L;
                    c22675ud.m11689k(InterfaceC22696w0.class);
                    c22675ud.f75194X.setTag(null);
                    ((FrameLayout) objArrM11671C[0]).setTag(null);
                    view.setTag(R.id.dataBinding, c22675ud);
                    c22675ud.mo11697x();
                    return c22675ud;
                }
                if (!"layout-w600dp/small_list_d_mid_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for small_list_d_mid is invalid. Received: "));
                }
                Object[] objArrM11671C2 = ViewDataBinding.m11671C(interfaceC8877f, view, 1, null, null);
                C22658td c22658td = new C22658td(interfaceC8877f, view, null);
                c22658td.f75288Z = -1L;
                ((FrameLayout) objArrM11671C2[0]).setTag(null);
                view.setTag(R.id.dataBinding, c22658td);
                c22658td.mo11697x();
                return c22658td;
            case 407:
                if (!"layout-w600dp/small_list_d_mid_collection_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for small_list_d_mid_collection is invalid. Received: "));
                }
                Object[] objArrM11671C3 = ViewDataBinding.m11671C(interfaceC8877f, view, 1, null, null);
                C22709wd c22709wd = new C22709wd(interfaceC8877f, view, 1);
                c22709wd.f75504Y = -1L;
                ((FrameLayout) objArrM11671C3[0]).setTag(null);
                view.setTag(R.id.dataBinding, c22709wd);
                c22709wd.mo11697x();
                return c22709wd;
            case C13449BR.sortOrdering /* 408 */:
                if ("layout-w600dp/small_list_d_start_0".equals(obj)) {
                    return new C22743yd(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for small_list_d_start is invalid. Received: "));
            case C13449BR.sourceData /* 409 */:
                if ("layout-w600dp/small_list_d_start_collection_0".equals(obj)) {
                    return new C21883Ad(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for small_list_d_start_collection is invalid. Received: "));
            case 410:
                if ("layout/small_list_d_upnext_item_0".equals(obj)) {
                    return new C21917Cd(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for small_list_d_upnext_item is invalid. Received: "));
            case C13449BR.spotlightSubtitle /* 411 */:
                if ("layout/small_list_d_upnext_shareplay_item_0".equals(obj)) {
                    return new C21951Ed(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for small_list_d_upnext_shareplay_item is invalid. Received: "));
            case C13449BR.spotlightTitle /* 412 */:
                if ("layout/small_list_e_item_0".equals(obj)) {
                    return new C21985Gd(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for small_list_e_item is invalid. Received: "));
            case C13449BR.startMargin /* 413 */:
                if ("layout/small_list_f_item_0".equals(obj)) {
                    return new C22002Hd(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for small_list_f_item is invalid. Received: "));
            case C13449BR.startTime /* 414 */:
                if ("layout/small_list_footer_item_0".equals(obj)) {
                    return new C22019Id(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for small_list_footer_item is invalid. Received: "));
            case C13449BR.stationProviderName /* 415 */:
                if ("layout/small_list_h_item_0".equals(obj)) {
                    return new C22053Kd(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for small_list_h_item is invalid. Received: "));
            case C13449BR.stationSubTitle /* 416 */:
                if ("layout/small_list_h_item_centered_0".equals(obj)) {
                    return new C22087Md(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for small_list_h_item_centered is invalid. Received: "));
            case C13449BR.stationTitle /* 417 */:
                if ("layout/small_list_item_no_artwork_0".equals(obj)) {
                    return new C22121Od(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for small_list_item_no_artwork is invalid. Received: "));
            case C13449BR.statusBarHeight /* 418 */:
                if ("layout/small_switch_0".equals(obj)) {
                    return new C22155Qd(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for small_switch is invalid. Received: "));
            case C13449BR.statusMessage /* 419 */:
                if (!"layout/social_badges_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for social_badges is invalid. Received: "));
                }
                Object[] objArrM11671C4 = ViewDataBinding.m11671C(interfaceC8877f, view, 7, null, null);
                C22188Sd c22188Sd = new C22188Sd(interfaceC8877f, view, (CustomImageView) objArrM11671C4[1], (CustomImageView) objArrM11671C4[3], (CustomImageView) objArrM11671C4[5], (Monogram) objArrM11671C4[2], (Monogram) objArrM11671C4[4], (Monogram) objArrM11671C4[6], (ConstraintLayout) objArrM11671C4[0]);
                c22188Sd.f72827h0 = -1L;
                c22188Sd.f72735X.setTag(null);
                c22188Sd.f72736Y.setTag(null);
                c22188Sd.f72737Z.setTag(null);
                c22188Sd.f72738a0.setTag(null);
                c22188Sd.f72739b0.setTag(null);
                c22188Sd.f72740c0.setTag(null);
                c22188Sd.f72741d0.setTag(null);
                view.setTag(R.id.dataBinding, c22188Sd);
                c22188Sd.mo11697x();
                return c22188Sd;
            case C13449BR.structureController /* 420 */:
                if ("layout/social_network_item_0".equals(obj)) {
                    return new C22205Td(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for social_network_item is invalid. Received: "));
            case C13449BR.subImageUrl /* 421 */:
                if ("layout/social_profile_cta_0".equals(obj)) {
                    return new C22222Ud(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for social_profile_cta is invalid. Received: "));
            case C13449BR.subText /* 422 */:
                if ("layout/social_swiping_grid_item_0".equals(obj)) {
                    return new C22239Vd(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for social_swiping_grid_item is invalid. Received: "));
            case C13449BR.subTitle /* 423 */:
                if ("layout/song_credits_fragment_0".equals(obj)) {
                    return new C22256Wd(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for song_credits_fragment is invalid. Received: "));
            case C13449BR.subtitle /* 424 */:
                if ("layout-sw600dp/song_credits_page_header_0".equals(obj)) {
                    Object[] objArrM11671C5 = ViewDataBinding.m11671C(interfaceC8877f, view, 9, C22307Zd.f73478i0, C22307Zd.f73479j0);
                    CustomImageView customImageView = (CustomImageView) objArrM11671C5[1];
                    ConstraintLayout constraintLayout = (ConstraintLayout) objArrM11671C5[0];
                    CustomTextView customTextView = (CustomTextView) objArrM11671C5[2];
                    CustomTextView customTextView2 = (CustomTextView) objArrM11671C5[3];
                    C22307Zd c22307Zd = new C22307Zd(interfaceC8877f, view, customImageView, constraintLayout, customTextView, customTextView2, (AbstractC22402f1) objArrM11671C5[4]);
                    c22307Zd.f73480h0 = -1L;
                    c22307Zd.f73284X.setTag(null);
                    c22307Zd.f73285Y.setTag(null);
                    c22307Zd.f73286Z.setTag(null);
                    c22307Zd.f73287a0.setTag(null);
                    AbstractC22402f1 abstractC22402f1 = c22307Zd.f73288b0;
                    if (abstractC22402f1 != null) {
                        abstractC22402f1.f31024l = c22307Zd;
                    }
                    view.setTag(R.id.dataBinding, c22307Zd);
                    c22307Zd.mo11697x();
                    return c22307Zd;
                }
                if (!"layout/song_credits_page_header_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for song_credits_page_header is invalid. Received: "));
                }
                Object[] objArrM11671C6 = ViewDataBinding.m11671C(interfaceC8877f, view, 11, C22290Yd.f73361i0, C22290Yd.f73362j0);
                CustomImageView customImageView2 = (CustomImageView) objArrM11671C6[1];
                ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrM11671C6[0];
                CustomTextView customTextView3 = (CustomTextView) objArrM11671C6[2];
                CustomTextView customTextView4 = (CustomTextView) objArrM11671C6[3];
                AbstractC22402f1 abstractC22402f2 = (AbstractC22402f1) objArrM11671C6[4];
                C22290Yd c22290Yd = new C22290Yd(interfaceC8877f, view, customImageView2, constraintLayout2, customTextView3, customTextView4, abstractC22402f2);
                c22290Yd.f73363h0 = -1L;
                c22290Yd.f73284X.setTag(null);
                c22290Yd.f73285Y.setTag(null);
                c22290Yd.f73286Z.setTag(null);
                c22290Yd.f73287a0.setTag(null);
                AbstractC22402f1 abstractC22402f3 = c22290Yd.f73288b0;
                if (abstractC22402f3 != null) {
                    abstractC22402f3.f31024l = c22290Yd;
                }
                view.setTag(R.id.dataBinding, c22290Yd);
                c22290Yd.mo11697x();
                return c22290Yd;
            case C13449BR.subtitle2 /* 425 */:
                if ("layout/spacer_upnext_last_item_0".equals(obj)) {
                    return new C22325ae(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for spacer_upnext_last_item is invalid. Received: "));
            case C13449BR.subtitleResId /* 426 */:
                if ("layout/stack_feature_b_vertical_0".equals(obj)) {
                    return new C22343be(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for stack_feature_b_vertical is invalid. Received: "));
            case C13449BR.subtitleVisibility /* 427 */:
                if ("layout/stacked_grid_b_0".equals(obj)) {
                    return new C22361ce(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for stacked_grid_b is invalid. Received: "));
            case C13449BR.symbolImageRes /* 428 */:
                if ("layout/stacked_grid_f_0".equals(obj)) {
                    return new C22415fe(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for stacked_grid_f is invalid. Received: "));
            case C13449BR.tagline /* 429 */:
                if ("layout/stacked_grid_f4_0".equals(obj)) {
                    return new C22397ee(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for stacked_grid_f4 is invalid. Received: "));
            case C13449BR.text /* 430 */:
                if (!"layout/stacked_grid_f_video_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for stacked_grid_f_video is invalid. Received: "));
                }
                Object[] objArrM11671C7 = ViewDataBinding.m11671C(interfaceC8877f, view, 5, null, C22451he.f74269g0);
                CustomTextView customTextView5 = (CustomTextView) objArrM11671C7[3];
                CustomTextView customTextView6 = (CustomTextView) objArrM11671C7[2];
                C22451he c22451he = new C22451he(interfaceC8877f, view, customTextView5, customTextView6, (CustomImageView) objArrM11671C7[1]);
                c22451he.f74270f0 = -1L;
                c22451he.f74176X.setTag(null);
                c22451he.f74177Y.setTag(null);
                c22451he.f74178Z.setTag(null);
                ((FrameLayout) objArrM11671C7[0]).setTag(null);
                view.setTag(R.id.dataBinding, c22451he);
                c22451he.mo11697x();
                return c22451he;
            case C13449BR.textColor /* 431 */:
                if (!"layout/stacked_reactions_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for stacked_reactions is invalid. Received: "));
                }
                Object[] objArrM11671C8 = ViewDataBinding.m11671C(interfaceC8877f, view, 5, null, null);
                C22487je c22487je = new C22487je(view, (ImageView) objArrM11671C8[3], (ImageView) objArrM11671C8[1], (ImageView) objArrM11671C8[2], (ConstraintLayout) objArrM11671C8[0], interfaceC8877f, (CustomTextView) objArrM11671C8[4]);
                c22487je.f74448g0 = -1L;
                c22487je.f74360X.setTag(null);
                c22487je.f74361Y.setTag(null);
                c22487je.f74362Z.setTag(null);
                c22487je.f74363a0.setTag(null);
                c22487je.f74364b0.setTag(null);
                view.setTag(R.id.dataBinding, c22487je);
                c22487je.mo11697x();
                return c22487je;
            case C13449BR.textColorOverride /* 432 */:
                if (!"layout/store_page_layout_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for store_page_layout is invalid. Received: "));
                }
                Object[] objArrM11671C9 = ViewDataBinding.m11671C(interfaceC8877f, view, 5, null, C22505ke.f74524Z);
                RelativeLayout relativeLayout = (RelativeLayout) objArrM11671C9[0];
                C22505ke c22505ke = new C22505ke(interfaceC8877f, view, relativeLayout);
                c22505ke.f74525Y = -1L;
                ((RelativeLayout) c22505ke.f72110X).setTag(null);
                view.setTag(R.id.dataBinding, c22505ke);
                c22505ke.mo11697x();
                return c22505ke;
            case C13449BR.thumbnailBGColor /* 433 */:
                if (!"layout/subheader_with_button_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for subheader_with_button is invalid. Received: "));
                }
                Object[] objArrM11671C10 = ViewDataBinding.m11671C(interfaceC8877f, view, 6, null, C22523le.f74633g0);
                CustomTextButton customTextButton = (CustomTextButton) objArrM11671C10[3];
                View view2 = (View) objArrM11671C10[4];
                C22523le c22523le = new C22523le(interfaceC8877f, view, customTextButton, view2, (ConstraintLayout) objArrM11671C10[0], (CustomTextView) objArrM11671C10[2], (CustomTextView) objArrM11671C10[1]);
                c22523le.f74634f0 = -1L;
                ((CustomTextButton) c22523le.f75134Y).setTag(null);
                ((ConstraintLayout) c22523le.f75136a0).setTag(null);
                c22523le.f75133X.setTag(null);
                ((CustomTextView) c22523le.f75137b0).setTag(null);
                view.setTag(R.id.dataBinding, c22523le);
                c22523le.mo11697x();
                return c22523le;
            case C13449BR.thumbnailImageUrl /* 434 */:
                if (!"layout/subscription_upsell_button_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for subscription_upsell_button is invalid. Received: "));
                }
                Object[] objArrM11671C11 = ViewDataBinding.m11671C(interfaceC8877f, view, 7, null, C22557ne.f74794g0);
                ImageView imageView = (ImageView) objArrM11671C11[2];
                ImageView imageView2 = (ImageView) objArrM11671C11[1];
                ImageView imageView3 = (ImageView) objArrM11671C11[4];
                C22557ne c22557ne = new C22557ne(view, imageView, imageView2, imageView3, (ConstraintLayout) objArrM11671C11[0], interfaceC8877f, (CustomTextView) objArrM11671C11[3]);
                c22557ne.f74795f0 = -1L;
                c22557ne.f74688X.setTag(null);
                c22557ne.f74689Y.setTag(null);
                c22557ne.f74690Z.setTag(null);
                c22557ne.f74691a0.setTag(null);
                c22557ne.f74692b0.setTag(null);
                view.setTag(R.id.dataBinding, c22557ne);
                c22557ne.mo11697x();
                return c22557ne;
            case C13449BR.tileBG /* 435 */:
                if ("layout/suggested_songs_bottom_background_0".equals(obj)) {
                    return new C22574oe(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for suggested_songs_bottom_background is invalid. Received: "));
            case C13449BR.tileDescription /* 436 */:
                if (!"layout/suggested_songs_picker_swoosh_header_0".equals(obj)) {
                    throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for suggested_songs_picker_swoosh_header is invalid. Received: "));
                }
                Object[] objArrM11671C12 = ViewDataBinding.m11671C(interfaceC8877f, view, 5, null, C22608qe.f75022e0);
                C22608qe c22608qe = new C22608qe(interfaceC8877f, view, (ConstraintLayout) objArrM11671C12[0], (CustomTextView) objArrM11671C12[2], (CustomTextView) objArrM11671C12[1], (TintableImageView) objArrM11671C12[3]);
                c22608qe.f75023d0 = -1L;
                c22608qe.f74927X.setTag(null);
                c22608qe.f74928Y.setTag(null);
                c22608qe.f74929Z.setTag(null);
                c22608qe.f74930a0.setTag(null);
                view.setTag(R.id.dataBinding, c22608qe);
                c22608qe.mo11697x();
                return c22608qe;
            case C13449BR.tileTitle /* 437 */:
                if ("layout/super_hero_container_a_0".equals(obj)) {
                    return new C22642se(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for super_hero_container_a is invalid. Received: "));
            case C13449BR.tileUrl /* 438 */:
                if ("layout/swiping_chart_a2_b_0".equals(obj)) {
                    return new C22659te(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for swiping_chart_a2_b is invalid. Received: "));
            case C13449BR.tilesPerRow /* 439 */:
                if ("layout/swiping_chart_expanded_0".equals(obj)) {
                    return new C22693ve(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for swiping_chart_expanded is invalid. Received: "));
            case C13449BR.timeCaption /* 440 */:
                if ("layout/swiping_chart_item_a2_0".equals(obj)) {
                    return new C22727xe(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for swiping_chart_item_a2 is invalid. Received: "));
            case C13449BR.title /* 441 */:
                if ("layout/swiping_chart_list_a2_0".equals(obj)) {
                    return new C22761ze(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for swiping_chart_list_a2 is invalid. Received: "));
            case C13449BR.titleExistsInImage /* 442 */:
                if ("layout/swiping_download_progress_button_0".equals(obj)) {
                    return new C21901Be(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for swiping_download_progress_button is invalid. Received: "));
            case C13449BR.titleResId /* 443 */:
                if ("layout/swiping_feature_a_c_0".equals(obj)) {
                    return new C21935De(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for swiping_feature_a_c is invalid. Received: "));
            case C13449BR.topBody /* 444 */:
                if ("layout/swiping_feature_b_0".equals(obj)) {
                    return new C21969Fe(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for swiping_feature_b is invalid. Received: "));
            case C13449BR.topImage /* 445 */:
                if ("layout/swiping_feature_b_catalog_0".equals(obj)) {
                    return new C22003He(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for swiping_feature_b_catalog is invalid. Received: "));
            case C13449BR.topPadding /* 446 */:
                if ("layout/swiping_feature_b_j_0".equals(obj)) {
                    return new C22020Ie(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for swiping_feature_b_j is invalid. Received: "));
            case C13449BR.topTitle /* 447 */:
                if ("layout/swiping_feature_d_0".equals(obj)) {
                    return new C22037Je(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for swiping_feature_d is invalid. Received: "));
            case C13449BR.totalTime /* 448 */:
                if ("layout/swiping_grid_a_c_0".equals(obj)) {
                    return new C22071Le(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for swiping_grid_a_c is invalid. Received: "));
            case C13449BR.totalTimeFormatted /* 449 */:
                if ("layout/swiping_grid_a_catalog_only_0".equals(obj)) {
                    return new C22105Ne(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for swiping_grid_a_catalog_only is invalid. Received: "));
            case C13449BR.trackProfileOwner /* 450 */:
                if ("layout/swiping_grid_a_standard_0".equals(obj)) {
                    return new C22139Pe(interfaceC8877f, view);
                }
                throw new IllegalArgumentException(C1505A.m2595b(obj, "The tag for swiping_grid_a_standard is invalid. Received: "));
            default:
                return null;
        }
    }

    @Override // androidx.databinding.AbstractC8876e
    public final List<AbstractC8876e> collectDependencies() {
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

    @Override // androidx.databinding.AbstractC8876e
    public final String convertBrIdToString(int i10) {
        return C10554a.f38558a.get(i10);
    }

    @Override // androidx.databinding.AbstractC8876e
    public final ViewDataBinding getDataBinder(InterfaceC8877f interfaceC8877f, View view, int i10) {
        int i11 = f38557a.get(i10);
        if (i11 <= 0) {
            return null;
        }
        Object tag = view.getTag();
        if (tag == null) {
            throw new RuntimeException("view must have a tag");
        }
        switch ((i11 - 1) / 50) {
            case 0:
                return m15202a(interfaceC8877f, view, i11, tag);
            case 1:
                return m15203b(interfaceC8877f, view, i11, tag);
            case 2:
                return m15204c(interfaceC8877f, view, i11, tag);
            case 3:
                return m15205d(interfaceC8877f, view, i11, tag);
            case 4:
                return m15206e(interfaceC8877f, view, i11, tag);
            case 5:
                return m15207f(interfaceC8877f, view, i11, tag);
            case 6:
                return m15208g(interfaceC8877f, view, i11, tag);
            case 7:
                return m15209h(interfaceC8877f, view, i11, tag);
            case 8:
                return m15210i(interfaceC8877f, view, i11, tag);
            case 9:
                switch (i11) {
                    case C13449BR.tracklistGradientVisible /* 451 */:
                        if (!"layout/swiping_grid_b_multiroom_0".equals(tag)) {
                            throw new IllegalArgumentException(C1505A.m2595b(tag, "The tag for swiping_grid_b_multiroom is invalid. Received: "));
                        }
                        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 6, null, C22172Re.f72745o0);
                        CustomTextView customTextView = (CustomTextView) objArrM11671C[4];
                        CustomImageView customImageView = (CustomImageView) objArrM11671C[1];
                        C22172Re c22172Re = new C22172Re(interfaceC8877f, view, customTextView, customImageView, (CustomTextView) objArrM11671C[3], (ConstraintLayout) objArrM11671C[0], (CustomTextView) objArrM11671C[2]);
                        c22172Re.f72746n0 = -1L;
                        c22172Re.f72658X.setTag(null);
                        c22172Re.f72659Y.setTag(null);
                        c22172Re.f72660Z.setTag(null);
                        c22172Re.f72661a0.setTag(null);
                        c22172Re.f72662b0.setTag(null);
                        view.setTag(R.id.dataBinding, c22172Re);
                        c22172Re.mo11697x();
                        return c22172Re;
                    case C13449BR.translation /* 452 */:
                        if (!"layout/swiping_grid_b_standard_0".equals(tag)) {
                            throw new IllegalArgumentException(C1505A.m2595b(tag, "The tag for swiping_grid_b_standard is invalid. Received: "));
                        }
                        Object[] objArrM11671C2 = ViewDataBinding.m11671C(interfaceC8877f, view, 7, C22206Te.f72907r0, C22206Te.f72908s0);
                        AbstractC22714x1 abstractC22714x1 = (AbstractC22714x1) objArrM11671C2[5];
                        CustomTextView customTextView2 = (CustomTextView) objArrM11671C2[4];
                        CustomImageView customImageView2 = (CustomImageView) objArrM11671C2[1];
                        C22206Te c22206Te = new C22206Te(interfaceC8877f, view, abstractC22714x1, customTextView2, customImageView2, (CustomTextView) objArrM11671C2[3], (ConstraintLayout) objArrM11671C2[0], (CustomTextView) objArrM11671C2[2]);
                        c22206Te.f72909q0 = -1L;
                        AbstractC22714x1 abstractC22714x2 = c22206Te.f72828X;
                        if (abstractC22714x2 != null) {
                            abstractC22714x2.f31024l = c22206Te;
                        }
                        c22206Te.f72829Y.setTag(null);
                        c22206Te.f72830Z.setTag(null);
                        c22206Te.f72831a0.setTag(null);
                        c22206Te.f72832b0.setTag(null);
                        c22206Te.f72833c0.setTag(null);
                        view.setTag(R.id.dataBinding, c22206Te);
                        c22206Te.mo11697x();
                        return c22206Te;
                    case C13449BR.transportButtonColorStates /* 453 */:
                        if (!"layout/swiping_grid_d_0".equals(tag)) {
                            throw new IllegalArgumentException(C1505A.m2595b(tag, "The tag for swiping_grid_d is invalid. Received: "));
                        }
                        Object[] objArrM11671C3 = ViewDataBinding.m11671C(interfaceC8877f, view, 5, null, null);
                        C22240Ve c22240Ve = new C22240Ve(view, (FrameLayout) objArrM11671C3[1], (ConstraintLayout) objArrM11671C3[0], interfaceC8877f, (CustomImageView) objArrM11671C3[2], (CustomTextView) objArrM11671C3[3], (CustomTextView) objArrM11671C3[4]);
                        c22240Ve.f73103m0 = -1L;
                        c22240Ve.f72977X.setTag(null);
                        c22240Ve.f72978Y.setTag(null);
                        c22240Ve.f72979Z.setTag(null);
                        c22240Ve.f72980a0.setTag(null);
                        c22240Ve.f72981b0.setTag(null);
                        view.setTag(R.id.dataBinding, c22240Ve);
                        c22240Ve.mo11697x();
                        return c22240Ve;
                    case C13449BR.upcomingTime /* 454 */:
                        if ("layout/swiping_grid_e_0".equals(tag)) {
                            return new C22291Ye(interfaceC8877f, view);
                        }
                        throw new IllegalArgumentException(C1505A.m2595b(tag, "The tag for swiping_grid_e is invalid. Received: "));
                    case C13449BR.upsellTitle /* 455 */:
                        if ("layout/swiping_grid_e7_0".equals(tag)) {
                            return new C22274Xe(interfaceC8877f, view);
                        }
                        throw new IllegalArgumentException(C1505A.m2595b(tag, "The tag for swiping_grid_e7 is invalid. Received: "));
                    case C13449BR.useBigFont /* 456 */:
                        if ("layout/swiping_grid_expanded_0".equals(tag)) {
                            return new C22308Ze(interfaceC8877f, view);
                        }
                        throw new IllegalArgumentException(C1505A.m2595b(tag, "The tag for swiping_grid_expanded is invalid. Received: "));
                    case C13449BR.useKnockout /* 457 */:
                        if (!"layout/swiping_grid_l_friend_0".equals(tag)) {
                            throw new IllegalArgumentException(C1505A.m2595b(tag, "The tag for swiping_grid_l_friend is invalid. Received: "));
                        }
                        Object[] objArrM11671C4 = ViewDataBinding.m11671C(interfaceC8877f, view, 9, null, C22344bf.f73654n0);
                        ImageView imageView = (ImageView) objArrM11671C4[7];
                        CustomTextToggleButton customTextToggleButton = (CustomTextToggleButton) objArrM11671C4[6];
                        CustomImageView customImageView3 = (CustomImageView) objArrM11671C4[1];
                        Monogram monogram = (Monogram) objArrM11671C4[2];
                        MaterialCardView materialCardView = (MaterialCardView) objArrM11671C4[0];
                        ImageView imageView2 = (ImageView) objArrM11671C4[3];
                        CustomTextView customTextView3 = (CustomTextView) objArrM11671C4[5];
                        C22344bf c22344bf = new C22344bf(interfaceC8877f, view, imageView, customTextToggleButton, customImageView3, monogram, materialCardView, imageView2, customTextView3, (CustomTextView) objArrM11671C4[4]);
                        c22344bf.f73655m0 = -1L;
                        c22344bf.f73566X.setTag(null);
                        c22344bf.f73567Y.setTag(null);
                        c22344bf.f73568Z.setTag(null);
                        c22344bf.f73569a0.setTag(null);
                        c22344bf.f73570b0.setTag(null);
                        c22344bf.f73571c0.setTag(null);
                        c22344bf.f73572d0.setTag(null);
                        c22344bf.f73573e0.setTag(null);
                        view.setTag(R.id.dataBinding, c22344bf);
                        c22344bf.mo11697x();
                        return c22344bf;
                    case C13449BR.useWidePointer /* 458 */:
                        if (!"layout/swiping_grid_social_profile_0".equals(tag)) {
                            throw new IllegalArgumentException(C1505A.m2595b(tag, "The tag for swiping_grid_social_profile is invalid. Received: "));
                        }
                        Object[] objArrM11671C5 = ViewDataBinding.m11671C(interfaceC8877f, view, 6, null, null);
                        C22380df c22380df = new C22380df(interfaceC8877f, view, (CustomImageView) objArrM11671C5[2], (FrameLayout) objArrM11671C5[1], (Monogram) objArrM11671C5[3], (CustomTextView) objArrM11671C5[5], (ConstraintLayout) objArrM11671C5[0], (CustomTextView) objArrM11671C5[4]);
                        c22380df.f73892n0 = -1L;
                        c22380df.f73771X.setTag(null);
                        c22380df.f73772Y.setTag(null);
                        c22380df.f73773Z.setTag(null);
                        c22380df.f73774a0.setTag(null);
                        c22380df.f73775b0.setTag(null);
                        c22380df.f73776c0.setTag(null);
                        view.setTag(R.id.dataBinding, c22380df);
                        c22380df.mo11697x();
                        return c22380df;
                    case C13449BR.userName /* 459 */:
                        if ("layout/swiping_large_list_d_multiroom_0".equals(tag)) {
                            return new C22416ff(interfaceC8877f, view);
                        }
                        throw new IllegalArgumentException(C1505A.m2595b(tag, "The tag for swiping_large_list_d_multiroom is invalid. Received: "));
                    case C13449BR.videoAssetUrl /* 460 */:
                        if ("layout/swiping_large_list_d_multiroom_spotlight_video_0".equals(tag)) {
                            return new C22452hf(interfaceC8877f, view);
                        }
                        throw new IllegalArgumentException(C1505A.m2595b(tag, "The tag for swiping_large_list_d_multiroom_spotlight_video is invalid. Received: "));
                    case C13449BR.warningMessage /* 461 */:
                        if ("layout/swiping_list_feature_0".equals(tag)) {
                            return new C22470if(interfaceC8877f, view);
                        }
                        throw new IllegalArgumentException(C1505A.m2595b(tag, "The tag for swiping_list_feature is invalid. Received: "));
                    case C13449BR.widthPercent /* 462 */:
                        if ("layout/swiping_multiroom_feature_b_0".equals(tag)) {
                            return new C22506kf(interfaceC8877f, view);
                        }
                        throw new IllegalArgumentException(C1505A.m2595b(tag, "The tag for swiping_multiroom_feature_b is invalid. Received: "));
                    case 463:
                        if ("layout/swiping_view_page_header_action_button_0".equals(tag)) {
                            return new C22524lf(interfaceC8877f, view);
                        }
                        throw new IllegalArgumentException(C1505A.m2595b(tag, "The tag for swiping_view_page_header_action_button is invalid. Received: "));
                    case 464:
                        if ("layout/swiping_view_track_action_button_0".equals(tag)) {
                            return new C22558nf(interfaceC8877f, view);
                        }
                        throw new IllegalArgumentException(C1505A.m2595b(tag, "The tag for swiping_view_track_action_button is invalid. Received: "));
                    case 465:
                        if (!"layout/swiping_view_waiting_ring_0".equals(tag)) {
                            throw new IllegalArgumentException(C1505A.m2595b(tag, "The tag for swiping_view_waiting_ring is invalid. Received: "));
                        }
                        C22592pf c22592pf = new C22592pf(interfaceC8877f, view, (TintableImageView) ViewDataBinding.m11671C(interfaceC8877f, view, 1, null, null)[0]);
                        c22592pf.f74933d0 = -1L;
                        c22592pf.f74864X.setTag(null);
                        view.setTag(R.id.dataBinding, c22592pf);
                        c22592pf.mo11697x();
                        return c22592pf;
                    case 466:
                        if (!"layout/swping_large_list_d2_station_0".equals(tag)) {
                            throw new IllegalArgumentException(C1505A.m2595b(tag, "The tag for swping_large_list_d2_station is invalid. Received: "));
                        }
                        Object[] objArrM11671C6 = ViewDataBinding.m11671C(interfaceC8877f, view, 11, null, C22626rf.f75116n0);
                        CustomTextView customTextView4 = (CustomTextView) objArrM11671C6[2];
                        CustomTextView customTextView5 = (CustomTextView) objArrM11671C6[4];
                        View view2 = (View) objArrM11671C6[6];
                        CustomImageView customImageView4 = (CustomImageView) objArrM11671C6[1];
                        CustomTextView customTextView6 = (CustomTextView) objArrM11671C6[5];
                        CustomTextView customTextView7 = (CustomTextView) objArrM11671C6[3];
                        C22626rf c22626rf = new C22626rf(view, view2, interfaceC8877f, customImageView4, customTextView4, customTextView5, customTextView6, customTextView7);
                        c22626rf.f75117m0 = -1L;
                        c22626rf.f75024X.setTag(null);
                        c22626rf.f75025Y.setTag(null);
                        c22626rf.f75026Z.setTag(null);
                        c22626rf.f75027a0.setTag(null);
                        ((ConstraintLayout) objArrM11671C6[0]).setTag(null);
                        c22626rf.f75028b0.setTag(null);
                        c22626rf.f75029c0.setTag(null);
                        view.setTag(R.id.dataBinding, c22626rf);
                        c22626rf.mo11697x();
                        return c22626rf;
                    case 467:
                        if ("layout/tablet_header_section_b2_0".equals(tag)) {
                            return new C22643sf(interfaceC8877f, view);
                        }
                        throw new IllegalArgumentException(C1505A.m2595b(tag, "The tag for tablet_header_section_b2 is invalid. Received: "));
                    case 468:
                        if ("layout/tablet_medium_list_item_0".equals(tag)) {
                            return new C22677uf(interfaceC8877f, view);
                        }
                        throw new IllegalArgumentException(C1505A.m2595b(tag, "The tag for tablet_medium_list_item is invalid. Received: "));
                    case 469:
                        if ("layout/text_block_d_0".equals(tag)) {
                            return new C22694vf(interfaceC8877f, view);
                        }
                        throw new IllegalArgumentException(C1505A.m2595b(tag, "The tag for text_block_d is invalid. Received: "));
                    case 470:
                        if (!"layout/text_block_d_item_0".equals(tag)) {
                            throw new IllegalArgumentException(C1505A.m2595b(tag, "The tag for text_block_d_item is invalid. Received: "));
                        }
                        Object[] objArrM11671C7 = ViewDataBinding.m11671C(interfaceC8877f, view, 3, null, null);
                        C22711wf c22711wf = new C22711wf(interfaceC8877f, view, (AutosizeTextView) objArrM11671C7[1], (CustomTextView) objArrM11671C7[2]);
                        c22711wf.f75518a0 = -1L;
                        ((LinearLayout) objArrM11671C7[0]).setTag(null);
                        ((AutosizeTextView) c22711wf.f74282X).setTag(null);
                        ((CustomTextView) c22711wf.f74283Y).setTag(null);
                        view.setTag(R.id.dataBinding, c22711wf);
                        c22711wf.mo11697x();
                        return c22711wf;
                    case 471:
                        if (!"layout/text_block_e_0".equals(tag)) {
                            throw new IllegalArgumentException(C1505A.m2595b(tag, "The tag for text_block_e is invalid. Received: "));
                        }
                        Object[] objArrM11671C8 = ViewDataBinding.m11671C(interfaceC8877f, view, 4, null, null);
                        C22728xf c22728xf = new C22728xf(interfaceC8877f, view, (CustomTextView) objArrM11671C8[1], (CustomTextView) objArrM11671C8[2], (CustomTextView) objArrM11671C8[3]);
                        c22728xf.f75598c0 = -1L;
                        ((CustomTextView) c22728xf.f71848X).setTag(null);
                        ((CustomTextView) c22728xf.f71850Z).setTag(null);
                        ((LinearLayout) objArrM11671C8[0]).setTag(null);
                        ((CustomTextView) c22728xf.f71851a0).setTag(null);
                        view.setTag(R.id.dataBinding, c22728xf);
                        c22728xf.mo11697x();
                        return c22728xf;
                    case 472:
                        if ("layout/toolbar_collapsing_actionbar_0".equals(tag)) {
                            Object[] objArrM11671C9 = ViewDataBinding.m11671C(interfaceC8877f, view, 14, null, C22762zf.f75814k0);
                            View view3 = (View) objArrM11671C9[1];
                            View view4 = (View) objArrM11671C9[2];
                            AppBarLayout appBarLayout = (AppBarLayout) objArrM11671C9[0];
                            FrameLayout frameLayout = (FrameLayout) objArrM11671C9[8];
                            CustomTextView customTextView8 = (CustomTextView) objArrM11671C9[6];
                            CollapsingToolbarLayout collapsingToolbarLayout = (CollapsingToolbarLayout) objArrM11671C9[3];
                            RelativeLayout relativeLayout = (RelativeLayout) objArrM11671C9[9];
                            AutosizeTextView autosizeTextView = (AutosizeTextView) objArrM11671C9[11];
                            SwitchCompat switchCompat = (SwitchCompat) objArrM11671C9[12];
                            AutosizeTextView autosizeTextView2 = (AutosizeTextView) objArrM11671C9[10];
                            C22762zf c22762zf = new C22762zf(interfaceC8877f, view, view3, view4, appBarLayout, frameLayout, customTextView8, collapsingToolbarLayout, relativeLayout, autosizeTextView, switchCompat, autosizeTextView2, (View) objArrM11671C9[13]);
                            c22762zf.f75815j0 = -1L;
                            c22762zf.f75708Z.setTag(null);
                            view.setTag(R.id.dataBinding, c22762zf);
                            c22762zf.mo11697x();
                            return c22762zf;
                        }
                        if (!"layout-w600dp/toolbar_collapsing_actionbar_0".equals(tag)) {
                            throw new IllegalArgumentException(C1505A.m2595b(tag, "The tag for toolbar_collapsing_actionbar is invalid. Received: "));
                        }
                        Object[] objArrM11671C10 = ViewDataBinding.m11671C(interfaceC8877f, view, 14, null, C21885Af.f71287k0);
                        View view5 = (View) objArrM11671C10[2];
                        View view6 = (View) objArrM11671C10[1];
                        AppBarLayout appBarLayout2 = (AppBarLayout) objArrM11671C10[0];
                        FrameLayout frameLayout2 = (FrameLayout) objArrM11671C10[8];
                        CustomTextView customTextView9 = (CustomTextView) objArrM11671C10[6];
                        CollapsingToolbarLayout collapsingToolbarLayout2 = (CollapsingToolbarLayout) objArrM11671C10[3];
                        RelativeLayout relativeLayout2 = (RelativeLayout) objArrM11671C10[9];
                        AutosizeTextView autosizeTextView3 = (AutosizeTextView) objArrM11671C10[11];
                        SwitchCompat switchCompat2 = (SwitchCompat) objArrM11671C10[12];
                        AutosizeTextView autosizeTextView4 = (AutosizeTextView) objArrM11671C10[10];
                        C21885Af c21885Af = new C21885Af(interfaceC8877f, view, view5, view6, appBarLayout2, frameLayout2, customTextView9, collapsingToolbarLayout2, relativeLayout2, autosizeTextView3, switchCompat2, autosizeTextView4, (View) objArrM11671C10[13]);
                        c21885Af.f71288j0 = -1L;
                        c21885Af.f75708Z.setTag(null);
                        view.setTag(R.id.dataBinding, c21885Af);
                        c21885Af.mo11697x();
                        return c21885Af;
                    case 473:
                        if ("layout/toolbar_collapsing_actionbar_with_upsell_0".equals(tag)) {
                            return new C21902Bf(interfaceC8877f, view);
                        }
                        throw new IllegalArgumentException(C1505A.m2595b(tag, "The tag for toolbar_collapsing_actionbar_with_upsell is invalid. Received: "));
                    case 474:
                        if (!"layout/unsubscribed_upsell_0".equals(tag)) {
                            throw new IllegalArgumentException(C1505A.m2595b(tag, "The tag for unsubscribed_upsell is invalid. Received: "));
                        }
                        Object[] objArrM11671C11 = ViewDataBinding.m11671C(interfaceC8877f, view, 7, null, C21936Df.f71529i0);
                        CustomTextView customTextView10 = (CustomTextView) objArrM11671C11[3];
                        View view7 = (View) objArrM11671C11[5];
                        C21936Df c21936Df = new C21936Df(interfaceC8877f, view, customTextView10, view7, (CustomTextView) objArrM11671C11[4], (MaterialCardView) objArrM11671C11[0], (CustomTextView) objArrM11671C11[2], (CustomImageView) objArrM11671C11[1]);
                        c21936Df.f71530h0 = -1L;
                        c21936Df.f71444X.setTag(null);
                        c21936Df.f71446Z.setTag(null);
                        c21936Df.f71447a0.setTag(null);
                        c21936Df.f71448b0.setTag(null);
                        c21936Df.f71449c0.setTag(null);
                        view.setTag(R.id.dataBinding, c21936Df);
                        c21936Df.mo11697x();
                        return c21936Df;
                    case 475:
                        if ("layout/user_profile_badge_0".equals(tag)) {
                            return new C21970Ff(interfaceC8877f, view);
                        }
                        throw new IllegalArgumentException(C1505A.m2595b(tag, "The tag for user_profile_badge is invalid. Received: "));
                    case 476:
                        if ("layout/vertical_space_0".equals(tag)) {
                            return new C22004Hf(interfaceC8877f, view);
                        }
                        throw new IllegalArgumentException(C1505A.m2595b(tag, "The tag for vertical_space is invalid. Received: "));
                    case 477:
                        if ("layout/video_main_layout_0".equals(tag)) {
                            return new C22038Jf(interfaceC8877f, view);
                        }
                        throw new IllegalArgumentException(C1505A.m2595b(tag, "The tag for video_main_layout is invalid. Received: "));
                    case 478:
                        if ("layout/view_dialog_deauth_social_network_0".equals(tag)) {
                            return new C22055Kf(interfaceC8877f, view);
                        }
                        throw new IllegalArgumentException(C1505A.m2595b(tag, "The tag for view_dialog_deauth_social_network is invalid. Received: "));
                    case 479:
                        if (!"layout/view_divider_0".equals(tag)) {
                            throw new IllegalArgumentException(C1505A.m2595b(tag, "The tag for view_divider is invalid. Received: "));
                        }
                        C22072Lf c22072Lf = new C22072Lf(interfaceC8877f, view, (View) ViewDataBinding.m11671C(interfaceC8877f, view, 1, null, null)[0]);
                        c22072Lf.f72166Y = -1L;
                        c22072Lf.f75118X.setTag(null);
                        view.setTag(R.id.dataBinding, c22072Lf);
                        c22072Lf.mo11697x();
                        return c22072Lf;
                    case 480:
                        if ("layout/view_download_caramella_progress_0".equals(tag)) {
                            return new C22106Nf(interfaceC8877f, view);
                        }
                        throw new IllegalArgumentException(C1505A.m2595b(tag, "The tag for view_download_caramella_progress is invalid. Received: "));
                    case 481:
                        if ("layout/view_equalizer_band_level_header_0".equals(tag)) {
                            return new C22123Of(interfaceC8877f, view);
                        }
                        throw new IllegalArgumentException(C1505A.m2595b(tag, "The tag for view_equalizer_band_level_header is invalid. Received: "));
                    case 482:
                        if ("layout/view_equalizer_band_level_item_0".equals(tag)) {
                            return new C22157Qf(interfaceC8877f, view);
                        }
                        throw new IllegalArgumentException(C1505A.m2595b(tag, "The tag for view_equalizer_band_level_item is invalid. Received: "));
                    case 483:
                        if ("layout/view_item_download_progress_0".equals(tag)) {
                            return new C22190Sf(interfaceC8877f, view);
                        }
                        throw new IllegalArgumentException(C1505A.m2595b(tag, "The tag for view_item_download_progress is invalid. Received: "));
                    case 484:
                        if (!"layout/view_listen_now_set_up_social_profile_block_0".equals(tag)) {
                            throw new IllegalArgumentException(C1505A.m2595b(tag, "The tag for view_listen_now_set_up_social_profile_block is invalid. Received: "));
                        }
                        Object[] objArrM11671C12 = ViewDataBinding.m11671C(interfaceC8877f, view, 8, null, C22224Uf.f72992i0);
                        CustomTextButton customTextButton = (CustomTextButton) objArrM11671C12[4];
                        CustomImageView customImageView5 = (CustomImageView) objArrM11671C12[1];
                        ImageView imageView3 = (ImageView) objArrM11671C12[7];
                        CustomTextView customTextView11 = (CustomTextView) objArrM11671C12[3];
                        CustomTextView customTextView12 = (CustomTextView) objArrM11671C12[2];
                        C22224Uf c22224Uf = new C22224Uf(interfaceC8877f, view, customTextButton, customImageView5, imageView3, customTextView11, customTextView12);
                        c22224Uf.f72993h0 = -1L;
                        c22224Uf.f72910X.setTag(null);
                        c22224Uf.f72911Y.setTag(null);
                        ((ConstraintLayout) objArrM11671C12[0]).setTag(null);
                        c22224Uf.f72913a0.setTag(null);
                        c22224Uf.f72914b0.setTag(null);
                        view.setTag(R.id.dataBinding, c22224Uf);
                        c22224Uf.mo11697x();
                        return c22224Uf;
                    case 485:
                        if (!"layout/view_loader_include_0".equals(tag)) {
                            throw new IllegalArgumentException(C1505A.m2595b(tag, "The tag for view_loader_include is invalid. Received: "));
                        }
                        C22258Wf c22258Wf = new C22258Wf(interfaceC8877f, view, (Loader) ViewDataBinding.m11671C(interfaceC8877f, view, 1, null, null)[0]);
                        c22258Wf.f73180Y = -1L;
                        c22258Wf.f73104X.setTag(null);
                        view.setTag(R.id.dataBinding, c22258Wf);
                        c22258Wf.mo11697x();
                        return c22258Wf;
                    case 486:
                        if (!"layout/view_motion_container_0".equals(tag)) {
                            throw new IllegalArgumentException(C1505A.m2595b(tag, "The tag for view_motion_container is invalid. Received: "));
                        }
                        Object[] objArrM11671C13 = ViewDataBinding.m11671C(interfaceC8877f, view, 7, null, C22292Yf.f73369d0);
                        C22292Yf c22292Yf = new C22292Yf(interfaceC8877f, view, (View) objArrM11671C13[5], (View) objArrM11671C13[6], (View) objArrM11671C13[4], (PlayerTransitionImageView) objArrM11671C13[1], (TextureView) objArrM11671C13[2]);
                        c22292Yf.f73370c0 = -1L;
                        ((ConstraintLayout) objArrM11671C13[0]).setTag(null);
                        c22292Yf.f73299a0.setTag(null);
                        view.setTag(R.id.dataBinding, c22292Yf);
                        c22292Yf.mo11697x();
                        return c22292Yf;
                    case 487:
                        if ("layout/view_page_header_action_button_0".equals(tag)) {
                            return new C22309Zf(interfaceC8877f, view);
                        }
                        throw new IllegalArgumentException(C1505A.m2595b(tag, "The tag for view_page_header_action_button is invalid. Received: "));
                    case FcKind.MULTIPLY_RADIO_LIST /* 488 */:
                        if ("layout/view_search_lyrics_feature_0".equals(tag)) {
                            return new C22327ag(interfaceC8877f, view);
                        }
                        throw new IllegalArgumentException(C1505A.m2595b(tag, "The tag for view_search_lyrics_feature is invalid. Received: "));
                    case FcKind.MULTIPLY_RADIO_LIVE_SHOW /* 489 */:
                        if (!"layout/view_search_lyrics_recently_searched_0".equals(tag)) {
                            throw new IllegalArgumentException(C1505A.m2595b(tag, "The tag for view_search_lyrics_recently_searched is invalid. Received: "));
                        }
                        Object[] objArrM11671C14 = ViewDataBinding.m11671C(interfaceC8877f, view, 5, null, C22345bg.f73656a0);
                        C22345bg c22345bg = new C22345bg(interfaceC8877f, view, (CustomTextView) objArrM11671C14[2], (FrameLayout) objArrM11671C14[1]);
                        c22345bg.f73657Z = -1L;
                        c22345bg.m11689k(InterfaceC22696w0.class);
                        ((ConstraintLayout) objArrM11671C14[0]).setTag(null);
                        ((CustomTextView) c22345bg.f73590X).setTag(null);
                        ((FrameLayout) c22345bg.f73591Y).setTag(null);
                        view.setTag(R.id.dataBinding, c22345bg);
                        c22345bg.mo11697x();
                        return c22345bg;
                    case 490:
                        if ("layout/view_track_action_button_0".equals(tag)) {
                            return new C22381dg(interfaceC8877f, view);
                        }
                        throw new IllegalArgumentException(C1505A.m2595b(tag, "The tag for view_track_action_button is invalid. Received: "));
                    case 491:
                        if (!"layout/view_vocal_attenuation_0".equals(tag)) {
                            throw new IllegalArgumentException(C1505A.m2595b(tag, "The tag for view_vocal_attenuation is invalid. Received: "));
                        }
                        Object[] objArrM11671C15 = ViewDataBinding.m11671C(interfaceC8877f, view, 4, null, C22417fg.f74095c0);
                        C22417fg c22417fg = new C22417fg(interfaceC8877f, view, (MaterialCardView) objArrM11671C15[0], (ConstraintLayout) objArrM11671C15[2], (ImageView) objArrM11671C15[1], (MaskingView) objArrM11671C15[3]);
                        c22417fg.f74096b0 = -1L;
                        c22417fg.f73978X.setTag(null);
                        c22417fg.f73980Z.setTag(null);
                        view.setTag(R.id.dataBinding, c22417fg);
                        c22417fg.mo11697x();
                        return c22417fg;
                    case 492:
                        if (!"layout/view_waiting_ring_0".equals(tag)) {
                            throw new IllegalArgumentException(C1505A.m2595b(tag, "The tag for view_waiting_ring is invalid. Received: "));
                        }
                        C22453hg c22453hg = new C22453hg(interfaceC8877f, view, (TintableImageView) ViewDataBinding.m11671C(interfaceC8877f, view, 1, null, null)[0]);
                        c22453hg.f74277d0 = -1L;
                        c22453hg.f74195X.setTag(null);
                        view.setTag(R.id.dataBinding, c22453hg);
                        c22453hg.mo11697x();
                        return c22453hg;
                    case 493:
                        if (!"layout/welcome_contextual_offer_0".equals(tag)) {
                            throw new IllegalArgumentException(C1505A.m2595b(tag, "The tag for welcome_contextual_offer is invalid. Received: "));
                        }
                        Object[] objArrM11671C16 = ViewDataBinding.m11671C(interfaceC8877f, view, 14, null, C22471ig.f74371a0);
                        CustomImageView customImageView6 = (CustomImageView) objArrM11671C16[1];
                        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM11671C16[0];
                        C22471ig c22471ig = new C22471ig(interfaceC8877f, view, customImageView6, constraintLayout);
                        c22471ig.f74372Z = -1L;
                        ((CustomImageView) c22471ig.f73590X).setTag(null);
                        ((ConstraintLayout) c22471ig.f73591Y).setTag(null);
                        view.setTag(R.id.dataBinding, c22471ig);
                        c22471ig.mo11697x();
                        return c22471ig;
                    case 494:
                        if (!"layout/welcome_offer_0".equals(tag)) {
                            throw new IllegalArgumentException(C1505A.m2595b(tag, "The tag for welcome_offer is invalid. Received: "));
                        }
                        Object[] objArrM11671C17 = ViewDataBinding.m11671C(interfaceC8877f, view, 15, null, C22507kg.f74529g0);
                        CustomTextView customTextView13 = (CustomTextView) objArrM11671C17[7];
                        ImageView imageView4 = (ImageView) objArrM11671C17[3];
                        CustomTextView customTextView14 = (CustomTextView) objArrM11671C17[9];
                        CustomTextView customTextView15 = (CustomTextView) objArrM11671C17[6];
                        CustomTextButton customTextButton2 = (CustomTextButton) objArrM11671C17[11];
                        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrM11671C17[0];
                        CustomTextView customTextView16 = (CustomTextView) objArrM11671C17[2];
                        C22507kg c22507kg = new C22507kg(interfaceC8877f, view, customTextView13, imageView4, customTextView14, customTextView15, customTextButton2, constraintLayout2, customTextView16, (CustomTextView) objArrM11671C17[5]);
                        c22507kg.f74530f0 = -1L;
                        c22507kg.f74464c0.setTag(null);
                        view.setTag(R.id.dataBinding, c22507kg);
                        c22507kg.mo11697x();
                        return c22507kg;
                    default:
                        return null;
                }
            default:
                return null;
        }
    }

    @Override // androidx.databinding.AbstractC8876e
    public final int getLayoutId(String str) {
        Integer num;
        if (str == null || (num = C10555b.f38559a.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }

    @Override // androidx.databinding.AbstractC8876e
    public final ViewDataBinding getDataBinder(InterfaceC8877f interfaceC8877f, View[] viewArr, int i10) {
        int i11;
        if (viewArr != null && viewArr.length != 0 && (i11 = f38557a.get(i10)) > 0) {
            Object tag = viewArr[0].getTag();
            if (tag == null) {
                throw new RuntimeException("view must have a tag");
            }
            if (i11 == 25) {
                if ("layout/activity_icloudmember_enter_password_0".equals(tag)) {
                    return new C22073M(interfaceC8877f, viewArr);
                }
                throw new IllegalArgumentException(C1505A.m2595b(tag, "The tag for activity_icloudmember_enter_password is invalid. Received: "));
            }
            if (i11 != 126) {
                switch (i11) {
                    case 110:
                        if ("layout/drawer_nav_footer_active_account_monogram_0".equals(tag)) {
                            return new C22404f3(interfaceC8877f, viewArr);
                        }
                        throw new IllegalArgumentException(C1505A.m2595b(tag, "The tag for drawer_nav_footer_active_account_monogram is invalid. Received: "));
                    case 111:
                        if ("layout/drawer_nav_footer_active_account_profile_image_0".equals(tag)) {
                            return new C22440h3(interfaceC8877f, viewArr);
                        }
                        throw new IllegalArgumentException(C1505A.m2595b(tag, "The tag for drawer_nav_footer_active_account_profile_image is invalid. Received: "));
                    case 112:
                        if ("layout/drawer_nav_footer_sign_in_0".equals(tag)) {
                            return new C22458i3(interfaceC8877f, viewArr);
                        }
                        throw new IllegalArgumentException(C1505A.m2595b(tag, "The tag for drawer_nav_footer_sign_in is invalid. Received: "));
                }
            }
            if ("layout/epoxy_layout_collection_page_footer_0".equals(tag)) {
                return new C22009I3(interfaceC8877f, viewArr);
            }
            throw new IllegalArgumentException(C1505A.m2595b(tag, "The tag for epoxy_layout_collection_page_footer is invalid. Received: "));
        }
        return null;
    }
}
