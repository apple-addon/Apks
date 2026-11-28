package R5;

import U5.z;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k extends c<Boolean> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16943b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(S5.i<Boolean> tracker) {
        super(tracker);
        l.g(tracker, "tracker");
        this.f16943b = 9;
    }

    @Override // R5.f
    public final boolean a(z workSpec) {
        l.g(workSpec, "workSpec");
        return workSpec.f22178j.f12260f;
    }

    @Override // R5.c
    public final int c() {
        return this.f16943b;
    }

    @Override // R5.c
    public final boolean d(Boolean bool) {
        return !bool.booleanValue();
    }
}
