package Ub;

import H.InterfaceC1175m;
import java.util.Map;
import kotlin.Unit;
import p024b0.L0;
import p506z0.InterfaceC6988n;
import p507z1.C7015c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class k implements p308oi.r<InterfaceC1175m, C7015c, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ O0.i f22577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f22578b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map<String, L0> f22579c;

    public k(O0.i iVar, int i10, Map<String, L0> map) {
        this.f22577a = iVar;
        this.f22578b = i10;
        this.f22579c = map;
    }

    @Override // p308oi.r
    public final Unit invoke(InterfaceC1175m interfaceC1175m, C7015c c7015c, InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC1175m AnimatedContent = interfaceC1175m;
        C7015c word = c7015c;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(AnimatedContent, "$this$AnimatedContent");
        kotlin.jvm.internal.l.g(word, "word");
        int i10 = iIntValue & 112;
        p.e(this.f22577a, word, this.f22578b, null, 0L, 0, 0, this.f22579c, interfaceC6988n, i10, 120);
        return Unit.f62964a;
    }
}
