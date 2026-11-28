package Vb;

import com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class A implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23707a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f23708b;

    public /* synthetic */ A(int i10, p308oi.a aVar) {
        this.f23707a = i10;
        this.f23708b = aVar;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f23707a) {
            case 0:
                this.f23708b.invoke();
                return Unit.f62964a;
            default:
                return AppleDialogKt.DialogActionButton$lambda$16$lambda$15(this.f23708b);
        }
    }
}
