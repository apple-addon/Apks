package Re;

import java.io.IOException;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class S1 implements InterfaceC1988u2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ I1 f17626a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ AtomicReference f17627b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ R3 f17628c;

    @Override // Re.InterfaceC1988u2
    public final void a(int i10, IOException iOException, byte[] bArr) {
        C2 c10;
        I1 i11 = this.f17626a;
        AtomicReference atomicReference = this.f17627b;
        R3 r10 = this.f17628c;
        i11.g();
        if ((i10 == 200 || i10 == 204 || i10 == 304) && iOException == null) {
            i11.j().f17987H.a(Long.valueOf(r10.f17609a), "[sgtm] Upload succeeded for row_id");
            c10 = C2.SUCCESS;
        } else {
            i11.j().f17994j.d("[sgtm] Upload failed for row_id. response, exception", Long.valueOf(r10.f17609a), Integer.valueOf(i10), iOException);
            c10 = Arrays.asList(I.f17402u.a(null).split(",")).contains(String.valueOf(i10)) ? C2.BACKOFF : C2.FAILURE;
        }
        K2 k2S = i11.f18141a.s();
        C1916g c1916g = new C1916g(r10.f17609a, c10.a(), r10.f17614f);
        k2S.g();
        k2S.n();
        k4 k4VarB = k2S.B(true);
        P2 p8 = new P2();
        p8.f17558a = k2S;
        p8.f17559b = k4VarB;
        p8.f17560c = c1916g;
        k2S.t(p8);
        i11.j().f17987H.c("[sgtm] Updated status for row_id", Long.valueOf(r10.f17609a), c10);
        synchronized (atomicReference) {
            atomicReference.set(c10);
            atomicReference.notifyAll();
        }
    }
}
