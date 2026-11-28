package com.apple.android.music.collection.mediaapi.fragment;

import ai.InterfaceC8529f;
import com.apple.android.music.library3.librarypin.C13017o;
import java.util.HashMap;
import kotlin.Unit;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p710j8.C19340c;
import p731k8.C19811k1;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.J0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C10827J0 implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f39922a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f39923b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC8529f f39924c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f39925d;

    public /* synthetic */ C10827J0(InterfaceC4052G interfaceC4052G, PlaylistEditFragment playlistEditFragment, InterfaceC21233l interfaceC21233l) {
        this.f39923b = interfaceC4052G;
        this.f39924c = interfaceC21233l;
        this.f39925d = playlistEditFragment;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        Object obj3 = this.f39923b;
        Object obj4 = this.f39925d;
        InterfaceC8529f interfaceC8529f = this.f39924c;
        switch (this.f39922a) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                HashMap<String, String> map = PlaylistEditFragment.f40032e;
                InterfaceC4052G interfaceC4052G = (InterfaceC4052G) obj3;
                C4101g.m6221c(interfaceC4052G, null, null, new C10752A1(iIntValue, (PlaylistEditFragment) obj4, null, (InterfaceC21233l) interfaceC8529f, zBooleanValue), 3);
                break;
            default:
                ((Integer) obj2).getClass();
                C19340c c19340c = (C19340c) obj3;
                C19811k1.m26315c(c19340c, (InterfaceC21222a) interfaceC8529f, (InterfaceC21222a) obj4, (InterfaceC25604n) obj, C13017o.m16738m(1));
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C10827J0(C19340c c19340c, InterfaceC21222a interfaceC21222a, InterfaceC21222a interfaceC21222a2, int i10) {
        this.f39923b = c19340c;
        this.f39924c = interfaceC21222a;
        this.f39925d = interfaceC21222a2;
    }
}
