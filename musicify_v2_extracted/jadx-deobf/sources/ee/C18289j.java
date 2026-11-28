package ee;

import android.content.Context;
import com.apple.android.music.playback.player.drm.fpdi.FPDILicenseRequest;
import com.apple.android.music.storeapi.bplist.C15329e;
import java.util.concurrent.Semaphore;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import me.C20653a;
import p149Gj.C1732w;
import p507Y9.C7957h;
import p655g7.C18687e;
import p856rg.C22988b;

/* JADX INFO: renamed from: ee.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18289j {

    /* JADX INFO: renamed from: a */
    public final Object f58782a;

    /* JADX INFO: renamed from: b */
    public Object f58783b;

    public C18289j(C20653a c20653a) {
        this.f58782a = c20653a == null ? null : c20653a.f67123b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public byte[] m24301a(byte[] bArr) throws InterruptedException {
        C19981l.m26525g((C18687e) this.f58782a, "<this>");
        Context context = (Context) this.f58783b;
        Semaphore semaphore = new Semaphore(0);
        C19964F c19964f = new C19964F();
        FPDILicenseRequest fPDILicenseRequest = new FPDILicenseRequest(context, bArr, new C7957h(c19964f, 3, semaphore));
        fPDILicenseRequest.generateChallenge();
        semaphore.acquire();
        T t9 = c19964f.f64587a;
        if (t9 == 0 || ((byte[]) t9).length == 0) {
            FPDILicenseRequest.Companion companion = FPDILicenseRequest.INSTANCE;
            byte[] bArr2 = (byte[]) c19964f.f64587a;
            Exception exc = new Exception("Invalid license challenge size: " + (bArr2 != null ? Integer.valueOf(bArr2.length) : null), fPDILicenseRequest.getLastFailure());
            C22988b.a aVar = new C22988b.a();
            aVar.m29325c("pssh", C1732w.m2978w(C15329e.m19205b(bArr)));
            companion.recordNonFatal(context, exc, aVar);
        }
        T t10 = c19964f.f64587a;
        if (t10 != 0) {
            int length = ((byte[]) t10).length;
        }
        byte[] bArr3 = (byte[]) t10;
        if (bArr3 == null) {
            return new byte[0];
        }
        C1732w.m2978w(C15329e.m19205b(bArr3));
        return bArr3;
    }

    public C18289j(C18687e c18687e, Context context) {
        this.f58782a = c18687e;
        this.f58783b = context;
    }
}
