package androidx.room;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: androidx.room.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.room.TriggerBasedInvalidationTracker", m24904f = "InvalidationTracker.kt", m24905l = {323, 328}, m24906m = "startTrackingTable")
public final class C9474O extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C9466I f34187a;

    /* JADX INFO: renamed from: b */
    public InterfaceC9500s f34188b;

    /* JADX INFO: renamed from: c */
    public String f34189c;

    /* JADX INFO: renamed from: d */
    public String[] f34190d;

    /* JADX INFO: renamed from: e */
    public int f34191e;

    /* JADX INFO: renamed from: f */
    public int f34192f;

    /* JADX INFO: renamed from: g */
    public int f34193g;

    /* JADX INFO: renamed from: h */
    public /* synthetic */ Object f34194h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C9466I f34195j;

    /* JADX INFO: renamed from: k */
    public int f34196k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9474O(C9466I c9466i, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f34195j = c9466i;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f34194h = obj;
        this.f34196k |= Integer.MIN_VALUE;
        return C9466I.m13818c(this.f34195j, null, 0, this);
    }
}
