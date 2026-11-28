package p133g1;

import E1.M;
import Gj.A;
import O1.d;
import Qj.H;
import Qj.InterfaceC1833h;
import Re.Q;
import Rj.C2043a;
import V0.I;
import Y0.e;
import android.view.KeyEvent;
import com.google.android.gms.internal.measurement.G4;
import com.google.android.gms.internal.measurement.H4;
import com.google.android.gms.internal.measurement.I4;
import com.google.android.gms.internal.measurement.L4;
import kotlin.jvm.internal.l;
import p020ai.r;
import p129fi.a;
import p291o1.C5567i;
import p291o1.InterfaceC5565h;
import p312p1.C5675o0;
import p426uj.AbstractC6327t;
import p426uj.AbstractC6333z;
import p426uj.o0;
import wj.i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58486a;

    public /* synthetic */ c(int i10) {
        this.f58486a = i10;
    }

    public static d b() {
        return new d(1.0f, 1.0f);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final a c(InterfaceC1833h interfaceC1833h, Object obj, Object obj2, p150gi.c cVar) {
        H h3;
        if (cVar instanceof H) {
            h3 = (H) cVar;
            int i10 = h3.f15969c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                h3.f15969c = i10 - Integer.MIN_VALUE;
            } else {
                h3 = new H(cVar);
            }
        } else {
            h3 = new H(cVar);
        }
        Object obj3 = h3.f15968b;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = h3.f15969c;
        if (i11 == 0) {
            r.b(obj3);
            h3.f15967a = obj2;
            h3.f15969c = 1;
            if (interfaceC1833h.emit(obj, h3) == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj2 = h3.f15967a;
            r.b(obj3);
        }
        throw new C2043a(obj2);
    }

    public static void d(String str, boolean z10) {
        if (!z10) {
            throw new IllegalArgumentException(str);
        }
    }

    public static void e(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException();
        }
    }

    public static void f(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static void g(String str, boolean z10) {
        if (!z10) {
            throw new IllegalStateException(str);
        }
    }

    public static final void h(p291o1.H h3) throws Exception {
        try {
            h3.Z1();
        } catch (Exception e10) {
            String message = e10.getMessage();
            if (message == null) {
                message = "";
            }
            if (!A.F(message, "mViewFlags", false) && !A.F(message, "LayoutNode", false)) {
                throw e10;
            }
        }
    }

    public static final long i(KeyEvent keyEvent) {
        return M.b(keyEvent.getKeyCode());
    }

    public static final int j(KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        if (action != 0) {
            return action != 1 ? 0 : 1;
        }
        return 2;
    }

    public static boolean k() {
        try {
            Class.forName("android.app.Application", false, null);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static final boolean l(AbstractC6333z abstractC6333z) {
        l.g(abstractC6333z, "<this>");
        o0 o0VarK0 = abstractC6333z.K0();
        if (o0VarK0 instanceof i) {
            return true;
        }
        return (o0VarK0 instanceof AbstractC6327t) && (((AbstractC6327t) o0VarK0).O0() instanceof i);
    }

    public static final void m(InterfaceC5565h interfaceC5565h, p308oi.l lVar) {
        l.g(interfaceC5565h, "<this>");
        I i10 = (I) C5567i.a(interfaceC5565h, C5675o0.f67965g);
        e eVarC = i10.c();
        try {
            lVar.invoke(eVarC);
        } finally {
            i10.a(eVarC);
        }
    }

    @Override // Re.Q
    public Object a() {
        switch (this.f58486a) {
            case 3:
                return Boolean.valueOf(((G4) H4.f53450b.get()).b());
            default:
                return Long.valueOf(((L4) I4.f53457b.get()).p0());
        }
    }
}
