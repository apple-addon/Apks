package p098Ea;

import ai.C8535l;
import ai.C8541r;
import ai.C8543t;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import bi.C10056H;
import bi.C10075n;
import bi.C10083v;
import bi.C10086y;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.collection.mediaapi.viewmodel.UtilsKt;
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
import com.apple.android.music.navigation.deeplink.C13391I;
import com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider;
import com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider;
import com.apple.android.music.playback.queue.PlaybackQueueItemProvider;
import com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider;
import com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider;
import com.apple.android.music.storeapi.model.responses.search.VoiceSearchData;
import com.apple.android.music.storeapi.model.responses.search.VoiceSearchResponse;
import com.apple.android.music.utils.C15564i;
import com.google.android.gms.internal.measurement.C17167h0;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p064Ck.C0721v0;
import p118F9.C1364j;
import p129G.C1477b;
import p149Gj.C1708A;
import p149Gj.C1725p;
import p149Gj.C1732w;
import p195J3.C2535y;
import p292Nj.C4054H;
import p292Nj.C4059J0;
import p292Nj.C4060K;
import p292Nj.C4063L0;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4046D;
import p292Nj.InterfaceC4052G;
import p355Qj.InterfaceC4864g;
import p436Uj.C6877d;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p625ei.AbstractC18306a;
import p625ei.InterfaceC18310e;
import p679hi.InterfaceC18961a;
import p734kb.C19898l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p929w9.InterfaceC24474a;

