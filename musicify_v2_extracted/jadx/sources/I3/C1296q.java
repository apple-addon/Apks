package I3;

import android.content.Context;
import java.util.HashMap;

/* JADX INFO: renamed from: I3.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1296q implements Tf.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f7122a;

    public /* synthetic */ C1296q(Context context) {
        this.f7122a = context;
    }

    @Override // Tf.r
    public final Object get() {
        V3.g gVar;
        Context context = this.f7122a;
        Uf.l0 l0Var = V3.g.f23387p;
        synchronized (V3.g.class) {
            try {
                if (V3.g.f23393v == null) {
                    Context applicationContext = context == null ? null : context.getApplicationContext();
                    HashMap map = new HashMap(8);
                    map.put(0, 1000000L);
                    map.put(2, Long.valueOf(com.google.android.exoplayer2.C.TIME_UNSET));
                    map.put(3, Long.valueOf(com.google.android.exoplayer2.C.TIME_UNSET));
                    map.put(4, Long.valueOf(com.google.android.exoplayer2.C.TIME_UNSET));
                    map.put(5, Long.valueOf(com.google.android.exoplayer2.C.TIME_UNSET));
                    map.put(10, Long.valueOf(com.google.android.exoplayer2.C.TIME_UNSET));
                    map.put(9, Long.valueOf(com.google.android.exoplayer2.C.TIME_UNSET));
                    map.put(7, Long.valueOf(com.google.android.exoplayer2.C.TIME_UNSET));
                    V3.g.f23393v = new V3.g(applicationContext, map);
                }
                gVar = V3.g.f23393v;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return gVar;
    }
}
