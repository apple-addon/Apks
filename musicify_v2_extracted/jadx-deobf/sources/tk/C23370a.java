package tk;

import android.annotation.SuppressLint;
import android.net.ssl.SSLSockets;
import java.io.IOException;
import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.C19981l;
import p721jk.EnumC19605z;
import sk.C23242h;

/* JADX INFO: renamed from: tk.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"NewApi"})
public final class C23370a implements InterfaceC23379j {
    @Override // tk.InterfaceC23379j
    /* JADX INFO: renamed from: a */
    public final boolean mo29672a() {
        C23242h c23242h = C23242h.f77556a;
        return C23242h.a.m29547c();
    }

    @Override // tk.InterfaceC23379j
    /* JADX INFO: renamed from: b */
    public final boolean mo29673b(SSLSocket sSLSocket) {
        return SSLSockets.isSupportedSocket(sSLSocket);
    }

    @Override // tk.InterfaceC23379j
    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: c */
    public final String mo29674c(SSLSocket sSLSocket) {
        String applicationProtocol = sSLSocket.getApplicationProtocol();
        if (applicationProtocol == null ? true : applicationProtocol.equals("")) {
            return null;
        }
        return applicationProtocol;
    }

    @Override // tk.InterfaceC23379j
    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: d */
    public final void mo29675d(SSLSocket sSLSocket, String str, List<? extends EnumC19605z> protocols) throws IOException {
        C19981l.m26525g(protocols, "protocols");
        try {
            SSLSockets.setUseSessionTickets(sSLSocket, true);
            SSLParameters sSLParameters = sSLSocket.getSSLParameters();
            C23242h c23242h = C23242h.f77556a;
            sSLParameters.setApplicationProtocols((String[]) C23242h.a.m29545a(protocols).toArray(new String[0]));
            sSLSocket.setSSLParameters(sSLParameters);
        } catch (IllegalArgumentException e10) {
            throw new IOException("Android internal error", e10);
        }
    }
}
