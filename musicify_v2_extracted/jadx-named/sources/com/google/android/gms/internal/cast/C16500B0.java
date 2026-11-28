package com.google.android.gms.internal.cast;

import android.os.Parcel;
import android.os.RemoteException;
import bi.AbstractC10052D;
import bi.C10077p;
import dj.C18163b;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.C19981l;
import p106Ei.C1118N;
import p106Ei.InterfaceC1113I;
import p106Ei.InterfaceC1119O;
import p452Ve.C7202l;
import p750le.InterfaceC20374n;
import p838qj.AbstractC22859o;
import p838qj.C22852h;
import p838qj.InterfaceC22853i;
import p902ui.C23534e;
import p902ui.C23535f;
import p902ui.C23539j;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.B0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C16500B0 implements InterfaceC20374n, InterfaceC22853i {

    /* JADX INFO: renamed from: a */
    public final Object f54304a;

    public /* synthetic */ C16500B0(Object obj) {
        this.f54304a = obj;
    }

    @Override // p838qj.InterfaceC22853i
    /* JADX INFO: renamed from: a */
    public C22852h mo9952a(C18163b classId) {
        C22852h c22852hMo9952a;
        C19981l.m26525g(classId, "classId");
        for (InterfaceC1113I interfaceC1113I : C1118N.m1834g((InterfaceC1119O) this.f54304a, classId.f58402a)) {
            if ((interfaceC1113I instanceof AbstractC22859o) && (c22852hMo9952a = ((AbstractC22859o) interfaceC1113I).mo29166M0().mo9952a(classId)) != null) {
                return c22852hMo9952a;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p750le.InterfaceC20374n
    public void accept(Object obj, Object obj2) throws RemoteException {
        BinderC16492A0 binderC16492A0 = new BinderC16492A0((C16508C0) this.f54304a, (C7202l) obj2);
        C16612P0 c16612p0 = (C16612P0) ((C16651U0) obj).m27411z();
        Parcel parcelM20487s = c16612p0.m20487s();
        C16717c0.m20496c(parcelM20487s, binderC16492A0);
        c16612p0.m20486j1(parcelM20487s, 2);
    }

    public C16500B0() {
        C19981l.m26525g(null, "requestHolderFactory");
        C23535f c23535fM29866n = C23539j.m29866n(0, 0);
        ArrayList arrayList = new ArrayList(C10077p.m14397A(c23535fM29866n, 10));
        Iterator<Integer> it = c23535fM29866n.iterator();
        if (((C23534e) it).f78737c) {
            ((AbstractC10052D) it).mo2110a();
            throw null;
        }
        this.f54304a = new ArrayDeque(arrayList);
    }
}
