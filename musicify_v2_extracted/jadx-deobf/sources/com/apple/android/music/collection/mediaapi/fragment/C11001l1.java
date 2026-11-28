package com.apple.android.music.collection.mediaapi.fragment;

import android.content.res.Resources;
import com.apple.android.music.R;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p064Ck.C0662J;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p568bc.C9916a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p920w0.C23995S5;
import p921w1.C24281v;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.l1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11001l1 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlaylistEditFragment f40395a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC25623t0 f40396b;

    public C11001l1(PlaylistEditFragment playlistEditFragment, InterfaceC25623t0 interfaceC25623t0) {
        this.f40395a = playlistEditFragment;
        this.f40396b = interfaceC25623t0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            interfaceC25604n2.mo31810P(-1070591440);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            if (objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C0662J(5);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            interfaceC25604n2.mo31804J();
            InterfaceC4280i interfaceC4280iM30493b = C24281v.m30493b(aVar, false, (InterfaceC21233l) objMo31795A);
            Resources resources = this.f40395a.getResources();
            InterfaceC25623t0 interfaceC25623t0 = this.f40396b;
            String quantityString = resources.getQuantityString(R.plurals.playlist_selected_song_feedback, ((Number) interfaceC25623t0.getValue()).intValue(), interfaceC25623t0.getValue());
            C19981l.m26524f(quantityString, "getQuantityString(...)");
            C23995S5.m30325b(quantityString, interfaceC4280iM30493b, ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36202l, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC25604n2, 0, 0, 262136);
        }
        return Unit.f64582a;
    }
}
