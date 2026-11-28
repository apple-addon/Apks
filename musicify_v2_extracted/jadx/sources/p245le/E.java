package p245le;

import A0.g;
import Ge.f;
import android.app.AlertDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class E extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f64345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f64346b;

    public E(g gVar) {
        this.f64346b = gVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Uri data = intent.getData();
        if ("com.google.android.gms".equals(data != null ? data.getSchemeSpecificPart() : null)) {
            g gVar = this.f64346b;
            c0 c0Var = ((b0) gVar.f105b).f64394b;
            c0Var.f64396c.set(null);
            f fVar = ((C5413s) c0Var).f64454g.f64403H;
            fVar.sendMessage(fVar.obtainMessage(3));
            AlertDialog alertDialog = (AlertDialog) gVar.f104a;
            if (alertDialog.isShowing()) {
                alertDialog.dismiss();
            }
            synchronized (this) {
                try {
                    Context context2 = this.f64345a;
                    if (context2 != null) {
                        context2.unregisterReceiver(this);
                    }
                    this.f64345a = null;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }
}
