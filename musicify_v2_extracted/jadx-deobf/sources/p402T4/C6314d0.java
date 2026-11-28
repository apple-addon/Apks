package p402T4;

import androidx.paging.AbstractC9304Y;
import androidx.paging.C9298S;
import androidx.paging.C9346y;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.List;

/* JADX INFO: renamed from: T4.d0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.paging.PagingDataPresenter", m24904f = "PagingDataPresenter.kt", m24905l = {478}, m24906m = "presentNewList")
public final class C6314d0 extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public AbstractC9304Y f21222a;

    /* JADX INFO: renamed from: b */
    public List f21223b;

    /* JADX INFO: renamed from: c */
    public C9346y f21224c;

    /* JADX INFO: renamed from: d */
    public C9346y f21225d;

    /* JADX INFO: renamed from: e */
    public InterfaceC6357z f21226e;

    /* JADX INFO: renamed from: f */
    public C9298S f21227f;

    /* JADX INFO: renamed from: g */
    public int f21228g;

    /* JADX INFO: renamed from: h */
    public int f21229h;

    /* JADX INFO: renamed from: j */
    public boolean f21230j;

    /* JADX INFO: renamed from: k */
    public /* synthetic */ Object f21231k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ AbstractC9304Y<Object> f21232l;

    /* JADX INFO: renamed from: x */
    public int f21233x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6314d0(AbstractC9304Y abstractC9304Y, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f21232l = abstractC9304Y;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f21231k = obj;
        this.f21233x |= Integer.MIN_VALUE;
        return AbstractC9304Y.m13186a(this.f21232l, null, 0, 0, false, null, null, null, this);
    }
}
