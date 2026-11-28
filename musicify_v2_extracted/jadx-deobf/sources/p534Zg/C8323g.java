package p534Zg;

import com.apple.android.music.figarometrics.events.Event;
import java.io.IOException;
import p187Ig.C2398c;
import p187Ig.InterfaceC2399d;
import p187Ig.InterfaceC2400e;

/* JADX INFO: renamed from: Zg.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8323g implements InterfaceC2399d<C8339w> {

    /* JADX INFO: renamed from: a */
    public static final C8323g f28914a = new C8323g();

    /* JADX INFO: renamed from: b */
    public static final C2398c f28915b = C2398c.m3771a(Event.EVENT_TYPE);

    /* JADX INFO: renamed from: c */
    public static final C2398c f28916c = C2398c.m3771a("sessionData");

    /* JADX INFO: renamed from: d */
    public static final C2398c f28917d = C2398c.m3771a("applicationInfo");

    @Override // p187Ig.InterfaceC2396a
    public final void encode(Object obj, InterfaceC2400e interfaceC2400e) throws IOException {
        C8339w c8339w = (C8339w) obj;
        InterfaceC2400e interfaceC2400e2 = interfaceC2400e;
        interfaceC2400e2.mo3775d(f28915b, c8339w.f28979a);
        interfaceC2400e2.mo3775d(f28916c, c8339w.f28980b);
        interfaceC2400e2.mo3775d(f28917d, c8339w.f28981c);
    }
}
