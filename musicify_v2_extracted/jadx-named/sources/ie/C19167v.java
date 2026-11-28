package ie;

import android.os.Bundle;
import android.util.Log;

/* JADX INFO: renamed from: ie.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19167v extends AbstractC19168w {
    @Override // ie.AbstractC19168w
    /* JADX INFO: renamed from: a */
    public final void mo25389a(Bundle bundle) {
        if (!bundle.getBoolean("ack", false)) {
            m25391c(new C19169x("Invalid response to one way request", null));
            return;
        }
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            toString();
        }
        this.f61400b.m9686b(null);
    }

    @Override // ie.AbstractC19168w
    /* JADX INFO: renamed from: b */
    public final boolean mo25390b() {
        return true;
    }
}
