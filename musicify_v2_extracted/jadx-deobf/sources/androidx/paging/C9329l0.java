package androidx.paging;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.List;

/* JADX INFO: renamed from: androidx.paging.l0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.paging.SeparatorState", m24904f = "Separators.kt", m24905l = {564}, m24906m = "onStaticList")
public final class C9329l0 extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C9323i0 f33303a;

    /* JADX INFO: renamed from: b */
    public AbstractC9281C.d f33304b;

    /* JADX INFO: renamed from: c */
    public List f33305c;

    /* JADX INFO: renamed from: d */
    public Object f33306d;

    /* JADX INFO: renamed from: e */
    public int f33307e;

    /* JADX INFO: renamed from: f */
    public int f33308f;

    /* JADX INFO: renamed from: g */
    public /* synthetic */ Object f33309g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C9323i0<Object, Object> f33310h;

    /* JADX INFO: renamed from: j */
    public int f33311j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9329l0(C9323i0 c9323i0, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f33310h = c9323i0;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f33309g = obj;
        this.f33311j |= Integer.MIN_VALUE;
        return this.f33310h.m13211c(null, this);
    }
}
