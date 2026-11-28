package E1;

import Re.InterfaceC1976s0;
import Re.c4;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.cast.C4369c0;
import com.google.android.gms.internal.cast.C4498s2;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import p146ge.C5001j;
import p245le.InterfaceC5409n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class S implements InterfaceC1976s0, InterfaceC5409n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f3096a;

    public /* synthetic */ S(Object obj) {
        this.f3096a = obj;
    }

    @Override // Re.InterfaceC1976s0
    public void a(String str, int i10, IOException iOException, byte[] bArr, Map map) {
        ((c4) this.f3096a).y(str, i10, iOException, bArr, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p245le.InterfaceC5409n
    public void accept(Object obj, Object obj2) throws RemoteException {
        p146ge.K k10 = (p146ge.K) obj;
        C5001j c5001j = (C5001j) k10.z();
        p227ke.c cVarA = C4498s2.a();
        p038be.Q q2 = (p038be.Q) this.f3096a;
        Parcel parcelS = c5001j.s();
        C4369c0.c(parcelS, q2.l);
        C4369c0.b(parcelS, cVarA);
        c5001j.M3(parcelS, 18);
        C5001j c5001j2 = (C5001j) k10.z();
        p227ke.c cVarA2 = C4498s2.a();
        Parcel parcelS2 = c5001j2.s();
        C4369c0.b(parcelS2, cVarA2);
        c5001j2.M3(parcelS2, 17);
        ((Ve.l) obj2).b(null);
    }

    public S() {
        this.f3096a = new AtomicInteger(0);
    }
}
