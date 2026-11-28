package p388sj;

import java.util.ArrayList;
import p308oi.a;
import p503yi.e0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f75718a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f75719b;

    public /* synthetic */ g(Object obj, int i10) {
        this.f75718a = i10;
        this.f75719b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f75718a) {
            case 0:
                return (ArrayList) this.f75719b;
            default:
                e0 e0Var = (e0) this.f75719b;
                return e0Var.g(e0Var.f85726a);
        }
    }
}
