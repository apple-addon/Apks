package Wi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class p implements p388sj.o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p249lj.b f25133b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p249lj.b f25134c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final u f25135d;

    public p() {
        throw null;
    }

    public p(u kotlinClass, Yi.k packageProto, p065cj.f nameResolver, p388sj.n abiStability) {
        kotlin.jvm.internal.l.g(kotlinClass, "kotlinClass");
        kotlin.jvm.internal.l.g(packageProto, "packageProto");
        kotlin.jvm.internal.l.g(nameResolver, "nameResolver");
        kotlin.jvm.internal.l.g(abiStability, "abiStability");
        p249lj.b bVar = new p249lj.b(p249lj.b.e(kotlinClass.e()));
        Xi.a aVarB = kotlinClass.b();
        p249lj.b bVarC = null;
        String str = aVarB.f26433a == Xi.a.EnumC0281a.MULTIFILE_CLASS_PART ? aVarB.f26438f : null;
        if (str != null && str.length() > 0) {
            bVarC = p249lj.b.c(str);
        }
        this.f25133b = bVar;
        this.f25134c = bVarC;
        this.f25135d = kotlinClass;
        ej.h.f<Yi.k, Integer> packageModuleName = p043bj.a.f36272m;
        kotlin.jvm.internal.l.f(packageModuleName, "packageModuleName");
        Integer num = (Integer) p021aj.e.a(packageProto, packageModuleName);
        if (num != null) {
            nameResolver.c(num.intValue());
        }
    }

    public final p087dj.b b() {
        p087dj.c cVar;
        p249lj.b bVar = this.f25133b;
        String str = bVar.f64547a;
        int iLastIndexOf = str.lastIndexOf("/");
        if (iLastIndexOf == -1) {
            cVar = p087dj.c.f56896c;
            if (cVar == null) {
                p249lj.b.a(9);
                throw null;
            }
        } else {
            cVar = new p087dj.c(str.substring(0, iLastIndexOf).replace('/', '.'));
        }
        String strD = bVar.d();
        kotlin.jvm.internal.l.f(strD, "getInternalName(...)");
        return new p087dj.b(cVar, p087dj.f.o(Gj.A.f0('/', strD, strD)));
    }

    public final String toString() {
        return p.class.getSimpleName() + ": " + this.f25133b;
    }
}
