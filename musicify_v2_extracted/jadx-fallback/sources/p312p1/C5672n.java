package p312p1;

/* JADX INFO: renamed from: p1.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5672n extends kotlin.jvm.internal.n implements p308oi.a<java.lang.Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.platform.a f67952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ android.view.MotionEvent f67953b;

    public C5672n(android.view.MotionEvent r1, androidx.compose.ui.platform.a r2) {
            r0 = this;
            r0.f67952a = r2
            r0.f67953b = r1
            r1 = 0
            r0.<init>(r1)
            return
    }

    @Override // p308oi.a
    public final java.lang.Boolean invoke() {
            r1 = this;
            androidx.compose.ui.platform.a r0 = r1.f67952a
            android.view.MotionEvent r1 = r1.f67953b
            boolean r1 = androidx.compose.ui.platform.a.g(r1, r0)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            return r1
    }
}
