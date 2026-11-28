package p137g5;

import N5.b0;
import androidx.room.F;
import androidx.room.G;
import p020ai.r;
import p116f5.n;
import p150gi.i;
import p308oi.l;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements G, n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p137g5.a f58611a;

    /* JADX INFO: compiled from: MusicApp */
    public final class a<T> implements F<T>, n {
        public a() {
        }

        @Override // androidx.room.InterfaceC2984s
        public final Object c(String str, l lVar, p150gi.c cVar) {
            return c.this.c(str, lVar, cVar);
        }

        @Override // p116f5.n
        public final p295o5.a d() {
            return c.this.f58611a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f58613a;

        static {
            int[] iArr = new int[G.a.values().length];
            try {
                iArr[G.a.DEFERRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[G.a.IMMEDIATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[G.a.EXCLUSIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f58613a = iArr;
        }
    }

    public c(p137g5.a aVar) {
        this.f58611a = aVar;
    }

    @Override // androidx.room.G
    public final Object a(G.a aVar, p pVar, i iVar) {
        return e(aVar, pVar, iVar);
    }

    @Override // androidx.room.G
    public final Object b(i iVar) {
        return Boolean.valueOf(this.f58611a.f58609a.C0());
    }

    @Override // androidx.room.InterfaceC2984s
    public final Object c(String str, l lVar, p150gi.c cVar) throws Exception {
        e eVarJ0 = this.f58611a.J0(str);
        try {
            Object objInvoke = lVar.invoke(eVarJ0);
            eVarJ0.close();
            return objInvoke;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                b0.b(eVarJ0, th2);
                throw th3;
            }
        }
    }

    @Override // p116f5.n
    public final p295o5.a d() {
        return this.f58611a;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0092  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(G.a aVar, p pVar, p150gi.c cVar) throws Throwable {
        d dVar;
        c cVar2;
        p316p5.b bVar;
        if (cVar instanceof d) {
            dVar = (d) cVar;
            int i10 = dVar.f58618e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f58618e = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(this, cVar);
            }
        } else {
            dVar = new d(this, cVar);
        }
        Object obj = dVar.f58616c;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = dVar.f58618e;
        if (i11 == 0) {
            r.b(obj);
            p316p5.b bVar2 = this.f58611a.f58609a;
            bVar2.C0();
            int i12 = b.f58613a[aVar.ordinal()];
            if (i12 == 1) {
                bVar2.j0();
            } else if (i12 == 2) {
                bVar2.M();
            } else {
                if (i12 != 3) {
                    throw new p020ai.n();
                }
                bVar2.D();
            }
            try {
                a aVar3 = new a();
                dVar.f58614a = this;
                dVar.f58615b = bVar2;
                dVar.f58618e = 1;
                Object objInvoke = pVar.invoke(aVar3, dVar);
                if (objInvoke == aVar2) {
                    return aVar2;
                }
                cVar2 = this;
                bVar = bVar2;
                obj = objInvoke;
            } catch (Throwable th2) {
                th = th2;
                cVar2 = this;
                bVar = bVar2;
                bVar.Q();
                if (!bVar.C0()) {
                    cVar2.getClass();
                }
                throw th;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bVar = dVar.f58615b;
            cVar2 = dVar.f58614a;
            try {
                r.b(obj);
            } catch (Throwable th3) {
                th = th3;
                bVar.Q();
                if (!bVar.C0()) {
                    cVar2.getClass();
                }
                throw th;
            }
        }
        bVar.K();
        bVar.Q();
        if (!bVar.C0()) {
            cVar2.getClass();
        }
        return obj;
    }
}
