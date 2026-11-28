package com.apple.android.music.browse;

import ai.InterfaceC8529f;
import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import p151H0.C1852h;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p822q0.C21773W0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.browse.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C10647k implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f39544a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f39545b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC8529f f39546c;

    public /* synthetic */ C10647k(Object obj, InterfaceC8529f interfaceC8529f, int i10, int i11) {
        this.f39544a = i11;
        this.f39545b = obj;
        this.f39546c = interfaceC8529f;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f39544a;
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
        ((Integer) obj2).getClass();
        switch (i10) {
            case 0:
                ((C10649m) this.f39545b).m15254a((InterfaceC21233l) this.f39546c, interfaceC25604n, C13017o.m16738m(49));
                break;
            default:
                C21773W0.m28474a((C1852h) this.f39545b, (C1852h) this.f39546c, interfaceC25604n, C13017o.m16738m(1));
                break;
        }
        return Unit.f64582a;
    }
}
