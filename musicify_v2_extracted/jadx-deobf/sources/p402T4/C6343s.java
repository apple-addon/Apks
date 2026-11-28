package p402T4;

import androidx.paging.C9326k;
import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p537Zj.C8348c;

/* JADX INFO: renamed from: T4.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.paging.FlattenedPageController", m24904f = "CachedPageEventFlow.kt", m24905l = {C13449BR.memoryUsageString}, m24906m = "getStateAsEvents")
public final class C6343s extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C9326k f21332a;

    /* JADX INFO: renamed from: b */
    public C8348c f21333b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f21334c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C9326k<Object> f21335d;

    /* JADX INFO: renamed from: e */
    public int f21336e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6343s(C9326k c9326k, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f21335d = c9326k;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f21334c = obj;
        this.f21336e |= Integer.MIN_VALUE;
        return this.f21335d.m13212a(this);
    }
}
