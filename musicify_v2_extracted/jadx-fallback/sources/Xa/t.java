package Xa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class t implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26184a;

    public /* synthetic */ t(int r1) {
            r0 = this;
            r0.f26184a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r2 = this;
            int r2 = r2.f26184a
            switch(r2) {
                case 0: goto L12;
                default: goto L5;
            }
        L5:
            qc.c r2 = p341qc.c.f74166c
            r2.getClass()
            r0 = 32
            p341qc.c.h(r0)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L12:
            java.lang.String r2 = "load(): social profile not found, keeping previous value"
            return r2
    }
}
