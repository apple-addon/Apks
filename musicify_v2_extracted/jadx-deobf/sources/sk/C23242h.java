package sk;

import android.util.Log;
import bi.C10077p;
import com.apple.android.music.playback.model.PlaybackSource;
import java.lang.reflect.Method;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.NoSuchAlgorithmException;
import java.security.Security;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.C19981l;
import p721jk.C19604y;
import p721jk.EnumC19605z;
import p919vk.AbstractC23862c;
import p919vk.C23860a;
import p919vk.C23861b;
import p939wk.C24742f;
import tk.C23372c;
import tk.C23373d;

/* JADX INFO: renamed from: sk.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C23242h {

    /* JADX INFO: renamed from: a */
    public static volatile C23242h f77556a;

    /* JADX INFO: renamed from: b */
    public static final Logger f77557b;

    /* JADX INFO: renamed from: sk.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static ArrayList m29545a(List protocols) {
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
            return arrayList2;
        }

        /* JADX INFO: renamed from: b */
        public static byte[] m29546b(List protocols) {
            C19981l.m26525g(protocols, "protocols");
            C24742f c24742f = new C24742f();
            for (String str : m29545a(protocols)) {
                c24742f.m30804o0(str.length());
                c24742f.m30787M0(str);
            }
            return c24742f.m30802n(c24742f.f84259b);
        }

        /* JADX INFO: renamed from: c */
        public static boolean m29547c() {
            return "Dalvik".equals(System.getProperty("java.vm.name"));
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006c A[PHI: r0
      0x006c: PHI (r0v37 sk.h) = (r0v15 sk.h), (r0v17 sk.h), (r0v27 sk.h), (r0v31 sk.h), (r0v35 sk.h), (r0v46 sk.h) binds: [B:52:0x00da, B:64:0x014e, B:46:0x00cc, B:38:0x00ac, B:30:0x008c, B:21:0x0063] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:32:0x008f  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:40:0x00af  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:45:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:48:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:54:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:64:0x014e  */
    static {
        C23242h c23242h;
        String jvmVersion;
        C23242h c23239e = null;
        if (a.m29547c()) {
            for (Map.Entry<String, String> entry : C23372c.f78065b.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                Logger logger = Logger.getLogger(key);
                if (C23372c.f78064a.add(logger)) {
                    logger.setUseParentHandlers(false);
                    logger.setLevel(Log.isLoggable(value, 3) ? Level.FINE : Log.isLoggable(value, 4) ? Level.INFO : Level.WARNING);
                    logger.addHandler(C23373d.f78066a);
                }
            }
            c23242h = C23235a.f77537d ? new C23235a() : null;
            if (c23242h == null) {
                int i10 = C23236b.f77539c;
                C19981l.m26522d(null);
            } else {
                c23239e = c23242h;
            }
        } else if ("Conscrypt".equals(Security.getProviders()[0].getName())) {
            c23242h = C23238d.f77542d ? new C23238d() : null;
            if (c23242h != null) {
                c23239e = c23242h;
            } else if (!"BC".equals(Security.getProviders()[0].getName())) {
                if (C23237c.f77540d) {
                    c23242h = new C23237c();
                } else {
                    c23242h = null;
                }
                if (c23242h != null) {
                    c23239e = c23242h;
                } else if ("OpenJSSE".equals(Security.getProviders()[0].getName())) {
                    if (C23241g.f77554d) {
                        c23242h = new C23241g();
                    } else {
                        c23242h = null;
                    }
                    if (c23242h != null) {
                        c23239e = c23242h;
                    } else {
                        if (C23240f.f77553c) {
                            c23242h = new C23240f();
                        } else {
                            c23242h = null;
                        }
                        if (c23242h != null) {
                            c23239e = c23242h;
                        } else {
                            jvmVersion = System.getProperty("java.specification.version", PlaybackSource.UNKNOWN);
                            C19981l.m26524f(jvmVersion, "jvmVersion");
                            if (Integer.parseInt(jvmVersion) < 9) {
                                Class<?> cls = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                                Class<?> cls2 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                                Class<?> clientProviderClass = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                                Class<?> serverProviderClass = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                                Method putMethod = cls.getMethod("put", SSLSocket.class, cls2);
                                Method getMethod = cls.getMethod("get", SSLSocket.class);
                                Method removeMethod = cls.getMethod("remove", SSLSocket.class);
                                C19981l.m26524f(putMethod, "putMethod");
                                C19981l.m26524f(getMethod, "getMethod");
                                C19981l.m26524f(removeMethod, "removeMethod");
                                C19981l.m26524f(clientProviderClass, "clientProviderClass");
                                C19981l.m26524f(serverProviderClass, "serverProviderClass");
                                c23239e = new C23239e(putMethod, getMethod, removeMethod, clientProviderClass, serverProviderClass);
                            }
                            if (c23239e == null) {
                                c23242h = new C23242h();
                                c23239e = c23242h;
                            }
                        }
                    }
                } else {
                    if (C23240f.f77553c) {
                        c23242h = new C23240f();
                    } else {
                        c23242h = null;
                    }
                    if (c23242h != null) {
                        c23239e = c23242h;
                    } else {
                        jvmVersion = System.getProperty("java.specification.version", PlaybackSource.UNKNOWN);
                        C19981l.m26524f(jvmVersion, "jvmVersion");
                        if (Integer.parseInt(jvmVersion) < 9) {
                            Class<?> cls3 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                            Class<?> cls4 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                            Class<?> clientProviderClass2 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                            Class<?> serverProviderClass2 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                            Method putMethod2 = cls3.getMethod("put", SSLSocket.class, cls4);
                            Method getMethod2 = cls3.getMethod("get", SSLSocket.class);
                            Method removeMethod2 = cls3.getMethod("remove", SSLSocket.class);
                            C19981l.m26524f(putMethod2, "putMethod");
                            C19981l.m26524f(getMethod2, "getMethod");
                            C19981l.m26524f(removeMethod2, "removeMethod");
                            C19981l.m26524f(clientProviderClass2, "clientProviderClass");
                            C19981l.m26524f(serverProviderClass2, "serverProviderClass");
                            c23239e = new C23239e(putMethod2, getMethod2, removeMethod2, clientProviderClass2, serverProviderClass2);
                        }
                        if (c23239e == null) {
                            c23242h = new C23242h();
                            c23239e = c23242h;
                        }
                    }
                }
            } else if ("OpenJSSE".equals(Security.getProviders()[0].getName())) {
                if (C23240f.f77553c) {
                    c23242h = new C23240f();
                } else {
                    c23242h = null;
                }
                if (c23242h != null) {
                    c23239e = c23242h;
                } else {
                    jvmVersion = System.getProperty("java.specification.version", PlaybackSource.UNKNOWN);
                    C19981l.m26524f(jvmVersion, "jvmVersion");
                    if (Integer.parseInt(jvmVersion) < 9) {
                        Class<?> cls5 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                        Class<?> cls6 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                        Class<?> clientProviderClass3 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                        Class<?> serverProviderClass3 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                        Method putMethod3 = cls5.getMethod("put", SSLSocket.class, cls6);
                        Method getMethod3 = cls5.getMethod("get", SSLSocket.class);
                        Method removeMethod3 = cls5.getMethod("remove", SSLSocket.class);
                        C19981l.m26524f(putMethod3, "putMethod");
                        C19981l.m26524f(getMethod3, "getMethod");
                        C19981l.m26524f(removeMethod3, "removeMethod");
                        C19981l.m26524f(clientProviderClass3, "clientProviderClass");
                        C19981l.m26524f(serverProviderClass3, "serverProviderClass");
                        c23239e = new C23239e(putMethod3, getMethod3, removeMethod3, clientProviderClass3, serverProviderClass3);
                    }
                    if (c23239e == null) {
                        c23242h = new C23242h();
                        c23239e = c23242h;
                    }
                }
            } else {
                if (C23241g.f77554d) {
                    c23242h = new C23241g();
                } else {
                    c23242h = null;
                }
                if (c23242h != null) {
                    c23239e = c23242h;
                } else {
                    if (C23240f.f77553c) {
                        c23242h = new C23240f();
                    } else {
                        c23242h = null;
                    }
                    if (c23242h != null) {
                        c23239e = c23242h;
                    } else {
                        jvmVersion = System.getProperty("java.specification.version", PlaybackSource.UNKNOWN);
                        C19981l.m26524f(jvmVersion, "jvmVersion");
                        if (Integer.parseInt(jvmVersion) < 9) {
                            Class<?> cls7 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                            Class<?> cls8 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                            Class<?> clientProviderClass4 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                            Class<?> serverProviderClass4 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                            Method putMethod4 = cls7.getMethod("put", SSLSocket.class, cls8);
                            Method getMethod4 = cls7.getMethod("get", SSLSocket.class);
                            Method removeMethod4 = cls7.getMethod("remove", SSLSocket.class);
                            C19981l.m26524f(putMethod4, "putMethod");
                            C19981l.m26524f(getMethod4, "getMethod");
                            C19981l.m26524f(removeMethod4, "removeMethod");
                            C19981l.m26524f(clientProviderClass4, "clientProviderClass");
                            C19981l.m26524f(serverProviderClass4, "serverProviderClass");
                            c23239e = new C23239e(putMethod4, getMethod4, removeMethod4, clientProviderClass4, serverProviderClass4);
                        }
                        if (c23239e == null) {
                            c23242h = new C23242h();
                            c23239e = c23242h;
                        }
                    }
                }
            }
        } else if (!"BC".equals(Security.getProviders()[0].getName())) {
            if (C23237c.f77540d) {
                c23242h = new C23237c();
            } else {
                c23242h = null;
            }
            if (c23242h != null) {
                c23239e = c23242h;
            } else if ("OpenJSSE".equals(Security.getProviders()[0].getName())) {
                if (C23240f.f77553c) {
                    c23242h = new C23240f();
                } else {
                    c23242h = null;
                }
                if (c23242h != null) {
                    c23239e = c23242h;
                } else {
                    jvmVersion = System.getProperty("java.specification.version", PlaybackSource.UNKNOWN);
                    C19981l.m26524f(jvmVersion, "jvmVersion");
                    if (Integer.parseInt(jvmVersion) < 9) {
                        Class<?> cls9 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                        Class<?> cls10 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                        Class<?> clientProviderClass5 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                        Class<?> serverProviderClass5 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                        Method putMethod5 = cls9.getMethod("put", SSLSocket.class, cls10);
                        Method getMethod5 = cls9.getMethod("get", SSLSocket.class);
                        Method removeMethod5 = cls9.getMethod("remove", SSLSocket.class);
                        C19981l.m26524f(putMethod5, "putMethod");
                        C19981l.m26524f(getMethod5, "getMethod");
                        C19981l.m26524f(removeMethod5, "removeMethod");
                        C19981l.m26524f(clientProviderClass5, "clientProviderClass");
                        C19981l.m26524f(serverProviderClass5, "serverProviderClass");
                        c23239e = new C23239e(putMethod5, getMethod5, removeMethod5, clientProviderClass5, serverProviderClass5);
                    }
                    if (c23239e == null) {
                        c23242h = new C23242h();
                        c23239e = c23242h;
                    }
                }
            } else {
                if (C23241g.f77554d) {
                    c23242h = new C23241g();
                } else {
                    c23242h = null;
                }
                if (c23242h != null) {
                    c23239e = c23242h;
                } else {
                    if (C23240f.f77553c) {
                        c23242h = new C23240f();
                    } else {
                        c23242h = null;
                    }
                    if (c23242h != null) {
                        c23239e = c23242h;
                    } else {
                        jvmVersion = System.getProperty("java.specification.version", PlaybackSource.UNKNOWN);
                        C19981l.m26524f(jvmVersion, "jvmVersion");
                        if (Integer.parseInt(jvmVersion) < 9) {
                            Class<?> cls11 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                            Class<?> cls12 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                            Class<?> clientProviderClass6 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                            Class<?> serverProviderClass6 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                            Method putMethod6 = cls11.getMethod("put", SSLSocket.class, cls12);
                            Method getMethod6 = cls11.getMethod("get", SSLSocket.class);
                            Method removeMethod6 = cls11.getMethod("remove", SSLSocket.class);
                            C19981l.m26524f(putMethod6, "putMethod");
                            C19981l.m26524f(getMethod6, "getMethod");
                            C19981l.m26524f(removeMethod6, "removeMethod");
                            C19981l.m26524f(clientProviderClass6, "clientProviderClass");
                            C19981l.m26524f(serverProviderClass6, "serverProviderClass");
                            c23239e = new C23239e(putMethod6, getMethod6, removeMethod6, clientProviderClass6, serverProviderClass6);
                        }
                        if (c23239e == null) {
                            c23242h = new C23242h();
                            c23239e = c23242h;
                        }
                    }
                }
            }
        } else if ("OpenJSSE".equals(Security.getProviders()[0].getName())) {
            if (C23240f.f77553c) {
                c23242h = new C23240f();
            } else {
                c23242h = null;
            }
            if (c23242h != null) {
                c23239e = c23242h;
            } else {
                jvmVersion = System.getProperty("java.specification.version", PlaybackSource.UNKNOWN);
                try {
                    C19981l.m26524f(jvmVersion, "jvmVersion");
                    if (Integer.parseInt(jvmVersion) < 9) {
                        try {
                            Class<?> cls13 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                            Class<?> cls14 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                            Class<?> clientProviderClass7 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                            Class<?> serverProviderClass7 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                            Method putMethod7 = cls13.getMethod("put", SSLSocket.class, cls14);
                            Method getMethod7 = cls13.getMethod("get", SSLSocket.class);
                            Method removeMethod7 = cls13.getMethod("remove", SSLSocket.class);
                            C19981l.m26524f(putMethod7, "putMethod");
                            C19981l.m26524f(getMethod7, "getMethod");
                            C19981l.m26524f(removeMethod7, "removeMethod");
                            C19981l.m26524f(clientProviderClass7, "clientProviderClass");
                            C19981l.m26524f(serverProviderClass7, "serverProviderClass");
                            c23239e = new C23239e(putMethod7, getMethod7, removeMethod7, clientProviderClass7, serverProviderClass7);
                        } catch (ClassNotFoundException | NoSuchMethodException unused) {
                        }
                    }
                } catch (NumberFormatException unused2) {
                }
                if (c23239e == null) {
                    c23242h = new C23242h();
                    c23239e = c23242h;
                }
            }
        } else {
            if (C23241g.f77554d) {
                c23242h = new C23241g();
            } else {
                c23242h = null;
            }
            if (c23242h != null) {
                c23239e = c23242h;
            } else {
                if (C23240f.f77553c) {
                    c23242h = new C23240f();
                } else {
                    c23242h = null;
                }
                if (c23242h != null) {
                    c23239e = c23242h;
                } else {
                    jvmVersion = System.getProperty("java.specification.version", PlaybackSource.UNKNOWN);
                    C19981l.m26524f(jvmVersion, "jvmVersion");
                    if (Integer.parseInt(jvmVersion) < 9) {
                        Class<?> cls15 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                        Class<?> cls16 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                        Class<?> clientProviderClass8 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                        Class<?> serverProviderClass8 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                        Method putMethod8 = cls15.getMethod("put", SSLSocket.class, cls16);
                        Method getMethod8 = cls15.getMethod("get", SSLSocket.class);
                        Method removeMethod8 = cls15.getMethod("remove", SSLSocket.class);
                        C19981l.m26524f(putMethod8, "putMethod");
                        C19981l.m26524f(getMethod8, "getMethod");
                        C19981l.m26524f(removeMethod8, "removeMethod");
                        C19981l.m26524f(clientProviderClass8, "clientProviderClass");
                        C19981l.m26524f(serverProviderClass8, "serverProviderClass");
                        c23239e = new C23239e(putMethod8, getMethod8, removeMethod8, clientProviderClass8, serverProviderClass8);
                    }
                    if (c23239e == null) {
                        c23242h = new C23242h();
                        c23239e = c23242h;
                    }
                }
            }
        }
        f77556a = c23239e;
        f77557b = Logger.getLogger(C19604y.class.getName());
    }

    /* JADX INFO: renamed from: g */
    public static void m29543g(int i10, String message, Throwable th2) {
        C19981l.m26525g(message, "message");
        f77557b.log(i10 == 5 ? Level.WARNING : Level.INFO, message, th2);
    }

    /* JADX INFO: renamed from: b */
    public AbstractC23862c mo29534b(X509TrustManager x509TrustManager) {
        return new C23860a(m29544c(x509TrustManager));
    }

    /* JADX INFO: renamed from: c */
    public C23861b m29544c(X509TrustManager x509TrustManager) {
        X509Certificate[] acceptedIssuers = x509TrustManager.getAcceptedIssuers();
        C19981l.m26524f(acceptedIssuers, "trustManager.acceptedIssuers");
        return new C23861b((X509Certificate[]) Arrays.copyOf(acceptedIssuers, acceptedIssuers.length));
    }

    /* JADX INFO: renamed from: d */
    public void mo29535d(SSLSocket sSLSocket, String str, List<EnumC19605z> protocols) {
        C19981l.m26525g(protocols, "protocols");
    }

    /* JADX INFO: renamed from: e */
    public String mo29536e(SSLSocket sSLSocket) {
        return null;
    }

    /* JADX INFO: renamed from: f */
    public boolean mo29537f(String hostname) {
        C19981l.m26525g(hostname, "hostname");
        return true;
    }

    /* JADX INFO: renamed from: h */
    public SSLContext mo29538h() throws NoSuchAlgorithmException {
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        C19981l.m26524f(sSLContext, "getInstance(\"TLS\")");
        return sSLContext;
    }

    /* JADX INFO: renamed from: i */
    public SSLSocketFactory mo29540i(X509TrustManager x509TrustManager) {
        try {
            SSLContext sSLContextMo29538h = mo29538h();
            sSLContextMo29538h.init(null, new TrustManager[]{x509TrustManager}, null);
            SSLSocketFactory socketFactory = sSLContextMo29538h.getSocketFactory();
            C19981l.m26524f(socketFactory, "newSSLContext().apply {\n…ll)\n      }.socketFactory");
            return socketFactory;
        } catch (GeneralSecurityException e10) {
            throw new AssertionError("No System TLS: " + e10, e10);
        }
    }

    /* JADX INFO: renamed from: j */
    public X509TrustManager mo29539j() {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        trustManagerFactory.init((KeyStore) null);
        TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
        C19981l.m26522d(trustManagers);
        if (trustManagers.length == 1) {
            TrustManager trustManager = trustManagers[0];
            if (trustManager instanceof X509TrustManager) {
                C19981l.m26523e(trustManager, "null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
                return (X509TrustManager) trustManager;
            }
        }
        String string = Arrays.toString(trustManagers);
        C19981l.m26524f(string, "toString(this)");
        throw new IllegalStateException("Unexpected default trust managers: ".concat(string).toString());
    }

    public final String toString() {
        return getClass().getSimpleName();
    }

    /* JADX INFO: renamed from: a */
    public void mo29542a(SSLSocket sSLSocket) {
    }
}
