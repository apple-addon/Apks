package com.apple.android.music.utils;

import ai.C8541r;
import android.util.Log;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.common.activity.PlayerActivity;
import com.apple.android.music.common.views.C12079G;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.player.fragment.PlayerMainFragment;
import com.apple.android.music.player.viewmodel.PlayerLyricsViewModel;
import com.apple.android.music.profiles.C14099k0;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p047C3.C0532k;
import p149Gj.C1731v;
import p196J4.C2806x;
import p292Nj.C4054H;
import p292Nj.C4060K;
import p292Nj.C4073Q0;
import p292Nj.C4076S0;
import p292Nj.InterfaceC4052G;
import p609e.ActivityC18198i;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p837qi.C22829a;
import p865s3.AbstractC23015a;
import p890u3.C23411d;
import p987z3.C25744w;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: com.apple.android.music.utils.o0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.utils.LyricsCoroutinesKt$handleReceivedLyricsShareDeepLink$1", m24904f = "LyricsCoroutines.kt", m24905l = {C13449BR.fullName}, m24906m = "invokeSuspend")
public final class C15578o0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f52732a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f52733b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ PlayerActivity f52734c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f52735d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C2806x f52736e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ CollectionItemView f52737f;

    /* JADX INFO: renamed from: com.apple.android.music.utils.o0$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.utils.LyricsCoroutinesKt$handleReceivedLyricsShareDeepLink$1$1", m24904f = "LyricsCoroutines.kt", m24905l = {C13449BR.genre, C13449BR.hasVariation, C13449BR.hideSchedule, C13449BR.horizontalPadding}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Object>, Object> {

        /* JADX INFO: renamed from: a */
        public int f52738a;

        /* JADX INFO: renamed from: b */
        public int f52739b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f52740c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ PlayerActivity f52741d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f52742e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ C2806x f52743f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ CollectionItemView f52744g;

        /* JADX INFO: renamed from: com.apple.android.music.utils.o0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26194a extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ ActivityC18198i f52745a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C26194a(ActivityC18198i activityC18198i) {
                super(0);
                this.f52745a = activityC18198i;
            }

            @Override // p803oi.InterfaceC21222a
            public final C9165e0.c invoke() {
                return this.f52745a.getDefaultViewModelProviderFactory();
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.utils.o0$a$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ ActivityC18198i f52746a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(ActivityC18198i activityC18198i) {
                super(0);
                this.f52746a = activityC18198i;
            }

            @Override // p803oi.InterfaceC21222a
            public final C9167f0 invoke() {
                return this.f52746a.getViewModelStore();
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.utils.o0$a$c */
        /* JADX INFO: compiled from: MusicApp */
        public static final class c extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ ActivityC18198i f52747a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(ActivityC18198i activityC18198i) {
                super(0);
                this.f52747a = activityC18198i;
            }

            @Override // p803oi.InterfaceC21222a
            public final AbstractC23015a invoke() {
                return this.f52747a.getDefaultViewModelCreationExtras();
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.utils.o0$a$d */
        /* JADX INFO: compiled from: MusicApp */
        public static final class d extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ ActivityC18198i f52748a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(ActivityC18198i activityC18198i) {
                super(0);
                this.f52748a = activityC18198i;
            }

            @Override // p803oi.InterfaceC21222a
            public final C9165e0.c invoke() {
                return this.f52748a.getDefaultViewModelProviderFactory();
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.utils.o0$a$e */
        /* JADX INFO: compiled from: MusicApp */
        public static final class e extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ ActivityC18198i f52749a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(ActivityC18198i activityC18198i) {
                super(0);
                this.f52749a = activityC18198i;
            }

            @Override // p803oi.InterfaceC21222a
            public final C9167f0 invoke() {
                return this.f52749a.getViewModelStore();
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.utils.o0$a$f */
        /* JADX INFO: compiled from: MusicApp */
        public static final class f extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ ActivityC18198i f52750a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(ActivityC18198i activityC18198i) {
                super(0);
                this.f52750a = activityC18198i;
            }

            @Override // p803oi.InterfaceC21222a
            public final AbstractC23015a invoke() {
                return this.f52750a.getDefaultViewModelCreationExtras();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(PlayerActivity playerActivity, String str, C2806x c2806x, CollectionItemView collectionItemView, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f52741d = playerActivity;
            this.f52742e = str;
            this.f52743f = c2806x;
            this.f52744g = collectionItemView;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f52741d, this.f52742e, this.f52743f, this.f52744g, continuation);
            aVar.f52740c = obj;
            return aVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Object> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:32:0x00ad  */
        /* JADX WARN: Code duplicated, block: B:36:0x00c2 A[PHI: r2 r18
          0x00c2: PHI (r2v12 java.lang.Object) = (r2v8 java.lang.Object), (r2v40 java.lang.Object) binds: [B:34:0x00bf, B:15:0x004e] A[DONT_GENERATE, DONT_INLINE]
          0x00c2: PHI (r18v3 java.lang.String) = (r7v0 java.lang.String), (r18v7 java.lang.String) binds: [B:34:0x00bf, B:15:0x004e] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:38:0x00d9  */
        /* JADX WARN: Code duplicated, block: B:39:0x00db  */
        /* JADX WARN: Code duplicated, block: B:42:0x00ec  */
        /* JADX WARN: Code duplicated, block: B:46:0x0104 A[PHI: r2 r7 r17 r18
          0x0104: PHI (r2v30 int) = (r2v25 int), (r2v42 int) binds: [B:44:0x0101, B:14:0x0042] A[DONT_GENERATE, DONT_INLINE]
          0x0104: PHI (r7v8 java.lang.String) = (r7v7 java.lang.String), (r7v12 java.lang.String) binds: [B:44:0x0101, B:14:0x0042] A[DONT_GENERATE, DONT_INLINE]
          0x0104: PHI (r17v2 java.lang.String) = (r15v0 java.lang.String), (r17v6 java.lang.String) binds: [B:44:0x0101, B:14:0x0042] A[DONT_GENERATE, DONT_INLINE]
          0x0104: PHI (r18v4 java.lang.String) = (r18v3 java.lang.String), (r18v8 java.lang.String) binds: [B:44:0x0101, B:14:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:48:0x010a  */
        /* JADX WARN: Code duplicated, block: B:49:0x010d  */
        /* JADX WARN: Code duplicated, block: B:53:0x0119  */
        /* JADX WARN: Code duplicated, block: B:59:0x0135  */
        /* JADX WARN: Code duplicated, block: B:61:0x0138  */
        /* JADX WARN: Code duplicated, block: B:63:0x0163  */
        /* JADX WARN: Code duplicated, block: B:65:0x017a  */
        /* JADX WARN: Code duplicated, block: B:67:0x0180  */
        /* JADX WARN: Code duplicated, block: B:70:0x01a7  */
        /* JADX WARN: Code duplicated, block: B:72:0x01b5  */
        /* JADX WARN: Code duplicated, block: B:74:0x01c4  */
        /* JADX WARN: Code restructure failed: missing block: B:54:0x0122, code lost:
        
            if (r0 == r3) goto L55;
         */
        /* JADX WARN: Instruction removed from duplicated block: B:67:0x0180, please report this as an issue */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC4052G interfaceC4052G;
            PlayerMainFragment.EnumC13745l enumC13745l;
            MutableLiveData<PlayerMainFragment.EnumC13745l> mutableLiveData;
            Object objM16147g;
            InterfaceC4052G interfaceC4052G2;
            PlayerMainFragment.EnumC13745l enumC13745l2;
            Object objM16147g2;
            PlayerMainFragment playerMainFragmentM15988Z0;
            Float fM2966p;
            int iM29134b;
            C14099k0 c14099k0;
            String str;
            Float fM2966p2;
            String str2;
            C25744w c25744wMo4100c;
            String str3;
            Object objM16141a;
            InterfaceC23815d interfaceC23815dMo26494b;
            C23411d c23411dM1027c;
            String strMo26514h;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f52739b;
            C2806x c2806x = this.f52743f;
            CollectionItemView collectionItemView = this.f52744g;
            String str4 = " is not a Float. Unable to initialize TSL display and music playback start positions";
            String str5 = this.f52742e;
            PlayerActivity playerActivity = this.f52741d;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4052G interfaceC4052G3 = (InterfaceC4052G) this.f52740c;
                PlayerMainFragment playerMainFragmentM15988Z1 = playerActivity.m15988Z0();
                if (playerMainFragmentM15988Z1 == null || (mutableLiveData = playerMainFragmentM15988Z1.f47913X) == null) {
                    interfaceC4052G = interfaceC4052G3;
                    enumC13745l = null;
                    Objects.toString(enumC13745l);
                    enumC13745l2 = PlayerMainFragment.EnumC13745l.LYRICS;
                    if (enumC13745l == enumC13745l2 && (playerMainFragmentM15988Z0 = playerActivity.m15988Z0()) != null) {
                        playerMainFragmentM15988Z0.m17401s1(enumC13745l2, null);
                    }
                    MutableLiveData<Boolean> mutableLiveData2 = playerActivity.f42434Y0;
                    C19981l.m26524f(mutableLiveData2, "getLivePlayerShown(...)");
                    this.f52740c = interfaceC4052G;
                    this.f52739b = 2;
                    objM16147g2 = C12079G.m16147g(mutableLiveData2, playerActivity, this);
                    if (objM16147g2 != enumC18475a) {
                        if (((Integer) playerActivity.f42448m1.getAttributeValue(40, Integer.class)).intValue() == 1) {
                            String str6 = str4;
                            playerActivity.m15989a1(true);
                            if (str5 != null) {
                            }
                            return new Integer(Log.w("LyricsCoroutines", "handleReceivedLyricsShareDeepLink(): " + str5 + str6));
                        }
                        if (str5 != null) {
                            iM29134b = -1;
                        } else {
                            iM29134b = -1;
                        }
                        c14099k0 = new C14099k0(iM29134b, 1, collectionItemView, playerActivity);
                        str = null;
                        this.f52740c = null;
                        this.f52738a = iM29134b;
                        this.f52739b = 3;
                        if (C12079G.m16146f(MediaSessionConstants.EVENT_QUEUE_ITEMS_ADDED, c14099k0, this) != enumC18475a) {
                            c25744wMo4100c = c2806x.mo4100c();
                            if (c25744wMo4100c != null) {
                                str3 = c25744wMo4100c.f88925a;
                            } else {
                                str3 = str;
                            }
                            if (!C19981l.m26521c(collectionItemView.getId(), str3)) {
                                this.f52738a = iM29134b;
                                this.f52739b = 4;
                                objM16141a = C12079G.m16141a(c2806x, this);
                            }
                            collectionItemView.getId();
                            if (!C19981l.m26521c(collectionItemView.getId(), str3)) {
                                return new Integer(Log.w(str2, "handleReceivedLyricsShareDeepLink(): received playbackId DOESN'T match shared lyrics song adamId. Unable to start playback from the Lyrics Snippet Start Point!"));
                            }
                            if (iM29134b != -1) {
                                new C26194a(playerActivity);
                                interfaceC23815dMo26494b = C19965G.f64588a.mo26494b(PlayerLyricsViewModel.class);
                                new b(playerActivity);
                                new c(playerActivity);
                                C9167f0 viewModelStore = playerActivity.getViewModelStore();
                                C9165e0.c defaultViewModelProviderFactory = playerActivity.getDefaultViewModelProviderFactory();
                                c23411dM1027c = C0532k.m1027c(defaultViewModelProviderFactory, "factory", viewModelStore, defaultViewModelProviderFactory, playerActivity.getDefaultViewModelCreationExtras());
                                strMo26514h = interfaceC23815dMo26494b.mo26514h();
                                if (strMo26514h == null) {
                                    throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                                }
                                PlayerLyricsViewModel playerLyricsViewModel = (PlayerLyricsViewModel) c23411dM1027c.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dMo26494b);
                                String id2 = collectionItemView.getId();
                                C19981l.m26524f(id2, "getId(...)");
                                playerLyricsViewModel.setLyricsDeeplink(id2, iM29134b, false);
                            } else {
                                C4060K.m6151c(Log.w(str2, "handleReceivedLyricsShareDeepLink(): " + str5 + str4));
                            }
                            playerActivity.m15990c1(true);
                            return Unit.f64582a;
                        }
                    }
                } else {
                    this.f52740c = interfaceC4052G3;
                    this.f52739b = 1;
                    objM16147g = C12079G.m16147g(mutableLiveData, playerActivity, this);
                    if (objM16147g != enumC18475a) {
                        interfaceC4052G2 = interfaceC4052G3;
                    }
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                InterfaceC4052G interfaceC4052G4 = (InterfaceC4052G) this.f52740c;
                C8541r.m11034b(obj);
                interfaceC4052G2 = interfaceC4052G4;
                objM16147g = obj;
            } else {
                if (i10 == 2) {
                    C8541r.m11034b(obj);
                    objM16147g2 = obj;
                    str4 = " is not a Float. Unable to initialize TSL display and music playback start positions";
                    if (((Integer) playerActivity.f42448m1.getAttributeValue(40, Integer.class)).intValue() == 1) {
                        String str7 = str4;
                        playerActivity.m15989a1(true);
                        if (str5 != null || (fM2966p = C1731v.m2966p(str5)) == null) {
                            return new Integer(Log.w("LyricsCoroutines", "handleReceivedLyricsShareDeepLink(): " + str5 + str7));
                        }
                        float fFloatValue = fM2966p.floatValue() * ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;
                        collectionItemView.getId();
                        new d(playerActivity);
                        InterfaceC23815d interfaceC23815dMo26494b2 = C19965G.f64588a.mo26494b(PlayerLyricsViewModel.class);
                        new e(playerActivity);
                        new f(playerActivity);
                        C9167f0 viewModelStore2 = playerActivity.getViewModelStore();
                        C9165e0.c defaultViewModelProviderFactory2 = playerActivity.getDefaultViewModelProviderFactory();
                        C23411d c23411dM1027c2 = C0532k.m1027c(defaultViewModelProviderFactory2, "factory", viewModelStore2, defaultViewModelProviderFactory2, playerActivity.getDefaultViewModelCreationExtras());
                        String strMo26514h2 = interfaceC23815dMo26494b2.mo26514h();
                        if (strMo26514h2 == null) {
                            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                        }
                        PlayerLyricsViewModel playerLyricsViewModel2 = (PlayerLyricsViewModel) c23411dM1027c2.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h2), interfaceC23815dMo26494b2);
                        String id3 = collectionItemView.getId();
                        C19981l.m26524f(id3, "getId(...)");
                        playerLyricsViewModel2.setLyricsDeeplink(id3, C22829a.m29134b(fFloatValue), true);
                        return Unit.f64582a;
                    }
                    if (str5 != null || (fM2966p2 = C1731v.m2966p(str5)) == null) {
                        iM29134b = -1;
                    } else {
                        iM29134b = C22829a.m29134b(fM2966p2.floatValue() * ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
                    }
                    c14099k0 = new C14099k0(iM29134b, 1, collectionItemView, playerActivity);
                    str = null;
                    this.f52740c = null;
                    this.f52738a = iM29134b;
                    this.f52739b = 3;
                    if (C12079G.m16146f(MediaSessionConstants.EVENT_QUEUE_ITEMS_ADDED, c14099k0, this) != enumC18475a) {
                        c25744wMo4100c = c2806x.mo4100c();
                        if (c25744wMo4100c != null) {
                            str3 = c25744wMo4100c.f88925a;
                        } else {
                            str3 = str;
                        }
                        if (!C19981l.m26521c(collectionItemView.getId(), str3)) {
                            this.f52738a = iM29134b;
                            this.f52739b = 4;
                            objM16141a = C12079G.m16141a(c2806x, this);
                        }
                        collectionItemView.getId();
                        if (!C19981l.m26521c(collectionItemView.getId(), str3)) {
                            return new Integer(Log.w(str2, "handleReceivedLyricsShareDeepLink(): received playbackId DOESN'T match shared lyrics song adamId. Unable to start playback from the Lyrics Snippet Start Point!"));
                        }
                        if (iM29134b != -1) {
                            new C26194a(playerActivity);
                            interfaceC23815dMo26494b = C19965G.f64588a.mo26494b(PlayerLyricsViewModel.class);
                            new b(playerActivity);
                            new c(playerActivity);
                            C9167f0 viewModelStore3 = playerActivity.getViewModelStore();
                            C9165e0.c defaultViewModelProviderFactory3 = playerActivity.getDefaultViewModelProviderFactory();
                            c23411dM1027c = C0532k.m1027c(defaultViewModelProviderFactory3, "factory", viewModelStore3, defaultViewModelProviderFactory3, playerActivity.getDefaultViewModelCreationExtras());
                            strMo26514h = interfaceC23815dMo26494b.mo26514h();
                            if (strMo26514h == null) {
                                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                            }
                            PlayerLyricsViewModel playerLyricsViewModel3 = (PlayerLyricsViewModel) c23411dM1027c.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dMo26494b);
                            String id4 = collectionItemView.getId();
                            C19981l.m26524f(id4, "getId(...)");
                            playerLyricsViewModel3.setLyricsDeeplink(id4, iM29134b, false);
                        } else {
                            C4060K.m6151c(Log.w(str2, "handleReceivedLyricsShareDeepLink(): " + str5 + str4));
                        }
                        playerActivity.m15990c1(true);
                        return Unit.f64582a;
                    }
                    return enumC18475a;
                }
                if (i10 == 3) {
                    iM29134b = this.f52738a;
                    C8541r.m11034b(obj);
                    str4 = " is not a Float. Unable to initialize TSL display and music playback start positions";
                    str2 = "LyricsCoroutines";
                    str = null;
                    c25744wMo4100c = c2806x.mo4100c();
                    if (c25744wMo4100c != null) {
                        str3 = c25744wMo4100c.f88925a;
                    } else {
                        str3 = str;
                    }
                    if (!C19981l.m26521c(collectionItemView.getId(), str3)) {
                        this.f52738a = iM29134b;
                        this.f52739b = 4;
                        objM16141a = C12079G.m16141a(c2806x, this);
                    }
                    collectionItemView.getId();
                    if (!C19981l.m26521c(collectionItemView.getId(), str3)) {
                        return new Integer(Log.w(str2, "handleReceivedLyricsShareDeepLink(): received playbackId DOESN'T match shared lyrics song adamId. Unable to start playback from the Lyrics Snippet Start Point!"));
                    }
                    if (iM29134b != -1) {
                        new C26194a(playerActivity);
                        interfaceC23815dMo26494b = C19965G.f64588a.mo26494b(PlayerLyricsViewModel.class);
                        new b(playerActivity);
                        new c(playerActivity);
                        C9167f0 viewModelStore4 = playerActivity.getViewModelStore();
                        C9165e0.c defaultViewModelProviderFactory4 = playerActivity.getDefaultViewModelProviderFactory();
                        c23411dM1027c = C0532k.m1027c(defaultViewModelProviderFactory4, "factory", viewModelStore4, defaultViewModelProviderFactory4, playerActivity.getDefaultViewModelCreationExtras());
                        strMo26514h = interfaceC23815dMo26494b.mo26514h();
                        if (strMo26514h == null) {
                            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                        }
                        PlayerLyricsViewModel playerLyricsViewModel4 = (PlayerLyricsViewModel) c23411dM1027c.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dMo26494b);
                        String id5 = collectionItemView.getId();
                        C19981l.m26524f(id5, "getId(...)");
                        playerLyricsViewModel4.setLyricsDeeplink(id5, iM29134b, false);
                    } else {
                        C4060K.m6151c(Log.w(str2, "handleReceivedLyricsShareDeepLink(): " + str5 + str4));
                    }
                    playerActivity.m15990c1(true);
                    return Unit.f64582a;
                }
                if (i10 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i11 = this.f52738a;
                C8541r.m11034b(obj);
                iM29134b = i11;
                str4 = " is not a Float. Unable to initialize TSL display and music playback start positions";
                str2 = "LyricsCoroutines";
                objM16141a = obj;
            }
            str3 = (String) objM16141a;
            collectionItemView.getId();
            if (!C19981l.m26521c(collectionItemView.getId(), str3)) {
                return new Integer(Log.w(str2, "handleReceivedLyricsShareDeepLink(): received playbackId DOESN'T match shared lyrics song adamId. Unable to start playback from the Lyrics Snippet Start Point!"));
            }
            if (iM29134b != -1) {
                new C26194a(playerActivity);
                interfaceC23815dMo26494b = C19965G.f64588a.mo26494b(PlayerLyricsViewModel.class);
                new b(playerActivity);
                new c(playerActivity);
                C9167f0 viewModelStore5 = playerActivity.getViewModelStore();
                C9165e0.c defaultViewModelProviderFactory5 = playerActivity.getDefaultViewModelProviderFactory();
                c23411dM1027c = C0532k.m1027c(defaultViewModelProviderFactory5, "factory", viewModelStore5, defaultViewModelProviderFactory5, playerActivity.getDefaultViewModelCreationExtras());
                strMo26514h = interfaceC23815dMo26494b.mo26514h();
                if (strMo26514h == null) {
                    throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                }
                PlayerLyricsViewModel playerLyricsViewModel5 = (PlayerLyricsViewModel) c23411dM1027c.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dMo26494b);
                String id6 = collectionItemView.getId();
                C19981l.m26524f(id6, "getId(...)");
                playerLyricsViewModel5.setLyricsDeeplink(id6, iM29134b, false);
            } else {
                C4060K.m6151c(Log.w(str2, "handleReceivedLyricsShareDeepLink(): " + str5 + str4));
            }
            playerActivity.m15990c1(true);
            return Unit.f64582a;
            InterfaceC4052G interfaceC4052G5 = interfaceC4052G2;
            enumC13745l = (PlayerMainFragment.EnumC13745l) objM16147g;
            interfaceC4052G = interfaceC4052G5;
            Objects.toString(enumC13745l);
            enumC13745l2 = PlayerMainFragment.EnumC13745l.LYRICS;
            if (enumC13745l == enumC13745l2) {
            }
            MutableLiveData<Boolean> mutableLiveData3 = playerActivity.f42434Y0;
            C19981l.m26524f(mutableLiveData3, "getLivePlayerShown(...)");
            this.f52740c = interfaceC4052G;
            this.f52739b = 2;
            objM16147g2 = C12079G.m16147g(mutableLiveData3, playerActivity, this);
            if (objM16147g2 != enumC18475a) {
                if (((Integer) playerActivity.f42448m1.getAttributeValue(40, Integer.class)).intValue() == 1) {
                    String str8 = str4;
                    playerActivity.m15989a1(true);
                    if (str5 != null) {
                    }
                    return new Integer(Log.w("LyricsCoroutines", "handleReceivedLyricsShareDeepLink(): " + str5 + str8));
                }
                if (str5 != null) {
                    iM29134b = -1;
                } else {
                    iM29134b = -1;
                }
                c14099k0 = new C14099k0(iM29134b, 1, collectionItemView, playerActivity);
                str = null;
                this.f52740c = null;
                this.f52738a = iM29134b;
                this.f52739b = 3;
                if (C12079G.m16146f(MediaSessionConstants.EVENT_QUEUE_ITEMS_ADDED, c14099k0, this) != enumC18475a) {
                    c25744wMo4100c = c2806x.mo4100c();
                    if (c25744wMo4100c != null) {
                        str3 = c25744wMo4100c.f88925a;
                    } else {
                        str3 = str;
                    }
                    if (!C19981l.m26521c(collectionItemView.getId(), str3)) {
                        this.f52738a = iM29134b;
                        this.f52739b = 4;
                        objM16141a = C12079G.m16141a(c2806x, this);
                    }
                    collectionItemView.getId();
                    if (!C19981l.m26521c(collectionItemView.getId(), str3)) {
                        return new Integer(Log.w(str2, "handleReceivedLyricsShareDeepLink(): received playbackId DOESN'T match shared lyrics song adamId. Unable to start playback from the Lyrics Snippet Start Point!"));
                    }
                    if (iM29134b != -1) {
                        new C26194a(playerActivity);
                        interfaceC23815dMo26494b = C19965G.f64588a.mo26494b(PlayerLyricsViewModel.class);
                        new b(playerActivity);
                        new c(playerActivity);
                        C9167f0 viewModelStore6 = playerActivity.getViewModelStore();
                        C9165e0.c defaultViewModelProviderFactory6 = playerActivity.getDefaultViewModelProviderFactory();
                        c23411dM1027c = C0532k.m1027c(defaultViewModelProviderFactory6, "factory", viewModelStore6, defaultViewModelProviderFactory6, playerActivity.getDefaultViewModelCreationExtras());
                        strMo26514h = interfaceC23815dMo26494b.mo26514h();
                        if (strMo26514h == null) {
                            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                        }
                        PlayerLyricsViewModel playerLyricsViewModel6 = (PlayerLyricsViewModel) c23411dM1027c.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dMo26494b);
                        String id7 = collectionItemView.getId();
                        C19981l.m26524f(id7, "getId(...)");
                        playerLyricsViewModel6.setLyricsDeeplink(id7, iM29134b, false);
                    } else {
                        C4060K.m6151c(Log.w(str2, "handleReceivedLyricsShareDeepLink(): " + str5 + str4));
                    }
                    playerActivity.m15990c1(true);
                    return Unit.f64582a;
                }
            }
            return enumC18475a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15578o0(PlayerActivity playerActivity, String str, C2806x c2806x, CollectionItemView collectionItemView, Continuation<? super C15578o0> continuation) {
        super(2, continuation);
        this.f52734c = playerActivity;
        this.f52735d = str;
        this.f52736e = c2806x;
        this.f52737f = collectionItemView;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C15578o0 c15578o0 = new C15578o0(this.f52734c, this.f52735d, this.f52736e, this.f52737f, continuation);
        c15578o0.f52733b = obj;
        return c15578o0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C15578o0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        C4073Q0 c4073q0;
        InterfaceC4052G interfaceC4052G;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f52732a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC4052G interfaceC4052G2 = (InterfaceC4052G) this.f52733b;
            try {
                a aVar = new a(this.f52734c, this.f52735d, this.f52736e, this.f52737f, null);
                this.f52733b = interfaceC4052G2;
                this.f52732a = 1;
                if (C4076S0.m6183b(30000L, aVar, this) == enumC18475a) {
                    return enumC18475a;
                }
            } catch (C4073Q0 e10) {
                c4073q0 = e10;
                interfaceC4052G = interfaceC4052G2;
                C4054H.m6144c(interfaceC4052G, "handleReceivedLyricsShareDeepLink(): Handling the lyrics share deeplink did not complete within the timeout (30000 ms)", c4073q0);
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC4052G = (InterfaceC4052G) this.f52733b;
            try {
                C8541r.m11034b(obj);
            } catch (C4073Q0 e11) {
                c4073q0 = e11;
                C4054H.m6144c(interfaceC4052G, "handleReceivedLyricsShareDeepLink(): Handling the lyrics share deeplink did not complete within the timeout (30000 ms)", c4073q0);
            }
        }
        return Unit.f64582a;
    }
}
