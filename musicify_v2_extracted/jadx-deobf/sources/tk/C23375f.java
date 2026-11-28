package tk;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1711b;
import p721jk.EnumC19605z;
import sk.C23236b;
import sk.C23242h;

/* JADX INFO: renamed from: tk.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C23375f implements InterfaceC23379j {

    /* JADX INFO: renamed from: f */
    public static final C23374e f78067f = new C23374e();

    /* JADX INFO: renamed from: a */
    public final Class<? super SSLSocket> f78068a;

    /* JADX INFO: renamed from: b */
    public final Method f78069b;

    /* JADX INFO: renamed from: c */
    public final Method f78070c;

    /* JADX INFO: renamed from: d */
    public final Method f78071d;

    /* JADX INFO: renamed from: e */
    public final Method f78072e;

    public C23375f(Class<? super SSLSocket> cls) throws NoSuchMethodException {
        this.f78068a = cls;
        Method declaredMethod = cls.getDeclaredMethod("setUseSessionTickets", Boolean.TYPE);
        C19981l.m26524f(declaredMethod, "sslSocketClass.getDeclar…:class.javaPrimitiveType)");
        this.f78069b = declaredMethod;
        this.f78070c = cls.getMethod("setHostname", String.class);
        this.f78071d = cls.getMethod("getAlpnSelectedProtocol", new Class[0]);
        this.f78072e = cls.getMethod("setAlpnProtocols", byte[].class);
    }

    @Override // tk.InterfaceC23379j
    /* JADX INFO: renamed from: a */
    public final boolean mo29672a() {
        int i10 = C23236b.f77539c;
        return false;
    }

    @Override // tk.InterfaceC23379j
    /* JADX INFO: renamed from: b */
    public final boolean mo29673b(SSLSocket sSLSocket) {
        return this.f78068a.isInstance(sSLSocket);
    }

    @Override // tk.InterfaceC23379j
    /* JADX INFO: renamed from: c */
    public final String mo29674c(SSLSocket sSLSocket) {
        if (!this.f78068a.isInstance(sSLSocket)) {
            return null;
        }
        try {
            byte[] bArr = (byte[]) this.f78071d.invoke(sSLSocket, new Object[0]);
            if (bArr != null) {
                return new String(bArr, C1711b.f5563b);
            }
            return null;
        } catch (IllegalAccessException e10) {
            throw new AssertionError(e10);
        } catch (InvocationTargetException e11) {
            Throwable cause = e11.getCause();
            if ((cause instanceof NullPointerException) && C19981l.m26521c(((NullPointerException) cause).getMessage(), "ssl == null")) {
                return null;
            }
            throw new AssertionError(e11);
        }
    }

    @Override // tk.InterfaceC23379j
    /* JADX INFO: renamed from: d */
    public final void mo29675d(SSLSocket sSLSocket, String str, List<? extends EnumC19605z> protocols) {
        C19981l.m26525g(protocols, "protocols");
        if (this.f78068a.isInstance(sSLSocket)) {
            try {
                this.f78069b.invoke(sSLSocket, Boolean.TRUE);
                if (str != null) {
                    this.f78070c.invoke(sSLSocket, str);
                }
                Method method = this.f78072e;
                C23242h c23242h = C23242h.f77556a;
                method.invoke(sSLSocket, C23242h.a.m29546b(protocols));
            } catch (IllegalAccessException e10) {
                throw new AssertionError(e10);
            } catch (InvocationTargetException e11) {
                throw new AssertionError(e11);
            }
        }
    }
}
