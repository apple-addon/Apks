package com.apple.android.medialibrary.javanative.medialibrary.callbacks;

import com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.medialibrary.results.C10514a;
import com.apple.android.medialibrary.results.C10515b;
import com.apple.android.medialibrary.results.C10518e;
import com.apple.android.medialibrary.results.C10520g;
import com.apple.android.medialibrary.results.C10522i;
import com.apple.android.medialibrary.results.C10524k;
import java.lang.ref.WeakReference;
import org.bytedeco.javacpp.FunctionPointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Platform;
import p1000zh.InterfaceC25925k;
import p321P6.C4583a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(link = {"androidappmusic"})
public class SearchSessionCallback extends FunctionPointer {
    private static final String TAG = "SearchSessionCallback";
    private WeakReference<InterfaceC25925k<? super C4583a>> weakSubscriber;

    public SearchSessionCallback(InterfaceC25925k<? super C4583a> interfaceC25925k) {
        allocate();
        this.weakSubscriber = new WeakReference<>(interfaceC25925k);
    }

    private native void allocate();

    public void call(@ByRef @Const int i10, @ByVal SVQueryResultsNative.SVMediaLibraryQueryResultsPtr sVMediaLibraryQueryResultsPtr, boolean z10) {
        AbstractC10525l abstractC10525lM15150o;
        String str = TAG;
        InterfaceC25925k<? super C4583a> interfaceC25925k = this.weakSubscriber.get();
        if (interfaceC25925k != null) {
            int iResultsType = sVMediaLibraryQueryResultsPtr.get().resultsType();
            if (iResultsType == AbstractC10525l.a.ITEMS.m15168a()) {
                abstractC10525lM15150o = C10522i.m15158o(sVMediaLibraryQueryResultsPtr, false, str);
            } else if (iResultsType == AbstractC10525l.a.ALBUMS.m15168a()) {
                abstractC10525lM15150o = C10514a.m15148o(sVMediaLibraryQueryResultsPtr, false, str);
            } else if (iResultsType == AbstractC10525l.a.ARTISTS.m15168a() || iResultsType == AbstractC10525l.a.ITEM_ARTIST.m15168a()) {
                abstractC10525lM15150o = C10515b.m15150o(sVMediaLibraryQueryResultsPtr, false, str);
            } else if (iResultsType == AbstractC10525l.a.PLAYLISTS.m15168a()) {
                abstractC10525lM15150o = C10524k.m15159o(sVMediaLibraryQueryResultsPtr, false, str);
            } else if (iResultsType == AbstractC10525l.a.GENRES.m15168a()) {
                abstractC10525lM15150o = C10520g.m15156o(sVMediaLibraryQueryResultsPtr, false, str);
            } else {
                abstractC10525lM15150o = iResultsType == AbstractC10525l.a.COMPOSERS.m15168a() ? C10518e.m15154o(sVMediaLibraryQueryResultsPtr, false, str) : null;
            }
            C4583a c4583a = new C4583a();
            c4583a.f15500a = abstractC10525lM15150o;
            interfaceC25925k.mo1744c(c4583a);
        }
    }
}
