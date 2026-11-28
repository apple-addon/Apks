package ie;

import android.os.Bundle;
import android.util.Log;

/* JADX INFO: renamed from: ie.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19170y extends AbstractC19168w {
    @Override // ie.AbstractC19168w
    /* JADX INFO: renamed from: a */
    public final void mo25389a(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("data");
        if (bundle2 == null) {
            bundle2 = Bundle.EMPTY;
        }
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            toString();
            String.valueOf(bundle2);
        }
        this.f61400b.m9686b(bundle2);
    }

    @Override // ie.AbstractC19168w
    /* JADX INFO: renamed from: b */
    public final boolean mo25390b() {
        return false;
    }
}
