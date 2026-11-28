package p186ie;

import android.os.Bundle;
import android.util.Log;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class v extends w {
    @Override // p186ie.w
    public final void a(Bundle bundle) {
        if (!bundle.getBoolean("ack", false)) {
            c(new x("Invalid response to one way request", null));
            return;
        }
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            toString();
        }
        this.f59832b.b(null);
    }

    @Override // p186ie.w
    public final boolean b() {
        return true;
    }
}
