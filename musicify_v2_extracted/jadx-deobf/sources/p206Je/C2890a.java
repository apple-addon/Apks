package p206Je;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: renamed from: Je.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C2890a implements IInterface {

    /* JADX INFO: renamed from: f */
    public final IBinder f9461f;

    /* JADX INFO: renamed from: g */
    public final String f9462g;

    public C2890a(IBinder iBinder, String str) {
        this.f9461f = iBinder;
        this.f9462g = str;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f9461f;
    }
}
