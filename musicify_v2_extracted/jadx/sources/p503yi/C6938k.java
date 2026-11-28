package p503yi;

import Ei.n0;
import Ki.C1633f;
import p130fj.q;
import p308oi.l;
import p426uj.AbstractC6333z;

/* JADX INFO: renamed from: yi.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6938k implements l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C6938k f85752b = new C6938k(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C6938k f85753c = new C6938k(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f85754a;

    public /* synthetic */ C6938k(int i10) {
        this.f85754a = i10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f85754a) {
            case 0:
                Class cls = (Class) obj;
                kotlin.jvm.internal.l.d(cls);
                return C1633f.b(cls);
            default:
                q qVar = m0.f85768a;
                AbstractC6333z type = ((n0) obj).getType();
                kotlin.jvm.internal.l.f(type, "getType(...)");
                return m0.d(type);
        }
    }
}
