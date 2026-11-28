package Bi;

import java.util.ServiceLoader;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f1447a = new a();

    @Override // p308oi.a
    public final Object invoke() {
        b.a aVar = b.a.f1449a;
        ServiceLoader serviceLoaderLoad = ServiceLoader.load(b.class, b.class.getClassLoader());
        kotlin.jvm.internal.l.d(serviceLoaderLoad);
        b bVar = (b) p042bi.v.c0(serviceLoaderLoad);
        if (bVar != null) {
            return bVar;
        }
        throw new IllegalStateException("No BuiltInsLoader implementation was found. Please ensure that the META-INF/services/ is not stripped from your application and that the Java virtual machine is not running under a security manager");
    }
}
