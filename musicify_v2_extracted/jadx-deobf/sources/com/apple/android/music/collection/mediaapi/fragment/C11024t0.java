package com.apple.android.music.collection.mediaapi.fragment;

import com.apple.android.music.R;
import kotlin.Unit;
import p438V0.C7017y;
import p803oi.InterfaceC21237p;
import p888u1.C23401f;
import p920w0.C23984R1;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.t0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11024t0 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlaylistEditCoverFragment f40468a;

    public C11024t0(PlaylistEditCoverFragment playlistEditCoverFragment) {
        this.f40468a = playlistEditCoverFragment;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C23984R1.m30322c(C23401f.m29694b(R.drawable.ic_actionsheet_check, interfaceC25604n2, 54), this.f40468a.getString(R.string.playlist_menu_save), null, C7017y.f23605b, interfaceC25604n2, 3072, 4);
        }
        return Unit.f64582a;
    }
}
