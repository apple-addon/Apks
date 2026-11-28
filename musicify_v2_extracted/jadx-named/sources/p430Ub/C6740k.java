package p430Ub;

import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p150H.InterfaceC1817m;
import p294O0.InterfaceC4280i;
import p558b0.C9615L0;
import p803oi.InterfaceC21239r;
import p984z0.InterfaceC25604n;
import p985z1.C25672c;

/* JADX INFO: renamed from: Ub.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6740k implements InterfaceC21239r<InterfaceC1817m, C25672c, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC4280i f22866a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f22867b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Map<String, C9615L0> f22868c;

    public C6740k(InterfaceC4280i interfaceC4280i, int i10, Map<String, C9615L0> map) {
        this.f22866a = interfaceC4280i;
        this.f22867b = i10;
        this.f22868c = map;
    }

    @Override // p803oi.InterfaceC21239r
    public final Unit invoke(InterfaceC1817m interfaceC1817m, C25672c c25672c, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC1817m AnimatedContent = interfaceC1817m;
        C25672c word = c25672c;
        int iIntValue = num.intValue();
        C19981l.m26525g(AnimatedContent, "$this$AnimatedContent");
        C19981l.m26525g(word, "word");
        int i10 = iIntValue & 112;
        C6745p.m9054e(this.f22866a, word, this.f22867b, null, 0L, 0, 0, this.f22868c, interfaceC25604n, i10, 120);
        return Unit.f64582a;
    }
}
