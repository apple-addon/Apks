package W;

import com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class J implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24415a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f24416b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f24417c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f24418d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f24419e;

    public /* synthetic */ J(L l, Object obj, int i10, Object obj2, int i11) {
        this.f24417c = l;
        this.f24418d = obj;
        this.f24416b = i10;
        this.f24419e = obj2;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f24415a) {
            case 0:
                ((Integer) obj2).getClass();
                int iM = com.apple.android.music.library3.librarypin.o.m(1);
                L l = (L) this.f24417c;
                int i10 = this.f24416b;
                Object obj3 = this.f24419e;
                K.b(l, this.f24418d, i10, obj3, (InterfaceC6988n) obj, iM);
                return Unit.f62964a;
            default:
                return UIKitNavigationBar.Render$lambda$7((UIKitNavigationBar) this.f24417c, (p506z0.W) this.f24418d, (p308oi.l) this.f24419e, this.f24416b, (InterfaceC6988n) obj, ((Integer) obj2).intValue());
        }
    }

    public /* synthetic */ J(UIKitNavigationBar uIKitNavigationBar, p506z0.W w, p308oi.l lVar, int i10) {
        this.f24417c = uIKitNavigationBar;
        this.f24418d = w;
        this.f24419e = lVar;
        this.f24416b = i10;
    }
}
