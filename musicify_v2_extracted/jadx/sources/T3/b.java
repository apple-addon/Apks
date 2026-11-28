package T3;

import H3.f;
import H3.g;
import H3.h;
import java.nio.ByteBuffer;
import p450w4.i;
import p450w4.j;
import p450w4.l;
import p450w4.m;
import p450w4.n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b extends h implements i {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final n f20813n;

    public b(n nVar) {
        super(new l[2], new m[2]);
        int i10 = this.f6081g;
        f[] fVarArr = this.f6079e;
        F3.m.y(i10 == fVarArr.length);
        for (f fVar : fVarArr) {
            fVar.o(1024);
        }
        this.f20813n = nVar;
    }

    @Override // H3.h
    public final f c() {
        return new l();
    }

    @Override // H3.h
    public final g d() {
        return new p450w4.g(this);
    }

    @Override // H3.h
    public final H3.e e(Throwable th2) {
        return new j("Unexpected decode error", th2);
    }

    @Override // H3.h
    public final H3.e f(f fVar, g gVar, boolean z10) {
        l lVar = (l) fVar;
        m mVar = (m) gVar;
        try {
            ByteBuffer byteBuffer = lVar.f6068d;
            byteBuffer.getClass();
            byte[] bArrArray = byteBuffer.array();
            int iLimit = byteBuffer.limit();
            n nVar = this.f20813n;
            if (z10) {
                nVar.reset();
            }
            p450w4.h hVarA = nVar.a(bArrArray, 0, iLimit);
            long j10 = lVar.f6070f;
            long j11 = lVar.f80230j;
            mVar.f6073b = j10;
            mVar.f80231d = hVarA;
            if (j11 != Long.MAX_VALUE) {
                j10 = j11;
            }
            mVar.f80232e = j10;
            mVar.f6074c = false;
            return null;
        } catch (j e10) {
            return e10;
        }
    }

    @Override // p450w4.i
    public final void setPositionUs(long j10) {
    }
}
