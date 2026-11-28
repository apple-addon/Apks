package sk;

import android.util.Log;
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
import jk.y;
import jk.z;
import kotlin.jvm.internal.l;
import p042bi.p;
import wk.C6716f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile h f75819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Logger f75820b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static ArrayList a(List protocols) {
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
            return arrayList2;
        }

        public static byte[] b(List protocols) {
            l.g(protocols, "protocols");
            C6716f c6716f = new C6716f();
            for (String str : a(protocols)) {
                c6716f.o0(str.length());
                c6716f.M0(str);
            }
            return c6716f.n(c6716f.f82414b);
        }

        public static boolean c() {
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
        h hVar;
        String jvmVersion;
        h eVar = null;
        if (a.c()) {
            for (Map.Entry<String, String> entry : tk.c.f76319b.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                Logger logger = Logger.getLogger(key);
                if (tk.c.f76318a.add(logger)) {
                    logger.setUseParentHandlers(false);
                    logger.setLevel(Log.isLoggable(value, 3) ? Level.FINE : Log.isLoggable(value, 4) ? Level.INFO : Level.WARNING);
                    logger.addHandler(tk.d.f76320a);
                }
            }
            hVar = sk.a.f75800d ? new sk.a() : null;
            if (hVar == null) {
                int i10 = b.f75802c;
                l.d(null);
            } else {
                eVar = hVar;
            }
        } else if ("Conscrypt".equals(Security.getProviders()[0].getName())) {
            hVar = d.f75805d ? new d() : null;
            if (hVar != null) {
                eVar = hVar;
            } else if (!"BC".equals(Security.getProviders()[0].getName())) {
                if (c.f75803d) {
                    hVar = new c();
                } else {
                    hVar = null;
                }
                if (hVar != null) {
                    eVar = hVar;
                } else if ("OpenJSSE".equals(Security.getProviders()[0].getName())) {
                    if (g.f75817d) {
                        hVar = new g();
                    } else {
                        hVar = null;
                    }
                    if (hVar != null) {
                        eVar = hVar;
                    } else {
                        if (f.f75816c) {
                            hVar = new f();
                        } else {
                            hVar = null;
                        }
                        if (hVar != null) {
                            eVar = hVar;
                        } else {
                            jvmVersion = System.getProperty("java.specification.version", PlaybackSource.UNKNOWN);
                            l.f(jvmVersion, "jvmVersion");
                            if (Integer.parseInt(jvmVersion) < 9) {
                                Class<?> cls = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                                Class<?> cls2 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                                Class<?> clientProviderClass = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                                Class<?> serverProviderClass = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                                Method putMethod = cls.getMethod("put", SSLSocket.class, cls2);
                                Method getMethod = cls.getMethod("get", SSLSocket.class);
                                Method removeMethod = cls.getMethod("remove", SSLSocket.class);
                                l.f(putMethod, "putMethod");
                                l.f(getMethod, "getMethod");
                                l.f(removeMethod, "removeMethod");
                                l.f(clientProviderClass, "clientProviderClass");
                                l.f(serverProviderClass, "serverProviderClass");
                                eVar = new e(putMethod, getMethod, removeMethod, clientProviderClass, serverProviderClass);
                            }
                            if (eVar == null) {
                                hVar = new h();
                                eVar = hVar;
                            }
                        }
                    }
                } else {
                    if (f.f75816c) {
                        hVar = new f();
                    } else {
                        hVar = null;
                    }
                    if (hVar != null) {
                        eVar = hVar;
                    } else {
                        jvmVersion = System.getProperty("java.specification.version", PlaybackSource.UNKNOWN);
                        l.f(jvmVersion, "jvmVersion");
                        if (Integer.parseInt(jvmVersion) < 9) {
                            Class<?> cls3 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                            Class<?> cls4 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                            Class<?> clientProviderClass2 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                            Class<?> serverProviderClass2 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                            Method putMethod2 = cls3.getMethod("put", SSLSocket.class, cls4);
                            Method getMethod2 = cls3.getMethod("get", SSLSocket.class);
                            Method removeMethod2 = cls3.getMethod("remove", SSLSocket.class);
                            l.f(putMethod2, "putMethod");
                            l.f(getMethod2, "getMethod");
                            l.f(removeMethod2, "removeMethod");
                            l.f(clientProviderClass2, "clientProviderClass");
                            l.f(serverProviderClass2, "serverProviderClass");
                            eVar = new e(putMethod2, getMethod2, removeMethod2, clientProviderClass2, serverProviderClass2);
                        }
                        if (eVar == null) {
                            hVar = new h();
                            eVar = hVar;
                        }
                    }
                }
            } else if ("OpenJSSE".equals(Security.getProviders()[0].getName())) {
                if (f.f75816c) {
                    hVar = new f();
                } else {
                    hVar = null;
                }
                if (hVar != null) {
                    eVar = hVar;
                } else {
                    jvmVersion = System.getProperty("java.specification.version", PlaybackSource.UNKNOWN);
                    l.f(jvmVersion, "jvmVersion");
                    if (Integer.parseInt(jvmVersion) < 9) {
                        Class<?> cls5 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                        Class<?> cls6 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                        Class<?> clientProviderClass3 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                        Class<?> serverProviderClass3 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                        Method putMethod3 = cls5.getMethod("put", SSLSocket.class, cls6);
                        Method getMethod3 = cls5.getMethod("get", SSLSocket.class);
                        Method removeMethod3 = cls5.getMethod("remove", SSLSocket.class);
                        l.f(putMethod3, "putMethod");
                        l.f(getMethod3, "getMethod");
                        l.f(removeMethod3, "removeMethod");
                        l.f(clientProviderClass3, "clientProviderClass");
                        l.f(serverProviderClass3, "serverProviderClass");
                        eVar = new e(putMethod3, getMethod3, removeMethod3, clientProviderClass3, serverProviderClass3);
                    }
                    if (eVar == null) {
                        hVar = new h();
                        eVar = hVar;
                    }
                }
            } else {
                if (g.f75817d) {
                    hVar = new g();
                } else {
                    hVar = null;
                }
                if (hVar != null) {
                    eVar = hVar;
                } else {
                    if (f.f75816c) {
                        hVar = new f();
                    } else {
                        hVar = null;
                    }
                    if (hVar != null) {
                        eVar = hVar;
                    } else {
                        jvmVersion = System.getProperty("java.specification.version", PlaybackSource.UNKNOWN);
                        l.f(jvmVersion, "jvmVersion");
                        if (Integer.parseInt(jvmVersion) < 9) {
                            Class<?> cls7 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                            Class<?> cls8 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                            Class<?> clientProviderClass4 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                            Class<?> serverProviderClass4 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                            Method putMethod4 = cls7.getMethod("put", SSLSocket.class, cls8);
                            Method getMethod4 = cls7.getMethod("get", SSLSocket.class);
                            Method removeMethod4 = cls7.getMethod("remove", SSLSocket.class);
                            l.f(putMethod4, "putMethod");
                            l.f(getMethod4, "getMethod");
                            l.f(removeMethod4, "removeMethod");
                            l.f(clientProviderClass4, "clientProviderClass");
                            l.f(serverProviderClass4, "serverProviderClass");
                            eVar = new e(putMethod4, getMethod4, removeMethod4, clientProviderClass4, serverProviderClass4);
                        }
                        if (eVar == null) {
                            hVar = new h();
                            eVar = hVar;
                        }
                    }
                }
            }
        } else if (!"BC".equals(Security.getProviders()[0].getName())) {
            if (c.f75803d) {
                hVar = new c();
            } else {
                hVar = null;
            }
            if (hVar != null) {
                eVar = hVar;
            } else if ("OpenJSSE".equals(Security.getProviders()[0].getName())) {
                if (f.f75816c) {
                    hVar = new f();
                } else {
                    hVar = null;
                }
                if (hVar != null) {
                    eVar = hVar;
                } else {
                    jvmVersion = System.getProperty("java.specification.version", PlaybackSource.UNKNOWN);
                    l.f(jvmVersion, "jvmVersion");
                    if (Integer.parseInt(jvmVersion) < 9) {
                        Class<?> cls9 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                        Class<?> cls10 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                        Class<?> clientProviderClass5 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                        Class<?> serverProviderClass5 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                        Method putMethod5 = cls9.getMethod("put", SSLSocket.class, cls10);
                        Method getMethod5 = cls9.getMethod("get", SSLSocket.class);
                        Method removeMethod5 = cls9.getMethod("remove", SSLSocket.class);
                        l.f(putMethod5, "putMethod");
                        l.f(getMethod5, "getMethod");
                        l.f(removeMethod5, "removeMethod");
                        l.f(clientProviderClass5, "clientProviderClass");
                        l.f(serverProviderClass5, "serverProviderClass");
                        eVar = new e(putMethod5, getMethod5, removeMethod5, clientProviderClass5, serverProviderClass5);
                    }
                    if (eVar == null) {
                        hVar = new h();
                        eVar = hVar;
                    }
                }
            } else {
                if (g.f75817d) {
                    hVar = new g();
                } else {
                    hVar = null;
                }
                if (hVar != null) {
                    eVar = hVar;
                } else {
                    if (f.f75816c) {
                        hVar = new f();
                    } else {
                        hVar = null;
                    }
                    if (hVar != null) {
                        eVar = hVar;
                    } else {
                        jvmVersion = System.getProperty("java.specification.version", PlaybackSource.UNKNOWN);
                        l.f(jvmVersion, "jvmVersion");
                        if (Integer.parseInt(jvmVersion) < 9) {
                            Class<?> cls11 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                            Class<?> cls12 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                            Class<?> clientProviderClass6 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                            Class<?> serverProviderClass6 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                            Method putMethod6 = cls11.getMethod("put", SSLSocket.class, cls12);
                            Method getMethod6 = cls11.getMethod("get", SSLSocket.class);
                            Method removeMethod6 = cls11.getMethod("remove", SSLSocket.class);
                            l.f(putMethod6, "putMethod");
                            l.f(getMethod6, "getMethod");
                            l.f(removeMethod6, "removeMethod");
                            l.f(clientProviderClass6, "clientProviderClass");
                            l.f(serverProviderClass6, "serverProviderClass");
                            eVar = new e(putMethod6, getMethod6, removeMethod6, clientProviderClass6, serverProviderClass6);
                        }
                        if (eVar == null) {
                            hVar = new h();
                            eVar = hVar;
                        }
                    }
                }
            }
        } else if ("OpenJSSE".equals(Security.getProviders()[0].getName())) {
            if (f.f75816c) {
                hVar = new f();
            } else {
                hVar = null;
            }
            if (hVar != null) {
                eVar = hVar;
            } else {
                jvmVersion = System.getProperty("java.specification.version", PlaybackSource.UNKNOWN);
                try {
                    l.f(jvmVersion, "jvmVersion");
                    if (Integer.parseInt(jvmVersion) < 9) {
                        try {
                            Class<?> cls13 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                            Class<?> cls14 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                            Class<?> clientProviderClass7 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                            Class<?> serverProviderClass7 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                            Method putMethod7 = cls13.getMethod("put", SSLSocket.class, cls14);
                            Method getMethod7 = cls13.getMethod("get", SSLSocket.class);
                            Method removeMethod7 = cls13.getMethod("remove", SSLSocket.class);
                            l.f(putMethod7, "putMethod");
                            l.f(getMethod7, "getMethod");
                            l.f(removeMethod7, "removeMethod");
                            l.f(clientProviderClass7, "clientProviderClass");
                            l.f(serverProviderClass7, "serverProviderClass");
                            eVar = new e(putMethod7, getMethod7, removeMethod7, clientProviderClass7, serverProviderClass7);
                        } catch (ClassNotFoundException | NoSuchMethodException unused) {
                        }
                    }
                } catch (NumberFormatException unused2) {
                }
                if (eVar == null) {
                    hVar = new h();
                    eVar = hVar;
                }
            }
        } else {
            if (g.f75817d) {
                hVar = new g();
            } else {
                hVar = null;
            }
            if (hVar != null) {
                eVar = hVar;
            } else {
                if (f.f75816c) {
                    hVar = new f();
                } else {
                    hVar = null;
                }
                if (hVar != null) {
                    eVar = hVar;
                } else {
                    jvmVersion = System.getProperty("java.specification.version", PlaybackSource.UNKNOWN);
                    l.f(jvmVersion, "jvmVersion");
                    if (Integer.parseInt(jvmVersion) < 9) {
                        Class<?> cls15 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                        Class<?> cls16 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                        Class<?> clientProviderClass8 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                        Class<?> serverProviderClass8 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                        Method putMethod8 = cls15.getMethod("put", SSLSocket.class, cls16);
                        Method getMethod8 = cls15.getMethod("get", SSLSocket.class);
                        Method removeMethod8 = cls15.getMethod("remove", SSLSocket.class);
                        l.f(putMethod8, "putMethod");
                        l.f(getMethod8, "getMethod");
                        l.f(removeMethod8, "removeMethod");
                        l.f(clientProviderClass8, "clientProviderClass");
                        l.f(serverProviderClass8, "serverProviderClass");
                        eVar = new e(putMethod8, getMethod8, removeMethod8, clientProviderClass8, serverProviderClass8);
                    }
                    if (eVar == null) {
                        hVar = new h();
                        eVar = hVar;
                    }
                }
            }
        }
        f75819a = eVar;
        f75820b = Logger.getLogger(y.class.getName());
    }

    public static void g(int i10, String message, Throwable th2) {
        l.g(message, "message");
        f75820b.log(i10 == 5 ? Level.WARNING : Level.INFO, message, th2);
    }

    public vk.c b(X509TrustManager x509TrustManager) {
        return new vk.a(c(x509TrustManager));
    }

    public vk.b c(X509TrustManager x509TrustManager) {
        X509Certificate[] acceptedIssuers = x509TrustManager.getAcceptedIssuers();
        l.f(acceptedIssuers, "trustManager.acceptedIssuers");
        return new vk.b((X509Certificate[]) Arrays.copyOf(acceptedIssuers, acceptedIssuers.length));
    }

    public void d(SSLSocket sSLSocket, String str, List<z> protocols) {
        l.g(protocols, "protocols");
    }

    public String e(SSLSocket sSLSocket) {
        return null;
    }

    public boolean f(String hostname) {
        l.g(hostname, "hostname");
        return true;
    }

    public SSLContext h() throws NoSuchAlgorithmException {
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        l.f(sSLContext, "getInstance(\"TLS\")");
        return sSLContext;
    }

    public SSLSocketFactory i(X509TrustManager x509TrustManager) {
        try {
            SSLContext sSLContextH = h();
            sSLContextH.init(null, new TrustManager[]{x509TrustManager}, null);
            SSLSocketFactory socketFactory = sSLContextH.getSocketFactory();
            l.f(socketFactory, "newSSLContext().apply {\n…ll)\n      }.socketFactory");
            return socketFactory;
        } catch (GeneralSecurityException e10) {
            throw new AssertionError("No System TLS: " + e10, e10);
        }
    }

    public X509TrustManager j() {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        trustManagerFactory.init((KeyStore) null);
        TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
        l.d(trustManagers);
        if (trustManagers.length == 1) {
            TrustManager trustManager = trustManagers[0];
            if (trustManager instanceof X509TrustManager) {
                l.e(trustManager, "null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
                return (X509TrustManager) trustManager;
            }
        }
        String string = Arrays.toString(trustManagers);
        l.f(string, "toString(this)");
        throw new IllegalStateException("Unexpected default trust managers: ".concat(string).toString());
    }

    public final String toString() {
        return getClass().getSimpleName();
    }

    public void a(SSLSocket sSLSocket) {
    }
}
