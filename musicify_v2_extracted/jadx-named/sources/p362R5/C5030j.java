package p362R5;

import kotlin.jvm.internal.C19981l;
import p258M5.EnumC3640s;
import p341Q5.C4733f;
import p383S5.AbstractC5742i;
import p424U5.C6665z;

/* JADX INFO: renamed from: R5.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5030j extends AbstractC5023c<C4733f> {

    /* JADX INFO: renamed from: b */
    public final int f17158b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5030j(AbstractC5742i<C4733f> tracker) {
        super(tracker);
        C19981l.m26525g(tracker, "tracker");
        this.f17158b = 7;
    }

    @Override // p362R5.InterfaceC5026f
    /* JADX INFO: renamed from: a */
    public final boolean mo7024a(C6665z workSpec) {
        C19981l.m26525g(workSpec, "workSpec");
        EnumC3640s enumC3640s = workSpec.f22461j.f12407a;
        return enumC3640s == EnumC3640s.UNMETERED || enumC3640s == EnumC3640s.TEMPORARILY_UNMETERED;
    }

    @Override // p362R5.AbstractC5023c
    /* JADX INFO: renamed from: c */
    public final int mo7325c() {
        return this.f17158b;
    }

    @Override // p362R5.AbstractC5023c
    /* JADX INFO: renamed from: d */
    public final boolean mo7326d(C4733f c4733f) {
        C4733f value = c4733f;
        C19981l.m26525g(value, "value");
        return !value.f15867a || value.f15869c || value.f15871e;
    }
}
