package p080De;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: renamed from: De.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0849b implements IInterface {

    /* JADX INFO: renamed from: f */
    public final IBinder f2856f;

    public C0849b(IBinder iBinder) {
        this.f2856f = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f2856f;
    }
}
