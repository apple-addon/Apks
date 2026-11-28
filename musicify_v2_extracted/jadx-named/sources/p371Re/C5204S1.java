package p371Re;

import java.io.IOException;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: Re.S1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C5204S1 implements InterfaceC5365u2 {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ C5155I1 f17855a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ AtomicReference f17856b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ C5201R3 f17857c;

    @Override // p371Re.InterfaceC5365u2
    /* JADX INFO: renamed from: a */
    public final void mo2664a(int i10, IOException iOException, byte[] bArr) {
        EnumC5126C2 enumC5126C2;
        C5155I1 c5155i1 = this.f17855a;
        AtomicReference atomicReference = this.f17856b;
        C5201R3 c5201r3 = this.f17857c;
        c5155i1.mo7517g();
        if ((i10 == 200 || i10 == 204 || i10 == 304) && iOException == null) {
            c5155i1.mo7589j().f18220H.m7867a(Long.valueOf(c5201r3.f17838a), "[sgtm] Upload succeeded for row_id");
            enumC5126C2 = EnumC5126C2.SUCCESS;
        } else {
            c5155i1.mo7589j().f18227j.m7870d("[sgtm] Upload failed for row_id. response, exception", Long.valueOf(c5201r3.f17838a), Integer.valueOf(i10), iOException);
            enumC5126C2 = Arrays.asList(C5153I.f17624u.m7600a(null).split(",")).contains(String.valueOf(i10)) ? EnumC5126C2.BACKOFF : EnumC5126C2.FAILURE;
        }
        C5166K2 c5166k2M7598s = c5155i1.f18376a.m7598s();
        C5278g c5278g = new C5278g(c5201r3.f17838a, enumC5126C2.m7423a(), c5201r3.f17843f);
        c5166k2M7598s.mo7517g();
        c5166k2M7598s.m7749n();
        C5307k4 c5307k4M7489B = c5166k2M7598s.m7489B(true);
        RunnableC5191P2 runnableC5191P2 = new RunnableC5191P2();
        runnableC5191P2.f17786a = c5166k2M7598s;
        runnableC5191P2.f17787b = c5307k4M7489B;
        runnableC5191P2.f17788c = c5278g;
        c5166k2M7598s.m7494t(runnableC5191P2);
        c5155i1.mo7589j().f18220H.m7869c("[sgtm] Updated status for row_id", Long.valueOf(c5201r3.f17838a), enumC5126C2);
        synchronized (atomicReference) {
            atomicReference.set(enumC5126C2);
            atomicReference.notifyAll();
        }
    }
}
