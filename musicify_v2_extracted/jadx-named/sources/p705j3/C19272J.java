package p705j3;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: j3.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.glance.session.WorkManagerProxy$Companion$Default$1", m24904f = "SessionManager.kt", m24905l = {C13449BR.isDarkArtwork}, m24906m = "workerIsRunningOrEnqueued", m24907v = 1)
public final class C19272J extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f61608a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C19273K.a f61609b;

    /* JADX INFO: renamed from: c */
    public int f61610c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19272J(C19273K.a aVar, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f61609b = aVar;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f61608a = obj;
        this.f61610c |= Integer.MIN_VALUE;
        return this.f61609b.m25623b(null, null, this);
    }
}
