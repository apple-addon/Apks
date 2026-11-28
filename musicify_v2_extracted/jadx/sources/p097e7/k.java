package p097e7;

import Pb.e;
import com.apple.android.music.foothill.impl.a;
import com.apple.android.music.foothill.javanative.ADIInterface;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.IntPointer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class k implements INativeAnisetteProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f57171a;

    public k(a aVar) {
        this.f57171a = aVar;
    }

    @Override // com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider
    /* JADX INFO: renamed from: eraseProvisioning-VKZWuLQ */
    public final Expected<Unit> mo218eraseProvisioningVKZWuLQ(long j10) {
        this.f57171a.c(j10);
        return new Expected.Success(Unit.f62964a);
    }

    @Override // com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider
    /* JADX INFO: renamed from: finishProvisioning-E0BElUM */
    public final Expected<Unit> mo219finishProvisioningE0BElUM(long j10, byte[] ptm, byte[] tk2) {
        l.g(ptm, "ptm");
        l.g(tk2, "tk");
        this.f57171a.b(ptm, tk2);
        return new Expected.Success(Unit.f62964a);
    }

    @Override // com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider
    /* JADX INFO: renamed from: request-VKZWuLQ */
    public final Expected<INativeAnisetteProvider.OTPResponse> mo220requestVKZWuLQ(long j10) {
        S8.a aVarA = this.f57171a.a(j10);
        return new Expected.Success(new INativeAnisetteProvider.OTPResponse(aVarA.f19182a, aVarA.f19183b));
    }

    @Override // com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider
    /* JADX INFO: renamed from: startProvisioning-4PLdz1A */
    public final Expected<INativeAnisetteProvider.StartProvisionResponse> mo221startProvisioning4PLdz1A(long j10, byte[] spim) {
        l.g(spim, "spim");
        return new Expected.Success(new INativeAnisetteProvider.StartProvisionResponse(0L, this.f57171a.e(j10, spim), null));
    }

    @Override // com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider
    /* JADX INFO: renamed from: synchronize-4PLdz1A */
    public final Expected<INativeAnisetteProvider.SyncResponse> mo222synchronize4PLdz1A(long j10, byte[] sim) {
        l.g(sim, "sim");
        BytePointer bytePointer = new BytePointer();
        IntPointer intPointer = new IntPointer(1);
        BytePointer bytePointer2 = new BytePointer();
        IntPointer intPointer2 = new IntPointer(1);
        ADIInterface.Companion companion = ADIInterface.f43113a;
        H1.a.n(companion.ADISynchronize(j10, sim, sim.length, bytePointer, intPointer, bytePointer2, intPointer2));
        byte[] bArrF = e.f(bytePointer, intPointer.get());
        byte[] bArrF2 = e.f(bytePointer2, intPointer2.get());
        companion.ADIStorageDispose(bytePointer);
        companion.ADIStorageDispose(bytePointer2);
        return new Expected.Success(new INativeAnisetteProvider.SyncResponse(bArrF, bArrF2));
    }

    @Override // com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider
    /* JADX INFO: renamed from: dispose-VKZWuLQ */
    public final void mo217disposeVKZWuLQ(long j10) {
    }
}
