package androidx.room;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p082Dg.C0865i;

/* JADX INFO: renamed from: androidx.room.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.room.ObservedTableVersions", m24904f = "InvalidationTracker.kt", m24905l = {602}, m24906m = "collect")
public final class C9498q extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f34312a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0865i f34313b;

    /* JADX INFO: renamed from: c */
    public int f34314c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9498q(C0865i c0865i, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f34313b = c0865i;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f34312a = obj;
        this.f34314c |= Integer.MIN_VALUE;
        return this.f34313b.m1531f(null, this);
    }
}
