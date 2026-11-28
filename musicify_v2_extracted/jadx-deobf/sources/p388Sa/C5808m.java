package p388Sa;

import java.time.format.DateTimeFormatter;
import java.util.Locale;
import kotlin.Unit;
import p803oi.InterfaceC21222a;
import p920w0.InterfaceC23999T2;

/* JADX INFO: renamed from: Sa.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C5808m implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19546a;

    public /* synthetic */ C5808m(int i10) {
        this.f19546a = i10;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f19546a) {
            case 0:
                return Unit.f64582a;
            case 1:
                return Unit.f64582a;
            case 2:
                return DateTimeFormatter.ofPattern("yyyy", Locale.getDefault());
            default:
                return InterfaceC23999T2.a.f80387a;
        }
    }
}
