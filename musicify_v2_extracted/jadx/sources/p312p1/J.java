package p312p1;

import android.content.Context;
import kotlin.jvm.internal.n;
import p308oi.l;
import p506z0.Q;
import p506z0.S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class J extends n implements l<S, Q> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f67808a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ K f67809b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(Context context, K k10) {
        super(1);
        this.f67808a = context;
        this.f67809b = k10;
    }

    @Override // p308oi.l
    public final Q invoke(S s10) {
        Context context = this.f67808a;
        Context applicationContext = context.getApplicationContext();
        K k10 = this.f67809b;
        applicationContext.registerComponentCallbacks(k10);
        return new I(context, k10);
    }
}
