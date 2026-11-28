package p174I3;

import android.content.Context;
import com.google.android.exoplayer2.C16311C;
import java.util.HashMap;
import p413Tf.InterfaceC6476r;
import p434Uf.C6809l0;
import p441V3.C7033g;

/* JADX INFO: renamed from: I3.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2238q implements InterfaceC6476r {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f7194a;

    public /* synthetic */ C2238q(Context context) {
        this.f7194a = context;
    }

    @Override // p413Tf.InterfaceC6476r
    public final Object get() {
        C7033g c7033g;
        Context context = this.f7194a;
        C6809l0 c6809l0 = C7033g.f23690p;
        synchronized (C7033g.class) {
            try {
                if (C7033g.f23696v == null) {
                    Context applicationContext = context == null ? null : context.getApplicationContext();
                    HashMap map = new HashMap(8);
                    map.put(0, 1000000L);
                    map.put(2, Long.valueOf(C16311C.TIME_UNSET));
                    map.put(3, Long.valueOf(C16311C.TIME_UNSET));
                    map.put(4, Long.valueOf(C16311C.TIME_UNSET));
                    map.put(5, Long.valueOf(C16311C.TIME_UNSET));
                    map.put(10, Long.valueOf(C16311C.TIME_UNSET));
                    map.put(9, Long.valueOf(C16311C.TIME_UNSET));
                    map.put(7, Long.valueOf(C16311C.TIME_UNSET));
                    C7033g.f23696v = new C7033g(applicationContext, map);
                }
                c7033g = C7033g.f23696v;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c7033g;
    }
}
