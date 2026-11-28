package p136G6;

import android.content.Context;
import android.content.IntentFilter;

/* JADX INFO: renamed from: G6.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC1567f {
    INSTANCE;

    private final C1566e receiver;

    EnumC1567f() {
        C1566e c1566e = new C1566e();
        c1566e.f5098a = false;
        this.receiver = c1566e;
    }

    /* JADX INFO: renamed from: a */
    public final void m2668a(Context context) {
        C1566e c1566e = this.receiver;
        if (c1566e.f5098a) {
            return;
        }
        c1566e.f5098a = true;
        context.getApplicationContext().registerReceiver(this.receiver, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
    }

    /* JADX INFO: renamed from: e */
    public final void m2669e(Context context) {
        try {
            if (this.receiver.f5098a) {
                context.getApplicationContext().unregisterReceiver(this.receiver);
                this.receiver.f5098a = false;
            }
        } catch (Exception unused) {
        }
    }
}
