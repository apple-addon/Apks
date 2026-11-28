package pa;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: pa.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.remoteclient.RemoteClient", m24904f = "RemoteClient.kt", m24905l = {C13449BR.initials, C13449BR.invitee_first_name}, m24906m = "stop")
public final class C21568w extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C21550e f70009a;

    /* JADX INFO: renamed from: b */
    public C21550e f70010b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f70011c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C21550e f70012d;

    /* JADX INFO: renamed from: e */
    public int f70013e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21568w(C21550e c21550e, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f70012d = c21550e;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f70011c = obj;
        this.f70013e |= Integer.MIN_VALUE;
        return this.f70012d.m28262t(this);
    }
}
