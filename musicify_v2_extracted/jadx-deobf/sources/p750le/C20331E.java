package p750le;

import android.app.AlertDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import p001A0.C0012g;
import p144Ge.HandlerC1671f;

/* JADX INFO: renamed from: le.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20331E extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public Context f65987a;

    /* JADX INFO: renamed from: b */
    public final C0012g f65988b;

    public C20331E(C0012g c0012g) {
        this.f65988b = c0012g;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Uri data = intent.getData();
        if ("com.google.android.gms".equals(data != null ? data.getSchemeSpecificPart() : null)) {
            C0012g c0012g = this.f65988b;
            AbstractDialogInterfaceOnCancelListenerC20357c0 abstractDialogInterfaceOnCancelListenerC20357c0 = ((RunnableC20355b0) c0012g.f65b).f66037b;
            abstractDialogInterfaceOnCancelListenerC20357c0.f66039c.set(null);
            HandlerC1671f handlerC1671f = ((C20379s) abstractDialogInterfaceOnCancelListenerC20357c0).f66098g.f66046H;
            handlerC1671f.sendMessage(handlerC1671f.obtainMessage(3));
            AlertDialog alertDialog = (AlertDialog) c0012g.f64a;
            if (alertDialog.isShowing()) {
                alertDialog.dismiss();
            }
            synchronized (this) {
                try {
                    Context context2 = this.f65987a;
                    if (context2 != null) {
                        context2.unregisterReceiver(this);
                    }
                    this.f65987a = null;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }
}
