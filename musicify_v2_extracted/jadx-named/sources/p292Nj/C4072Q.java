package p292Nj;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: Nj.Q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC18777e(m24903c = "kotlinx.coroutines.DelayKt", m24904f = "Delay.kt", m24905l = {C13449BR.hasVariation}, m24906m = "awaitCancellation")
public final class C4072Q extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f13753a;

    /* JADX INFO: renamed from: b */
    public int f13754b;

    public C4072Q() {
        throw null;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f13753a = obj;
        this.f13754b |= Integer.MIN_VALUE;
        return C4075S.m6177a(this);
    }
}
