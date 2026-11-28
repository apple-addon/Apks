package ae;

import android.content.Context;
import java.util.Iterator;
import java.util.Set;
import ke.AbstractC19926g;
import p144Ge.HandlerC1671f;
import p750le.C20360e;
import p833qe.C22804a;

/* JADX INFO: renamed from: ae.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8503m {

    /* JADX INFO: renamed from: a */
    public static final C22804a f29482a = new C22804a("GoogleSignInCommon", new String[0]);

    /* JADX INFO: renamed from: a */
    public static void m11020a(Context context) {
        C8504n.m11021a(context).m11022b();
        Set set = AbstractC19926g.f64497a;
        synchronized (set) {
        }
        Iterator it = set.iterator();
        if (it.hasNext()) {
            ((AbstractC19926g) it.next()).getClass();
            throw new UnsupportedOperationException();
        }
        synchronized (C20360e.f66044T) {
            try {
                C20360e c20360e = C20360e.f66045U;
                if (c20360e != null) {
                    c20360e.f66056j.incrementAndGet();
                    HandlerC1671f handlerC1671f = c20360e.f66046H;
                    handlerC1671f.sendMessageAtFrontOfQueue(handlerC1671f.obtainMessage(10));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
