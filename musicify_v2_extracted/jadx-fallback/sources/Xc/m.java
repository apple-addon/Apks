package Xc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f26317a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Xc.l.c.a f26318b;

    public m(Xc.l.c.a r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.f26318b = r1
            r0.f26317a = r2
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r2 = this;
            Xc.l$c$a r0 = r2.f26318b
            r0.getClass()
            p103ed.l.a()
            Xc.l$c r0 = r0.f26316a
            boolean r1 = r0.f26312a
            boolean r2 = r2.f26317a
            r0.f26312a = r2
            if (r1 == r2) goto L17
            Xc.l$b r0 = r0.f26313b
            r0.a(r2)
        L17:
            return
    }
}
