package p215K2;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: K2.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.datastore.core.DataStoreImpl", m24904f = "DataStoreImpl.kt", m24905l = {C13449BR.memoryUsageString, C13449BR.monthTextColor, C13449BR.normalScale}, m24906m = "readDataAndUpdateCache")
public final class C3148v extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C3133m f10223a;

    /* JADX INFO: renamed from: b */
    public AbstractC3130k0 f10224b;

    /* JADX INFO: renamed from: c */
    public boolean f10225c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f10226d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C3133m<Object> f10227e;

    /* JADX INFO: renamed from: f */
    public int f10228f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3148v(C3133m<Object> c3133m, Continuation<? super C3148v> continuation) {
        super(continuation);
        this.f10227e = c3133m;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f10226d = obj;
        this.f10228f |= Integer.MIN_VALUE;
        return C3133m.m4924e(this.f10227e, false, this);
    }
}
