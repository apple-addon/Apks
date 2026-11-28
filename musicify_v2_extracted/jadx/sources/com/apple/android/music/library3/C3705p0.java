package com.apple.android.music.library3;

import Ei.InterfaceC1069b;
import java.util.ArrayList;
import kotlin.Unit;
import p503yi.AbstractC6943p;
import p503yi.C6941n;
import p503yi.C6942o;

/* JADX INFO: renamed from: com.apple.android.music.library3.p0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3705p0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f44752b;

    public /* synthetic */ C3705p0(Object obj, int i10) {
        this.f44751a = i10;
        this.f44752b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        int i10;
        switch (this.f44751a) {
            case 0:
                ((com.apple.android.music.collection.mediaapi.fragment.U0) this.f44752b).invoke();
                return Unit.f62964a;
            case 1:
                return p042bi.v.R0((Iterable) ((p308oi.a) this.f44752b).invoke());
            default:
                AbstractC6943p abstractC6943p = (AbstractC6943p) this.f44752b;
                InterfaceC1069b interfaceC1069bR = abstractC6943p.r();
                ArrayList arrayList = new ArrayList();
                int i11 = 0;
                if (abstractC6943p.u()) {
                    i10 = 0;
                } else {
                    Ei.X xG = p503yi.p0.g(interfaceC1069bR);
                    if (xG != null) {
                        arrayList.add(new p503yi.V(abstractC6943p, 0, vi.k.a.INSTANCE, new C6941n(xG)));
                        i10 = 1;
                    } else {
                        i10 = 0;
                    }
                    Ei.X xO = interfaceC1069bR.O();
                    if (xO != null) {
                        arrayList.add(new p503yi.V(abstractC6943p, i10, vi.k.a.EXTENSION_RECEIVER, new Bi.n(xO, 2)));
                        i10++;
                    }
                }
                int size = interfaceC1069bR.g().size();
                while (i11 < size) {
                    arrayList.add(new p503yi.V(abstractC6943p, i10, vi.k.a.VALUE, new C6942o(interfaceC1069bR, i11)));
                    i11++;
                    i10++;
                }
                if (abstractC6943p.t() && (interfaceC1069bR instanceof Pi.a) && arrayList.size() > 1) {
                    p042bi.s.P(arrayList, new AbstractC6943p.a());
                }
                arrayList.trimToSize();
                return arrayList;
        }
    }
}
