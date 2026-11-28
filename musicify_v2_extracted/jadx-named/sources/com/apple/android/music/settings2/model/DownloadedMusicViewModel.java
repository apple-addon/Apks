package com.apple.android.music.settings2.model;

import ai.C8541r;
import android.app.Application;
import android.content.Context;
import android.text.format.Formatter;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.C9180n;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.SavedStateHandle;
import bi.AbstractC10052D;
import bi.C10056H;
import bi.C10060L;
import bi.C10075n;
import bi.C10077p;
import bi.C10080s;
import bi.C10083v;
import bi.C10085x;
import bi.C10086y;
import bi.C10087z;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.EnumC11551N;
import com.apple.android.music.events.SnackBarEvent;
import com.apple.android.music.library.model.LibraryQueryHelper;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.model.ArtworkVariantType;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.extensions.DelegatingCollectionItemView;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.queue.LookupType;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.utils.C15515P0;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p064Ck.C0685d0;
import p1000zh.AbstractC25927m;
import p118F9.C1364j;
import p118F9.C1365k;
import p118F9.C1369o;
import p170I.C2084W;
import p195J3.C2448C;
import p195J3.C2501h;
import p279N5.C3847B;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p293O.C4227l;
import p334Pj.EnumC4675a;
import p355Qj.C4841O;
import p355Qj.C4901y0;
import p355Qj.C4903z0;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p355Qj.InterfaceC4871j0;
import p355Qj.InterfaceC4899x0;
import p376Rj.C5497l;
import p388Sa.C5776M;
import p388Sa.C5813r;
import p388Sa.C5814s;
import p388Sa.C5815t;
import p388Sa.C5816u;
import p388Sa.C5817v;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p625ei.C18311f;
import p712ja.C19374E0;
import p753lh.C20390b;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p870s8.C23128j;
import p902ui.C23534e;
import p902ui.C23535f;
import p902ui.C23539j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 j2\u00020\u0001:\u0005klmnoB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\nJC\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u0016\u001a\u00020\u00152\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180\u00172\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\b0\u001a¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010\"\u001a\u00020\b2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001cH\u0002¢\u0006\u0004\b\"\u0010#J\u0010\u0010%\u001a\u00020$H\u0082@¢\u0006\u0004\b%\u0010&J6\u0010-\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020,0+0\u001c2\u0012\u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0(0'H\u0082@¢\u0006\u0004\b-\u0010.J\u0012\u0010/\u001a\u0004\u0018\u00010 H\u0082@¢\u0006\u0004\b/\u0010&J\u0017\u00100\u001a\u00020\u00182\u0006\u0010\u0010\u001a\u00020,H\u0002¢\u0006\u0004\b0\u00101J\u001f\u00103\u001a\u00020\u000f2\u0006\u00102\u001a\u00020\u00182\u0006\u0010\u0010\u001a\u00020,H\u0002¢\u0006\u0004\b3\u00104J\u0019\u00105\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0010\u001a\u00020,H\u0002¢\u0006\u0004\b5\u00101J\u0019\u00106\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0010\u001a\u00020,H\u0002¢\u0006\u0004\b6\u00101J\u0017\u00109\u001a\u00020\u000b2\u0006\u00108\u001a\u000207H\u0002¢\u0006\u0004\b9\u0010:J\u0017\u0010;\u001a\u0002072\u0006\u0010\u0010\u001a\u00020,H\u0002¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\bH\u0002¢\u0006\u0004\b=\u0010\nJ\u0017\u0010?\u001a\u00020>2\u0006\u0010\u0010\u001a\u00020,H\u0002¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\bH\u0002¢\u0006\u0004\bA\u0010\nJ\u000f\u0010B\u001a\u00020\bH\u0002¢\u0006\u0004\bB\u0010\nJ\u0017\u0010D\u001a\u00020\b2\u0006\u0010C\u001a\u000207H\u0002¢\u0006\u0004\bD\u0010ER\u0017\u0010G\u001a\u00020F8\u0006¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR\u0014\u0010L\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010N\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0019\u0010P\u001a\u0004\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010SR\u001a\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00150T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u001d\u0010X\u001a\b\u0012\u0004\u0012\u00020\u00150W8\u0006¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[R&\u0010\\\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180\u00170T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010VR)\u0010\u0019\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180\u00170W8\u0006¢\u0006\f\n\u0004\b\u0019\u0010Y\u001a\u0004\b]\u0010[R\u0018\u0010_\u001a\u0004\u0018\u00010^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\"\u0010a\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020,0\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0014\u0010d\u001a\u00020c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u0016\u0010f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010gR\u0014\u0010h\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bh\u0010i¨\u0006p"}, m26487d2 = {"Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "Landroidx/lifecycle/SavedStateHandle;", "savedStateHandle", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V", "", "refresh", "()V", "", "isEditMode", "setEditMode", "(Z)V", "Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$b;", LookupType.ITEM, "isSelected", "setSelection", "(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$b;Z)V", "deleteSelected", "Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;", "currentState", "", "", "artworkUrls", "Lkotlin/Function1;", "onContainerClick", "", "Lcom/apple/android/music/settings2/model/b;", "getPreferenceItems", "(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;Ljava/util/Map;Loi/l;)Ljava/util/List;", "Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$e;", "sections", "onSectionsLoaded", "(Ljava/util/List;)V", "Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$d;", "querySections", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function0;", "Lzh/m;", "Lcom/apple/android/medialibrary/results/l;", "query", "Lkotlin/Pair;", "Lcom/apple/android/music/model/CollectionItemView;", "rowsOf", "(Loi/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "allDownloadsSection", "keyOf", "(Lcom/apple/android/music/model/CollectionItemView;)Ljava/lang/String;", "key", "toRow", "(Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$b;", "subtitleOf", "sizeTextOf", "", "contentType", "isContainerType", "(I)Z", "downloadCountOf", "(Lcom/apple/android/music/model/CollectionItemView;)I", "resolveArtwork", "Lcom/apple/android/music/model/ArtworkVariantType;", "artworkVariantOf", "(Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/model/ArtworkVariantType;", "selectAll", "clearSelection", "removedCount", "postRemovedSnackBar", "(I)V", "Lja/E0;", "settingsManager", "Lja/E0;", "getSettingsManager", "()Lja/E0;", "", "pageContentId", "J", "pageContentType", "I", "pageTitle", "Ljava/lang/String;", "getPageTitle", "()Ljava/lang/String;", "LQj/j0;", "_state", "LQj/j0;", "LQj/x0;", "state", "LQj/x0;", "getState", "()LQj/x0;", "_artworkUrls", "getArtworkUrls", "LNj/r0;", "artworkJob", "LNj/r0;", "itemsByKey", "Ljava/util/Map;", "Lcom/apple/android/music/library/model/LibraryQueryHelper;", "libraryQueryHelper", "Lcom/apple/android/music/library/model/LibraryQueryHelper;", "isLoading", "Z", "isMainPage", "()Z", "Companion", CarrierLinkQueryParameters.ADAM_ID, "b", "e", "c", "d", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class DownloadedMusicViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private static final String ALL_DOWNLOADS_KEY = "all_downloads";
    private static final String DELETE_REASON = "deleteLocalFilesForSelectedItems";
    private static final String TAG = "DownloadedMusicViewModel";
    private final InterfaceC4871j0<Map<String, String>> _artworkUrls;
    private final InterfaceC4871j0<C15035c> _state;
    private InterfaceC4124r0 artworkJob;
    private final InterfaceC4899x0<Map<String, String>> artworkUrls;
    private boolean isLoading;
    private Map<String, ? extends CollectionItemView> itemsByKey;
    private final LibraryQueryHelper libraryQueryHelper;
    private final long pageContentId;
    private final int pageContentType;
    private final String pageTitle;
    private final C19374E0 settingsManager;
    private final InterfaceC4899x0<C15035c> state;

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.DownloadedMusicViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15034b {

        /* JADX INFO: renamed from: a */
        public final String f51086a;

        /* JADX INFO: renamed from: b */
        public final String f51087b;

        /* JADX INFO: renamed from: c */
        public final String f51088c;

        /* JADX INFO: renamed from: d */
        public final String f51089d;

        /* JADX INFO: renamed from: e */
        public final C5776M f51090e;

        /* JADX INFO: renamed from: f */
        public final int f51091f;

        /* JADX INFO: renamed from: g */
        public final boolean f51092g;

        /* JADX INFO: renamed from: h */
        public final boolean f51093h;

        /* JADX INFO: renamed from: i */
        public final int f51094i;

        /* JADX INFO: renamed from: j */
        public final long f51095j;

        public C15034b(String key, String str, String str2, String str3, C5776M c5776m, int i10, boolean z10, int i11, long j10, int i12) {
            str2 = (i12 & 4) != 0 ? null : str2;
            c5776m = (i12 & 16) != 0 ? null : c5776m;
            i10 = (i12 & 32) != 0 ? 0 : i10;
            z10 = (i12 & 64) != 0 ? false : z10;
            boolean z11 = (i12 & 128) == 0;
            i11 = (i12 & 256) != 0 ? 0 : i11;
            j10 = (i12 & 512) != 0 ? 0L : j10;
            C19981l.m26525g(key, "key");
            this.f51086a = key;
            this.f51087b = str;
            this.f51088c = str2;
            this.f51089d = str3;
            this.f51090e = c5776m;
            this.f51091f = i10;
            this.f51092g = z10;
            this.f51093h = z11;
            this.f51094i = i11;
            this.f51095j = j10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C15034b)) {
                return false;
            }
            C15034b c15034b = (C15034b) obj;
            return C19981l.m26521c(this.f51086a, c15034b.f51086a) && C19981l.m26521c(this.f51087b, c15034b.f51087b) && C19981l.m26521c(this.f51088c, c15034b.f51088c) && C19981l.m26521c(this.f51089d, c15034b.f51089d) && C19981l.m26521c(this.f51090e, c15034b.f51090e) && this.f51091f == c15034b.f51091f && this.f51092g == c15034b.f51092g && this.f51093h == c15034b.f51093h && this.f51094i == c15034b.f51094i && this.f51095j == c15034b.f51095j;
        }

        public final int hashCode() {
            int iM3853a = C2448C.m3853a(this.f51086a.hashCode() * 31, 31, this.f51087b);
            String str = this.f51088c;
            int iHashCode = (iM3853a + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f51089d;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            C5776M c5776m = this.f51090e;
            return Long.hashCode(this.f51095j) + C2084W.m3470a(this.f51094i, C1364j.m2296b(C1364j.m2296b(C2084W.m3470a(this.f51091f, (iHashCode2 + (c5776m != null ? c5776m.hashCode() : 0)) * 31, 31), 31, this.f51092g), 31, this.f51093h), 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("DownloadedItem(key=");
            sb2.append(this.f51086a);
            sb2.append(", title=");
            sb2.append(this.f51087b);
            sb2.append(", subtitle=");
            sb2.append(this.f51088c);
            sb2.append(", sizeText=");
            sb2.append(this.f51089d);
            sb2.append(", artwork=");
            sb2.append(this.f51090e);
            sb2.append(", downloadCount=");
            sb2.append(this.f51091f);
            sb2.append(", isContainer=");
            sb2.append(this.f51092g);
            sb2.append(", isAllDownloads=");
            sb2.append(this.f51093h);
            sb2.append(", childContentType=");
            sb2.append(this.f51094i);
            sb2.append(", childContentId=");
            return C1365k.m2298b(this.f51095j, ")", sb2);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.DownloadedMusicViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15035c {

        /* JADX INFO: renamed from: a */
        public final List<C15037e> f51096a;

        /* JADX INFO: renamed from: b */
        public final boolean f51097b;

        /* JADX INFO: renamed from: c */
        public final Set<String> f51098c;

        /* JADX INFO: renamed from: d */
        public final boolean f51099d;

        /* JADX INFO: renamed from: e */
        public final boolean f51100e;

        /* JADX INFO: renamed from: f */
        public final boolean f51101f;

        /* JADX INFO: renamed from: g */
        public final boolean f51102g;

        public C15035c() {
            this(0);
        }

        /* JADX INFO: renamed from: a */
        public static C15035c m19041a(C15035c c15035c, List list, boolean z10, Set set, boolean z11, boolean z12, boolean z13, boolean z14, int i10) {
            if ((i10 & 1) != 0) {
                list = c15035c.f51096a;
            }
            List list2 = list;
            if ((i10 & 2) != 0) {
                z10 = c15035c.f51097b;
            }
            boolean z15 = z10;
            if ((i10 & 4) != 0) {
                set = c15035c.f51098c;
            }
            Set selectedKeys = set;
            if ((i10 & 8) != 0) {
                z11 = c15035c.f51099d;
            }
            boolean z16 = z11;
            if ((i10 & 16) != 0) {
                z12 = c15035c.f51100e;
            }
            boolean z17 = z12;
            if ((i10 & 32) != 0) {
                z13 = c15035c.f51101f;
            }
            boolean z18 = z13;
            if ((i10 & 64) != 0) {
                z14 = c15035c.f51102g;
            }
            c15035c.getClass();
            C19981l.m26525g(selectedKeys, "selectedKeys");
            return new C15035c(list2, z15, selectedKeys, z16, z17, z18, z14);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C15035c)) {
                return false;
            }
            C15035c c15035c = (C15035c) obj;
            return C19981l.m26521c(this.f51096a, c15035c.f51096a) && this.f51097b == c15035c.f51097b && C19981l.m26521c(this.f51098c, c15035c.f51098c) && this.f51099d == c15035c.f51099d && this.f51100e == c15035c.f51100e && this.f51101f == c15035c.f51101f && this.f51102g == c15035c.f51102g;
        }

        public final int hashCode() {
            List<C15037e> list = this.f51096a;
            return Boolean.hashCode(this.f51102g) + C1364j.m2296b(C1364j.m2296b(C1364j.m2296b((this.f51098c.hashCode() + C1364j.m2296b((list == null ? 0 : list.hashCode()) * 31, 31, this.f51097b)) * 31, 31, this.f51099d), 31, this.f51100e), 31, this.f51101f);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("DownloadedMusicUiState(sections=");
            sb2.append(this.f51096a);
            sb2.append(", isEditMode=");
            sb2.append(this.f51097b);
            sb2.append(", selectedKeys=");
            sb2.append(this.f51098c);
            sb2.append(", isSelectAll=");
            sb2.append(this.f51099d);
            sb2.append(", isDeleting=");
            sb2.append(this.f51100e);
            sb2.append(", isEmptyDialogShown=");
            sb2.append(this.f51101f);
            sb2.append(", isFinished=");
            return C2501h.m3991b(sb2, this.f51102g, ")");
        }

        public C15035c(List<C15037e> list, boolean z10, Set<String> set, boolean z11, boolean z12, boolean z13, boolean z14) {
            this.f51096a = list;
            this.f51097b = z10;
            this.f51098c = set;
            this.f51099d = z11;
            this.f51100e = z12;
            this.f51101f = z13;
            this.f51102g = z14;
        }

        public /* synthetic */ C15035c(int i10) {
            this(null, false, C10087z.f36821a, false, false, false, false);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.DownloadedMusicViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15036d {

        /* JADX INFO: renamed from: a */
        public final List<C15037e> f51103a;

        /* JADX INFO: renamed from: b */
        public final Map<String, CollectionItemView> f51104b;

        public C15036d() {
            this(0);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C15036d)) {
                return false;
            }
            C15036d c15036d = (C15036d) obj;
            return C19981l.m26521c(this.f51103a, c15036d.f51103a) && C19981l.m26521c(this.f51104b, c15036d.f51104b);
        }

        public final int hashCode() {
            return this.f51104b.hashCode() + (this.f51103a.hashCode() * 31);
        }

        public final String toString() {
            return "QueryResult(sections=" + this.f51103a + ", libraryRows=" + this.f51104b + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public C15036d(List<C15037e> sections, Map<String, ? extends CollectionItemView> libraryRows) {
            C19981l.m26525g(sections, "sections");
            C19981l.m26525g(libraryRows, "libraryRows");
            this.f51103a = sections;
            this.f51104b = libraryRows;
        }

        public /* synthetic */ C15036d(int i10) {
            this(C10085x.f36819a, C10086y.f36820a);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.DownloadedMusicViewModel$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15037e {

        /* JADX INFO: renamed from: a */
        public final String f51105a;

        /* JADX INFO: renamed from: b */
        public final List<C15034b> f51106b;

        public C15037e(String title, List<C15034b> list) {
            C19981l.m26525g(title, "title");
            this.f51105a = title;
            this.f51106b = list;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C15037e)) {
                return false;
            }
            C15037e c15037e = (C15037e) obj;
            return C19981l.m26521c(this.f51105a, c15037e.f51105a) && C19981l.m26521c(this.f51106b, c15037e.f51106b);
        }

        public final int hashCode() {
            return this.f51106b.hashCode() + (this.f51105a.hashCode() * 31);
        }

        public final String toString() {
            return "Section(title=" + this.f51105a + ", items=" + this.f51106b + ")";
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.DownloadedMusicViewModel$f */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.DownloadedMusicViewModel", m24904f = "DownloadedMusicViewModel.kt", m24905l = {325}, m24906m = "allDownloadsSection")
    public static final class C15038f extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public DownloadedMusicViewModel f51107a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f51108b;

        /* JADX INFO: renamed from: d */
        public int f51110d;

        public C15038f(Continuation<? super C15038f> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f51108b = obj;
            this.f51110d |= Integer.MIN_VALUE;
            return DownloadedMusicViewModel.this.allDownloadsSection(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.DownloadedMusicViewModel$g */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.DownloadedMusicViewModel$deleteSelected$2", m24904f = "DownloadedMusicViewModel.kt", m24905l = {562}, m24906m = "invokeSuspend")
    public static final class C15039g extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51111a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f51113c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ boolean f51114d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ArrayList f51115e;

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.DownloadedMusicViewModel$g$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.DownloadedMusicViewModel$deleteSelected$2$didRun$1", m24904f = "DownloadedMusicViewModel.kt", m24905l = {571, 574}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Boolean>, Object> {

            /* JADX INFO: renamed from: a */
            public Context f51116a;

            /* JADX INFO: renamed from: b */
            public int f51117b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ DownloadedMusicViewModel f51118c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ boolean f51119d;

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ArrayList f51120e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(DownloadedMusicViewModel downloadedMusicViewModel, boolean z10, ArrayList arrayList, Continuation continuation) {
                super(2, continuation);
                this.f51118c = downloadedMusicViewModel;
                this.f51119d = z10;
                this.f51120e = arrayList;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f51118c, this.f51119d, this.f51120e, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Boolean> continuation) {
                return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            /* JADX WARN: Code duplicated, block: B:33:0x0075 A[Catch: Exception -> 0x008d, CancellationException -> 0x0096, LOOP:0: B:31:0x006f->B:33:0x0075, LOOP_END, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x0096, Exception -> 0x008d, blocks: (B:7:0x0010, B:30:0x006b, B:31:0x006f, B:33:0x0075, B:12:0x001f, B:25:0x0052, B:19:0x003c, B:21:0x0040, B:26:0x0059), top: B:41:0x0008 }] */
            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                Context context;
                Context context2;
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f51117b;
                ArrayList<CollectionItemView> arrayList = this.f51120e;
                boolean z10 = true;
                try {
                    if (i10 == 0) {
                        C8541r.m11034b(obj);
                        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                        if (mediaLibraryM15114d0 == null) {
                            String unused = DownloadedMusicViewModel.TAG;
                            return Boolean.FALSE;
                        }
                        Context applicationContext = this.f51118c.getApplication().getApplicationContext();
                        if (this.f51119d) {
                            AbstractC25927m<SVMediaError> abstractC25927mM15118W = ((C10503a) mediaLibraryM15114d0).m15118W();
                            this.f51116a = applicationContext;
                            this.f51117b = 1;
                            if (C15515P0.m19376a(abstractC25927mM15118W, this) != enumC18475a) {
                                context2 = applicationContext;
                                C19981l.m26522d(context2);
                                C23128j.m29420a(context2);
                            }
                        } else {
                            AbstractC25927m abstractC25927mM15119X = ((C10503a) mediaLibraryM15114d0).m15119X(arrayList);
                            this.f51116a = applicationContext;
                            this.f51117b = 2;
                            if (C15515P0.m19376a(abstractC25927mM15119X, this) != enumC18475a) {
                                context = applicationContext;
                                for (CollectionItemView collectionItemView : arrayList) {
                                    C19981l.m26522d(context);
                                    C23128j.m29421b(context, collectionItemView.getPersistentId(), collectionItemView.getContentType(), DownloadedMusicViewModel.DELETE_REASON, null);
                                }
                            }
                        }
                        return enumC18475a;
                    }
                    if (i10 == 1) {
                        context2 = this.f51116a;
                        C8541r.m11034b(obj);
                        C19981l.m26522d(context2);
                        C23128j.m29420a(context2);
                    } else {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Context context3 = this.f51116a;
                        C8541r.m11034b(obj);
                        context = context3;
                        while (r11.hasNext()) {
                            C19981l.m26522d(context);
                            C23128j.m29421b(context, collectionItemView.getPersistentId(), collectionItemView.getContentType(), DownloadedMusicViewModel.DELETE_REASON, null);
                        }
                    }
                } catch (CancellationException e10) {
                    throw e10;
                } catch (Exception unused2) {
                    String unused3 = DownloadedMusicViewModel.TAG;
                    z10 = false;
                }
                return Boolean.valueOf(z10);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15039g(int i10, boolean z10, ArrayList arrayList, Continuation continuation) {
            super(2, continuation);
            this.f51113c = i10;
            this.f51114d = z10;
            this.f51115e = arrayList;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DownloadedMusicViewModel.this.new C15039g(this.f51113c, this.f51114d, this.f51115e, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15039g) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object value;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51111a;
            DownloadedMusicViewModel downloadedMusicViewModel = DownloadedMusicViewModel.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C7858c c7858c = C4087Y.f13770a;
                ExecutorC7857b executorC7857b = ExecutorC7857b.f26834b;
                a aVar = new a(downloadedMusicViewModel, this.f51114d, this.f51115e, null);
                this.f51111a = 1;
                obj = C4101g.m6224f(executorC7857b, aVar, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            InterfaceC4871j0 interfaceC4871j0 = downloadedMusicViewModel._state;
            do {
                value = interfaceC4871j0.getValue();
            } while (!interfaceC4871j0.compareAndSet(value, C15035c.m19041a((C15035c) value, null, false, C10087z.f36821a, false, false, false, false, 97)));
            if (zBooleanValue) {
                downloadedMusicViewModel.postRemovedSnackBar(this.f51113c);
            }
            downloadedMusicViewModel.refresh();
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.DownloadedMusicViewModel$h */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.DownloadedMusicViewModel", m24904f = "DownloadedMusicViewModel.kt", m24905l = {C13449BR.isUberHeader, C13449BR.isUsedInSwipingLists, C13449BR.labelColor, C13449BR.likeEnabled, C13449BR.loaderMessage, C13449BR.lyricsButtonOnClickListener, C13449BR.maskShapeAppearanceOverlayResource}, m24906m = "querySections")
    public static final class C15040h extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public Object f51121a;

        /* JADX INFO: renamed from: b */
        public Object f51122b;

        /* JADX INFO: renamed from: c */
        public LinkedHashMap f51123c;

        /* JADX INFO: renamed from: d */
        public List f51124d;

        /* JADX INFO: renamed from: e */
        public /* synthetic */ Object f51125e;

        /* JADX INFO: renamed from: g */
        public int f51127g;

        public C15040h(Continuation<? super C15040h> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f51125e = obj;
            this.f51127g |= Integer.MIN_VALUE;
            return DownloadedMusicViewModel.this.querySections(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.DownloadedMusicViewModel$i */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.DownloadedMusicViewModel", m24904f = "DownloadedMusicViewModel.kt", m24905l = {255}, m24906m = "querySections$addSection")
    public static final class C15041i extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public DownloadedMusicViewModel f51128a;

        /* JADX INFO: renamed from: b */
        public List f51129b;

        /* JADX INFO: renamed from: c */
        public LinkedHashMap f51130c;

        /* JADX INFO: renamed from: d */
        public String f51131d;

        /* JADX INFO: renamed from: e */
        public /* synthetic */ Object f51132e;

        /* JADX INFO: renamed from: f */
        public int f51133f;

        public C15041i() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f51132e = obj;
            this.f51133f |= Integer.MIN_VALUE;
            return DownloadedMusicViewModel.querySections$addSection(null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.DownloadedMusicViewModel$j */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.DownloadedMusicViewModel$refresh$1", m24904f = "DownloadedMusicViewModel.kt", m24905l = {C13449BR.inLibrary}, m24906m = "invokeSuspend")
    public static final class C15042j extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51134a;

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.DownloadedMusicViewModel$j$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.DownloadedMusicViewModel$refresh$1$queried$1", m24904f = "DownloadedMusicViewModel.kt", m24905l = {C13449BR.inLibrary}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super C15036d>, Object> {

            /* JADX INFO: renamed from: a */
            public int f51136a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ DownloadedMusicViewModel f51137b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(DownloadedMusicViewModel downloadedMusicViewModel, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f51137b = downloadedMusicViewModel;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f51137b, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super C15036d> continuation) {
                return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) throws Exception {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f51136a;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                    return obj;
                }
                C8541r.m11034b(obj);
                this.f51136a = 1;
                Object objQuerySections = this.f51137b.querySections(this);
                return objQuerySections == enumC18475a ? enumC18475a : objQuerySections;
            }
        }

        public C15042j(Continuation<? super C15042j> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DownloadedMusicViewModel.this.new C15042j(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15042j) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51134a;
            DownloadedMusicViewModel downloadedMusicViewModel = DownloadedMusicViewModel.this;
            try {
                try {
                    try {
                        if (i10 == 0) {
                            C8541r.m11034b(obj);
                            C7858c c7858c = C4087Y.f13770a;
                            ExecutorC7857b executorC7857b = ExecutorC7857b.f26834b;
                            a aVar = new a(downloadedMusicViewModel, null);
                            this.f51134a = 1;
                            obj = C4101g.m6224f(executorC7857b, aVar, this);
                            if (obj == enumC18475a) {
                                return enumC18475a;
                            }
                        } else {
                            if (i10 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            C8541r.m11034b(obj);
                        }
                        C15036d c15036d = (C15036d) obj;
                        downloadedMusicViewModel.itemsByKey = c15036d.f51104b;
                        downloadedMusicViewModel.onSectionsLoaded(c15036d.f51103a);
                        downloadedMusicViewModel.resolveArtwork();
                    } catch (CancellationException e10) {
                        throw e10;
                    }
                } catch (Exception unused) {
                    String unused2 = DownloadedMusicViewModel.TAG;
                    downloadedMusicViewModel.onSectionsLoaded(C10085x.f36819a);
                }
                downloadedMusicViewModel.isLoading = false;
                return Unit.f64582a;
            } catch (Throwable th2) {
                downloadedMusicViewModel.isLoading = false;
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.DownloadedMusicViewModel$k */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.DownloadedMusicViewModel$resolveArtwork$2", m24904f = "DownloadedMusicViewModel.kt", m24905l = {471}, m24906m = "invokeSuspend")
    public static final class C15043k extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51138a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Map<String, CollectionItemView> f51139b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ DownloadedMusicViewModel f51140c;

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.DownloadedMusicViewModel$k$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ DownloadedMusicViewModel f51141a;

            public a(DownloadedMusicViewModel downloadedMusicViewModel) {
                this.f51141a = downloadedMusicViewModel;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                Object value;
                Pair pair = (Pair) obj;
                String str = (String) pair.component1();
                String str2 = (String) pair.component2();
                InterfaceC4871j0 interfaceC4871j0 = this.f51141a._artworkUrls;
                do {
                    value = interfaceC4871j0.getValue();
                } while (!interfaceC4871j0.compareAndSet(value, C10056H.m14328w((Map) value, new Pair(str, str2))));
                return Unit.f64582a;
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.DownloadedMusicViewModel$k$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b implements InterfaceC4864g<Pair<? extends String, ? extends String>> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC4864g f51142a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ String f51143b;

            /* JADX INFO: renamed from: com.apple.android.music.settings2.model.DownloadedMusicViewModel$k$b$a */
            /* JADX INFO: compiled from: MusicApp */
            public static final class a<T> implements InterfaceC4866h {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ InterfaceC4866h f51144a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ String f51145b;

                /* JADX INFO: renamed from: com.apple.android.music.settings2.model.DownloadedMusicViewModel$k$b$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: MusicApp */
                @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.DownloadedMusicViewModel$resolveArtwork$2$invokeSuspend$lambda$3$$inlined$mapNotNull$1$2", m24904f = "DownloadedMusicViewModel.kt", m24905l = {53}, m24906m = "emit")
                public static final class C26187a extends AbstractC18775c {

                    /* JADX INFO: renamed from: a */
                    public /* synthetic */ Object f51146a;

                    /* JADX INFO: renamed from: b */
                    public int f51147b;

                    public C26187a(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // gi.AbstractC18773a
                    public final Object invokeSuspend(Object obj) {
                        this.f51146a = obj;
                        this.f51147b |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(InterfaceC4866h interfaceC4866h, String str) {
                    this.f51144a = interfaceC4866h;
                    this.f51145b = str;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p355Qj.InterfaceC4866h
                public final Object emit(Object obj, Continuation continuation) {
                    C26187a c26187a;
                    String str;
                    if (continuation instanceof C26187a) {
                        c26187a = (C26187a) continuation;
                        int i10 = c26187a.f51147b;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c26187a.f51147b = i10 - Integer.MIN_VALUE;
                        } else {
                            c26187a = new C26187a(continuation);
                        }
                    } else {
                        c26187a = new C26187a(continuation);
                    }
                    Object obj2 = c26187a.f51146a;
                    EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                    int i11 = c26187a.f51147b;
                    if (i11 == 0) {
                        C8541r.m11034b(obj2);
                        String[] strArr = (String[]) obj;
                        Pair pair = null;
                        if (strArr != null && (str = (String) C10075n.m14359S(strArr)) != null) {
                            if (str.length() <= 0) {
                                str = null;
                            }
                            if (str != null) {
                                pair = new Pair(this.f51145b, str);
                            }
                        }
                        if (pair != null) {
                            c26187a.f51147b = 1;
                            if (this.f51144a.emit(pair, c26187a) == enumC18475a) {
                                return enumC18475a;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C8541r.m11034b(obj2);
                    }
                    return Unit.f64582a;
                }
            }

            public b(InterfaceC4864g interfaceC4864g, String str) {
                this.f51142a = interfaceC4864g;
                this.f51143b = str;
            }

            @Override // p355Qj.InterfaceC4864g
            public final Object collect(InterfaceC4866h<? super Pair<? extends String, ? extends String>> interfaceC4866h, Continuation continuation) {
                Object objCollect = this.f51142a.collect(new a(interfaceC4866h, this.f51143b), continuation);
                return objCollect == EnumC18475a.COROUTINE_SUSPENDED ? objCollect : Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C15043k(Map<String, ? extends CollectionItemView> map, DownloadedMusicViewModel downloadedMusicViewModel, Continuation<? super C15043k> continuation) {
            super(2, continuation);
            this.f51139b = map;
            this.f51140c = downloadedMusicViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C15043k(this.f51139b, this.f51140c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15043k) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            DownloadedMusicViewModel downloadedMusicViewModel;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51138a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                Map<String, CollectionItemView> map = this.f51139b;
                ArrayList arrayList = new ArrayList(map.size());
                Iterator<Map.Entry<String, CollectionItemView>> it = map.entrySet().iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    downloadedMusicViewModel = this.f51140c;
                    if (!zHasNext) {
                        break;
                    }
                    Map.Entry<String, CollectionItemView> next = it.next();
                    String key = next.getKey();
                    CollectionItemView value = next.getValue();
                    DelegatingCollectionItemView delegatingCollectionItemView = new DelegatingCollectionItemView(value, new MutableLiveData(), true);
                    EnumC11551N.INSTANCE.m15831x(delegatingCollectionItemView, downloadedMusicViewModel.artworkVariantOf(value));
                    delegatingCollectionItemView.notifyInitialImageUrl();
                    arrayList.add(new b(C9180n.m12818a(delegatingCollectionItemView.getLiveImageUrls()), key));
                }
                int i11 = C4841O.f16209a;
                C5497l c5497l = new C5497l(arrayList, C18311f.f58862a, -2, EnumC4675a.SUSPEND);
                a aVar = new a(downloadedMusicViewModel);
                this.f51138a = 1;
                if (c5497l.collect(aVar, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.DownloadedMusicViewModel$l */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.DownloadedMusicViewModel", m24904f = "DownloadedMusicViewModel.kt", m24905l = {C13449BR.nrPlayShareParticipants}, m24906m = "rowsOf")
    public static final class C15044l extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public DownloadedMusicViewModel f51149a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f51150b;

        /* JADX INFO: renamed from: d */
        public int f51152d;

        public C15044l(Continuation<? super C15044l> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f51150b = obj;
            this.f51152d |= Integer.MIN_VALUE;
            return DownloadedMusicViewModel.this.rowsOf(null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownloadedMusicViewModel(Application application, SavedStateHandle savedStateHandle) {
        super(application);
        C19981l.m26525g(application, "application");
        C19981l.m26525g(savedStateHandle, "savedStateHandle");
        this.settingsManager = ((AppleMusicApplication) application).m15187e();
        Long l = (Long) savedStateHandle.m12790a("medialibrary_pid");
        this.pageContentId = l != null ? l.longValue() : 0L;
        Integer num = (Integer) savedStateHandle.m12790a("intent_key_content_type");
        int i10 = 0;
        this.pageContentType = num != null ? num.intValue() : 0;
        this.pageTitle = (String) savedStateHandle.m12790a("titleOfPage");
        C4901y0 c4901y0M7132a = C4903z0.m7132a(new C15035c(i10));
        this._state = c4901y0M7132a;
        this.state = C12947Q0.m16676f(c4901y0M7132a);
        C10086y c10086y = C10086y.f36820a;
        C4901y0 c4901y0M7132a2 = C4903z0.m7132a(c10086y);
        this._artworkUrls = c4901y0M7132a2;
        this.artworkUrls = C12947Q0.m16676f(c4901y0M7132a2);
        this.itemsByKey = c10086y;
        this.libraryQueryHelper = new LibraryQueryHelper(true, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object allDownloadsSection(Continuation<? super C15037e> continuation) throws Exception {
        C15038f c15038f;
        DownloadedMusicViewModel downloadedMusicViewModel = this;
        if (continuation instanceof C15038f) {
            c15038f = (C15038f) continuation;
            int i10 = c15038f.f51110d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c15038f.f51110d = i10 - Integer.MIN_VALUE;
            } else {
                c15038f = downloadedMusicViewModel.new C15038f(continuation);
            }
        } else {
            c15038f = downloadedMusicViewModel.new C15038f(continuation);
        }
        Object objM19376a = c15038f.f51108b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c15038f.f51110d;
        if (i11 == 0) {
            C8541r.m11034b(objM19376a);
            AbstractC25927m<Long> allDownloadedSongsFileSize = downloadedMusicViewModel.libraryQueryHelper.getAllDownloadedSongsFileSize();
            c15038f.f51107a = downloadedMusicViewModel;
            c15038f.f51110d = 1;
            objM19376a = C15515P0.m19376a(allDownloadedSongsFileSize, c15038f);
            if (objM19376a == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            downloadedMusicViewModel = c15038f.f51107a;
            C8541r.m11034b(objM19376a);
        }
        C19981l.m26524f(objM19376a, "toSuspendable(...)");
        long jLongValue = ((Number) objM19376a).longValue();
        if (jLongValue == 0) {
            return null;
        }
        Context applicationContext = downloadedMusicViewModel.getApplication().getApplicationContext();
        String string = applicationContext.getString(R.string.content_restriction_music_title);
        C19981l.m26524f(string, "getString(...)");
        String string2 = applicationContext.getString(R.string.downloaded_music_all_songs);
        C19981l.m26524f(string2, "getString(...)");
        return new C15037e(string, C0354c.m568l(new C15034b(ALL_DOWNLOADS_KEY, string2, null, Formatter.formatFileSize(applicationContext, jLongValue * ((long) 1024)), null, 0, false, 0, 0L, 884)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ArtworkVariantType artworkVariantOf(CollectionItemView item) {
        Map<ArtworkVariantType, String> allArtworkTokens = item.getAllArtworkTokens();
        if (allArtworkTokens != null) {
            ArtworkVariantType artworkVariantType = ArtworkVariantType.DEFAULT;
            if (allArtworkTokens.containsKey(artworkVariantType)) {
                return artworkVariantType;
            }
        }
        return ArtworkVariantType.PORTRAIT;
    }

    private final void clearSelection() {
        C15035c value;
        InterfaceC4871j0<C15035c> interfaceC4871j0 = this._state;
        do {
            value = interfaceC4871j0.getValue();
        } while (!interfaceC4871j0.compareAndSet(value, C15035c.m19041a(value, null, false, C10087z.f36821a, false, false, false, false, 115)));
    }

    private final int downloadCountOf(CollectionItemView item) {
        BaseContentItem baseContentItem;
        int contentType = item.getContentType();
        if (contentType == 0) {
            return 0;
        }
        if (contentType != 1 && contentType != 2) {
            if (contentType == 6) {
                baseContentItem = item instanceof BaseContentItem ? (BaseContentItem) item : null;
                if (baseContentItem != null) {
                    return baseContentItem.getItemCount();
                }
            } else {
                if (contentType == 17) {
                    return 0;
                }
                if (contentType != 27 && contentType != 30) {
                    baseContentItem = item instanceof BaseContentItem ? (BaseContentItem) item : null;
                    if (baseContentItem != null) {
                        return baseContentItem.getDownloadedItemCount();
                    }
                    return 1;
                }
            }
        }
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$27$lambda$26$lambda$24(InterfaceC21233l interfaceC21233l, C15034b c15034b) {
        interfaceC21233l.invoke(c15034b);
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$27$lambda$26$lambda$25(DownloadedMusicViewModel downloadedMusicViewModel, C15034b c15034b, boolean z10) {
        downloadedMusicViewModel.setSelection(c15034b, z10);
        return Unit.f64582a;
    }

    private final boolean isContainerType(int contentType) {
        return (contentType == 0 || contentType == 1 || contentType == 2 || contentType == 27 || contentType == 30 || contentType == 31) ? false : true;
    }

    private final boolean isMainPage() {
        return this.pageContentId == 0 || this.pageContentType == 0;
    }

    private final String keyOf(CollectionItemView item) {
        return item.getContentType() + ":" + item.getPersistentId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onSectionsLoaded(List<C15037e> sections) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = sections.iterator();
        while (it.hasNext()) {
            C10080s.m14400D(((C15037e) it.next()).f51106b, arrayList);
        }
        ArrayList arrayList2 = new ArrayList(C10077p.m14397A(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((C15034b) it2.next()).f51086a);
        }
        Set setM14433R0 = C10083v.m14433R0(arrayList2);
        InterfaceC4871j0<C15035c> interfaceC4871j0 = this._state;
        while (true) {
            C15035c value = interfaceC4871j0.getValue();
            C15035c c15035c = value;
            Set set = setM14433R0;
            Set setM14450f0 = C10083v.m14450f0(c15035c.f51098c, set);
            boolean z10 = false;
            if (c15035c.f51099d && !setM14433R0.isEmpty()) {
                if (!(set instanceof Collection) || !set.isEmpty()) {
                    Iterator it3 = set.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            if (!setM14450f0.contains((String) it3.next())) {
                            }
                        }
                    }
                }
                z10 = true;
            }
            if (!z10) {
                setM14450f0 = C10060L.m14335r(setM14450f0, ALL_DOWNLOADS_KEY);
            }
            Set set2 = setM14450f0;
            if (c15035c.f51097b && !sections.isEmpty()) {
                z10 = true;
            }
            List<C15037e> list = sections;
            if (interfaceC4871j0.compareAndSet(value, C15035c.m19041a(c15035c, list, z10, set2, z10, false, (sections.isEmpty() && isMainPage()) ? true : z10, sections.isEmpty() && !isMainPage(), 16))) {
                return;
            } else {
                sections = list;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void postRemovedSnackBar(int removedCount) {
        String string;
        Context applicationContext = getApplication().getApplicationContext();
        if (removedCount != 1) {
            string = removedCount != 2 ? applicationContext.getResources().getQuantityString(R.plurals.snackbar_removed_from_device_plural, removedCount, Integer.valueOf(removedCount)) : applicationContext.getString(R.string.snackbar_removed_from_device_two);
        } else {
            string = applicationContext.getString(R.string.snackbar_removed_from_device_one);
        }
        C19981l.m26522d(string);
        C20390b.m26863b().m26867f(new SnackBarEvent(string));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:30:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:34:0x010e A[PHI: r1 r2 r3 r12
      0x010e: PHI (r1v14 com.apple.android.music.settings2.model.DownloadedMusicViewModel) = 
      (r1v11 com.apple.android.music.settings2.model.DownloadedMusicViewModel)
      (r1v16 com.apple.android.music.settings2.model.DownloadedMusicViewModel)
     binds: [B:32:0x010a, B:16:0x006e] A[DONT_GENERATE, DONT_INLINE]
      0x010e: PHI (r2v5 java.util.List) = (r2v1 java.util.List), (r2v8 java.util.List) binds: [B:32:0x010a, B:16:0x006e] A[DONT_GENERATE, DONT_INLINE]
      0x010e: PHI (r3v5 java.util.LinkedHashMap) = (r3v1 java.util.LinkedHashMap), (r3v8 java.util.LinkedHashMap) binds: [B:32:0x010a, B:16:0x006e] A[DONT_GENERATE, DONT_INLINE]
      0x010e: PHI (r12v12 android.content.Context) = (r12v8 android.content.Context), (r12v15 android.content.Context) binds: [B:32:0x010a, B:16:0x006e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:37:0x0133 A[PHI: r1 r2 r3 r12
      0x0133: PHI (r1v17 com.apple.android.music.settings2.model.DownloadedMusicViewModel) = 
      (r1v14 com.apple.android.music.settings2.model.DownloadedMusicViewModel)
      (r1v19 com.apple.android.music.settings2.model.DownloadedMusicViewModel)
     binds: [B:35:0x012f, B:15:0x0055] A[DONT_GENERATE, DONT_INLINE]
      0x0133: PHI (r2v9 java.util.List) = (r2v5 java.util.List), (r2v12 java.util.List) binds: [B:35:0x012f, B:15:0x0055] A[DONT_GENERATE, DONT_INLINE]
      0x0133: PHI (r3v9 java.util.LinkedHashMap) = (r3v5 java.util.LinkedHashMap), (r3v12 java.util.LinkedHashMap) binds: [B:35:0x012f, B:15:0x0055] A[DONT_GENERATE, DONT_INLINE]
      0x0133: PHI (r12v16 android.content.Context) = (r12v12 android.content.Context), (r12v22 android.content.Context) binds: [B:35:0x012f, B:15:0x0055] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0152, code lost:
    
        if (querySections$addSection(r1, r2, r3, r4, r5, r6) == r0) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0156, code lost:
    
        r12 = r2;
        r0 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x01a4, code lost:
    
        if (querySections$addSection(r1, r2, r3, r4, r5, r6) == r0) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x01c8, code lost:
    
        if (querySections$addSection(r12, r2, r3, r4, r5, r6) == r0) goto L56;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object querySections(Continuation<? super C15036d> continuation) throws Exception {
        C15040h c15040h;
        Context applicationContext;
        LinkedHashMap linkedHashMap;
        List arrayList;
        DownloadedMusicViewModel downloadedMusicViewModel;
        DownloadedMusicViewModel downloadedMusicViewModel2;
        Context context;
        C15037e c15037e;
        String string;
        C5813r c5813r;
        String string2;
        C5814s c5814s;
        if (continuation instanceof C15040h) {
            c15040h = (C15040h) continuation;
            int i10 = c15040h.f51127g;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c15040h.f51127g = i10 - Integer.MIN_VALUE;
            } else {
                c15040h = new C15040h(continuation);
            }
        } else {
            c15040h = new C15040h(continuation);
        }
        C15040h c15040h2 = c15040h;
        Object obj = c15040h2.f51125e;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        switch (c15040h2.f51127g) {
            case 0:
                C8541r.m11034b(obj);
                if (!C1369o.m2323t()) {
                    return new C15036d(0);
                }
                applicationContext = getApplication().getApplicationContext();
                linkedHashMap = new LinkedHashMap();
                arrayList = new ArrayList();
                if (!isMainPage()) {
                    int i11 = this.pageContentType;
                    if (i11 != 6) {
                        if (i11 == 3 || i11 == 5) {
                            String string3 = applicationContext.getString(R.string.subsection_song);
                            C19981l.m26524f(string3, "getString(...)");
                            C0685d0 c0685d0 = new C0685d0(this, 3);
                            c15040h2.f51121a = linkedHashMap;
                            c15040h2.f51122b = arrayList;
                            c15040h2.f51127g = 7;
                            break;
                        }
                        return new C15036d(arrayList, linkedHashMap);
                    }
                    String string4 = applicationContext.getString(R.string.albums);
                    C19981l.m26524f(string4, "getString(...)");
                    C5815t c5815t = new C5815t(this, 0);
                    c15040h2.f51121a = this;
                    c15040h2.f51122b = applicationContext;
                    c15040h2.f51123c = linkedHashMap;
                    c15040h2.f51124d = arrayList;
                    c15040h2.f51127g = 5;
                    if (querySections$addSection(this, arrayList, linkedHashMap, string4, c5815t, c15040h2) != enumC18475a) {
                        downloadedMusicViewModel = this;
                        String string5 = applicationContext.getString(R.string.subsection_musicvideos);
                        C19981l.m26524f(string5, "getString(...)");
                        C4227l c4227l = new C4227l(downloadedMusicViewModel, 1);
                        c15040h2.f51121a = linkedHashMap;
                        c15040h2.f51122b = arrayList;
                        c15040h2.f51123c = null;
                        c15040h2.f51124d = null;
                        c15040h2.f51127g = 6;
                    }
                    break;
                } else {
                    c15040h2.f51121a = this;
                    c15040h2.f51122b = applicationContext;
                    c15040h2.f51123c = linkedHashMap;
                    c15040h2.f51124d = arrayList;
                    c15040h2.f51127g = 1;
                    Object objAllDownloadsSection = allDownloadsSection(c15040h2);
                    if (objAllDownloadsSection != enumC18475a) {
                        downloadedMusicViewModel2 = this;
                        context = applicationContext;
                        obj = objAllDownloadsSection;
                        c15037e = (C15037e) obj;
                        if (c15037e != null) {
                            arrayList.add(c15037e);
                        }
                        string = context.getString(R.string.show_tv_shows_title_long);
                        C19981l.m26524f(string, "getString(...)");
                        c5813r = new C5813r(downloadedMusicViewModel2, 0);
                        c15040h2.f51121a = downloadedMusicViewModel2;
                        c15040h2.f51122b = context;
                        c15040h2.f51123c = linkedHashMap;
                        c15040h2.f51124d = arrayList;
                        c15040h2.f51127g = 2;
                        if (querySections$addSection(downloadedMusicViewModel2, arrayList, linkedHashMap, string, c5813r, c15040h2) != enumC18475a) {
                            string2 = context.getString(R.string.show_settings_movies_title);
                            C19981l.m26524f(string2, "getString(...)");
                            c5814s = new C5814s(downloadedMusicViewModel2, 0);
                            c15040h2.f51121a = downloadedMusicViewModel2;
                            c15040h2.f51122b = context;
                            c15040h2.f51123c = linkedHashMap;
                            c15040h2.f51124d = arrayList;
                            c15040h2.f51127g = 3;
                            if (querySections$addSection(downloadedMusicViewModel2, arrayList, linkedHashMap, string2, c5814s, c15040h2) != enumC18475a) {
                                String string6 = context.getString(R.string.artists);
                                C19981l.m26524f(string6, "getString(...)");
                                C3847B c3847b = new C3847B(downloadedMusicViewModel2, 2);
                                c15040h2.f51121a = linkedHashMap;
                                c15040h2.f51122b = arrayList;
                                c15040h2.f51123c = null;
                                c15040h2.f51124d = null;
                                c15040h2.f51127g = 4;
                            }
                        }
                    }
                    break;
                }
                return enumC18475a;
            case 1:
                List list = c15040h2.f51124d;
                LinkedHashMap linkedHashMap2 = c15040h2.f51123c;
                Context context2 = (Context) c15040h2.f51122b;
                DownloadedMusicViewModel downloadedMusicViewModel3 = (DownloadedMusicViewModel) c15040h2.f51121a;
                C8541r.m11034b(obj);
                arrayList = list;
                context = context2;
                linkedHashMap = linkedHashMap2;
                downloadedMusicViewModel2 = downloadedMusicViewModel3;
                c15037e = (C15037e) obj;
                if (c15037e != null) {
                    arrayList.add(c15037e);
                }
                string = context.getString(R.string.show_tv_shows_title_long);
                C19981l.m26524f(string, "getString(...)");
                c5813r = new C5813r(downloadedMusicViewModel2, 0);
                c15040h2.f51121a = downloadedMusicViewModel2;
                c15040h2.f51122b = context;
                c15040h2.f51123c = linkedHashMap;
                c15040h2.f51124d = arrayList;
                c15040h2.f51127g = 2;
                if (querySections$addSection(downloadedMusicViewModel2, arrayList, linkedHashMap, string, c5813r, c15040h2) != enumC18475a) {
                    string2 = context.getString(R.string.show_settings_movies_title);
                    C19981l.m26524f(string2, "getString(...)");
                    c5814s = new C5814s(downloadedMusicViewModel2, 0);
                    c15040h2.f51121a = downloadedMusicViewModel2;
                    c15040h2.f51122b = context;
                    c15040h2.f51123c = linkedHashMap;
                    c15040h2.f51124d = arrayList;
                    c15040h2.f51127g = 3;
                    if (querySections$addSection(downloadedMusicViewModel2, arrayList, linkedHashMap, string2, c5814s, c15040h2) != enumC18475a) {
                        String string7 = context.getString(R.string.artists);
                        C19981l.m26524f(string7, "getString(...)");
                        C3847B c3847b2 = new C3847B(downloadedMusicViewModel2, 2);
                        c15040h2.f51121a = linkedHashMap;
                        c15040h2.f51122b = arrayList;
                        c15040h2.f51123c = null;
                        c15040h2.f51124d = null;
                        c15040h2.f51127g = 4;
                    }
                    break;
                }
                return enumC18475a;
            case 2:
                List list2 = c15040h2.f51124d;
                LinkedHashMap linkedHashMap3 = c15040h2.f51123c;
                Context context3 = (Context) c15040h2.f51122b;
                DownloadedMusicViewModel downloadedMusicViewModel4 = (DownloadedMusicViewModel) c15040h2.f51121a;
                C8541r.m11034b(obj);
                arrayList = list2;
                context = context3;
                linkedHashMap = linkedHashMap3;
                downloadedMusicViewModel2 = downloadedMusicViewModel4;
                string2 = context.getString(R.string.show_settings_movies_title);
                C19981l.m26524f(string2, "getString(...)");
                c5814s = new C5814s(downloadedMusicViewModel2, 0);
                c15040h2.f51121a = downloadedMusicViewModel2;
                c15040h2.f51122b = context;
                c15040h2.f51123c = linkedHashMap;
                c15040h2.f51124d = arrayList;
                c15040h2.f51127g = 3;
                if (querySections$addSection(downloadedMusicViewModel2, arrayList, linkedHashMap, string2, c5814s, c15040h2) != enumC18475a) {
                    String string8 = context.getString(R.string.artists);
                    C19981l.m26524f(string8, "getString(...)");
                    C3847B c3847b3 = new C3847B(downloadedMusicViewModel2, 2);
                    c15040h2.f51121a = linkedHashMap;
                    c15040h2.f51122b = arrayList;
                    c15040h2.f51123c = null;
                    c15040h2.f51124d = null;
                    c15040h2.f51127g = 4;
                    break;
                }
                return enumC18475a;
            case 3:
                List list3 = c15040h2.f51124d;
                LinkedHashMap linkedHashMap4 = c15040h2.f51123c;
                Context context4 = (Context) c15040h2.f51122b;
                DownloadedMusicViewModel downloadedMusicViewModel5 = (DownloadedMusicViewModel) c15040h2.f51121a;
                C8541r.m11034b(obj);
                arrayList = list3;
                context = context4;
                linkedHashMap = linkedHashMap4;
                downloadedMusicViewModel2 = downloadedMusicViewModel5;
                String string9 = context.getString(R.string.artists);
                C19981l.m26524f(string9, "getString(...)");
                C3847B c3847b4 = new C3847B(downloadedMusicViewModel2, 2);
                c15040h2.f51121a = linkedHashMap;
                c15040h2.f51122b = arrayList;
                c15040h2.f51123c = null;
                c15040h2.f51124d = null;
                c15040h2.f51127g = 4;
                break;
            case 4:
            case 6:
            case 7:
                List list4 = (List) c15040h2.f51122b;
                LinkedHashMap linkedHashMap5 = (LinkedHashMap) c15040h2.f51121a;
                C8541r.m11034b(obj);
                arrayList = list4;
                linkedHashMap = linkedHashMap5;
                return new C15036d(arrayList, linkedHashMap);
            case 5:
                List list5 = c15040h2.f51124d;
                LinkedHashMap linkedHashMap6 = c15040h2.f51123c;
                Context context5 = (Context) c15040h2.f51122b;
                DownloadedMusicViewModel downloadedMusicViewModel6 = (DownloadedMusicViewModel) c15040h2.f51121a;
                C8541r.m11034b(obj);
                linkedHashMap = linkedHashMap6;
                downloadedMusicViewModel = downloadedMusicViewModel6;
                applicationContext = context5;
                arrayList = list5;
                String string10 = applicationContext.getString(R.string.subsection_musicvideos);
                C19981l.m26524f(string10, "getString(...)");
                C4227l c4227l2 = new C4227l(downloadedMusicViewModel, 1);
                c15040h2.f51121a = linkedHashMap;
                c15040h2.f51122b = arrayList;
                c15040h2.f51123c = null;
                c15040h2.f51124d = null;
                c15040h2.f51127g = 6;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object querySections$addSection(DownloadedMusicViewModel downloadedMusicViewModel, List<C15037e> list, LinkedHashMap<String, CollectionItemView> linkedHashMap, String str, InterfaceC21222a<? extends AbstractC25927m<AbstractC10525l>> interfaceC21222a, Continuation<? super Unit> continuation) throws Exception {
        C15041i c15041i;
        if (continuation instanceof C15041i) {
            c15041i = (C15041i) continuation;
            int i10 = c15041i.f51133f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c15041i.f51133f = i10 - Integer.MIN_VALUE;
            } else {
                c15041i = new C15041i(continuation);
            }
        } else {
            c15041i = new C15041i(continuation);
        }
        Object objRowsOf = c15041i.f51132e;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c15041i.f51133f;
        if (i11 == 0) {
            C8541r.m11034b(objRowsOf);
            c15041i.f51128a = downloadedMusicViewModel;
            c15041i.f51129b = list;
            c15041i.f51130c = linkedHashMap;
            c15041i.f51131d = str;
            c15041i.f51133f = 1;
            objRowsOf = downloadedMusicViewModel.rowsOf(interfaceC21222a, c15041i);
            if (objRowsOf == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = c15041i.f51131d;
            linkedHashMap = c15041i.f51130c;
            list = c15041i.f51129b;
            downloadedMusicViewModel = c15041i.f51128a;
            C8541r.m11034b(objRowsOf);
        }
        List list2 = (List) objRowsOf;
        if (list2.isEmpty()) {
            return Unit.f64582a;
        }
        List<Pair> list3 = list2;
        for (Pair pair : list3) {
            linkedHashMap.put((String) pair.component1(), (CollectionItemView) pair.component2());
        }
        List<C15037e> list4 = list;
        ArrayList arrayList = new ArrayList(C10077p.m14397A(list3, 10));
        for (Pair pair2 : list3) {
            arrayList.add(downloadedMusicViewModel.toRow((String) pair2.component1(), (CollectionItemView) pair2.component2()));
        }
        list4.add(new C15037e(str, arrayList));
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC25927m querySections$lambda$10(DownloadedMusicViewModel downloadedMusicViewModel) {
        AbstractC25927m<AbstractC10525l> artistAlbums = downloadedMusicViewModel.libraryQueryHelper.getArtistAlbums(downloadedMusicViewModel.pageContentId);
        C19981l.m26524f(artistAlbums, "getArtistAlbums(...)");
        return artistAlbums;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC25927m querySections$lambda$11(DownloadedMusicViewModel downloadedMusicViewModel) {
        AbstractC25927m<AbstractC10525l> musicVideosForArtist = downloadedMusicViewModel.libraryQueryHelper.getMusicVideosForArtist(downloadedMusicViewModel.pageContentId, false);
        C19981l.m26524f(musicVideosForArtist, "getMusicVideosForArtist(...)");
        return musicVideosForArtist;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC25927m querySections$lambda$12(DownloadedMusicViewModel downloadedMusicViewModel) {
        AbstractC25927m<AbstractC10525l> downloadedSongsForAlbum = downloadedMusicViewModel.libraryQueryHelper.getDownloadedSongsForAlbum(downloadedMusicViewModel.pageContentId);
        C19981l.m26524f(downloadedSongsForAlbum, "getDownloadedSongsForAlbum(...)");
        return downloadedSongsForAlbum;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC25927m querySections$lambda$7(DownloadedMusicViewModel downloadedMusicViewModel) {
        AbstractC25927m<AbstractC10525l> allDownloadedEpisodes = downloadedMusicViewModel.libraryQueryHelper.getAllDownloadedEpisodes();
        C19981l.m26524f(allDownloadedEpisodes, "getAllDownloadedEpisodes(...)");
        return allDownloadedEpisodes;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC25927m querySections$lambda$8(DownloadedMusicViewModel downloadedMusicViewModel) {
        AbstractC25927m<AbstractC10525l> allDownloadedMovies = downloadedMusicViewModel.libraryQueryHelper.getAllDownloadedMovies();
        C19981l.m26524f(allDownloadedMovies, "getAllDownloadedMovies(...)");
        return allDownloadedMovies;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC25927m querySections$lambda$9(DownloadedMusicViewModel downloadedMusicViewModel) {
        AbstractC25927m<AbstractC10525l> allDownloadedArtists = downloadedMusicViewModel.libraryQueryHelper.getAllDownloadedArtists();
        C19981l.m26524f(allDownloadedArtists, "getAllDownloadedArtists(...)");
        return allDownloadedArtists;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resolveArtwork() {
        Map<String, String> value;
        LinkedHashMap linkedHashMap;
        InterfaceC4124r0 interfaceC4124r0 = this.artworkJob;
        if (interfaceC4124r0 != null) {
            interfaceC4124r0.mo6132a(null);
        }
        Map<String, ? extends CollectionItemView> map = this.itemsByKey;
        InterfaceC4871j0<Map<String, String>> interfaceC4871j0 = this._artworkUrls;
        do {
            value = interfaceC4871j0.getValue();
            linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, String> entry : value.entrySet()) {
                if (map.keySet().contains(entry.getKey())) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
        } while (!interfaceC4871j0.compareAndSet(value, linkedHashMap));
        if (map.isEmpty()) {
            return;
        }
        this.artworkJob = C4101g.m6221c(C9161c0.m12808a(this), null, null, new C15043k(map, this, null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object rowsOf(InterfaceC21222a<? extends AbstractC25927m<AbstractC10525l>> interfaceC21222a, Continuation<? super List<? extends Pair<String, ? extends CollectionItemView>>> continuation) throws Exception {
        C15044l c15044l;
        if (continuation instanceof C15044l) {
            c15044l = (C15044l) continuation;
            int i10 = c15044l.f51152d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c15044l.f51152d = i10 - Integer.MIN_VALUE;
            } else {
                c15044l = new C15044l(continuation);
            }
        } else {
            c15044l = new C15044l(continuation);
        }
        Object objM19376a = c15044l.f51150b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c15044l.f51152d;
        if (i11 == 0) {
            C8541r.m11034b(objM19376a);
            AbstractC25927m<AbstractC10525l> abstractC25927mInvoke = interfaceC21222a.invoke();
            c15044l.f51149a = this;
            c15044l.f51152d = 1;
            objM19376a = C15515P0.m19376a(abstractC25927mInvoke, c15044l);
            if (objM19376a == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = c15044l.f51149a;
            C8541r.m11034b(objM19376a);
        }
        AbstractC10525l abstractC10525l = (AbstractC10525l) objM19376a;
        try {
            C23535f c23535fM29866n = C23539j.m29866n(0, abstractC10525l.getItemCount());
            ArrayList arrayList = new ArrayList();
            Iterator<Integer> it = c23535fM29866n.iterator();
            while (((C23534e) it).f78737c) {
                CollectionItemView itemAtIndex = abstractC10525l.getItemAtIndex(((AbstractC10052D) it).mo2110a());
                Pair pair = null;
                if (itemAtIndex != null && itemAtIndex.getContentType() != 17) {
                    pair = new Pair(this.keyOf(itemAtIndex), itemAtIndex);
                }
                if (pair != null) {
                    arrayList.add(pair);
                }
            }
            return arrayList;
        } finally {
            abstractC10525l.release();
        }
    }

    private final void selectAll() {
        C15035c value;
        C15035c c15035c;
        ArrayList arrayList;
        InterfaceC4871j0<C15035c> interfaceC4871j0 = this._state;
        do {
            value = interfaceC4871j0.getValue();
            c15035c = value;
            Iterable iterable = c15035c.f51096a;
            if (iterable == null) {
                iterable = C10085x.f36819a;
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                C10080s.m14400D(((C15037e) it.next()).f51106b, arrayList2);
            }
            arrayList = new ArrayList(C10077p.m14397A(arrayList2, 10));
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                arrayList.add(((C15034b) it2.next()).f51086a);
            }
        } while (!interfaceC4871j0.compareAndSet(value, C15035c.m19041a(c15035c, null, false, C10083v.m14433R0(arrayList), true, false, false, false, 115)));
    }

    private final String sizeTextOf(CollectionItemView item) {
        long fileSize = (item.getFileSize() / ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE)) * ((long) 1024);
        if (fileSize <= 0) {
            return null;
        }
        return Formatter.formatFileSize(getApplication().getApplicationContext(), fileSize);
    }

    private final String subtitleOf(CollectionItemView item) {
        int contentType = item.getContentType();
        if (contentType == 1) {
            return null;
        }
        if (contentType != 3 && contentType != 5 && contentType != 6) {
            return item.getSubTitle();
        }
        int iDownloadCountOf = downloadCountOf(item);
        return getApplication().getApplicationContext().getResources().getQuantityString(R.plurals.song_number, iDownloadCountOf, Integer.valueOf(iDownloadCountOf));
    }

    private final C15034b toRow(String key, CollectionItemView item) {
        boolean zIsContainerType = isContainerType(item.getContentType());
        String title = item.getTitle();
        if (title == null) {
            title = "";
        }
        return new C15034b(key, title, subtitleOf(item), sizeTextOf(item), new C5776M(null, item.getImageAspectRatio(), item.getContentType() == 6), downloadCountOf(item), zIsContainerType, zIsContainerType ? item.getContentType() : 0, zIsContainerType ? item.getPersistentId() : 0L, 128);
    }

    public final void deleteSelected() {
        Set<String> set;
        C15035c value;
        C15035c value2 = this._state.getValue();
        if (value2.f51098c.isEmpty() || value2.f51100e) {
            return;
        }
        Iterable iterable = value2.f51096a;
        if (iterable == null) {
            iterable = C10085x.f36819a;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            C10080s.m14400D(((C15037e) it.next()).f51106b, arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (true) {
            boolean zHasNext = it2.hasNext();
            set = value2.f51098c;
            if (!zHasNext) {
                break;
            }
            Object next = it2.next();
            if (set.contains(((C15034b) next).f51086a)) {
                arrayList2.add(next);
            }
        }
        Iterator it3 = arrayList2.iterator();
        int i10 = 0;
        while (it3.hasNext()) {
            i10 += ((C15034b) it3.next()).f51091f;
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator<T> it4 = set.iterator();
        while (it4.hasNext()) {
            CollectionItemView collectionItemView = this.itemsByKey.get((String) it4.next());
            if (collectionItemView != null) {
                arrayList3.add(collectionItemView);
            }
        }
        InterfaceC4871j0<C15035c> interfaceC4871j0 = this._state;
        do {
            value = interfaceC4871j0.getValue();
        } while (!interfaceC4871j0.compareAndSet(value, C15035c.m19041a(value, null, false, null, false, true, false, false, 111)));
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C15039g(i10, value2.f51099d, arrayList3, null), 3);
    }

    public final InterfaceC4899x0<Map<String, String>> getArtworkUrls() {
        return this.artworkUrls;
    }

    public final String getPageTitle() {
        return this.pageTitle;
    }

    public final List<AbstractC15100b> getPreferenceItems(C15035c currentState, Map<String, String> artworkUrls, InterfaceC21233l<? super C15034b, Unit> onContainerClick) {
        C19981l.m26525g(currentState, "currentState");
        C19981l.m26525g(artworkUrls, "artworkUrls");
        C19981l.m26525g(onContainerClick, "onContainerClick");
        Iterable iterable = currentState.f51096a;
        if (iterable == null) {
            iterable = C10085x.f36819a;
        }
        Iterable<C15037e> iterable2 = iterable;
        ArrayList arrayList = new ArrayList(C10077p.m14397A(iterable2, 10));
        for (C15037e c15037e : iterable2) {
            String str = c15037e.f51105a;
            List<C15034b> list = c15037e.f51106b;
            ArrayList arrayList2 = new ArrayList(C10077p.m14397A(list, 10));
            for (C15034b c15034b : list) {
                C5776M c5776m = c15034b.f51090e;
                String str2 = c15034b.f51086a;
                C5776M c5776m2 = c5776m != null ? new C5776M(artworkUrls.get(str2), c5776m.f19466b, c5776m.f19467c) : null;
                String str3 = c15034b.f51087b;
                boolean z10 = currentState.f51097b;
                arrayList2.add((z10 || !c15034b.f51092g) ? new AbstractC15100b.b.c(str3, c15034b.f51088c, c15034b.f51089d, c5776m2, z10, currentState.f51098c.contains(str2), new C5817v(this, 0, c15034b), 2) : new AbstractC15100b.b.C26191b(str3, c15034b.f51088c, false, c15034b.f51089d, c5776m2, new C5816u(onContainerClick, 0, c15034b), 330));
            }
            arrayList.add(new AbstractC15100b.a(str, arrayList2, null, 58));
        }
        return arrayList;
    }

    public final C19374E0 getSettingsManager() {
        return this.settingsManager;
    }

    public final InterfaceC4899x0<C15035c> getState() {
        return this.state;
    }

    public final void refresh() {
        if (this.isLoading || this._state.getValue().f51100e) {
            return;
        }
        this.isLoading = true;
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C15042j(null), 3);
    }

    public final void setEditMode(boolean isEditMode) {
        InterfaceC4871j0<C15035c> interfaceC4871j0 = this._state;
        while (true) {
            C15035c value = interfaceC4871j0.getValue();
            C15035c c15035c = value;
            boolean z10 = isEditMode;
            if (interfaceC4871j0.compareAndSet(value, C15035c.m19041a(c15035c, null, z10, isEditMode ? c15035c.f51098c : C10087z.f36821a, isEditMode && c15035c.f51099d, false, false, false, 113))) {
                return;
            } else {
                isEditMode = z10;
            }
        }
    }

    public final void setSelection(C15034b item, boolean isSelected) {
        C15035c value;
        C15035c c15035c;
        String str;
        C19981l.m26525g(item, "item");
        if (item.f51093h) {
            if (isSelected) {
                selectAll();
                return;
            } else {
                clearSelection();
                return;
            }
        }
        InterfaceC4871j0<C15035c> interfaceC4871j0 = this._state;
        do {
            value = interfaceC4871j0.getValue();
            c15035c = value;
            str = item.f51086a;
        } while (!interfaceC4871j0.compareAndSet(value, isSelected ? C15035c.m19041a(c15035c, null, false, C10060L.m14339v(c15035c.f51098c, str), false, false, false, false, C13449BR.elapsedTimeFormatted) : C15035c.m19041a(c15035c, null, false, C10060L.m14335r(C10060L.m14335r(c15035c.f51098c, str), ALL_DOWNLOADS_KEY), false, false, false, false, 115)));
    }
}
