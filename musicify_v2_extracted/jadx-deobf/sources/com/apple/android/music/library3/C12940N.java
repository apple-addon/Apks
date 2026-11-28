package com.apple.android.music.library3;

import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import p343Q7.C4746e;
import p480X2.InterfaceC7616s;
import p651g3.C18639D;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.library3.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C12940N implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f45718a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f45719b;

    public /* synthetic */ C12940N(int i10, int i11, Object obj) {
        this.f45718a = i11;
        this.f45719b = obj;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f45718a;
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
        ((Integer) obj2).getClass();
        switch (i10) {
            case 0:
                C13039v0.m16781j((C4746e) this.f45719b, interfaceC25604n, C13017o.m16738m(1));
                break;
            default:
                C18639D.m24776a((InterfaceC7616s) this.f45719b, interfaceC25604n, C13017o.m16738m(1));
                break;
        }
        return Unit.f64582a;
    }
}
