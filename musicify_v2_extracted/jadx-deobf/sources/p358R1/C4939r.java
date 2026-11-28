package p358R1;

import android.os.Parcelable;
import android.util.SparseArray;
import kotlin.jvm.internal.AbstractC19983n;
import p663h1.C18867g;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: R1.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4939r extends AbstractC19983n implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f16623a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f16624b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4939r(Object obj, int i10) {
        super(0);
        this.f16623a = i10;
        this.f16624b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f16623a) {
            case 0:
                SparseArray<Parcelable> sparseArray = new SparseArray<>();
                ((C4940s) this.f16624b).f16625g0.saveHierarchyState(sparseArray);
                return sparseArray;
            default:
                return ((C18867g) this.f16624b).m25103r2();
        }
    }
}
