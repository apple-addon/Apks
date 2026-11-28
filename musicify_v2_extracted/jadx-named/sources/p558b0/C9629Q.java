package p558b0;

import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.apple.mediaservices.amsuikit.pageview.sheets.SendSMSViewKt;
import java.util.List;
import kotlin.Unit;
import p253M0.C3584q;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p984z0.InterfaceC25623t0;
import p985z1.C25672c;

/* JADX INFO: renamed from: b0.Q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C9629Q implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f34870a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f34871b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f34872c;

    public /* synthetic */ C9629Q(Object obj, int i10, Object obj2) {
        this.f34870a = i10;
        this.f34871b = obj;
        this.f34872c = obj2;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        C25672c c25672c;
        Object obj = this.f34872c;
        Object obj2 = this.f34871b;
        switch (this.f34870a) {
            case 0:
                C9639T1 c9639t1 = (C9639T1) obj2;
                if (c9639t1 != null) {
                    C3584q<InterfaceC21233l<C9685h1, Unit>> c3584q = c9639t1.f34905c;
                    if (c3584q.isEmpty()) {
                        c25672c = c9639t1.f34904b;
                    } else {
                        C9685h1 c9685h1 = new C9685h1(c9639t1.f34904b);
                        int size = c3584q.size();
                        for (int i10 = 0; i10 < size; i10++) {
                            c3584q.get(i10).invoke(c9685h1);
                        }
                        c25672c = c9685h1.f35055b;
                    }
                    c9639t1.f34904b = c25672c;
                    if (c25672c != null) {
                        return c25672c;
                    }
                }
                return (C25672c) obj;
            case 1:
                int i11 = LibraryComposeContentFragment.f45610U;
                LibraryComposeContentFragment libraryComposeContentFragment = (LibraryComposeContentFragment) obj2;
                libraryComposeContentFragment.getLibraryViewModel().commitChangesToLibrarySections((List) obj);
                libraryComposeContentFragment.m16577f();
                return Unit.f64582a;
            default:
                return SendSMSViewKt.SendSMSView$lambda$13$lambda$12((InterfaceC21233l) obj2, (InterfaceC25623t0) obj);
        }
    }
}
