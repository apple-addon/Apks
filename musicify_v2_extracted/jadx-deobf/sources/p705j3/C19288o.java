package p705j3;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: j3.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.glance.session.SessionManagerImpl$scope$1", m24904f = "SessionManager.kt", m24905l = {C13449BR.hasNext, C13449BR.hasProfile}, m24906m = "recreateOrClose", m24907v = 1)
public final class C19288o extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f61667a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C19290q f61668b;

    /* JADX INFO: renamed from: c */
    public int f61669c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19288o(C19290q c19290q, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f61668b = c19290q;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f61667a = obj;
        this.f61669c |= Integer.MIN_VALUE;
        return this.f61668b.mo25633b(null, this);
    }
}
