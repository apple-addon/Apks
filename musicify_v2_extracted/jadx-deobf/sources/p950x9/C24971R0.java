package p950x9;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: x9.R0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiListenNowImpl", m24904f = "MediaApiListenNowImpl.kt", m24905l = {141, C13449BR.hasNext, C13449BR.hasProfile, C13449BR.hasProfile}, m24906m = "getRecentlyPlayed")
public final class C24971R0 extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Object f85096a;

    /* JADX INFO: renamed from: b */
    public String f85097b;

    /* JADX INFO: renamed from: c */
    public Object f85098c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f85099d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C25006c1 f85100e;

    /* JADX INFO: renamed from: f */
    public int f85101f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24971R0(C25006c1 c25006c1, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f85100e = c25006c1;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f85099d = obj;
        this.f85101f |= Integer.MIN_VALUE;
        return this.f85100e.mo31163a(null, null, null, null, false, this);
    }
}
