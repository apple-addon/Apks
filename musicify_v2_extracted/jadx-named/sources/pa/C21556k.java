package pa;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: pa.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.remoteclient.RemoteClient", m24904f = "RemoteClient.kt", m24905l = {C13449BR.isUsedInSwipingLists, C13449BR.itemChecked}, m24906m = "getVolume")
public final class C21556k extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C21550e f69948a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f69949b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C21550e f69950c;

    /* JADX INFO: renamed from: d */
    public int f69951d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21556k(C21550e c21550e, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f69950c = c21550e;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f69949b = obj;
        this.f69951d |= Integer.MIN_VALUE;
        return this.f69950c.m28248f(this);
    }
}
