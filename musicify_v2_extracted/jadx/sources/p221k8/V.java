package p221k8;

import Fe.g;
import Fe.h;
import J3.C1338g;
import N5.RunnableC1672x;
import Nj.AbstractC1696e0;
import Nj.C;
import Nj.C1709l;
import Nj.C1727u0;
import Nj.N0;
import Nj.X0;
import Re.Q;
import T1.b;
import T1.d;
import T1.e;
import Uj.C2508g;
import Uj.C2509h;
import Zf.q;
import android.os.Bundle;
import android.os.Parcel;
import androidx.fragment.app.ComponentCallbacksC2867o;
import com.apple.android.music.library3.W;
import com.google.android.gms.internal.measurement.I4;
import com.google.android.gms.internal.measurement.L4;
import com.google.android.gms.internal.measurement.L5;
import com.google.android.gms.internal.measurement.P5;
import java.util.concurrent.ExecutionException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.i;
import p042bi.C3148l;
import p129fi.a;
import p150gi.c;
import p245le.InterfaceC5409n;
import p308oi.p;
import p506z0.InterfaceC6959c;
import p506z0.o1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class V implements InterfaceC5409n, Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f62221a;

    public /* synthetic */ V(int i10) {
        this.f62221a = i10;
    }

    public static final Object b(q qVar, Continuation continuation) throws Throwable {
        try {
            if (qVar.isDone()) {
                return b.r(qVar);
            }
            C1709l c1709l = new C1709l(1, W.c(continuation));
            qVar.o(new RunnableC1672x(qVar, c1709l, 1), d.INSTANCE);
            c1709l.u(new e(qVar));
            Object objR = c1709l.r();
            a aVar = a.COROUTINE_SUSPENDED;
            return objR;
        } catch (ExecutionException e10) {
            Throwable cause = e10.getCause();
            if (cause != null) {
                throw cause;
            }
            i iVar = new i();
            l.k(iVar, l.class.getName());
            throw iVar;
        }
    }

    public static final void c(o1 o1Var, InterfaceC6959c interfaceC6959c, int i10) {
        while (true) {
            int i11 = o1Var.f86107v;
            if (i10 > i11 && i10 < o1Var.f86106u) {
                return;
            }
            if (i11 == 0 && i10 == 0) {
                return;
            }
            o1Var.O();
            if (o1Var.y(o1Var.f86107v)) {
                interfaceC6959c.l();
            }
            o1Var.j();
        }
    }

    public static final void d(Bundle bundle, ComponentCallbacksC2867o componentCallbacksC2867o, String requestKey) {
        l.g(componentCallbacksC2867o, "<this>");
        l.g(requestKey, "requestKey");
        componentCallbacksC2867o.getParentFragmentManager().g0(requestKey, bundle);
    }

    public static final void e(ComponentCallbacksC2867o componentCallbacksC2867o, String str, p pVar) {
        componentCallbacksC2867o.getParentFragmentManager().h0(str, componentCallbacksC2867o, new C1338g(pVar, 4));
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final Object f(c cVar) {
        Object obj;
        p108ei.e context = cVar.getContext();
        C1727u0.i(context);
        Continuation continuationC = W.c(cVar);
        C2508g c2508g = continuationC instanceof C2508g ? (C2508g) continuationC : null;
        if (c2508g == null) {
            obj = Unit.f62964a;
        } else {
            C c10 = c2508g.f22927d;
            if (C2509h.c(c10, context)) {
                c2508g.f22929f = Unit.f62964a;
                c2508g.f13592c = 1;
                c10.l0(context, c2508g);
            } else {
                X0 x10 = new X0();
                p108ei.e eVarPlus = context.plus(x10);
                Unit unit = Unit.f62964a;
                c2508g.f22929f = unit;
                c2508g.f13592c = 1;
                c10.l0(eVarPlus, c2508g);
                if (x10.f13595a) {
                    AbstractC1696e0 abstractC1696e0A = N0.a();
                    C3148l<Nj.W<?>> c3148l = abstractC1696e0A.f13619d;
                    if (c3148l != null ? c3148l.isEmpty() : true) {
                        obj = Unit.f62964a;
                    } else {
                        if (abstractC1696e0A.f13617b >= 4294967296L) {
                            c2508g.f22929f = unit;
                            c2508g.f13592c = 1;
                            abstractC1696e0A.A0(c2508g);
                            obj = a.COROUTINE_SUSPENDED;
                        } else {
                            abstractC1696e0A.D0(true);
                            try {
                                c2508g.run();
                                do {
                                } while (abstractC1696e0A.M0());
                            } catch (Throwable th2) {
                                try {
                                    c2508g.i(th2);
                                } catch (Throwable th3) {
                                    abstractC1696e0A.z0(true);
                                    throw th3;
                                }
                            }
                            abstractC1696e0A.z0(true);
                            obj = Unit.f62964a;
                        }
                    }
                }
            }
            obj = a.COROUTINE_SUSPENDED;
        }
        return obj == a.COROUTINE_SUSPENDED ? obj : Unit.f62964a;
    }

    @Override // Re.Q
    public Object a() {
        switch (this.f62221a) {
            case 4:
                return Boolean.valueOf(((P5) L5.f53551b.get()).e());
            default:
                return ((L4) I4.f53457b.get()).g0();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p245le.InterfaceC5409n
    public void accept(Object obj, Object obj2) {
        Fe.e eVar = (Fe.e) ((g) obj).z();
        h hVar = new h((Ve.l) obj2);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken("com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
        int i10 = Fe.d.f4400a;
        parcelObtain.writeStrongBinder(hVar);
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            eVar.f4401f.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain.recycle();
            parcelObtain2.recycle();
        }
    }

    public /* synthetic */ V(Fe.a aVar) {
        this.f62221a = 2;
    }
}
