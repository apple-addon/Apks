package la;

import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p368Rb.C5046A;
import p477X.InterfaceC7523K;
import p803oi.InterfaceC21239r;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: la.e2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C20234e2 implements InterfaceC21239r<InterfaceC7523K, Integer, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Relationship f65563a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C5046A f65564b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C20258k2 f65565c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ List<MediaEntity> f65566d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f65567e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f65568f;

    /* JADX WARN: Multi-variable type inference failed */
    public C20234e2(Relationship relationship, C5046A c5046a, C20258k2 c20258k2, List<? extends MediaEntity> list, int i10, int i11) {
        this.f65563a = relationship;
        this.f65564b = c5046a;
        this.f65565c = c20258k2;
        this.f65566d = list;
        this.f65567e = i10;
        this.f65568f = i11;
    }

    @Override // p803oi.InterfaceC21239r
    public final Unit invoke(InterfaceC7523K interfaceC7523K, Integer num, InterfaceC25604n interfaceC25604n, Integer num2) {
        InterfaceC7523K HorizontalPager = interfaceC7523K;
        int iIntValue = num.intValue();
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        num2.intValue();
        C19981l.m26525g(HorizontalPager, "$this$HorizontalPager");
        Relationship relationship = this.f65563a;
        C20258k2 c20258k2 = this.f65565c;
        if (relationship == null || iIntValue != 0) {
            interfaceC25604n2.mo31810P(-478835812);
            int i10 = iIntValue - this.f65567e;
            int i11 = this.f65568f;
            String str = c20258k2.f65684j;
            C20238f2.m26750f(this.f65566d, i10 * i11, i11, str, c20258k2.f65681g, c20258k2.f65682h, interfaceC25604n2, 0);
            interfaceC25604n2.mo31804J();
        } else {
            interfaceC25604n2.mo31810P(-479343840);
            C20238f2.m26748d(this.f65563a, this.f65564b, c20258k2.f65677c, c20258k2.f65678d, c20258k2.f65679e, c20258k2.f65680f, interfaceC25604n2, 0);
            interfaceC25604n2.mo31804J();
        }
        return Unit.f64582a;
    }
}
