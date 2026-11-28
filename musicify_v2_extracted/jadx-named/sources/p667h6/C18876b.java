package p667h6;

import java.util.regex.Pattern;
import kotlin.jvm.internal.AbstractC19983n;
import p721jk.C19602w;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: h6.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18876b extends AbstractC19983n implements InterfaceC21222a<C19602w> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18877c f60618a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18876b(C18877c c18877c) {
        super(0);
        this.f60618a = c18877c;
    }

    @Override // p803oi.InterfaceC21222a
    public final C19602w invoke() {
        String strM26022d = this.f60618a.f60624f.m26022d("Content-Type");
        if (strM26022d == null) {
            return null;
        }
        Pattern pattern = C19602w.f63065e;
        return C19602w.a.m26063b(strM26022d);
    }
}
