package p040Bi;

import bi.C10083v;
import java.util.ServiceLoader;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: Bi.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0410a implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public static final C0410a f1435a = new C0410a();

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        InterfaceC0411b.a aVar = InterfaceC0411b.a.f1437a;
        ServiceLoader serviceLoaderLoad = ServiceLoader.load(InterfaceC0411b.class, InterfaceC0411b.class.getClassLoader());
        C19981l.m26522d(serviceLoaderLoad);
        InterfaceC0411b interfaceC0411b = (InterfaceC0411b) C10083v.m14447c0(serviceLoaderLoad);
        if (interfaceC0411b != null) {
            return interfaceC0411b;
        }
        throw new IllegalStateException("No BuiltInsLoader implementation was found. Please ensure that the META-INF/services/ is not stripped from your application and that the Java virtual machine is not running under a security manager");
    }
}
