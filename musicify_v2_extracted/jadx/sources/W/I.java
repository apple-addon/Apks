package W;

import com.apple.mediaservices.amsuikit.pageview.PageViewKt;
import com.apple.mediaservices.amsuikit.pageview.PageViewState;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class I implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24411a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f24412b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f24413c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f24414d;

    public /* synthetic */ I(int i10, L l, Object obj) {
        this.f24413c = l;
        this.f24412b = i10;
        this.f24414d = obj;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f24411a;
        InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i10) {
            case 0:
                if (interfaceC6988n.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ((L) this.f24413c).h(this.f24412b, this.f24414d, interfaceC6988n, 0);
                } else {
                    interfaceC6988n.I();
                }
                return Unit.f62964a;
            default:
                return PageViewKt.PageViewDialog$lambda$19((PageViewState) this.f24413c, (p308oi.a) this.f24414d, this.f24412b, interfaceC6988n, iIntValue);
        }
    }

    public /* synthetic */ I(PageViewState pageViewState, p308oi.a aVar, int i10) {
        this.f24413c = pageViewState;
        this.f24414d = aVar;
        this.f24412b = i10;
    }
}
