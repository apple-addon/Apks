package com.apple.android.music.settings2.model;

import I.W;
import J3.C;
import J3.C1340h;
import Nj.C1699g;
import Nj.G;
import Nj.InterfaceC1721r0;
import Nj.Y;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import Qj.O;
import Qj.j0;
import Qj.x0;
import Qj.y0;
import Qj.z0;
import Sa.C2146u;
import Sa.C2147v;
import Sa.M;
import android.app.Application;
import android.content.Context;
import android.text.format.Formatter;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.C2916n;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.c0;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.N;
import com.apple.android.music.events.SnackBarEvent;
import com.apple.android.music.library.model.LibraryQueryHelper;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.model.ArtworkVariantType;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.extensions.DelegatingCollectionItemView;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.queue.LookupType;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.utils.P0;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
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
import p020ai.r;
import p042bi.D;
import p042bi.H;
import p042bi.L;
import p042bi.n;
import p042bi.s;
import p042bi.v;
import p042bi.x;
import p042bi.y;
import p042bi.z;
import p202ja.E0;
import p308oi.p;
import p522zh.m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 j2\u00020\u0001:\u0005klmnoB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\nJC\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u0016\u001a\u00020\u00152\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180\u00172\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\b0\u001a¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010\"\u001a\u00020\b2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001cH\u0002¢\u0006\u0004\b\"\u0010#J\u0010\u0010%\u001a\u00020$H\u0082@¢\u0006\u0004\b%\u0010&J6\u0010-\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020,0+0\u001c2\u0012\u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0(0'H\u0082@¢\u0006\u0004\b-\u0010.J\u0012\u0010/\u001a\u0004\u0018\u00010 H\u0082@¢\u0006\u0004\b/\u0010&J\u0017\u00100\u001a\u00020\u00182\u0006\u0010\u0010\u001a\u00020,H\u0002¢\u0006\u0004\b0\u00101J\u001f\u00103\u001a\u00020\u000f2\u0006\u00102\u001a\u00020\u00182\u0006\u0010\u0010\u001a\u00020,H\u0002¢\u0006\u0004\b3\u00104J\u0019\u00105\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0010\u001a\u00020,H\u0002¢\u0006\u0004\b5\u00101J\u0019\u00106\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0010\u001a\u00020,H\u0002¢\u0006\u0004\b6\u00101J\u0017\u00109\u001a\u00020\u000b2\u0006\u00108\u001a\u000207H\u0002¢\u0006\u0004\b9\u0010:J\u0017\u0010;\u001a\u0002072\u0006\u0010\u0010\u001a\u00020,H\u0002¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\bH\u0002¢\u0006\u0004\b=\u0010\nJ\u0017\u0010?\u001a\u00020>2\u0006\u0010\u0010\u001a\u00020,H\u0002¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\bH\u0002¢\u0006\u0004\bA\u0010\nJ\u000f\u0010B\u001a\u00020\bH\u0002¢\u0006\u0004\bB\u0010\nJ\u0017\u0010D\u001a\u00020\b2\u0006\u0010C\u001a\u000207H\u0002¢\u0006\u0004\bD\u0010ER\u0017\u0010G\u001a\u00020F8\u0006¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR\u0014\u0010L\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010N\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0019\u0010P\u001a\u0004\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010SR\u001a\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00150T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u001d\u0010X\u001a\b\u0012\u0004\u0012\u00020\u00150W8\u0006¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[R&\u0010\\\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180\u00170T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010VR)\u0010\u0019\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180\u00170W8\u0006¢\u0006\f\n\u0004\b\u0019\u0010Y\u001a\u0004\b]\u0010[R\u0018\u0010_\u001a\u0004\u0018\u00010^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\"\u0010a\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020,0\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0014\u0010d\u001a\u00020c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u0016\u0010f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010gR\u0014\u0010h\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bh\u0010i¨\u0006p"}, d2 = {"Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "Landroidx/lifecycle/SavedStateHandle;", "savedStateHandle", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V", "", "refresh", "()V", "", "isEditMode", "setEditMode", "(Z)V", "Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$b;", LookupType.ITEM, "isSelected", "setSelection", "(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$b;Z)V", "deleteSelected", "Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;", "currentState", "", "", "artworkUrls", "Lkotlin/Function1;", "onContainerClick", "", "Lcom/apple/android/music/settings2/model/b;", "getPreferenceItems", "(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;Ljava/util/Map;Loi/l;)Ljava/util/List;", "Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$e;", "sections", "onSectionsLoaded", "(Ljava/util/List;)V", "Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$d;", "querySections", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function0;", "Lzh/m;", "Lcom/apple/android/medialibrary/results/l;", "query", "Lkotlin/Pair;", "Lcom/apple/android/music/model/CollectionItemView;", "rowsOf", "(Loi/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "allDownloadsSection", "keyOf", "(Lcom/apple/android/music/model/CollectionItemView;)Ljava/lang/String;", "key", "toRow", "(Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$b;", "subtitleOf", "sizeTextOf", "", "contentType", "isContainerType", "(I)Z", "downloadCountOf", "(Lcom/apple/android/music/model/CollectionItemView;)I", "resolveArtwork", "Lcom/apple/android/music/model/ArtworkVariantType;", "artworkVariantOf", "(Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/model/ArtworkVariantType;", "selectAll", "clearSelection", "removedCount", "postRemovedSnackBar", "(I)V", "Lja/E0;", "settingsManager", "Lja/E0;", "getSettingsManager", "()Lja/E0;", "", "pageContentId", "J", "pageContentType", "I", "pageTitle", "Ljava/lang/String;", "getPageTitle", "()Ljava/lang/String;", "LQj/j0;", "_state", "LQj/j0;", "LQj/x0;", "state", "LQj/x0;", "getState", "()LQj/x0;", "_artworkUrls", "getArtworkUrls", "LNj/r0;", "artworkJob", "LNj/r0;", "itemsByKey", "Ljava/util/Map;", "Lcom/apple/android/music/library/model/LibraryQueryHelper;", "libraryQueryHelper", "Lcom/apple/android/music/library/model/LibraryQueryHelper;", "isLoading", "Z", "isMainPage", "()Z", "Companion", CarrierLinkQueryParameters.ADAM_ID, "b", "e", "c", "d", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DownloadedMusicViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private static final String ALL_DOWNLOADS_KEY = "all_downloads";
    private static final String DELETE_REASON = "deleteLocalFilesForSelectedItems";
    private static final String TAG = "DownloadedMusicViewModel";
    private final j0<Map<String, String>> _artworkUrls;
    private final j0<c> _state;
    private InterfaceC1721r0 artworkJob;
    private final x0<Map<String, String>> artworkUrls;
    private boolean isLoading;
    private Map<String, ? extends CollectionItemView> itemsByKey;
    private final LibraryQueryHelper libraryQueryHelper;
    private final long pageContentId;
    private final int pageContentType;
    private final String pageTitle;
    private final E0 settingsManager;
    private final x0<c> state;

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f49715a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f49716b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f49717c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f49718d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final M f49719e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f49720f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f49721g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f49722h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f49723i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final long f49724j;

        public b(String key, String str, String str2, String str3, M m10, int i10, boolean z10, int i11, long j10, int i12) {
            str2 = (i12 & 4) != 0 ? null : str2;
            m10 = (i12 & 16) != 0 ? null : m10;
            i10 = (i12 & 32) != 0 ? 0 : i10;
            z10 = (i12 & 64) != 0 ? false : z10;
            boolean z11 = (i12 & 128) == 0;
            i11 = (i12 & 256) != 0 ? 0 : i11;
            j10 = (i12 & 512) != 0 ? 0L : j10;
            kotlin.jvm.internal.l.g(key, "key");
            this.f49715a = key;
            this.f49716b = str;
            this.f49717c = str2;
            this.f49718d = str3;
            this.f49719e = m10;
            this.f49720f = i10;
            this.f49721g = z10;
            this.f49722h = z11;
            this.f49723i = i11;
            this.f49724j = j10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return kotlin.jvm.internal.l.c(this.f49715a, bVar.f49715a) && kotlin.jvm.internal.l.c(this.f49716b, bVar.f49716b) && kotlin.jvm.internal.l.c(this.f49717c, bVar.f49717c) && kotlin.jvm.internal.l.c(this.f49718d, bVar.f49718d) && kotlin.jvm.internal.l.c(this.f49719e, bVar.f49719e) && this.f49720f == bVar.f49720f && this.f49721g == bVar.f49721g && this.f49722h == bVar.f49722h && this.f49723i == bVar.f49723i && this.f49724j == bVar.f49724j;
        }

        public final int hashCode() {
            int iA = C.a(this.f49715a.hashCode() * 31, 31, this.f49716b);
            String str = this.f49717c;
            int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f49718d;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            M m10 = this.f49719e;
            return Long.hashCode(this.f49724j) + W.a(this.f49723i, F9.j.b(F9.j.b(W.a(this.f49720f, (iHashCode2 + (m10 != null ? m10.hashCode() : 0)) * 31, 31), 31, this.f49721g), 31, this.f49722h), 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("DownloadedItem(key=");
            sb2.append(this.f49715a);
            sb2.append(", title=");
            sb2.append(this.f49716b);
            sb2.append(", subtitle=");
            sb2.append(this.f49717c);
            sb2.append(", sizeText=");
            sb2.append(this.f49718d);
            sb2.append(", artwork=");
            sb2.append(this.f49719e);
            sb2.append(", downloadCount=");
            sb2.append(this.f49720f);
            sb2.append(", isContainer=");
            sb2.append(this.f49721g);
            sb2.append(", isAllDownloads=");
            sb2.append(this.f49722h);
            sb2.append(", childContentType=");
            sb2.append(this.f49723i);
            sb2.append(", childContentId=");
            return F9.k.b(this.f49724j, ")", sb2);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<e> f49725a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f49726b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Set<String> f49727c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f49728d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f49729e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f49730f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f49731g;

        public c() {
            this(0);
        }

        public static c a(c cVar, List list, boolean z10, Set set, boolean z11, boolean z12, boolean z13, boolean z14, int i10) {
            if ((i10 & 1) != 0) {
                list = cVar.f49725a;
            }
            List list2 = list;
            if ((i10 & 2) != 0) {
                z10 = cVar.f49726b;
            }
            boolean z15 = z10;
            if ((i10 & 4) != 0) {
                set = cVar.f49727c;
            }
            Set selectedKeys = set;
            if ((i10 & 8) != 0) {
                z11 = cVar.f49728d;
            }
            boolean z16 = z11;
            if ((i10 & 16) != 0) {
                z12 = cVar.f49729e;
            }
            boolean z17 = z12;
            if ((i10 & 32) != 0) {
                z13 = cVar.f49730f;
            }
            boolean z18 = z13;
            if ((i10 & 64) != 0) {
                z14 = cVar.f49731g;
            }
            cVar.getClass();
            kotlin.jvm.internal.l.g(selectedKeys, "selectedKeys");
            return new c(list2, z15, selectedKeys, z16, z17, z18, z14);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return kotlin.jvm.internal.l.c(this.f49725a, cVar.f49725a) && this.f49726b == cVar.f49726b && kotlin.jvm.internal.l.c(this.f49727c, cVar.f49727c) && this.f49728d == cVar.f49728d && this.f49729e == cVar.f49729e && this.f49730f == cVar.f49730f && this.f49731g == cVar.f49731g;
        }

        public final int hashCode() {
            List<e> list = this.f49725a;
            return Boolean.hashCode(this.f49731g) + F9.j.b(F9.j.b(F9.j.b((this.f49727c.hashCode() + F9.j.b((list == null ? 0 : list.hashCode()) * 31, 31, this.f49726b)) * 31, 31, this.f49728d), 31, this.f49729e), 31, this.f49730f);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("DownloadedMusicUiState(sections=");
            sb2.append(this.f49725a);
            sb2.append(", isEditMode=");
            sb2.append(this.f49726b);
            sb2.append(", selectedKeys=");
            sb2.append(this.f49727c);
            sb2.append(", isSelectAll=");
            sb2.append(this.f49728d);
            sb2.append(", isDeleting=");
            sb2.append(this.f49729e);
            sb2.append(", isEmptyDialogShown=");
            sb2.append(this.f49730f);
            sb2.append(", isFinished=");
            return C1340h.b(sb2, this.f49731g, ")");
        }

        public c(List<e> list, boolean z10, Set<String> set, boolean z11, boolean z12, boolean z13, boolean z14) {
            this.f49725a = list;
            this.f49726b = z10;
            this.f49727c = set;
            this.f49728d = z11;
            this.f49729e = z12;
            this.f49730f = z13;
            this.f49731g = z14;
        }

        public /* synthetic */ c(int i10) {
            this(null, false, z.f36260a, false, false, false, false);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<e> f49732a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Map<String, CollectionItemView> f49733b;

        public d() {
            this(0);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return kotlin.jvm.internal.l.c(this.f49732a, dVar.f49732a) && kotlin.jvm.internal.l.c(this.f49733b, dVar.f49733b);
        }

        public final int hashCode() {
            return this.f49733b.hashCode() + (this.f49732a.hashCode() * 31);
        }

        public final String toString() {
            return "QueryResult(sections=" + this.f49732a + ", libraryRows=" + this.f49733b + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public d(List<e> sections, Map<String, ? extends CollectionItemView> libraryRows) {
            kotlin.jvm.internal.l.g(sections, "sections");
            kotlin.jvm.internal.l.g(libraryRows, "libraryRows");
            this.f49732a = sections;
            this.f49733b = libraryRows;
        }

        public /* synthetic */ d(int i10) {
            this(x.f36258a, y.f36259a);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f49734a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List<b> f49735b;

        public e(String title, List<b> list) {
            kotlin.jvm.internal.l.g(title, "title");
            this.f49734a = title;
            this.f49735b = list;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return kotlin.jvm.internal.l.c(this.f49734a, eVar.f49734a) && kotlin.jvm.internal.l.c(this.f49735b, eVar.f49735b);
        }

        public final int hashCode() {
            return this.f49735b.hashCode() + (this.f49734a.hashCode() * 31);
        }

        public final String toString() {
            return "Section(title=" + this.f49734a + ", items=" + this.f49735b + ")";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.DownloadedMusicViewModel", f = "DownloadedMusicViewModel.kt", l = {325}, m = "allDownloadsSection")
    public static final class f extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public DownloadedMusicViewModel f49736a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f49737b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f49739d;

        public f(Continuation<? super f> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f49737b = obj;
            this.f49739d |= Integer.MIN_VALUE;
            return DownloadedMusicViewModel.this.allDownloadsSection(this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.DownloadedMusicViewModel$deleteSelected$2", f = "DownloadedMusicViewModel.kt", l = {562}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49740a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f49742c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ boolean f49743d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ ArrayList f49744e;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.settings2.model.DownloadedMusicViewModel$deleteSelected$2$didRun$1", f = "DownloadedMusicViewModel.kt", l = {571, 574}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p<G, Continuation<? super Boolean>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public Context f49745a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f49746b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ DownloadedMusicViewModel f49747c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ boolean f49748d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ ArrayList f49749e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(DownloadedMusicViewModel downloadedMusicViewModel, boolean z10, ArrayList arrayList, Continuation continuation) {
                super(2, continuation);
                this.f49747c = downloadedMusicViewModel;
                this.f49748d = z10;
                this.f49749e = arrayList;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f49747c, this.f49748d, this.f49749e, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super Boolean> continuation) {
                return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            /* JADX WARN: Code duplicated, block: B:33:0x0075 A[Catch: Exception -> 0x008d, CancellationException -> 0x0096, LOOP:0: B:31:0x006f->B:33:0x0075, LOOP_END, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x0096, Exception -> 0x008d, blocks: (B:7:0x0010, B:30:0x006b, B:31:0x006f, B:33:0x0075, B:12:0x001f, B:25:0x0052, B:19:0x003c, B:21:0x0040, B:26:0x0059), top: B:41:0x0008 }] */
            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                Context context;
                Context context2;
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f49746b;
                ArrayList<CollectionItemView> arrayList = this.f49749e;
                boolean z10 = true;
                try {
                    if (i10 == 0) {
                        r.b(obj);
                        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                        if (mediaLibraryD0 == null) {
                            String unused = DownloadedMusicViewModel.TAG;
                            return Boolean.FALSE;
                        }
                        Context applicationContext = this.f49747c.getApplication().getApplicationContext();
                        if (this.f49748d) {
                            m<SVMediaError> mVarW = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).W();
                            this.f49745a = applicationContext;
                            this.f49746b = 1;
                            if (P0.a(mVarW, this) != aVar) {
                                context2 = applicationContext;
                                kotlin.jvm.internal.l.d(context2);
                                p379s8.j.a(context2);
                            }
                        } else {
                            m mVarX = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).X(arrayList);
                            this.f49745a = applicationContext;
                            this.f49746b = 2;
                            if (P0.a(mVarX, this) != aVar) {
                                context = applicationContext;
                                for (CollectionItemView collectionItemView : arrayList) {
                                    kotlin.jvm.internal.l.d(context);
                                    p379s8.j.b(context, collectionItemView.getPersistentId(), collectionItemView.getContentType(), DownloadedMusicViewModel.DELETE_REASON, null);
                                }
                            }
                        }
                        return aVar;
                    }
                    if (i10 == 1) {
                        context2 = this.f49745a;
                        r.b(obj);
                        kotlin.jvm.internal.l.d(context2);
                        p379s8.j.a(context2);
                    } else {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Context context3 = this.f49745a;
                        r.b(obj);
                        context = context3;
                        while (r11.hasNext()) {
                            kotlin.jvm.internal.l.d(context);
                            p379s8.j.b(context, collectionItemView.getPersistentId(), collectionItemView.getContentType(), DownloadedMusicViewModel.DELETE_REASON, null);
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
        public g(int i10, boolean z10, ArrayList arrayList, Continuation continuation) {
            super(2, continuation);
            this.f49742c = i10;
            this.f49743d = z10;
            this.f49744e = arrayList;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DownloadedMusicViewModel.this.new g(this.f49742c, this.f49743d, this.f49744e, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((g) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object value;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f49740a;
            DownloadedMusicViewModel downloadedMusicViewModel = DownloadedMusicViewModel.this;
            if (i10 == 0) {
                r.b(obj);
                Xj.c cVar = Y.f13596a;
                Xj.b bVar = Xj.b.f26480b;
                a aVar2 = new a(downloadedMusicViewModel, this.f49743d, this.f49744e, null);
                this.f49740a = 1;
                obj = C1699g.f(bVar, aVar2, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            j0 j0Var = downloadedMusicViewModel._state;
            do {
                value = j0Var.getValue();
            } while (!j0Var.compareAndSet(value, c.a((c) value, null, false, z.f36260a, false, false, false, false, 97)));
            if (zBooleanValue) {
                downloadedMusicViewModel.postRemovedSnackBar(this.f49742c);
            }
            downloadedMusicViewModel.refresh();
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.DownloadedMusicViewModel", f = "DownloadedMusicViewModel.kt", l = {BR.isUberHeader, BR.isUsedInSwipingLists, BR.labelColor, BR.likeEnabled, BR.loaderMessage, BR.lyricsButtonOnClickListener, BR.maskShapeAppearanceOverlayResource}, m = "querySections")
    public static final class h extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f49750a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f49751b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public LinkedHashMap f49752c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public List f49753d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public /* synthetic */ Object f49754e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f49756g;

        public h(Continuation<? super h> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f49754e = obj;
            this.f49756g |= Integer.MIN_VALUE;
            return DownloadedMusicViewModel.this.querySections(this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.DownloadedMusicViewModel", f = "DownloadedMusicViewModel.kt", l = {255}, m = "querySections$addSection")
    public static final class i extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public DownloadedMusicViewModel f49757a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public List f49758b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public LinkedHashMap f49759c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f49760d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public /* synthetic */ Object f49761e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f49762f;

        public i() {
            throw null;
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f49761e = obj;
            this.f49762f |= Integer.MIN_VALUE;
            return DownloadedMusicViewModel.querySections$addSection(null, null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.DownloadedMusicViewModel$refresh$1", f = "DownloadedMusicViewModel.kt", l = {BR.inLibrary}, m = "invokeSuspend")
    public static final class j extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49763a;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.settings2.model.DownloadedMusicViewModel$refresh$1$queried$1", f = "DownloadedMusicViewModel.kt", l = {BR.inLibrary}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p<G, Continuation<? super d>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f49765a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ DownloadedMusicViewModel f49766b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(DownloadedMusicViewModel downloadedMusicViewModel, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f49766b = downloadedMusicViewModel;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f49766b, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super d> continuation) {
                return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) throws Exception {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f49765a;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                    return obj;
                }
                r.b(obj);
                this.f49765a = 1;
                Object objQuerySections = this.f49766b.querySections(this);
                return objQuerySections == aVar ? aVar : objQuerySections;
            }
        }

        public j(Continuation<? super j> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DownloadedMusicViewModel.this.new j(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((j) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f49763a;
            DownloadedMusicViewModel downloadedMusicViewModel = DownloadedMusicViewModel.this;
            try {
                try {
                    try {
                        if (i10 == 0) {
                            r.b(obj);
                            Xj.c cVar = Y.f13596a;
                            Xj.b bVar = Xj.b.f26480b;
                            a aVar2 = new a(downloadedMusicViewModel, null);
                            this.f49763a = 1;
                            obj = C1699g.f(bVar, aVar2, this);
                            if (obj == aVar) {
                                return aVar;
                            }
                        } else {
                            if (i10 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            r.b(obj);
                        }
                        d dVar = (d) obj;
                        downloadedMusicViewModel.itemsByKey = dVar.f49733b;
                        downloadedMusicViewModel.onSectionsLoaded(dVar.f49732a);
                        downloadedMusicViewModel.resolveArtwork();
                    } catch (CancellationException e10) {
                        throw e10;
                    }
                } catch (Exception unused) {
                    String unused2 = DownloadedMusicViewModel.TAG;
                    downloadedMusicViewModel.onSectionsLoaded(x.f36258a);
                }
                downloadedMusicViewModel.isLoading = false;
                return Unit.f62964a;
            } catch (Throwable th2) {
                downloadedMusicViewModel.isLoading = false;
                throw th2;
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.DownloadedMusicViewModel$resolveArtwork$2", f = "DownloadedMusicViewModel.kt", l = {471}, m = "invokeSuspend")
    public static final class k extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49767a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Map<String, CollectionItemView> f49768b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ DownloadedMusicViewModel f49769c;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ DownloadedMusicViewModel f49770a;

            public a(DownloadedMusicViewModel downloadedMusicViewModel) {
                this.f49770a = downloadedMusicViewModel;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                Object value;
                Pair pair = (Pair) obj;
                String str = (String) pair.component1();
                String str2 = (String) pair.component2();
                j0 j0Var = this.f49770a._artworkUrls;
                do {
                    value = j0Var.getValue();
                } while (!j0Var.compareAndSet(value, H.w((Map) value, new Pair(str, str2))));
                return Unit.f62964a;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b implements InterfaceC1832g<Pair<? extends String, ? extends String>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ InterfaceC1832g f49771a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ String f49772b;

            /* JADX INFO: compiled from: MusicApp */
            public static final class a<T> implements InterfaceC1833h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ InterfaceC1833h f49773a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ String f49774b;

                /* JADX INFO: renamed from: com.apple.android.music.settings2.model.DownloadedMusicViewModel$k$b$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: MusicApp */
                @p150gi.e(c = "com.apple.android.music.settings2.model.DownloadedMusicViewModel$resolveArtwork$2$invokeSuspend$lambda$3$$inlined$mapNotNull$1$2", f = "DownloadedMusicViewModel.kt", l = {53}, m = "emit")
                public static final class C0589a extends p150gi.c {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public /* synthetic */ Object f49775a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public int f49776b;

                    public C0589a(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // p150gi.a
                    public final Object invokeSuspend(Object obj) {
                        this.f49775a = obj;
                        this.f49776b |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(InterfaceC1833h interfaceC1833h, String str) {
                    this.f49773a = interfaceC1833h;
                    this.f49774b = str;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // Qj.InterfaceC1833h
                public final Object emit(Object obj, Continuation continuation) {
                    C0589a c0589a;
                    String str;
                    if (continuation instanceof C0589a) {
                        c0589a = (C0589a) continuation;
                        int i10 = c0589a.f49776b;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c0589a.f49776b = i10 - Integer.MIN_VALUE;
                        } else {
                            c0589a = new C0589a(continuation);
                        }
                    } else {
                        c0589a = new C0589a(continuation);
                    }
                    Object obj2 = c0589a.f49775a;
                    p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                    int i11 = c0589a.f49776b;
                    if (i11 == 0) {
                        r.b(obj2);
                        String[] strArr = (String[]) obj;
                        Pair pair = null;
                        if (strArr != null && (str = (String) n.S(strArr)) != null) {
                            if (str.length() <= 0) {
                                str = null;
                            }
                            if (str != null) {
                                pair = new Pair(this.f49774b, str);
                            }
                        }
                        if (pair != null) {
                            c0589a.f49776b = 1;
                            if (this.f49773a.emit(pair, c0589a) == aVar) {
                                return aVar;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        r.b(obj2);
                    }
                    return Unit.f62964a;
                }
            }

            public b(InterfaceC1832g interfaceC1832g, String str) {
                this.f49771a = interfaceC1832g;
                this.f49772b = str;
            }

            @Override // Qj.InterfaceC1832g
            public final Object collect(InterfaceC1833h<? super Pair<? extends String, ? extends String>> interfaceC1833h, Continuation continuation) {
                Object objCollect = this.f49771a.collect(new a(interfaceC1833h, this.f49772b), continuation);
                return objCollect == p129fi.a.COROUTINE_SUSPENDED ? objCollect : Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public k(Map<String, ? extends CollectionItemView> map, DownloadedMusicViewModel downloadedMusicViewModel, Continuation<? super k> continuation) {
            super(2, continuation);
            this.f49768b = map;
            this.f49769c = downloadedMusicViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new k(this.f49768b, this.f49769c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((k) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            DownloadedMusicViewModel downloadedMusicViewModel;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f49767a;
            if (i10 == 0) {
                r.b(obj);
                Map<String, CollectionItemView> map = this.f49768b;
                ArrayList arrayList = new ArrayList(map.size());
                Iterator<Map.Entry<String, CollectionItemView>> it = map.entrySet().iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    downloadedMusicViewModel = this.f49769c;
                    if (!zHasNext) {
                        break;
                    }
                    Map.Entry<String, CollectionItemView> next = it.next();
                    String key = next.getKey();
                    CollectionItemView value = next.getValue();
                    DelegatingCollectionItemView delegatingCollectionItemView = new DelegatingCollectionItemView(value, new MutableLiveData(), true);
                    N.INSTANCE.x(delegatingCollectionItemView, downloadedMusicViewModel.artworkVariantOf(value));
                    delegatingCollectionItemView.notifyInitialImageUrl();
                    arrayList.add(new b(C2916n.a(delegatingCollectionItemView.getLiveImageUrls()), key));
                }
                int i11 = O.f16010a;
                Rj.l lVar = new Rj.l(arrayList, p108ei.f.f57341a, -2, Pj.a.SUSPEND);
                a aVar2 = new a(downloadedMusicViewModel);
                this.f49767a = 1;
                if (lVar.collect(aVar2, this) == aVar) {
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
    @p150gi.e(c = "com.apple.android.music.settings2.model.DownloadedMusicViewModel", f = "DownloadedMusicViewModel.kt", l = {BR.nrPlayShareParticipants}, m = "rowsOf")
    public static final class l extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public DownloadedMusicViewModel f49778a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f49779b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f49781d;

        public l(Continuation<? super l> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f49779b = obj;
            this.f49781d |= Integer.MIN_VALUE;
            return DownloadedMusicViewModel.this.rowsOf(null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownloadedMusicViewModel(Application application, SavedStateHandle savedStateHandle) {
        super(application);
        kotlin.jvm.internal.l.g(application, "application");
        kotlin.jvm.internal.l.g(savedStateHandle, "savedStateHandle");
        this.settingsManager = ((AppleMusicApplication) application).e();
        Long l10 = (Long) savedStateHandle.a("medialibrary_pid");
        this.pageContentId = l10 != null ? l10.longValue() : 0L;
        Integer num = (Integer) savedStateHandle.a("intent_key_content_type");
        int i10 = 0;
        this.pageContentType = num != null ? num.intValue() : 0;
        this.pageTitle = (String) savedStateHandle.a("titleOfPage");
        y0 y0VarA = z0.a(new c(i10));
        this._state = y0VarA;
        this.state = Q0.f(y0VarA);
        y yVar = y.f36259a;
        y0 y0VarA2 = z0.a(yVar);
        this._artworkUrls = y0VarA2;
        this.artworkUrls = Q0.f(y0VarA2);
        this.itemsByKey = yVar;
        this.libraryQueryHelper = new LibraryQueryHelper(true, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object allDownloadsSection(Continuation<? super e> continuation) throws Exception {
        f fVar;
        DownloadedMusicViewModel downloadedMusicViewModel = this;
        if (continuation instanceof f) {
            fVar = (f) continuation;
            int i10 = fVar.f49739d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                fVar.f49739d = i10 - Integer.MIN_VALUE;
            } else {
                fVar = downloadedMusicViewModel.new f(continuation);
            }
        } else {
            fVar = downloadedMusicViewModel.new f(continuation);
        }
        Object objA = fVar.f49737b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = fVar.f49739d;
        if (i11 == 0) {
            r.b(objA);
            m<Long> allDownloadedSongsFileSize = downloadedMusicViewModel.libraryQueryHelper.getAllDownloadedSongsFileSize();
            fVar.f49736a = downloadedMusicViewModel;
            fVar.f49739d = 1;
            objA = P0.a(allDownloadedSongsFileSize, fVar);
            if (objA == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            downloadedMusicViewModel = fVar.f49736a;
            r.b(objA);
        }
        kotlin.jvm.internal.l.f(objA, "toSuspendable(...)");
        long jLongValue = ((Number) objA).longValue();
        if (jLongValue == 0) {
            return null;
        }
        Context applicationContext = downloadedMusicViewModel.getApplication().getApplicationContext();
        String string = applicationContext.getString(R.string.content_restriction_music_title);
        kotlin.jvm.internal.l.f(string, "getString(...)");
        String string2 = applicationContext.getString(R.string.downloaded_music_all_songs);
        kotlin.jvm.internal.l.f(string2, "getString(...)");
        return new e(string, Bd.c.l(new b(ALL_DOWNLOADS_KEY, string2, null, Formatter.formatFileSize(applicationContext, jLongValue * ((long) 1024)), null, 0, false, 0, 0L, 884)));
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
        c value;
        j0<c> j0Var = this._state;
        do {
            value = j0Var.getValue();
        } while (!j0Var.compareAndSet(value, c.a(value, null, false, z.f36260a, false, false, false, false, 115)));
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
    public static final Unit getPreferenceItems$lambda$27$lambda$26$lambda$24(p308oi.l lVar, b bVar) {
        lVar.invoke(bVar);
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$27$lambda$26$lambda$25(DownloadedMusicViewModel downloadedMusicViewModel, b bVar, boolean z10) {
        downloadedMusicViewModel.setSelection(bVar, z10);
        return Unit.f62964a;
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
    public final void onSectionsLoaded(List<e> sections) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = sections.iterator();
        while (it.hasNext()) {
            s.D(((e) it.next()).f49735b, arrayList);
        }
        ArrayList arrayList2 = new ArrayList(p042bi.p.A(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((b) it2.next()).f49715a);
        }
        Set setR0 = v.R0(arrayList2);
        j0<c> j0Var = this._state;
        while (true) {
            c value = j0Var.getValue();
            c cVar = value;
            Set set = setR0;
            Set setF0 = v.f0(cVar.f49727c, set);
            boolean z10 = false;
            if (cVar.f49728d && !setR0.isEmpty()) {
                if (!(set instanceof Collection) || !set.isEmpty()) {
                    Iterator it3 = set.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            if (!setF0.contains((String) it3.next())) {
                            }
                        }
                    }
                }
                z10 = true;
            }
            if (!z10) {
                setF0 = L.r(setF0, ALL_DOWNLOADS_KEY);
            }
            Set set2 = setF0;
            if (cVar.f49726b && !sections.isEmpty()) {
                z10 = true;
            }
            List<e> list = sections;
            if (j0Var.compareAndSet(value, c.a(cVar, list, z10, set2, z10, false, (sections.isEmpty() && isMainPage()) ? true : z10, sections.isEmpty() && !isMainPage(), 16))) {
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
        kotlin.jvm.internal.l.d(string);
        p248lh.b.b().f(new SnackBarEvent(string));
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
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object querySections(kotlin.coroutines.Continuation<? super com.apple.android.music.settings2.model.DownloadedMusicViewModel.d> r13) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 486
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.settings2.model.DownloadedMusicViewModel.querySections(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object querySections$addSection(DownloadedMusicViewModel downloadedMusicViewModel, List<e> list, LinkedHashMap<String, CollectionItemView> linkedHashMap, String str, p308oi.a<? extends m<com.apple.android.medialibrary.results.l>> aVar, Continuation<? super Unit> continuation) throws Exception {
        i iVar;
        if (continuation instanceof i) {
            iVar = (i) continuation;
            int i10 = iVar.f49762f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                iVar.f49762f = i10 - Integer.MIN_VALUE;
            } else {
                iVar = new i(continuation);
            }
        } else {
            iVar = new i(continuation);
        }
        Object objRowsOf = iVar.f49761e;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = iVar.f49762f;
        if (i11 == 0) {
            r.b(objRowsOf);
            iVar.f49757a = downloadedMusicViewModel;
            iVar.f49758b = list;
            iVar.f49759c = linkedHashMap;
            iVar.f49760d = str;
            iVar.f49762f = 1;
            objRowsOf = downloadedMusicViewModel.rowsOf(aVar, iVar);
            if (objRowsOf == aVar2) {
                return aVar2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = iVar.f49760d;
            linkedHashMap = iVar.f49759c;
            list = iVar.f49758b;
            downloadedMusicViewModel = iVar.f49757a;
            r.b(objRowsOf);
        }
        List list2 = (List) objRowsOf;
        if (list2.isEmpty()) {
            return Unit.f62964a;
        }
        List<Pair> list3 = list2;
        for (Pair pair : list3) {
            linkedHashMap.put((String) pair.component1(), (CollectionItemView) pair.component2());
        }
        List<e> list4 = list;
        ArrayList arrayList = new ArrayList(p042bi.p.A(list3, 10));
        for (Pair pair2 : list3) {
            arrayList.add(downloadedMusicViewModel.toRow((String) pair2.component1(), (CollectionItemView) pair2.component2()));
        }
        list4.add(new e(str, arrayList));
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m querySections$lambda$10(DownloadedMusicViewModel downloadedMusicViewModel) {
        m<com.apple.android.medialibrary.results.l> artistAlbums = downloadedMusicViewModel.libraryQueryHelper.getArtistAlbums(downloadedMusicViewModel.pageContentId);
        kotlin.jvm.internal.l.f(artistAlbums, "getArtistAlbums(...)");
        return artistAlbums;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m querySections$lambda$11(DownloadedMusicViewModel downloadedMusicViewModel) {
        m<com.apple.android.medialibrary.results.l> musicVideosForArtist = downloadedMusicViewModel.libraryQueryHelper.getMusicVideosForArtist(downloadedMusicViewModel.pageContentId, false);
        kotlin.jvm.internal.l.f(musicVideosForArtist, "getMusicVideosForArtist(...)");
        return musicVideosForArtist;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m querySections$lambda$12(DownloadedMusicViewModel downloadedMusicViewModel) {
        m<com.apple.android.medialibrary.results.l> downloadedSongsForAlbum = downloadedMusicViewModel.libraryQueryHelper.getDownloadedSongsForAlbum(downloadedMusicViewModel.pageContentId);
        kotlin.jvm.internal.l.f(downloadedSongsForAlbum, "getDownloadedSongsForAlbum(...)");
        return downloadedSongsForAlbum;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m querySections$lambda$7(DownloadedMusicViewModel downloadedMusicViewModel) {
        m<com.apple.android.medialibrary.results.l> allDownloadedEpisodes = downloadedMusicViewModel.libraryQueryHelper.getAllDownloadedEpisodes();
        kotlin.jvm.internal.l.f(allDownloadedEpisodes, "getAllDownloadedEpisodes(...)");
        return allDownloadedEpisodes;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m querySections$lambda$8(DownloadedMusicViewModel downloadedMusicViewModel) {
        m<com.apple.android.medialibrary.results.l> allDownloadedMovies = downloadedMusicViewModel.libraryQueryHelper.getAllDownloadedMovies();
        kotlin.jvm.internal.l.f(allDownloadedMovies, "getAllDownloadedMovies(...)");
        return allDownloadedMovies;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m querySections$lambda$9(DownloadedMusicViewModel downloadedMusicViewModel) {
        m<com.apple.android.medialibrary.results.l> allDownloadedArtists = downloadedMusicViewModel.libraryQueryHelper.getAllDownloadedArtists();
        kotlin.jvm.internal.l.f(allDownloadedArtists, "getAllDownloadedArtists(...)");
        return allDownloadedArtists;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resolveArtwork() {
        Map<String, String> value;
        LinkedHashMap linkedHashMap;
        InterfaceC1721r0 interfaceC1721r0 = this.artworkJob;
        if (interfaceC1721r0 != null) {
            interfaceC1721r0.a(null);
        }
        Map<String, ? extends CollectionItemView> map = this.itemsByKey;
        j0<Map<String, String>> j0Var = this._artworkUrls;
        do {
            value = j0Var.getValue();
            linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, String> entry : value.entrySet()) {
                if (map.keySet().contains(entry.getKey())) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
        } while (!j0Var.compareAndSet(value, linkedHashMap));
        if (map.isEmpty()) {
            return;
        }
        this.artworkJob = C1699g.c(c0.a(this), null, null, new k(map, this, null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object rowsOf(p308oi.a<? extends m<com.apple.android.medialibrary.results.l>> aVar, Continuation<? super List<? extends Pair<String, ? extends CollectionItemView>>> continuation) throws Exception {
        l lVar;
        if (continuation instanceof l) {
            lVar = (l) continuation;
            int i10 = lVar.f49781d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                lVar.f49781d = i10 - Integer.MIN_VALUE;
            } else {
                lVar = new l(continuation);
            }
        } else {
            lVar = new l(continuation);
        }
        Object objA = lVar.f49779b;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = lVar.f49781d;
        if (i11 == 0) {
            r.b(objA);
            m<com.apple.android.medialibrary.results.l> mVarInvoke = aVar.invoke();
            lVar.f49778a = this;
            lVar.f49781d = 1;
            objA = P0.a(mVarInvoke, lVar);
            if (objA == aVar2) {
                return aVar2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = lVar.f49778a;
            r.b(objA);
        }
        com.apple.android.medialibrary.results.l lVar2 = (com.apple.android.medialibrary.results.l) objA;
        try {
            p425ui.f fVarN = p425ui.j.n(0, lVar2.getItemCount());
            ArrayList arrayList = new ArrayList();
            Iterator<Integer> it = fVarN.iterator();
            while (((p425ui.e) it).f76981c) {
                CollectionItemView itemAtIndex = lVar2.getItemAtIndex(((D) it).a());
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
            lVar2.release();
        }
    }

    private final void selectAll() {
        c value;
        c cVar;
        ArrayList arrayList;
        j0<c> j0Var = this._state;
        do {
            value = j0Var.getValue();
            cVar = value;
            Iterable iterable = cVar.f49725a;
            if (iterable == null) {
                iterable = x.f36258a;
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                s.D(((e) it.next()).f49735b, arrayList2);
            }
            arrayList = new ArrayList(p042bi.p.A(arrayList2, 10));
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                arrayList.add(((b) it2.next()).f49715a);
            }
        } while (!j0Var.compareAndSet(value, c.a(cVar, null, false, v.R0(arrayList), true, false, false, false, 115)));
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

    private final b toRow(String key, CollectionItemView item) {
        boolean zIsContainerType = isContainerType(item.getContentType());
        String title = item.getTitle();
        if (title == null) {
            title = "";
        }
        return new b(key, title, subtitleOf(item), sizeTextOf(item), new M(null, item.getImageAspectRatio(), item.getContentType() == 6), downloadCountOf(item), zIsContainerType, zIsContainerType ? item.getContentType() : 0, zIsContainerType ? item.getPersistentId() : 0L, 128);
    }

    public final void deleteSelected() {
        Set<String> set;
        c value;
        c value2 = this._state.getValue();
        if (value2.f49727c.isEmpty() || value2.f49729e) {
            return;
        }
        Iterable iterable = value2.f49725a;
        if (iterable == null) {
            iterable = x.f36258a;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            s.D(((e) it.next()).f49735b, arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (true) {
            boolean zHasNext = it2.hasNext();
            set = value2.f49727c;
            if (!zHasNext) {
                break;
            }
            Object next = it2.next();
            if (set.contains(((b) next).f49715a)) {
                arrayList2.add(next);
            }
        }
        Iterator it3 = arrayList2.iterator();
        int i10 = 0;
        while (it3.hasNext()) {
            i10 += ((b) it3.next()).f49720f;
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator<T> it4 = set.iterator();
        while (it4.hasNext()) {
            CollectionItemView collectionItemView = this.itemsByKey.get((String) it4.next());
            if (collectionItemView != null) {
                arrayList3.add(collectionItemView);
            }
        }
        j0<c> j0Var = this._state;
        do {
            value = j0Var.getValue();
        } while (!j0Var.compareAndSet(value, c.a(value, null, false, null, false, true, false, false, 111)));
        C1699g.c(c0.a(this), null, null, new g(i10, value2.f49728d, arrayList3, null), 3);
    }

    public final x0<Map<String, String>> getArtworkUrls() {
        return this.artworkUrls;
    }

    public final String getPageTitle() {
        return this.pageTitle;
    }

    public final List<com.apple.android.music.settings2.model.b> getPreferenceItems(c currentState, Map<String, String> artworkUrls, p308oi.l<? super b, Unit> onContainerClick) {
        kotlin.jvm.internal.l.g(currentState, "currentState");
        kotlin.jvm.internal.l.g(artworkUrls, "artworkUrls");
        kotlin.jvm.internal.l.g(onContainerClick, "onContainerClick");
        Iterable iterable = currentState.f49725a;
        if (iterable == null) {
            iterable = x.f36258a;
        }
        Iterable<e> iterable2 = iterable;
        ArrayList arrayList = new ArrayList(p042bi.p.A(iterable2, 10));
        for (e eVar : iterable2) {
            String str = eVar.f49734a;
            List<b> list = eVar.f49735b;
            ArrayList arrayList2 = new ArrayList(p042bi.p.A(list, 10));
            for (b bVar : list) {
                M m10 = bVar.f49719e;
                String str2 = bVar.f49715a;
                M m11 = m10 != null ? new M(artworkUrls.get(str2), m10.f19219b, m10.f19220c) : null;
                String str3 = bVar.f49716b;
                boolean z10 = currentState.f49726b;
                arrayList2.add((z10 || !bVar.f49721g) ? new com.apple.android.music.settings2.model.b.AbstractC0601b.c(str3, bVar.f49717c, bVar.f49718d, m11, z10, currentState.f49727c.contains(str2), new C2147v(this, 0, bVar), 2) : new com.apple.android.music.settings2.model.b.AbstractC0601b.C0602b(str3, bVar.f49717c, false, bVar.f49718d, m11, new C2146u(onContainerClick, 0, bVar), 330));
            }
            arrayList.add(new com.apple.android.music.settings2.model.b.a(str, arrayList2, null, 58));
        }
        return arrayList;
    }

    public final E0 getSettingsManager() {
        return this.settingsManager;
    }

    public final x0<c> getState() {
        return this.state;
    }

    public final void refresh() {
        if (this.isLoading || this._state.getValue().f49729e) {
            return;
        }
        this.isLoading = true;
        C1699g.c(c0.a(this), null, null, new j(null), 3);
    }

    public final void setEditMode(boolean isEditMode) {
        j0<c> j0Var = this._state;
        while (true) {
            c value = j0Var.getValue();
            c cVar = value;
            boolean z10 = isEditMode;
            if (j0Var.compareAndSet(value, c.a(cVar, null, z10, isEditMode ? cVar.f49727c : z.f36260a, isEditMode && cVar.f49728d, false, false, false, 113))) {
                return;
            } else {
                isEditMode = z10;
            }
        }
    }

    public final void setSelection(b item, boolean isSelected) {
        c value;
        c cVar;
        String str;
        kotlin.jvm.internal.l.g(item, "item");
        if (item.f49722h) {
            if (isSelected) {
                selectAll();
                return;
            } else {
                clearSelection();
                return;
            }
        }
        j0<c> j0Var = this._state;
        do {
            value = j0Var.getValue();
            cVar = value;
            str = item.f49715a;
        } while (!j0Var.compareAndSet(value, isSelected ? c.a(cVar, null, false, L.v(cVar.f49727c, str), false, false, false, false, BR.elapsedTimeFormatted) : c.a(cVar, null, false, L.r(L.r(cVar.f49727c, str), ALL_DOWNLOADS_KEY), false, false, false, false, 115)));
    }
}
