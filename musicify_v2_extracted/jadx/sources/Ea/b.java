package Ea;

import Ck.v0;
import Gj.A;
import Gj.w;
import J3.C1367y;
import Nj.C1699g;
import Nj.D;
import Nj.G;
import Nj.H;
import Nj.J0;
import Nj.K;
import Nj.L0;
import Nj.Y;
import Qj.InterfaceC1832g;
import Uj.C2505d;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiRepository;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd;
import com.apple.android.music.model.Album;
import com.apple.android.music.model.Artist;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.Playlist;
import com.apple.android.music.model.RadioStation;
import com.apple.android.music.model.Song;
import com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider;
import com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider;
import com.apple.android.music.playback.queue.PlaybackQueueItemProvider;
import com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider;
import com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider;
import com.apple.android.music.storeapi.model.responses.search.VoiceSearchData;
import com.apple.android.music.storeapi.model.responses.search.VoiceSearchResponse;
import com.apple.android.music.utils.C4153i;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5267k;
import kotlin.jvm.internal.F;
import p020ai.r;
import p020ai.t;
import p042bi.y;
import p308oi.p;
import p308oi.q;
import p455w9.InterfaceC6589a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f3295a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f3296b = b.class.getSimpleName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f3297c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String f3298d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f3299e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f3300f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static String f3301g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C2505d f3302h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static J0 f3303i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static String f3304j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final t f3305k;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void a(PlaybackQueueItemProvider playbackQueueItemProvider);
    }

    /* JADX INFO: renamed from: Ea.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC0038b {
        void a(CollectionItemView collectionItemView);

        void b(String str);
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 Ea.b$c[], still in use, count: 1, list:
      (r0v1 Ea.b$c[]) from 0x0056: INVOKE (r0v1 Ea.b$c[]) STATIC call: com.google.android.gms.internal.measurement.h0.e(java.lang.Enum[]):hi.b A[MD:(java.lang.Enum[]):hi.b (m), WRAPPED] (LINE:87)
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {
        ARTIST(Relationship.ARTISTS_RELATIONSHIP_KEY, "vnd.android.cursor.item/artist", Artist.class),
        ALBUM(Relationship.ALBUMS_RELATIONSHIP_KEY, "vnd.android.cursor.item/album", Album.class),
        PLAYLIST("playlists", "vnd.android.cursor.item/playlist", Playlist.class),
        SONG("songs", "vnd.android.cursor.item/audio", Song.class),
        STATION("stations", "vnd.android.cursor.item/radio", RadioStation.class);

        private static final /* synthetic */ p169hi.a $ENTRIES;
        public static final a Companion = new a();
        private final Class<?> classType;
        private final String contentType;
        private final String searchName;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a {
            public static String a(String str) {
                for (c cVar : c.e()) {
                    if (kotlin.jvm.internal.l.c(cVar.a(), str)) {
                        return cVar.g();
                    }
                }
                return null;
            }
        }

        static {
            $ENTRIES = C4609h0.e(new c[]{r0, r1, r2, r3, r4});
        }

        public c(String str, String str2, Class cls) {
            super(str, i);
            this.searchName = str;
            this.contentType = str2;
            this.classType = cls;
        }

        public static p169hi.a<c> e() {
            return $ENTRIES;
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) $VALUES.clone();
        }

        public final String a() {
            return this.contentType;
        }

        public final String g() {
            return this.searchName;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ d[] $VALUES;
        public static final d ARTIST;
        public static final d GENRE_STATIONS;
        public static final d LIBRARY_PLAYLIST;
        public static final d PERSONAL_STATION;
        public static final d PLAYLIST;
        public static final d STATION;

        static {
            d dVar = new d("STATION", 0);
            STATION = dVar;
            d dVar2 = new d("PERSONAL_STATION", 1);
            PERSONAL_STATION = dVar2;
            d dVar3 = new d("GENRE_STATIONS", 2);
            GENRE_STATIONS = dVar3;
            d dVar4 = new d("PLAYLIST", 3);
            PLAYLIST = dVar4;
            d dVar5 = new d("LIBRARY_PLAYLIST", 4);
            LIBRARY_PLAYLIST = dVar5;
            d dVar6 = new d("ARTIST", 5);
            ARTIST = dVar6;
            d[] dVarArr = {dVar, dVar2, dVar3, dVar4, dVar5, dVar6};
            $VALUES = dVarArr;
            $ENTRIES = C4609h0.e(dVarArr);
        }

        public d() {
            throw null;
        }

        public static d valueOf(String str) {
            return (d) Enum.valueOf(d.class, str);
        }

        public static d[] values() {
            return (d[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.search.google.VoiceSearchHelper$getInfoForUri$1", f = "VoiceSearchHelper.kt", l = {620, 639, 653, 663, 671}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f3306a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public d f3307b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f3308c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f3309d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Uri f3310e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ a f3311f;

        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a extends C5267k implements q<String, Map<String, ? extends String>, Continuation<? super MediaApiResponse>, Object> {
            /* JADX WARN: Multi-variable type inference failed */
            @Override // p308oi.q
            public final Object invoke(String str, Map<String, ? extends String> map, Continuation<? super MediaApiResponse> continuation) {
                return ((InterfaceC6589a) this.receiver).G(str, map, continuation);
            }
        }

        /* JADX INFO: renamed from: Ea.b$e$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class C0039b extends C5267k implements p<Map<String, ? extends String>, Continuation<? super MediaApiResponse>, Object> {
            /* JADX WARN: Multi-variable type inference failed */
            @Override // p308oi.p
            public final Object invoke(Map<String, ? extends String> map, Continuation<? super MediaApiResponse> continuation) {
                return ((InterfaceC6589a) this.receiver).n0(map, continuation);
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class c extends C5267k implements q<String, Map<String, ? extends String>, Continuation<? super MediaApiResponse>, Object> {
            /* JADX WARN: Multi-variable type inference failed */
            @Override // p308oi.q
            public final Object invoke(String str, Map<String, ? extends String> map, Continuation<? super MediaApiResponse> continuation) {
                return ((InterfaceC6589a) this.receiver).G(str, map, continuation);
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class d extends C5267k implements q<String, Map<String, ? extends String>, Continuation<? super MediaApiResponse>, Object> {
            @Override // p308oi.q
            public final Object invoke(String str, Map<String, ? extends String> map, Continuation<? super MediaApiResponse> continuation) {
                return ((InterfaceC6589a) this.receiver).g(str, continuation);
            }
        }

        /* JADX INFO: renamed from: Ea.b$e$e, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class C0040e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f3312a;

            static {
                int[] iArr = new int[d.values().length];
                try {
                    iArr[d.PERSONAL_STATION.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[d.GENRE_STATIONS.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[d.PLAYLIST.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[d.ARTIST.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f3312a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Uri uri, a aVar, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f3310e = uri;
            this.f3311f = aVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f3310e, this.f3311f, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((e) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:109:0x0217  */
        /* JADX WARN: Code duplicated, block: B:76:0x0158  */
        /* JADX WARN: Code restructure failed: missing block: B:106:0x01fd, code lost:
        
            if (Ea.b.d(r0, r1, r17, "playlists", r4, r24) == r6) goto L127;
         */
        /* JADX WARN: Code restructure failed: missing block: B:117:0x026f, code lost:
        
            if (Ea.b.e(r0, r1, r17, r2, r24) == r6) goto L127;
         */
        /* JADX WARN: Code restructure failed: missing block: B:126:0x02b5, code lost:
        
            if (Ea.b.d(r0, r1, r17, "stations", r4, r24) == r6) goto L127;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0079, code lost:
        
            if (r0 == r6) goto L127;
         */
        /* JADX WARN: Code restructure failed: missing block: B:96:0x01b5, code lost:
        
            if (Ea.b.d(r0, r1, r17, r3, r4, r24) == r6) goto L127;
         */
        /* JADX WARN: Code restructure failed: missing block: B:98:0x01b9, code lost:
        
            r2 = r7;
            r3 = r11;
            r0 = r13;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r25) {
            /*
                Method dump skipped, instruction units count: 727
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: Ea.b.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends p108ei.a implements D {
        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            b bVar = b.f3295a;
        }
    }

    static {
        L0 l0C = Gj.p.c();
        Xj.c cVar = Y.f13596a;
        f3302h = H.a(ei.e.a.C0675a.c(l0C, Xj.b.f26480b).plus(new f(D.a.f13561a)));
        f3305k = p020ai.l.b(new v0(1));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object a(b bVar, String str, String str2, p150gi.c cVar) {
        Ea.c cVar2;
        F f10;
        bVar.getClass();
        if (cVar instanceof Ea.c) {
            cVar2 = (Ea.c) cVar;
            int i10 = cVar2.f3316d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar2.f3316d = i10 - Integer.MIN_VALUE;
            } else {
                cVar2 = new Ea.c(bVar, cVar);
            }
        } else {
            cVar2 = new Ea.c(bVar, cVar);
        }
        Object obj = cVar2.f3314b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = cVar2.f3316d;
        if (i11 == 0) {
            F fA = C1367y.a(obj);
            MediaApiQueryCmd mediaApiQueryCmdBuild = new MediaApiQueryCmd.Builder().forEntity(new com.apple.android.music.mediaapi.models.Album(str2)).withSources(G.b.m(new Integer(1))).build();
            MediaApiRepository companion = MediaApiRepositoryHolder.INSTANCE.getInstance();
            MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
            if (mediaLibraryD0 == null || !((com.apple.android.medialibrary.library.a) mediaLibraryD0).r()) {
                MediaLibrary mediaLibraryD1 = com.apple.android.medialibrary.library.a.d0();
                Objects.toString(mediaLibraryD1 != null ? ((com.apple.android.medialibrary.library.a) mediaLibraryD1).f37779h : null);
                return fA.f62969a;
            }
            InterfaceC1832g<MediaApiResponse> interfaceC1832gQueryEntityWithFlow = companion.queryEntityWithFlow(mediaApiQueryCmdBuild);
            Ea.d dVar = new Ea.d(str, fA, str2);
            cVar2.f3313a = fA;
            cVar2.f3316d = 1;
            if (interfaceC1832gQueryEntityWithFlow.collect(dVar, cVar2) == aVar) {
                return aVar;
            }
            f10 = fA;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f10 = cVar2.f3313a;
            r.b(obj);
        }
        return f10.f62969a;
    }

    public static final InterfaceC6589a b(b bVar) {
        bVar.getClass();
        return (InterfaceC6589a) f3305k.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object c(b bVar, InterfaceC0038b interfaceC0038b, n.a aVar, String str, HashMap map, p150gi.c cVar) {
        Ea.e eVar;
        bVar.getClass();
        if (cVar instanceof Ea.e) {
            eVar = (Ea.e) cVar;
            int i10 = eVar.f3323d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar.f3323d = i10 - Integer.MIN_VALUE;
            } else {
                eVar = new Ea.e(bVar, cVar);
            }
        } else {
            eVar = new Ea.e(bVar, cVar);
        }
        Object objInvoke = eVar.f3321b;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = eVar.f3323d;
        if (i11 == 0) {
            r.b(objInvoke);
            eVar.f3320a = interfaceC0038b;
            eVar.f3323d = 1;
            objInvoke = aVar.invoke(str, map, eVar);
            if (objInvoke == aVar2) {
                return aVar2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC0038b = eVar.f3320a;
            r.b(objInvoke);
        }
        MediaApiResponse mediaApiResponse = (MediaApiResponse) objInvoke;
        MediaEntity[] data = mediaApiResponse != null ? mediaApiResponse.getData() : null;
        MediaEntity mediaEntity = data != null ? (MediaEntity) p042bi.n.S(data) : null;
        String str2 = f3296b;
        if (mediaEntity != null) {
            mediaEntity.getId();
            mediaEntity.getType();
            int length = data.length;
            mediaEntity.getUrl();
            CollectionItemView collectionItemView$default = MediaEntity.toCollectionItemView$default(mediaEntity, null, 1, null);
            RadioStation radioStation = collectionItemView$default instanceof RadioStation ? (RadioStation) collectionItemView$default : null;
            if (radioStation == null) {
                K.c(Log.w(str2, "makeOldRequest() unable to cast result to station (not RadioStation); id: " + mediaEntity.getId()));
            } else if (interfaceC0038b != null) {
                interfaceC0038b.a(radioStation);
            }
        } else {
            K.c(Log.w(str2, "No data result for makeOldRequest()"));
        }
        return Unit.f62964a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object d(b bVar, a aVar, C5267k c5267k, String str, HashMap map, p150gi.c cVar) {
        Ea.f fVar;
        bVar.getClass();
        if (cVar instanceof Ea.f) {
            fVar = (Ea.f) cVar;
            int i10 = fVar.f3328e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                fVar.f3328e = i10 - Integer.MIN_VALUE;
            } else {
                fVar = new Ea.f(bVar, cVar);
            }
        } else {
            fVar = new Ea.f(bVar, cVar);
        }
        Object objInvoke = fVar.f3326c;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = fVar.f3328e;
        if (i11 == 0) {
            r.b(objInvoke);
            fVar.f3324a = bVar;
            fVar.f3325b = aVar;
            fVar.f3328e = 1;
            objInvoke = ((q) c5267k).invoke(str, map, fVar);
            if (objInvoke == aVar2) {
                return aVar2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = fVar.f3325b;
            bVar = fVar.f3324a;
            r.b(objInvoke);
        }
        MediaApiResponse mediaApiResponse = (MediaApiResponse) objInvoke;
        MediaEntity[] data = mediaApiResponse != null ? mediaApiResponse.getData() : null;
        MediaEntity mediaEntity = data != null ? (MediaEntity) p042bi.n.S(data) : null;
        if (mediaEntity != null) {
            String id2 = mediaEntity.getId();
            mediaEntity.getType();
            int length = data.length;
            mediaEntity.getUrl();
            Boolean isFromLibrary = mediaEntity.getIsFromLibrary();
            boolean zBooleanValue = isFromLibrary != null ? isFromLibrary.booleanValue() : false;
            boolean zC = kotlin.jvm.internal.l.c(mediaEntity.getType(), "stations");
            bVar.getClass();
            aVar.a(h(id2, zBooleanValue, zC));
        } else {
            K.c(Log.w(f3296b, "No data result for makeRequest()"));
        }
        return Unit.f62964a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object e(b bVar, a aVar, e.C0039b c0039b, HashMap map, p150gi.c cVar) {
        g gVar;
        bVar.getClass();
        if (cVar instanceof g) {
            gVar = (g) cVar;
            int i10 = gVar.f3333e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f3333e = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new g(bVar, cVar);
            }
        } else {
            gVar = new g(bVar, cVar);
        }
        Object objInvoke = gVar.f3331c;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = gVar.f3333e;
        if (i11 == 0) {
            r.b(objInvoke);
            gVar.f3329a = bVar;
            gVar.f3330b = aVar;
            gVar.f3333e = 1;
            objInvoke = c0039b.invoke(map, gVar);
            if (objInvoke == aVar2) {
                return aVar2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = gVar.f3330b;
            bVar = gVar.f3329a;
            r.b(objInvoke);
        }
        MediaApiResponse mediaApiResponse = (MediaApiResponse) objInvoke;
        MediaEntity[] data = mediaApiResponse != null ? mediaApiResponse.getData() : null;
        MediaEntity mediaEntity = data != null ? (MediaEntity) p042bi.n.S(data) : null;
        if (mediaEntity != null) {
            String id2 = mediaEntity.getId();
            mediaEntity.getType();
            int length = data.length;
            Boolean isFromLibrary = mediaEntity.getIsFromLibrary();
            boolean zBooleanValue = isFromLibrary != null ? isFromLibrary.booleanValue() : false;
            boolean zC = kotlin.jvm.internal.l.c(mediaEntity.getType(), "stations");
            bVar.getClass();
            aVar.a(h(id2, zBooleanValue, zC));
        } else {
            K.c(Log.w(f3296b, "No data result for makeSearchRequest()"));
        }
        return Unit.f62964a;
    }

    public static final void f(b bVar, VoiceSearchResponse voiceSearchResponse, InterfaceC0038b interfaceC0038b, boolean z10) {
        bVar.getClass();
        List<VoiceSearchData> dataList = voiceSearchResponse.getDataList();
        List<VoiceSearchData> list = dataList;
        if (list == null || list.isEmpty()) {
            k(f3297c, interfaceC0038b);
            return;
        }
        if (z10) {
            ArrayList arrayList = new ArrayList();
            Iterator<VoiceSearchData> it = dataList.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getId());
            }
            p224kb.l.b(arrayList).j(new h(), new i(interfaceC0038b));
            return;
        }
        VoiceSearchData voiceSearchData = dataList.get(0);
        J0 j10 = f3303i;
        if (j10 != null) {
            j10.a(null);
        }
        f3303i = C1699g.c(f3302h, null, null, new n(voiceSearchData, interfaceC0038b, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001e  */
    public static String g(String str, String str2, Bundle bundle) {
        if (str == null || str.length() == 0) {
            str = "music";
        }
        if (bundle != null) {
            if (str2 != null) {
                if (bundle.containsKey("android.intent.extra.artist")) {
                    f3299e = bundle.getString("android.intent.extra.artist");
                }
                if (str2.equals("PLAYLIST")) {
                    if (bundle.getString("android.intent.extra.title") != null) {
                        str = bundle.getString("android.intent.extra.title");
                        if (str == null) {
                            str = "";
                        }
                    } else {
                        str = w.B(str, " playlist", "");
                    }
                }
            } else if (bundle.getString("android.intent.extra.title") != null && (str = bundle.getString("android.intent.extra.title")) == null) {
                str = "";
            }
        }
        j(bundle);
        return str;
    }

    public static PlaybackQueueItemProvider h(String str, boolean z10, boolean z11) {
        if (z11) {
            RadioStation radioStation = new RadioStation();
            radioStation.setId(str);
            BaseRadioPlaybackQueueItemProvider baseRadioPlaybackQueueItemProviderBuild = new RadioPlaybackQueueItemProvider.Builder().sourceItem(radioStation).build();
            kotlin.jvm.internal.l.d(baseRadioPlaybackQueueItemProviderBuild);
            return baseRadioPlaybackQueueItemProviderBuild;
        }
        if (!z10) {
            PlaybackQueueItemProvider playbackQueueItemProviderBuild = new StorePlaybackQueueItemProvider.Builder(str).build();
            kotlin.jvm.internal.l.d(playbackQueueItemProviderBuild);
            return playbackQueueItemProviderBuild;
        }
        Playlist playlist = new Playlist();
        playlist.setCloudLibraryUniversalId(str);
        PlaybackQueueItemProvider playbackQueueItemProviderBuild2 = new LibraryItemPlaybackQueueItemProvider.Builder(playlist).build();
        kotlin.jvm.internal.l.d(playbackQueueItemProviderBuild2);
        return playbackQueueItemProviderBuild2;
    }

    public static final void i(Uri uri, a aVar) {
        kotlin.jvm.internal.l.g(uri, "uri");
        J0 j10 = f3303i;
        if (j10 != null) {
            j10.a(null);
        }
        f3303i = C1699g.c(f3302h, null, null, new e(uri, aVar, null), 3);
    }

    public static String j(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        l(bundle);
        String string = bundle.getString("android.intent.extra.focus");
        if (string == null) {
            return null;
        }
        String string2 = bundle.getString("android.intent.extra.user_query");
        return (string2 == null || !A.F(string2, Relationship.PLAYLIST_RELATIONSHIP_KEY, false)) ? string : "vnd.android.cursor.item/playlist";
    }

    public static void k(String str, InterfaceC0038b interfaceC0038b) {
        if (interfaceC0038b != null) {
            interfaceC0038b.b(str);
        }
    }

    public static void l(Bundle bundle) {
        if (!"vnd.android.cursor.item/*".equals(bundle.getString("android.intent.extra.focus")) || bundle.getString("android.intent.extra.artist") == null) {
            return;
        }
        bundle.putString("android.intent.extra.focus", "vnd.android.cursor.item/album");
        bundle.putString("android.intent.extra.album", bundle.getString("android.intent.extra.title"));
    }

    /* JADX WARN: Code duplicated, block: B:71:0x0110  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object m(String str, String str2, boolean z10, p150gi.c cVar) {
        j jVar;
        boolean z11;
        boolean z12;
        String str3;
        String str4;
        boolean z13;
        MediaEntity[] data;
        Object objY;
        MediaEntity[] data2;
        MediaEntity[] data3;
        if (cVar instanceof j) {
            jVar = (j) cVar;
            int i10 = jVar.f3339e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                jVar.f3339e = i10 - Integer.MIN_VALUE;
            } else {
                jVar = new j(this, cVar);
            }
        } else {
            jVar = new j(this, cVar);
        }
        Object objZ = jVar.f3337c;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = jVar.f3339e;
        if (i11 == 0) {
            r.b(objZ);
            InterfaceC6589a mediaApiWithHTTPCache = MediaApiRepositoryHolder.INSTANCE.getMediaApiWithHTTPCache();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (str2 != null) {
                if (str2.equals("ARTIST")) {
                    linkedHashMap.put("include[artists]", Relationship.DEFAULT_PLAYABLE_CONTENT_RELATIONSHIP_KEY);
                    z12 = false;
                } else {
                    z12 = true;
                }
                if ((str2.equals("songs") || str2.equals(Relationship.ALBUMS_RELATIONSHIP_KEY)) && (str3 = f3299e) != null) {
                    linkedHashMap.put("filter[artists]", str3);
                }
                if (str2.equals("PLAYLIST") && (str4 = f3298d) != null && A.F(str4, "mix", false)) {
                    kotlin.jvm.internal.l.d(str);
                    String strB = w.B(!A.F(str, "mix", false) ? str.concat("mix") : str, " ", "");
                    C4153i.f51285a.getClass();
                    linkedHashMap.put("filter[modules]", w.B(strB, "mix", C4153i.a()));
                    z12 = false;
                    z11 = false;
                } else {
                    z11 = true;
                }
                if (z12) {
                    linkedHashMap.put("entity", str2);
                }
            } else {
                z11 = true;
            }
            if (z11 && str != null) {
                linkedHashMap.put("term", str);
            }
            LinkedHashMap linkedHashMapB = p042bi.H.B(linkedHashMap);
            linkedHashMapB.put("with", "broadcastStations");
            jVar.f3335a = this;
            jVar.f3336b = z10;
            jVar.f3339e = 1;
            objZ = mediaApiWithHTTPCache.z(linkedHashMapB, jVar);
            if (objZ != aVar) {
            }
            return aVar;
        }
        if (i11 != 1) {
            if (i11 == 2) {
                r.b(objZ);
                return objZ;
            }
            if (i11 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objZ);
            return objZ;
        }
        z10 = jVar.f3336b;
        this = jVar.f3335a;
        r.b(objZ);
        MediaApiResponse mediaApiResponse = (MediaApiResponse) objZ;
        if (mediaApiResponse != null && (data3 = mediaApiResponse.getData()) != null) {
            new Integer(data3.length);
        }
        MediaEntity[] data4 = mediaApiResponse != null ? mediaApiResponse.getData() : null;
        if (data4 == null) {
            z13 = true;
        } else if (data4.length == 0) {
            z13 = true;
        } else {
            z13 = false;
        }
        if (!z13) {
            y yVar = y.f36259a;
            if (z10) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                if (mediaApiResponse != null && (data = mediaApiResponse.getData()) != null) {
                    ArrayList arrayList = new ArrayList(data.length);
                    for (MediaEntity mediaEntity : data) {
                        String type = mediaEntity.getType();
                        if (type == null) {
                            type = "";
                        }
                        String id2 = mediaEntity.getId();
                        if (id2 == null) {
                            id2 = "";
                        }
                        if (type.length() > 0) {
                            if (id2.length() > 0) {
                                if (!linkedHashMap2.containsKey(type)) {
                                    linkedHashMap2.put(type, new ArrayList());
                                }
                                List list = (List) linkedHashMap2.get(type);
                                if (list != null) {
                                    list.add(id2);
                                }
                            }
                        }
                        arrayList.add(Unit.f62964a);
                    }
                }
                InterfaceC6589a mediaApiWithHTTPCache2 = MediaApiRepositoryHolder.INSTANCE.getMediaApiWithHTTPCache();
                jVar.f3335a = null;
                jVar.f3339e = 3;
                Object objY2 = mediaApiWithHTTPCache2.Y(linkedHashMap2, yVar, jVar);
                if (objY2 != aVar) {
                    return objY2;
                }
            } else {
                MediaEntity mediaEntity2 = (mediaApiResponse == null || (data2 = mediaApiResponse.getData()) == null) ? null : (MediaEntity) p042bi.n.W(0, data2);
                if (mediaEntity2 != null) {
                    jVar.f3335a = null;
                    jVar.f3339e = 2;
                    this.getClass();
                    String type2 = mediaEntity2.getType();
                    String id3 = mediaEntity2.getId();
                    if (id3 == null || id3.length() == 0 || !kotlin.jvm.internal.l.c(type2, c.ARTIST.g())) {
                        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                        if (type2 != null && type2.length() != 0 && id3 != null && id3.length() != 0) {
                            if (!linkedHashMap3.containsKey(type2)) {
                                linkedHashMap3.put(type2, new ArrayList());
                            }
                            List list2 = (List) linkedHashMap3.get(type2);
                            if (list2 != null) {
                                list2.add(id3);
                            }
                        }
                        objY = MediaApiRepositoryHolder.INSTANCE.getMediaApiWithHTTPCache().Y(linkedHashMap3, yVar, jVar);
                    } else {
                        objY = MediaApiRepositoryHolder.INSTANCE.getMediaApiWithHTTPCache().g(id3, jVar);
                    }
                    if (objY != aVar) {
                        return objY;
                    }
                }
            }
            return aVar;
        }
        return null;
    }
}
