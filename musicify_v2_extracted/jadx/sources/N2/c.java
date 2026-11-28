package N2;

import K2.C1578f;
import K2.C1585m;
import K2.InterfaceC1575c;
import K2.InterfaceC1577e;
import K2.P;
import Nj.G;
import android.content.Context;
import java.util.List;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12665a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final L2.b<O2.e> f12666b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l<Context, List<InterfaceC1577e<O2.e>>> f12667c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final G f12668d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f12669e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile O2.c f12670f;

    /* JADX WARN: Multi-variable type inference failed */
    public c(String name, L2.b<O2.e> bVar, l<? super Context, ? extends List<? extends InterfaceC1577e<O2.e>>> lVar, G g10) {
        kotlin.jvm.internal.l.g(name, "name");
        this.f12665a = name;
        this.f12666b = bVar;
        this.f12667c = lVar;
        this.f12668d = g10;
        this.f12669e = new Object();
    }

    public final Object a(Object obj, p445vi.l property) {
        O2.c cVar;
        Context thisRef = (Context) obj;
        kotlin.jvm.internal.l.g(thisRef, "thisRef");
        kotlin.jvm.internal.l.g(property, "property");
        O2.c cVar2 = this.f12670f;
        if (cVar2 != null) {
            return cVar2;
        }
        synchronized (this.f12669e) {
            try {
                if (this.f12670f == null) {
                    Context applicationContext = thisRef.getApplicationContext();
                    InterfaceC1575c aVar = this.f12666b;
                    l<Context, List<InterfaceC1577e<O2.e>>> lVar = this.f12667c;
                    kotlin.jvm.internal.l.f(applicationContext, "applicationContext");
                    List<InterfaceC1577e<O2.e>> migrations = lVar.invoke(applicationContext);
                    G g10 = this.f12668d;
                    b bVar = new b(applicationContext, this);
                    kotlin.jvm.internal.l.g(migrations, "migrations");
                    P p8 = new P(O2.g.f14423a, new O2.d(bVar));
                    if (aVar == null) {
                        aVar = new L2.a();
                    }
                    this.f12670f = new O2.c(new O2.c(new C1585m(p8, Bd.c.l(new C1578f(migrations, null)), aVar, g10)));
                }
                cVar = this.f12670f;
                kotlin.jvm.internal.l.d(cVar);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return cVar;
    }
}
