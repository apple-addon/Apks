package p190ij;

import Ei.C1087u;
import Ei.D;
import Ei.EnumC1073f;
import Ei.InterfaceC1072e;
import kotlin.Pair;
import kotlin.jvm.internal.l;
import p087dj.b;
import p087dj.f;
import p151gj.h;
import p426uj.AbstractC6333z;
import p426uj.H;
import wj.k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j extends g<Pair<? extends b, ? extends f>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f59907b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f59908c;

    public j(b bVar, f fVar) {
        super(new Pair(bVar, fVar));
        this.f59907b = bVar;
        this.f59908c = fVar;
    }

    @Override // p190ij.g
    public final AbstractC6333z a(D module) {
        H hM;
        l.g(module, "module");
        b bVar = this.f59907b;
        InterfaceC1072e interfaceC1072eA = C1087u.a(module, bVar);
        if (interfaceC1072eA != null) {
            int i10 = h.f58874a;
            if (!h.n(interfaceC1072eA, EnumC1073f.ENUM_CLASS)) {
                interfaceC1072eA = null;
            }
            if (interfaceC1072eA != null && (hM = interfaceC1072eA.m()) != null) {
                return hM;
            }
        }
        return wj.l.c(k.ERROR_ENUM_TYPE, bVar.toString(), this.f59908c.f56905a);
    }

    @Override // p190ij.g
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f59907b.f());
        sb2.append('.');
        sb2.append(this.f59908c);
        return sb2.toString();
    }
}
