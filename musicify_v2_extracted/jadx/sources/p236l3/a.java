package p236l3;

import J3.C1366x;
import X2.k;
import X2.q;
import X2.s;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends q {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public s f63407d = s.a.f25535a;

    @Override // X2.k
    public final s a() {
        return this.f63407d;
    }

    @Override // X2.k
    public final k b() {
        a aVar = new a();
        aVar.f63407d = this.f63407d;
        aVar.f25532a = this.f25532a;
        aVar.f25533b = this.f25533b;
        aVar.f25534c = this.f25534c;
        return aVar;
    }

    @Override // X2.k
    public final void c(s sVar) {
        this.f63407d = sVar;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("EmittableText(");
        sb2.append(this.f25532a);
        sb2.append(", style=");
        sb2.append(this.f25533b);
        sb2.append(", modifier=");
        sb2.append(this.f63407d);
        sb2.append(", maxLines=");
        return C1366x.d(sb2, this.f25534c, ')');
    }
}
