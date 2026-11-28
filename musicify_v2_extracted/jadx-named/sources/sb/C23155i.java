package sb;

import ai.C8541r;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Request;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.ConnectException;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.zip.GZIPInputStream;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p087E.C0911a;
import p234L0.C3408a;
import p292Nj.C4111l;
import p721jk.AbstractC19577F;
import p721jk.C19575D;
import p721jk.C19600u;
import p721jk.InterfaceC19584e;
import p721jk.InterfaceC19585f;
import p852rb.C22942a;

/* JADX INFO: renamed from: sb.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23155i implements InterfaceC19585f {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C4111l f77322a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Throwable f77323b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Request f77324c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C19964F<InputStream> f77325d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C19964F<byte[]> f77326e;

    public C23155i(C4111l c4111l, Throwable th2, Request request, C19964F c19964f, C19964F c19964f2) {
        this.f77322a = c4111l;
        this.f77323b = th2;
        this.f77324c = request;
        this.f77325d = c19964f;
        this.f77326e = c19964f2;
    }

    @Override // p721jk.InterfaceC19585f
    public final void onFailure(InterfaceC19584e call, IOException iOException) {
        C19981l.m26525g(call, "call");
        C19600u c19600u = call.mo25996u().f62867a;
        C3408a.m5318w(iOException);
        C4111l c4111l = this.f77322a;
        if (!c4111l.isActive()) {
            C19600u c19600u2 = call.mo25996u().f62867a;
            return;
        }
        if ((iOException instanceof UnknownHostException) || (iOException instanceof ConnectException) || (iOException instanceof SocketException)) {
            iOException = new C22942a("Network unavailable", iOException);
        }
        StackTraceElement[] stackTrace = iOException.getStackTrace();
        C19981l.m26524f(stackTrace, "getStackTrace(...)");
        StackTraceElement[] stackTrace2 = this.f77323b.getStackTrace();
        C19981l.m26524f(stackTrace2, "getStackTrace(...)");
        iOException.setStackTrace((StackTraceElement[]) C20236f0.m26715F(stackTrace, stackTrace2));
        c4111l.resumeWith(C8541r.m11033a(iOException));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p721jk.InterfaceC19585f
    public final void onResponse(InterfaceC19584e call, C19575D c19575d) throws Throwable {
        C19981l.m26525g(call, "call");
        C4111l c4111l = this.f77322a;
        boolean zIsActive = c4111l.isActive();
        AbstractC19577F abstractC19577F = c19575d.f62888g;
        if (!zIsActive) {
            C19600u c19600u = call.mo25996u().f62867a;
            if (abstractC19577F != null) {
                abstractC19577F.close();
                return;
            }
            return;
        }
        InputStream inputStreamM25980a = abstractC19577F != null ? abstractC19577F.m25980a() : null;
        String strM25973b = C19575D.m25973b(AppleHeaderName.ContentEncoding, c19575d);
        boolean zEquals = strM25973b != null ? strM25973b.equals(AppleHeaderName.ContentTypeGzip) : false;
        Request request = this.f77324c;
        InputStream gZIPInputStream = inputStreamM25980a;
        if (zEquals) {
            gZIPInputStream = inputStreamM25980a;
            if (request.getMethod() != Request.Method.Head) {
                gZIPInputStream = new GZIPInputStream(inputStreamM25980a);
            }
        }
        T byteArrayInputStream = gZIPInputStream;
        if (request.getStreamMode()) {
            if (gZIPInputStream == null) {
                byteArrayInputStream = new ByteArrayInputStream(new byte[0]);
            }
            this.f77325d.f64587a = byteArrayInputStream;
        } else {
            byte[] bArrM1582o = C0911a.m1582o(gZIPInputStream);
            T t9 = bArrM1582o;
            if (bArrM1582o == null) {
                t9 = new byte[0];
            }
            this.f77326e.f64587a = t9;
        }
        c4111l.resumeWith(c19575d);
    }
}
