package Q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@android.annotation.SuppressLint({"HardwareIds"})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p139g7.d f15732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p104ee.j f15733b;

    public a(p139g7.d r4, p104ee.j r5) {
            r3 = this;
            java.lang.String r0 = "connector"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "fpdiConnector"
            kotlin.jvm.internal.l.g(r5, r0)
            r3.<init>()
            r3.f15732a = r4
            r3.f15733b = r5
            com.apple.android.music.foothill.javanative.ADIInterface$Companion r3 = com.apple.android.music.foothill.javanative.ADIInterface.f43113a
            java.lang.String r5 = "<this>"
            kotlin.jvm.internal.l.g(r3, r5)
            java.io.File r0 = r4.b()
            java.lang.String r0 = r0.getAbsolutePath()
            int r1 = r3.ADISetProvisioningPath(r0)
            H1.a.n(r1)
            int r1 = r3.ADILoadLibraryWithPath(r0)
            H1.a.n(r1)
            int r0 = r3.ADISetProvisioningPath(r0)
            H1.a.n(r0)
            byte[] r0 = r4.a()
            int r1 = r0.length
            int r3 = r3.ADISetAndroidID(r0, r1)
            H1.a.n(r3)
            com.apple.android.music.foothill.javanative.FootHillPublic$Companion r3 = com.apple.android.music.foothill.javanative.FootHillPublic.Companion
            kotlin.jvm.internal.l.g(r3, r5)
            byte[] r0 = r4.a()
            java.io.File r1 = r4.b()
            java.lang.String r1 = r1.getAbsolutePath()
            int r2 = r0.length
            int r0 = r3.FairPlaySetAndroidID(r0, r2)
            H1.a.n(r0)
            kotlin.jvm.internal.l.d(r1)
            int r3 = r3.FairPlayLoadLibraryWithPath(r1)
            H1.a.n(r3)
            com.apple.android.music.foothill.javanative.KDInterfacePublic$Companion r3 = com.apple.android.music.foothill.javanative.KDInterfacePublic.f43124a
            kotlin.jvm.internal.l.g(r3, r5)
            byte[] r4 = r4.a()
            int r0 = r4.length
            int r3 = r3.KDSetAndroidID(r4, r0)
            H1.a.n(r3)
            com.apple.android.music.foothill.javanative.FPDIInterface$Companion r3 = com.apple.android.music.foothill.javanative.FPDIInterface.f43123a
            kotlin.jvm.internal.l.g(r3, r5)
            return
    }
}
