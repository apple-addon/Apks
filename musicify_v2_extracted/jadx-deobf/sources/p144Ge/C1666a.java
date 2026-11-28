package p144Ge;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: renamed from: Ge.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C1666a implements IInterface {

    /* JADX INFO: renamed from: f */
    public final IBinder f5437f;

    /* JADX INFO: renamed from: g */
    public final String f5438g;

    public C1666a(IBinder iBinder, String str) {
        this.f5437f = iBinder;
        this.f5438g = str;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f5437f;
    }
}
