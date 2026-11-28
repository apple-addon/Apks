package pa;

import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.List;

/* JADX INFO: renamed from: pa.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.remoteclient.QueueCoordinator", m24904f = "QueueCoordinator.kt", m24905l = {C13449BR.initials, C13449BR.invitee_first_name}, m24906m = "getQueue")
public final class C21548c extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C21549d f69897a;

    /* JADX INFO: renamed from: b */
    public List f69898b;

    /* JADX INFO: renamed from: c */
    public PlaybackQueueProtobuf.Builder f69899c;

    /* JADX INFO: renamed from: d */
    public boolean f69900d;

    /* JADX INFO: renamed from: e */
    public boolean f69901e;

    /* JADX INFO: renamed from: f */
    public int f69902f;

    /* JADX INFO: renamed from: g */
    public int f69903g;

    /* JADX INFO: renamed from: h */
    public int f69904h;

    /* JADX INFO: renamed from: j */
    public int f69905j;

    /* JADX INFO: renamed from: k */
    public /* synthetic */ Object f69906k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C21549d f69907l;

    /* JADX INFO: renamed from: x */
    public int f69908x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21548c(C21549d c21549d, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f69907l = c21549d;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f69906k = obj;
        this.f69908x |= Integer.MIN_VALUE;
        return this.f69907l.m28241c(0, false, false, null, this);
    }
}
