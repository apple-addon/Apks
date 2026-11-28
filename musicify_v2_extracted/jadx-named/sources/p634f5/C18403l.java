package p634f5;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: f5.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.room.coroutines.PooledConnectionImpl", m24904f = "ConnectionPoolImpl.kt", m24905l = {C13449BR.seeking, C13449BR.showBottomMargin, C13449BR.showShareButtons, C13449BR.showShareButtons, C13449BR.showShareButtons}, m24906m = "transaction")
public final class C18403l<R> extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Object f59519a;

    /* JADX INFO: renamed from: b */
    public Object f59520b;

    /* JADX INFO: renamed from: c */
    public int f59521c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f59522d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C18400i f59523e;

    /* JADX INFO: renamed from: f */
    public int f59524f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18403l(C18400i c18400i, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f59523e = c18400i;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f59522d = obj;
        this.f59524f |= Integer.MIN_VALUE;
        return this.f59523e.m24567g(null, null, this);
    }
}
