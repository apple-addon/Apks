package p115F6;

import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.javanative.medialibrary.query.params.SVEntitiesQueryParams;
import com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams;
import com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.medialibrary.results.C10519f;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import p093E5.C1000b;
import p094E6.C1002a;
import p1000zh.InterfaceC25929o;
import p136G6.C1569h;
import p136G6.C1570i;
import p136G6.C1571j;
import p270Mh.C3750d;
import p270Mh.C3752f;
import p270Mh.C3753g;
import p280N6.InterfaceC3919g;
import p311Oh.C4507d;
import p311Oh.C4518o;
import p475Wh.C7482a;

/* JADX INFO: renamed from: F6.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1293c extends AbstractC1304n<AbstractC10525l> {

    /* JADX INFO: renamed from: f */
    public SVMediaLibrary.SVMediaLibraryPtr f3929f;

    /* JADX INFO: renamed from: g */
    public Map<MediaLibrary.EnumC10500e, InterfaceC3919g> f3930g;

    /* JADX INFO: renamed from: u */
    public static C3753g m2248u(SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr, Map map, C1002a c1002a, C10503a c10503a, C1000b c1000b) {
        C1293c c1293c = new C1293c(((AtomicInteger) c1000b.f3199a).getAndIncrement(), "c", c10503a);
        c1293c.f3929f = sVMediaLibraryPtr;
        c1293c.f3930g = map;
        C4518o c4518o = C7482a.f25397a;
        return new C3753g(new C3750d(new C3752f(c1293c.m32296l(new C4507d(AbstractC1304n.f3952e)), new C1570i(c1293c, c1002a)), new C1569h(c1293c, c1002a)), new C1571j(c1293c, c1002a));
    }

    @Override // p115F6.AbstractC1304n
    /* JADX INFO: renamed from: t */
    public final void mo2247t(InterfaceC25929o<? super AbstractC10525l> interfaceC25929o) {
        SVEntitiesQueryParams sVEntitiesQueryParams = new SVEntitiesQueryParams();
        LinkedList linkedList = new LinkedList();
        Map<MediaLibrary.EnumC10500e, InterfaceC3919g> map = this.f3930g;
        boolean z10 = false;
        for (MediaLibrary.EnumC10500e enumC10500e : map.keySet()) {
            InterfaceC3919g interfaceC3919g = map.get(enumC10500e);
            if (interfaceC3919g.mo5998a() && !z10) {
                z10 = true;
            }
            linkedList.add(interfaceC3919g.mo5988i());
            sVEntitiesQueryParams.add(enumC10500e.m15108e(), (SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr) linkedList.getLast());
        }
        SVQueryResultsNative.SVMediaLibraryQueryResultsPtr sVMediaLibraryQueryResultsPtrQueryEntitiesFromLibrary = this.f3929f.get().queryEntitiesFromLibrary(sVEntitiesQueryParams);
        sVMediaLibraryQueryResultsPtrQueryEntitiesFromLibrary.get().numOfItems();
        sVEntitiesQueryParams.deallocate();
        while (!linkedList.isEmpty()) {
            ((SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr) linkedList.removeLast()).deallocate();
        }
        m1455r(interfaceC25929o, C10519f.m15155o(sVMediaLibraryQueryResultsPtrQueryEntitiesFromLibrary, z10, Thread.currentThread().getName()), null);
    }
}
