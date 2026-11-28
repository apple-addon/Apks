package com.google.android.gms.internal.cast;

import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.w6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4534w6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4510t6 f53357a;

    public C4534w6(C4510t6 c4510t6) {
        Charset charset = Q6.f52973a;
        this.f53357a = c4510t6;
        c4510t6.f53349c = this;
    }

    public final void a(int i10, Object obj, r7 r7Var) throws IOException {
        AbstractC4431j6 abstractC4431j6 = (AbstractC4431j6) obj;
        C4510t6 c4510t6 = this.f53357a;
        c4510t6.e(i10, 2);
        c4510t6.p(abstractC4431j6.d(r7Var));
        r7Var.f(abstractC4431j6, this);
    }
}
