package Q9;

import com.apple.android.music.mediaapi.models.anthem.OperationType;
import kotlin.Unit;
import p033b9.d0;
import p506z0.E1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15744a;

    public /* synthetic */ d(int i10) {
        this.f15744a = i10;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f15744a) {
            case 0:
                return C4.f.h(Boolean.FALSE);
            case 1:
                E1 e10 = Rb.n.f17006a;
                return null;
            case 2:
                throw new IllegalStateException("No default context");
            case 3:
                int i10 = d0.f35500d;
                return Unit.f62964a;
            default:
                return OperationType._init_$_anonymous_();
        }
    }
}
