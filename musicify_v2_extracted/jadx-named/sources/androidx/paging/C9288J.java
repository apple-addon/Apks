package androidx.paging;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: androidx.paging.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.paging.PageFetcherSnapshot$pageEventFlow$1$4$1", m24904f = "PageFetcherSnapshot.kt", m24905l = {646, 658, 125, 669, 128, 680, 692, 125, 703, 128, 714, 726, 125, 737, 128, 748}, m24906m = "emit")
public final class C9288J extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Object f33044a;

    /* JADX INFO: renamed from: b */
    public Object f33045b;

    /* JADX INFO: renamed from: c */
    public Object f33046c;

    /* JADX INFO: renamed from: d */
    public Object f33047d;

    /* JADX INFO: renamed from: e */
    public Object f33048e;

    /* JADX INFO: renamed from: f */
    public Object f33049f;

    /* JADX INFO: renamed from: g */
    public Object f33050g;

    /* JADX INFO: renamed from: h */
    public C9286H f33051h;

    /* JADX INFO: renamed from: j */
    public /* synthetic */ Object f33052j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C9287I.c.a<Object> f33053k;

    /* JADX INFO: renamed from: l */
    public int f33054l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9288J(C9287I.c.a<Object> aVar, Continuation<? super C9288J> continuation) {
        super(continuation);
        this.f33053k = aVar;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f33052j = obj;
        this.f33054l |= Integer.MIN_VALUE;
        return this.f33053k.m13139c(this);
    }
}
