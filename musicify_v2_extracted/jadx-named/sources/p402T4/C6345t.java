package p402T4;

import androidx.paging.C9326k;
import bi.C10049A;
import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p537Zj.C8348c;

/* JADX INFO: renamed from: T4.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.paging.FlattenedPageController", m24904f = "CachedPageEventFlow.kt", m24905l = {C13449BR.memoryUsageString}, m24906m = "record")
public final class C6345t extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C9326k f21343a;

    /* JADX INFO: renamed from: b */
    public C10049A f21344b;

    /* JADX INFO: renamed from: c */
    public C8348c f21345c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f21346d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C9326k<Object> f21347e;

    /* JADX INFO: renamed from: f */
    public int f21348f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6345t(C9326k c9326k, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f21347e = c9326k;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f21346d = obj;
        this.f21348f |= Integer.MIN_VALUE;
        return this.f21347e.m13213b(null, this);
    }
}
