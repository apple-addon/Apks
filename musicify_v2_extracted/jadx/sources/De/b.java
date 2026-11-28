package De;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements IInterface {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final IBinder f2854f;

    public b(IBinder iBinder) {
        this.f2854f = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f2854f;
    }
}
