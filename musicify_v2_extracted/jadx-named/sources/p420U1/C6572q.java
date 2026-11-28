package p420U1;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p196J4.C2756o3;
import p253M0.C3587t;
import p499Y1.C7894g;
import p757m1.InterfaceC20506Z;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p984z0.InterfaceC25573c1;

/* JADX INFO: renamed from: U1.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6572q implements InterfaceC6571p, InterfaceC25573c1 {

    /* JADX INFO: renamed from: a */
    public final C6569n f22094a;

    /* JADX INFO: renamed from: b */
    public Handler f22095b;

    /* JADX INFO: renamed from: c */
    public final C3587t f22096c = new C3587t(new b());

    /* JADX INFO: renamed from: d */
    public boolean f22097d = true;

    /* JADX INFO: renamed from: e */
    public final c f22098e = new c();

    /* JADX INFO: renamed from: f */
    public final ArrayList f22099f = new ArrayList();

    /* JADX INFO: renamed from: U1.q$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21222a<Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ List<InterfaceC20506Z> f22100a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C6572q f22101b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C6553G f22102c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(List<? extends InterfaceC20506Z> list, C6572q c6572q, C6553G c6553g) {
            super(0);
            this.f22100a = list;
            this.f22101b = c6572q;
            this.f22102c = c6553g;
        }

        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() throws C7894g {
            List<InterfaceC20506Z> list = this.f22100a;
            int size = list.size();
            int i10 = 0;
            while (true) {
                C6572q c6572q = this.f22101b;
                if (i10 >= size) {
                    c6572q.f22094a.m8857a(this.f22102c);
                    return Unit.f64582a;
                }
                Object objMo27064d = list.get(i10).mo27064d();
                C6568m c6568m = objMo27064d instanceof C6568m ? (C6568m) objMo27064d : null;
                if (c6568m != null) {
                    C6569n c6569n = c6572q.f22094a;
                    C6562g c6562g = c6568m.f22085a;
                    c6568m.f22086b.invoke(new C6561f(c6562g.f22069c, c6569n.m8858b(c6562g)));
                }
                c6572q.f22099f.add(c6568m);
                i10++;
            }
        }
    }

    /* JADX INFO: renamed from: U1.q$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC19983n implements InterfaceC21233l<InterfaceC21222a<? extends Unit>, Unit> {
        public b() {
            super(1);
        }

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(InterfaceC21222a<? extends Unit> interfaceC21222a) {
            InterfaceC21222a<? extends Unit> interfaceC21222a2 = interfaceC21222a;
            if (C19981l.m26521c(Looper.myLooper(), Looper.getMainLooper())) {
                interfaceC21222a2.invoke();
            } else {
                C6572q c6572q = C6572q.this;
                Handler handler = c6572q.f22095b;
                if (handler == null) {
                    handler = new Handler(Looper.getMainLooper());
                    c6572q.f22095b = handler;
                }
                handler.post(new RunnableC6573r(interfaceC21222a2, 0));
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: U1.q$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC19983n implements InterfaceC21233l<Unit, Unit> {
        public c() {
            super(1);
        }

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(Unit unit) {
            C6572q.this.f22097d = true;
            return Unit.f64582a;
        }
    }

    public C6572q(C6569n c6569n) {
        this.f22094a = c6569n;
    }

    @Override // p420U1.InterfaceC6571p
    /* JADX INFO: renamed from: a */
    public final boolean mo8875a(List<? extends InterfaceC20506Z> list) {
        if (this.f22097d) {
            return true;
        }
        int size = list.size();
        ArrayList arrayList = this.f22099f;
        if (size != arrayList.size()) {
            return true;
        }
        int size2 = list.size();
        for (int i10 = 0; i10 < size2; i10++) {
            Object objMo27064d = list.get(i10).mo27064d();
            if (!C19981l.m26521c(objMo27064d instanceof C6568m ? (C6568m) objMo27064d : null, arrayList.get(i10))) {
                return true;
            }
        }
        return false;
    }

    @Override // p420U1.InterfaceC6571p
    /* JADX INFO: renamed from: b */
    public final void mo8876b(C6553G c6553g, List<? extends InterfaceC20506Z> list) {
        this.f22099f.clear();
        this.f22096c.m5563c(Unit.f64582a, this.f22098e, new a(list, this, c6553g));
        this.f22097d = false;
    }

    @Override // p984z0.InterfaceC25573c1
    /* JADX INFO: renamed from: d */
    public final void mo1182d() {
        this.f22096c.m5564d();
    }

    @Override // p984z0.InterfaceC25573c1
    /* JADX INFO: renamed from: f */
    public final void mo1184f() {
        C3587t c3587t = this.f22096c;
        C2756o3 c2756o3 = c3587t.f12071h;
        if (c2756o3 != null) {
            c2756o3.dispose();
        }
        c3587t.m5561a();
    }

    @Override // p984z0.InterfaceC25573c1
    /* JADX INFO: renamed from: e */
    public final void mo1183e() {
    }
}
