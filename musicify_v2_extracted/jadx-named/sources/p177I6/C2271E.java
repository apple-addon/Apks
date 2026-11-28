package p177I6;

import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaChangeRequestResult;
import com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative;
import com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.C10492a;
import com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.results.C10516c;
import com.apple.android.mediaservices.javanative.common.Int64Vector;
import com.apple.android.music.model.CollectionItemView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p1000zh.InterfaceC25929o;

/* JADX INFO: renamed from: I6.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2271E extends AbstractC2287V<C10516c> {

    /* JADX INFO: renamed from: g */
    public static List<? extends CollectionItemView> f7299g;

    /* JADX INFO: renamed from: h */
    public static List<Long> f7300h;

    /* JADX INFO: renamed from: f */
    public final SVPlaylistSessionNative.SVPlaylistSessionSRef f7301f;

    public C2271E(SVPlaylistSessionNative.SVPlaylistSessionSRef sVPlaylistSessionSRef, C10503a c10503a, int i10, List list, List list2) {
        super(i10, "E", c10503a);
        this.f7301f = sVPlaylistSessionSRef;
        f7299g = list2;
        f7300h = list;
    }

    @Override // p177I6.AbstractC2287V
    /* JADX INFO: renamed from: u */
    public final void mo3634u(InterfaceC25929o<? super C10516c> interfaceC25929o) {
        LookupItem.LookupItemPtr lookupItemPtrM15057a;
        List<Long> list = f7300h;
        if (list == null) {
            C19981l.m26531m("playlistItemPersistentIdsToSaveList");
            throw null;
        }
        boolean zIsEmpty = list.isEmpty();
        SVPlaylistSessionNative.SVPlaylistSessionSRef sVPlaylistSessionSRef = this.f7301f;
        if (zIsEmpty) {
            List<? extends CollectionItemView> list2 = f7299g;
            if (list2 == null) {
                C19981l.m26531m("playlistItemsToSaveList");
                throw null;
            }
            list2.size();
            ArrayList arrayList = new ArrayList();
            List<? extends CollectionItemView> list3 = f7299g;
            if (list3 == null) {
                C19981l.m26531m("playlistItemsToSaveList");
                throw null;
            }
            for (CollectionItemView collectionItemView : list3) {
                if (collectionItemView != null && (lookupItemPtrM15057a = C10492a.m15057a(collectionItemView)) != null) {
                    arrayList.add(lookupItemPtrM15057a);
                }
            }
            LookupItem.LookupItemPtr[] lookupItemPtrArr = (LookupItem.LookupItemPtr[]) arrayList.toArray(new LookupItem.LookupItemPtr[0]);
            LookupItem.LookupItemPtrVector lookupItemPtrVector = new LookupItem.LookupItemPtrVector((LookupItem.LookupItemPtr[]) Arrays.copyOf(lookupItemPtrArr, lookupItemPtrArr.length));
            sVPlaylistSessionSRef.get().setItemsToSave(lookupItemPtrVector);
            lookupItemPtrVector.deallocate();
            Iterator it = arrayList.iterator();
            C19981l.m26524f(it, "iterator(...)");
            while (it.hasNext()) {
                ((LookupItem.LookupItemPtr) it.next()).deallocate();
            }
        } else {
            List<Long> list4 = f7300h;
            if (list4 == null) {
                C19981l.m26531m("playlistItemPersistentIdsToSaveList");
                throw null;
            }
            sVPlaylistSessionSRef.get().setIdsToAdd(new Int64Vector.Int64VectorNative(list4), true);
        }
        System.currentTimeMillis();
        MediaChangeRequestResult.ChangeRequestResult changeRequestResultSave = sVPlaylistSessionSRef.get().save();
        System.currentTimeMillis();
        Thread.currentThread().getName();
        m1455r(interfaceC25929o, new C10516c(changeRequestResultSave), null);
    }
}
