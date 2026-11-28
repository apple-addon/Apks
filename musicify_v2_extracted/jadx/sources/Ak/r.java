package Ak;

import androidx.paging.C2932e;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r extends kotlin.jvm.internal.n implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f684b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r(Object obj, int i10) {
        super(1);
        this.f683a = i10;
        this.f684b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f683a) {
            case 0:
                ((InterfaceC0950d) this.f684b).cancel();
                break;
            default:
                ((C2932e) this.f684b).f32711b.a(null);
                break;
        }
        return Unit.f62964a;
    }
}
