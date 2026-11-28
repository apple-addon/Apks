package pa;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: pa.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.remoteclient.RemoteClient", m24904f = "RemoteClient.kt", m24905l = {C13449BR.isButtonEnabled, C13449BR.isCloudIdUniversal}, m24906m = "next")
public final class C21559n extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C21550e f69963a;

    /* JADX INFO: renamed from: b */
    public C21550e f69964b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f69965c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C21550e f69966d;

    /* JADX INFO: renamed from: e */
    public int f69967e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21559n(C21550e c21550e, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f69966d = c21550e;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f69965c = obj;
        this.f69967e |= Integer.MIN_VALUE;
        return this.f69966d.m28252j(this);
    }
}
