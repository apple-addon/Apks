package p104ee;

import Gj.w;
import Y9.h;
import android.content.Context;
import com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest;
import java.util.concurrent.Semaphore;
import kotlin.jvm.internal.F;
import kotlin.jvm.internal.l;
import p139g7.e;
import p265me.a;
import p366rg.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f57265a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f57266b;

    public j(a aVar) {
        this.f57265a = aVar == null ? null : aVar.f65467b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public byte[] a(byte[] bArr) throws InterruptedException {
        l.g((e) this.f57265a, "<this>");
        Context context = (Context) this.f57266b;
        Semaphore semaphore = new Semaphore(0);
        F f10 = new F();
        FPDILicenseRequest fPDILicenseRequest = new FPDILicenseRequest(context, bArr, new h(f10, 3, semaphore));
        fPDILicenseRequest.generateChallenge();
        semaphore.acquire();
        T t9 = f10.f62969a;
        if (t9 == 0 || ((byte[]) t9).length == 0) {
            FPDILicenseRequest.Companion companion = FPDILicenseRequest.INSTANCE;
            byte[] bArr2 = (byte[]) f10.f62969a;
            Exception exc = new Exception("Invalid license challenge size: " + (bArr2 != null ? Integer.valueOf(bArr2.length) : null), fPDILicenseRequest.getLastFailure());
            b.a aVar = new b.a();
            aVar.c("pssh", w.w(com.apple.android.music.storeapi.bplist.e.b(bArr)));
            companion.recordNonFatal(context, exc, aVar);
        }
        T t10 = f10.f62969a;
        if (t10 != 0) {
            int length = ((byte[]) t10).length;
        }
        byte[] bArr3 = (byte[]) t10;
        if (bArr3 == null) {
            return new byte[0];
        }
        w.w(com.apple.android.music.storeapi.bplist.e.b(bArr3));
        return bArr3;
    }

    public j(e eVar, Context context) {
        this.f57265a = eVar;
        this.f57266b = context;
    }
}
