package Sb;

import com.apple.mediaservices.amsuikit.pageview.PageViewContents;
import com.apple.mediaservices.amsuikit.pageview.sheets.ServiceMultiPlatterViewKt;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class D1 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f19399b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f19400c;

    public /* synthetic */ D1(int i10, int i11, O0.i iVar) {
        this.f19398a = 0;
        this.f19400c = iVar;
        this.f19399b = i11;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
        Integer num = (Integer) obj2;
        switch (this.f19398a) {
            case 0:
                num.getClass();
                E1.a((O0.i) this.f19400c, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(1), this.f19399b);
                return Unit.f62964a;
            case 1:
                num.intValue();
                Vb.X.b((String) this.f19400c, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(this.f19399b | 1));
                return Unit.f62964a;
            default:
                return ServiceMultiPlatterViewKt.HeaderView$lambda$13((PageViewContents.DisplayPage.ServiceMultiPlatter) this.f19400c, this.f19399b, interfaceC6988n, num.intValue());
        }
    }

    public /* synthetic */ D1(int i10, int i11, Object obj) {
        this.f19398a = i11;
        this.f19400c = obj;
        this.f19399b = i10;
    }
}
