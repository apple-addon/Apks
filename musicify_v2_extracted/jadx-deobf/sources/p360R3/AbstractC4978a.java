package p360R3;

import android.os.Handler;
import android.os.Looper;
import androidx.media3.exoplayer.drm.InterfaceC9211j;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import p112F3.C1255m;
import p112F3.InterfaceC1241C;
import p195J3.C2478R0;
import p987z3.AbstractC25712M;

/* JADX INFO: renamed from: R3.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4978a implements InterfaceC4999v {

    /* JADX INFO: renamed from: a */
    public final ArrayList<InterfaceC4999v.c> f16911a = new ArrayList<>(1);

    /* JADX INFO: renamed from: b */
    public final HashSet<InterfaceC4999v.c> f16912b = new HashSet<>(1);

    /* JADX INFO: renamed from: c */
    public final InterfaceC5003z.a f16913c = new InterfaceC5003z.a(new CopyOnWriteArrayList(), 0, null);

    /* JADX INFO: renamed from: d */
    public final InterfaceC9211j.a f16914d = new InterfaceC9211j.a();

    /* JADX INFO: renamed from: e */
    public Looper f16915e;

    /* JADX INFO: renamed from: f */
    public AbstractC25712M f16916f;

    /* JADX INFO: renamed from: g */
    public C2478R0 f16917g;

    @Override // p360R3.InterfaceC4999v
    /* JADX INFO: renamed from: a */
    public final void mo7265a(InterfaceC4999v.c cVar) {
        this.f16915e.getClass();
        HashSet<InterfaceC4999v.c> hashSet = this.f16912b;
        boolean zIsEmpty = hashSet.isEmpty();
        hashSet.add(cVar);
        if (zIsEmpty) {
            mo7274q();
        }
    }

    @Override // p360R3.InterfaceC4999v
    /* JADX INFO: renamed from: c */
    public final void mo7266c(InterfaceC4999v.c cVar, InterfaceC1241C interfaceC1241C, C2478R0 c2478r0) {
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.f16915e;
        C1255m.m2200n(looper == null || looper == looperMyLooper);
        this.f16917g = c2478r0;
        AbstractC25712M abstractC25712M = this.f16916f;
        this.f16911a.add(cVar);
        if (this.f16915e == null) {
            this.f16915e = looperMyLooper;
            this.f16912b.add(cVar);
            mo7203r(interfaceC1241C);
        } else if (abstractC25712M != null) {
            mo7265a(cVar);
            cVar.mo3597a(this, abstractC25712M);
        }
    }

    @Override // p360R3.InterfaceC4999v
    /* JADX INFO: renamed from: d */
    public final void mo7267d(InterfaceC4999v.c cVar) {
        ArrayList<InterfaceC4999v.c> arrayList = this.f16911a;
        arrayList.remove(cVar);
        if (!arrayList.isEmpty()) {
            mo7270m(cVar);
            return;
        }
        this.f16915e = null;
        this.f16916f = null;
        this.f16917g = null;
        this.f16912b.clear();
        mo7204t();
    }

    @Override // p360R3.InterfaceC4999v
    /* JADX INFO: renamed from: e */
    public final void mo7268e(Handler handler, InterfaceC9211j interfaceC9211j) {
        handler.getClass();
        InterfaceC9211j.a aVar = this.f16914d;
        aVar.getClass();
        InterfaceC9211j.a.C26099a c26099a = new InterfaceC9211j.a.C26099a();
        c26099a.f32420a = handler;
        c26099a.f32421b = interfaceC9211j;
        aVar.f32419c.add(c26099a);
    }

    @Override // p360R3.InterfaceC4999v
    /* JADX INFO: renamed from: f */
    public final void mo7269f(InterfaceC9211j interfaceC9211j) {
        CopyOnWriteArrayList<InterfaceC9211j.a.C26099a> copyOnWriteArrayList = this.f16914d.f32419c;
        for (InterfaceC9211j.a.C26099a c26099a : copyOnWriteArrayList) {
            if (c26099a.f32421b == interfaceC9211j) {
                copyOnWriteArrayList.remove(c26099a);
            }
        }
    }

    @Override // p360R3.InterfaceC4999v
    /* JADX INFO: renamed from: m */
    public final void mo7270m(InterfaceC4999v.c cVar) {
        HashSet<InterfaceC4999v.c> hashSet = this.f16912b;
        boolean zIsEmpty = hashSet.isEmpty();
        hashSet.remove(cVar);
        if (zIsEmpty || !hashSet.isEmpty()) {
            return;
        }
        mo7273p();
    }

    @Override // p360R3.InterfaceC4999v
    /* JADX INFO: renamed from: n */
    public final void mo7271n(InterfaceC5003z interfaceC5003z) {
        CopyOnWriteArrayList<InterfaceC5003z.a.C26014a> copyOnWriteArrayList = this.f16913c.f17057c;
        for (InterfaceC5003z.a.C26014a c26014a : copyOnWriteArrayList) {
            if (c26014a.f17059b == interfaceC5003z) {
                copyOnWriteArrayList.remove(c26014a);
            }
        }
    }

    @Override // p360R3.InterfaceC4999v
    /* JADX INFO: renamed from: o */
    public final void mo7272o(Handler handler, InterfaceC5003z interfaceC5003z) {
        handler.getClass();
        InterfaceC5003z.a aVar = this.f16913c;
        aVar.getClass();
        InterfaceC5003z.a.C26014a c26014a = new InterfaceC5003z.a.C26014a();
        c26014a.f17058a = handler;
        c26014a.f17059b = interfaceC5003z;
        aVar.f17057c.add(c26014a);
    }

    /* JADX INFO: renamed from: r */
    public abstract void mo7203r(InterfaceC1241C interfaceC1241C);

    /* JADX INFO: renamed from: s */
    public final void m7275s(AbstractC25712M abstractC25712M) {
        this.f16916f = abstractC25712M;
        Iterator<InterfaceC4999v.c> it = this.f16911a.iterator();
        while (it.hasNext()) {
            it.next().mo3597a(this, abstractC25712M);
        }
    }

    /* JADX INFO: renamed from: t */
    public abstract void mo7204t();

    /* JADX INFO: renamed from: p */
    public void mo7273p() {
    }

    /* JADX INFO: renamed from: q */
    public void mo7274q() {
    }
}
