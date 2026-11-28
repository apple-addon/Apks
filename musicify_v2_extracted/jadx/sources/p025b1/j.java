package p025b1;

import C4.f;
import H.C1151a;
import O1.m;
import V0.C2536b;
import V0.C2541g;
import V0.C2558y;
import V0.C2559z;
import V0.InterfaceC2557x;
import V0.r;
import X0.e;
import android.graphics.Bitmap;
import com.apple.android.music.library3.librarypin.o;
import kotlin.Unit;
import kotlin.jvm.internal.n;
import p242la.C5335f0;
import p308oi.l;
import p506z0.C0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p025b1.c f34935b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f34936c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f34937d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p025b1.a f34938e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public n f34939f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0 f34940g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public r f34941h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0 f34942i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f34943j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f34944k;
    public float l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final b f34945m;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends n implements l<i, Unit> {
        public a() {
            super(1);
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [kotlin.jvm.internal.n, oi.a] */
        @Override // p308oi.l
        public final Unit invoke(i iVar) {
            j jVar = j.this;
            jVar.f34937d = true;
            jVar.f34939f.invoke();
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends n implements l<e, Unit> {
        public b() {
            super(1);
        }

        @Override // p308oi.l
        public final Unit invoke(e eVar) {
            e eVar2 = eVar;
            j jVar = j.this;
            p025b1.c cVar = jVar.f34935b;
            float f10 = jVar.f34944k;
            float f11 = jVar.l;
            X0.a.b bVarE1 = eVar2.E1();
            long jD = bVarE1.d();
            bVarE1.a().save();
            try {
                bVarE1.f25374a.b(f10, f11, 0L);
                cVar.a(eVar2);
                return Unit.f62964a;
            } finally {
                C1151a.i(bVarE1, jD);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends n implements p308oi.a<Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f34948a = new c(0);

        @Override // p308oi.a
        public final /* bridge */ /* synthetic */ Unit invoke() {
            return Unit.f62964a;
        }
    }

    public j(p025b1.c cVar) {
        this.f34935b = cVar;
        cVar.f34809i = new a();
        this.f34936c = "";
        this.f34937d = true;
        this.f34938e = new p025b1.a();
        this.f34939f = c.f34948a;
        this.f34940g = f.h(null);
        this.f34942i = f.h(new U0.f(0L));
        this.f34943j = 9205357640488583168L;
        this.f34944k = 1.0f;
        this.l = 1.0f;
        this.f34945m = new b();
    }

    @Override // p025b1.i
    public final void a(e eVar) {
        e(eVar, 1.0f, null);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0044  */
    /* JADX WARN: Code duplicated, block: B:34:0x0065 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0067  */
    /* JADX WARN: Code duplicated, block: B:38:0x0076  */
    /* JADX WARN: Code duplicated, block: B:40:0x0080  */
    /* JADX WARN: Code duplicated, block: B:51:0x0115  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void e(e eVar, float f10, C2559z c2559z) {
        int i10;
        r rVar;
        C2541g c2541gB;
        char c10;
        C2536b c2536bB;
        long jB;
        C2559z c2559z2;
        int i11;
        int i12;
        p025b1.c cVar = this.f34935b;
        boolean z10 = cVar.f34804d;
        C0 c11 = this.f34940g;
        if (!z10 || cVar.f34805e == 16) {
            i10 = 0;
        } else {
            C2559z c2559z3 = (C2559z) c11.getValue();
            int i13 = l.f34960a;
            if (!(c2559z3 instanceof r) ? c2559z3 == null : (i12 = ((r) c2559z3).f23295c) == 5 || i12 == 3) {
                i10 = 0;
            } else if (!(c2559z instanceof r) ? c2559z == null : (i11 = ((r) c2559z).f23295c) == 5 || i11 == 3) {
                i10 = 0;
            } else {
                i10 = 1;
            }
        }
        boolean z11 = this.f34937d;
        p025b1.a aVar = this.f34938e;
        if (z11 || !U0.f.a(this.f34943j, eVar.c())) {
            if (i10 == 1) {
                jB = cVar.f34805e;
                int i14 = l.f34960a;
                if (C2558y.d(jB) != 1.0f) {
                    jB = C2558y.b(jB, 1.0f);
                }
                rVar = new r(jB, 5);
            } else {
                rVar = null;
            }
            this.f34941h = rVar;
            float fIntBitsToFloat = Float.intBitsToFloat((int) (eVar.c() >> 32));
            C0 c12 = this.f34942i;
            this.f34944k = fIntBitsToFloat / Float.intBitsToFloat((int) (((U0.f) c12.getValue()).f21757a >> 32));
            this.l = Float.intBitsToFloat((int) (eVar.c() & 4294967295L)) / Float.intBitsToFloat((int) (((U0.f) c12.getValue()).f21757a & 4294967295L));
            long jCeil = (((long) ((int) Math.ceil(Float.intBitsToFloat((int) (eVar.c() >> 32))))) << 32) | (((long) ((int) Math.ceil(Float.intBitsToFloat((int) (eVar.c() & 4294967295L))))) & 4294967295L);
            O1.n layoutDirection = eVar.getLayoutDirection();
            aVar.f34796c = eVar;
            c2541gB = aVar.f34794a;
            C2536b c2536b = aVar.f34795b;
            if (c2541gB != null || c2536b == null) {
                c10 = ' ';
            } else {
                int i15 = (int) (jCeil >> 32);
                Bitmap bitmap = c2541gB.f23254a;
                c10 = ' ';
                if (i15 <= bitmap.getWidth() && ((int) (jCeil & 4294967295L)) <= bitmap.getHeight() && aVar.f34798e == i10) {
                    c2536bB = c2536b;
                }
                aVar.f34797d = jCeil;
                long jC = m.c(jCeil);
                X0.a aVar2 = aVar.f34799f;
                X0.a.C0267a c0267a = aVar2.f25366a;
                O1.c cVar2 = c0267a.f25370a;
                O1.n nVar = c0267a.f25371b;
                InterfaceC2557x interfaceC2557x = c0267a.f25372c;
                long j10 = c0267a.f25373d;
                c0267a.f25370a = eVar;
                c0267a.f25371b = layoutDirection;
                c0267a.f25372c = c2536bB;
                c0267a.f25373d = jC;
                c2536bB.save();
                e.u1(aVar2, C2558y.f23304b, 0L, 0L, 0.0f, 0, 62);
                this.f34945m.invoke(aVar2);
                c2536bB.g();
                X0.a.C0267a c0267a2 = aVar2.f25366a;
                c0267a2.f25370a = cVar2;
                c0267a2.f25371b = nVar;
                c0267a2.f25372c = interfaceC2557x;
                c0267a2.f25373d = j10;
                c2541gB.b();
                this.f34937d = false;
                this.f34943j = eVar.c();
            }
            c2541gB = o.b((int) (jCeil >> c10), (int) (jCeil & 4294967295L), i10);
            c2536bB = C5335f0.b(c2541gB);
            aVar.f34794a = c2541gB;
            aVar.f34795b = c2536bB;
            aVar.f34798e = i10;
            aVar.f34797d = jCeil;
            long jC2 = m.c(jCeil);
            X0.a aVar3 = aVar.f34799f;
            X0.a.C0267a c0267a3 = aVar3.f25366a;
            O1.c cVar3 = c0267a3.f25370a;
            O1.n nVar2 = c0267a3.f25371b;
            InterfaceC2557x interfaceC2557x2 = c0267a3.f25372c;
            long j11 = c0267a3.f25373d;
            c0267a3.f25370a = eVar;
            c0267a3.f25371b = layoutDirection;
            c0267a3.f25372c = c2536bB;
            c0267a3.f25373d = jC2;
            c2536bB.save();
            e.u1(aVar3, C2558y.f23304b, 0L, 0L, 0.0f, 0, 62);
            this.f34945m.invoke(aVar3);
            c2536bB.g();
            X0.a.C0267a c0267a4 = aVar3.f25366a;
            c0267a4.f25370a = cVar3;
            c0267a4.f25371b = nVar2;
            c0267a4.f25372c = interfaceC2557x2;
            c0267a4.f25373d = j11;
            c2541gB.b();
            this.f34937d = false;
            this.f34943j = eVar.c();
        } else {
            C2541g c2541g = aVar.f34794a;
            if (i10 != (c2541g != null ? c2541g.a() : 0)) {
                if (i10 == 1) {
                    jB = cVar.f34805e;
                    int i16 = l.f34960a;
                    if (C2558y.d(jB) != 1.0f) {
                        jB = C2558y.b(jB, 1.0f);
                    }
                    rVar = new r(jB, 5);
                } else {
                    rVar = null;
                }
                this.f34941h = rVar;
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (eVar.c() >> 32));
                C0 c13 = this.f34942i;
                this.f34944k = fIntBitsToFloat2 / Float.intBitsToFloat((int) (((U0.f) c13.getValue()).f21757a >> 32));
                this.l = Float.intBitsToFloat((int) (eVar.c() & 4294967295L)) / Float.intBitsToFloat((int) (((U0.f) c13.getValue()).f21757a & 4294967295L));
                long jCeil2 = (((long) ((int) Math.ceil(Float.intBitsToFloat((int) (eVar.c() >> 32))))) << 32) | (((long) ((int) Math.ceil(Float.intBitsToFloat((int) (eVar.c() & 4294967295L))))) & 4294967295L);
                O1.n layoutDirection2 = eVar.getLayoutDirection();
                aVar.f34796c = eVar;
                c2541gB = aVar.f34794a;
                C2536b c2536b2 = aVar.f34795b;
                if (c2541gB != null) {
                    c10 = ' ';
                    c2541gB = o.b((int) (jCeil2 >> c10), (int) (jCeil2 & 4294967295L), i10);
                    c2536bB = C5335f0.b(c2541gB);
                    aVar.f34794a = c2541gB;
                    aVar.f34795b = c2536bB;
                    aVar.f34798e = i10;
                } else {
                    c10 = ' ';
                    c2541gB = o.b((int) (jCeil2 >> c10), (int) (jCeil2 & 4294967295L), i10);
                    c2536bB = C5335f0.b(c2541gB);
                    aVar.f34794a = c2541gB;
                    aVar.f34795b = c2536bB;
                    aVar.f34798e = i10;
                }
                aVar.f34797d = jCeil2;
                long jC3 = m.c(jCeil2);
                X0.a aVar4 = aVar.f34799f;
                X0.a.C0267a c0267a5 = aVar4.f25366a;
                O1.c cVar4 = c0267a5.f25370a;
                O1.n nVar3 = c0267a5.f25371b;
                InterfaceC2557x interfaceC2557x3 = c0267a5.f25372c;
                long j12 = c0267a5.f25373d;
                c0267a5.f25370a = eVar;
                c0267a5.f25371b = layoutDirection2;
                c0267a5.f25372c = c2536bB;
                c0267a5.f25373d = jC3;
                c2536bB.save();
                e.u1(aVar4, C2558y.f23304b, 0L, 0L, 0.0f, 0, 62);
                this.f34945m.invoke(aVar4);
                c2536bB.g();
                X0.a.C0267a c0267a6 = aVar4.f25366a;
                c0267a6.f25370a = cVar4;
                c0267a6.f25371b = nVar3;
                c0267a6.f25372c = interfaceC2557x3;
                c0267a6.f25373d = j12;
                c2541gB.b();
                this.f34937d = false;
                this.f34943j = eVar.c();
            }
        }
        if (c2559z != null) {
            c2559z2 = c2559z;
        } else {
            c2559z2 = ((C2559z) c11.getValue()) != null ? (C2559z) c11.getValue() : this.f34941h;
        }
        C2541g c2541g2 = aVar.f34794a;
        if (c2541g2 == null) {
            p234l1.a.b("drawCachedImage must be invoked first before attempting to draw the result into another destination");
        }
        e.b1(eVar, c2541g2, 0L, aVar.f34797d, 0L, 0L, f10, null, c2559z2, 0, 0, 858);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Params: \tname: ");
        sb2.append(this.f34936c);
        sb2.append("\n\tviewportWidth: ");
        C0 c10 = this.f34942i;
        sb2.append(Float.intBitsToFloat((int) (((U0.f) c10.getValue()).f21757a >> 32)));
        sb2.append("\n\tviewportHeight: ");
        sb2.append(Float.intBitsToFloat((int) (((U0.f) c10.getValue()).f21757a & 4294967295L)));
        sb2.append("\n");
        String string = sb2.toString();
        kotlin.jvm.internal.l.f(string, "toString(...)");
        return string;
    }
}
