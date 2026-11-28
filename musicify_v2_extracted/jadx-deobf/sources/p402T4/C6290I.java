package p402T4;

import androidx.paging.AbstractC9309b0;
import androidx.paging.C9284F;
import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: T4.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.paging.PageFetcher", m24904f = "PageFetcher.kt", m24905l = {C13449BR.isCollaborative}, m24906m = "generateNewPagingSource")
public final class C6290I extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C9284F f21121a;

    /* JADX INFO: renamed from: b */
    public AbstractC9309b0 f21122b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f21123c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C9284F<Object, Object> f21124d;

    /* JADX INFO: renamed from: e */
    public int f21125e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6290I(C9284F c9284f, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f21124d = c9284f;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f21123c = obj;
        this.f21125e |= Integer.MIN_VALUE;
        return C9284F.m13126a(this.f21124d, null, this);
    }
}
