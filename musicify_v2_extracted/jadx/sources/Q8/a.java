package Q8;

import android.annotation.SuppressLint;
import com.apple.android.music.foothill.javanative.ADIInterface;
import com.apple.android.music.foothill.javanative.FPDIInterface;
import com.apple.android.music.foothill.javanative.FootHillPublic;
import com.apple.android.music.foothill.javanative.KDInterfacePublic;
import kotlin.jvm.internal.l;
import p104ee.j;
import p139g7.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"HardwareIds"})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f15732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f15733b;

    public a(d connector, j fpdiConnector) {
        l.g(connector, "connector");
        l.g(fpdiConnector, "fpdiConnector");
        this.f15732a = connector;
        this.f15733b = fpdiConnector;
        ADIInterface.Companion companion = ADIInterface.f43113a;
        l.g(companion, "<this>");
        String absolutePath = connector.b().getAbsolutePath();
        H1.a.n(companion.ADISetProvisioningPath(absolutePath));
        H1.a.n(companion.ADILoadLibraryWithPath(absolutePath));
        H1.a.n(companion.ADISetProvisioningPath(absolutePath));
        byte[] bArrA = connector.a();
        H1.a.n(companion.ADISetAndroidID(bArrA, bArrA.length));
        FootHillPublic.Companion companion2 = FootHillPublic.INSTANCE;
        l.g(companion2, "<this>");
        byte[] bArrA2 = connector.a();
        String absolutePath2 = connector.b().getAbsolutePath();
        H1.a.n(companion2.FairPlaySetAndroidID(bArrA2, bArrA2.length));
        l.d(absolutePath2);
        H1.a.n(companion2.FairPlayLoadLibraryWithPath(absolutePath2));
        KDInterfacePublic.Companion companion3 = KDInterfacePublic.f43124a;
        l.g(companion3, "<this>");
        byte[] bArrA3 = connector.a();
        H1.a.n(companion3.KDSetAndroidID(bArrA3, bArrA3.length));
        l.g(FPDIInterface.f43123a, "<this>");
    }
}
