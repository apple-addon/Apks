package Je;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: renamed from: Je.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C1498a implements IInterface {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final IBinder f9349f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f9350g;

    public C1498a(IBinder iBinder, String str) {
        this.f9349f = iBinder;
        this.f9350g = str;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f9349f;
    }
}
