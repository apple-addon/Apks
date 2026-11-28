package p503yi;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.l;
import p146ge.o;

/* JADX INFO: renamed from: yi.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6934g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f85737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final o f85738b;

    static {
        C6929b c6929b = C6929b.f85716a;
        int i10 = C6928a.f85703a;
        f85737a = new o(c6929b);
        f85738b = new o(C6930c.f85717a);
        new o(C6931d.f85720a);
        new o(C6932e.f85724a);
        new o(C6933f.f85731a);
    }

    public static final <T> C6951y<T> a(Class<T> jClass) {
        Object objPutIfAbsent;
        l.g(jClass, "jClass");
        o oVar = f85737a;
        oVar.getClass();
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) oVar.f58793b;
        Object objInvoke = concurrentHashMap.get(jClass);
        if (objInvoke == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(jClass, (objInvoke = ((p308oi.l) oVar.f58792a).invoke(jClass)))) != null) {
            objInvoke = objPutIfAbsent;
        }
        l.e(objInvoke, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<T of kotlin.reflect.jvm.internal.CachesKt.getOrCreateKotlinClass>");
        return (C6951y) objInvoke;
    }
}
