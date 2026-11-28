package Y5;

import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class u extends kotlin.jvm.internal.n implements p308oi.l<b.AbstractC0289b, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<b.AbstractC0289b.C0290b, Unit> f26783a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(p308oi.l lVar) {
        super(1);
        this.f26783a = lVar;
    }

    @Override // p308oi.l
    public final Unit invoke(b.AbstractC0289b abstractC0289b) {
        b.AbstractC0289b abstractC0289b2 = abstractC0289b;
        if (!(abstractC0289b2 instanceof b.AbstractC0289b.c) && !(abstractC0289b2 instanceof b.AbstractC0289b.d)) {
            if (abstractC0289b2 instanceof b.AbstractC0289b.C0290b) {
                p308oi.l<b.AbstractC0289b.C0290b, Unit> lVar = this.f26783a;
                if (lVar != null) {
                    lVar.invoke((b.AbstractC0289b.C0290b) abstractC0289b2);
                }
            } else {
                boolean z10 = abstractC0289b2 instanceof b.AbstractC0289b.a;
            }
        }
        return Unit.f62964a;
    }
}
