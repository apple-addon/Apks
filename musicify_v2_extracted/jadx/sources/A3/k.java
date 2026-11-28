package A3;

import Uf.l0;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l0 f197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f198b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ByteBuffer[] f199c = new ByteBuffer[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f200d;

    public k(l0 l0Var) {
        this.f197a = l0Var;
        l.a aVar = l.a.f202e;
        this.f200d = false;
    }

    public final l.a a(l.a aVar) throws l.c {
        if (aVar.equals(l.a.f202e)) {
            throw new l.c(aVar);
        }
        int i10 = 0;
        while (true) {
            l0 l0Var = this.f197a;
            if (i10 >= l0Var.f22822d) {
                return aVar;
            }
            l lVar = (l) l0Var.get(i10);
            l.a aVarA = lVar.a(aVar);
            if (lVar.isActive()) {
                F3.m.y(!aVarA.equals(l.a.f202e));
                aVar = aVarA;
            }
            i10++;
        }
    }

    @Deprecated
    public final void b() {
        l.b bVar = l.b.f207b;
        ArrayList arrayList = this.f198b;
        arrayList.clear();
        this.f200d = false;
        long jB = bVar.f208a;
        int i10 = 0;
        while (true) {
            l0 l0Var = this.f197a;
            if (i10 >= l0Var.f22822d) {
                break;
            }
            l lVar = (l) l0Var.get(i10);
            lVar.c(new l.b(jB));
            if (lVar.isActive()) {
                jB = lVar.b(jB);
                F3.m.y(jB >= 0);
                arrayList.add(lVar);
            }
            i10++;
        }
        this.f199c = new ByteBuffer[arrayList.size()];
        for (int i11 = 0; i11 <= c(); i11++) {
            this.f199c[i11] = ((l) arrayList.get(i11)).getOutput();
        }
    }

    public final int c() {
        return this.f199c.length - 1;
    }

    public final boolean d() {
        return this.f200d && ((l) this.f198b.get(c())).isEnded() && !this.f199c[c()].hasRemaining();
    }

    public final boolean e() {
        return !this.f198b.isEmpty();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof k) {
            k kVar = (k) obj;
            l0 l0Var = this.f197a;
            if (l0Var.f22822d == kVar.f197a.f22822d) {
                for (int i10 = 0; i10 < l0Var.f22822d; i10++) {
                    if (l0Var.get(i10) == kVar.f197a.get(i10)) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final void f(ByteBuffer byteBuffer) {
        boolean z10;
        for (boolean z11 = true; z11; z11 = z10) {
            z10 = false;
            for (int i10 = 0; i10 <= c(); i10++) {
                if (!this.f199c[i10].hasRemaining()) {
                    ArrayList arrayList = this.f198b;
                    l lVar = (l) arrayList.get(i10);
                    if (!lVar.isEnded()) {
                        ByteBuffer byteBuffer2 = i10 > 0 ? this.f199c[i10 - 1] : byteBuffer.hasRemaining() ? byteBuffer : l.f201a;
                        long jRemaining = byteBuffer2.remaining();
                        lVar.queueInput(byteBuffer2);
                        this.f199c[i10] = lVar.getOutput();
                        z10 |= jRemaining - ((long) byteBuffer2.remaining()) > 0 || this.f199c[i10].hasRemaining();
                    } else if (!this.f199c[i10].hasRemaining() && i10 < c()) {
                        ((l) arrayList.get(i10 + 1)).queueEndOfStream();
                    }
                }
            }
        }
    }

    public final int hashCode() {
        return this.f197a.hashCode();
    }
}
