package p031b7;

import A.b;
import Ck.h0;
import Gj.A;
import Gj.n;
import Gj.w;
import J3.C1330c;
import M6.d;
import Q9.f;
import Rb.C1880i;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.playback.BrowserMediaProvider;
import com.apple.android.music.playback.PlaybackMediaIdHandler;
import com.apple.android.music.playback.queue.PlaybackQueueItemProvider;
import com.apple.android.music.player.MediaPlaybackService;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.coroutines.Continuation;
import p020ai.l;
import p020ai.t;
import p042bi.o;
import p042bi.v;
import p042bi.x;
import p150gi.c;
import p150gi.e;
import p455w9.InterfaceC6589a;
import p509z3.C7059w;

/* JADX INFO: renamed from: b7.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3064b implements BrowserMediaProvider, PlaybackMediaIdHandler {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final LinkedHashMap f35243g = new LinkedHashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final LinkedHashMap f35244h = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MediaPlaybackService f35245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t f35246b = l.b(new C3063a(this, 0));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t f35247c = l.b(new h0(this, 2));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t f35248d = l.b(new f(this, 1));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final t f35249e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final H f35250f;

    /* JADX INFO: renamed from: b7.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static final String a(ArrayList arrayList) {
            LinkedHashMap linkedHashMap = C3064b.f35243g;
            if (arrayList.size() < 2) {
                return null;
            }
            StringBuilder sb2 = new StringBuilder();
            int size = arrayList.size() - 1;
            for (int i10 = 1; i10 < size; i10++) {
                String str = (String) arrayList.get(i10);
                if (str != null) {
                    if ("radio".equals(str)) {
                        sb2.append("radio");
                    } else if ("home".equals(str)) {
                        sb2.append("home");
                    } else if ("library".equals(str)) {
                        sb2.append("library");
                    } else if ("playlists".equals(str)) {
                        sb2.append(" / playlists");
                    } else if (Relationship.ALBUMS_RELATIONSHIP_KEY.equals(str)) {
                        sb2.append(" / albums");
                    } else if (Relationship.ARTISTS_RELATIONSHIP_KEY.equals(str)) {
                        sb2.append(" / artists");
                    } else if ("songs".equals(str)) {
                        sb2.append(" / songs");
                    } else if ("downloaded_music".equals(str)) {
                        sb2.append(" / downloaded_music");
                    } else {
                        sb2.append(" / ");
                        sb2.append(str);
                    }
                }
            }
            return sb2.toString();
        }

        public static d b(String cloudId, String type) throws Exception {
            kotlin.jvm.internal.l.g(cloudId, "cloudId");
            kotlin.jvm.internal.l.g(type, "type");
            int iHashCode = type.hashCode();
            if (iHashCode != -1512033310) {
                if (iHashCode != -146831744) {
                    if (iHashCode == 191081669 && type.equals("non_catalog_library_playlists")) {
                        return d.b(MediaLibrary.e.EntityTypeContainer, cloudId);
                    }
                } else if (type.equals("non_catalog_library_albums")) {
                    return d.b(MediaLibrary.e.EntityTypeAlbum, cloudId);
                }
            } else if (type.equals("non_catalog_library_songs")) {
                return d.b(MediaLibrary.e.EntityTypeTrack, cloudId);
            }
            throw new Exception(type.concat("is not supported!"));
        }

        public static String c(String str) {
            if (A.F(str, "/", false)) {
                str = w.B(str, "/", "_");
            }
            return w.B(str, " ", "_");
        }
    }

    /* JADX INFO: renamed from: b7.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.androidauto.AndroidAutoMediaProvider", f = "AndroidAutoMediaProvider.kt", l = {78, 81, 84, 87, 90}, m = "provideChildrenForTabs")
    public static final class C0418b extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f35251a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f35253c;

        public C0418b(Continuation<? super C0418b> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f35251a = obj;
            this.f35253c |= Integer.MIN_VALUE;
            LinkedHashMap linkedHashMap = C3064b.f35243g;
            return C3064b.this.a(null, this);
        }
    }

    public C3064b(MediaPlaybackService mediaPlaybackService) {
        this.f35245a = mediaPlaybackService;
        t tVarB = l.b(new C1880i(2));
        this.f35249e = tVarB;
        this.f35250f = new H(mediaPlaybackService, (InterfaceC6589a) tVarB.getValue());
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:45:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:51:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:53:0x0102  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x009b, code lost:
    
        if (r14 == r1) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00bb, code lost:
    
        if (r14 == r1) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00d6, code lost:
    
        if (r14 == r1) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00f3, code lost:
    
        if (r14 == r1) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x010e, code lost:
    
        if (r14 == r1) goto L55;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.util.List<java.lang.String> r13, kotlin.coroutines.Continuation<? super java.util.List<p509z3.C7059w>> r14) {
        /*
            Method dump skipped, instruction units count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p031b7.C3064b.a(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.apple.android.music.playback.BrowserMediaProvider
    public final boolean canProvideMediaForParentId(String parentId) {
        kotlin.jvm.internal.l.g(parentId, "parentId");
        return w.E(parentId, "__AUTO_ROOT__", false);
    }

    @Override // com.apple.android.music.playback.PlaybackMediaIdHandler
    public final Object createProviderForMediaId(String str, Continuation<? super PlaybackQueueItemProvider> continuation) {
        LinkedHashMap linkedHashMap;
        String str2;
        String str3;
        String str4 = null;
        if (str.length() != 0) {
            String[] strArr = (String[]) A.a0(str, new String[]{"/"}, 6).toArray(new String[0]);
            ArrayList arrayList = new ArrayList(o.t(Arrays.copyOf(strArr, strArr.length)));
            if (!arrayList.isEmpty() && arrayList.size() >= 2) {
                boolean z10 = new n("-").h(2, (CharSequence) v.l0(v.W(arrayList))).toArray(new String[0]).length == 2;
                boolean zContains = arrayList.contains("offline_content");
                if ("library".equals(arrayList.get(1)) || ("home".equals(arrayList.get(1)) && "recently_played".equals(arrayList.get(2)) && z10)) {
                    return ((B) this.f35247c.getValue()).e((String) C1330c.b(1, arrayList), a.a(arrayList), zContains, continuation);
                }
                if ("radio".equals(arrayList.get(1))) {
                    return ((Y) this.f35246b.getValue()).c((String) C1330c.b(1, arrayList), a.a(arrayList), continuation);
                }
                if ("home".equals(arrayList.get(1)) || "recently_played".equals(arrayList.get(1))) {
                    C3071i c3071i = (C3071i) this.f35248d.getValue();
                    String str5 = (String) C1330c.b(1, arrayList);
                    String str6 = (arrayList.size() < 2 || (linkedHashMap = f35243g) == null || linkedHashMap.isEmpty() || (str2 = (String) C1330c.b(2, arrayList)) == null || (str3 = (String) linkedHashMap.get(str2)) == null) ? null : str3;
                    String strA = a.a(arrayList);
                    if (arrayList.size() >= 2) {
                        LinkedHashMap linkedHashMap2 = f35244h;
                        if (!linkedHashMap2.isEmpty()) {
                            str4 = (String) linkedHashMap2.get((String) C1330c.b(1, arrayList));
                        }
                    }
                    return c3071i.b(str5, str6, strA, str4, continuation);
                }
            }
        }
        return null;
    }

    @Override // com.apple.android.music.playback.BrowserMediaProvider
    public final Object provideMediaForParentId(String str, Continuation<? super List<C7059w>> continuation) {
        if (str.length() == 0) {
            return x.f36258a;
        }
        List<String> listA0 = A.a0(str, new String[]{"/"}, 6);
        if (listA0.size() != 1) {
            return a(listA0, continuation);
        }
        listA0.size();
        ArrayList arrayList = new ArrayList(3);
        Qb.a.f15781a.getClass();
        boolean zH = Qb.a.h();
        MediaPlaybackService mediaPlaybackService = this.f35245a;
        if (zH) {
            String string = mediaPlaybackService.getString(R.string.listen_now);
            this.f35250f.getClass();
            arrayList.add(H.e(null, listA0, "home", string, 1, 1, R.drawable.auto_listennow, null));
        }
        if (b.g() || Qb.a.k()) {
            String string2 = mediaPlaybackService.getString(R.string.radio);
            this.f35250f.getClass();
            arrayList.add(H.e(null, listA0, "radio", string2, 2, 1, R.drawable.nav_auto_radio, null));
        }
        if (com.apple.android.medialibrary.library.a.d0() != null) {
            String string3 = mediaPlaybackService.getString(R.string.setting_library);
            this.f35250f.getClass();
            arrayList.add(H.e(null, listA0, "library", string3, 1, 1, R.drawable.nav_auto_library, null));
        }
        return arrayList;
    }

    @Override // com.apple.android.music.playback.PlaybackMediaIdHandler
    public final boolean supportsMediaId(String mediaId) {
        kotlin.jvm.internal.l.g(mediaId, "mediaId");
        return w.E(mediaId, "__AUTO_ROOT__", false);
    }
}
