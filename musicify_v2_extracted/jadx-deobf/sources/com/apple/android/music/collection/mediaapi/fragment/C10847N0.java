package com.apple.android.music.collection.mediaapi.fragment;

import ai.InterfaceC8529f;
import com.apple.android.music.library3.librarypin.C13017o;
import java.util.HashMap;
import kotlin.Unit;
import p151H0.C1852h;
import p294O0.InterfaceC4280i;
import p682i0.C19035g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p828q7.C21867k;
import p984z0.C25551T;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.N0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C10847N0 implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f39972a = 1;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f39973b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f39974c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f39975d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC8529f f39976e;

    public /* synthetic */ C10847N0(InterfaceC4280i interfaceC4280i, C25551T c25551t, C1852h c1852h, int i10) {
        this.f39974c = interfaceC4280i;
        this.f39975d = c25551t;
        this.f39976e = c1852h;
        this.f39973b = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        Object obj3 = this.f39975d;
        Object obj4 = this.f39974c;
        InterfaceC8529f interfaceC8529f = this.f39976e;
        switch (this.f39972a) {
            case 0:
                InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
                ((Integer) obj2).getClass();
                HashMap<String, String> map = PlaylistEditFragment.f40032e;
                PlaylistEditFragment playlistEditFragment = (PlaylistEditFragment) obj4;
                playlistEditFragment.m15521t1((C21867k) obj3, this.f39973b, (InterfaceC21222a) interfaceC8529f, interfaceC25604n, C13017o.m16738m(385));
                break;
            default:
                ((Integer) obj2).getClass();
                InterfaceC4280i interfaceC4280i = (InterfaceC4280i) obj4;
                C25551T c25551t = (C25551T) obj3;
                C19035g.m25254a(interfaceC4280i, c25551t, (C1852h) interfaceC8529f, (InterfaceC25604n) obj, C13017o.m16738m(this.f39973b | 1));
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C10847N0(PlaylistEditFragment playlistEditFragment, C21867k c21867k, int i10, InterfaceC21222a interfaceC21222a, int i11) {
        this.f39974c = playlistEditFragment;
        this.f39975d = c21867k;
        this.f39973b = i10;
        this.f39976e = interfaceC21222a;
    }
}
