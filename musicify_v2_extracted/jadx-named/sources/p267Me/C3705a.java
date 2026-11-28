package p267Me;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: renamed from: Me.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C3705a implements IInterface {

    /* JADX INFO: renamed from: f */
    public final IBinder f12608f;

    public C3705a(IBinder iBinder) {
        this.f12608f = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f12608f;
    }
}
