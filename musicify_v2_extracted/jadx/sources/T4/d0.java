package T4;

import androidx.paging.C2951y;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.PagingDataPresenter", f = "PagingDataPresenter.kt", l = {478}, m = "presentNewList")
public final class d0 extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.paging.Y f20958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f20959b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C2951y f20960c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C2951y f20961d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public InterfaceC2375z f20962e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.paging.S f20963f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f20964g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f20965h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f20966j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f20967k;
    public final /* synthetic */ androidx.paging.Y<Object> l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f20968x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(androidx.paging.Y y10, p150gi.c cVar) {
        super(cVar);
        this.l = y10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f20967k = obj;
        this.f20968x |= Integer.MIN_VALUE;
        return androidx.paging.Y.a(this.l, null, 0, 0, false, null, null, null, this);
    }
}
