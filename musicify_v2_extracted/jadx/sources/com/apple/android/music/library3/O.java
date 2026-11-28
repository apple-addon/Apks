package com.apple.android.music.library3;

import android.os.Build;
import kotlin.Unit;
import p242la.f2;
import p242la.k2;
import p268mh.C5509f;
import p268mh.C5514k;
import p268mh.C5516m;
import p268mh.InterfaceC5520q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class O implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f44491b;

    public /* synthetic */ O(int i10, int i11, Object obj) {
        this.f44490a = i11;
        this.f44491b = obj;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f44490a) {
            case 0:
                ((Integer) obj2).getClass();
                int iM = com.apple.android.music.library3.librarypin.o.m(1);
                C3716v0.a((O0.i) this.f44491b, (InterfaceC6988n) obj, iM);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iM2 = com.apple.android.music.library3.librarypin.o.m(1);
                f2.e((k2) this.f44491b, (InterfaceC6988n) obj, iM2);
                break;
            default:
                X0.e createAndDrawScaledContentLayer = (X0.e) obj;
                Y0.e layer = (Y0.e) obj2;
                kotlin.jvm.internal.l.g(createAndDrawScaledContentLayer, "$this$createAndDrawScaledContentLayer");
                kotlin.jvm.internal.l.g(layer, "layer");
                p268mh.F f10 = (p268mh.F) this.f44491b;
                C5514k c5514k = f10.f65481a;
                InterfaceC5520q.a aVar = c5514k.f65582i0;
                C5514k c5514k2 = f10.f65481a;
                if (aVar != null) {
                    int i10 = Build.VERSION.SDK_INT;
                    float f11 = c5514k.f65581h0;
                    if (i10 >= 33) {
                        layer.j(C5516m.c(c5514k, 0.0f, null, aVar, 767));
                        layer.h(f11);
                        Y0.g.a(createAndDrawScaledContentLayer, layer);
                    } else {
                        layer.j(C5516m.c(c5514k2, 0.0f, C5509f.a(aVar), null, 895));
                        layer.h(f11);
                        Y0.g.a(createAndDrawScaledContentLayer, layer);
                    }
                } else {
                    if (f10.f65482b == null || (c5514k.f65566Q & 382707) != 0) {
                        f10.f65482b = C5516m.c(c5514k, 0.0f, null, null, 1023);
                    }
                    layer.j(f10.f65482b);
                    layer.h(c5514k2.f65581h0);
                    Y0.g.a(createAndDrawScaledContentLayer, layer);
                }
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ O(p268mh.F f10) {
        this.f44490a = 2;
        this.f44491b = f10;
    }
}
