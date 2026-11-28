package Sb;

import com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C1 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19383a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f19384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f19385c;

    public /* synthetic */ C1(int i10, int i11, O0.i iVar) {
        this.f19385c = iVar;
        this.f19384b = i11;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
        Integer num = (Integer) obj2;
        switch (this.f19383a) {
            case 0:
                num.getClass();
                E1.b((O0.i) this.f19385c, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(1), this.f19384b);
                return Unit.f62964a;
            default:
                return UIKitNavigationBar.Render$lambda$5((UIKitNavigationBar) this.f19385c, this.f19384b, interfaceC6988n, num.intValue());
        }
    }

    public /* synthetic */ C1(UIKitNavigationBar uIKitNavigationBar, int i10) {
        this.f19385c = uIKitNavigationBar;
        this.f19384b = i10;
    }
}
