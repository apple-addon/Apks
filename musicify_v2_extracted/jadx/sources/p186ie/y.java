package p186ie;

import android.os.Bundle;
import android.util.Log;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class y extends w {
    @Override // p186ie.w
    public final void a(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("data");
        if (bundle2 == null) {
            bundle2 = Bundle.EMPTY;
        }
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            toString();
            String.valueOf(bundle2);
        }
        this.f59832b.b(bundle2);
    }

    @Override // p186ie.w
    public final boolean b() {
        return false;
    }
}
