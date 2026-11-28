package androidx.paging;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.Collection;
import java.util.Iterator;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: androidx.paging.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.paging.PageEvent$StaticList", m24904f = "PageEvent.kt", m24905l = {48}, m24906m = "map")
public final class C9283E<R> extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public AbstractC9281C.d f32975a;

    /* JADX INFO: renamed from: b */
    public InterfaceC21237p f32976b;

    /* JADX INFO: renamed from: c */
    public Collection f32977c;

    /* JADX INFO: renamed from: d */
    public Iterator f32978d;

    /* JADX INFO: renamed from: e */
    public Collection f32979e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f32980f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ AbstractC9281C.d<Object> f32981g;

    /* JADX INFO: renamed from: h */
    public int f32982h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9283E(AbstractC9281C.d dVar, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f32981g = dVar;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f32980f = obj;
        this.f32982h |= Integer.MIN_VALUE;
        return this.f32981g.mo13124a(null, this);
    }
}
