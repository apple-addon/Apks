package p408tj;

import Bd.c;
import Bi.q;
import Vi.C2627y;
import p426uj.AbstractC6314f;
import wj.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends c.i<Object> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C2627y f76315e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(c cVar, q qVar, C2627y c2627y) {
        super(cVar, qVar);
        this.f76315e = c2627y;
        if (cVar == null) {
            c.i.a(0);
            throw null;
        }
        this.f76309d = null;
    }

    public static /* synthetic */ void a(int i10) {
        String str = i10 != 2 ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[i10 != 2 ? 2 : 3];
        if (i10 != 2) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$5";
        } else {
            objArr[0] = "value";
        }
        if (i10 != 2) {
            objArr[1] = "recursionDetected";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$5";
        }
        if (i10 == 2) {
            objArr[2] = "doPostCompute";
        }
        String str2 = String.format(str, objArr);
        if (i10 == 2) {
            throw new IllegalArgumentException(str2);
        }
    }

    @Override // tj.c.f
    public final c.m<Object> c(boolean z10) {
        return new c.m<>(new AbstractC6314f.a(c.l(l.f82364d)), false);
    }
}
