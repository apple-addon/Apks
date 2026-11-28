package sa;

import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: sa.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.remoteclient.transport.ProtoSession", m24904f = "ProtoSession.kt", m24905l = {C13449BR.hideTitle, C13449BR.hometown}, m24906m = "sendWithReplyAsync")
public final class C23143k extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C23138f f77263a;

    /* JADX INFO: renamed from: b */
    public MediaRemoteMessageProtobuf f77264b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f77265c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C23138f f77266d;

    /* JADX INFO: renamed from: e */
    public int f77267e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23143k(C23138f c23138f, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f77266d = c23138f;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f77265c = obj;
        this.f77267e |= Integer.MIN_VALUE;
        return this.f77266d.m29460e(null, this);
    }
}
