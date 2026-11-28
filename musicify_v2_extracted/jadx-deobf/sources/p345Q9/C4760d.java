package p345Q9;

import com.apple.android.music.mediaapi.models.anthem.OperationType;
import kotlin.Unit;
import p048C4.C0558f;
import p368Rb.C5068n;
import p567b9.AbstractC9881d0;
import p803oi.InterfaceC21222a;
import p984z0.C25519E1;

/* JADX INFO: renamed from: Q9.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4760d implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15940a;

    public /* synthetic */ C4760d(int i10) {
        this.f15940a = i10;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f15940a) {
            case 0:
                return C0558f.m1093h(Boolean.FALSE);
            case 1:
                C25519E1 c25519e1 = C5068n.f17222a;
                return null;
            case 2:
                throw new IllegalStateException("No default context");
            case 3:
                int i10 = AbstractC9881d0.f36047d;
                return Unit.f64582a;
            default:
                return OperationType._init_$_anonymous_();
        }
    }
}
