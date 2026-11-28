package sk;

import bi.C10077p;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.C19981l;
import p721jk.EnumC19605z;

/* JADX INFO: renamed from: sk.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23239e extends C23242h {

    /* JADX INFO: renamed from: c */
    public final Method f77545c;

    /* JADX INFO: renamed from: d */
    public final Method f77546d;

    /* JADX INFO: renamed from: e */
    public final Method f77547e;

    /* JADX INFO: renamed from: f */
    public final Class<?> f77548f;

    /* JADX INFO: renamed from: g */
    public final Class<?> f77549g;

    /* JADX INFO: renamed from: sk.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InvocationHandler {

        /* JADX INFO: renamed from: a */
        public final ArrayList f77550a;

        /* JADX INFO: renamed from: b */
        public boolean f77551b;

        /* JADX INFO: renamed from: c */
        public String f77552c;

        public a(ArrayList arrayList) {
            this.f77550a = arrayList;
        }

        @Override // java.lang.reflect.InvocationHandler
        public final Object invoke(Object proxy, Method method, Object[] objArr) throws Throwable {
            C19981l.m26525g(proxy, "proxy");
            C19981l.m26525g(method, "method");
            if (objArr == null) {
                objArr = new Object[0];
            }
            String name = method.getName();
            Class<?> returnType = method.getReturnType();
            if (C19981l.m26521c(name, "supports") && C19981l.m26521c(Boolean.TYPE, returnType)) {
                return Boolean.TRUE;
            }
            if (C19981l.m26521c(name, "unsupported") && C19981l.m26521c(Void.TYPE, returnType)) {
                this.f77551b = true;
                return null;
            }
            boolean zM26521c = C19981l.m26521c(name, "protocols");
            ArrayList arrayList = this.f77550a;
            if (zM26521c && objArr.length == 0) {
                return arrayList;
            }
            if ((C19981l.m26521c(name, "selectProtocol") || C19981l.m26521c(name, "select")) && String.class.equals(returnType) && objArr.length == 1) {
                Object obj = objArr[0];
                if (obj instanceof List) {
                    C19981l.m26523e(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
                    List list = (List) obj;
                    int size = list.size();
                    if (size >= 0) {
                        int i10 = 0;
                        while (true) {
                            Object obj2 = list.get(i10);
                            C19981l.m26523e(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj2;
                            if (arrayList.contains(str)) {
                                this.f77552c = str;
                                return str;
                            }
                            if (i10 != size) {
                                i10++;
                            }
                        }
                    }
                    String str2 = (String) arrayList.get(0);
                    this.f77552c = str2;
                    return str2;
                }
            }
            if ((!C19981l.m26521c(name, "protocolSelected") && !C19981l.m26521c(name, "selected")) || objArr.length != 1) {
                return method.invoke(this, Arrays.copyOf(objArr, objArr.length));
            }
            Object obj3 = objArr[0];
            C19981l.m26523e(obj3, "null cannot be cast to non-null type kotlin.String");
            this.f77552c = (String) obj3;
            return null;
        }
    }

    public C23239e(Method method, Method method2, Method method3, Class<?> cls, Class<?> cls2) {
        this.f77545c = method;
        this.f77546d = method2;
        this.f77547e = method3;
        this.f77548f = cls;
        this.f77549g = cls2;
    }

    @Override // sk.C23242h
    /* JADX INFO: renamed from: a */
    public final void mo29542a(SSLSocket sSLSocket) {
        try {
            this.f77547e.invoke(null, sSLSocket);
        } catch (IllegalAccessException e10) {
            throw new AssertionError("failed to remove ALPN", e10);
        } catch (InvocationTargetException e11) {
            throw new AssertionError("failed to remove ALPN", e11);
        }
    }

    @Override // sk.C23242h
    /* JADX INFO: renamed from: d */
    public final void mo29535d(SSLSocket sSLSocket, String str, List<? extends EnumC19605z> protocols) {
        C19981l.m26525g(protocols, "protocols");
        ArrayList arrayList = new ArrayList();
        for (Object obj : protocols) {
            if (((EnumC19605z) obj) != EnumC19605z.HTTP_1_0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(C10077p.m14397A(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((EnumC19605z) it.next()).toString());
        }
        try {
            this.f77545c.invoke(null, sSLSocket, Proxy.newProxyInstance(C23242h.class.getClassLoader(), new Class[]{this.f77548f, this.f77549g}, new a(arrayList2)));
        } catch (IllegalAccessException e10) {
            throw new AssertionError("failed to set ALPN", e10);
        } catch (InvocationTargetException e11) {
            throw new AssertionError("failed to set ALPN", e11);
        }
    }

    @Override // sk.C23242h
    /* JADX INFO: renamed from: e */
    public final String mo29536e(SSLSocket sSLSocket) {
        try {
            InvocationHandler invocationHandler = Proxy.getInvocationHandler(this.f77546d.invoke(null, sSLSocket));
            C19981l.m26523e(invocationHandler, "null cannot be cast to non-null type okhttp3.internal.platform.Jdk8WithJettyBootPlatform.AlpnProvider");
            a aVar = (a) invocationHandler;
            boolean z10 = aVar.f77551b;
            if (!z10 && aVar.f77552c == null) {
                C23242h.m29543g(4, "ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?", null);
                return null;
            }
            if (z10) {
                return null;
            }
            return aVar.f77552c;
        } catch (IllegalAccessException e10) {
            throw new AssertionError("failed to get ALPN selected protocol", e10);
        } catch (InvocationTargetException e11) {
            throw new AssertionError("failed to get ALPN selected protocol", e11);
        }
    }
}
