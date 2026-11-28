package D5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j implements D5.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f2670a;

    public /* synthetic */ j(java.lang.Object r1) {
            r0 = this;
            r0.f2670a = r1
            r0.<init>()
            return
    }

    @Override // D5.i
    public java.lang.String[] a() {
            r0 = this;
            java.lang.Object r0 = r0.f2670a
            org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface r0 = (org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface) r0
            java.lang.String[] r0 = r0.getSupportedFeatures()
            return r0
    }

    @Override // D5.i
    public org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface getWebkitToCompatConverter() {
            r1 = this;
            java.lang.Object r1 = r1.f2670a
            org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface r1 = (org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface) r1
            java.lang.reflect.InvocationHandler r1 = r1.getWebkitToCompatConverter()
            java.lang.Class<org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface> r0 = org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface.class
            java.lang.Object r1 = yk.a.a(r0, r1)
            org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface r1 = (org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface) r1
            return r1
    }
}
