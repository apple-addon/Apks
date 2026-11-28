package p158h6;

import java.util.regex.Pattern;
import jk.w;
import kotlin.jvm.internal.n;
import p308oi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b extends n implements a<w> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f59058a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar) {
        super(0);
        this.f59058a = cVar;
    }

    @Override // p308oi.a
    public final w invoke() {
        String strD = this.f59058a.f59064f.d("Content-Type");
        if (strD == null) {
            return null;
        }
        Pattern pattern = w.f61470e;
        return w.a.b(strD);
    }
}
