package p279N5;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: N5.m0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.work.impl.WorkerWrapper", m24904f = "WorkerWrapper.kt", m24905l = {C13449BR.needsInputCode}, m24906m = "runWorker")
public final class C3896m0 extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f13250a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C3890j0 f13251b;

    /* JADX INFO: renamed from: c */
    public int f13252c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3896m0(C3890j0 c3890j0, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f13251b = c3890j0;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f13250a = obj;
        this.f13252c |= Integer.MIN_VALUE;
        return C3890j0.m5970a(this.f13251b, this);
    }
}
