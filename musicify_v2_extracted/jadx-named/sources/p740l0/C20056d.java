package p740l0;

import android.view.KeyEvent;
import com.apple.android.music.playback.C13449BR;
import p041Bj.C0433a;
import p170I.C2147s0;
import p212K.C2996b0;
import p457W.C7296K;
import p649g1.C18623c;
import p756m0.C20448q;
import p808p1.InterfaceC21430a1;

/* JADX INFO: renamed from: l0.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20056d extends AbstractC20070h1 {
    @Override // p740l0.AbstractC20070h1
    /* JADX INFO: renamed from: a */
    public final boolean mo26584a(KeyEvent keyEvent, C20085m1 c20085m1, C20082l1 c20082l1, C20448q c20448q, C2996b0 c2996b0, InterfaceC21430a1 interfaceC21430a1, boolean z10, boolean z11, C2147s0 c2147s0) {
        if (C18623c.m24755j(keyEvent) == 2 && keyEvent.isFromSource(C13449BR.isSwipingActionSupported) && (!C0433a.m813i(keyEvent) || !C7296K.m9763f(keyEvent))) {
            c20448q.f66399l.setValue(Boolean.FALSE);
        }
        return super.mo26584a(keyEvent, c20085m1, c20082l1, c20448q, c2996b0, interfaceC21430a1, z10, z11, c2147s0);
    }
}
