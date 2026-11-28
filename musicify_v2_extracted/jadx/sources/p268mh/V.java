package p268mh;

import O1.m;
import V0.AbstractC2555v;
import V0.C2558y;
import V0.I;
import X0.c;
import Y0.e;
import Y0.g;
import com.apple.android.music.common.views.E;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p042bi.v;
import p291o1.C5567i;
import p312p1.C5675o0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class V implements InterfaceC5504a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C5514k f65542a;

    public V(C5514k node) {
        l.g(node, "node");
        this.f65542a = node;
    }

    @Override // p268mh.InterfaceC5504a
    public final void a(c cVar) {
        int i10 = 1;
        Object obj = C5516m.f65592a;
        C5514k c5514k = this.f65542a;
        l.g(c5514k, "<this>");
        z zVar = c5514k.f65580g0;
        if (!zVar.a()) {
            zVar = null;
        }
        if (zVar == null) {
            zVar = c5514k.f65569V.f65617e;
            if (!zVar.a()) {
                zVar = null;
            }
            if (zVar == null) {
                zVar = c5514k.f65568U.f65617e;
            }
        }
        if (!zVar.a()) {
            zVar = null;
        }
        if (zVar == null) {
            zVar = (z) v.d0(C5516m.h(c5514k));
            if (zVar != null) {
                float f10 = C5516m.f(c5514k);
                if (Float.isNaN(f10)) {
                    f10 = 0;
                }
                AbstractC2555v abstractC2555v = zVar.f65623c;
                if (abstractC2555v == null) {
                    if (Float.isNaN(f10)) {
                        f10 = C5512i.f65561a;
                    }
                    long j10 = zVar.f65621a;
                    float fD = C2558y.d(j10) * ((f10 / 72) + 1);
                    if (fD > 1.0f) {
                        fD = 1.0f;
                    }
                    zVar = new z(C2558y.b(j10, fD), zVar.f65622b, abstractC2555v);
                }
            } else {
                zVar = null;
            }
            if (zVar == null) {
                return;
            }
        }
        float f11 = c5514k.f65581h0;
        if (f11 >= 1.0f) {
            InterfaceC5520q.a aVar = c5514k.f65582i0;
            C5507d.c(cVar, zVar, c5514k, 0L, cVar.c(), aVar != null ? C5509f.a(aVar) : null);
            return;
        }
        I i11 = (I) C5567i.a(c5514k, C5675o0.f67965g);
        e layer = i11.c();
        try {
            l.g(layer, "layer");
            layer.h(f11);
            cVar.h1(m.b(cVar.c()), layer, new E(zVar, i10, this));
            g.a(cVar, layer);
            Unit unit = Unit.f62964a;
        } finally {
            i11.a(layer);
        }
    }

    @Override // p268mh.InterfaceC5504a
    public final void b() {
    }
}
