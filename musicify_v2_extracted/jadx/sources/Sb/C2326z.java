package Sb;

import com.apple.mediaservices.amsuikit.pageview.sheets.ServiceProductViewKt;
import kotlin.Unit;

/* JADX INFO: renamed from: Sb.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2326z implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f20592b;

    public /* synthetic */ C2326z(int i10, p308oi.a aVar) {
        this.f20591a = i10;
        this.f20592b = aVar;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f20591a) {
            case 0:
                this.f20592b.invoke();
                return Unit.f62964a;
            default:
                return ServiceProductViewKt.ServiceProductView$lambda$8$lambda$7$lambda$6(this.f20592b);
        }
    }
}
