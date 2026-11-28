package p115F6;

import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.javanative.medialibrary.query.ItemInfoVector;
import com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams;
import com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.medialibrary.results.C10514a;
import com.apple.android.medialibrary.results.C10515b;
import com.apple.android.medialibrary.results.C10518e;
import com.apple.android.medialibrary.results.C10520g;
import com.apple.android.medialibrary.results.C10522i;
import com.apple.android.medialibrary.results.C10524k;
import java.util.List;
import java.util.Objects;
import p006A6.C0076b;
import p017Ah.InterfaceC0136b;
import p1000zh.InterfaceC25929o;
import p259M6.C3651d;
import p280N6.InterfaceC3919g;

/* JADX INFO: renamed from: F6.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1301k extends AbstractC1304n<AbstractC10525l> {

    /* JADX INFO: renamed from: f */
    public SVMediaLibrary.SVMediaLibraryPtr f3946f;

    /* JADX INFO: renamed from: g */
    public List<C3651d> f3947g;

    /* JADX INFO: renamed from: h */
    public InterfaceC3919g f3948h;

    @Override // p115F6.AbstractC1304n
    /* JADX INFO: renamed from: t */
    public final void mo2247t(InterfaceC25929o<? super AbstractC10525l> interfaceC25929o) {
        SVQueryResultsNative.SVMediaLibraryQueryResultsPtr sVMediaLibraryQueryResultsPtrQueryEntitiesMetadata;
        boolean zMo5998a;
        Object objM15154o;
        List<C3651d> list = this.f3947g;
        ItemInfoVector.ItemInfoVectorNative itemInfoVectorNative = new ItemInfoVector.ItemInfoVectorNative();
        for (C3651d c3651d : list) {
            if (c3651d != null) {
                c3651d.toString();
                itemInfoVectorNative.pushBack(c3651d.f12459a);
            }
        }
        SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr = this.f3946f;
        InterfaceC3919g interfaceC3919g = this.f3948h;
        if (interfaceC3919g != null) {
            zMo5998a = interfaceC3919g.mo5998a();
            SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtrMo5988i = interfaceC3919g.mo5988i();
            sVMediaLibraryQueryResultsPtrQueryEntitiesMetadata = sVMediaLibraryPtr.get().queryEntitiesMetadata(itemInfoVectorNative, sVMediaLibraryQueryParamsPtrMo5988i);
            sVMediaLibraryQueryParamsPtrMo5988i.deallocate();
        } else {
            sVMediaLibraryQueryResultsPtrQueryEntitiesMetadata = sVMediaLibraryPtr.get().queryEntitiesMetadata(itemInfoVectorNative);
            zMo5998a = false;
        }
        itemInfoVectorNative.deallocate();
        if (sVMediaLibraryQueryResultsPtrQueryEntitiesMetadata == null || sVMediaLibraryQueryResultsPtrQueryEntitiesMetadata.get() == null) {
            list.size();
            InterfaceC0136b interfaceC0136b = this.f3954d;
            if (interfaceC0136b == null || interfaceC0136b.mo318e()) {
                return;
            }
            interfaceC25929o.onError(new C0076b("native query returned null result"));
            return;
        }
        int iResultsType = sVMediaLibraryQueryResultsPtrQueryEntitiesMetadata.get().resultsType();
        String str = Thread.currentThread().getName() + " QueryEntityMetadata";
        if (AbstractC10525l.a.ITEMS.m15168a() == iResultsType) {
            objM15154o = C10522i.m15158o(sVMediaLibraryQueryResultsPtrQueryEntitiesMetadata, zMo5998a, str);
        } else if (AbstractC10525l.a.ALBUMS.m15168a() == iResultsType) {
            objM15154o = C10514a.m15148o(sVMediaLibraryQueryResultsPtrQueryEntitiesMetadata, zMo5998a, str);
        } else if (AbstractC10525l.a.ARTISTS.m15168a() == iResultsType) {
            objM15154o = C10515b.m15150o(sVMediaLibraryQueryResultsPtrQueryEntitiesMetadata, zMo5998a, str);
        } else if (AbstractC10525l.a.PLAYLISTS.m15168a() == iResultsType) {
            objM15154o = C10524k.m15159o(sVMediaLibraryQueryResultsPtrQueryEntitiesMetadata, zMo5998a, str);
        } else if (AbstractC10525l.a.GENRES.m15168a() == iResultsType) {
            objM15154o = C10520g.m15156o(sVMediaLibraryQueryResultsPtrQueryEntitiesMetadata, zMo5998a, str);
        } else {
            objM15154o = AbstractC10525l.a.COMPOSERS.m15168a() == iResultsType ? C10518e.m15154o(sVMediaLibraryQueryResultsPtrQueryEntitiesMetadata, zMo5998a, str) : null;
        }
        Objects.requireNonNull(objM15154o);
        m1455r(interfaceC25929o, objM15154o, new RunnableC1296f(objM15154o, 0));
    }
}
