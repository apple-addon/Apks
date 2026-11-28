package p331q0;

import I.C1231c;
import I.C1255o;
import I.i1;
import O1.f;
import Q.d;
import Q.g;
import Q.j;
import Q.m;
import kotlin.Unit;
import p020ai.r;
import p129fi.a;
import p150gi.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f69045a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f69046b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f69047c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f69048d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C1231c<f, C1255o> f69049e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public j f69050f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public j f69051g;

    public X(float f10, float f11, float f12, float f13) {
        this.f69045a = f10;
        this.f69046b = f11;
        this.f69047c = f12;
        this.f69048d = f13;
        this.f69049e = new C1231c<>(new f(f10), i1.f6770c, null, 12);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object, kotlin.Unit] */
    public final Object a(j jVar, c cVar) {
        V v9;
        float f10;
        C1231c<f, C1255o> c1231c = this.f69049e;
        if (cVar instanceof V) {
            v9 = (V) cVar;
            int i10 = v9.f69033d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                v9.f69033d = i10 - Integer.MIN_VALUE;
            } else {
                v9 = new V(this, cVar);
            }
        } else {
            v9 = new V(this, cVar);
        }
        Object obj = v9.f69031b;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = v9.f69033d;
        try {
            if (i11 == 0) {
                r.b(obj);
                if (jVar instanceof m.b) {
                    f10 = this.f69046b;
                } else if (jVar instanceof g) {
                    f10 = this.f69047c;
                } else {
                    f10 = jVar instanceof d ? this.f69048d : this.f69045a;
                }
                this.f69051g = jVar;
                if (!f.e(((f) c1231c.f6719e.getValue()).f14397a, f10)) {
                    j jVar2 = this.f69050f;
                    v9.f69030a = jVar;
                    v9.f69033d = 1;
                    if (O.a(c1231c, f10, jVar2, jVar, v9) == aVar) {
                        return aVar;
                    }
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jVar = v9.f69030a;
                r.b(obj);
            }
            this.f69050f = jVar;
            this = Unit.f62964a;
            return this;
        } catch (Throwable th2) {
            this.f69050f = jVar;
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object b(c cVar) {
        W w;
        float f10;
        if (cVar instanceof W) {
            w = (W) cVar;
            int i10 = w.f69037c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                w.f69037c = i10 - Integer.MIN_VALUE;
            } else {
                w = new W(this, cVar);
            }
        } else {
            w = new W(this, cVar);
        }
        Object obj = w.f69035a;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = w.f69037c;
        try {
            if (i11 == 0) {
                r.b(obj);
                j jVar = this.f69051g;
                if (jVar instanceof m.b) {
                    f10 = this.f69046b;
                } else if (jVar instanceof g) {
                    f10 = this.f69047c;
                } else {
                    f10 = jVar instanceof d ? this.f69048d : this.f69045a;
                }
                C1231c<f, C1255o> c1231c = this.f69049e;
                if (!f.e(((f) c1231c.f6719e.getValue()).f14397a, f10)) {
                    f fVar = new f(f10);
                    w.f69037c = 1;
                    if (c1231c.e(fVar, w) == aVar) {
                        return aVar;
                    }
                }
                return Unit.f62964a;
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            this.f69050f = this.f69051g;
            return Unit.f62964a;
        } catch (Throwable th2) {
            this.f69050f = this.f69051g;
            throw th2;
        }
    }
}
