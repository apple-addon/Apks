package Fe;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements IInterface {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final IBinder f4401f;

    public e(IBinder iBinder) {
        this.f4401f = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f4401f;
    }
}
