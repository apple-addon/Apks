package p935wg;

import java.util.concurrent.atomic.AtomicBoolean;
import p452Ve.AbstractC7201k;
import p452Ve.C7190F;
import p452Ve.C7191a;
import p452Ve.C7202l;
import p544a5.ExecutorC8417i;
import p792o7.C21109n;

/* JADX INFO: renamed from: wg.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C24697a {

    /* JADX INFO: renamed from: a */
    public static final ExecutorC8417i f84174a = new ExecutorC8417i();

    /* JADX INFO: renamed from: a */
    public static C7190F m30702a(AbstractC7201k abstractC7201k, AbstractC7201k abstractC7201k2) {
        C7191a c7191a = new C7191a();
        C7202l c7202l = new C7202l(c7191a.f24504a);
        C21109n c21109n = new C21109n(new AtomicBoolean(false), c7202l, c7191a);
        ExecutorC8417i executorC8417i = f84174a;
        abstractC7201k.mo9669i(executorC8417i, c21109n);
        abstractC7201k2.mo9669i(executorC8417i, c21109n);
        return c7202l.f24506a;
    }
}
