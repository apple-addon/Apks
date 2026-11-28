package p014Ae;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: renamed from: Ae.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0129a implements InterfaceC0131c, IInterface {

    /* JADX INFO: renamed from: f */
    public final IBinder f445f;

    public C0129a(IBinder iBinder) {
        this.f445f = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f445f;
    }
}
