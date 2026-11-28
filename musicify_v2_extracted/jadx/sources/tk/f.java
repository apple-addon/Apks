package tk;

import Gj.C1150b;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import javax.net.ssl.SSLSocket;
import jk.z;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class f implements j {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final e f76321f = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class<? super SSLSocket> f76322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Method f76323b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Method f76324c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Method f76325d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Method f76326e;

    public f(Class<? super SSLSocket> cls) throws NoSuchMethodException {
        this.f76322a = cls;
        Method declaredMethod = cls.getDeclaredMethod("setUseSessionTickets", Boolean.TYPE);
        l.f(declaredMethod, "sslSocketClass.getDeclar…:class.javaPrimitiveType)");
        this.f76323b = declaredMethod;
        this.f76324c = cls.getMethod("setHostname", String.class);
        this.f76325d = cls.getMethod("getAlpnSelectedProtocol", new Class[0]);
        this.f76326e = cls.getMethod("setAlpnProtocols", byte[].class);
    }

    @Override // tk.j
    public final boolean a() {
        int i10 = sk.b.f75802c;
        return false;
    }

    @Override // tk.j
    public final boolean b(SSLSocket sSLSocket) {
        return this.f76322a.isInstance(sSLSocket);
    }

    @Override // tk.j
    public final String c(SSLSocket sSLSocket) {
        if (!this.f76322a.isInstance(sSLSocket)) {
            return null;
        }
        try {
            byte[] bArr = (byte[]) this.f76325d.invoke(sSLSocket, new Object[0]);
            if (bArr != null) {
                return new String(bArr, C1150b.f5517b);
            }
            return null;
        } catch (IllegalAccessException e10) {
            throw new AssertionError(e10);
        } catch (InvocationTargetException e11) {
            Throwable cause = e11.getCause();
            if ((cause instanceof NullPointerException) && l.c(((NullPointerException) cause).getMessage(), "ssl == null")) {
                return null;
            }
            throw new AssertionError(e11);
        }
    }

    @Override // tk.j
    public final void d(SSLSocket sSLSocket, String str, List<? extends z> protocols) {
        l.g(protocols, "protocols");
        if (this.f76322a.isInstance(sSLSocket)) {
            try {
                this.f76323b.invoke(sSLSocket, Boolean.TRUE);
                if (str != null) {
                    this.f76324c.invoke(sSLSocket, str);
                }
                Method method = this.f76326e;
                sk.h hVar = sk.h.f75819a;
                method.invoke(sSLSocket, sk.h.a.b(protocols));
            } catch (IllegalAccessException e10) {
                throw new AssertionError(e10);
            } catch (InvocationTargetException e11) {
                throw new AssertionError(e11);
            }
        }
    }
}
