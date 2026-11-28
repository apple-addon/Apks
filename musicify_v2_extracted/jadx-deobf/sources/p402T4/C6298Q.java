package p402T4;

import androidx.paging.C9286H;
import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p537Zj.C8348c;

/* JADX INFO: renamed from: T4.Q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.paging.PageFetcherSnapshot", m24904f = "PageFetcherSnapshot.kt", m24905l = {646, C13449BR.maskResource, C13449BR.menuItem, 667, 688, 326, 709, 730, 354}, m24906m = "doInitialLoad")
public final class C6298Q extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C9286H f21151a;

    /* JADX INFO: renamed from: b */
    public Object f21152b;

    /* JADX INFO: renamed from: c */
    public Object f21153c;

    /* JADX INFO: renamed from: d */
    public C8348c f21154d;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f21155e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C9286H<Object, Object> f21156f;

    /* JADX INFO: renamed from: g */
    public int f21157g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6298Q(C9286H c9286h, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f21156f = c9286h;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f21155e = obj;
        this.f21157g |= Integer.MIN_VALUE;
        return this.f21156f.m13134f(this);
    }
}
