package p312p1;

import android.content.Context;
import kotlin.jvm.internal.n;
import p308oi.l;
import p506z0.Q;
import p506z0.S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class G extends n implements l<S, Q> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f67797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H f67798b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(Context context, H h3) {
        super(1);
        this.f67797a = context;
        this.f67798b = h3;
    }

    @Override // p308oi.l
    public final Q invoke(S s10) {
        Context context = this.f67797a;
        Context applicationContext = context.getApplicationContext();
        H h3 = this.f67798b;
        applicationContext.registerComponentCallbacks(h3);
        return new F(context, h3);
    }
}
