package X;

import Nj.C1699g;
import androidx.room.AbstractC2967a;

/* JADX INFO: renamed from: X.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2695w implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f25358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f25359c;

    public /* synthetic */ C2695w(Object obj, int i10, Object obj2) {
        this.f25357a = i10;
        this.f25358b = obj;
        this.f25359c = obj2;
    }

    @Override // p308oi.a
    public final Object invoke() {
        boolean z10;
        switch (this.f25357a) {
            case 0:
                C2677d c2677d = (C2677d) this.f25358b;
                if (c2677d.d()) {
                    C1699g.c((Nj.G) this.f25359c, null, null, new C2698z(c2677d, null), 3);
                    z10 = true;
                } else {
                    z10 = false;
                }
                return Boolean.valueOf(z10);
            default:
                return ((AbstractC2967a.C0400a) this.f25358b).a((String) this.f25359c);
        }
    }
}
