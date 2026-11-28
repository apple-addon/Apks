package p275N1;

import java.util.List;
import kotlin.jvm.internal.C19962D;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: N1.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3802a implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C19962D f12813a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f12814b;

    public /* synthetic */ C3802a(C19962D c19962d, int i10) {
        this.f12813a = c19962d;
        this.f12814b = i10;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        List<String> list = C3803b.f12815a;
        C19962D c19962d = this.f12813a;
        int i10 = c19962d.f64585a;
        c19962d.f64585a = i10 + 1;
        return list.get(i10 % this.f12814b);
    }
}
