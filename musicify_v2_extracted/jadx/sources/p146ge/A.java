package p146ge;

import Bd.u;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.cast.C4369c0;
import com.google.android.gms.internal.cast.C4498s2;
import java.io.Serializable;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;
import p227ke.c;
import p245le.InterfaceC5409n;
import p303od.g;
import p303od.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class A implements InterfaceC5409n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f58723a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Serializable f58724b;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ A(B b10, String[] strArr) {
        this.f58723a = b10;
        this.f58724b = strArr;
    }

    public l a(Class cls) {
        l lVar;
        synchronized (this) {
            lVar = (l) ((HashMap) this.f58723a).get(new u(cls, false));
        }
        return lVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p245le.InterfaceC5409n
    public void accept(Object obj, Object obj2) throws RemoteException {
        x xVar = new x((B) this.f58723a, (Ve.l) obj2);
        m mVar = (m) ((C) obj).z();
        c cVarA = C4498s2.a();
        Parcel parcelS = mVar.s();
        C4369c0.c(parcelS, xVar);
        parcelS.writeStringArray((String[]) this.f58724b);
        C4369c0.b(parcelS, cVarA);
        mVar.M3(parcelS, 5);
    }

    public l b(g gVar) {
        l lVar;
        synchronized (this) {
            lVar = (l) ((HashMap) this.f58723a).get(new u(gVar));
        }
        return lVar;
    }

    public A() {
        this.f58723a = new HashMap(64);
        this.f58724b = new AtomicReference();
    }
}
