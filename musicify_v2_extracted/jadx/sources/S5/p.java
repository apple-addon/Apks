package S5;

import android.content.Context;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f19141a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i<Boolean> f19142b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f19143c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i<Q5.f> f19144d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i<Boolean> f19145e;

    public p() {
        throw null;
    }

    public p(Context context, V5.c cVar) {
        Context applicationContext = context.getApplicationContext();
        kotlin.jvm.internal.l.f(applicationContext, "getApplicationContext(...)");
        a aVar = new a(applicationContext, cVar);
        Context applicationContext2 = context.getApplicationContext();
        kotlin.jvm.internal.l.f(applicationContext2, "getApplicationContext(...)");
        c cVar2 = new c(applicationContext2, cVar);
        Context applicationContext3 = context.getApplicationContext();
        kotlin.jvm.internal.l.f(applicationContext3, "getApplicationContext(...)");
        int i10 = m.f19139a;
        l lVar = new l(applicationContext3, cVar);
        Context applicationContext4 = context.getApplicationContext();
        kotlin.jvm.internal.l.f(applicationContext4, "getApplicationContext(...)");
        n nVar = new n(applicationContext4, cVar);
        this.f19141a = context;
        this.f19142b = aVar;
        this.f19143c = cVar2;
        this.f19144d = lVar;
        this.f19145e = nVar;
    }
}
