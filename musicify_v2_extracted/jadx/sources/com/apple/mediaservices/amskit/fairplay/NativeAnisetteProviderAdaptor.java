package com.apple.mediaservices.amskit.fairplay;

import Ba.C0974q;
import I.U0;
import K.f1;
import com.apple.mediaservices.amskit.accounts.AccountProperties;
import com.apple.mediaservices.amskit.bindings.DataBuffer;
import com.apple.mediaservices.amskit.bindings.DataBufferView;
import com.apple.mediaservices.amskit.bindings.Error;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.ExpectedKt;
import com.apple.mediaservices.amskit.bindings.ExpectedOTPResponse;
import com.apple.mediaservices.amskit.bindings.ExpectedStartProvisionResponse;
import com.apple.mediaservices.amskit.bindings.ExpectedSyncResponse;
import com.apple.mediaservices.amskit.bindings.ExpectedUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import p020ai.n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Name({"INativeAnisetteProvider"})
@Namespace("AMSCore")
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\tH\u0016J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\rH\u0016J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\tH\u0016J \u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/apple/mediaservices/amskit/fairplay/NativeAnisetteProviderAdaptor;", "Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider;", "anisetteProvider", "Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;", "<init>", "(Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;)V", "request", "Lcom/apple/mediaservices/amskit/bindings/ExpectedOTPResponse;", AccountProperties.DSID, "", "synchronize", "Lcom/apple/mediaservices/amskit/bindings/ExpectedSyncResponse;", "sim", "Lcom/apple/mediaservices/amskit/bindings/DataBufferView;", "dispose", "", "sessionId", "startProvisioning", "Lcom/apple/mediaservices/amskit/bindings/ExpectedStartProvisionResponse;", "spim", "eraseProvisioning", "Lcom/apple/mediaservices/amskit/bindings/ExpectedUnit;", "finishProvisioning", "ptm", "tk", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NativeAnisetteProviderAdaptor extends com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider {
    private final INativeAnisetteProvider anisetteProvider;

    public NativeAnisetteProviderAdaptor(INativeAnisetteProvider anisetteProvider) {
        l.g(anisetteProvider, "anisetteProvider");
        this.anisetteProvider = anisetteProvider;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider.OTPResponse request$lambda$3$lambda$2(INativeAnisetteProvider.OTPResponse it) {
        l.g(it, "it");
        com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider.OTPResponse oTPResponse = new com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider.OTPResponse();
        oTPResponse.mid(new DataBuffer(it.getMid()));
        oTPResponse.otp(new DataBuffer(it.getOtp()));
        return oTPResponse;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider.StartProvisionResponse startProvisioning$lambda$13$lambda$12(INativeAnisetteProvider.StartProvisionResponse it) {
        l.g(it, "it");
        com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider.StartProvisionResponse startProvisionResponse = new com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider.StartProvisionResponse();
        startProvisionResponse.sessionId(it.getSessionId());
        startProvisionResponse.cpim(new DataBuffer(it.getCpim()));
        return startProvisionResponse;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider.SyncResponse synchronize$lambda$8$lambda$7(INativeAnisetteProvider.SyncResponse it) {
        l.g(it, "it");
        com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider.SyncResponse syncResponse = new com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider.SyncResponse();
        syncResponse.mid(new DataBuffer(it.getMid()));
        syncResponse.srm(new DataBuffer(it.getSrm()));
        return syncResponse;
    }

    @Override // com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider
    public void dispose(long sessionId) {
        this.anisetteProvider.mo217disposeVKZWuLQ(sessionId);
    }

    @Override // com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider
    public ExpectedUnit eraseProvisioning(long dsid) {
        Expected.Companion companion = Expected.INSTANCE;
        try {
            Expected<Unit> expectedMo218eraseProvisioningVKZWuLQ = this.anisetteProvider.mo218eraseProvisioningVKZWuLQ(dsid);
            if (expectedMo218eraseProvisioningVKZWuLQ instanceof Expected.Failure) {
                return new ExpectedUnit(Error.INSTANCE.exceptionToError(((Expected.Failure) expectedMo218eraseProvisioningVKZWuLQ).getException()));
            }
            if (expectedMo218eraseProvisioningVKZWuLQ instanceof Expected.Success) {
                return new ExpectedUnit((Unit) ((Expected.Success) expectedMo218eraseProvisioningVKZWuLQ).getValue());
            }
            throw new n();
        } catch (Throwable th2) {
            return new ExpectedUnit(Error.INSTANCE.exceptionToError(th2));
        }
    }

    @Override // com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider
    public ExpectedUnit finishProvisioning(long sessionId, DataBufferView ptm, DataBufferView tk2) {
        l.g(ptm, "ptm");
        l.g(tk2, "tk");
        Expected.Companion companion = Expected.INSTANCE;
        try {
            Expected<Unit> expectedMo219finishProvisioningE0BElUM = this.anisetteProvider.mo219finishProvisioningE0BElUM(sessionId, ptm.getData(), tk2.getData());
            if (expectedMo219finishProvisioningE0BElUM instanceof Expected.Failure) {
                return new ExpectedUnit(Error.INSTANCE.exceptionToError(((Expected.Failure) expectedMo219finishProvisioningE0BElUM).getException()));
            }
            if (expectedMo219finishProvisioningE0BElUM instanceof Expected.Success) {
                return new ExpectedUnit((Unit) ((Expected.Success) expectedMo219finishProvisioningE0BElUM).getValue());
            }
            throw new n();
        } catch (Throwable th2) {
            return new ExpectedUnit(Error.INSTANCE.exceptionToError(th2));
        }
    }

    @Override // com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider
    public ExpectedOTPResponse request(long dsid) {
        Expected.Companion companion = Expected.INSTANCE;
        try {
            Expected map = ExpectedKt.map(this.anisetteProvider.mo220requestVKZWuLQ(dsid), new f1(3));
            if (map instanceof Expected.Failure) {
                return new ExpectedOTPResponse(Error.INSTANCE.exceptionToError(((Expected.Failure) map).getException()));
            }
            if (map instanceof Expected.Success) {
                return new ExpectedOTPResponse((com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider.OTPResponse) ((Expected.Success) map).getValue());
            }
            throw new n();
        } catch (Throwable th2) {
            return new ExpectedOTPResponse(Error.INSTANCE.exceptionToError(th2));
        }
    }

    @Override // com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider
    public ExpectedStartProvisionResponse startProvisioning(long dsid, DataBufferView spim) {
        l.g(spim, "spim");
        Expected.Companion companion = Expected.INSTANCE;
        try {
            Expected map = ExpectedKt.map(this.anisetteProvider.mo221startProvisioning4PLdz1A(dsid, spim.getData()), new U0(5));
            if (map instanceof Expected.Failure) {
                return new ExpectedStartProvisionResponse(Error.INSTANCE.exceptionToError(((Expected.Failure) map).getException()));
            }
            if (map instanceof Expected.Success) {
                return new ExpectedStartProvisionResponse((com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider.StartProvisionResponse) ((Expected.Success) map).getValue());
            }
            throw new n();
        } catch (Throwable th2) {
            return new ExpectedStartProvisionResponse(Error.INSTANCE.exceptionToError(th2));
        }
    }

    @Override // com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider
    public ExpectedSyncResponse synchronize(long dsid, DataBufferView sim) {
        l.g(sim, "sim");
        Expected.Companion companion = Expected.INSTANCE;
        try {
            Expected map = ExpectedKt.map(this.anisetteProvider.mo222synchronize4PLdz1A(dsid, sim.getData()), new C0974q(5));
            if (map instanceof Expected.Failure) {
                return new ExpectedSyncResponse(Error.INSTANCE.exceptionToError(((Expected.Failure) map).getException()));
            }
            if (map instanceof Expected.Success) {
                return new ExpectedSyncResponse((com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider.SyncResponse) ((Expected.Success) map).getValue());
            }
            throw new n();
        } catch (Throwable th2) {
            return new ExpectedSyncResponse(Error.INSTANCE.exceptionToError(th2));
        }
    }
}
