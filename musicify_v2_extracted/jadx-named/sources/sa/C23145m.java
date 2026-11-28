package sa;

import com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: sa.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.remoteclient.transport.ProtoTransport", m24904f = "ProtoTransport.kt", m24905l = {256}, m24906m = "sendWithReply-8Mi8wO0")
public final class C23145m extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C23144l f77284a;

    /* JADX INFO: renamed from: b */
    public MediaRemoteMessageProtobuf f77285b;

    /* JADX INFO: renamed from: c */
    public long f77286c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f77287d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C23144l f77288e;

    /* JADX INFO: renamed from: f */
    public int f77289f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23145m(C23144l c23144l, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f77288e = c23144l;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f77287d = obj;
        this.f77289f |= Integer.MIN_VALUE;
        return this.f77288e.m29463b(null, 0L, this);
    }
}
