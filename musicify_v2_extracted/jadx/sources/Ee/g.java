package Ee;

import Re.C1947m0;
import Re.R0;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import p245le.InterfaceC5409n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g implements InterfaceC5409n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f3373a;

    public boolean a() {
        R0 r10 = (R0) this.f3373a;
        if (!TextUtils.isEmpty(r10.f17585b)) {
            return false;
        }
        C1947m0 c1947m0 = r10.f17600j;
        R0.h(c1947m0);
        return c1947m0.q(3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p245le.InterfaceC5409n
    public void accept(Object obj, Object obj2) throws RemoteException {
        j jVar = new j((Ve.l) obj2);
        z zVar = (z) ((m) obj).z();
        Xd.d dVar = (Xd.d) this.f3373a;
        Parcel parcelS = zVar.s();
        int i10 = q.f3384a;
        parcelS.writeStrongBinder(jVar);
        q.c(parcelS, dVar);
        zVar.A(parcelS, 3);
    }

    public /* synthetic */ g(Object obj) {
        this.f3373a = obj;
    }
}
