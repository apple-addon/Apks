package com.apple.android.music.library3;

import com.apple.android.music.collection.mediaapi.fragment.C10938U0;
import com.apple.android.music.collection2.fragment.C11193c;
import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import p294O0.InterfaceC4280i;
import p343Q7.C4746e;
import p424U5.C6663x;
import p477X.C7544g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p912v7.C23680E;
import p912v7.C23681F;
import p984z0.InterfaceC25604n;
import p985z1.C25672c;

/* JADX INFO: renamed from: com.apple.android.music.library3.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C12895J implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f45586a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f45587b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f45588c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f45589d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC21222a f45590e;

    public /* synthetic */ C12895J(Object obj, Object obj2, Object obj3, InterfaceC21222a interfaceC21222a, int i10, int i11) {
        this.f45586a = i11;
        this.f45587b = obj;
        this.f45588c = obj2;
        this.f45589d = obj3;
        this.f45590e = interfaceC21222a;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f45586a) {
            case 0:
                ((Integer) obj2).getClass();
                int iM16738m = C13017o.m16738m(1);
                C6663x c6663x = (C6663x) this.f45588c;
                C10938U0 c10938u0 = (C10938U0) this.f45589d;
                C7544g c7544g = (C7544g) this.f45590e;
                C13039v0.m16773b((C4746e) this.f45587b, c6663x, c10938u0, c7544g, (InterfaceC25604n) obj, iM16738m);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM16738m2 = C13017o.m16738m(27649);
                C25672c c25672c = (C25672c) this.f45588c;
                C23681F c23681f = (C23681F) this.f45589d;
                C11193c c11193c = (C11193c) this.f45590e;
                C23680E.m30047b((InterfaceC4280i) this.f45587b, c25672c, c23681f, c11193c, (InterfaceC25604n) obj, iM16738m2);
                break;
        }
        return Unit.f64582a;
    }
}
