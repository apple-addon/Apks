package p462wg;

import Gj.A;
import kotlin.jvm.internal.C5267k;
import kotlin.jvm.internal.l;
import p308oi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c extends C5267k implements a<Boolean> {
    @Override // p308oi.a
    public final Boolean invoke() {
        ((i.a) this.receiver).getClass();
        String threadName = i.a.b();
        l.f(threadName, "threadName");
        return Boolean.valueOf(A.F(threadName, "Firebase Background Thread #", false));
    }
}
