package p016ae;

import Ge.f;
import android.content.Context;
import java.util.Iterator;
import java.util.Set;
import p227ke.g;
import p245le.C5400e;
import p343qe.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f29068a = new a("GoogleSignInCommon", new String[0]);

    public static void a(Context context) {
        n.a(context).b();
        Set set = g.f62881a;
        synchronized (set) {
        }
        Iterator it = set.iterator();
        if (it.hasNext()) {
            ((g) it.next()).getClass();
            throw new UnsupportedOperationException();
        }
        synchronized (C5400e.f64401T) {
            try {
                C5400e c5400e = C5400e.f64402U;
                if (c5400e != null) {
                    c5400e.f64413j.incrementAndGet();
                    f fVar = c5400e.f64403H;
                    fVar.sendMessageAtFrontOfQueue(fVar.obtainMessage(10));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
