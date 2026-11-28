package X2;

import J3.C1366x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l extends q {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public s f25521d = s.a.f25535a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f25522e = true;

    @Override // X2.k
    public final s a() {
        return this.f25521d;
    }

    @Override // X2.k
    public final k b() {
        l lVar = new l();
        lVar.f25521d = this.f25521d;
        lVar.f25532a = this.f25532a;
        lVar.f25533b = this.f25533b;
        lVar.f25522e = this.f25522e;
        lVar.f25534c = this.f25534c;
        return lVar;
    }

    @Override // X2.k
    public final void c(s sVar) {
        this.f25521d = sVar;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("EmittableButton('");
        sb2.append(this.f25532a);
        sb2.append("', enabled=");
        sb2.append(this.f25522e);
        sb2.append(", style=");
        sb2.append(this.f25533b);
        sb2.append(", colors=null modifier=");
        sb2.append(this.f25521d);
        sb2.append(", maxLines=");
        return C1366x.d(sb2, this.f25534c, ')');
    }
}
