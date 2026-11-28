package p468x2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class M extends kotlin.jvm.internal.C5267k implements p308oi.l<android.view.ViewParent, android.view.ViewParent> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p468x2.M f82801a = null;

    static {
            x2.M r0 = new x2.M
            java.lang.String r4 = "getParent()Landroid/view/ViewParent;"
            r5 = 0
            r1 = 1
            java.lang.Class<android.view.ViewParent> r2 = android.view.ViewParent.class
            java.lang.String r3 = "getParent"
            r0.<init>(r1, r2, r3, r4, r5)
            p468x2.M.f82801a = r0
            return
    }

    @Override // p308oi.l
    public final android.view.ViewParent invoke(android.view.ViewParent r1) {
            r0 = this;
            android.view.ViewParent r1 = (android.view.ViewParent) r1
            android.view.ViewParent r0 = r1.getParent()
            return r0
    }
}
