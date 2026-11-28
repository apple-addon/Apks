package p195j3;

import K.C1566w0;
import M5.C;
import M5.j;
import M5.q;
import M5.u;
import N5.Z;
import V5.b;
import android.content.Context;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.utils.m;
import androidx.work.impl.utils.n;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p020ai.r;
import p042bi.o;
import p150gi.c;
import p221k8.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f60041a = new a();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public final Object a(Context context, String str, j jVar, u uVar, p pVar) throws Throwable {
            l.g(context, "context");
            Z zF = Z.f(context);
            l.f(zF, "getInstance(...)");
            Object objB = V.b(zF.a(str, jVar, uVar).getResult(), pVar);
            return objB == p129fi.a.COROUTINE_SUSPENDED ? objB : Unit.f62964a;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        public final Object b(Context context, String name, c cVar) throws Throwable {
            J j10;
            if (cVar instanceof J) {
                j10 = (J) cVar;
                int i10 = j10.f60040c;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    j10.f60040c = i10 - Integer.MIN_VALUE;
                } else {
                    j10 = new J(this, cVar);
                }
            } else {
                j10 = new J(this, cVar);
            }
            Object objB = j10.f60038a;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i11 = j10.f60040c;
            boolean z10 = true;
            if (i11 == 0) {
                r.b(objB);
                l.g(context, "context");
                Z zF = Z.f(context);
                l.f(zF, "getInstance(...)");
                WorkDatabase workDatabase = zF.f13011c;
                l.g(workDatabase, "<this>");
                b executor = zF.f13012d;
                l.g(executor, "executor");
                l.g(name, "name");
                C1566w0 c1566w0 = new C1566w0(name, 2);
                m mVarB = executor.b();
                l.f(mVarB, "getSerialTaskExecutor(...)");
                T1.c.d dVarA = q.a(mVarB, "loadStatusFuture", new n(c1566w0, 0, workDatabase));
                j10.f60040c = 1;
                objB = V.b(dVarA, j10);
                if (objB == aVar) {
                    return aVar;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(objB);
            }
            List list = (List) objB;
            int size = list.size();
            for (int i12 = 0; i12 < size; i12++) {
                if (o.t(C.b.RUNNING, C.b.ENQUEUED).contains(((C) list.get(i12)).f12228b)) {
                    return Boolean.valueOf(z10);
                }
            }
            z10 = false;
            return Boolean.valueOf(z10);
        }
    }
}
