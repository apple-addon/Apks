package Eg;

import Ve.l;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.cast.C4369c0;
import com.google.android.gms.internal.cast.C4498s2;
import com.google.android.gms.internal.measurement.C4646m2;
import com.google.android.gms.internal.measurement.InterfaceC4671q;
import com.google.android.gms.internal.measurement.L;
import java.io.Serializable;
import p146ge.B;
import p146ge.C;
import p146ge.m;
import p146ge.y;
import p245le.InterfaceC5409n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements c, L, InterfaceC5409n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f3388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f3389b;

    public /* synthetic */ a(Serializable serializable, Object obj) {
        this.f3388a = obj;
        this.f3389b = serializable;
    }

    @Override // com.google.android.gms.internal.measurement.L
    public C4646m2 a(InterfaceC4671q interfaceC4671q) {
        C4646m2 c4646m2D = ((C4646m2) this.f3388a).d();
        String str = (String) this.f3389b;
        c4646m2D.e(str, interfaceC4671q);
        c4646m2D.f53819d.put(str, Boolean.TRUE);
        return c4646m2D;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p245le.InterfaceC5409n
    public void accept(Object obj, Object obj2) throws RemoteException {
        y yVar = new y((B) this.f3388a, (l) obj2);
        m mVar = (m) ((C) obj).z();
        p227ke.c cVarA = C4498s2.a();
        Parcel parcelS = mVar.s();
        C4369c0.c(parcelS, yVar);
        parcelS.writeStringArray((String[]) this.f3389b);
        C4369c0.b(parcelS, cVarA);
        mVar.M3(parcelS, 6);
    }

    @Override // Eg.c
    public StackTraceElement[] b(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        c[] cVarArr = (c[]) this.f3388a;
        StackTraceElement[] stackTraceElementArrB = stackTraceElementArr;
        for (int i10 = 0; i10 < 1; i10++) {
            c cVar = cVarArr[i10];
            if (stackTraceElementArrB.length <= 1024) {
                break;
            }
            stackTraceElementArrB = cVar.b(stackTraceElementArr);
        }
        return stackTraceElementArrB.length > 1024 ? ((D1.c) this.f3389b).b(stackTraceElementArrB) : stackTraceElementArrB;
    }

    public a(c... cVarArr) {
        this.f3388a = cVarArr;
        this.f3389b = new D1.c();
    }
}
