package p291o1;

/* JADX INFO: renamed from: o1.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5561f implements T0.v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p291o1.C5561f f66755a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static java.lang.Boolean f66756b;

    static {
            o1.f r0 = new o1.f
            r0.<init>()
            p291o1.C5561f.f66755a = r0
            return
    }

    @Override // T0.v
    public final void b(boolean r1) {
            r0 = this;
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            p291o1.C5561f.f66756b = r0
            return
    }

    @Override // T0.v
    public final boolean d() {
            r0 = this;
            java.lang.Boolean r0 = p291o1.C5561f.f66756b
            if (r0 == 0) goto L9
            boolean r0 = r0.booleanValue()
            return r0
        L9:
            java.lang.String r0 = "canFocus is read before it is written"
            ai.h r0 = J3.C1336f.a(r0)
            throw r0
    }
}
