package pa;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: pa.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.remoteclient.RemoteClient", m24904f = "RemoteClient.kt", m24905l = {C13449BR.navBarHeight, C13449BR.navTabsHeight}, m24906m = "insertIntoQueue")
public final class C21557l extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C21550e f69952a;

    /* JADX INFO: renamed from: b */
    public C21550e f69953b;

    /* JADX INFO: renamed from: c */
    public C21550e f69954c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f69955d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C21550e f69956e;

    /* JADX INFO: renamed from: f */
    public int f69957f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21557l(C21550e c21550e, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f69956e = c21550e;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f69955d = obj;
        this.f69957f |= Integer.MIN_VALUE;
        return this.f69956e.m28249g(null, null, null, null, this);
    }
}
