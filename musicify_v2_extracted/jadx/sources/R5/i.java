package R5;

import M5.r;
import M5.s;
import U5.z;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i extends c<Q5.f> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16941b;

    static {
        l.f(r.b("NetworkNotRoamingCtrlr"), "tagWithPrefix(...)");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(S5.i<Q5.f> tracker) {
        super(tracker);
        l.g(tracker, "tracker");
        this.f16941b = 7;
    }

    @Override // R5.f
    public final boolean a(z workSpec) {
        l.g(workSpec, "workSpec");
        return workSpec.f22178j.f12255a == s.NOT_ROAMING;
    }

    @Override // R5.c
    public final int c() {
        return this.f16941b;
    }

    @Override // R5.c
    public final boolean d(Q5.f fVar) {
        Q5.f value = fVar;
        l.g(value, "value");
        return (value.f15671a && value.f15674d && !value.f15675e) ? false : true;
    }
}
