package pa;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: pa.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.remoteclient.RemoteClient", m24904f = "RemoteClient.kt", m24905l = {C13449BR.nrPlayShareParticipants, C13449BR.nrPlayShareParticipantsText, C13449BR.onClickListener, C13449BR.onHeaderClickListener}, m24906m = "replaceQueue")
public final class C21564s extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C21550e f69988a;

    /* JADX INFO: renamed from: b */
    public C21550e f69989b;

    /* JADX INFO: renamed from: c */
    public C21550e f69990c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f69991d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C21550e f69992e;

    /* JADX INFO: renamed from: f */
    public int f69993f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21564s(C21550e c21550e, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f69992e = c21550e;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f69991d = obj;
        this.f69993f |= Integer.MIN_VALUE;
        return this.f69992e.m28258p(null, null, null, null, this);
    }
}
