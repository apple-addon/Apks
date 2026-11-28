package R1;

import android.os.Parcelable;
import android.util.SparseArray;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r extends kotlin.jvm.internal.n implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f16423b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r(Object obj, int i10) {
        super(0);
        this.f16422a = i10;
        this.f16423b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f16422a) {
            case 0:
                SparseArray<Parcelable> sparseArray = new SparseArray<>();
                ((s) this.f16423b).f16424g0.saveHierarchyState(sparseArray);
                return sparseArray;
            default:
                return ((p154h1.g) this.f16423b).r2();
        }
    }
}
