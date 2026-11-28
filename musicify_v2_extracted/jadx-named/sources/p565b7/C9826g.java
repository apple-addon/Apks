package p565b7;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: b7.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.androidauto.HomeMediaProvider", m24904f = "HomeMediaProvider.kt", m24905l = {C13449BR.memoryUsageString}, m24906m = "getRecommendations")
public final class C9826g extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f35824a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9828i f35825b;

    /* JADX INFO: renamed from: c */
    public int f35826c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9826g(C9828i c9828i, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f35825b = c9828i;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f35824a = obj;
        this.f35826c |= Integer.MIN_VALUE;
        return this.f35825b.m14163e(null, null, this);
    }
}
