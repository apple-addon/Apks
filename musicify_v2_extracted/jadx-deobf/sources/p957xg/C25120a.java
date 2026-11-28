package p957xg;

import java.io.IOException;
import p187Ig.C2398c;
import p187Ig.InterfaceC2399d;
import p187Ig.InterfaceC2400e;

/* JADX INFO: renamed from: xg.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25120a implements InterfaceC2399d<AbstractC25131l> {

    /* JADX INFO: renamed from: a */
    public static final C25120a f85704a = new C25120a();

    /* JADX INFO: renamed from: b */
    public static final C2398c f85705b = C2398c.m3771a("rolloutId");

    /* JADX INFO: renamed from: c */
    public static final C2398c f85706c = C2398c.m3771a("parameterKey");

    /* JADX INFO: renamed from: d */
    public static final C2398c f85707d = C2398c.m3771a("parameterValue");

    /* JADX INFO: renamed from: e */
    public static final C2398c f85708e = C2398c.m3771a("variantId");

    /* JADX INFO: renamed from: f */
    public static final C2398c f85709f = C2398c.m3771a("templateVersion");

    @Override // p187Ig.InterfaceC2396a
    public final void encode(Object obj, InterfaceC2400e interfaceC2400e) throws IOException {
        AbstractC25131l abstractC25131l = (AbstractC25131l) obj;
        InterfaceC2400e interfaceC2400e2 = interfaceC2400e;
        interfaceC2400e2.mo3775d(f85705b, abstractC25131l.mo31247d());
        interfaceC2400e2.mo3775d(f85706c, abstractC25131l.mo31245b());
        interfaceC2400e2.mo3775d(f85707d, abstractC25131l.mo31246c());
        interfaceC2400e2.mo3775d(f85708e, abstractC25131l.mo31249f());
        interfaceC2400e2.mo3773b(f85709f, abstractC25131l.mo31248e());
    }
}
