package p071D5;

import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;
import p982yk.C25503a;

/* JADX INFO: renamed from: D5.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0793j implements InterfaceC0792i {

    /* JADX INFO: renamed from: a */
    public final Object f2672a;

    public /* synthetic */ C0793j(Object obj) {
        this.f2672a = obj;
    }

    @Override // p071D5.InterfaceC0792i
    /* JADX INFO: renamed from: a */
    public String[] mo1450a() {
        return ((WebViewProviderFactoryBoundaryInterface) this.f2672a).getSupportedFeatures();
    }

    @Override // p071D5.InterfaceC0792i
    public WebkitToCompatConverterBoundaryInterface getWebkitToCompatConverter() {
        return (WebkitToCompatConverterBoundaryInterface) C25503a.m31639a(WebkitToCompatConverterBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.f2672a).getWebkitToCompatConverter());
    }
}
