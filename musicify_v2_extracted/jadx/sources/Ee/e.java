package Ee;

import Pe.C1817a;
import android.os.Parcel;
import android.os.RemoteException;
import p245le.InterfaceC5409n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e implements InterfaceC5409n, Ve.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p227ke.f f3370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f3371b;

    public /* synthetic */ e(p227ke.f fVar, Object obj) {
        this.f3370a = fVar;
        this.f3371b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p245le.InterfaceC5409n
    public void accept(Object obj, Object obj2) throws RemoteException {
        l lVar = (l) this.f3370a;
        k kVar = new k((Ve.l) obj2);
        z zVar = (z) ((m) obj).z();
        Parcel parcelS = zVar.s();
        int i10 = q.f3384a;
        parcelS.writeStrongBinder(kVar);
        q.c(parcelS, (Xd.c) this.f3371b);
        parcelS.writeString(lVar.l);
        zVar.A(parcelS, 4);
    }

    @Override // Ve.h
    public void onCanceled() {
        ((C1817a) this.f3370a).f((Pe.g) this.f3371b);
    }
}
