package K2;

import java.io.File;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class O extends kotlin.jvm.internal.n implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9938a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f9939b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ O(Object obj, int i10) {
        super(0);
        this.f9938a = i10;
        this.f9939b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f9938a) {
            case 0:
                Object obj = P.f9941e;
                File file = (File) this.f9939b;
                synchronized (obj) {
                    P.f9940d.remove(file.getAbsolutePath());
                }
                return Unit.f62964a;
            default:
                ((T0.J) this.f9939b).t2();
                return Unit.f62964a;
        }
    }
}
