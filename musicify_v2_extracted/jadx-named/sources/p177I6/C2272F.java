package p177I6;

import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaChangeRequestResult;
import com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.results.C10516c;
import com.apple.android.mediaservices.javanative.common.Int64Vector;
import java.util.ArrayList;
import kotlin.jvm.internal.C19981l;
import p1000zh.InterfaceC25929o;

/* JADX INFO: renamed from: I6.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2272F extends AbstractC2287V<C10516c> {

    /* JADX INFO: renamed from: g */
    public static ArrayList f7302g;

    /* JADX INFO: renamed from: f */
    public final SVPlaylistSessionNative.SVPlaylistSessionSRef f7303f;

    public C2272F(SVPlaylistSessionNative.SVPlaylistSessionSRef sVPlaylistSessionSRef, C10503a c10503a, int i10, ArrayList arrayList) {
        super(i10, "F", c10503a);
        this.f7303f = sVPlaylistSessionSRef;
        f7302g = arrayList;
    }

    @Override // p177I6.AbstractC2287V
    /* JADX INFO: renamed from: u */
    public final void mo3634u(InterfaceC25929o<? super C10516c> interfaceC25929o) {
        ArrayList arrayList = f7302g;
        if (arrayList == null) {
            C19981l.m26531m("playlistItemPersistentIdsToSaveList");
            throw null;
        }
        boolean zIsEmpty = arrayList.isEmpty();
        SVPlaylistSessionNative.SVPlaylistSessionSRef sVPlaylistSessionSRef = this.f7303f;
        if (!zIsEmpty) {
            ArrayList arrayList2 = f7302g;
            if (arrayList2 == null) {
                C19981l.m26531m("playlistItemPersistentIdsToSaveList");
                throw null;
            }
            sVPlaylistSessionSRef.get().setIdsToAdd(new Int64Vector.Int64VectorNative(arrayList2), true);
        }
        System.currentTimeMillis();
        MediaChangeRequestResult.ChangeRequestResult changeRequestResultSave = sVPlaylistSessionSRef.get().save();
        System.currentTimeMillis();
        Thread.currentThread().getName();
        m1455r(interfaceC25929o, new C10516c(changeRequestResultSave), null);
    }
}
