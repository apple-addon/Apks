package com.apple.android.music.collection.mediaapi.fragment;

import com.apple.android.music.library3.C13039v0;
import com.apple.android.music.library3.librarypin.C13017o;
import java.util.HashMap;
import kotlin.Unit;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p343Q7.C4746e;
import p424U5.C6663x;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.K0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C10831K0 implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f39934a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f39935b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC21233l f39936c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f39937d;

    public /* synthetic */ C10831K0(InterfaceC4052G interfaceC4052G, PlaylistEditFragment playlistEditFragment, InterfaceC21233l interfaceC21233l) {
        this.f39935b = interfaceC4052G;
        this.f39936c = interfaceC21233l;
        this.f39937d = playlistEditFragment;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        Object obj3 = this.f39935b;
        Object obj4 = this.f39937d;
        switch (this.f39934a) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                HashMap<String, String> map = PlaylistEditFragment.f40032e;
                InterfaceC4052G interfaceC4052G = (InterfaceC4052G) obj3;
                C4101g.m6221c(interfaceC4052G, null, null, new C11043z1(iIntValue, (PlaylistEditFragment) obj4, null, this.f39936c, zBooleanValue), 3);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM16738m = C13017o.m16738m(1);
                C4746e c4746e = (C4746e) obj3;
                C13039v0.m16776e(c4746e, (C6663x) this.f39936c, (C10938U0) obj4, (InterfaceC25604n) obj, iM16738m);
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C10831K0(C4746e c4746e, C6663x c6663x, C10938U0 c10938u0, int i10) {
        this.f39935b = c4746e;
        this.f39936c = c6663x;
        this.f39937d = c10938u0;
    }
}
