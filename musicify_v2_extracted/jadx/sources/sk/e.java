package sk;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import jk.z;
import kotlin.jvm.internal.l;
import p042bi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Method f75808c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Method f75809d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Method f75810e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Class<?> f75811f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Class<?> f75812g;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InvocationHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f75813a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f75814b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f75815c;

        public a(ArrayList arrayList) {
            this.f75813a = arrayList;
        }

        @Override // java.lang.reflect.InvocationHandler
        public final Object invoke(Object proxy, Method method, Object[] objArr) throws Throwable {
            l.g(proxy, "proxy");
            l.g(method, "method");
            if (objArr == null) {
                objArr = new Object[0];
            }
            String name = method.getName();
            Class<?> returnType = method.getReturnType();
            if (l.c(name, "supports") && l.c(Boolean.TYPE, returnType)) {
                return Boolean.TRUE;
            }
            if (l.c(name, "unsupported") && l.c(Void.TYPE, returnType)) {
                this.f75814b = true;
                return null;
            }
            boolean zC = l.c(name, "protocols");
            ArrayList arrayList = this.f75813a;
            if (zC && objArr.length == 0) {
                return arrayList;
            }
            if ((l.c(name, "selectProtocol") || l.c(name, "select")) && String.class.equals(returnType) && objArr.length == 1) {
                Object obj = objArr[0];
                if (obj instanceof List) {
                    l.e(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
                    List list = (List) obj;
                    int size = list.size();
                    if (size >= 0) {
                        int i10 = 0;
                        while (true) {
                            Object obj2 = list.get(i10);
                            l.e(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj2;
                            if (arrayList.contains(str)) {
                                this.f75815c = str;
                                return str;
                            }
                            if (i10 != size) {
                                i10++;
                            }
                        }
                    }
                    String str2 = (String) arrayList.get(0);
                    this.f75815c = str2;
                    return str2;
                }
            }
            if ((!l.c(name, "protocolSelected") && !l.c(name, "selected")) || objArr.length != 1) {
                return method.invoke(this, Arrays.copyOf(objArr, objArr.length));
            }
            Object obj3 = objArr[0];
            l.e(obj3, "null cannot be cast to non-null type kotlin.String");
            this.f75815c = (String) obj3;
            return null;
        }
    }

    public e(Method method, Method method2, Method method3, Class<?> cls, Class<?> cls2) {
        this.f75808c = method;
        this.f75809d = method2;
        this.f75810e = method3;
        this.f75811f = cls;
        this.f75812g = cls2;
    }

    @Override // sk.h
    public final void a(SSLSocket sSLSocket) {
        try {
            this.f75810e.invoke(null, sSLSocket);
        } catch (IllegalAccessException e10) {
            throw new AssertionError("failed to remove ALPN", e10);
        } catch (InvocationTargetException e11) {
            throw new AssertionError("failed to remove ALPN", e11);
        }
    }

    @Override // sk.h
    public final void d(SSLSocket sSLSocket, String str, List<? extends z> protocols) {
        l.g(protocols, "protocols");
        ArrayList arrayList = new ArrayList();
        for (Object obj : protocols) {
            if (((z) obj) != z.HTTP_1_0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(p.A(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((z) it.next()).toString());
        }
        try {
            this.f75808c.invoke(null, sSLSocket, Proxy.newProxyInstance(h.class.getClassLoader(), new Class[]{this.f75811f, this.f75812g}, new a(arrayList2)));
        } catch (IllegalAccessException e10) {
            throw new AssertionError("failed to set ALPN", e10);
        } catch (InvocationTargetException e11) {
            throw new AssertionError("failed to set ALPN", e11);
        }
    }

    @Override // sk.h
    public final String e(SSLSocket sSLSocket) {
        try {
            InvocationHandler invocationHandler = Proxy.getInvocationHandler(this.f75809d.invoke(null, sSLSocket));
            l.e(invocationHandler, "null cannot be cast to non-null type okhttp3.internal.platform.Jdk8WithJettyBootPlatform.AlpnProvider");
            a aVar = (a) invocationHandler;
            boolean z10 = aVar.f75814b;
            if (!z10 && aVar.f75815c == null) {
                h.g(4, "ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?", null);
                return null;
            }
            if (z10) {
                return null;
            }
            return aVar.f75815c;
        } catch (IllegalAccessException e10) {
            throw new AssertionError("failed to get ALPN selected protocol", e10);
        } catch (InvocationTargetException e11) {
            throw new AssertionError("failed to get ALPN selected protocol", e11);
        }
    }
}
