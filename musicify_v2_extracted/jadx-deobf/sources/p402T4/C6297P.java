package p402T4;

import androidx.paging.C9286H;
import androidx.paging.C9294N;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p537Zj.C8348c;

/* JADX INFO: renamed from: T4.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.paging.PageFetcherSnapshot", m24904f = "PageFetcherSnapshot.kt", m24905l = {646}, m24906m = "currentPagingState")
public final class C6297P extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C9286H f21145a;

    /* JADX INFO: renamed from: b */
    public C9294N.a f21146b;

    /* JADX INFO: renamed from: c */
    public C8348c f21147c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f21148d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C9286H<Object, Object> f21149e;

    /* JADX INFO: renamed from: f */
    public int f21150f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6297P(C9286H c9286h, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f21149e = c9286h;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f21148d = obj;
        this.f21150f |= Integer.MIN_VALUE;
        return this.f21149e.m13133e(this);
    }
}
