package p003a0;

import O1.c;
import O1.n;
import R.d;
import U0.f;
import V0.U;
import V0.f0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class a implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f28628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f28629b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f28630c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f28631d;

    public a(b bVar, b bVar2, b bVar3, b bVar4) {
        this.f28628a = bVar;
        this.f28629b = bVar2;
        this.f28630c = bVar3;
        this.f28631d = bVar4;
    }

    public static /* synthetic */ a c(a aVar, b bVar, b bVar2, b bVar3, b bVar4, int i10) {
        if ((i10 & 1) != 0) {
            bVar = aVar.f28628a;
        }
        if ((i10 & 2) != 0) {
            bVar2 = aVar.f28629b;
        }
        if ((i10 & 4) != 0) {
            bVar3 = aVar.f28630c;
        }
        if ((i10 & 8) != 0) {
            bVar4 = aVar.f28631d;
        }
        return aVar.b(bVar, bVar2, bVar3, bVar4);
    }

    @Override // V0.f0
    public final U a(long j10, n nVar, c cVar) {
        float fA = this.f28628a.a(j10, cVar);
        float fA2 = this.f28629b.a(j10, cVar);
        float fA3 = this.f28630c.a(j10, cVar);
        float fA4 = this.f28631d.a(j10, cVar);
        float fC = f.c(j10);
        float f10 = fA + fA4;
        if (f10 > fC) {
            float f11 = fC / f10;
            fA *= f11;
            fA4 *= f11;
        }
        float f12 = fA2 + fA3;
        if (f12 > fC) {
            float f13 = fC / f12;
            fA2 *= f13;
            fA3 *= f13;
        }
        if (fA < 0.0f || fA2 < 0.0f || fA3 < 0.0f || fA4 < 0.0f) {
            d.a("Corner size in Px can't be negative(topStart = " + fA + ", topEnd = " + fA2 + ", bottomEnd = " + fA3 + ", bottomStart = " + fA4 + ")!");
        }
        return d(j10, fA, fA2, fA3, fA4, nVar);
    }

    public abstract g b(b bVar, b bVar2, b bVar3, b bVar4);

    public abstract U d(long j10, float f10, float f11, float f12, float f13, n nVar);
}
