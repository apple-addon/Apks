package Nj;

import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "kotlinx.coroutines.DelayKt", f = "Delay.kt", l = {BR.hasVariation}, m = "awaitCancellation")
public final class Q extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f13579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13580b;

    public Q() {
        throw null;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f13579a = obj;
        this.f13580b |= Integer.MIN_VALUE;
        return S.a(this);
    }
}
