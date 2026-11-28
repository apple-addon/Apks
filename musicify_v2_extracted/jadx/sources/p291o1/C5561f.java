package p291o1;

import J3.C1336f;
import T0.v;

/* JADX INFO: renamed from: o1.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5561f implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C5561f f66755a = new C5561f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Boolean f66756b;

    @Override // T0.v
    public final void b(boolean z10) {
        f66756b = Boolean.valueOf(z10);
    }

    @Override // T0.v
    public final boolean d() {
        Boolean bool = f66756b;
        if (bool != null) {
            return bool.booleanValue();
        }
        throw C1336f.a("canFocus is read before it is written");
    }
}
