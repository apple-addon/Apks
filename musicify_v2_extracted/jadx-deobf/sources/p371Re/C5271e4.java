package p371Re;

import android.app.BroadcastOptions;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.SystemClock;

/* JADX INFO: renamed from: Re.e4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5271e4 extends AbstractC5368v {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C5259c4 f18051e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5271e4(C5259c4 c5259c4, InterfaceC5376w1 interfaceC5376w1) {
        super(interfaceC5376w1);
        this.f18051e = c5259c4;
    }

    @Override // p371Re.AbstractC5368v
    /* JADX INFO: renamed from: c */
    public final void mo7454c() {
        C5259c4 c5259c4 = this.f18051e;
        c5259c4.mo7590k().mo7517g();
        String str = (String) c5259c4.f17978Q.pollFirst();
        if (str != null) {
            c5259c4.mo7586b().getClass();
            c5259c4.f18006k0 = SystemClock.elapsedRealtime();
            c5259c4.mo7589j().f18220H.m7867a(str, "Sending trigger URI notification to app");
            Intent intent = new Intent();
            intent.setAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
            intent.setPackage(str);
            Context context = c5259c4.f18009x.f17811a;
            if (Build.VERSION.SDK_INT < 34) {
                context.sendBroadcast(intent);
            } else {
                context.sendBroadcast(intent, null, BroadcastOptions.makeBasic().setShareIdentityEnabled(true).toBundle());
            }
        }
        c5259c4.m7668J();
    }
}
