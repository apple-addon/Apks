package p215K2;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: K2.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.datastore.core.DataStoreImpl", m24904f = "DataStoreImpl.kt", m24905l = {C13449BR.isUsedInSwipingLists, C13449BR.label}, m24906m = "readAndInitOrPropagateAndThrowFailure")
public final class C3147u extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C3133m f10218a;

    /* JADX INFO: renamed from: b */
    public int f10219b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f10220c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C3133m<Object> f10221d;

    /* JADX INFO: renamed from: e */
    public int f10222e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3147u(C3133m c3133m, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f10221d = c3133m;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f10220c = obj;
        this.f10222e |= Integer.MIN_VALUE;
        return this.f10221d.m4927h(this);
    }
}
