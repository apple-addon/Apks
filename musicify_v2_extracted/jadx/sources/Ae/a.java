package Ae;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements c, IInterface {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final IBinder f474f;

    public a(IBinder iBinder) {
        this.f474f = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f474f;
    }
}
