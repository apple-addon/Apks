package p705j3;

import ai.C8541r;
import androidx.glance.session.SessionWorker;
import androidx.work.AbstractC9554c;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import p537Zj.C8348c;
import p537Zj.C8349d;
import p537Zj.InterfaceC8346a;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: j3.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19291r implements InterfaceC19284k {

    /* JADX INFO: renamed from: a */
    public final Class<? extends AbstractC9554c> f61676a;

    /* JADX INFO: renamed from: b */
    public final C19285l f61677b;

    /* JADX INFO: renamed from: c */
    public final C19273K.a f61678c;

    /* JADX INFO: renamed from: d */
    public final C8348c f61679d;

    /* JADX INFO: renamed from: e */
    public final C19290q f61680e;

    public C19291r() {
        throw null;
    }

    public C19291r(int i10) {
        C19285l c19285l = new C19285l(0);
        C19273K.a aVar = C19273K.f61611a;
        this.f61676a = SessionWorker.class;
        this.f61677b = c19285l;
        this.f61678c = aVar;
        this.f61679d = C8349d.m10877a();
        this.f61680e = new C19290q(this);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public static Object m25637b(C19291r c19291r, InterfaceC21237p interfaceC21237p, AbstractC18775c abstractC18775c) throws Throwable {
        C19286m c19286m;
        C8348c c8348c;
        InterfaceC8346a interfaceC8346a;
        if (abstractC18775c instanceof C19286m) {
            c19286m = (C19286m) abstractC18775c;
            int i10 = c19286m.f61662f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c19286m.f61662f = i10 - Integer.MIN_VALUE;
            } else {
                c19286m = new C19286m(c19291r, abstractC18775c);
            }
        } else {
            c19286m = new C19286m(c19291r, abstractC18775c);
        }
        Object obj = c19286m.f61660d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c19286m.f61662f;
        try {
            if (i11 == 0) {
                C8541r.m11034b(obj);
                c8348c = c19291r.f61679d;
                c19286m.f61657a = c19291r;
                c19286m.f61658b = interfaceC21237p;
                c19286m.f61659c = c8348c;
                c19286m.f61662f = 1;
                if (c8348c.mo10873a(c19286m) != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC8346a = (InterfaceC8346a) c19286m.f61657a;
                try {
                    C8541r.m11034b(obj);
                    interfaceC8346a.mo10874b(null);
                    return obj;
                } catch (Throwable th2) {
                    th = th2;
                    interfaceC8346a.mo10874b(null);
                    throw th;
                }
            }
            C8348c c8348c2 = c19286m.f61659c;
            interfaceC21237p = c19286m.f61658b;
            C19291r c19291r2 = (C19291r) c19286m.f61657a;
            C8541r.m11034b(obj);
            c8348c = c8348c2;
            c19291r = c19291r2;
            C19290q c19290q = c19291r.f61680e;
            c19286m.f61657a = c8348c;
            c19286m.f61658b = null;
            c19286m.f61659c = null;
            c19286m.f61662f = 2;
            Object objInvoke = interfaceC21237p.invoke(c19290q, c19286m);
            if (objInvoke != enumC18475a) {
                C8348c c8348c3 = c8348c;
                obj = objInvoke;
                interfaceC8346a = c8348c3;
                interfaceC8346a.mo10874b(null);
                return obj;
            }
            return enumC18475a;
        } catch (Throwable th3) {
            th = th3;
            interfaceC8346a = c8348c;
            interfaceC8346a.mo10874b(null);
            throw th;
        }
    }

    @Override // p705j3.InterfaceC19284k
    /* JADX INFO: renamed from: a */
    public final Object mo25631a(InterfaceC21237p interfaceC21237p, AbstractC18775c abstractC18775c) {
        return m25637b(this, interfaceC21237p, abstractC18775c);
    }
}
