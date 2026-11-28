package androidx.paging;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.Collection;
import java.util.Iterator;
import p402T4.EnumC6285D;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: androidx.paging.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.paging.PageEvent$Insert", m24904f = "PageEvent.kt", m24905l = {128}, m24906m = "map")
public final class C9282D<R> extends AbstractC18775c {

    /* JADX INFO: renamed from: H */
    public int f32961H;

    /* JADX INFO: renamed from: a */
    public InterfaceC21237p f32962a;

    /* JADX INFO: renamed from: b */
    public AbstractC9281C.b f32963b;

    /* JADX INFO: renamed from: c */
    public EnumC6285D f32964c;

    /* JADX INFO: renamed from: d */
    public Collection f32965d;

    /* JADX INFO: renamed from: e */
    public Iterator f32966e;

    /* JADX INFO: renamed from: f */
    public C9333n0 f32967f;

    /* JADX INFO: renamed from: g */
    public int[] f32968g;

    /* JADX INFO: renamed from: h */
    public Collection f32969h;

    /* JADX INFO: renamed from: j */
    public Iterator f32970j;

    /* JADX INFO: renamed from: k */
    public Collection f32971k;

    /* JADX INFO: renamed from: l */
    public Collection f32972l;

    /* JADX INFO: renamed from: x */
    public /* synthetic */ Object f32973x;

    /* JADX INFO: renamed from: y */
    public final /* synthetic */ AbstractC9281C.b<Object> f32974y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9282D(AbstractC9281C.b bVar, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f32974y = bVar;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f32973x = obj;
        this.f32961H |= Integer.MIN_VALUE;
        return this.f32974y.mo13124a(null, this);
    }
}
