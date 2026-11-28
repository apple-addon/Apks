package p195j3;

import Zj.a;
import Zj.d;
import androidx.glance.session.SessionWorker;
import androidx.work.c;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r implements InterfaceC5091k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class<? extends c> f60106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f60107b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final K.a f60108c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Zj.c f60109d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q f60110e;

    public r() {
        throw null;
    }

    public r(int i10) {
        l lVar = new l(0);
        K.a aVar = K.f60041a;
        this.f60106a = SessionWorker.class;
        this.f60107b = lVar;
        this.f60108c = aVar;
        this.f60109d = d.a();
        this.f60110e = new q(this);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object b(r rVar, p pVar, p150gi.c cVar) throws Throwable {
        m mVar;
        Zj.c cVar2;
        a aVar;
        if (cVar instanceof m) {
            mVar = (m) cVar;
            int i10 = mVar.f60092f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mVar.f60092f = i10 - Integer.MIN_VALUE;
            } else {
                mVar = new m(rVar, cVar);
            }
        } else {
            mVar = new m(rVar, cVar);
        }
        Object obj = mVar.f60090d;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = mVar.f60092f;
        try {
            if (i11 == 0) {
                p020ai.r.b(obj);
                cVar2 = rVar.f60109d;
                mVar.f60087a = rVar;
                mVar.f60088b = pVar;
                mVar.f60089c = cVar2;
                mVar.f60092f = 1;
                if (cVar2.a(mVar) != aVar2) {
                }
                return aVar2;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar = (a) mVar.f60087a;
                try {
                    p020ai.r.b(obj);
                    aVar.b(null);
                    return obj;
                } catch (Throwable th2) {
                    th = th2;
                    aVar.b(null);
                    throw th;
                }
            }
            Zj.c cVar3 = mVar.f60089c;
            pVar = mVar.f60088b;
            r rVar2 = (r) mVar.f60087a;
            p020ai.r.b(obj);
            cVar2 = cVar3;
            rVar = rVar2;
            q qVar = rVar.f60110e;
            mVar.f60087a = cVar2;
            mVar.f60088b = null;
            mVar.f60089c = null;
            mVar.f60092f = 2;
            Object objInvoke = pVar.invoke(qVar, mVar);
            if (objInvoke != aVar2) {
                Zj.c cVar4 = cVar2;
                obj = objInvoke;
                aVar = cVar4;
                aVar.b(null);
                return obj;
            }
            return aVar2;
        } catch (Throwable th3) {
            th = th3;
            aVar = cVar2;
            aVar.b(null);
            throw th;
        }
    }

    @Override // p195j3.InterfaceC5091k
    public final Object a(p pVar, p150gi.c cVar) {
        return b(this, pVar, cVar);
    }
}
