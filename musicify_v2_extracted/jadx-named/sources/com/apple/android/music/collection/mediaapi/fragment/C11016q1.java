package com.apple.android.music.collection.mediaapi.fragment;

import android.view.View;
import com.apple.android.music.common.C11950t0;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.model.CollectionItemView;
import java.util.HashMap;
import kotlin.Unit;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p808p1.InterfaceC21430a1;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.q1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C11016q1 implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40445a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f40446b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f40447c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f40448d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f40449e;

    public /* synthetic */ C11016q1(Object obj, Object obj2, Object obj3, Object obj4, int i10) {
        this.f40445a = i10;
        this.f40446b = obj;
        this.f40447c = obj2;
        this.f40448d = obj3;
        this.f40449e = obj4;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        Object obj = this.f40449e;
        Object obj2 = this.f40448d;
        Object obj3 = this.f40447c;
        Object obj4 = this.f40446b;
        switch (this.f40445a) {
            case 0:
                InterfaceC21430a1 interfaceC21430a1 = (InterfaceC21430a1) obj4;
                if (interfaceC21430a1 != null) {
                    interfaceC21430a1.mo28178b();
                }
                HashMap<String, String> map = PlaylistEditFragment.f40032e;
                PlaylistEditFragment playlistEditFragment = (PlaylistEditFragment) obj3;
                playlistEditFragment.m15518D1();
                InterfaceC4052G interfaceC4052G = (InterfaceC4052G) obj2;
                C4101g.m6221c(interfaceC4052G, null, null, new C10787B1((InterfaceC21233l) obj, C4101g.m6221c(interfaceC4052G, null, null, new C10790C1(playlistEditFragment, null), 3), playlistEditFragment, null), 3);
                PlaylistEditFragment.m15514C1(playlistEditFragment, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, null, "Next", null, null, 492);
                break;
            default:
                ((InterfaceC21222a) obj4).invoke();
                C11950t0 c11950t0 = (C11950t0) obj3;
                if (c11950t0 != null) {
                    c11950t0.m16077a0((CollectionItemView) obj2, (View) obj, 0, null);
                }
                break;
        }
        return Unit.f64582a;
    }
}
