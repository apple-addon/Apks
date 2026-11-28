package p004a1;

import F.K;
import F9.g;
import F9.h;
import O1.n;
import U0.f;
import V0.a0;
import V0.f0;
import X0.e;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements k, f, i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public K<C0327a, e> f28636c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public K<C0327a, h> f28637d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C0327a f28638e;

    /* JADX INFO: renamed from: a1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0327a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public f0 f28639a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f28640b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public n f28641c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f28642d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public j f28643e;

        public C0327a(f0 f0Var, long j10, n nVar, float f10, j jVar) {
            this.f28639a = f0Var;
            this.f28640b = j10;
            this.f28641c = nVar;
            this.f28642d = f10;
            this.f28643e = jVar;
        }

        public static C0327a a(C0327a c0327a) {
            return new C0327a(c0327a.f28639a, c0327a.f28640b, c0327a.f28641c, c0327a.f28642d, c0327a.f28643e);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0327a)) {
                return false;
            }
            C0327a c0327a = (C0327a) obj;
            return l.c(this.f28639a, c0327a.f28639a) && f.a(this.f28640b, c0327a.f28640b) && this.f28641c == c0327a.f28641c && Float.compare(this.f28642d, c0327a.f28642d) == 0 && l.c(this.f28643e, c0327a.f28643e);
        }

        public final int hashCode() {
            int iB = g.b(this.f28642d, (this.f28641c.hashCode() + h.b(this.f28639a.hashCode() * 31, 31, this.f28640b)) * 31, 31);
            j jVar = this.f28643e;
            return iB + (jVar == null ? 0 : jVar.hashCode());
        }

        public final String toString() {
            return "ShadowKey(shape=" + this.f28639a + ", size=" + ((Object) f.g(this.f28640b)) + ", layoutDirection=" + this.f28641c + ", density=" + this.f28642d + ", shadow=" + this.f28643e + ')';
        }
    }

    @Override // p004a1.k
    public final g a(f0 f0Var, j jVar) {
        return new g(f0Var, jVar, this);
    }

    @Override // p004a1.i
    public final h b(f0 f0Var, long j10, n nVar, e eVar, j jVar) {
        h hVarD;
        synchronized (this) {
            C0327a c0327a = this.f28638e;
            if (c0327a == null) {
                C0327a c0327a2 = new C0327a(a0.f23213a, 0L, n.Ltr, 1.0f, null);
                this.f28638e = c0327a2;
                c0327a = c0327a2;
            }
            c0327a.f28639a = f0Var;
            c0327a.f28640b = j10;
            c0327a.f28641c = nVar;
            c0327a.f28642d = eVar.getDensity();
            c0327a.f28643e = jVar;
            K<C0327a, h> k10 = this.f28637d;
            if (k10 == null) {
                k10 = new K<>((Object) null);
                this.f28637d = k10;
            }
            hVarD = k10.d(c0327a);
            if (hVarD == null) {
                hVarD = new h(jVar, f0Var.a(j10, nVar, eVar));
                K<C0327a, h> k11 = this.f28637d;
                if (k11 == null) {
                    k11 = new K<>((Object) null);
                    this.f28637d = k11;
                }
                k11.m(C0327a.a(c0327a), hVarD);
            }
        }
        return hVarD;
    }

    @Override // p004a1.k
    public final d c(f0 f0Var, j jVar) {
        return new d(f0Var, jVar, this);
    }

    @Override // p004a1.f
    public final e d(f0 f0Var, long j10, n nVar, e eVar, j jVar) {
        e eVarD;
        synchronized (this) {
            C0327a c0327a = this.f28638e;
            if (c0327a == null) {
                C0327a c0327a2 = new C0327a(a0.f23213a, 0L, n.Ltr, 1.0f, null);
                this.f28638e = c0327a2;
                c0327a = c0327a2;
            }
            c0327a.f28639a = f0Var;
            c0327a.f28640b = j10;
            c0327a.f28641c = nVar;
            c0327a.f28642d = eVar.getDensity();
            c0327a.f28643e = new j(jVar.f28666a, jVar.f28667b, 0L, jVar.f28670e, jVar.f28671f, jVar.f28669d);
            K<C0327a, e> k10 = this.f28636c;
            if (k10 == null) {
                k10 = new K<>((Object) null);
                this.f28636c = k10;
            }
            eVarD = k10.d(c0327a);
            if (eVarD == null) {
                eVarD = new e(jVar, f0Var.a(j10, nVar, eVar));
                K<C0327a, e> k11 = this.f28636c;
                if (k11 == null) {
                    k11 = new K<>((Object) null);
                    this.f28636c = k11;
                }
                k11.m(C0327a.a(c0327a), eVarD);
            }
        }
        return eVarD;
    }
}
