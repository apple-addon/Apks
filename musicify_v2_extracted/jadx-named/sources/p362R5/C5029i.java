package p362R5;

import kotlin.jvm.internal.C19981l;
import p258M5.AbstractC3639r;
import p258M5.EnumC3640s;
import p341Q5.C4733f;
import p383S5.AbstractC5742i;
import p424U5.C6665z;

/* JADX INFO: renamed from: R5.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5029i extends AbstractC5023c<C4733f> {

    /* JADX INFO: renamed from: b */
    public final int f17157b;

    static {
        C19981l.m26524f(AbstractC3639r.m5644b("NetworkNotRoamingCtrlr"), "tagWithPrefix(...)");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5029i(AbstractC5742i<C4733f> tracker) {
        super(tracker);
        C19981l.m26525g(tracker, "tracker");
        this.f17157b = 7;
    }

    @Override // p362R5.InterfaceC5026f
    /* JADX INFO: renamed from: a */
    public final boolean mo7024a(C6665z workSpec) {
        C19981l.m26525g(workSpec, "workSpec");
        return workSpec.f22461j.f12407a == EnumC3640s.NOT_ROAMING;
    }

    @Override // p362R5.AbstractC5023c
    /* JADX INFO: renamed from: c */
    public final int mo7325c() {
        return this.f17157b;
    }

    @Override // p362R5.AbstractC5023c
    /* JADX INFO: renamed from: d */
    public final boolean mo7326d(C4733f c4733f) {
        C4733f value = c4733f;
        C19981l.m26525g(value, "value");
        return (value.f15867a && value.f15870d && !value.f15871e) ? false : true;
    }
}
