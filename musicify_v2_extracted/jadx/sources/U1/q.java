package U1;

import J4.C1443o3;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import p252m1.Z;
import p506z0.InterfaceC6961c1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q implements p, InterfaceC6961c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f21817a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Handler f21818b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final M0.t f21819c = new M0.t(new b());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f21820d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f21821e = new c();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f21822f = new ArrayList();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ List<Z> f21823a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ q f21824b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ G f21825c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(List<? extends Z> list, q qVar, G g10) {
            super(0);
            this.f21823a = list;
            this.f21824b = qVar;
            this.f21825c = g10;
        }

        @Override // p308oi.a
        public final Unit invoke() throws Y1.g {
            List<Z> list = this.f21823a;
            int size = list.size();
            int i10 = 0;
            while (true) {
                q qVar = this.f21824b;
                if (i10 >= size) {
                    qVar.f21817a.a(this.f21825c);
                    return Unit.f62964a;
                }
                Object objD = list.get(i10).d();
                m mVar = objD instanceof m ? (m) objD : null;
                if (mVar != null) {
                    n nVar = qVar.f21817a;
                    C2424g c2424g = mVar.f21808a;
                    mVar.f21809b.invoke(new C2423f(c2424g.f21792c, nVar.b(c2424g)));
                }
                qVar.f21822f.add(mVar);
                i10++;
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.l<p308oi.a<? extends Unit>, Unit> {
        public b() {
            super(1);
        }

        @Override // p308oi.l
        public final Unit invoke(p308oi.a<? extends Unit> aVar) {
            p308oi.a<? extends Unit> aVar2 = aVar;
            if (kotlin.jvm.internal.l.c(Looper.myLooper(), Looper.getMainLooper())) {
                aVar2.invoke();
            } else {
                q qVar = q.this;
                Handler handler = qVar.f21818b;
                if (handler == null) {
                    handler = new Handler(Looper.getMainLooper());
                    qVar.f21818b = handler;
                }
                handler.post(new r(aVar2, 0));
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.l<Unit, Unit> {
        public c() {
            super(1);
        }

        @Override // p308oi.l
        public final Unit invoke(Unit unit) {
            q.this.f21820d = true;
            return Unit.f62964a;
        }
    }

    public q(n nVar) {
        this.f21817a = nVar;
    }

    @Override // U1.p
    public final boolean a(List<? extends Z> list) {
        if (this.f21820d) {
            return true;
        }
        int size = list.size();
        ArrayList arrayList = this.f21822f;
        if (size != arrayList.size()) {
            return true;
        }
        int size2 = list.size();
        for (int i10 = 0; i10 < size2; i10++) {
            Object objD = list.get(i10).d();
            if (!kotlin.jvm.internal.l.c(objD instanceof m ? (m) objD : null, arrayList.get(i10))) {
                return true;
            }
        }
        return false;
    }

    @Override // U1.p
    public final void b(G g10, List<? extends Z> list) {
        this.f21822f.clear();
        this.f21819c.c(Unit.f62964a, this.f21821e, new a(list, this, g10));
        this.f21820d = false;
    }

    @Override // p506z0.InterfaceC6961c1
    public final void d() {
        this.f21819c.d();
    }

    @Override // p506z0.InterfaceC6961c1
    public final void f() {
        M0.t tVar = this.f21819c;
        C1443o3 c1443o3 = tVar.f11931h;
        if (c1443o3 != null) {
            c1443o3.dispose();
        }
        tVar.a();
    }

    @Override // p506z0.InterfaceC6961c1
    public final void e() {
    }
}
