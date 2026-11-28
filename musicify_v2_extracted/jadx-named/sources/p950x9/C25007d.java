package p950x9;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: x9.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiAnthemImpl", m24904f = "MediaApiAnthemImpl.kt", m24905l = {143, C13449BR.hasPrevious, C13449BR.height, C13449BR.height}, m24906m = "postIntelligencePlaylistEdit")
public final class C25007d extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Object f85249a;

    /* JADX INFO: renamed from: b */
    public String f85250b;

    /* JADX INFO: renamed from: c */
    public Object f85251c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f85252d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C25010e f85253e;

    /* JADX INFO: renamed from: f */
    public int f85254f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25007d(C25010e c25010e, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f85253e = c25010e;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f85252d = obj;
        this.f85254f |= Integer.MIN_VALUE;
        return this.f85253e.mo31171b(null, null, null, null, null, null, null, null, null, null, this);
    }
}
