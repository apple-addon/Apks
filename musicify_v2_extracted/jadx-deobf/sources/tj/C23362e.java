package tj;

import p035Bd.C0354c;
import p040Bi.C0426q;
import p456Vi.C7274y;
import p903uj.AbstractC23575f;
import p938wj.C24724l;

/* JADX INFO: renamed from: tj.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23362e extends C23360c.i<Object> {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C7274y f78061e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23362e(C23360c c23360c, C0426q c0426q, C7274y c7274y) {
        super(c23360c, c0426q);
        this.f78061e = c7274y;
        if (c23360c == null) {
            C23360c.i.m29666a(0);
            throw null;
        }
        this.f78055d = null;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m29671a(int i10) {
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

    @Override // tj.C23360c.f
    /* JADX INFO: renamed from: c */
    public final C23360c.m<Object> mo29664c(boolean z10) {
        return new C23360c.m<>(new AbstractC23575f.a(C0354c.m568l(C24724l.f84208d)), false);
    }
}
