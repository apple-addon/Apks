package p927w7;

import com.apple.android.music.collection.mediaapi.viewmodel.EnumC11156j;
import kotlin.Unit;
import p408Ta.C6398a0;
import p803oi.InterfaceC21222a;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: w7.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C24372n implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f82347a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC25623t0 f82348b;

    public /* synthetic */ C24372n(InterfaceC25623t0 interfaceC25623t0, int i10) {
        this.f82347a = i10;
        this.f82348b = interfaceC25623t0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f82347a) {
            case 0:
                return Boolean.valueOf(C6398a0.m8658e((EnumC11156j) this.f82348b.getValue()));
            default:
                this.f82348b.setValue(Boolean.TRUE);
                return Unit.f64582a;
        }
    }
}
