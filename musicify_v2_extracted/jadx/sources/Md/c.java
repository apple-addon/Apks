package Md;

import Hd.j;
import Hd.l;
import Hd.y;
import Id.m;
import Nd.q;
import java.util.concurrent.Executor;
import java.util.logging.Logger;
import javax.inject.Inject;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c implements e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Logger f12445f = Logger.getLogger(y.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f12446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f12447b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Id.e f12448c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Od.d f12449d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Pd.b f12450e;

    @Inject
    public c(Executor executor, Id.e eVar, q qVar, Od.d dVar, Pd.b bVar) {
        this.f12447b = executor;
        this.f12448c = eVar;
        this.f12446a = qVar;
        this.f12449d = dVar;
        this.f12450e = bVar;
    }

    @Override // Md.e
    public final void a(final l lVar, final j jVar, final Ed.j jVar2) {
        this.f12447b.execute(new Runnable() { // from class: Md.a
            @Override // java.lang.Runnable
            public final void run() {
                final l lVar2 = lVar;
                String str = lVar2.f6273a;
                Ed.j jVar3 = jVar2;
                j jVar4 = jVar;
                final c cVar = this.f12438a;
                cVar.getClass();
                Logger logger = c.f12445f;
                try {
                    m mVarV = cVar.f12448c.v(str);
                    if (mVarV != null) {
                        final j jVarA = mVarV.a(jVar4);
                        cVar.f12450e.b(new Pd.b.a() { // from class: Md.b
                            @Override // Pd.b.a
                            public final Object d() {
                                c cVar2 = cVar;
                                Od.d dVar = cVar2.f12449d;
                                l lVar3 = lVar2;
                                dVar.u0(lVar3, jVarA);
                                cVar2.f12446a.b(lVar3, 1);
                                return null;
                            }
                        });
                        jVar3.b(null);
                    } else {
                        String str2 = "Transport backend '" + str + "' is not registered";
                        logger.warning(str2);
                        jVar3.b(new IllegalArgumentException(str2));
                    }
                } catch (Exception e10) {
                    logger.warning("Error scheduling event " + e10.getMessage());
                    jVar3.b(e10);
                }
            }
        });
    }
}
