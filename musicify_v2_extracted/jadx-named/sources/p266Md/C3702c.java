package p266Md;

import java.util.concurrent.Executor;
import java.util.logging.Logger;
import javax.inject.Inject;
import p101Ed.InterfaceC1068j;
import p163Hd.C1947j;
import p163Hd.C1949l;
import p163Hd.C1962y;
import p184Id.InterfaceC2373e;
import p184Id.InterfaceC2381m;
import p286Nd.InterfaceC3987q;
import p307Od.InterfaceC4473d;
import p328Pd.InterfaceC4612b;

/* JADX INFO: renamed from: Md.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C3702c implements InterfaceC3704e {

    /* JADX INFO: renamed from: f */
    public static final Logger f12597f = Logger.getLogger(C1962y.class.getName());

    /* JADX INFO: renamed from: a */
    public final InterfaceC3987q f12598a;

    /* JADX INFO: renamed from: b */
    public final Executor f12599b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC2373e f12600c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC4473d f12601d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC4612b f12602e;

    @Inject
    public C3702c(Executor executor, InterfaceC2373e interfaceC2373e, InterfaceC3987q interfaceC3987q, InterfaceC4473d interfaceC4473d, InterfaceC4612b interfaceC4612b) {
        this.f12599b = executor;
        this.f12600c = interfaceC2373e;
        this.f12598a = interfaceC3987q;
        this.f12601d = interfaceC4473d;
        this.f12602e = interfaceC4612b;
    }

    @Override // p266Md.InterfaceC3704e
    /* JADX INFO: renamed from: a */
    public final void mo5724a(final C1949l c1949l, final C1947j c1947j, final InterfaceC1068j interfaceC1068j) {
        this.f12599b.execute(new Runnable() { // from class: Md.a
            @Override // java.lang.Runnable
            public final void run() {
                final C1949l c1949l2 = c1949l;
                String str = c1949l2.f6327a;
                InterfaceC1068j interfaceC1068j2 = interfaceC1068j;
                C1947j c1947j2 = c1947j;
                final C3702c c3702c = this.f12590a;
                c3702c.getClass();
                Logger logger = C3702c.f12597f;
                try {
                    InterfaceC2381m interfaceC2381mMo3744v = c3702c.f12600c.mo3744v(str);
                    if (interfaceC2381mMo3744v != null) {
                        final C1947j c1947jMo2435a = interfaceC2381mMo3744v.mo2435a(c1947j2);
                        c3702c.f12602e.mo6819b(new InterfaceC4612b.a() { // from class: Md.b
                            @Override // p328Pd.InterfaceC4612b.a
                            /* JADX INFO: renamed from: d */
                            public final Object mo4207d() {
                                C3702c c3702c2 = c3702c;
                                InterfaceC4473d interfaceC4473d = c3702c2.f12601d;
                                C1949l c1949l3 = c1949l2;
                                interfaceC4473d.mo6815u0(c1949l3, c1947jMo2435a);
                                c3702c2.f12598a.mo6066b(c1949l3, 1);
                                return null;
                            }
                        });
                        interfaceC1068j2.mo1210b(null);
                    } else {
                        String str2 = "Transport backend '" + str + "' is not registered";
                        logger.warning(str2);
                        interfaceC1068j2.mo1210b(new IllegalArgumentException(str2));
                    }
                } catch (Exception e10) {
                    logger.warning("Error scheduling event " + e10.getMessage());
                    interfaceC1068j2.mo1210b(e10);
                }
            }
        });
    }
}
