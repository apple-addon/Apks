package p516Yj;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: Yj.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC18777e(m24903c = "kotlinx.coroutines.selects.SelectImplementation", m24904f = "Select.kt", m24905l = {C13449BR.transportButtonColorStates, C13449BR.useBigFont}, m24906m = "doSelectSuspend")
public final class C8023e extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C8022d f27837a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f27838b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C8022d<Object> f27839c;

    /* JADX INFO: renamed from: d */
    public int f27840d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8023e(C8022d c8022d, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f27839c = c8022d;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f27838b = obj;
        this.f27840d |= Integer.MIN_VALUE;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C8022d.f27822f;
        return this.f27839c.m10552f(this);
    }
}
