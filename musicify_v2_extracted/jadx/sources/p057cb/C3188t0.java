package p057cb;

import com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt;
import kotlin.Unit;
import p308oi.a;

/* JADX INFO: renamed from: cb.t0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C3188t0 implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a f37143b;

    public /* synthetic */ C3188t0(int i10, a aVar) {
        this.f37142a = i10;
        this.f37143b = aVar;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f37142a) {
            case 0:
                this.f37143b.invoke();
                return Unit.f62964a;
            default:
                return NavigableModalBottomSheetKt.ModalBottomSheetNavigation$lambda$3$lambda$2(this.f37143b);
        }
    }
}
