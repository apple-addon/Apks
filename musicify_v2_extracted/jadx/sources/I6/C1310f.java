package I6;

import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo;
import com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.model.CollectionItemView;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: I6.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1310f extends V<SVMediaError> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f7292k = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SVMediaLibrary.SVMediaLibraryPtr f7293f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final M6.d f7294g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f7295h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List<CollectionItemView> f7296i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f7297j;

    public C1310f(SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr, M6.d dVar, List list, G6.g gVar, int i10, String str) {
        super(i10, "f", gVar);
        this.f7293f = sVMediaLibraryPtr;
        this.f7294g = dVar;
        this.f7295h = true;
        this.f7296i = list;
        this.f7297j = str;
    }

    @Override // I6.V
    public final void u(p522zh.o<? super SVMediaError> oVar) {
        List<CollectionItemView> list = this.f7296i;
        int size = list.size();
        LookupItem.LookupItemPtr[] lookupItemPtrArr = new LookupItem.LookupItemPtr[size];
        Iterator<CollectionItemView> it = list.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            lookupItemPtrArr[i10] = com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.a.a(it.next());
            i10++;
        }
        LookupItem.LookupItemPtrVector lookupItemPtrVector = new LookupItem.LookupItemPtrVector((LookupItem.LookupItemPtr[]) Arrays.copyOf(lookupItemPtrArr, size));
        SVMediaLibrary.SVMediaLibraryNative sVMediaLibraryNative = this.f7293f.get();
        SVItemInfo.SVItemInfoNativePtr sVItemInfoNativePtr = this.f7294g.f12307a;
        String str = this.f7297j;
        if (str == null) {
            str = "";
        }
        MediaErr.MediaError mediaErrorAddItemsToPlaylist = sVMediaLibraryNative.addItemsToPlaylist(sVItemInfoNativePtr, lookupItemPtrVector, str, this.f7295h);
        SVMediaError sVMediaError = new SVMediaError(mediaErrorAddItemsToPlaylist.errorCode());
        mediaErrorAddItemsToPlaylist.deallocate();
        r(oVar, sVMediaError, null);
    }
}
