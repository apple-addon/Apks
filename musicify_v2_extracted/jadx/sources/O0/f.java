package O0;

import H.C1151a;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f14359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f14360b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p<String, i.b, String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f14361a = new a(2);

        @Override // p308oi.p
        public final String invoke(String str, i.b bVar) {
            String str2 = str;
            i.b bVar2 = bVar;
            if (str2.length() == 0) {
                return bVar2.toString();
            }
            return str2 + ", " + bVar2;
        }
    }

    public f(i iVar, i iVar2) {
        this.f14359a = iVar;
        this.f14360b = iVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // O0.i
    public final <R> R b(R r10, p<? super R, ? super i.b, ? extends R> pVar) {
        return (R) this.f14360b.b(this.f14359a.b(r10, pVar), pVar);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return kotlin.jvm.internal.l.c(this.f14359a, fVar.f14359a) && kotlin.jvm.internal.l.c(this.f14360b, fVar.f14360b);
    }

    public final int hashCode() {
        return (this.f14360b.hashCode() * 31) + this.f14359a.hashCode();
    }

    @Override // O0.i
    public final boolean l(p308oi.l<? super i.b, Boolean> lVar) {
        return this.f14359a.l(lVar) && this.f14360b.l(lVar);
    }

    public final String toString() {
        return C1151a.f(new StringBuilder("["), (String) b("", a.f14361a), ']');
    }
}
