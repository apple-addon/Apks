package p565b7;

import ai.C8535l;
import ai.C8541r;
import ai.C8543t;
import bi.C10076o;
import bi.C10083v;
import bi.C10085x;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.playback.BrowserMediaProvider;
import com.apple.android.music.playback.PlaybackMediaIdHandler;
import com.apple.android.music.playback.queue.PlaybackQueueItemProvider;
import com.apple.android.music.player.MediaPlaybackService;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p064Ck.C0693h0;
import p149Gj.C1708A;
import p149Gj.C1723n;
import p149Gj.C1732w;
import p195J3.C2491c;
import p259M6.C3651d;
import p345Q9.C4762f;
import p347Qb.C4777a;
import p368Rb.C5063i;
import p929w9.InterfaceC24474a;
import p987z3.C25744w;

/* JADX INFO: renamed from: b7.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C9821b implements BrowserMediaProvider, PlaybackMediaIdHandler {

    /* JADX INFO: renamed from: g */
    public static final LinkedHashMap f35790g = new LinkedHashMap();

    /* JADX INFO: renamed from: h */
    public static final LinkedHashMap f35791h = new LinkedHashMap();

    /* JADX INFO: renamed from: a */
    public final MediaPlaybackService f35792a;

    /* JADX INFO: renamed from: b */
    public final C8543t f35793b = C8535l.m11031b(new C9820a(this, 0));

    /* JADX INFO: renamed from: c */
    public final C8543t f35794c = C8535l.m11031b(new C0693h0(this, 2));

    /* JADX INFO: renamed from: d */
    public final C8543t f35795d = C8535l.m11031b(new C4762f(this, 1));

    /* JADX INFO: renamed from: e */
    public final C8543t f35796e;

    /* JADX INFO: renamed from: f */
    public final C9803H f35797f;

    /* JADX INFO: renamed from: b7.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static final String m14156a(ArrayList arrayList) {
            LinkedHashMap linkedHashMap = C9821b.f35790g;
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

        /* JADX INFO: renamed from: b */
        public static C3651d m14157b(String cloudId, String type) throws Exception {
            C19981l.m26525g(cloudId, "cloudId");
            C19981l.m26525g(type, "type");
            int iHashCode = type.hashCode();
            if (iHashCode != -1512033310) {
                if (iHashCode != -146831744) {
                    if (iHashCode == 191081669 && type.equals("non_catalog_library_playlists")) {
                        return C3651d.m5647b(MediaLibrary.EnumC10500e.EntityTypeContainer, cloudId);
                    }
                } else if (type.equals("non_catalog_library_albums")) {
                    return C3651d.m5647b(MediaLibrary.EnumC10500e.EntityTypeAlbum, cloudId);
                }
            } else if (type.equals("non_catalog_library_songs")) {
                return C3651d.m5647b(MediaLibrary.EnumC10500e.EntityTypeTrack, cloudId);
            }
            throw new Exception(type.concat("is not supported!"));
        }

        /* JADX INFO: renamed from: c */
        public static String m14158c(String str) {
            if (C1708A.m2849F(str, "/", false)) {
                str = C1732w.m2970B(str, "/", "_");
            }
            return C1732w.m2970B(str, " ", "_");
        }
    }

    /* JADX INFO: renamed from: b7.b$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.androidauto.AndroidAutoMediaProvider", m24904f = "AndroidAutoMediaProvider.kt", m24905l = {78, 81, 84, 87, 90}, m24906m = "provideChildrenForTabs")
    public static final class b extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f35798a;

        /* JADX INFO: renamed from: c */
        public int f35800c;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f35798a = obj;
            this.f35800c |= Integer.MIN_VALUE;
            LinkedHashMap linkedHashMap = C9821b.f35790g;
            return C9821b.this.m14155a(null, this);
        }
    }

    public C9821b(MediaPlaybackService mediaPlaybackService) {
        this.f35792a = mediaPlaybackService;
        C8543t c8543tM11031b = C8535l.m11031b(new C5063i(2));
        this.f35796e = c8543tM11031b;
        this.f35797f = new C9803H(mediaPlaybackService, (InterfaceC24474a) c8543tM11031b.getValue());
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
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m14155a(List<String> list, Continuation<? super List<C25744w>> continuation) {
        b bVar;
        List list2;
        boolean zM26521c;
        C8543t c8543t;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i10 = bVar.f35800c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f35800c = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object objM14122k = bVar.f35798a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = bVar.f35800c;
        if (i11 == 0) {
            C8541r.m11034b(objM14122k);
            boolean zIsEmpty = list.isEmpty();
            list2 = C10085x.f36819a;
            if (zIsEmpty) {
                return list2;
            }
            String str = list.get(1);
            String[] strArr = (String[]) new C1723n("-").m2941h(2, (CharSequence) C10083v.m14456l0(list)).toArray(new String[0]);
            int length = strArr.length;
            C8543t c8543t2 = this.f35794c;
            if (length != 2) {
                zM26521c = C19981l.m26521c(str, "recently_played");
                c8543t = this.f35795d;
                if (zM26521c) {
                    C9828i c9828i = (C9828i) c8543t.getValue();
                    bVar.f35800c = 2;
                    objM14122k = c9828i.m14161c(bVar, null, list);
                } else if (C19981l.m26521c(str, "home")) {
                    C9828i c9828i2 = (C9828i) c8543t.getValue();
                    bVar.f35800c = 3;
                    objM14122k = c9828i2.m14164f(2, bVar, list);
                } else if (C19981l.m26521c(str, "radio")) {
                    C9819Y c9819y = (C9819Y) this.f35793b.getValue();
                    bVar.f35800c = 4;
                    objM14122k = c9819y.m14153n(2, bVar, list);
                } else if (C19981l.m26521c(str, "library")) {
                    C9797B c9797b = (C9797B) c8543t2.getValue();
                    bVar.f35800c = 5;
                    objM14122k = c9797b.m14122k(2, bVar, list);
                }
                return enumC18475a;
            }
            C9803H c9803h = this.f35797f;
            String str2 = strArr[0];
            c9803h.getClass();
            if (C9803H.m14135k(str2)) {
                C9797B c9797b2 = (C9797B) c8543t2.getValue();
                bVar.f35800c = 1;
                objM14122k = c9797b2.m14128q(list, bVar);
            } else {
                zM26521c = C19981l.m26521c(str, "recently_played");
                c8543t = this.f35795d;
                if (zM26521c) {
                    C9828i c9828i3 = (C9828i) c8543t.getValue();
                    bVar.f35800c = 2;
                    objM14122k = c9828i3.m14161c(bVar, null, list);
                } else if (C19981l.m26521c(str, "home")) {
                    C9828i c9828i4 = (C9828i) c8543t.getValue();
                    bVar.f35800c = 3;
                    objM14122k = c9828i4.m14164f(2, bVar, list);
                } else if (C19981l.m26521c(str, "radio")) {
                    C9819Y c9819y2 = (C9819Y) this.f35793b.getValue();
                    bVar.f35800c = 4;
                    objM14122k = c9819y2.m14153n(2, bVar, list);
                } else if (C19981l.m26521c(str, "library")) {
                    C9797B c9797b3 = (C9797B) c8543t2.getValue();
                    bVar.f35800c = 5;
                    objM14122k = c9797b3.m14122k(2, bVar, list);
                }
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            C8541r.m11034b(objM14122k);
            list2 = (List) objM14122k;
        } else if (i11 == 2) {
            C8541r.m11034b(objM14122k);
            list2 = (List) objM14122k;
        } else if (i11 == 3) {
            C8541r.m11034b(objM14122k);
            list2 = (List) objM14122k;
        } else if (i11 == 4) {
            C8541r.m11034b(objM14122k);
            list2 = (List) objM14122k;
        } else {
            if (i11 != 5) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM14122k);
            list2 = (List) objM14122k;
        }
        list2.size();
        return list2;
    }

    @Override // com.apple.android.music.playback.BrowserMediaProvider
    public final boolean canProvideMediaForParentId(String parentId) {
        C19981l.m26525g(parentId, "parentId");
        return C1732w.m2973E(parentId, "__AUTO_ROOT__", false);
    }

    @Override // com.apple.android.music.playback.PlaybackMediaIdHandler
    public final Object createProviderForMediaId(String str, Continuation<? super PlaybackQueueItemProvider> continuation) {
        LinkedHashMap linkedHashMap;
        String str2;
        String str3;
        String str4 = null;
        if (str.length() != 0) {
            String[] strArr = (String[]) C1708A.m2870a0(str, new String[]{"/"}, 6).toArray(new String[0]);
            ArrayList arrayList = new ArrayList(C10076o.m14390t(Arrays.copyOf(strArr, strArr.length)));
            if (!arrayList.isEmpty() && arrayList.size() >= 2) {
                boolean z10 = new C1723n("-").m2941h(2, (CharSequence) C10083v.m14456l0(C10083v.m14441W(arrayList))).toArray(new String[0]).length == 2;
                boolean zContains = arrayList.contains("offline_content");
                if ("library".equals(arrayList.get(1)) || ("home".equals(arrayList.get(1)) && "recently_played".equals(arrayList.get(2)) && z10)) {
                    return ((C9797B) this.f35794c.getValue()).m14116e((String) C2491c.m3973b(1, arrayList), a.m14156a(arrayList), zContains, continuation);
                }
                if ("radio".equals(arrayList.get(1))) {
                    return ((C9819Y) this.f35793b.getValue()).m14142c((String) C2491c.m3973b(1, arrayList), a.m14156a(arrayList), continuation);
                }
                if ("home".equals(arrayList.get(1)) || "recently_played".equals(arrayList.get(1))) {
                    C9828i c9828i = (C9828i) this.f35795d.getValue();
                    String str5 = (String) C2491c.m3973b(1, arrayList);
                    String str6 = (arrayList.size() < 2 || (linkedHashMap = f35790g) == null || linkedHashMap.isEmpty() || (str2 = (String) C2491c.m3973b(2, arrayList)) == null || (str3 = (String) linkedHashMap.get(str2)) == null) ? null : str3;
                    String strM14156a = a.m14156a(arrayList);
                    if (arrayList.size() >= 2) {
                        LinkedHashMap linkedHashMap2 = f35791h;
                        if (!linkedHashMap2.isEmpty()) {
                            str4 = (String) linkedHashMap2.get((String) C2491c.m3973b(1, arrayList));
                        }
                    }
                    return c9828i.m14160b(str5, str6, strM14156a, str4, continuation);
                }
            }
        }
        return null;
    }

    @Override // com.apple.android.music.playback.BrowserMediaProvider
    public final Object provideMediaForParentId(String str, Continuation<? super List<C25744w>> continuation) {
        if (str.length() == 0) {
            return C10085x.f36819a;
        }
        List<String> listM2870a0 = C1708A.m2870a0(str, new String[]{"/"}, 6);
        if (listM2870a0.size() != 1) {
            return m14155a(listM2870a0, continuation);
        }
        listM2870a0.size();
        ArrayList arrayList = new ArrayList(3);
        C4777a.f15977a.getClass();
        boolean zM7054h = C4777a.m7054h();
        MediaPlaybackService mediaPlaybackService = this.f35792a;
        if (zM7054h) {
            String string = mediaPlaybackService.getString(R.string.listen_now);
            this.f35797f.getClass();
            arrayList.add(C9803H.m14131e(null, listM2870a0, "home", string, 1, 1, R.drawable.auto_listennow, null));
        }
        if (C0001b.m7g() || C4777a.m7057k()) {
            String string2 = mediaPlaybackService.getString(R.string.radio);
            this.f35797f.getClass();
            arrayList.add(C9803H.m14131e(null, listM2870a0, "radio", string2, 2, 1, R.drawable.nav_auto_radio, null));
        }
        if (C10503a.m15114d0() != null) {
            String string3 = mediaPlaybackService.getString(R.string.setting_library);
            this.f35797f.getClass();
            arrayList.add(C9803H.m14131e(null, listM2870a0, "library", string3, 1, 1, R.drawable.nav_auto_library, null));
        }
        return arrayList;
    }

    @Override // com.apple.android.music.playback.PlaybackMediaIdHandler
    public final boolean supportsMediaId(String mediaId) {
        C19981l.m26525g(mediaId, "mediaId");
        return C1732w.m2973E(mediaId, "__AUTO_ROOT__", false);
    }
}
