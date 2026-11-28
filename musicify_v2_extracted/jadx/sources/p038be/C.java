package p038be;

import F.C1114w;
import Ve.l;
import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.cast.C4369c0;
import com.google.android.gms.internal.cast.C4498s2;
import java.util.HashMap;
import p146ge.C5001j;
import p146ge.K;
import p227ke.c;
import p245le.InterfaceC5409n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C implements InterfaceC5409n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f35900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f35901b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f35902c;

    public /* synthetic */ C(Q q2, String str, String str2) {
        this.f35900a = q2;
        this.f35901b = str;
        this.f35902c = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p245le.InterfaceC5409n
    public void accept(Object obj, Object obj2) {
        l lVar = (l) obj2;
        String str = (String) this.f35901b;
        String str2 = (String) this.f35902c;
        K k10 = (K) obj;
        Q q2 = (Q) this.f35900a;
        HashMap map = q2.f35934C;
        long jIncrementAndGet = q2.f35944r.incrementAndGet();
        q2.i();
        try {
            map.put(Long.valueOf(jIncrementAndGet), lVar);
            Context context = k10.f65951c;
            c cVarA = C4498s2.a();
            C5001j c5001j = (C5001j) k10.z();
            Parcel parcelS = c5001j.s();
            parcelS.writeString(str);
            parcelS.writeString(str2);
            parcelS.writeLong(jIncrementAndGet);
            C4369c0.b(parcelS, cVarA);
            c5001j.M3(parcelS, 9);
        } catch (RemoteException e10) {
            map.remove(Long.valueOf(jIncrementAndGet));
            lVar.a(e10);
        }
    }

    public C(int i10) {
        this.f35900a = i10 != 1 ? new C1114w(i10) : null;
    }
}
