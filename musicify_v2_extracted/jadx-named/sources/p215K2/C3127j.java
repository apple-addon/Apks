package p215K2;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: K2.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.datastore.core.DataStoreImpl$InitDataStore", m24904f = "DataStoreImpl.kt", m24905l = {C13449BR.text, C13449BR.thumbnailImageUrl}, m24906m = "doRun")
public final class C3127j extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C3133m.a f10130a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f10131b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C3133m<Object>.a f10132c;

    /* JADX INFO: renamed from: d */
    public int f10133d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3127j(C3133m.a aVar, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f10132c = aVar;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f10131b = obj;
        this.f10133d |= Integer.MIN_VALUE;
        return this.f10132c.mo323d(this);
    }
}
