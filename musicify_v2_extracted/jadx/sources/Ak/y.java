package Ak;

import java.io.IOException;
import java.lang.reflect.Array;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class y extends z<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z f710a;

    public y(z zVar) {
        this.f710a = zVar;
    }

    @Override // Ak.z
    public final void a(C c10, Object obj) throws IOException {
        if (obj == null) {
            return;
        }
        int length = Array.getLength(obj);
        for (int i10 = 0; i10 < length; i10++) {
            this.f710a.a(c10, Array.get(obj, i10));
        }
    }
}
