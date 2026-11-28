package Ee;

import E1.M;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.lifecycle.MutableLiveData;
import p245le.InterfaceC5409n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public /* synthetic */ class f implements InterfaceC5409n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f3372a;

    public static void b(f fVar, String errorMessage, K6.a errorType, int i10) {
        if ((i10 & 2) != 0) {
            errorType = K6.a.SESSION;
        }
        fVar.getClass();
        kotlin.jvm.internal.l.g(errorMessage, "errorMessage");
        kotlin.jvm.internal.l.g(errorType, "errorType");
        ((MutableLiveData) fVar.f3372a).postValue(new com.apple.android.medialibrary.playlist.events.b(errorType, ""));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p245le.InterfaceC5409n
    public void accept(Object obj, Object obj2) throws RemoteException {
        i iVar = new i((Ve.l) obj2);
        z zVar = (z) ((m) obj).z();
        Xd.a aVar = (Xd.a) this.f3372a;
        Parcel parcelS = zVar.s();
        int i10 = q.f3384a;
        parcelS.writeStrongBinder(iVar);
        q.c(parcelS, aVar);
        zVar.A(parcelS, 1);
    }

    public /* synthetic */ f(Object obj) {
        this.f3372a = obj;
    }

    public f(p406th.a aVar) {
        M.n(aVar, "Base64 argument cannot be null");
        this.f3372a = aVar;
    }
}
