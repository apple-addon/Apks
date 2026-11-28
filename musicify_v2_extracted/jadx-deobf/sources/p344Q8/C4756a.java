package p344Q8;

import android.annotation.SuppressLint;
import com.apple.android.music.foothill.javanative.ADIInterface;
import com.apple.android.music.foothill.javanative.FPDIInterface;
import com.apple.android.music.foothill.javanative.FootHillPublic;
import com.apple.android.music.foothill.javanative.KDInterfacePublic;
import ee.C18289j;
import kotlin.jvm.internal.C19981l;
import p152H1.C1865a;
import p655g7.C18686d;

/* JADX INFO: renamed from: Q8.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"HardwareIds"})
public final class C4756a {

    /* JADX INFO: renamed from: a */
    public final C18686d f15928a;

    /* JADX INFO: renamed from: b */
    public final C18289j f15929b;

    public C4756a(C18686d connector, C18289j fpdiConnector) {
        C19981l.m26525g(connector, "connector");
        C19981l.m26525g(fpdiConnector, "fpdiConnector");
        this.f15928a = connector;
        this.f15929b = fpdiConnector;
        ADIInterface.Companion companion = ADIInterface.f44327a;
        C19981l.m26525g(companion, "<this>");
        String absolutePath = connector.m24819b().getAbsolutePath();
        C1865a.m3098n(companion.ADISetProvisioningPath(absolutePath));
        C1865a.m3098n(companion.ADILoadLibraryWithPath(absolutePath));
        C1865a.m3098n(companion.ADISetProvisioningPath(absolutePath));
        byte[] bArrM24818a = connector.m24818a();
        C1865a.m3098n(companion.ADISetAndroidID(bArrM24818a, bArrM24818a.length));
        FootHillPublic.Companion companion2 = FootHillPublic.INSTANCE;
        C19981l.m26525g(companion2, "<this>");
        byte[] bArrM24818a2 = connector.m24818a();
        String absolutePath2 = connector.m24819b().getAbsolutePath();
        C1865a.m3098n(companion2.FairPlaySetAndroidID(bArrM24818a2, bArrM24818a2.length));
        C19981l.m26522d(absolutePath2);
        C1865a.m3098n(companion2.FairPlayLoadLibraryWithPath(absolutePath2));
        KDInterfacePublic.Companion companion3 = KDInterfacePublic.f44338a;
        C19981l.m26525g(companion3, "<this>");
        byte[] bArrM24818a3 = connector.m24818a();
        C1865a.m3098n(companion3.KDSetAndroidID(bArrM24818a3, bArrM24818a3.length));
        C19981l.m26525g(FPDIInterface.f44337a, "<this>");
    }
}
