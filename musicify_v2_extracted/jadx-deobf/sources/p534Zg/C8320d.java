package p534Zg;

import android.os.Build;
import java.io.IOException;
import p187Ig.C2398c;
import p187Ig.InterfaceC2399d;
import p187Ig.InterfaceC2400e;

/* JADX INFO: renamed from: Zg.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8320d implements InterfaceC2399d<C8318b> {

    /* JADX INFO: renamed from: a */
    public static final C8320d f28898a = new C8320d();

    /* JADX INFO: renamed from: b */
    public static final C2398c f28899b = C2398c.m3771a("appId");

    /* JADX INFO: renamed from: c */
    public static final C2398c f28900c = C2398c.m3771a("deviceModel");

    /* JADX INFO: renamed from: d */
    public static final C2398c f28901d = C2398c.m3771a("sessionSdkVersion");

    /* JADX INFO: renamed from: e */
    public static final C2398c f28902e = C2398c.m3771a("osVersion");

    /* JADX INFO: renamed from: f */
    public static final C2398c f28903f = C2398c.m3771a("logEnvironment");

    /* JADX INFO: renamed from: g */
    public static final C2398c f28904g = C2398c.m3771a("androidAppInfo");

    @Override // p187Ig.InterfaceC2396a
    public final void encode(Object obj, InterfaceC2400e interfaceC2400e) throws IOException {
        C8318b c8318b = (C8318b) obj;
        InterfaceC2400e interfaceC2400e2 = interfaceC2400e;
        interfaceC2400e2.mo3775d(f28899b, c8318b.f28888a);
        interfaceC2400e2.mo3775d(f28900c, Build.MODEL);
        interfaceC2400e2.mo3775d(f28901d, "2.0.9");
        interfaceC2400e2.mo3775d(f28902e, Build.VERSION.RELEASE);
        interfaceC2400e2.mo3775d(f28903f, c8318b.f28889b);
        interfaceC2400e2.mo3775d(f28904g, c8318b.f28890c);
    }
}
