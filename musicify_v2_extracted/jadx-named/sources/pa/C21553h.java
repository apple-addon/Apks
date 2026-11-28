package pa;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: pa.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.remoteclient.RemoteClient", m24904f = "RemoteClient.kt", m24905l = {C13449BR.isPointerOnTop, C13449BR.isPreviewPlaying}, m24906m = "changeShuffleMode")
public final class C21553h extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C21550e f69935a;

    /* JADX INFO: renamed from: b */
    public C21550e f69936b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f69937c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C21550e f69938d;

    /* JADX INFO: renamed from: e */
    public int f69939e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21553h(C21550e c21550e, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f69938d = c21550e;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f69937c = obj;
        this.f69939e |= Integer.MIN_VALUE;
        return this.f69938d.m28246d(null, this);
    }
}
