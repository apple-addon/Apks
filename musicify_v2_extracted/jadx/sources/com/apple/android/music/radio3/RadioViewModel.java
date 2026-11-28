package com.apple.android.music.radio3;

import D1.v;
import Nj.C1699g;
import Nj.G;
import Nj.Y;
import Qj.C1849y;
import Qj.InterfaceC1833h;
import Qj.f0;
import Qj.i0;
import Qj.m0;
import Qj.n0;
import Qj.o0;
import Qj.q0;
import Qj.u0;
import Qj.x0;
import Ua.N;
import android.net.Uri;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import com.apple.android.music.collection.mediaapi.viewmodel.UtilsKt;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.Grouping;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.RadioStation;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.playback.BR;
import com.apple.android.music.typeadapter.FcStructureTypeAdapter;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.EnumC4182x;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.k;
import p020ai.l;
import p020ai.n;
import p020ai.r;
import p042bi.H;
import p042bi.o;
import p042bi.y;
import p202ja.a1;
import p308oi.p;
import p308oi.q;
import p455w9.InterfaceC6589a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 ?2\u00020\u0001:\u0002@AB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\n\u0010\bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u0003R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001b\u0010&\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001c\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u001f\u0010+\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0*8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R(\u00100\u001a\u0004\u0018\u00010\u00042\b\u0010/\u001a\u0004\u0018\u00010\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R(\u00104\u001a\u0004\u0018\u00010\u00042\b\u0010/\u001a\u0004\u0018\u00010\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b4\u00101\u001a\u0004\b5\u00103R(\u00106\u001a\u0004\u0018\u00010\u00042\b\u0010/\u001a\u0004\u0018\u00010\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b6\u00101\u001a\u0004\b7\u00103R#\u0010:\u001a\b\u0012\u0004\u0012\u000209088\u0006¢\u0006\u0012\n\u0004\b:\u0010;\u0012\u0004\b>\u0010\u0003\u001a\u0004\b<\u0010=¨\u0006B"}, d2 = {"Lcom/apple/android/music/radio3/RadioViewModel;", "Landroidx/lifecycle/b0;", "<init>", "()V", "", "url", "", "getPersonalStationItem", "(Ljava/lang/String;)V", "genreStationUrl", "loadGenreStation", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "element", "", "isEditorialIncluded", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z", "", "fcKind", "isValidFcKind", "(I)Z", "stationUrl", "shouldUseDirectPlay", "(Ljava/lang/String;)Z", "reload", "LPj/h;", "loadPage", "LPj/h;", "Lcom/apple/android/music/typeadapter/FcStructureTypeAdapter;", "fcStructureTypeAdapter", "Lcom/apple/android/music/typeadapter/FcStructureTypeAdapter;", "Lcom/apple/android/music/radio3/RadioViewModel$b;", "dataSource", "Lcom/apple/android/music/radio3/RadioViewModel$b;", "Lw9/a;", "mediaApi$delegate", "Lai/k;", "getMediaApi", "()Lw9/a;", "mediaApi", "LQj/i0;", "_personalGenreStationResult", "LQj/i0;", "LQj/n0;", "personalGenreStationResult", "LQj/n0;", "getPersonalGenreStationResult", "()LQj/n0;", "value", Event.PAGE_ID, "Ljava/lang/String;", "getPageId", "()Ljava/lang/String;", "pageRecoId", "getPageRecoId", "rootUrl", "getRootUrl", "LQj/x0;", "Lcom/apple/android/music/radio3/g;", "radioUiStateFlow", "LQj/x0;", "getRadioUiStateFlow", "()LQj/x0;", "getRadioUiStateFlow$annotations", "Companion", CarrierLinkQueryParameters.ADAM_ID, "b", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RadioViewModel extends b0 {
    public static final int $stable = 8;
    private static final String TAG = "RadioViewModel";
    private final i0<MediaEntity> _personalGenreStationResult;
    private final b dataSource;
    private final FcStructureTypeAdapter fcStructureTypeAdapter;
    private final Pj.h<Unit> loadPage;

    /* JADX INFO: renamed from: mediaApi$delegate, reason: from kotlin metadata */
    private final k mediaApi;
    private String pageId;
    private String pageRecoId;
    private final n0<MediaEntity> personalGenreStationResult;
    private final x0<com.apple.android.music.radio3.g> radioUiStateFlow;
    private String rootUrl;

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int f48293a = 0;

        public static HashMap a(b bVar) {
            y yVar = y.f36259a;
            Qb.a.f15781a.getClass();
            HashMap mapR = H.r(new Pair("platform", "android"), new Pair(Grouping.Relationship.TABS, Qb.a.h() ? "subscriber" : "nonsubscriber"), new Pair("extend[stations]", "editorialArtwork"), new Pair("include[stations]", RadioStation.Relationship.EVENTS), new Pair("art[url]", "c"));
            mapR.putAll(yVar);
            return mapR;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.radio3.RadioViewModel$getPersonalStationItem$1", f = "RadioViewModel.kt", l = {BR.height, BR.heroOverlayTitle}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48294a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f48295b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ RadioViewModel f48296c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, RadioViewModel radioViewModel, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f48295b = str;
            this.f48296c = radioViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f48295b, this.f48296c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:33:0x007f, code lost:
        
            if (r0.emit(r7, r6) == r1) goto L34;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.String r0 = r6.f48295b
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r6.f48294a
                com.apple.android.music.radio3.RadioViewModel r3 = r6.f48296c
                r4 = 2
                r5 = 1
                if (r2 == 0) goto L21
                if (r2 == r5) goto L1d
                if (r2 != r4) goto L15
                p020ai.r.b(r7)     // Catch: java.lang.Exception -> L82
                goto L85
            L15:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1d:
                p020ai.r.b(r7)     // Catch: java.lang.Exception -> L82
                goto L5a
            L21:
                p020ai.r.b(r7)
                boolean r7 = com.apple.android.music.collection.mediaapi.viewmodel.UtilsKt.c(r0)     // Catch: java.lang.Exception -> L82
                java.lang.String r2 = "personal"
                if (r7 == 0) goto L3c
                if (r0 == 0) goto L3c
                android.net.Uri r7 = android.net.Uri.parse(r0)     // Catch: java.lang.Exception -> L82
                if (r7 == 0) goto L3c
                java.lang.String r7 = r7.getLastPathSegment()     // Catch: java.lang.Exception -> L82
                if (r7 != 0) goto L3b
                goto L3c
            L3b:
                r2 = r7
            L3c:
                java.lang.String r7 = "filter[identity]"
                kotlin.Pair r0 = new kotlin.Pair     // Catch: java.lang.Exception -> L82
                r0.<init>(r7, r2)     // Catch: java.lang.Exception -> L82
                kotlin.Pair[] r7 = new kotlin.Pair[]{r0}     // Catch: java.lang.Exception -> L82
                java.util.HashMap r7 = p042bi.H.r(r7)     // Catch: java.lang.Exception -> L82
                w9.a r0 = com.apple.android.music.radio3.RadioViewModel.access$getMediaApi(r3)     // Catch: java.lang.Exception -> L82
                java.lang.String r2 = "stations"
                r6.f48294a = r5     // Catch: java.lang.Exception -> L82
                java.lang.Object r7 = r0.G(r2, r7, r6)     // Catch: java.lang.Exception -> L82
                if (r7 != r1) goto L5a
                goto L81
            L5a:
                com.apple.android.music.mediaapi.repository.MediaApiResponse r7 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r7     // Catch: java.lang.Exception -> L82
                if (r7 == 0) goto L85
                com.apple.android.music.mediaapi.models.MediaEntity[] r7 = r7.getData()     // Catch: java.lang.Exception -> L82
                if (r7 == 0) goto L85
                java.lang.Object r7 = p042bi.n.S(r7)     // Catch: java.lang.Exception -> L82
                com.apple.android.music.mediaapi.models.MediaEntity r7 = (com.apple.android.music.mediaapi.models.MediaEntity) r7     // Catch: java.lang.Exception -> L82
                if (r7 == 0) goto L85
                com.apple.android.music.radio3.RadioViewModel.access$getTAG$cp()     // Catch: java.lang.Exception -> L82
                r7.getId()     // Catch: java.lang.Exception -> L82
                r7.getTitle()     // Catch: java.lang.Exception -> L82
                Qj.i0 r0 = com.apple.android.music.radio3.RadioViewModel.access$get_personalGenreStationResult$p(r3)     // Catch: java.lang.Exception -> L82
                r6.f48294a = r4     // Catch: java.lang.Exception -> L82
                java.lang.Object r6 = r0.emit(r7, r6)     // Catch: java.lang.Exception -> L82
                if (r6 != r1) goto L85
            L81:
                return r1
            L82:
                com.apple.android.music.radio3.RadioViewModel.access$getTAG$cp()
            L85:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.radio3.RadioViewModel.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.radio3.RadioViewModel$loadGenreStation$1", f = "RadioViewModel.kt", l = {BR.imageUrls, BR.indicatorColor}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public HashMap f48297a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f48298b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f48299c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ RadioViewModel f48300d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, RadioViewModel radioViewModel, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f48299c = str;
            this.f48300d = radioViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f48299c, this.f48300d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:35:0x00af, code lost:
        
            if (r10.emit(r5, r9) == r0) goto L36;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r9.f48298b
                com.apple.android.music.radio3.RadioViewModel r2 = r9.f48300d
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L21
                if (r1 == r4) goto L1b
                if (r1 != r3) goto L13
                p020ai.r.b(r10)     // Catch: java.lang.Exception -> Lb2
                goto Lb5
            L13:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L1b:
                java.util.HashMap r1 = r9.f48297a
                p020ai.r.b(r10)     // Catch: java.lang.Exception -> Lb2
                goto L80
            L21:
                p020ai.r.b(r10)
                java.lang.String r10 = r9.f48299c     // Catch: java.lang.Exception -> Lb2
                android.net.Uri r10 = android.net.Uri.parse(r10)     // Catch: java.lang.Exception -> Lb2
                java.util.HashMap r1 = new java.util.HashMap     // Catch: java.lang.Exception -> Lb2
                r1.<init>()     // Catch: java.lang.Exception -> Lb2
                java.util.Set r5 = r10.getQueryParameterNames()     // Catch: java.lang.Exception -> Lb2
                java.util.Iterator r5 = r5.iterator()     // Catch: java.lang.Exception -> Lb2
            L37:
                boolean r6 = r5.hasNext()     // Catch: java.lang.Exception -> Lb2
                if (r6 == 0) goto L6a
                java.lang.Object r6 = r5.next()     // Catch: java.lang.Exception -> Lb2
                java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.Exception -> Lb2
                java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lb2
                r7.<init>()     // Catch: java.lang.Exception -> Lb2
                java.lang.String r8 = "filter["
                r7.append(r8)     // Catch: java.lang.Exception -> Lb2
                r7.append(r6)     // Catch: java.lang.Exception -> Lb2
                java.lang.String r8 = "]"
                r7.append(r8)     // Catch: java.lang.Exception -> Lb2
                java.lang.String r7 = r7.toString()     // Catch: java.lang.Exception -> Lb2
                java.lang.String r8 = r10.getQueryParameter(r6)     // Catch: java.lang.Exception -> Lb2
                if (r8 == 0) goto L37
                java.lang.String r6 = r10.getQueryParameter(r6)     // Catch: java.lang.Exception -> Lb2
                kotlin.jvm.internal.l.d(r6)     // Catch: java.lang.Exception -> Lb2
                r1.put(r7, r6)     // Catch: java.lang.Exception -> Lb2
                goto L37
            L6a:
                java.lang.String r10 = "with"
                java.lang.String r5 = "broadcastStations"
                r1.put(r10, r5)     // Catch: java.lang.Exception -> Lb2
                w9.a r10 = com.apple.android.music.radio3.RadioViewModel.access$getMediaApi(r2)     // Catch: java.lang.Exception -> Lb2
                r9.f48297a = r1     // Catch: java.lang.Exception -> Lb2
                r9.f48298b = r4     // Catch: java.lang.Exception -> Lb2
                java.lang.Object r10 = r10.n0(r1, r9)     // Catch: java.lang.Exception -> Lb2
                if (r10 != r0) goto L80
                goto Lb1
            L80:
                com.apple.android.music.mediaapi.repository.MediaApiResponse r10 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r10     // Catch: java.lang.Exception -> Lb2
                r4 = 0
                if (r10 == 0) goto L92
                com.apple.android.music.mediaapi.models.MediaEntity[] r5 = r10.getData()     // Catch: java.lang.Exception -> Lb2
                if (r5 == 0) goto L92
                java.lang.Object r5 = p042bi.n.S(r5)     // Catch: java.lang.Exception -> Lb2
                com.apple.android.music.mediaapi.models.MediaEntity r5 = (com.apple.android.music.mediaapi.models.MediaEntity) r5     // Catch: java.lang.Exception -> Lb2
                goto L93
            L92:
                r5 = r4
            L93:
                com.apple.android.music.radio3.RadioViewModel.access$getTAG$cp()     // Catch: java.lang.Exception -> Lb2
                if (r10 == 0) goto L9b
                r10.getData()     // Catch: java.lang.Exception -> Lb2
            L9b:
                java.util.Objects.toString(r5)     // Catch: java.lang.Exception -> Lb2
                java.util.Objects.toString(r1)     // Catch: java.lang.Exception -> Lb2
                if (r5 == 0) goto Lb5
                Qj.i0 r10 = com.apple.android.music.radio3.RadioViewModel.access$get_personalGenreStationResult$p(r2)     // Catch: java.lang.Exception -> Lb2
                r9.f48297a = r4     // Catch: java.lang.Exception -> Lb2
                r9.f48298b = r3     // Catch: java.lang.Exception -> Lb2
                java.lang.Object r9 = r10.emit(r5, r9)     // Catch: java.lang.Exception -> Lb2
                if (r9 != r0) goto Lb5
            Lb1:
                return r0
            Lb2:
                com.apple.android.music.radio3.RadioViewModel.access$getTAG$cp()
            Lb5:
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.radio3.RadioViewModel.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.radio3.RadioViewModel$radioUiStateFlow$1", f = "RadioViewModel.kt", l = {73}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p<InterfaceC1833h<? super Unit>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48301a;

        public e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RadioViewModel.this.new e(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(InterfaceC1833h<? super Unit> interfaceC1833h, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f48301a;
            if (i10 == 0) {
                r.b(obj);
                Pj.h hVar = RadioViewModel.this.loadPage;
                Unit unit = Unit.f62964a;
                this.f48301a = 1;
                if (hVar.I(unit, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.radio3.RadioViewModel$radioUiStateFlow$2", f = "RadioViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p<Unit, Continuation<? super Boolean>, Object> {
        public f() {
            throw null;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(2, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Unit unit, Continuation<? super Boolean> continuation) {
            return ((f) create(unit, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0020  */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            boolean z10;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            if (v.e().a().isLoggedIn()) {
                Qb.a.f15781a.getClass();
                if (Qb.a.h()) {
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

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.radio3.RadioViewModel$radioUiStateFlow$3", f = "RadioViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements q<Boolean, String, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ boolean f48303a;

        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f48304a;

            static {
                int[] iArr = new int[EnumC4182x.values().length];
                try {
                    iArr[EnumC4182x.NOT_CIP_ELIGIBLE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC4182x.CIP_ELIGIBLE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC4182x.CIP_CHECK_IN_PROGRESS.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[EnumC4182x.HAS_CIP_LINKED_INDICATOR.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f48304a = iArr;
            }
        }

        @Override // p308oi.q
        public final Object invoke(Boolean bool, String str, Continuation<? super Boolean> continuation) {
            boolean zBooleanValue = bool.booleanValue();
            g gVar = new g(3, continuation);
            gVar.f48303a = zBooleanValue;
            return gVar.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            boolean z10 = this.f48303a;
            int i10 = a.f48304a[C4153i.s().ordinal()];
            boolean z11 = true;
            if (i10 != 1) {
                if (i10 != 2 && i10 != 3 && i10 != 4) {
                    throw new n();
                }
            } else if (!z10) {
                z11 = false;
            }
            return Boolean.valueOf(z11);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.radio3.RadioViewModel$radioUiStateFlow$4$1", f = "RadioViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class h extends p150gi.i implements p<MediaApiResponse, Continuation<? super com.apple.android.music.radio3.g>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f48305a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f48307c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(boolean z10, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f48307c = z10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            h hVar = RadioViewModel.this.new h(this.f48307c, continuation);
            hVar.f48305a = obj;
            return hVar;
        }

        @Override // p308oi.p
        public final Object invoke(MediaApiResponse mediaApiResponse, Continuation<? super com.apple.android.music.radio3.g> continuation) {
            return ((h) create(mediaApiResponse, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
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
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            MediaApiResponse mediaApiResponse = (MediaApiResponse) this.f48305a;
            List listM0 = null;
            MediaEntity mediaEntity2 = (mediaApiResponse == null || (data2 = mediaApiResponse.getData()) == null) ? null : (MediaEntity) p042bi.n.S(data2);
            String id2 = (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null || (mediaEntity = (MediaEntity) p042bi.n.S(data)) == null) ? null : mediaEntity.getId();
            RadioViewModel radioViewModel = RadioViewModel.this;
            radioViewModel.pageId = id2;
            radioViewModel.pageRecoId = radioViewModel.getPageId();
            if (mediaApiResponse == null || !((errors2 = mediaApiResponse.getErrors()) == null || errors2.length == 0)) {
                if (mediaApiResponse != null && (errors = mediaApiResponse.getErrors()) != null) {
                    listM0 = p042bi.n.m0(errors);
                }
                return new com.apple.android.music.radio3.g.a(listM0);
            }
            radioViewModel.rootUrl = mediaEntity2 != null ? mediaEntity2.getHref() : null;
            MediaEntity mediaEntity3 = (mediaEntity2 == null || (relationships2 = mediaEntity2.getRelationships()) == null || (relationship2 = relationships2.get(Grouping.Relationship.TABS)) == null || (entities = relationship2.getEntities()) == null) ? null : (MediaEntity) p042bi.n.S(entities);
            MediaEntity[] entities2 = (mediaEntity3 == null || (relationships = mediaEntity3.getRelationships()) == null || (relationship = relationships.get("children")) == null) ? null : relationship.getEntities();
            if (entities2 == null || entities2.length == 0) {
                return new com.apple.android.music.radio3.g.a(null);
            }
            ArrayList arrayList = new ArrayList();
            for (MediaEntity mediaEntity4 : entities2) {
                if (radioViewModel.isEditorialIncluded(mediaEntity4)) {
                    arrayList.add(mediaEntity4);
                }
            }
            return new com.apple.android.music.radio3.g.c(p042bi.v.O0(arrayList), this.f48307c);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.radio3.RadioViewModel$reload$1", f = "RadioViewModel.kt", l = {BR.isCollaborative}, m = "invokeSuspend")
    public static final class i extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48308a;

        public i(Continuation<? super i> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RadioViewModel.this.new i(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((i) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f48308a;
            if (i10 == 0) {
                r.b(obj);
                Pj.h hVar = RadioViewModel.this.loadPage;
                Unit unit = Unit.f62964a;
                this.f48308a = 1;
                if (hVar.I(unit, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.radio3.RadioViewModel$special$$inlined$flatMapLatest$1", f = "RadioViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class j extends p150gi.i implements q<InterfaceC1833h<? super com.apple.android.music.radio3.g>, Boolean, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48310a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ InterfaceC1833h f48311b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f48312c;

        public j(Continuation continuation) {
            super(3, continuation);
        }

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super com.apple.android.music.radio3.g> interfaceC1833h, Boolean bool, Continuation<? super Unit> continuation) {
            j jVar = RadioViewModel.this.new j(continuation);
            jVar.f48311b = interfaceC1833h;
            jVar.f48312c = bool;
            return jVar.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f48310a;
            if (i10 == 0) {
                r.b(obj);
                InterfaceC1833h interfaceC1833h = this.f48311b;
                boolean zBooleanValue = ((Boolean) this.f48312c).booleanValue();
                RadioViewModel radioViewModel = RadioViewModel.this;
                b bVar = radioViewModel.dataSource;
                bVar.getClass();
                m0 m0Var = new m0(new com.apple.android.music.radio3.h(bVar, null));
                Xj.c cVar = Y.f13596a;
                Rj.k kVarC = Q0.C(Q0.z(m0Var, Xj.b.f26480b), radioViewModel.new h(zBooleanValue, null));
                this.f48310a = 1;
                if (Q0.q(interfaceC1833h, kVarC, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    public RadioViewModel() {
        Pj.c cVarA = Pj.k.a(-1, 6, null);
        this.loadPage = cVarA;
        this.fcStructureTypeAdapter = new FcStructureTypeAdapter();
        this.dataSource = new b();
        this.mediaApi = l.b(new N(4));
        o0 o0VarB = q0.b(0, 1, null, 5);
        this._personalGenreStationResult = o0VarB;
        this.personalGenreStationResult = Q0.e(o0VarB);
        Rj.k kVarC = Q0.C(new C1849y(Q0.D(cVarA), new e(null)), new f(2, null));
        a1.f60659a.getClass();
        this.radioUiStateFlow = Q0.E(Q0.H(new f0(kVarC, a1.a(), new g(3, null)), new j(null)), c0.a(this), u0.a.f16219b, com.apple.android.music.radio3.g.b.f48329a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC6589a getMediaApi() {
        return (InterfaceC6589a) this.mediaApi.getValue();
    }

    private final void getPersonalStationItem(String url) {
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b, null, new c(url, this, null), 2);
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
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b, null, new d(genreStationUrl, this, null), 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC6589a mediaApi_delegate$lambda$0() {
        return MediaApiRepositoryHolder.INSTANCE.getMediaApiWithHTTPCache();
    }

    public final String getPageId() {
        return this.pageId;
    }

    public final String getPageRecoId() {
        return this.pageRecoId;
    }

    public final n0<MediaEntity> getPersonalGenreStationResult() {
        return this.personalGenreStationResult;
    }

    public final x0<com.apple.android.music.radio3.g> getRadioUiStateFlow() {
        return this.radioUiStateFlow;
    }

    public final String getRootUrl() {
        return this.rootUrl;
    }

    public final void reload() {
        C1699g.c(c0.a(this), null, null, new i(null), 3);
    }

    public final boolean shouldUseDirectPlay(String stationUrl) {
        kotlin.jvm.internal.l.g(stationUrl, "stationUrl");
        List<String> pathSegments = Uri.parse(stationUrl).getPathSegments();
        if (!UtilsKt.c(stationUrl)) {
            kotlin.jvm.internal.l.d(pathSegments);
            if (!p042bi.v.H0(2, pathSegments).equals(o.t(Relationship.STATION_RELATIONSHIP_KEY, "me"))) {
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
