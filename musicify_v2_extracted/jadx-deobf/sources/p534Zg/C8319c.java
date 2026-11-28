package p534Zg;

import android.os.Build;
import java.io.IOException;
import p187Ig.C2398c;
import p187Ig.InterfaceC2399d;
import p187Ig.InterfaceC2400e;

/* JADX INFO: renamed from: Zg.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8319c implements InterfaceC2399d<C8317a> {

    /* JADX INFO: renamed from: a */
    public static final C8319c f28891a = new C8319c();

    /* JADX INFO: renamed from: b */
    public static final C2398c f28892b = C2398c.m3771a("packageName");

    /* JADX INFO: renamed from: c */
    public static final C2398c f28893c = C2398c.m3771a("versionName");

    /* JADX INFO: renamed from: d */
    public static final C2398c f28894d = C2398c.m3771a("appBuildVersion");

    /* JADX INFO: renamed from: e */
    public static final C2398c f28895e = C2398c.m3771a("deviceManufacturer");

    /* JADX INFO: renamed from: f */
    public static final C2398c f28896f = C2398c.m3771a("currentProcessDetails");

    /* JADX INFO: renamed from: g */
    public static final C2398c f28897g = C2398c.m3771a("appProcessDetails");

    @Override // p187Ig.InterfaceC2396a
    public final void encode(Object obj, InterfaceC2400e interfaceC2400e) throws IOException {
        C8317a c8317a = (C8317a) obj;
        InterfaceC2400e interfaceC2400e2 = interfaceC2400e;
        interfaceC2400e2.mo3775d(f28892b, c8317a.f28883a);
        interfaceC2400e2.mo3775d(f28893c, c8317a.f28884b);
        interfaceC2400e2.mo3775d(f28894d, c8317a.f28885c);
        interfaceC2400e2.mo3775d(f28895e, Build.MANUFACTURER);
        interfaceC2400e2.mo3775d(f28896f, c8317a.f28886d);
        interfaceC2400e2.mo3775d(f28897g, c8317a.f28887e);
    }
}
