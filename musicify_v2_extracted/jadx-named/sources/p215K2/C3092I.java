package p215K2;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.jvm.internal.C19962D;

/* JADX INFO: renamed from: K2.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.datastore.core.DataStoreImpl", m24904f = "DataStoreImpl.kt", m24905l = {C13449BR.querySummarizationText}, m24906m = "writeData$datastore_core_release")
public final class C3092I extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C19962D f10029a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f10030b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C3133m<Object> f10031c;

    /* JADX INFO: renamed from: d */
    public int f10032d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3092I(C3133m c3133m, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f10031c = c3133m;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f10030b = obj;
        this.f10032d |= Integer.MIN_VALUE;
        return this.f10031c.m4929j(null, false, this);
    }
}
