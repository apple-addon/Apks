package A1;

import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f141a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f142b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f143c;

    public m(int i10, p429v1.d dVar) {
        this.f141a = i10;
        this.f143c = dVar;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    public float a(boolean z10, boolean z11, boolean z12, int i10) {
        boolean z13;
        int i11 = 1;
        D d10 = (D) this.f143c;
        if (z10) {
            int iD = p378s7.x.d(d10.f124f, i10, z10);
            int lineStart = d10.f124f.getLineStart(iD);
            int iF = d10.f(iD);
            if (i10 == lineStart || i10 == iF) {
                z13 = true;
            } else {
                z13 = false;
            }
        } else {
            z13 = false;
        }
        int i12 = i10 * 4;
        if (!z12) {
            i11 = z13 ? 2 : 3;
        } else if (z13) {
            i11 = 0;
        }
        int i13 = i12 + i11;
        if (this.f141a == i13) {
            return this.f142b;
        }
        float fH = z12 ? d10.h(i10, z10) : d10.i(i10, z10);
        if (z11) {
            this.f141a = i13;
            this.f142b = fH;
        }
        return fH;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object b(float f10, p150gi.c cVar) {
        p429v1.g gVar;
        if (cVar instanceof p429v1.g) {
            gVar = (p429v1.g) cVar;
            int i10 = gVar.f77177c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f77177c = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new p429v1.g(this, cVar);
            }
        } else {
            gVar = new p429v1.g(this, cVar);
        }
        Object objInvoke = gVar.f77175a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = gVar.f77177c;
        if (i11 == 0) {
            p020ai.r.b(objInvoke);
            Float f11 = new Float(f10);
            gVar.f77177c = 1;
            objInvoke = ((p429v1.d) this.f143c).invoke(f11, gVar);
            if (objInvoke == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(objInvoke);
        }
        this.f142b += ((Number) objInvoke).floatValue();
        return Unit.f62964a;
    }

    public m(D d10) {
        this.f143c = d10;
        this.f141a = -1;
    }
}
