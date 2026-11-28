package com.apple.android.music.library3;

import android.os.Build;
import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import la.C20238f2;
import la.C20258k2;
import mh.C20665F;
import mh.C20687f;
import mh.C20692k;
import mh.C20694m;
import mh.InterfaceC20698q;
import p294O0.InterfaceC4280i;
import p478X0.InterfaceC7568e;
import p498Y0.C7880e;
import p498Y0.C7882g;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.library3.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C12942O implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f45720a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f45721b;

    public /* synthetic */ C12942O(int i10, int i11, Object obj) {
        this.f45720a = i11;
        this.f45721b = obj;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f45720a) {
            case 0:
                ((Integer) obj2).getClass();
                int iM16738m = C13017o.m16738m(1);
                C13039v0.m16772a((InterfaceC4280i) this.f45721b, (InterfaceC25604n) obj, iM16738m);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iM16738m2 = C13017o.m16738m(1);
                C20238f2.m26749e((C20258k2) this.f45721b, (InterfaceC25604n) obj, iM16738m2);
                break;
            default:
                InterfaceC7568e createAndDrawScaledContentLayer = (InterfaceC7568e) obj;
                C7880e layer = (C7880e) obj2;
                C19981l.m26525g(createAndDrawScaledContentLayer, "$this$createAndDrawScaledContentLayer");
                C19981l.m26525g(layer, "layer");
                C20665F c20665f = (C20665F) this.f45721b;
                C20692k c20692k = c20665f.f67137a;
                InterfaceC20698q.a aVar = c20692k.f67238i0;
                C20692k c20692k2 = c20665f.f67137a;
                if (aVar != null) {
                    int i10 = Build.VERSION.SDK_INT;
                    float f10 = c20692k.f67237h0;
                    if (i10 >= 33) {
                        layer.m10329j(C20694m.m27257c(c20692k, 0.0f, null, aVar, 767));
                        layer.m10327h(f10);
                        C7882g.m10332a(createAndDrawScaledContentLayer, layer);
                    } else {
                        layer.m10329j(C20694m.m27257c(c20692k2, 0.0f, C20687f.m27236a(aVar), null, 895));
                        layer.m10327h(f10);
                        C7882g.m10332a(createAndDrawScaledContentLayer, layer);
                    }
                } else {
                    if (c20665f.f67138b == null || (c20692k.f67222Q & 382707) != 0) {
                        c20665f.f67138b = C20694m.m27257c(c20692k, 0.0f, null, null, 1023);
                    }
                    layer.m10329j(c20665f.f67138b);
                    layer.m10327h(c20692k2.f67237h0);
                    C7882g.m10332a(createAndDrawScaledContentLayer, layer);
                }
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C12942O(C20665F c20665f) {
        this.f45720a = 2;
        this.f45721b = c20665f;
    }
}
