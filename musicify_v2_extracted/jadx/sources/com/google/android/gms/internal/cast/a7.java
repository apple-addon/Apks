package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a7 implements h7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h7[] f53062a;

    public a7(h7... h7VarArr) {
        this.f53062a = h7VarArr;
    }

    @Override // com.google.android.gms.internal.cast.h7
    public final boolean b(Class cls) {
        for (int i10 = 0; i10 < 2; i10++) {
            if (this.f53062a[i10].b(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.cast.h7
    public final g7 c(Class cls) {
        for (int i10 = 0; i10 < 2; i10++) {
            h7 h7Var = this.f53062a[i10];
            if (h7Var.b(cls)) {
                return h7Var.c(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }
}
