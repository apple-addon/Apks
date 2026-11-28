package G6;

import android.content.Context;
import android.content.IntentFilter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public enum f {
    INSTANCE;

    private final e receiver;

    f() {
        e eVar = new e();
        eVar.f5060a = false;
        this.receiver = eVar;
    }

    public final void a(Context context) {
        e eVar = this.receiver;
        if (eVar.f5060a) {
            return;
        }
        eVar.f5060a = true;
        context.getApplicationContext().registerReceiver(this.receiver, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
    }

    public final void e(Context context) {
        try {
            if (this.receiver.f5060a) {
                context.getApplicationContext().unregisterReceiver(this.receiver);
                this.receiver.f5060a = false;
            }
        } catch (Exception unused) {
        }
    }
}
