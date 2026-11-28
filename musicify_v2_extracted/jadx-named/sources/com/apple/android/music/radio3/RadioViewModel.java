package com.apple.android.music.radio3;

import ai.C8535l;
import ai.C8537n;
import ai.C8541r;
import ai.InterfaceC8534k;
import android.net.Uri;
import androidx.lifecycle.AbstractC9159b0;
import androidx.lifecycle.C9161c0;
import bi.C10056H;
import bi.C10075n;
import bi.C10076o;
import bi.C10083v;
import bi.C10086y;
import com.apple.android.music.collection.mediaapi.viewmodel.UtilsKt;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.Grouping;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.RadioStation;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.typeadapter.FcStructureTypeAdapter;
import com.apple.android.music.utils.C15564i;
import com.apple.android.music.utils.EnumC15595x;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p067D1.C0767v;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p334Pj.C4677c;
import p334Pj.C4685k;
import p334Pj.InterfaceC4682h;
import p347Qb.C4777a;
import p355Qj.C4863f0;
import p355Qj.C4877m0;
import p355Qj.C4881o0;
import p355Qj.C4885q0;
import p355Qj.C4900y;
import p355Qj.InterfaceC4866h;
import p355Qj.InterfaceC4869i0;
import p355Qj.InterfaceC4879n0;
import p355Qj.InterfaceC4893u0;
import p355Qj.InterfaceC4899x0;
import p376Rj.C5496k;
import p429Ua.C6689N;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p712ja.C19418a1;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p890u3.C23408a;
import p929w9.InterfaceC24474a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 ?2\u00020\u0001:\u0002@AB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\n\u0010\bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u0003R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001b\u0010&\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001c\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u001f\u0010+\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0*8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R(\u00100\u001a\u0004\u0018\u00010\u00042\b\u0010/\u001a\u0004\u0018\u00010\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R(\u00104\u001a\u0004\u0018\u00010\u00042\b\u0010/\u001a\u0004\u0018\u00010\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b4\u00101\u001a\u0004\b5\u00103R(\u00106\u001a\u0004\u0018\u00010\u00042\b\u0010/\u001a\u0004\u0018\u00010\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b6\u00101\u001a\u0004\b7\u00103R#\u0010:\u001a\b\u0012\u0004\u0012\u000209088\u0006¢\u0006\u0012\n\u0004\b:\u0010;\u0012\u0004\b>\u0010\u0003\u001a\u0004\b<\u0010=¨\u0006B"}, m26487d2 = {"Lcom/apple/android/music/radio3/RadioViewModel;", "Landroidx/lifecycle/b0;", "<init>", "()V", "", "url", "", "getPersonalStationItem", "(Ljava/lang/String;)V", "genreStationUrl", "loadGenreStation", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "element", "", "isEditorialIncluded", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z", "", "fcKind", "isValidFcKind", "(I)Z", "stationUrl", "shouldUseDirectPlay", "(Ljava/lang/String;)Z", "reload", "LPj/h;", "loadPage", "LPj/h;", "Lcom/apple/android/music/typeadapter/FcStructureTypeAdapter;", "fcStructureTypeAdapter", "Lcom/apple/android/music/typeadapter/FcStructureTypeAdapter;", "Lcom/apple/android/music/radio3/RadioViewModel$b;", "dataSource", "Lcom/apple/android/music/radio3/RadioViewModel$b;", "Lw9/a;", "mediaApi$delegate", "Lai/k;", "getMediaApi", "()Lw9/a;", "mediaApi", "LQj/i0;", "_personalGenreStationResult", "LQj/i0;", "LQj/n0;", "personalGenreStationResult", "LQj/n0;", "getPersonalGenreStationResult", "()LQj/n0;", "value", Event.PAGE_ID, "Ljava/lang/String;", "getPageId", "()Ljava/lang/String;", "pageRecoId", "getPageRecoId", "rootUrl", "getRootUrl", "LQj/x0;", "Lcom/apple/android/music/radio3/g;", "radioUiStateFlow", "LQj/x0;", "getRadioUiStateFlow", "()LQj/x0;", "getRadioUiStateFlow$annotations", "Companion", CarrierLinkQueryParameters.ADAM_ID, "b", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class RadioViewModel extends AbstractC9159b0 {
    public static final int $stable = 8;
    private static final String TAG = "RadioViewModel";
    private final InterfaceC4869i0<MediaEntity> _personalGenreStationResult;
    private final C14284b dataSource;
    private final FcStructureTypeAdapter fcStructureTypeAdapter;
    private final InterfaceC4682h<Unit> loadPage;

    /* JADX INFO: renamed from: mediaApi$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k mediaApi;
    private String pageId;
    private String pageRecoId;
    private final InterfaceC4879n0<MediaEntity> personalGenreStationResult;
    private final InterfaceC4899x0<InterfaceC14299g> radioUiStateFlow;
    private String rootUrl;

    /* JADX INFO: renamed from: com.apple.android.music.radio3.RadioViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14284b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int f49594a = 0;

        /* JADX INFO: renamed from: a */
        public static HashMap m17711a(C14284b c14284b) {
            C10086y c10086y = C10086y.f36820a;
            C4777a.f15977a.getClass();
            HashMap mapM14323r = C10056H.m14323r(new Pair("platform", "android"), new Pair(Grouping.Relationship.TABS, C4777a.m7054h() ? "subscriber" : "nonsubscriber"), new Pair("extend[stations]", "editorialArtwork"), new Pair("include[stations]", RadioStation.Relationship.EVENTS), new Pair("art[url]", "c"));
            mapM14323r.putAll(c10086y);
            return mapM14323r;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio3.RadioViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.radio3.RadioViewModel$getPersonalStationItem$1", m24904f = "RadioViewModel.kt", m24905l = {C13449BR.height, C13449BR.heroOverlayTitle}, m24906m = "invokeSuspend")
    public static final class C14285c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f49595a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f49596b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ RadioViewModel f49597c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14285c(String str, RadioViewModel radioViewModel, Continuation<? super C14285c> continuation) {
            super(2, continuation);
            this.f49596b = str;
            this.f49597c = radioViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C14285c(this.f49596b, this.f49597c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14285c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:33:0x007f, code lost:
        
            if (r0.emit(r7, r6) == r1) goto L34;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Uri uri;
            String lastPathSegment;
            MediaEntity[] data;
            MediaEntity mediaEntity;
            String str = this.f49596b;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f49595a;
            RadioViewModel radioViewModel = this.f49597c;
            try {
                if (i10 != 0) {
                    if (i10 == 1) {
                        C8541r.m11034b(obj);
                    } else {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C8541r.m11034b(obj);
                    }
                    return Unit.f64582a;
                }
                C8541r.m11034b(obj);
                String str2 = "personal";
                if (UtilsKt.m15594c(str) && str != null && (uri = Uri.parse(str)) != null && (lastPathSegment = uri.getLastPathSegment()) != null) {
                    str2 = lastPathSegment;
                }
                HashMap mapM14323r = C10056H.m14323r(new Pair("filter[identity]", str2));
                InterfaceC24474a mediaApi = radioViewModel.getMediaApi();
                this.f49595a = 1;
                obj = mediaApi.mo30571G("stations", mapM14323r, this);
                if (obj == enumC18475a) {
                }
                return enumC18475a;
                MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
                if (mediaApiResponse != null && (data = mediaApiResponse.getData()) != null && (mediaEntity = (MediaEntity) C10075n.m14359S(data)) != null) {
                    String unused = RadioViewModel.TAG;
                    mediaEntity.getId();
                    mediaEntity.getTitle();
                    InterfaceC4869i0 interfaceC4869i0 = radioViewModel._personalGenreStationResult;
                    this.f49595a = 2;
                }
            } catch (Exception unused2) {
                String unused3 = RadioViewModel.TAG;
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio3.RadioViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.radio3.RadioViewModel$loadGenreStation$1", m24904f = "RadioViewModel.kt", m24905l = {C13449BR.imageUrls, C13449BR.indicatorColor}, m24906m = "invokeSuspend")
    public static final class C14286d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public HashMap f49598a;

        /* JADX INFO: renamed from: b */
        public int f49599b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f49600c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ RadioViewModel f49601d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14286d(String str, RadioViewModel radioViewModel, Continuation<? super C14286d> continuation) {
            super(2, continuation);
            this.f49600c = str;
            this.f49601d = radioViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C14286d(this.f49600c, this.f49601d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14286d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:35:0x00af, code lost:
        
            if (r10.emit(r5, r9) == r0) goto L36;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            HashMap map;
            MediaEntity[] data;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f49599b;
            RadioViewModel radioViewModel = this.f49601d;
            try {
                if (i10 != 0) {
                    if (i10 == 1) {
                        map = this.f49598a;
                        C8541r.m11034b(obj);
                    } else {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C8541r.m11034b(obj);
                    }
                    return Unit.f64582a;
                }
                C8541r.m11034b(obj);
                Uri uri = Uri.parse(this.f49600c);
                map = new HashMap();
                for (String str : uri.getQueryParameterNames()) {
                    String str2 = "filter[" + str + "]";
                    if (uri.getQueryParameter(str) != null) {
                        String queryParameter = uri.getQueryParameter(str);
                        C19981l.m26522d(queryParameter);
                        map.put(str2, queryParameter);
                    }
                }
                map.put("with", "broadcastStations");
                InterfaceC24474a mediaApi = radioViewModel.getMediaApi();
                this.f49598a = map;
                this.f49599b = 1;
                obj = mediaApi.mo30625n0(map, this);
                if (obj == enumC18475a) {
                }
                return enumC18475a;
                MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
                MediaEntity mediaEntity = (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) ? null : (MediaEntity) C10075n.m14359S(data);
                String unused = RadioViewModel.TAG;
                if (mediaApiResponse != null) {
                    mediaApiResponse.getData();
                }
                Objects.toString(mediaEntity);
                Objects.toString(map);
                if (mediaEntity != null) {
                    InterfaceC4869i0 interfaceC4869i0 = radioViewModel._personalGenreStationResult;
                    this.f49598a = null;
                    this.f49599b = 2;
                }
            } catch (Exception unused2) {
                String unused3 = RadioViewModel.TAG;
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio3.RadioViewModel$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.radio3.RadioViewModel$radioUiStateFlow$1", m24904f = "RadioViewModel.kt", m24905l = {73}, m24906m = "invokeSuspend")
    public static final class C14287e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super Unit>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f49602a;

        public C14287e(Continuation<? super C14287e> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RadioViewModel.this.new C14287e(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4866h<? super Unit> interfaceC4866h, Continuation<? super Unit> continuation) {
            return ((C14287e) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f49602a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4682h interfaceC4682h = RadioViewModel.this.loadPage;
                Unit unit = Unit.f64582a;
                this.f49602a = 1;
                if (interfaceC4682h.mo6942I(unit, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio3.RadioViewModel$f */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.radio3.RadioViewModel$radioUiStateFlow$2", m24904f = "RadioViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C14288f extends AbstractC18781i implements InterfaceC21237p<Unit, Continuation<? super Boolean>, Object> {
        public C14288f() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C14288f(2, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(Unit unit, Continuation<? super Boolean> continuation) {
            return ((C14288f) create(unit, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0020  */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            boolean z10;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            if (C0767v.m1394e().m26791a().isLoggedIn()) {
                C4777a.f15977a.getClass();
                if (C4777a.m7054h()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            return Boolean.valueOf(z10);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio3.RadioViewModel$g */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.radio3.RadioViewModel$radioUiStateFlow$3", m24904f = "RadioViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C14289g extends AbstractC18781i implements InterfaceC21238q<Boolean, String, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ boolean f49604a;

        /* JADX INFO: renamed from: com.apple.android.music.radio3.RadioViewModel$g$a */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f49605a;

            static {
                int[] iArr = new int[EnumC15595x.values().length];
                try {
                    iArr[EnumC15595x.NOT_CIP_ELIGIBLE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC15595x.CIP_ELIGIBLE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC15595x.CIP_CHECK_IN_PROGRESS.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[EnumC15595x.HAS_CIP_LINKED_INDICATOR.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f49605a = iArr;
            }
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(Boolean bool, String str, Continuation<? super Boolean> continuation) {
            boolean zBooleanValue = bool.booleanValue();
            C14289g c14289g = new C14289g(3, continuation);
            c14289g.f49604a = zBooleanValue;
            return c14289g.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            boolean z10 = this.f49604a;
            int i10 = a.f49605a[C15564i.m19436s().ordinal()];
            boolean z11 = true;
            if (i10 != 1) {
                if (i10 != 2 && i10 != 3 && i10 != 4) {
                    throw new C8537n();
                }
            } else if (!z10) {
                z11 = false;
            }
            return Boolean.valueOf(z11);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio3.RadioViewModel$h */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.radio3.RadioViewModel$radioUiStateFlow$4$1", m24904f = "RadioViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C14290h extends AbstractC18781i implements InterfaceC21237p<MediaApiResponse, Continuation<? super InterfaceC14299g>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f49606a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ boolean f49608c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14290h(boolean z10, Continuation<? super C14290h> continuation) {
            super(2, continuation);
            this.f49608c = z10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C14290h c14290h = RadioViewModel.this.new C14290h(this.f49608c, continuation);
            c14290h.f49606a = obj;
            return c14290h;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(MediaApiResponse mediaApiResponse, Continuation<? super InterfaceC14299g> continuation) {
            return ((C14290h) create(mediaApiResponse, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            Error[] errors;
            Error[] errors2;
            Map<String, Relationship> relationships;
            Relationship relationship;
            Map<String, Relationship> relationships2;
            Relationship relationship2;
            MediaEntity[] entities;
            MediaEntity[] data;
            MediaEntity mediaEntity;
            MediaEntity[] data2;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            MediaApiResponse mediaApiResponse = (MediaApiResponse) this.f49606a;
            List listM14379m0 = null;
            MediaEntity mediaEntity2 = (mediaApiResponse == null || (data2 = mediaApiResponse.getData()) == null) ? null : (MediaEntity) C10075n.m14359S(data2);
            String id2 = (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null || (mediaEntity = (MediaEntity) C10075n.m14359S(data)) == null) ? null : mediaEntity.getId();
            RadioViewModel radioViewModel = RadioViewModel.this;
            radioViewModel.pageId = id2;
            radioViewModel.pageRecoId = radioViewModel.getPageId();
            if (mediaApiResponse == null || !((errors2 = mediaApiResponse.getErrors()) == null || errors2.length == 0)) {
                if (mediaApiResponse != null && (errors = mediaApiResponse.getErrors()) != null) {
                    listM14379m0 = C10075n.m14379m0(errors);
                }
                return new InterfaceC14299g.a(listM14379m0);
            }
            radioViewModel.rootUrl = mediaEntity2 != null ? mediaEntity2.getHref() : null;
            MediaEntity mediaEntity3 = (mediaEntity2 == null || (relationships2 = mediaEntity2.getRelationships()) == null || (relationship2 = relationships2.get(Grouping.Relationship.TABS)) == null || (entities = relationship2.getEntities()) == null) ? null : (MediaEntity) C10075n.m14359S(entities);
            MediaEntity[] entities2 = (mediaEntity3 == null || (relationships = mediaEntity3.getRelationships()) == null || (relationship = relationships.get("children")) == null) ? null : relationship.getEntities();
            if (entities2 == null || entities2.length == 0) {
                return new InterfaceC14299g.a(null);
            }
            ArrayList arrayList = new ArrayList();
            for (MediaEntity mediaEntity4 : entities2) {
                if (radioViewModel.isEditorialIncluded(mediaEntity4)) {
                    arrayList.add(mediaEntity4);
                }
            }
            return new InterfaceC14299g.c(C10083v.m14428O0(arrayList), this.f49608c);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio3.RadioViewModel$i */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.radio3.RadioViewModel$reload$1", m24904f = "RadioViewModel.kt", m24905l = {C13449BR.isCollaborative}, m24906m = "invokeSuspend")
    public static final class C14291i extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f49609a;

        public C14291i(Continuation<? super C14291i> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RadioViewModel.this.new C14291i(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14291i) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f49609a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4682h interfaceC4682h = RadioViewModel.this.loadPage;
                Unit unit = Unit.f64582a;
                this.f49609a = 1;
                if (interfaceC4682h.mo6942I(unit, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio3.RadioViewModel$j */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.radio3.RadioViewModel$special$$inlined$flatMapLatest$1", m24904f = "RadioViewModel.kt", m24905l = {189}, m24906m = "invokeSuspend")
    public static final class C14292j extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super InterfaceC14299g>, Boolean, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f49611a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ InterfaceC4866h f49612b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f49613c;

        public C14292j(Continuation continuation) {
            super(3, continuation);
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super InterfaceC14299g> interfaceC4866h, Boolean bool, Continuation<? super Unit> continuation) {
            C14292j c14292j = RadioViewModel.this.new C14292j(continuation);
            c14292j.f49612b = interfaceC4866h;
            c14292j.f49613c = bool;
            return c14292j.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f49611a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4866h interfaceC4866h = this.f49612b;
                boolean zBooleanValue = ((Boolean) this.f49613c).booleanValue();
                RadioViewModel radioViewModel = RadioViewModel.this;
                C14284b c14284b = radioViewModel.dataSource;
                c14284b.getClass();
                C4877m0 c4877m0 = new C4877m0(new C14300h(c14284b, null));
                C7858c c7858c = C4087Y.f13770a;
                C5496k c5496kM16665C = C12947Q0.m16665C(C12947Q0.m16696z(c4877m0, ExecutorC7857b.f26834b), radioViewModel.new C14290h(zBooleanValue, null));
                this.f49611a = 1;
                if (C12947Q0.m16687q(interfaceC4866h, c5496kM16665C, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    public RadioViewModel() {
        C4677c c4677cM6971a = C4685k.m6971a(-1, 6, null);
        this.loadPage = c4677cM6971a;
        this.fcStructureTypeAdapter = new FcStructureTypeAdapter();
        this.dataSource = new C14284b();
        this.mediaApi = C8535l.m11031b(new C6689N(4));
        C4881o0 c4881o0M7125b = C4885q0.m7125b(0, 1, null, 5);
        this._personalGenreStationResult = c4881o0M7125b;
        this.personalGenreStationResult = C12947Q0.m16675e(c4881o0M7125b);
        C5496k c5496kM16665C = C12947Q0.m16665C(new C4900y(C12947Q0.m16666D(c4677cM6971a), new C14287e(null)), new C14288f(2, null));
        C19418a1.f62237a.getClass();
        this.radioUiStateFlow = C12947Q0.m16667E(C12947Q0.m16670H(new C4863f0(c5496kM16665C, C19418a1.m25760a(), new C14289g(3, null)), new C14292j(null)), C9161c0.m12808a(this), InterfaceC4893u0.a.f16419b, InterfaceC14299g.b.f49630a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC24474a getMediaApi() {
        return (InterfaceC24474a) this.mediaApi.getValue();
    }

    private final void getPersonalStationItem(String url) {
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b, null, new C14285c(url, this, null), 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isEditorialIncluded(MediaEntity element) {
        String kind = element.getKind();
        Integer numValueOf = kind != null ? Integer.valueOf(Integer.parseInt(kind)) : null;
        return (element instanceof EditorialElement) && numValueOf != null && isValidFcKind(numValueOf.intValue()) && !((EditorialElement) element).shouldExclude();
    }

    private final boolean isValidFcKind(int fcKind) {
        if (fcKind == 316 || fcKind == 488) {
            return true;
        }
        return this.fcStructureTypeAdapter.isValidFcKind(fcKind);
    }

    private final void loadGenreStation(String genreStationUrl) {
        if (genreStationUrl == null || genreStationUrl.length() == 0) {
            return;
        }
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b, null, new C14286d(genreStationUrl, this, null), 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC24474a mediaApi_delegate$lambda$0() {
        return MediaApiRepositoryHolder.INSTANCE.getMediaApiWithHTTPCache();
    }

    public final String getPageId() {
        return this.pageId;
    }

    public final String getPageRecoId() {
        return this.pageRecoId;
    }

    public final InterfaceC4879n0<MediaEntity> getPersonalGenreStationResult() {
        return this.personalGenreStationResult;
    }

    public final InterfaceC4899x0<InterfaceC14299g> getRadioUiStateFlow() {
        return this.radioUiStateFlow;
    }

    public final String getRootUrl() {
        return this.rootUrl;
    }

    public final void reload() {
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C14291i(null), 3);
    }

    public final boolean shouldUseDirectPlay(String stationUrl) {
        C19981l.m26525g(stationUrl, "stationUrl");
        List<String> pathSegments = Uri.parse(stationUrl).getPathSegments();
        if (!UtilsKt.m15594c(stationUrl)) {
            C19981l.m26522d(pathSegments);
            if (!C10083v.m14421H0(2, pathSegments).equals(C10076o.m14390t(Relationship.STATION_RELATIONSHIP_KEY, "me"))) {
                if (!pathSegments.contains("genre-stations")) {
                    return true;
                }
                loadGenreStation(stationUrl);
                return false;
            }
        }
        getPersonalStationItem(stationUrl);
        return false;
    }

    public static /* synthetic */ void getRadioUiStateFlow$annotations() {
    }
}
