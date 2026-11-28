package p382sb;

import L0.a;
import Nj.C1709l;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Request;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.ConnectException;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.zip.GZIPInputStream;
import jk.D;
import jk.InterfaceC5166e;
import jk.InterfaceC5167f;
import jk.u;
import kotlin.jvm.internal.F;
import kotlin.jvm.internal.l;
import p020ai.r;
import p242la.C5335f0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class i implements InterfaceC5167f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1709l f75588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Throwable f75589b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Request f75590c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ F<InputStream> f75591d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ F<byte[]> f75592e;

    public i(C1709l c1709l, Throwable th2, Request request, F f10, F f11) {
        this.f75588a = c1709l;
        this.f75589b = th2;
        this.f75590c = request;
        this.f75591d = f10;
        this.f75592e = f11;
    }

    @Override // jk.InterfaceC5167f
    public final void onFailure(InterfaceC5166e call, IOException iOException) {
        l.g(call, "call");
        u uVar = call.u().f61278a;
        a.w(iOException);
        C1709l c1709l = this.f75588a;
        if (!c1709l.isActive()) {
            u uVar2 = call.u().f61278a;
            return;
        }
        if ((iOException instanceof UnknownHostException) || (iOException instanceof ConnectException) || (iOException instanceof SocketException)) {
            iOException = new p361rb.a("Network unavailable", iOException);
        }
        StackTraceElement[] stackTrace = iOException.getStackTrace();
        l.f(stackTrace, "getStackTrace(...)");
        StackTraceElement[] stackTrace2 = this.f75589b.getStackTrace();
        l.f(stackTrace2, "getStackTrace(...)");
        iOException.setStackTrace((StackTraceElement[]) C5335f0.F(stackTrace, stackTrace2));
        c1709l.resumeWith(r.a(iOException));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jk.InterfaceC5167f
    public final void onResponse(InterfaceC5166e call, D d10) throws Throwable {
        l.g(call, "call");
        C1709l c1709l = this.f75588a;
        boolean zIsActive = c1709l.isActive();
        jk.F f10 = d10.f61299g;
        if (!zIsActive) {
            u uVar = call.u().f61278a;
            if (f10 != null) {
                f10.close();
                return;
            }
            return;
        }
        InputStream inputStreamA = f10 != null ? f10.a() : null;
        String strB = D.b(AppleHeaderName.ContentEncoding, d10);
        boolean zEquals = strB != null ? strB.equals(AppleHeaderName.ContentTypeGzip) : false;
        Request request = this.f75590c;
        InputStream gZIPInputStream = inputStreamA;
        if (zEquals) {
            gZIPInputStream = inputStreamA;
            if (request.getMethod() != Request.Method.Head) {
                gZIPInputStream = new GZIPInputStream(inputStreamA);
            }
        }
        T byteArrayInputStream = gZIPInputStream;
        if (request.getStreamMode()) {
            if (gZIPInputStream == null) {
                byteArrayInputStream = new ByteArrayInputStream(new byte[0]);
            }
            this.f75591d.f62969a = byteArrayInputStream;
        } else {
            byte[] bArrO = E.a.o(gZIPInputStream);
            T t9 = bArrO;
            if (bArrO == null) {
                t9 = new byte[0];
            }
            this.f75592e.f62969a = t9;
        }
        c1709l.resumeWith(d10);
    }
}
