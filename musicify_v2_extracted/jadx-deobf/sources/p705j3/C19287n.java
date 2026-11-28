package p705j3;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: j3.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.glance.session.SessionManagerImpl$scope$1", m24904f = "SessionManager.kt", m24905l = {C13449BR.explanation}, m24906m = "isSessionRunning", m24907v = 1)
public final class C19287n extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public String f61663a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f61664b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C19290q f61665c;

    /* JADX INFO: renamed from: d */
    public int f61666d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19287n(C19290q c19290q, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f61665c = c19290q;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f61664b = obj;
        this.f61666d |= Integer.MIN_VALUE;
        return this.f61665c.mo25634c(null, null, this);
    }
}
