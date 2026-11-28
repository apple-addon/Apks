package C3;

import Nj.AbstractC1687a;
import V0.C2558y;
import W.t0;
import W.v0;
import W.w0;
import W.x0;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.playback.BR;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.measurement.I4;
import com.google.android.gms.internal.measurement.L4;
import com.google.android.gms.internal.measurement.U4;
import com.google.android.gms.internal.measurement.X4;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.BiFunction;
import p506z0.C6994q;
import p506z0.E1;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: renamed from: C3.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0984b implements Re.Q, com.airbnb.epoxy.i0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static ExecutorService f1709b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1710a;

    public /* synthetic */ C0984b(int i10) {
        this.f1710a = i10;
    }

    public static final O1.k b(long j10, long j11) {
        int i10 = (int) (j10 >> 32);
        int i11 = (int) (j10 & 4294967295L);
        return new O1.k(i10, i11, ((int) (j11 >> 32)) + i10, ((int) (j11 & 4294967295L)) + i11);
    }

    public static final void c(H0.h hVar, InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(-709502251);
        if (c6994qI.s(i10 & 1, (i10 & 3) != 2)) {
            E1 e10 = L0.q.f11351a;
            L0.n nVar = (L0.n) c6994qI.y(e10);
            c6994qI.P(1967007413);
            Object[] objArr = new Object[0];
            L0.u uVar = L0.l.f11338e;
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = new L0.m(0);
                c6994qI.t(objA);
            }
            L0.l lVar = (L0.l) L0.d.b(objArr, uVar, (p308oi.a) objA, c6994qI, BR.showDescription);
            lVar.f11341c = (L0.n) c6994qI.y(e10);
            c6994qI.Y(false);
            Object[] objArr2 = {nVar};
            L0.u uVar2 = new L0.u(new t0(0), new Aa.h(nVar, 3, lVar));
            boolean zC = c6994qI.C(nVar) | c6994qI.C(lVar);
            Object objA2 = c6994qI.A();
            if (zC || objA2 == c0912a) {
                objA2 = new Ba.F(nVar, 2, lVar);
                c6994qI.t(objA2);
            }
            v0 v0Var = (v0) L0.d.b(objArr2, uVar2, (p308oi.a) objA2, c6994qI, 0);
            p506z0.F.a(e10.b(v0Var), H0.i.c(-412824043, true, new w0(hVar, v0Var, 0), c6994qI), c6994qI, 56);
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new x0(hVar, i10, 0);
        }
    }

    public static CompletableFuture d(p308oi.p pVar) {
        p108ei.f fVar = p108ei.f.f57341a;
        Nj.I i10 = Nj.I.DEFAULT;
        i10.getClass();
        if (i10 == Nj.I.LAZY) {
            throw new IllegalArgumentException((i10 + " start is not supported").toString());
        }
        p108ei.e eVarA = Nj.A.a(fVar, fVar, true);
        Xj.c cVar = Nj.Y.f13596a;
        if (eVarA != cVar && eVarA.get(ei.d.a.f57340a) == null) {
            eVarA = eVarA.plus(cVar);
        }
        CompletableFuture completableFuture = new CompletableFuture();
        AbstractC1687a aVar = new Sj.a(eVarA, completableFuture);
        completableFuture.handle((BiFunction) aVar);
        aVar.B0(i10, aVar, pVar);
        return completableFuture;
    }

    public static synchronized Executor e() {
        try {
            if (f1709b == null) {
                int i10 = d0.f1720a;
                f1709b = Executors.newSingleThreadExecutor(new Z("ExoPlayer:BackgroundExecutor"));
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f1709b;
    }

    public static final String f(Object obj) {
        return obj != null ? obj.getClass().getSimpleName() : "";
    }

    public static final p044bk.c h(Object obj, p044bk.c... cVarArr) throws IllegalAccessException, InvocationTargetException {
        Class[] clsArr;
        try {
            if (cVarArr.length == 0) {
                clsArr = new Class[0];
            } else {
                int length = cVarArr.length;
                Class[] clsArr2 = new Class[length];
                for (int i10 = 0; i10 < length; i10++) {
                    clsArr2[i10] = p044bk.c.class;
                }
                clsArr = clsArr2;
            }
            Object objInvoke = obj.getClass().getDeclaredMethod("serializer", (Class[]) Arrays.copyOf(clsArr, clsArr.length)).invoke(obj, Arrays.copyOf(cVarArr, cVarArr.length));
            if (objInvoke instanceof p044bk.c) {
                return (p044bk.c) objInvoke;
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        } catch (InvocationTargetException e10) {
            Throwable cause = e10.getCause();
            if (cause == null) {
                throw e10;
            }
            String message = cause.getMessage();
            if (message == null) {
                message = e10.getMessage();
            }
            throw new InvocationTargetException(cause, message);
        }
    }

    public static final void i(Object obj, p308oi.a message) {
        kotlin.jvm.internal.l.g(obj, "<this>");
        kotlin.jvm.internal.l.g(message, "message");
    }

    public static final void j(Object obj, p308oi.a message) {
        kotlin.jvm.internal.l.g(obj, "<this>");
        kotlin.jvm.internal.l.g(message, "message");
    }

    public static final long k(long j10, float f10) {
        return (Float.isNaN(f10) || f10 >= 1.0f) ? j10 : C2558y.b(j10, C2558y.d(j10) * f10);
    }

    public static final O1.k l(U0.d dVar) {
        return new O1.k(Math.round(dVar.f21745a), Math.round(dVar.f21746b), Math.round(dVar.f21747c), Math.round(dVar.f21748d));
    }

    public static void m(Status status, Object obj, Ve.l lVar) {
        if (status.a0()) {
            lVar.b(obj);
        } else {
            lVar.a(O2.j.g(status));
        }
    }

    @Override // Re.Q
    public Object a() {
        switch (this.f1710a) {
            case 3:
                return Boolean.valueOf(((X4) U4.f53616b.get()).b());
            default:
                return Long.valueOf(((L4) I4.f53457b.get()).f());
        }
    }

    @Override // com.airbnb.epoxy.i0
    public /* bridge */ /* synthetic */ void g(AbstractC3245w abstractC3245w, Object obj, int i10) {
    }

    public C0984b(X.U u9) {
        this.f1710a = 7;
    }
}
