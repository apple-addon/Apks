package N1;

import java.util.List;
import kotlin.jvm.internal.D;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ D f12659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f12660b;

    public /* synthetic */ a(D d10, int i10) {
        this.f12659a = d10;
        this.f12660b = i10;
    }

    @Override // p308oi.a
    public final Object invoke() {
        List<String> list = b.f12661a;
        D d10 = this.f12659a;
        int i10 = d10.f62967a;
        d10.f62967a = i10 + 1;
        return list.get(i10 % this.f12660b);
    }
}
