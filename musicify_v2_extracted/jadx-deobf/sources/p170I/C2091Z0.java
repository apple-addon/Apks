package p170I;

import android.app.Activity;
import android.content.Context;
import com.apple.mediaservices.amskit.bindings.StringReferenceWrapper;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p295O1.C4293g;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: I.Z0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2091Z0 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6759a;

    public /* synthetic */ C2091Z0(int i10) {
        this.f6759a = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f6759a) {
            case 0:
                C4293g c4293g = (C4293g) obj;
                return new C2137p(Float.intBitsToFloat((int) (c4293g.f14581a >> 32)), Float.intBitsToFloat((int) (4294967295L & c4293g.f14581a)));
            case 1:
                Context it = (Context) obj;
                C19981l.m26525g(it, "it");
                if (it instanceof Activity) {
                    return (Activity) it;
                }
                return null;
            case 2:
                return ((StringReferenceWrapper) obj).get();
            default:
                return Unit.f64582a;
        }
    }
}
