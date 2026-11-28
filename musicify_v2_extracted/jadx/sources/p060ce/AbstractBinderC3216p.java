package p060ce;

import O2.j;
import Ve.l;
import Y5.e;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.cast.C4369c0;
import com.google.android.gms.internal.cast.C4498s2;
import com.google.android.gms.internal.cast.I;
import p038be.C3119h;
import p038be.Q;
import p146ge.C5001j;
import p146ge.K;
import p227ke.c;
import p245le.AbstractC5411p;
import p245le.InterfaceC5409n;

/* JADX INFO: renamed from: ce.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC3216p extends I {
    @Override // com.google.android.gms.internal.cast.I
    public final boolean s(int i10, Parcel parcel, Parcel parcel2) throws RemoteException {
        if (i10 == 1) {
            final String string = parcel.readString();
            final String string2 = parcel.readString();
            C4369c0.d(parcel);
            V v9 = (V) this;
            C3205e c3205e = v9.f37216f;
            Q q2 = c3205e.f37264i;
            if (q2 != null && q2.j()) {
                final Q q10 = c3205e.f37264i;
                q10.getClass();
                AbstractC5411p.a aVarA = AbstractC5411p.a();
                aVarA.f64446a = new InterfaceC5409n() { // from class: be.E
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p245le.InterfaceC5409n
                    public final void accept(Object obj, Object obj2) throws RemoteException {
                        l lVar = (l) obj2;
                        Q q11 = q10;
                        q11.i();
                        C5001j c5001j = (C5001j) ((K) obj).z();
                        c cVarA = C4498s2.a();
                        Parcel parcelS = c5001j.s();
                        parcelS.writeString(string);
                        parcelS.writeString(string2);
                        int i11 = C4369c0.f53090a;
                        parcelS.writeInt(0);
                        C4369c0.b(parcelS, cVarA);
                        c5001j.M3(parcelS, 14);
                        synchronized (q11.f35945s) {
                            try {
                                if (q11.f35942p != null) {
                                    q11.k(2477);
                                }
                                q11.f35942p = lVar;
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                };
                aVarA.f64449d = 8407;
                q10.d(1, aVarA.a()).b(new e(v9));
            }
            parcel2.writeNoException();
            return true;
        }
        if (i10 == 2) {
            final String string3 = parcel.readString();
            final C3119h c3119h = (C3119h) C4369c0.a(parcel, C3119h.CREATOR);
            C4369c0.d(parcel);
            V v10 = (V) this;
            C3205e c3205e2 = v10.f37216f;
            Q q11 = c3205e2.f37264i;
            if (q11 != null && q11.j()) {
                final Q q12 = c3205e2.f37264i;
                q12.getClass();
                AbstractC5411p.a aVarA2 = AbstractC5411p.a();
                aVarA2.f64446a = new InterfaceC5409n() { // from class: be.D
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p245le.InterfaceC5409n
                    public final void accept(Object obj, Object obj2) throws RemoteException {
                        l lVar = (l) obj2;
                        Q q13 = q12;
                        q13.i();
                        C5001j c5001j = (C5001j) ((K) obj).z();
                        c cVarA = C4498s2.a();
                        Parcel parcelS = c5001j.s();
                        parcelS.writeString(string3);
                        C4369c0.b(parcelS, c3119h);
                        C4369c0.b(parcelS, cVarA);
                        c5001j.M3(parcelS, 13);
                        synchronized (q13.f35945s) {
                            try {
                                if (q13.f35942p != null) {
                                    q13.k(2477);
                                }
                                q13.f35942p = lVar;
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                };
                aVarA2.f64449d = 8406;
                q12.d(1, aVarA2.a()).b(new Hi.K(v10, 1));
            }
            parcel2.writeNoException();
            return true;
        }
        if (i10 != 3) {
            if (i10 != 4) {
                if (i10 != 5) {
                    return false;
                }
                parcel2.writeNoException();
                parcel2.writeInt(12451000);
                return true;
            }
            int i11 = parcel.readInt();
            C4369c0.d(parcel);
            ((V) this).f37216f.p(i11);
            parcel2.writeNoException();
            return true;
        }
        final String string4 = parcel.readString();
        C4369c0.d(parcel);
        C3205e c3205e3 = ((V) this).f37216f;
        Q q13 = c3205e3.f37264i;
        if (q13 != null && q13.j()) {
            final Q q14 = c3205e3.f37264i;
            q14.getClass();
            AbstractC5411p.a aVarA3 = AbstractC5411p.a();
            aVarA3.f64446a = new InterfaceC5409n() { // from class: be.F
                /* JADX WARN: Multi-variable type inference failed */
                @Override // p245le.InterfaceC5409n
                public final void accept(Object obj, Object obj2) throws RemoteException {
                    l lVar = (l) obj2;
                    Q q15 = q14;
                    String str = string4;
                    q15.i();
                    C5001j c5001j = (C5001j) ((K) obj).z();
                    c cVarA = C4498s2.a();
                    Parcel parcelS = c5001j.s();
                    parcelS.writeString(str);
                    C4369c0.b(parcelS, cVarA);
                    c5001j.M3(parcelS, 5);
                    synchronized (q15.f35946t) {
                        try {
                            if (q15.f35943q != null) {
                                lVar.a(j.g(new Status(2001, null, null, null)));
                            } else {
                                q15.f35943q = lVar;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
            };
            aVarA3.f64449d = 8409;
            q14.d(1, aVarA3.a());
        }
        parcel2.writeNoException();
        return true;
    }
}
