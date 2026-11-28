package I;

import android.app.Activity;
import android.content.Context;
import com.apple.mediaservices.amskit.bindings.StringReferenceWrapper;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Z0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6694a;

    public /* synthetic */ Z0(int i10) {
        this.f6694a = i10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f6694a) {
            case 0:
                O1.g gVar = (O1.g) obj;
                return new C1257p(Float.intBitsToFloat((int) (gVar.f14398a >> 32)), Float.intBitsToFloat((int) (4294967295L & gVar.f14398a)));
            case 1:
                Context it = (Context) obj;
                kotlin.jvm.internal.l.g(it, "it");
                if (it instanceof Activity) {
                    return (Activity) it;
                }
                return null;
            case 2:
                return ((StringReferenceWrapper) obj).get();
            default:
                return Unit.f62964a;
        }
    }
}
