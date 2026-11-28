package p312p1;

/* JADX INFO: renamed from: p1.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5664j implements p312p1.InterfaceC5671m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.ClipboardManager f67941a;

    public C5664j(android.content.Context r2) {
            r1 = this;
            java.lang.String r0 = "clipboard"
            java.lang.Object r2 = r2.getSystemService(r0)
            java.lang.String r0 = "null cannot be cast to non-null type android.content.ClipboardManager"
            kotlin.jvm.internal.l.e(r2, r0)
            android.content.ClipboardManager r2 = (android.content.ClipboardManager) r2
            r1.<init>()
            r1.f67941a = r2
            return
    }
}
