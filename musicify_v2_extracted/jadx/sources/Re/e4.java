package Re;

import android.app.BroadcastOptions;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.SystemClock;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e4 extends AbstractC1990v {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c4 f17820e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e4(c4 c4Var, InterfaceC1997w1 interfaceC1997w1) {
        super(interfaceC1997w1);
        this.f17820e = c4Var;
    }

    @Override // Re.AbstractC1990v
    public final void c() {
        c4 c4Var = this.f17820e;
        c4Var.k().g();
        String str = (String) c4Var.f17748Q.pollFirst();
        if (str != null) {
            c4Var.b().getClass();
            c4Var.f17776k0 = SystemClock.elapsedRealtime();
            c4Var.j().f17987H.a(str, "Sending trigger URI notification to app");
            Intent intent = new Intent();
            intent.setAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
            intent.setPackage(str);
            Context context = c4Var.f17778x.f17583a;
            if (Build.VERSION.SDK_INT < 34) {
                context.sendBroadcast(intent);
            } else {
                context.sendBroadcast(intent, null, BroadcastOptions.makeBasic().setShareIdentityEnabled(true).toBundle());
            }
        }
        c4Var.J();
    }
}
