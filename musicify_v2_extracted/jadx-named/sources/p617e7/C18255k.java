package p617e7;

import com.apple.android.music.foothill.impl.C12379a;
import com.apple.android.music.foothill.javanative.ADIInterface;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.IntPointer;
import p152H1.C1865a;
import p326Pb.C4603e;
import p386S8.C5752a;

/* JADX INFO: renamed from: e7.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C18255k implements INativeAnisetteProvider {

    /* JADX INFO: renamed from: a */
    public final C12379a f58686a;

    public C18255k(C12379a c12379a) {
        this.f58686a = c12379a;
    }

    @Override // com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider
    /* JADX INFO: renamed from: eraseProvisioning-VKZWuLQ */
    public final Expected<Unit> mo32523eraseProvisioningVKZWuLQ(long j10) {
        this.f58686a.m16339c(j10);
        return new Expected.Success(Unit.f64582a);
    }

    @Override // com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider
    /* JADX INFO: renamed from: finishProvisioning-E0BElUM */
    public final Expected<Unit> mo32524finishProvisioningE0BElUM(long j10, byte[] ptm, byte[] tk2) {
        C19981l.m26525g(ptm, "ptm");
        C19981l.m26525g(tk2, "tk");
        this.f58686a.m16338b(ptm, tk2);
        return new Expected.Success(Unit.f64582a);
    }

    @Override // com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider
    /* JADX INFO: renamed from: request-VKZWuLQ */
    public final Expected<INativeAnisetteProvider.OTPResponse> mo32525requestVKZWuLQ(long j10) {
        C5752a c5752aM16337a = this.f58686a.m16337a(j10);
        return new Expected.Success(new INativeAnisetteProvider.OTPResponse(c5752aM16337a.f19429a, c5752aM16337a.f19430b));
    }

    @Override // com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider
    /* JADX INFO: renamed from: startProvisioning-4PLdz1A */
    public final Expected<INativeAnisetteProvider.StartProvisionResponse> mo32526startProvisioning4PLdz1A(long j10, byte[] spim) {
        C19981l.m26525g(spim, "spim");
        return new Expected.Success(new INativeAnisetteProvider.StartProvisionResponse(0L, this.f58686a.m16341e(j10, spim), null));
    }

    @Override // com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider
    /* JADX INFO: renamed from: synchronize-4PLdz1A */
    public final Expected<INativeAnisetteProvider.SyncResponse> mo32527synchronize4PLdz1A(long j10, byte[] sim) {
        C19981l.m26525g(sim, "sim");
        BytePointer bytePointer = new BytePointer();
        IntPointer intPointer = new IntPointer(1);
        BytePointer bytePointer2 = new BytePointer();
        IntPointer intPointer2 = new IntPointer(1);
        ADIInterface.Companion companion = ADIInterface.f44327a;
        C1865a.m3098n(companion.ADISynchronize(j10, sim, sim.length, bytePointer, intPointer, bytePointer2, intPointer2));
        byte[] bArrM6905f = C4603e.m6905f(bytePointer, intPointer.get());
        byte[] bArrM6905f2 = C4603e.m6905f(bytePointer2, intPointer2.get());
        companion.ADIStorageDispose(bytePointer);
        companion.ADIStorageDispose(bytePointer2);
        return new Expected.Success(new INativeAnisetteProvider.SyncResponse(bArrM6905f, bArrM6905f2));
    }

    @Override // com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider
    /* JADX INFO: renamed from: dispose-VKZWuLQ */
    public final void mo32522disposeVKZWuLQ(long j10) {
    }
}
