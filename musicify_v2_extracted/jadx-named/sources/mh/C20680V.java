package mh;

import bi.C10083v;
import com.apple.android.music.common.views.C12058E;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p295O1.C4299m;
import p438V0.AbstractC7014v;
import p438V0.C7017y;
import p438V0.InterfaceC6963I;
import p478X0.InterfaceC7566c;
import p498Y0.C7880e;
import p498Y0.C7882g;
import p786o1.C21004i;
import p808p1.C21471o0;

/* JADX INFO: renamed from: mh.V */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20680V implements InterfaceC20682a {

    /* JADX INFO: renamed from: a */
    public final C20692k f67198a;

    public C20680V(C20692k node) {
        C19981l.m26525g(node, "node");
        this.f67198a = node;
    }

    @Override // mh.InterfaceC20682a
    /* JADX INFO: renamed from: a */
    public final void mo27223a(InterfaceC7566c interfaceC7566c) {
        int i10 = 1;
        Object obj = C20694m.f67248a;
        C20692k c20692k = this.f67198a;
        C19981l.m26525g(c20692k, "<this>");
        C20707z c20707z = c20692k.f67236g0;
        if (!c20707z.m27266a()) {
            c20707z = null;
        }
        if (c20707z == null) {
            c20707z = c20692k.f67225V.f67273e;
            if (!c20707z.m27266a()) {
                c20707z = null;
            }
            if (c20707z == null) {
                c20707z = c20692k.f67224U.f67273e;
            }
        }
        if (!c20707z.m27266a()) {
            c20707z = null;
        }
        if (c20707z == null) {
            c20707z = (C20707z) C10083v.m14448d0(C20694m.m27262h(c20692k));
            if (c20707z != null) {
                float fM27260f = C20694m.m27260f(c20692k);
                if (Float.isNaN(fM27260f)) {
                    fM27260f = 0;
                }
                AbstractC7014v abstractC7014v = c20707z.f67279c;
                if (abstractC7014v == null) {
                    if (Float.isNaN(fM27260f)) {
                        fM27260f = C20690i.f67217a;
                    }
                    long j10 = c20707z.f67277a;
                    float fM9471d = C7017y.m9471d(j10) * ((fM27260f / 72) + 1);
                    if (fM9471d > 1.0f) {
                        fM9471d = 1.0f;
                    }
                    c20707z = new C20707z(C7017y.m9469b(j10, fM9471d), c20707z.f67278b, abstractC7014v);
                }
            } else {
                c20707z = null;
            }
            if (c20707z == null) {
                return;
            }
        }
        float f10 = c20692k.f67237h0;
        if (f10 >= 1.0f) {
            InterfaceC20698q.a aVar = c20692k.f67238i0;
            C20685d.m27235c(interfaceC7566c, c20707z, c20692k, 0L, interfaceC7566c.mo10050c(), aVar != null ? C20687f.m27236a(aVar) : null);
            return;
        }
        InterfaceC6963I interfaceC6963I = (InterfaceC6963I) C21004i.m27763a(c20692k, C21471o0.f69650g);
        C7880e layer = interfaceC6963I.mo8266c();
        try {
            C19981l.m26525g(layer, "layer");
            layer.m10327h(f10);
            interfaceC7566c.mo10051h1(C4299m.m6494b(interfaceC7566c.mo10050c()), layer, new C12058E(c20707z, i10, this));
            C7882g.m10332a(interfaceC7566c, layer);
            Unit unit = Unit.f64582a;
        } finally {
            interfaceC6963I.mo8264a(layer);
        }
    }

    @Override // mh.InterfaceC20682a
    /* JADX INFO: renamed from: b */
    public final void mo27224b() {
    }
}
