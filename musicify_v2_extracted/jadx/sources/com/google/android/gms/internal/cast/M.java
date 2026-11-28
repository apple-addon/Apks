package com.google.android.gms.internal.cast;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p146ge.C4993b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class M extends I {
    /* JADX WARN: Code duplicated, block: B:53:0x013f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0143  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v3, types: [int] */
    /* JADX WARN: Type inference failed for: r9v0, types: [android.os.Parcel] */
    @Override // com.google.android.gms.internal.cast.I
    public final boolean s(int i10, Parcel parcel, Parcel parcel2) throws RemoteException {
        O n10 = null;
        Bundle bundle = null;
        ?? I10 = 0;
        i = 0;
        int i11 = 0;
        switch (i10) {
            case 1:
                Bundle bundle2 = (Bundle) C4369c0.a(parcel, Bundle.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.cast.framework.internal.IMediaRouterCallback");
                    n10 = iInterfaceQueryLocalInterface instanceof O ? (O) iInterfaceQueryLocalInterface : new N(strongBinder, "com.google.android.gms.cast.framework.internal.IMediaRouterCallback");
                }
                C4369c0.d(parcel);
                Z z10 = (Z) this;
                N4.l lVarB = N4.l.b(bundle2);
                if (lVarB != null) {
                    HashMap map = z10.f53040h;
                    if (!map.containsKey(lVarB)) {
                        map.put(lVarB, new HashSet());
                    }
                    ((Set) map.get(lVarB)).add(new P(n10, z10, z10.f53041i));
                }
                parcel2.writeNoException();
                return true;
            case 2:
                Bundle bundle3 = (Bundle) C4369c0.a(parcel, Bundle.CREATOR);
                final int i12 = parcel.readInt();
                C4369c0.d(parcel);
                final Z z11 = (Z) this;
                final N4.l lVarB2 = N4.l.b(bundle3);
                if (lVarB2 != null) {
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        z11.M3(lVarB2, i12);
                    } else {
                        new HandlerC4496s0(Looper.getMainLooper()).post(new Runnable() { // from class: com.google.android.gms.internal.cast.Y
                            @Override // java.lang.Runnable
                            public final /* synthetic */ void run() {
                                Z z12 = z11;
                                N4.l lVar = lVarB2;
                                int i13 = i12;
                                synchronized (z12.f53040h) {
                                    z12.M3(lVar, i13);
                                }
                            }
                        });
                    }
                }
                parcel2.writeNoException();
                return true;
            case 3:
                Bundle bundle4 = (Bundle) C4369c0.a(parcel, Bundle.CREATOR);
                C4369c0.d(parcel);
                Z z12 = (Z) this;
                N4.l lVarB3 = N4.l.b(bundle4);
                if (lVarB3 != null) {
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        z12.N3(lVarB3);
                    } else {
                        new HandlerC4496s0(Looper.getMainLooper()).post(new Ve.y(z12, lVarB3));
                    }
                }
                parcel2.writeNoException();
                return true;
            case 4:
                Bundle bundle5 = (Bundle) C4369c0.a(parcel, Bundle.CREATOR);
                int i13 = parcel.readInt();
                C4369c0.d(parcel);
                Z z13 = (Z) this;
                N4.l lVarB4 = N4.l.b(bundle5);
                if (lVarB4 != null) {
                    z13.f53038f.getClass();
                    I10 = N4.m.i(lVarB4, i13);
                }
                parcel2.writeNoException();
                parcel2.writeInt(I10);
                return true;
            case 5:
                String string = parcel.readString();
                C4369c0.d(parcel);
                C4993b c4993b = Z.f53037m;
                c4993b.a("select route with routeId = %s", string);
                ((Z) this).f53038f.getClass();
                for (N4.m.g gVar : N4.m.f()) {
                    if (gVar.f12853c.equals(string)) {
                        c4993b.a("media route is found and selected", new Object[0]);
                        gVar.l(true);
                        parcel2.writeNoException();
                        return true;
                    }
                }
                parcel2.writeNoException();
                return true;
            case 6:
                ((Z) this).f53038f.getClass();
                N4.m.b();
                N4.m.g gVar2 = N4.m.c().w;
                if (gVar2 == null) {
                    throw new IllegalStateException("There is no default route.  The media router has not yet been fully initialized.");
                }
                gVar2.l(true);
                parcel2.writeNoException();
                return true;
            case 7:
                ((Z) this).f53038f.getClass();
                N4.m.b();
                N4.m.g gVar3 = N4.m.c().w;
                if (gVar3 == null) {
                    throw new IllegalStateException("There is no default route.  The media router has not yet been fully initialized.");
                }
                boolean zEquals = N4.m.g().f12853c.equals(gVar3.f12853c);
                parcel2.writeNoException();
                int i14 = C4369c0.f53090a;
                parcel2.writeInt(zEquals ? 1 : 0);
                return true;
            case 8:
                String string2 = parcel.readString();
                C4369c0.d(parcel);
                ((Z) this).f53038f.getClass();
                for (N4.m.g gVar4 : N4.m.f()) {
                    if (gVar4.f12853c.equals(string2)) {
                        bundle = gVar4.f12868s;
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
                ((Z) this).f53038f.getClass();
                String str = N4.m.g().f12853c;
                parcel2.writeNoException();
                parcel2.writeString(str);
                return true;
            case 10:
                parcel2.writeNoException();
                parcel2.writeInt(12451000);
                return true;
            case 11:
                Z z14 = (Z) this;
                HashMap map2 = z14.f53040h;
                Iterator it = map2.values().iterator();
                while (it.hasNext()) {
                    Iterator it2 = ((Set) it.next()).iterator();
                    while (it2.hasNext()) {
                        z14.f53038f.j((N4.m.a) it2.next());
                    }
                }
                map2.clear();
                parcel2.writeNoException();
                return true;
            case 12:
                ((Z) this).f53038f.getClass();
                N4.m.b();
                N4.m.g gVar5 = N4.m.c().f12738x;
                if (gVar5 != null && N4.m.g().f12853c.equals(gVar5.f12853c)) {
                    i11 = 1;
                }
                parcel2.writeNoException();
                int i15 = C4369c0.f53090a;
                parcel2.writeInt(i11);
                return true;
            case 13:
                int i16 = parcel.readInt();
                C4369c0.d(parcel);
                ((Z) this).f53038f.getClass();
                N4.m.m(i16);
                parcel2.writeNoException();
                return true;
            case 14:
                String string3 = parcel.readString();
                C4369c0.d(parcel);
                ((Z) this).f53038f.getClass();
                N4.m.b();
                Iterator it3 = N4.m.c().e().iterator();
                while (true) {
                    boolean zHasNext = it3.hasNext();
                    C4993b c4993b2 = Z.f53037m;
                    if (!zHasNext) {
                        N4.m.g gVarG = N4.m.g();
                        if (gVarG != null && !gVarG.f12858h && gVarG.f12853c.equals(string3)) {
                            c4993b2.a("clean up the selected route = %s", gVarG);
                            N4.m.m(0);
                        }
                        parcel2.writeNoException();
                        return true;
                    }
                    N4.m.d dVar = (N4.m.d) it3.next();
                    if (dVar.f12853c.equals(string3)) {
                        c4993b2.a("clean up the connectedGroupRoute = %s", dVar);
                        N4.m.b();
                        if (((N4.a.g) N4.m.c().f12727k.get(dVar.f12853c)) != null) {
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
