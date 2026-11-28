package p362R5;

import kotlin.jvm.internal.C19981l;
import p383S5.AbstractC5742i;
import p424U5.C6665z;

/* JADX INFO: renamed from: R5.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5031k extends AbstractC5023c<Boolean> {

    /* JADX INFO: renamed from: b */
    public final int f17159b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5031k(AbstractC5742i<Boolean> tracker) {
        super(tracker);
        C19981l.m26525g(tracker, "tracker");
        this.f17159b = 9;
    }

    @Override // p362R5.InterfaceC5026f
    /* JADX INFO: renamed from: a */
    public final boolean mo7024a(C6665z workSpec) {
        C19981l.m26525g(workSpec, "workSpec");
        return workSpec.f22461j.f12412f;
    }

    @Override // p362R5.AbstractC5023c
    /* JADX INFO: renamed from: c */
    public final int mo7325c() {
        return this.f17159b;
    }

    @Override // p362R5.AbstractC5023c
    /* JADX INFO: renamed from: d */
    public final boolean mo7326d(Boolean bool) {
        return !bool.booleanValue();
    }
}