/* JADX INFO: renamed from: Ea.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C1043b {

    /* JADX INFO: renamed from: a */
    public static final C1043b f3301a = new C1043b();

    /* JADX INFO: renamed from: b */
    public static final String f3302b = C1043b.class.getSimpleName();

    /* JADX INFO: renamed from: c */
    public static String f3303c;

    /* JADX INFO: renamed from: d */
    public static String f3304d;

    /* JADX INFO: renamed from: e */
    public static String f3305e;

    /* JADX INFO: renamed from: f */
    public static boolean f3306f;

    /* JADX INFO: renamed from: g */
    public static String f3307g;

    /* JADX INFO: renamed from: h */
    public static final C6877d f3308h;

    /* JADX INFO: renamed from: i */
    public static C4059J0 f3309i;

    /* JADX INFO: renamed from: j */
    public static String f3310j;

    /* JADX INFO: renamed from: k */
    public static final C8543t f3311k;

    /* JADX INFO: renamed from: Ea.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo1763a(PlaybackQueueItemProvider playbackQueueItemProvider);
    }

    /* JADX INFO: renamed from: Ea.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo1761a(CollectionItemView collectionItemView);

        /* JADX INFO: renamed from: b */
        void mo1762b(String str);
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
    /* JADX INFO: renamed from: Ea.b$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {
        ARTIST(Relationship.ARTISTS_RELATIONSHIP_KEY, "vnd.android.cursor.item/artist", Artist.class),
        ALBUM(Relationship.ALBUMS_RELATIONSHIP_KEY, "vnd.android.cursor.item/album", Album.class),
        PLAYLIST("playlists", "vnd.android.cursor.item/playlist", Playlist.class),
        SONG("songs", "vnd.android.cursor.item/audio", Song.class),
        STATION("stations", "vnd.android.cursor.item/radio", RadioStation.class);

        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        public static final a Companion = new a();
        private final Class<?> classType;
        private final String contentType;
        private final String searchName;

        /* JADX INFO: renamed from: Ea.b$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a {
            /* JADX INFO: renamed from: a */
            public static String m1780a(String str) {
                for (c cVar : c.m1777e()) {
                    if (C19981l.m26521c(cVar.m1778a(), str)) {
                        return cVar.m1779g();
                    }
                }
                return null;
            }
        }

        static {
            $ENTRIES = C17167h0.m21477e(new c[]{r0, r1, r2, r3, r4});
        }

        public c(String str, String str2, Class cls) {
            super(str, i);
            this.searchName = str;
            this.contentType = str2;
            this.classType = cls;
        }

        /* JADX INFO: renamed from: e */
        public static InterfaceC18961a<c> m1777e() {
            return $ENTRIES;
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) $VALUES.clone();
        }

        /* JADX INFO: renamed from: a */
        public final String m1778a() {
            return this.contentType;
        }

        /* JADX INFO: renamed from: g */
        public final String m1779g() {
            return this.searchName;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: Ea.b$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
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
            $ENTRIES = C17167h0.m21477e(dVarArr);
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

    /* JADX INFO: renamed from: Ea.b$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.search.google.VoiceSearchHelper$getInfoForUri$1", m24904f = "VoiceSearchHelper.kt", m24905l = {620, 639, 653, 663, 671}, m24906m = "invokeSuspend")
    public static final class e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public Object f3312a;

        /* JADX INFO: renamed from: b */
        public d f3313b;

        /* JADX INFO: renamed from: c */
        public int f3314c;

        /* JADX INFO: renamed from: d */
        public int f3315d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Uri f3316e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ a f3317f;

        /* JADX INFO: renamed from: Ea.b$e$a */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a extends C19980k implements InterfaceC21238q<String, Map<String, ? extends String>, Continuation<? super MediaApiResponse>, Object> {
            /* JADX WARN: Multi-variable type inference failed */
            @Override // p803oi.InterfaceC21238q
            public final Object invoke(String str, Map<String, ? extends String> map, Continuation<? super MediaApiResponse> continuation) {
                return ((InterfaceC24474a) this.receiver).mo30571G(str, map, continuation);
            }
        }

        /* JADX INFO: renamed from: Ea.b$e$b */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class b extends C19980k implements InterfaceC21237p<Map<String, ? extends String>, Continuation<? super MediaApiResponse>, Object> {
            /* JADX WARN: Multi-variable type inference failed */
            @Override // p803oi.InterfaceC21237p
            public final Object invoke(Map<String, ? extends String> map, Continuation<? super MediaApiResponse> continuation) {
                return ((InterfaceC24474a) this.receiver).mo30625n0(map, continuation);
            }
        }

        /* JADX INFO: renamed from: Ea.b$e$c */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class c extends C19980k implements InterfaceC21238q<String, Map<String, ? extends String>, Continuation<? super MediaApiResponse>, Object> {
            /* JADX WARN: Multi-variable type inference failed */
            @Override // p803oi.InterfaceC21238q
            public final Object invoke(String str, Map<String, ? extends String> map, Continuation<? super MediaApiResponse> continuation) {
                return ((InterfaceC24474a) this.receiver).mo30571G(str, map, continuation);
            }
        }

        /* JADX INFO: renamed from: Ea.b$e$d */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class d extends C19980k implements InterfaceC21238q<String, Map<String, ? extends String>, Continuation<? super MediaApiResponse>, Object> {
            @Override // p803oi.InterfaceC21238q
            public final Object invoke(String str, Map<String, ? extends String> map, Continuation<? super MediaApiResponse> continuation) {
                return ((InterfaceC24474a) this.receiver).mo30610g(str, continuation);
            }
        }

        /* JADX INFO: renamed from: Ea.b$e$e, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class C25960e {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f3318a;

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
                f3318a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Uri uri, a aVar, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f3316e = uri;
            this.f3317f = aVar;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f3316e, this.f3317f, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:109:0x0217  */
        /* JADX WARN: Code duplicated, block: B:76:0x0158  */
        /* JADX WARN: Code restructure failed: missing block: B:106:0x01fd, code lost:
        
            if (p098Ea.C1043b.m1767d(r0, r1, r17, "playlists", r4, r24) == r6) goto L127;
         */
        /* JADX WARN: Code restructure failed: missing block: B:117:0x026f, code lost:
        
            if (p098Ea.C1043b.m1768e(r0, r1, r17, r2, r24) == r6) goto L127;
         */
        /* JADX WARN: Code restructure failed: missing block: B:126:0x02b5, code lost:
        
            if (p098Ea.C1043b.m1767d(r0, r1, r17, "stations", r4, r24) == r6) goto L127;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0079, code lost:
        
            if (r0 == r6) goto L127;
         */
        /* JADX WARN: Code restructure failed: missing block: B:96:0x01b5, code lost:
        
            if (p098Ea.C1043b.m1767d(r0, r1, r17, r3, r4, r24) == r6) goto L127;
         */
        /* JADX WARN: Code restructure failed: missing block: B:98:0x01b9, code lost:
        
            r2 = r7;
            r3 = r11;
            r0 = r13;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            String str;
            d dVar;
            int i10;
            String lastPathSegment;
            boolean z10;
            d dVar2;
            Object objM1764a;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i11 = this.f3315d;
            a aVar = this.f3317f;
            if (i11 == 0) {
                C8541r.m11034b(obj);
                Uri uri = this.f3316e;
                String string = uri.toString();
                C19981l.m26524f(string, "toString(...)");
                String lastPathSegment2 = uri.getLastPathSegment();
                if (lastPathSegment2 != null && lastPathSegment2.length() > 0) {
                    C1043b.f3310j = lastPathSegment2;
                }
                str = C1043b.f3310j;
                Bundle bundle = new Bundle();
                C13391I.f46834a.getClass();
                C13391I.m16987c(uri, bundle);
                String string2 = bundle.getString("highlightItemId");
                if (string2 != null) {
                    if (str != null) {
                        C1043b c1043b = C1043b.f3301a;
                        this.f3312a = aVar;
                        this.f3315d = 1;
                        objM1764a = C1043b.m1764a(c1043b, string2, str, this);
                    }
                    return Unit.f64582a;
                }
                C1043b.f3301a.getClass();
                String strM16988d = C13391I.m16988d(uri);
                if (strM16988d == null) {
                    dVar = null;
                } else {
                    List listM2870a0 = C1708A.m2870a0(C1708A.m2865V(strM16988d, "/"), new String[]{"/"}, 6);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : listM2870a0) {
                        if (((String) obj2).length() > 0) {
                            arrayList.add(obj2);
                        }
                    }
                    String str2 = (String) C10083v.m14449e0(0, arrayList);
                    String str3 = (String) C10083v.m14449e0(1, arrayList);
                    if (strM16988d.equals("/radio") || strM16988d.equals("/applemusicradio")) {
                        dVar = d.STATION;
                    } else if (C19981l.m26521c(str2, "personal-station") || (C19981l.m26521c(str2, Relationship.STATION_RELATIONSHIP_KEY) && C19981l.m26521c(str3, "me"))) {
                        dVar = d.PERSONAL_STATION;
                    } else {
                        if (C19981l.m26521c(str2, Relationship.STATION_RELATIONSHIP_KEY)) {
                            dVar2 = d.STATION;
                        } else if (C19981l.m26521c(str2, "genre-stations")) {
                            dVar2 = d.GENRE_STATIONS;
                        } else if (C19981l.m26521c(str2, "library") && (C19981l.m26521c(str3, Relationship.PLAYLIST_RELATIONSHIP_KEY) || C19981l.m26521c(str3, "playlists"))) {
                            dVar = d.LIBRARY_PLAYLIST;
                        } else if (C19981l.m26521c(str2, Relationship.PLAYLIST_RELATIONSHIP_KEY) || C19981l.m26521c(str2, "personal-mix") || C19981l.m26521c(str2, "library-mix")) {
                            dVar = d.PLAYLIST;
                        } else if (C19981l.m26521c(str2, "artist") || (C19981l.m26521c(str2, "library") && C19981l.m26521c(str3, "artist"))) {
                            dVar = d.ARTIST;
                        } else {
                            dVar = null;
                        }
                        dVar = dVar2;
                    }
                }
                String str4 = C1043b.f3302b;
                Objects.toString(dVar);
                i10 = dVar == d.STATION ? 1 : 0;
                int i12 = dVar == null ? -1 : C25960e.f3318a[dVar.ordinal()];
                if (i12 == 1) {
                    HashMap map = new HashMap();
                    String str5 = "personal";
                    if (UtilsKt.m15594c(uri.toString()) && (lastPathSegment = uri.getLastPathSegment()) != null) {
                        str5 = lastPathSegment;
                    }
                    map.put("filter[identity]", str5);
                    C1043b c1043b2 = C1043b.f3301a;
                    a aVar2 = new a(3, C1043b.m1765b(c1043b2), InterfaceC24474a.class, "getEntityByCustomPath", "getEntityByCustomPath(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
                    this.f3312a = str;
                    this.f3313b = dVar;
                    this.f3314c = i10;
                    this.f3315d = 2;
                } else if (i12 != 2) {
                    if (i12 != 3) {
                        if (i12 != 4) {
                            z10 = true;
                        } else {
                            String lastPathSegment3 = uri.getLastPathSegment();
                            if (lastPathSegment3 != null) {
                                C1043b c1043b3 = C1043b.f3301a;
                                d dVar3 = new d(3, C1043b.m1765b(c1043b3), InterfaceC24474a.class, "getArtistDefaultPlayableContent", "getArtistDefaultPlayableContent(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
                                HashMap map2 = new HashMap();
                                this.f3312a = str;
                                this.f3313b = dVar;
                                this.f3314c = i10;
                                this.f3315d = 5;
                            }
                        }
                    } else if (UtilsKt.m15593b(string)) {
                        HashMap map3 = new HashMap();
                        String lastPathSegment4 = uri.getLastPathSegment();
                        if (lastPathSegment4 != null) {
                            map3.put("filter[personal-mix]", lastPathSegment4);
                            C1043b c1043b4 = C1043b.f3301a;
                            c cVar = new c(3, C1043b.m1765b(c1043b4), InterfaceC24474a.class, "getEntityByCustomPath", "getEntityByCustomPath(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
                            this.f3312a = str;
                            this.f3313b = dVar;
                            this.f3314c = i10;
                            this.f3315d = 4;
                        } else {
                            C4060K.m6151c(Log.w(str4, "getInfoForUri: personal-mix uri has no lastPathSegment, skipping request: " + uri));
                        }
                    } else {
                        z10 = true;
                    }
                    z10 = false;
                } else {
                    HashMap map4 = new HashMap();
                    for (String str6 : uri.getQueryParameterNames()) {
                        String strM2297c = C1364j.m2297c("filter[", str6, "]");
                        String queryParameter = uri.getQueryParameter(str6);
                        if (queryParameter != null) {
                            map4.put(strM2297c, queryParameter);
                        }
                    }
                    map4.put("with", "broadcastStations");
                    C1043b c1043b5 = C1043b.f3301a;
                    b bVar = new b(2, C1043b.m1765b(c1043b5), InterfaceC24474a.class, "getSearchByQueryResults", "getSearchByQueryResults(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
                    this.f3312a = str;
                    this.f3313b = dVar;
                    this.f3314c = i10;
                    this.f3315d = 3;
                }
                i10 = i;
                dVar = dVar;
                str = str;
                z10 = false;
                return enumC18475a;
            }
            if (i11 == 1) {
                aVar = (a) this.f3312a;
                C8541r.m11034b(obj);
                objM1764a = obj;
                aVar.mo1763a((PlaybackQueueItemProvider) objM1764a);
                return Unit.f64582a;
            }
            if (i11 != 2 && i11 != 3 && i11 != 4 && i11 != 5) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i13 = this.f3314c;
            d dVar4 = this.f3313b;
            String str7 = (String) this.f3312a;
            C8541r.m11034b(obj);
            i10 = i13;
            dVar = dVar4;
            str = str7;
            z10 = false;
            if (z10 && str != null) {
                C1043b c1043b6 = C1043b.f3301a;
                boolean z11 = dVar == d.LIBRARY_PLAYLIST;
                boolean z12 = i10 != 0;
                c1043b6.getClass();
                aVar.mo1763a(C1043b.m1771h(str, z11, z12));
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: Ea.b$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends AbstractC18306a implements InterfaceC4046D {
        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            C1043b c1043b = C1043b.f3301a;
        }
    }

    static {
        C4063L0 c4063l0M2943c = C1725p.m2943c();
        C7858c c7858c = C4087Y.f13770a;
        f3308h = C4054H.m6142a(InterfaceC18310e.a.C26213a.m24332c(c4063l0M2943c, ExecutorC7857b.f26834b).plus(new f(InterfaceC4046D.a.f13735a)));
        f3311k = C8535l.m11031b(new C0721v0(1));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX INFO: renamed from: a */
    public static final Object m1764a(C1043b c1043b, String str, String str2, AbstractC18775c abstractC18775c) {
        C1044c c1044c;
        C19964F c19964f;
        c1043b.getClass();
        if (abstractC18775c instanceof C1044c) {
            c1044c = (C1044c) abstractC18775c;
            int i10 = c1044c.f3322d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1044c.f3322d = i10 - Integer.MIN_VALUE;
            } else {
                c1044c = new C1044c(c1043b, abstractC18775c);
            }
        } else {
            c1044c = new C1044c(c1043b, abstractC18775c);
        }
        Object obj = c1044c.f3320b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c1044c.f3322d;
        if (i11 == 0) {
            C19964F c19964fM4050a = C2535y.m4050a(obj);
            MediaApiQueryCmd mediaApiQueryCmdBuild = new MediaApiQueryCmd.Builder().forEntity(new com.apple.android.music.mediaapi.models.Album(str2)).withSources(C1477b.m2539m(new Integer(1))).build();
            MediaApiRepository companion = MediaApiRepositoryHolder.INSTANCE.getInstance();
            MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
            if (mediaLibraryM15114d0 == null || !((C10503a) mediaLibraryM15114d0).mo15094r()) {
                MediaLibrary mediaLibraryM15114d1 = C10503a.m15114d0();
                Objects.toString(mediaLibraryM15114d1 != null ? ((C10503a) mediaLibraryM15114d1).f38372h : null);
                return c19964fM4050a.f64587a;
            }
            InterfaceC4864g<MediaApiResponse> interfaceC4864gQueryEntityWithFlow = companion.queryEntityWithFlow(mediaApiQueryCmdBuild);
            C1045d c1045d = new C1045d(str, c19964fM4050a, str2);
            c1044c.f3319a = c19964fM4050a;
            c1044c.f3322d = 1;
            if (interfaceC4864gQueryEntityWithFlow.collect(c1045d, c1044c) == enumC18475a) {
                return enumC18475a;
            }
            c19964f = c19964fM4050a;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c19964f = c1044c.f3319a;
            C8541r.m11034b(obj);
        }
        return c19964f.f64587a;
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC24474a m1765b(C1043b c1043b) {
        c1043b.getClass();
        return (InterfaceC24474a) f3311k.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX INFO: renamed from: c */
    public static final Object m1766c(C1043b c1043b, b bVar, C1055n.a aVar, String str, HashMap map, AbstractC18775c abstractC18775c) {
        C1046e c1046e;
        c1043b.getClass();
        if (abstractC18775c instanceof C1046e) {
            c1046e = (C1046e) abstractC18775c;
            int i10 = c1046e.f3329d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1046e.f3329d = i10 - Integer.MIN_VALUE;
            } else {
                c1046e = new C1046e(c1043b, abstractC18775c);
            }
        } else {
            c1046e = new C1046e(c1043b, abstractC18775c);
        }
        Object objInvoke = c1046e.f3327b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c1046e.f3329d;
        if (i11 == 0) {
            C8541r.m11034b(objInvoke);
            c1046e.f3326a = bVar;
            c1046e.f3329d = 1;
            objInvoke = aVar.invoke(str, map, c1046e);
            if (objInvoke == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bVar = c1046e.f3326a;
            C8541r.m11034b(objInvoke);
        }
        MediaApiResponse mediaApiResponse = (MediaApiResponse) objInvoke;
        MediaEntity[] data = mediaApiResponse != null ? mediaApiResponse.getData() : null;
        MediaEntity mediaEntity = data != null ? (MediaEntity) C10075n.m14359S(data) : null;
        String str2 = f3302b;
        if (mediaEntity != null) {
            mediaEntity.getId();
            mediaEntity.getType();
            int length = data.length;
            mediaEntity.getUrl();
            CollectionItemView collectionItemView$default = MediaEntity.toCollectionItemView$default(mediaEntity, null, 1, null);
            RadioStation radioStation = collectionItemView$default instanceof RadioStation ? (RadioStation) collectionItemView$default : null;
            if (radioStation == null) {
                C4060K.m6151c(Log.w(str2, "makeOldRequest() unable to cast result to station (not RadioStation); id: " + mediaEntity.getId()));
            } else if (bVar != null) {
                bVar.mo1761a(radioStation);
            }
        } else {
            C4060K.m6151c(Log.w(str2, "No data result for makeOldRequest()"));
        }
        return Unit.f64582a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public static final Object m1767d(C1043b c1043b, a aVar, C19980k c19980k, String str, HashMap map, AbstractC18775c abstractC18775c) {
        C1047f c1047f;
        c1043b.getClass();
        if (abstractC18775c instanceof C1047f) {
            c1047f = (C1047f) abstractC18775c;
            int i10 = c1047f.f3334e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1047f.f3334e = i10 - Integer.MIN_VALUE;
            } else {
                c1047f = new C1047f(c1043b, abstractC18775c);
            }
        } else {
            c1047f = new C1047f(c1043b, abstractC18775c);
        }
        Object objInvoke = c1047f.f3332c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c1047f.f3334e;
        if (i11 == 0) {
            C8541r.m11034b(objInvoke);
            c1047f.f3330a = c1043b;
            c1047f.f3331b = aVar;
            c1047f.f3334e = 1;
            objInvoke = ((InterfaceC21238q) c19980k).invoke(str, map, c1047f);
            if (objInvoke == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = c1047f.f3331b;
            c1043b = c1047f.f3330a;
            C8541r.m11034b(objInvoke);
        }
        MediaApiResponse mediaApiResponse = (MediaApiResponse) objInvoke;
        MediaEntity[] data = mediaApiResponse != null ? mediaApiResponse.getData() : null;
        MediaEntity mediaEntity = data != null ? (MediaEntity) C10075n.m14359S(data) : null;
        if (mediaEntity != null) {
            String id2 = mediaEntity.getId();
            mediaEntity.getType();
            int length = data.length;
            mediaEntity.getUrl();
            Boolean isFromLibrary = mediaEntity.getIsFromLibrary();
            boolean zBooleanValue = isFromLibrary != null ? isFromLibrary.booleanValue() : false;
            boolean zM26521c = C19981l.m26521c(mediaEntity.getType(), "stations");
            c1043b.getClass();
            aVar.mo1763a(m1771h(id2, zBooleanValue, zM26521c));
        } else {
            C4060K.m6151c(Log.w(f3302b, "No data result for makeRequest()"));
        }
        return Unit.f64582a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX INFO: renamed from: e */
    public static final Object m1768e(C1043b c1043b, a aVar, e.b bVar, HashMap map, AbstractC18775c abstractC18775c) {
        C1048g c1048g;
        c1043b.getClass();
        if (abstractC18775c instanceof C1048g) {
            c1048g = (C1048g) abstractC18775c;
            int i10 = c1048g.f3339e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1048g.f3339e = i10 - Integer.MIN_VALUE;
            } else {
                c1048g = new C1048g(c1043b, abstractC18775c);
            }
        } else {
            c1048g = new C1048g(c1043b, abstractC18775c);
        }
        Object objInvoke = c1048g.f3337c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c1048g.f3339e;
        if (i11 == 0) {
            C8541r.m11034b(objInvoke);
            c1048g.f3335a = c1043b;
            c1048g.f3336b = aVar;
            c1048g.f3339e = 1;
            objInvoke = bVar.invoke(map, c1048g);
            if (objInvoke == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = c1048g.f3336b;
            c1043b = c1048g.f3335a;
            C8541r.m11034b(objInvoke);
        }
        MediaApiResponse mediaApiResponse = (MediaApiResponse) objInvoke;
        MediaEntity[] data = mediaApiResponse != null ? mediaApiResponse.getData() : null;
        MediaEntity mediaEntity = data != null ? (MediaEntity) C10075n.m14359S(data) : null;
        if (mediaEntity != null) {
            String id2 = mediaEntity.getId();
            mediaEntity.getType();
            int length = data.length;
            Boolean isFromLibrary = mediaEntity.getIsFromLibrary();
            boolean zBooleanValue = isFromLibrary != null ? isFromLibrary.booleanValue() : false;
            boolean zM26521c = C19981l.m26521c(mediaEntity.getType(), "stations");
            c1043b.getClass();
            aVar.mo1763a(m1771h(id2, zBooleanValue, zM26521c));
        } else {
            C4060K.m6151c(Log.w(f3302b, "No data result for makeSearchRequest()"));
        }
        return Unit.f64582a;
    }

    /* JADX INFO: renamed from: f */
    public static final void m1769f(C1043b c1043b, VoiceSearchResponse voiceSearchResponse, b bVar, boolean z10) {
        c1043b.getClass();
        List<VoiceSearchData> dataList = voiceSearchResponse.getDataList();
        List<VoiceSearchData> list = dataList;
        if (list == null || list.isEmpty()) {
            m1774k(f3303c, bVar);
            return;
        }
        if (z10) {
            ArrayList arrayList = new ArrayList();
            Iterator<VoiceSearchData> it = dataList.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getId());
            }
            C19898l.m26354b(arrayList).m32295j(new C1049h(), new C1050i(bVar));
            return;
        }
        VoiceSearchData voiceSearchData = dataList.get(0);
        C4059J0 c4059j0 = f3309i;
        if (c4059j0 != null) {
            c4059j0.mo6132a(null);
        }
        f3309i = C4101g.m6221c(f3308h, null, null, new C1055n(voiceSearchData, bVar, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001e  */
    /* JADX INFO: renamed from: g */
    public static String m1770g(String str, String str2, Bundle bundle) {
        if (str == null || str.length() == 0) {
            str = "music";
        }
        if (bundle != null) {
            if (str2 != null) {
                if (bundle.containsKey("android.intent.extra.artist")) {
                    f3305e = bundle.getString("android.intent.extra.artist");
                }
                if (str2.equals("PLAYLIST")) {
                    if (bundle.getString("android.intent.extra.title") != null) {
                        str = bundle.getString("android.intent.extra.title");
                        if (str == null) {
                            str = "";
                        }
                    } else {
                        str = C1732w.m2970B(str, " playlist", "");
                    }
                }
            } else if (bundle.getString("android.intent.extra.title") != null && (str = bundle.getString("android.intent.extra.title")) == null) {
                str = "";
            }
        }
        m1773j(bundle);
        return str;
    }

    /* JADX INFO: renamed from: h */
    public static PlaybackQueueItemProvider m1771h(String str, boolean z10, boolean z11) {
        if (z11) {
            RadioStation radioStation = new RadioStation();
            radioStation.setId(str);
            BaseRadioPlaybackQueueItemProvider baseRadioPlaybackQueueItemProviderBuild = new RadioPlaybackQueueItemProvider.Builder().sourceItem(radioStation).build();
            C19981l.m26522d(baseRadioPlaybackQueueItemProviderBuild);
            return baseRadioPlaybackQueueItemProviderBuild;
        }
        if (!z10) {
            PlaybackQueueItemProvider playbackQueueItemProviderBuild = new StorePlaybackQueueItemProvider.Builder(str).build();
            C19981l.m26522d(playbackQueueItemProviderBuild);
            return playbackQueueItemProviderBuild;
        }
        Playlist playlist = new Playlist();
        playlist.setCloudLibraryUniversalId(str);
        PlaybackQueueItemProvider playbackQueueItemProviderBuild2 = new LibraryItemPlaybackQueueItemProvider.Builder(playlist).build();
        C19981l.m26522d(playbackQueueItemProviderBuild2);
        return playbackQueueItemProviderBuild2;
    }

    /* JADX INFO: renamed from: i */
    public static final void m1772i(Uri uri, a aVar) {
        C19981l.m26525g(uri, "uri");
        C4059J0 c4059j0 = f3309i;
        if (c4059j0 != null) {
            c4059j0.mo6132a(null);
        }
        f3309i = C4101g.m6221c(f3308h, null, null, new e(uri, aVar, null), 3);
    }

    /* JADX INFO: renamed from: j */
    public static String m1773j(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        m1775l(bundle);
        String string = bundle.getString("android.intent.extra.focus");
        if (string == null) {
            return null;
        }
        String string2 = bundle.getString("android.intent.extra.user_query");
        return (string2 == null || !C1708A.m2849F(string2, Relationship.PLAYLIST_RELATIONSHIP_KEY, false)) ? string : "vnd.android.cursor.item/playlist";
    }

    /* JADX INFO: renamed from: k */
    public static void m1774k(String str, b bVar) {
        if (bVar != null) {
            bVar.mo1762b(str);
        }
    }

    /* JADX INFO: renamed from: l */
    public static void m1775l(Bundle bundle) {
        if (!"vnd.android.cursor.item/*".equals(bundle.getString("android.intent.extra.focus")) || bundle.getString("android.intent.extra.artist") == null) {
            return;
        }
        bundle.putString("android.intent.extra.focus", "vnd.android.cursor.item/album");
        bundle.putString("android.intent.extra.album", bundle.getString("android.intent.extra.title"));
    }

    /* JADX WARN: Code duplicated, block: B:71:0x0110  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: m */
    public final Object m1776m(String str, String str2, boolean z10, AbstractC18775c abstractC18775c) {
        C1051j c1051j;
        boolean z11;
        boolean z12;
        String str3;
        String str4;
        boolean z13;
        MediaEntity[] data;
        Object objMo30596Y;
        MediaEntity[] data2;
        MediaEntity[] data3;
        if (abstractC18775c instanceof C1051j) {
            c1051j = (C1051j) abstractC18775c;
            int i10 = c1051j.f3345e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1051j.f3345e = i10 - Integer.MIN_VALUE;
            } else {
                c1051j = new C1051j(this, abstractC18775c);
            }
        } else {
            c1051j = new C1051j(this, abstractC18775c);
        }
        Object objMo30646z = c1051j.f3343c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c1051j.f3345e;
        if (i11 == 0) {
            C8541r.m11034b(objMo30646z);
            InterfaceC24474a mediaApiWithHTTPCache = MediaApiRepositoryHolder.INSTANCE.getMediaApiWithHTTPCache();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (str2 != null) {
                if (str2.equals("ARTIST")) {
                    linkedHashMap.put("include[artists]", Relationship.DEFAULT_PLAYABLE_CONTENT_RELATIONSHIP_KEY);
                    z12 = false;
                } else {
                    z12 = true;
                }
                if ((str2.equals("songs") || str2.equals(Relationship.ALBUMS_RELATIONSHIP_KEY)) && (str3 = f3305e) != null) {
                    linkedHashMap.put("filter[artists]", str3);
                }
                if (str2.equals("PLAYLIST") && (str4 = f3304d) != null && C1708A.m2849F(str4, "mix", false)) {
                    C19981l.m26522d(str);
                    String strM2970B = C1732w.m2970B(!C1708A.m2849F(str, "mix", false) ? str.concat("mix") : str, " ", "");
                    C15564i.f52666a.getClass();
                    linkedHashMap.put("filter[modules]", C1732w.m2970B(strM2970B, "mix", C15564i.m19419a()));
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
            LinkedHashMap linkedHashMapM14321B = C10056H.m14321B(linkedHashMap);
            linkedHashMapM14321B.put("with", "broadcastStations");
            c1051j.f3341a = this;
            c1051j.f3342b = z10;
            c1051j.f3345e = 1;
            objMo30646z = mediaApiWithHTTPCache.mo30646z(linkedHashMapM14321B, c1051j);
            if (objMo30646z != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i11 != 1) {
            if (i11 == 2) {
                C8541r.m11034b(objMo30646z);
                return objMo30646z;
            }
            if (i11 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objMo30646z);
            return objMo30646z;
        }
        z10 = c1051j.f3342b;
        this = c1051j.f3341a;
        C8541r.m11034b(objMo30646z);
        MediaApiResponse mediaApiResponse = (MediaApiResponse) objMo30646z;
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
            C10086y c10086y = C10086y.f36820a;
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
                        arrayList.add(Unit.f64582a);
                    }
                }
                InterfaceC24474a mediaApiWithHTTPCache2 = MediaApiRepositoryHolder.INSTANCE.getMediaApiWithHTTPCache();
                c1051j.f3341a = null;
                c1051j.f3345e = 3;
                Object objMo30596Y2 = mediaApiWithHTTPCache2.mo30596Y(linkedHashMap2, c10086y, c1051j);
                if (objMo30596Y2 != enumC18475a) {
                    return objMo30596Y2;
                }
            } else {
                MediaEntity mediaEntity2 = (mediaApiResponse == null || (data2 = mediaApiResponse.getData()) == null) ? null : (MediaEntity) C10075n.m14363W(0, data2);
                if (mediaEntity2 != null) {
                    c1051j.f3341a = null;
                    c1051j.f3345e = 2;
                    this.getClass();
                    String type2 = mediaEntity2.getType();
                    String id3 = mediaEntity2.getId();
                    if (id3 == null || id3.length() == 0 || !C19981l.m26521c(type2, c.ARTIST.m1779g())) {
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
                        objMo30596Y = MediaApiRepositoryHolder.INSTANCE.getMediaApiWithHTTPCache().mo30596Y(linkedHashMap3, c10086y, c1051j);
                    } else {
                        objMo30596Y = MediaApiRepositoryHolder.INSTANCE.getMediaApiWithHTTPCache().mo30610g(id3, c1051j);
                    }
                    if (objMo30596Y != enumC18475a) {
                        return objMo30596Y;
                    }
                }
            }
            return enumC18475a;
        }
        return null;
    }
}
