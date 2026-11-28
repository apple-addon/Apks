package com.apple.android.music.collection.mediaapi.fragment;

import V0.C2558y;
import com.apple.android.music.R;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.t0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3321t0 implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlaylistEditCoverFragment f39290a;

    public C3321t0(PlaylistEditCoverFragment playlistEditCoverFragment) {
        this.f39290a = playlistEditCoverFragment;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            p446w0.R1.c(p411u1.f.b(R.drawable.ic_actionsheet_check, interfaceC6988n2, 54), this.f39290a.getString(R.string.playlist_menu_save), null, C2558y.f23304b, interfaceC6988n2, 3072, 4);
        }
        return Unit.f62964a;
    }
}
