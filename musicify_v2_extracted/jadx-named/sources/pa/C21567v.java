package pa;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: pa.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.remoteclient.RemoteClient", m24904f = "RemoteClient.kt", m24905l = {C13449BR.isFirst, C13449BR.isFloatingSearchBarHidden}, m24906m = "skipToQueueItemWithId")
public final class C21567v extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C21550e f70004a;

    /* JADX INFO: renamed from: b */
    public C21550e f70005b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f70006c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C21550e f70007d;

    /* JADX INFO: renamed from: e */
    public int f70008e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21567v(C21550e c21550e, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f70007d = c21550e;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f70006c = obj;
        this.f70008e |= Integer.MIN_VALUE;
        return this.f70007d.m28261s(null, this);
    }
}
