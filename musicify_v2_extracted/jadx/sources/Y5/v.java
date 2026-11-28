package Y5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class v extends kotlin.jvm.internal.n implements p308oi.l<b.AbstractC0289b, b.AbstractC0289b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Z0.c f26784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Z0.c f26785b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Z0.c f26786c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(Z0.c cVar, Z0.c cVar2, Z0.c cVar3) {
        super(1);
        this.f26784a = cVar;
        this.f26785b = cVar2;
        this.f26786c = cVar3;
    }

    @Override // p308oi.l
    public final b.AbstractC0289b invoke(b.AbstractC0289b abstractC0289b) {
        b.AbstractC0289b abstractC0289b2 = abstractC0289b;
        if (abstractC0289b2 instanceof b.AbstractC0289b.c) {
            Z0.c cVar = this.f26784a;
            b.AbstractC0289b.c cVar2 = (b.AbstractC0289b.c) abstractC0289b2;
            if (cVar == null) {
                return cVar2;
            }
            cVar2.getClass();
            return new b.AbstractC0289b.c(cVar);
        }
        if (!(abstractC0289b2 instanceof b.AbstractC0289b.C0290b)) {
            return abstractC0289b2;
        }
        b.AbstractC0289b.C0290b c0290b = (b.AbstractC0289b.C0290b) abstractC0289b2;
        p178i6.e eVar = c0290b.f26729b;
        if (eVar.f59582c instanceof p178i6.j) {
            Z0.c cVar3 = this.f26785b;
            return cVar3 != null ? new b.AbstractC0289b.C0290b(cVar3, eVar) : c0290b;
        }
        Z0.c cVar4 = this.f26786c;
        return cVar4 != null ? new b.AbstractC0289b.C0290b(cVar4, eVar) : c0290b;
    }
}
