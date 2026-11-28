package p215K2;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p292Nj.C4125s;

/* JADX INFO: renamed from: K2.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.datastore.core.DataStoreImpl", m24904f = "DataStoreImpl.kt", m24905l = {C13449BR.isLoading, C13449BR.isPlayerVisible, C13449BR.isPointerOnTop}, m24906m = "handleUpdate")
public final class C3143r extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Object f10204a;

    /* JADX INFO: renamed from: b */
    public C3133m f10205b;

    /* JADX INFO: renamed from: c */
    public C4125s f10206c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f10207d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C3133m<Object> f10208e;

    /* JADX INFO: renamed from: f */
    public int f10209f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3143r(C3133m c3133m, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f10208e = c3133m;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f10207d = obj;
        this.f10209f |= Integer.MIN_VALUE;
        return C3133m.m4922c(this.f10208e, null, this);
    }
}
