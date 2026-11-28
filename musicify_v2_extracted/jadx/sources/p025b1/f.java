package p025b1;

import V0.AbstractC2555v;
import V0.C2545k;
import V0.C2546l;
import V0.C2547m;
import V0.X;
import V0.Y;
import X0.e;
import X0.j;
import android.graphics.PathMeasure;
import kotlin.jvm.internal.n;
import p020ai.l;
import p020ai.m;
import p042bi.x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AbstractC2555v f34853b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f34854c = 1.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f34855d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f34856e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f34857f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public AbstractC2555v f34858g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f34859h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f34860i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f34861j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f34862k;
    public float l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f34863m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f34864n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f34865o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f34866p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public j f34867q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final C2545k f34868r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public C2545k f34869s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public C2545k f34870t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Object f34871u;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends n implements p308oi.a<Y> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f34872a = new a(0);

        @Override // p308oi.a
        public final Y invoke() {
            return new C2546l(new PathMeasure());
        }
    }

    public f() {
        int i10 = l.f34960a;
        this.f34855d = x.f36258a;
        this.f34856e = 1.0f;
        this.f34859h = 0;
        this.f34860i = 0;
        this.f34861j = 4.0f;
        this.l = 1.0f;
        this.f34864n = true;
        this.f34865o = true;
        C2545k c2545kA = C2547m.a();
        this.f34868r = c2545kA;
        this.f34869s = c2545kA;
        this.f34871u = l.a(m.NONE, a.f34872a);
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, java.util.List] */
    @Override // p025b1.i
    public final void a(e eVar) {
        j jVar;
        if (this.f34864n) {
            h.b(this.f34855d, this.f34868r);
            e();
        } else if (this.f34866p) {
            e();
        }
        this.f34864n = false;
        this.f34866p = false;
        AbstractC2555v abstractC2555v = this.f34853b;
        if (abstractC2555v != null) {
            e.A(eVar, this.f34869s, abstractC2555v, this.f34854c, null, null, 0, 56);
        }
        AbstractC2555v abstractC2555v2 = this.f34858g;
        if (abstractC2555v2 != null) {
            j jVar2 = this.f34867q;
            if (this.f34865o || jVar2 == null) {
                j jVar3 = new j(this.f34859h, this.f34860i, this.f34857f, this.f34861j, 16);
                this.f34867q = jVar3;
                this.f34865o = false;
                jVar = jVar3;
            } else {
                jVar = jVar2;
            }
            e.A(eVar, this.f34869s, abstractC2555v2, this.f34856e, jVar, null, 0, 48);
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [ai.k, java.lang.Object] */
    public final void e() {
        float f10 = this.f34862k;
        C2545k c2545k = this.f34868r;
        if (f10 == 0.0f && this.l == 1.0f) {
            this.f34869s = c2545k;
            return;
        }
        if (kotlin.jvm.internal.l.c(this.f34869s, c2545k)) {
            this.f34869s = C2547m.a();
        } else {
            int I10 = this.f34869s.I();
            this.f34869s.t();
            this.f34869s.y(I10);
        }
        ?? r10 = this.f34871u;
        ((Y) r10.getValue()).b(c2545k);
        float length = ((Y) r10.getValue()).getLength();
        float f11 = this.f34862k;
        float f12 = this.f34863m;
        float f13 = ((f11 + f12) % 1.0f) * length;
        float f14 = ((this.l + f12) % 1.0f) * length;
        if (f13 <= f14) {
            ((Y) r10.getValue()).a(f13, f14, this.f34869s);
            return;
        }
        C2545k c2545kA = this.f34870t;
        if (c2545kA == null) {
            c2545kA = C2547m.a();
            this.f34870t = c2545kA;
        }
        c2545kA.reset();
        ((Y) r10.getValue()).a(f13, length, c2545kA);
        X.B(this.f34869s, c2545kA);
        c2545kA.reset();
        ((Y) r10.getValue()).a(0.0f, f14, c2545kA);
        X.B(this.f34869s, c2545kA);
    }

    public final String toString() {
        return this.f34868r.toString();
    }
}
