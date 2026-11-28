package Z5;

import Nj.C1699g;
import Nj.C1716o0;
import wk.C6716f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f28154a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p178i6.k f28155b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Zj.i f28156c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l f28157d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends wk.n {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Exception f28158b;

        @Override // wk.n, wk.I
        public final long m0(C6716f c6716f, long j10) throws Exception {
            try {
                return super.m0(c6716f, j10);
            } catch (Exception e10) {
                this.f28158b = e10;
                throw e10;
            }
        }
    }

    /* JADX INFO: renamed from: Z5.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0315b implements i.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final l f28159a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Zj.i f28160b;

        public C0315b(int i10, l lVar) {
            this.f28159a = lVar;
            int i11 = Zj.j.f28621a;
            this.f28160b = new Zj.i(i10, 0);
        }

        @Override // Z5.i.a
        public final b a(p052c6.m mVar, p178i6.k kVar) {
            return new b(mVar.f36599a, kVar, this.f28160b, this.f28159a);
        }

        public final boolean equals(Object obj) {
            return obj instanceof C0315b;
        }

        public final int hashCode() {
            return C0315b.class.hashCode();
        }
    }

    public b(p pVar, p178i6.k kVar, Zj.i iVar, l lVar) {
        this.f28154a = pVar;
        this.f28155b = kVar;
        this.f28156c = iVar;
        this.f28157d = lVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // Z5.i
    public final Object a(p150gi.c cVar) throws Throwable {
        c cVar2;
        Zj.i iVar;
        Throwable th2;
        Zj.e eVar;
        if (cVar instanceof c) {
            cVar2 = (c) cVar;
            int i10 = cVar2.f28165e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar2.f28165e = i10 - Integer.MIN_VALUE;
            } else {
                cVar2 = new c(this, cVar);
            }
        } else {
            cVar2 = new c(this, cVar);
        }
        Object obj = cVar2.f28163c;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = cVar2.f28165e;
        try {
            if (i11 == 0) {
                p020ai.r.b(obj);
                cVar2.f28161a = this;
                iVar = this.f28156c;
                cVar2.f28162b = iVar;
                cVar2.f28165e = 1;
                if (iVar.c(cVar2) != aVar) {
                }
                return aVar;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                eVar = (Zj.e) cVar2.f28161a;
                try {
                    p020ai.r.b(obj);
                    g gVar = (g) obj;
                    eVar.release();
                    return gVar;
                } catch (Throwable th3) {
                    th2 = th3;
                    eVar.release();
                    throw th2;
                }
            }
            Zj.i iVar2 = cVar2.f28162b;
            b bVar = (b) cVar2.f28161a;
            p020ai.r.b(obj);
            iVar = iVar2;
            this = bVar;
            d dVar = new d(this);
            cVar2.f28161a = iVar;
            cVar2.f28162b = null;
            cVar2.f28165e = 2;
            Object objF = C1699g.f(p108ei.f.f57341a, new C1716o0(dVar, null), cVar2);
            if (objF != aVar) {
                Zj.i iVar3 = iVar;
                obj = objF;
                eVar = iVar3;
                g gVar2 = (g) obj;
                eVar.release();
                return gVar2;
            }
            return aVar;
        } catch (Throwable th4) {
            Zj.i iVar4 = iVar;
            th2 = th4;
            eVar = iVar4;
            eVar.release();
            throw th2;
        }
    }
}
