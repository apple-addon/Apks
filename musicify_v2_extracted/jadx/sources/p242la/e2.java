package p242la;

import Rb.A;
import X.K;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p308oi.r;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e2 implements r<K, Integer, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Relationship f63928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ A f63929b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k2 f63930c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List<MediaEntity> f63931d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f63932e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f63933f;

    /* JADX WARN: Multi-variable type inference failed */
    public e2(Relationship relationship, A a10, k2 k2Var, List<? extends MediaEntity> list, int i10, int i11) {
        this.f63928a = relationship;
        this.f63929b = a10;
        this.f63930c = k2Var;
        this.f63931d = list;
        this.f63932e = i10;
        this.f63933f = i11;
    }

    @Override // p308oi.r
    public final Unit invoke(K k10, Integer num, InterfaceC6988n interfaceC6988n, Integer num2) {
        K HorizontalPager = k10;
        int iIntValue = num.intValue();
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        num2.intValue();
        l.g(HorizontalPager, "$this$HorizontalPager");
        Relationship relationship = this.f63928a;
        k2 k2Var = this.f63930c;
        if (relationship == null || iIntValue != 0) {
            interfaceC6988n2.P(-478835812);
            int i10 = iIntValue - this.f63932e;
            int i11 = this.f63933f;
            String str = k2Var.f64047j;
            f2.f(this.f63931d, i10 * i11, i11, str, k2Var.f64044g, k2Var.f64045h, interfaceC6988n2, 0);
            interfaceC6988n2.J();
        } else {
            interfaceC6988n2.P(-479343840);
            f2.d(this.f63928a, this.f63929b, k2Var.f64040c, k2Var.f64041d, k2Var.f64042e, k2Var.f64043f, interfaceC6988n2, 0);
            interfaceC6988n2.J();
        }
        return Unit.f62964a;
    }
}
