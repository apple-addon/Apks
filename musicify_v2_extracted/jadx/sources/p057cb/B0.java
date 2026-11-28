package p057cb;

import com.apple.mediaservices.amsuikit.pageview.sheets.ErrorViewKt;
import kotlin.Unit;
import p308oi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class B0 implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a f36672b;

    public /* synthetic */ B0(int i10, a aVar) {
        this.f36671a = i10;
        this.f36672b = aVar;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f36671a) {
            case 0:
                this.f36672b.invoke();
                return Unit.f62964a;
            default:
                return ErrorViewKt.ErrorView$lambda$2$lambda$1$lambda$0(this.f36672b);
        }
    }
}
