package I3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.media3.exoplayer.j f7181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7182b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.media3.exoplayer.j f7183c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f7184d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f7185e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f7186f = false;

    public x0(androidx.media3.exoplayer.j jVar, androidx.media3.exoplayer.j jVar2, int i10) {
        this.f7181a = jVar;
        this.f7182b = i10;
        this.f7183c = jVar2;
    }

    public static boolean g(androidx.media3.exoplayer.j jVar) {
        return jVar.getState() != 0;
    }

    public static void k(androidx.media3.exoplayer.j jVar, long j10) {
        jVar.setCurrentStreamFinal();
        if (jVar instanceof T3.e) {
            T3.e eVar = (T3.e) jVar;
            F3.m.y(eVar.f31643H);
            eVar.f20836m0 = j10;
        }
    }

    public final void a(androidx.media3.exoplayer.j jVar, C1287h c1287h) {
        F3.m.y(this.f7181a == jVar || this.f7183c == jVar);
        if (g(jVar)) {
            if (jVar == c1287h.f7079c) {
                c1287h.f7080d = null;
                c1287h.f7079c = null;
                c1287h.f7081e = true;
            }
            if (jVar.getState() == 2) {
                jVar.stop();
            }
            jVar.disable();
        }
    }

    public final int b() {
        boolean zG = g(this.f7181a);
        androidx.media3.exoplayer.j jVar = this.f7183c;
        return (zG ? 1 : 0) + ((jVar == null || !g(jVar)) ? 0 : 1);
    }

    public final androidx.media3.exoplayer.j c(d0 d0Var) {
        if (d0Var == null) {
            return null;
        }
        R3.J[] jArr = d0Var.f7021c;
        int i10 = this.f7182b;
        if (jArr[i10] == null) {
            return null;
        }
        androidx.media3.exoplayer.j jVar = this.f7181a;
        if (jVar.getStream() == jArr[i10]) {
            return jVar;
        }
        androidx.media3.exoplayer.j jVar2 = this.f7183c;
        if (jVar2 == null || jVar2.getStream() != jArr[i10]) {
            return null;
        }
        return jVar2;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0042  */
    public final boolean d(d0 d0Var, androidx.media3.exoplayer.j jVar) {
        d0 d0Var2;
        if (jVar != null) {
            R3.J[] jArr = d0Var.f7021c;
            int i10 = this.f7182b;
            R3.J j10 = jArr[i10];
            if (jVar.getStream() != null) {
                if (jVar.getStream() != j10) {
                    d0Var2 = d0Var.f7030m;
                    if (d0Var2 != null || d0Var2.f7021c[i10] != jVar.getStream()) {
                    }
                } else if (j10 != null && !jVar.hasReadStreamToEnd()) {
                    d0 d0Var3 = d0Var.f7030m;
                    if (!d0Var.f7025g.f7052h || d0Var3 == null || !d0Var3.f7023e || (!(jVar instanceof T3.e) && !(jVar instanceof P3.b) && jVar.getReadingPositionUs() < d0Var3.e())) {
                        d0Var2 = d0Var.f7030m;
                        return d0Var2 != null ? false : false;
                    }
                }
            }
        }
        return true;
    }

    public final boolean e() {
        int i10 = this.f7184d;
        return i10 == 2 || i10 == 4 || i10 == 3;
    }

    public final boolean f() {
        int i10 = this.f7184d;
        if (i10 == 0 || i10 == 2 || i10 == 4) {
            return g(this.f7181a);
        }
        androidx.media3.exoplayer.j jVar = this.f7183c;
        jVar.getClass();
        return jVar.getState() != 0;
    }

    public final void h(boolean z10) {
        if (z10) {
            if (this.f7185e) {
                this.f7181a.reset();
                this.f7185e = false;
                return;
            }
            return;
        }
        if (this.f7186f) {
            androidx.media3.exoplayer.j jVar = this.f7183c;
            jVar.getClass();
            jVar.reset();
            this.f7186f = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int i(androidx.media3.exoplayer.j jVar, d0 d0Var, U3.w wVar, C1287h c1287h) throws C1290k {
        androidx.media3.exoplayer.j jVar2;
        int i10;
        if (jVar == null || jVar.getState() == 0 || (jVar == (jVar2 = this.f7181a) && ((i10 = this.f7184d) == 2 || i10 == 4))) {
            return 1;
        }
        if (jVar == this.f7183c && this.f7184d == 3) {
            return 1;
        }
        R3.J stream = jVar.getStream();
        R3.J[] jArr = d0Var.f7021c;
        int i11 = this.f7182b;
        Object[] objArr = stream != jArr[i11];
        boolean zB = wVar.b(i11);
        if (!zB || objArr != false) {
            if (!jVar.isCurrentStreamFinal()) {
                U3.q qVar = wVar.f22053c[i11];
                int length = qVar != null ? qVar.length() : 0;
                p509z3.r[] rVarArr = new p509z3.r[length];
                for (int i12 = 0; i12 < length; i12++) {
                    qVar.getClass();
                    rVarArr[i12] = qVar.getFormat(i12);
                }
                R3.J j10 = d0Var.f7021c[i11];
                j10.getClass();
                jVar.f(rVarArr, j10, d0Var.e(), d0Var.f7033p, d0Var.f7025g.f7045a);
                return 3;
            }
            if (!jVar.isEnded()) {
                return 0;
            }
            a(jVar, c1287h);
            if (!zB || e()) {
                h(jVar == jVar2);
                return 1;
            }
        }
        return 1;
    }

    public final void j() {
        if (!g(this.f7181a)) {
            h(true);
        }
        androidx.media3.exoplayer.j jVar = this.f7183c;
        if (jVar == null || jVar.getState() != 0) {
            return;
        }
        h(false);
    }

    public final void l() throws C1290k {
        androidx.media3.exoplayer.j jVar = this.f7181a;
        if (jVar.getState() == 1 && this.f7184d != 4) {
            jVar.start();
            return;
        }
        androidx.media3.exoplayer.j jVar2 = this.f7183c;
        if (jVar2 == null || jVar2.getState() != 1 || this.f7184d == 3) {
            return;
        }
        jVar2.start();
    }
}
