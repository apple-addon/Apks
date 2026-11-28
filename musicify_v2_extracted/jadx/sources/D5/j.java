package D5;

import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f2670a;

    public /* synthetic */ j(Object obj) {
        this.f2670a = obj;
    }

    @Override // D5.i
    public String[] a() {
        return ((WebViewProviderFactoryBoundaryInterface) this.f2670a).getSupportedFeatures();
    }

    @Override // D5.i
    public WebkitToCompatConverterBoundaryInterface getWebkitToCompatConverter() {
        return (WebkitToCompatConverterBoundaryInterface) yk.a.a(WebkitToCompatConverterBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.f2670a).getWebkitToCompatConverter());
    }
}
