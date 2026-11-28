package J4;

import C3.C1004w;
import android.content.Context;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class M0 implements C1004w.a, p316p5.c.InterfaceC0799c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f8183a;

    public /* synthetic */ M0(Object obj) {
        this.f8183a = obj;
    }

    @Override // p316p5.c.InterfaceC0799c
    public p316p5.c a(p5.c.b bVar) {
        Context context = (Context) this.f8183a;
        p5.c.a callback = bVar.f68100c;
        kotlin.jvm.internal.l.g(callback, "callback");
        String str = bVar.f68099b;
        if (str == null || str.length() == 0) {
            throw new IllegalArgumentException("Must set a non-null database name to a configuration that uses the no backup directory.");
        }
        return new p335q5.e(context, str, callback, true, true);
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((z3.F.c) obj).onCues(((m4) this.f8183a).f8813r.f872a);
    }
}
