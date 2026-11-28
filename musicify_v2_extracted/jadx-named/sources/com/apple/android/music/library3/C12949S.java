package com.apple.android.music.library3;

import ai.InterfaceC8529f;
import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import p343Q7.C4746e;
import p424U5.C6663x;
import p477X.C7544g;
import p710j8.C19340c;
import p731k8.C19811k1;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.library3.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C12949S implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f45741a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f45742b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f45743c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC8529f f45744d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC21222a f45745e;

    public /* synthetic */ C12949S(Object obj, InterfaceC8529f interfaceC8529f, InterfaceC21222a interfaceC21222a, int i10, int i11) {
        this.f45741a = i11;
        this.f45743c = obj;
        this.f45744d = interfaceC8529f;
        this.f45745e = interfaceC21222a;
        this.f45742b = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
        Integer num = (Integer) obj2;
        switch (this.f45741a) {
            case 0:
                num.getClass();
                int iM16738m = C13017o.m16738m(this.f45742b | 1);
                C13039v0.m16775d((C4746e) this.f45743c, (C6663x) this.f45744d, (C7544g) this.f45745e, interfaceC25604n, iM16738m);
                break;
            default:
                num.intValue();
                C19811k1.m26314b((C19340c) this.f45743c, (InterfaceC21222a) this.f45744d, this.f45745e, interfaceC25604n, C13017o.m16738m(this.f45742b | 1));
                break;
        }
        return Unit.f64582a;
    }
}
