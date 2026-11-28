package p020Ak;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: Ak.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0177F implements InvocationHandler {

    /* JADX INFO: renamed from: a */
    public final Object[] f601a = new Object[0];

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0178G f602b;

    public C0177F(C0178G c0178g) {
        this.f602b = c0178g;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0057 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x0063 A[SYNTHETIC] */
    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        AbstractC0179H abstractC0179HM355b;
        Object obj2;
        if (method.getDeclaringClass() == Object.class) {
            return method.invoke(this, objArr);
        }
        if (objArr == null) {
            objArr = this.f601a;
        }
        C0173B c0173b = C0172A.f546a;
        if (c0173b.mo340c(method)) {
            return c0173b.mo339b(method, obj, objArr);
        }
        C0178G c0178g = this.f602b;
        while (true) {
            Object objPutIfAbsent = c0178g.f603a.get(method);
            if (!(objPutIfAbsent instanceof AbstractC0179H)) {
                if (objPutIfAbsent != null) {
                    synchronized (objPutIfAbsent) {
                        obj2 = c0178g.f603a.get(method);
                        if (obj2 == null) {
                            abstractC0179HM355b = (AbstractC0179H) obj2;
                            break;
                        }
                    }
                } else {
                    Object obj3 = new Object();
                    synchronized (obj3) {
                        try {
                            objPutIfAbsent = c0178g.f603a.putIfAbsent(method, obj3);
                            if (objPutIfAbsent != null) {
                                synchronized (objPutIfAbsent) {
                                    try {
                                        obj2 = c0178g.f603a.get(method);
                                        if (obj2 == null) {
                                        }
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                                abstractC0179HM355b = (AbstractC0179H) obj2;
                                break;
                            }
                            try {
                                abstractC0179HM355b = AbstractC0179H.m355b(c0178g, method);
                                c0178g.f603a.put(method, abstractC0179HM355b);
                                break;
                            } catch (Throwable th3) {
                                c0178g.f603a.remove(method);
                                throw th3;
                            }
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                }
            } else {
                abstractC0179HM355b = (AbstractC0179H) objPutIfAbsent;
                break;
            }
        }
        return abstractC0179HM355b.mo356a(objArr, obj);
    }
}
