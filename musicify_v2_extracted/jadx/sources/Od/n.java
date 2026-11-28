package Od;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.cast.C4369c0;
import com.google.android.gms.internal.cast.C4498s2;
import com.google.android.gms.internal.measurement.C4646m2;
import com.google.android.gms.internal.measurement.InterfaceC4671q;
import com.google.android.gms.internal.measurement.L;
import p146ge.B;
import p146ge.C;
import p146ge.z;
import p245le.InterfaceC5409n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class n implements Jd.b, L, InterfaceC5409n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f15045a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f15046b;

    public /* synthetic */ n(Object obj, Object obj2) {
        this.f15045a = obj;
        this.f15046b = obj2;
    }

    @Override // com.google.android.gms.internal.measurement.L
    public C4646m2 a(InterfaceC4671q interfaceC4671q) {
        C4646m2 c4646m2D = ((C4646m2) this.f15045a).d();
        c4646m2D.e((String) this.f15046b, interfaceC4671q);
        return c4646m2D;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p245le.InterfaceC5409n
    public void accept(Object obj, Object obj2) throws RemoteException {
        z zVar = new z((B) this.f15045a, (Ve.l) obj2);
        p146ge.m mVar = (p146ge.m) ((C) obj).z();
        p227ke.c cVarA = C4498s2.a();
        Parcel parcelS = mVar.s();
        C4369c0.c(parcelS, zVar);
        parcelS.writeStringArray((String[]) this.f15046b);
        C4369c0.b(parcelS, cVarA);
        mVar.M3(parcelS, 7);
    }

    @Override // Zh.a
    public Object get() {
        B3.h hVar = new B3.h();
        Qd.b bVar = new Qd.b(0);
        a aVar = e.f15019a;
        if (aVar != null) {
            return new m(hVar, bVar, aVar, (v) ((p381sa.d) this.f15045a).get(), (Zh.a) this.f15046b);
        }
        throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
    }
}
