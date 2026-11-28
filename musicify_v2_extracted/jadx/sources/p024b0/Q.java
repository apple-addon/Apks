package p024b0;

import M0.q;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.apple.mediaservices.amsuikit.pageview.sheets.SendSMSViewKt;
import java.util.List;
import kotlin.Unit;
import p308oi.a;
import p308oi.l;
import p506z0.InterfaceC7000t0;
import p507z1.C7015c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Q implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f34344b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f34345c;

    public /* synthetic */ Q(Object obj, int i10, Object obj2) {
        this.f34343a = i10;
        this.f34344b = obj;
        this.f34345c = obj2;
    }

    @Override // p308oi.a
    public final Object invoke() {
        C7015c c7015c;
        Object obj = this.f34345c;
        Object obj2 = this.f34344b;
        switch (this.f34343a) {
            case 0:
                T1 t9 = (T1) obj2;
                if (t9 != null) {
                    q<l<C3009h1, Unit>> qVar = t9.f34378c;
                    if (qVar.isEmpty()) {
                        c7015c = t9.f34377b;
                    } else {
                        C3009h1 c3009h1 = new C3009h1(t9.f34377b);
                        int size = qVar.size();
                        for (int i10 = 0; i10 < size; i10++) {
                            qVar.get(i10).invoke(c3009h1);
                        }
                        c7015c = c3009h1.f34526b;
                    }
                    t9.f34377b = c7015c;
                    if (c7015c != null) {
                        return c7015c;
                    }
                }
                return (C7015c) obj;
            case 1:
                int i11 = LibraryComposeContentFragment.f44381U;
                LibraryComposeContentFragment libraryComposeContentFragment = (LibraryComposeContentFragment) obj2;
                libraryComposeContentFragment.getLibraryViewModel().commitChangesToLibrarySections((List) obj);
                libraryComposeContentFragment.f();
                return Unit.f62964a;
            default:
                return SendSMSViewKt.SendSMSView$lambda$13$lambda$12((l) obj2, (InterfaceC7000t0) obj);
        }
    }
}
