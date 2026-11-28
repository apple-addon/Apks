package p215K2;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.io.Serializable;
import kotlin.jvm.internal.C19964F;

/* JADX INFO: renamed from: K2.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.datastore.core.DataStoreImpl", m24904f = "DataStoreImpl.kt", m24905l = {C13449BR.screenshots, C13449BR.searchHint, 368, C13449BR.secondaryLabelColor, C13449BR.showBottomMargin, C13449BR.showDescription}, m24906m = "readDataOrHandleCorruption")
public final class C3151y extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Object f10237a;

    /* JADX INFO: renamed from: b */
    public Object f10238b;

    /* JADX INFO: renamed from: c */
    public Serializable f10239c;

    /* JADX INFO: renamed from: d */
    public C19964F f10240d;

    /* JADX INFO: renamed from: e */
    public boolean f10241e;

    /* JADX INFO: renamed from: f */
    public int f10242f;

    /* JADX INFO: renamed from: g */
    public /* synthetic */ Object f10243g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C3133m<Object> f10244h;

    /* JADX INFO: renamed from: j */
    public int f10245j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3151y(C3133m c3133m, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f10244h = c3133m;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f10243g = obj;
        this.f10245j |= Integer.MIN_VALUE;
        return C3133m.m4925f(this.f10244h, false, this);
    }
}
