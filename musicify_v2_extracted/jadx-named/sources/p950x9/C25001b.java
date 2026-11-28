package p950x9;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: x9.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiAnthemImpl", m24904f = "MediaApiAnthemImpl.kt", m24905l = {143, C13449BR.hasPrevious, C13449BR.height, C13449BR.height}, m24906m = "getPlaylistIdeas")
public final class C25001b extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Object f85224a;

    /* JADX INFO: renamed from: b */
    public String f85225b;

    /* JADX INFO: renamed from: c */
    public Object f85226c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f85227d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C25010e f85228e;

    /* JADX INFO: renamed from: f */
    public int f85229f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25001b(C25010e c25010e, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f85228e = c25010e;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f85227d = obj;
        this.f85229f |= Integer.MIN_VALUE;
        return this.f85228e.mo31170a(null, null, null, null, null, null, null, this);
    }
}
