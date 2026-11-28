package R5;

import U5.z;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e extends c<Boolean> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16938b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(S5.c tracker) {
        super(tracker);
        l.g(tracker, "tracker");
        this.f16938b = 5;
    }

    @Override // R5.f
    public final boolean a(z workSpec) {
        l.g(workSpec, "workSpec");
        return workSpec.f22178j.f12259e;
    }

    @Override // R5.c
    public final int c() {
        return this.f16938b;
    }

    @Override // R5.c
    public final boolean d(Boolean bool) {
        return !bool.booleanValue();
    }
}
