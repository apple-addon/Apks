package p115F6;

import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.medialibrary.results.C10522i;
import p1000zh.InterfaceC25929o;
import p177I6.C2289b;

/* JADX INFO: renamed from: F6.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1295e extends AbstractC1304n<AbstractC10525l> {

    /* JADX INFO: renamed from: g */
    public static final String f3933g = C2289b.class.getSimpleName();

    /* JADX INFO: renamed from: f */
    public SVMediaLibrary.SVMediaLibraryPtr f3934f;

    @Override // p115F6.AbstractC1304n
    /* JADX INFO: renamed from: t */
    public final void mo2247t(InterfaceC25929o<? super AbstractC10525l> interfaceC25929o) {
        SVQueryResultsNative.SVMediaLibraryQueryResultsPtr sVMediaLibraryQueryResultsPtrQueryItemsFromHistoryPlaylist = this.f3934f.get().queryItemsFromHistoryPlaylist();
        sVMediaLibraryQueryResultsPtrQueryItemsFromHistoryPlaylist.get().numOfItems();
        C10522i c10522iM15158o = C10522i.m15158o(sVMediaLibraryQueryResultsPtrQueryItemsFromHistoryPlaylist, false, Thread.currentThread().getName());
        m1455r(interfaceC25929o, c10522iM15158o, new RunnableC1294d(c10522iM15158o, 0));
    }
}
