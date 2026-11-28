package p115F6;

import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams;
import p1000zh.InterfaceC25929o;
import p280N6.C3918f;

/* JADX INFO: renamed from: F6.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1302l extends AbstractC1304n<Long> {

    /* JADX INFO: renamed from: f */
    public C3918f f3949f;

    /* JADX INFO: renamed from: g */
    public SVMediaLibrary.SVMediaLibraryPtr f3950g;

    @Override // p115F6.AbstractC1304n
    /* JADX INFO: renamed from: t */
    public final void mo2247t(InterfaceC25929o<? super Long> interfaceC25929o) {
        C3918f c3918f = this.f3949f;
        SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtrMo5988i = c3918f.mo5988i();
        Long lValueOf = Long.valueOf(this.f3950g.get().queryTotalDownloadedSpace(c3918f.mo5988i()));
        sVMediaLibraryQueryParamsPtrMo5988i.deallocate();
        m1455r(interfaceC25929o, lValueOf, null);
    }
}
