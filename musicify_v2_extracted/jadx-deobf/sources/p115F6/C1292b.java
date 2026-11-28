package p115F6;

import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams;
import p1000zh.InterfaceC25929o;
import p280N6.InterfaceC3919g;

/* JADX INFO: renamed from: F6.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1292b extends AbstractC1304n<Boolean> {

    /* JADX INFO: renamed from: f */
    public InterfaceC3919g f3927f;

    /* JADX INFO: renamed from: g */
    public SVMediaLibrary.SVMediaLibraryPtr f3928g;

    @Override // p115F6.AbstractC1304n
    /* JADX INFO: renamed from: t */
    public final void mo2247t(InterfaceC25929o<? super Boolean> interfaceC25929o) {
        SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtrMo5988i = this.f3927f.mo5988i();
        Boolean boolValueOf = Boolean.valueOf(this.f3928g.get().isEmpty(sVMediaLibraryQueryParamsPtrMo5988i));
        sVMediaLibraryQueryParamsPtrMo5988i.deallocate();
        m1455r(interfaceC25929o, boolValueOf, null);
    }
}
