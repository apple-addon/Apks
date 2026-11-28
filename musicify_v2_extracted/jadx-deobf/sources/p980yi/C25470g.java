package p980yi;

import ge.C18745o;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: yi.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25470g {

    /* JADX INFO: renamed from: a */
    public static final C18745o f87640a;

    /* JADX INFO: renamed from: b */
    public static final C18745o f87641b;

    static {
        C25460b c25460b = C25460b.f87619a;
        int i10 = C25458a.f87605a;
        f87640a = new C18745o(c25460b);
        f87641b = new C18745o(C25462c.f87620a);
        new C18745o(C25464d.f87623a);
        new C18745o(C25466e.f87627a);
        new C18745o(C25468f.f87634a);
    }

    /* JADX INFO: renamed from: a */
    public static final <T> C25499y<T> m31606a(Class<T> jClass) {
        Object objPutIfAbsent;
        C19981l.m26525g(jClass, "jClass");
        C18745o c18745o = f87640a;
        c18745o.getClass();
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) c18745o.f60351b;
        Object objInvoke = concurrentHashMap.get(jClass);
        if (objInvoke == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(jClass, (objInvoke = ((InterfaceC21233l) c18745o.f60350a).invoke(jClass)))) != null) {
            objInvoke = objPutIfAbsent;
        }
        C19981l.m26523e(objInvoke, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<T of kotlin.reflect.jvm.internal.CachesKt.getOrCreateKotlinClass>");
        return (C25499y) objInvoke;
    }
}
