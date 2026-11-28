package com.google.android.gms.internal.cast;

import android.os.Parcel;
import android.os.RemoteException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import p245le.InterfaceC5409n;
import p348qj.AbstractC6252o;
import p348qj.C6245h;
import p348qj.InterfaceC6246i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class B0 implements InterfaceC5409n, InterfaceC6246i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f52868a;

    public /* synthetic */ B0(Object obj) {
        this.f52868a = obj;
    }

    @Override // p348qj.InterfaceC6246i
    public C6245h a(p087dj.b classId) {
        C6245h c6245hA;
        kotlin.jvm.internal.l.g(classId, "classId");
        for (Ei.I i10 : Ei.N.g((Ei.O) this.f52868a, classId.f56893a)) {
            if ((i10 instanceof AbstractC6252o) && (c6245hA = ((AbstractC6252o) i10).M0().a(classId)) != null) {
                return c6245hA;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p245le.InterfaceC5409n
    public void accept(Object obj, Object obj2) throws RemoteException {
        A0 a10 = new A0((C0) this.f52868a, (Ve.l) obj2);
        P0 p8 = (P0) ((U0) obj).z();
        Parcel parcelS = p8.s();
        C4369c0.c(parcelS, a10);
        p8.j1(parcelS, 2);
    }

    public B0() {
        kotlin.jvm.internal.l.g(null, "requestHolderFactory");
        p425ui.f fVarN = p425ui.j.n(0, 0);
        ArrayList arrayList = new ArrayList(p042bi.p.A(fVarN, 10));
        Iterator<Integer> it = fVarN.iterator();
        if (((p425ui.e) it).f76981c) {
            ((p042bi.D) it).a();
            throw null;
        }
        this.f52868a = new ArrayDeque(arrayList);
    }
}
