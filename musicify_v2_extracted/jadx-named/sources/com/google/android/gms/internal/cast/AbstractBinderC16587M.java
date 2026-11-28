package com.google.android.gms.internal.cast;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import ge.C18732b;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p278N4.C3820a;
import p278N4.C3831l;
import p278N4.C3832m;
import p452Ve.RunnableC7215y;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC16587M extends BinderC16555I {
    /* JADX WARN: Code duplicated, block: B:53:0x013f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0143  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v3, types: [int] */
    /* JADX WARN: Type inference failed for: r9v0, types: [android.os.Parcel] */
    @Override // com.google.android.gms.internal.cast.BinderC16555I
    /* JADX INFO: renamed from: s */
    public final boolean mo14776s(int i10, Parcel parcel, Parcel parcel2) throws RemoteException {
        InterfaceC16603O c16595n = null;
        Bundle bundle = null;
        ?? M5885i = 0;
        i = 0;
        int i11 = 0;
        switch (i10) {
            case 1:
                Bundle bundle2 = (Bundle) C16717c0.m20494a(parcel, Bundle.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.cast.framework.internal.IMediaRouterCallback");
                    c16595n = iInterfaceQueryLocalInterface instanceof InterfaceC16603O ? (InterfaceC16603O) iInterfaceQueryLocalInterface : new C16595N(strongBinder, "com.google.android.gms.cast.framework.internal.IMediaRouterCallback");
                }
                C16717c0.m20497d(parcel);
                BinderC16690Z binderC16690Z = (BinderC16690Z) this;
                C3831l c3831lM5873b = C3831l.m5873b(bundle2);
                if (c3831lM5873b != null) {
                    HashMap map = binderC16690Z.f54476h;
                    if (!map.containsKey(c3831lM5873b)) {
                        map.put(c3831lM5873b, new HashSet());
                    }
                    ((Set) map.get(c3831lM5873b)).add(new C16611P(c16595n, binderC16690Z, binderC16690Z.f54477i));
                }
                parcel2.writeNoException();
                return true;
            case 2:
                Bundle bundle3 = (Bundle) C16717c0.m20494a(parcel, Bundle.CREATOR);
                final int i12 = parcel.readInt();
                C16717c0.m20497d(parcel);
                final BinderC16690Z binderC16690Z2 = (BinderC16690Z) this;
                final C3831l c3831lM5873b2 = C3831l.m5873b(bundle3);
                if (c3831lM5873b2 != null) {
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        binderC16690Z2.m20475M3(c3831lM5873b2, i12);
                    } else {
                        new HandlerC16861s0(Looper.getMainLooper()).post(new Runnable() { // from class: com.google.android.gms.internal.cast.Y
                            @Override // java.lang.Runnable
                            public final /* synthetic */ void run() {
                                BinderC16690Z binderC16690Z3 = binderC16690Z2;
                                C3831l c3831l = c3831lM5873b2;
                                int i13 = i12;
                                synchronized (binderC16690Z3.f54476h) {
                                    binderC16690Z3.m20475M3(c3831l, i13);
                                }
                            }
                        });
                    }
                }
                parcel2.writeNoException();
                return true;
            case 3:
                Bundle bundle4 = (Bundle) C16717c0.m20494a(parcel, Bundle.CREATOR);
                C16717c0.m20497d(parcel);
                BinderC16690Z binderC16690Z3 = (BinderC16690Z) this;
                C3831l c3831lM5873b3 = C3831l.m5873b(bundle4);
                if (c3831lM5873b3 != null) {
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        binderC16690Z3.m20476N3(c3831lM5873b3);
                    } else {
                        new HandlerC16861s0(Looper.getMainLooper()).post(new RunnableC7215y(binderC16690Z3, c3831lM5873b3));
                    }
                }
                parcel2.writeNoException();
                return true;
            case 4:
                Bundle bundle5 = (Bundle) C16717c0.m20494a(parcel, Bundle.CREATOR);
                int i13 = parcel.readInt();
                C16717c0.m20497d(parcel);
                BinderC16690Z binderC16690Z4 = (BinderC16690Z) this;
                C3831l c3831lM5873b4 = C3831l.m5873b(bundle5);
                if (c3831lM5873b4 != null) {
                    binderC16690Z4.f54474f.getClass();
                    M5885i = C3832m.m5885i(c3831lM5873b4, i13);
                }
                parcel2.writeNoException();
                parcel2.writeInt(M5885i);
                return true;
            case 5:
                String string = parcel.readString();
                C16717c0.m20497d(parcel);
                C18732b c18732b = BinderC16690Z.f54473m;
                c18732b.m24856a("select route with routeId = %s", string);
                ((BinderC16690Z) this).f54474f.getClass();
                for (C3832m.g gVar : C3832m.m5882f()) {
                    if (gVar.f13012c.equals(string)) {
                        c18732b.m24856a("media route is found and selected", new Object[0]);
                        gVar.m5909l(true);
                        parcel2.writeNoException();
                        return true;
                    }
                }
                parcel2.writeNoException();
                return true;
            case 6:
                ((BinderC16690Z) this).f54474f.getClass();
                C3832m.m5878b();
                C3832m.g gVar2 = C3832m.m5879c().f12893w;
                if (gVar2 == null) {
                    throw new IllegalStateException("There is no default route.  The media router has not yet been fully initialized.");
                }
                gVar2.m5909l(true);
                parcel2.writeNoException();
                return true;
            case 7:
                ((BinderC16690Z) this).f54474f.getClass();
                C3832m.m5878b();
                C3832m.g gVar3 = C3832m.m5879c().f12893w;
                if (gVar3 == null) {
                    throw new IllegalStateException("There is no default route.  The media router has not yet been fully initialized.");
                }
                boolean zEquals = C3832m.m5883g().f13012c.equals(gVar3.f13012c);
                parcel2.writeNoException();
                int i14 = C16717c0.f54529a;
                parcel2.writeInt(zEquals ? 1 : 0);
                return true;
            case 8:
                String string2 = parcel.readString();
                C16717c0.m20497d(parcel);
                ((BinderC16690Z) this).f54474f.getClass();
                for (C3832m.g gVar4 : C3832m.m5882f()) {
                    if (gVar4.f13012c.equals(string2)) {
                        bundle = gVar4.f13028s;
                        parcel2.writeNoException();
                        if (bundle == null) {
                            parcel2.writeInt(0);
                            return true;
                        }
                        parcel2.writeInt(1);
                        bundle.writeToParcel(parcel2, 1);
                        return true;
                    }
                }
                parcel2.writeNoException();
                if (bundle == null) {
                    parcel2.writeInt(0);
                    return true;
                }
                parcel2.writeInt(1);
                bundle.writeToParcel(parcel2, 1);
                return true;
            case 9:
                ((BinderC16690Z) this).f54474f.getClass();
                String str = C3832m.m5883g().f13012c;
                parcel2.writeNoException();
                parcel2.writeString(str);
                return true;
            case 10:
                parcel2.writeNoException();
                parcel2.writeInt(12451000);
                return true;
            case 11:
                BinderC16690Z binderC16690Z5 = (BinderC16690Z) this;
                HashMap map2 = binderC16690Z5.f54476h;
                Iterator it = map2.values().iterator();
                while (it.hasNext()) {
                    Iterator it2 = ((Set) it.next()).iterator();
                    while (it2.hasNext()) {
                        binderC16690Z5.f54474f.m5890j((C3832m.a) it2.next());
                    }
                }
                map2.clear();
                parcel2.writeNoException();
                return true;
            case 12:
                ((BinderC16690Z) this).f54474f.getClass();
                C3832m.m5878b();
                C3832m.g gVar5 = C3832m.m5879c().f12894x;
                if (gVar5 != null && C3832m.m5883g().f13012c.equals(gVar5.f13012c)) {
                    i11 = 1;
                }
                parcel2.writeNoException();
                int i15 = C16717c0.f54529a;
                parcel2.writeInt(i11);
                return true;
            case 13:
                int i16 = parcel.readInt();
                C16717c0.m20497d(parcel);
                ((BinderC16690Z) this).f54474f.getClass();
                C3832m.m5888m(i16);
                parcel2.writeNoException();
                return true;
            case 14:
                String string3 = parcel.readString();
                C16717c0.m20497d(parcel);
                ((BinderC16690Z) this).f54474f.getClass();
                C3832m.m5878b();
                Iterator it3 = C3832m.m5879c().m5821e().iterator();
                while (true) {
                    boolean zHasNext = it3.hasNext();
                    C18732b c18732b2 = BinderC16690Z.f54473m;
                    if (!zHasNext) {
                        C3832m.g gVarM5883g = C3832m.m5883g();
                        if (gVarM5883g != null && !gVarM5883g.f13017h && gVarM5883g.f13012c.equals(string3)) {
                            c18732b2.m24856a("clean up the selected route = %s", gVarM5883g);
                            C3832m.m5888m(0);
                        }
                        parcel2.writeNoException();
                        return true;
                    }
                    C3832m.d dVar = (C3832m.d) it3.next();
                    if (dVar.f13012c.equals(string3)) {
                        c18732b2.m24856a("clean up the connectedGroupRoute = %s", dVar);
                        C3832m.m5878b();
                        if (((C3820a.g) C3832m.m5879c().f12881k.get(dVar.f13012c)) != null) {
                            throw null;
                        }
                    }
                }
                break;
            default:
                return false;
        }
    }
}
