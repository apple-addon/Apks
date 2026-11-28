package Ge;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class a implements IInterface {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final IBinder f5396f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f5397g;

    public a(IBinder iBinder, String str) {
        this.f5396f = iBinder;
        this.f5397g = str;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f5396f;
    }
}
