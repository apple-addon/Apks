package Me;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class a implements IInterface {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final IBinder f12456f;

    public a(IBinder iBinder) {
        this.f12456f = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f12456f;
    }
}
