package p233l0;

import Bj.a;
import I.C1263s0;
import K.C1525b0;
import W.K;
import android.view.KeyEvent;
import com.apple.android.music.playback.BR;
import p133g1.c;
import p251m0.q;
import p312p1.InterfaceC5645a1;

/* JADX INFO: renamed from: l0.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5274d extends h1 {
    @Override // p233l0.h1
    public final boolean a(KeyEvent keyEvent, m1 m1Var, l1 l1Var, q qVar, C1525b0 c1525b0, InterfaceC5645a1 interfaceC5645a1, boolean z10, boolean z11, C1263s0 c1263s0) {
        if (c.j(keyEvent) == 2 && keyEvent.isFromSource(BR.isSwipingActionSupported) && (!a.i(keyEvent) || !K.f(keyEvent))) {
            qVar.l.setValue(Boolean.FALSE);
        }
        return super.a(keyEvent, m1Var, l1Var, qVar, c1525b0, interfaceC5645a1, z10, z11, c1263s0);
    }
}
