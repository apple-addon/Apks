package I6;

import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaChangeRequestResult;
import com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative;
import com.apple.android.mediaservices.javanative.common.Int64Vector;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class F extends V<com.apple.android.medialibrary.results.c> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static ArrayList f7228g;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SVPlaylistSessionNative.SVPlaylistSessionSRef f7229f;

    public F(SVPlaylistSessionNative.SVPlaylistSessionSRef sVPlaylistSessionSRef, com.apple.android.medialibrary.library.a aVar, int i10, ArrayList arrayList) {
        super(i10, "F", aVar);
        this.f7229f = sVPlaylistSessionSRef;
        f7228g = arrayList;
    }

    @Override // I6.V
    public final void u(p522zh.o<? super com.apple.android.medialibrary.results.c> oVar) {
        ArrayList arrayList = f7228g;
        if (arrayList == null) {
            kotlin.jvm.internal.l.m("playlistItemPersistentIdsToSaveList");
            throw null;
        }
        boolean zIsEmpty = arrayList.isEmpty();
        SVPlaylistSessionNative.SVPlaylistSessionSRef sVPlaylistSessionSRef = this.f7229f;
        if (!zIsEmpty) {
            ArrayList arrayList2 = f7228g;
            if (arrayList2 == null) {
                kotlin.jvm.internal.l.m("playlistItemPersistentIdsToSaveList");
                throw null;
            }
            sVPlaylistSessionSRef.get().setIdsToAdd(new Int64Vector.Int64VectorNative(arrayList2), true);
        }
        System.currentTimeMillis();
        MediaChangeRequestResult.ChangeRequestResult changeRequestResultSave = sVPlaylistSessionSRef.get().save();
        System.currentTimeMillis();
        Thread.currentThread().getName();
        r(oVar, new com.apple.android.medialibrary.results.c(changeRequestResultSave), null);
    }
}
