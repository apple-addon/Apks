package p025b1;

import H.C1151a;
import U0.f;
import V0.C2559z;
import X0.e;
import Z0.c;
import kotlin.Unit;
import p506z0.C0;
import p506z0.C7004v0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n extends c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0 f34961f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0 f34962g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final j f34963h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C0 f34964j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f34965k;
    public C2559z l;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<Unit> {
        public a() {
            super(0);
        }

        @Override // p308oi.a
        public final Unit invoke() {
            Unit unit = Unit.f62964a;
            n.this.f34964j.setValue(unit);
            return unit;
        }
    }

    public n() {
        this(new c());
    }

    @Override // Z0.c
    public final boolean a(float f10) {
        this.f34965k = f10;
        return true;
    }

    @Override // Z0.c
    public final boolean b(C2559z c2559z) {
        this.l = c2559z;
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Z0.c
    public final long h() {
        return ((f) this.f34961f.getValue()).f21757a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Z0.c
    public final void i(e eVar) {
        C2559z c2559z = this.l;
        j jVar = this.f34963h;
        if (c2559z == null) {
            c2559z = (C2559z) jVar.f34940g.getValue();
        }
        if (((Boolean) this.f34962g.getValue()).booleanValue() && eVar.getLayoutDirection() == O1.n.Rtl) {
            long jT = eVar.t();
            X0.a.b bVarE1 = eVar.E1();
            long jD = bVarE1.d();
            bVarE1.a().save();
            try {
                bVarE1.f25374a.b(-1.0f, 1.0f, jT);
                jVar.e(eVar, this.f34965k, c2559z);
                C1151a.i(bVarE1, jD);
            } catch (Throwable th2) {
                C1151a.i(bVarE1, jD);
                throw th2;
            }
        } else {
            jVar.e(eVar, this.f34965k, c2559z);
        }
        this.f34964j.getValue();
        Unit unit = Unit.f62964a;
    }

    public n(c cVar) {
        this.f34961f = C4.f.h(new f(0L));
        this.f34962g = C4.f.h(Boolean.FALSE);
        j jVar = new j(cVar);
        jVar.f34939f = new a();
        this.f34963h = jVar;
        this.f34964j = new C0(Unit.f62964a, C7004v0.f86196a);
        this.f34965k = 1.0f;
    }
}
