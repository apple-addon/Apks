package Ak;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F implements InvocationHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f624a = new Object[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ G f625b;

    public F(G g10) {
        this.f625b = g10;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0057 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x0063 A[SYNTHETIC] */
    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        H hB;
        Object obj2;
        if (method.getDeclaringClass() == Object.class) {
            return method.invoke(this, objArr);
        }
        if (objArr == null) {
            objArr = this.f624a;
        }
        B b10 = A.f572a;
        if (b10.c(method)) {
            return b10.b(method, obj, objArr);
        }
        G g10 = this.f625b;
        while (true) {
            Object objPutIfAbsent = g10.f626a.get(method);
            if (!(objPutIfAbsent instanceof H)) {
                if (objPutIfAbsent != null) {
                    synchronized (objPutIfAbsent) {
                        obj2 = g10.f626a.get(method);
                        if (obj2 == null) {
                            hB = (H) obj2;
                            break;
                        }
                    }
                } else {
                    Object obj3 = new Object();
                    synchronized (obj3) {
                        try {
                            objPutIfAbsent = g10.f626a.putIfAbsent(method, obj3);
                            if (objPutIfAbsent != null) {
                                synchronized (objPutIfAbsent) {
                                    try {
                                        obj2 = g10.f626a.get(method);
                                        if (obj2 == null) {
                                        }
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                                hB = (H) obj2;
                                break;
                            }
                            try {
                                hB = H.b(g10, method);
                                g10.f626a.put(method, hB);
                                break;
                            } catch (Throwable th3) {
                                g10.f626a.remove(method);
                                throw th3;
                            }
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                }
            } else {
                hB = (H) objPutIfAbsent;
                break;
            }
        }
        return hB.a(objArr, obj);
    }
}
