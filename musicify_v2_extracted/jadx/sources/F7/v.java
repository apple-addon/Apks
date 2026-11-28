package F7;

import Qj.y0;
import W.r0;
import android.content.Context;
import com.apple.android.music.library2.C3655m;
import com.apple.android.music.library2.LibraryTabbedContentFragment;
import com.apple.android.music.social.viewmodel.SocialProfileViewModel;
import kotlin.Unit;
import p331q0.C5765j;
import p506z0.C0;
import p506z0.C6994q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class v implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4022b;

    public /* synthetic */ v(Object obj, int i10) {
        this.f4021a = i10;
        this.f4022b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        y0 y0Var;
        Object value;
        Object obj = this.f4022b;
        switch (this.f4021a) {
            case 0:
                x xVar = (x) obj;
                do {
                    y0Var = xVar.f4033h;
                    value = y0Var.getValue();
                } while (!y0Var.compareAndSet(value, B7.i.a((B7.i) value, null, null, null, null, false, false, 31)));
                return Unit.f62964a;
            case 1:
                String str = ((O4.E) obj).f14619n;
                if (str != null) {
                    return new Gj.n(str);
                }
                return null;
            case 2:
                r0 r0Var = (r0) obj;
                return Float.valueOf(r0Var.f24569M.e() - r0Var.f24569M.a());
            case 3:
                int i10 = LibraryTabbedContentFragment.f44138W;
                LibraryTabbedContentFragment libraryTabbedContentFragment = (LibraryTabbedContentFragment) obj;
                Context contextRequireContext = libraryTabbedContentFragment.requireContext();
                kotlin.jvm.internal.l.f(contextRequireContext, "requireContext(...)");
                androidx.lifecycle.C viewLifecycleOwner = libraryTabbedContentFragment.getViewLifecycleOwner();
                kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                return new C3655m(contextRequireContext, viewLifecycleOwner, libraryTabbedContentFragment.getLibraryViewModel());
            case 4:
                return F9.j.c("reload(): failed resolving handle=", ((SocialProfileViewModel) obj).handle, " to a profileId");
            case 5:
                ((p251m0.q) obj).d();
                return Unit.f62964a;
            case 6:
                C5765j c5765j = (C5765j) obj;
                T value2 = c5765j.f69209i.getValue();
                if (value2 != 0) {
                    return value2;
                }
                float fA = c5765j.f69207g.a();
                boolean zIsNaN = Float.isNaN(fA);
                C0 c10 = c5765j.f69205e;
                if (zIsNaN) {
                    return c10.getValue();
                }
                T value3 = c10.getValue();
                p331q0.J jB = c5765j.b();
                float fC = jB.c(value3);
                if (fC != fA && !Float.isNaN(fC)) {
                    if (fC < fA) {
                        Object objA = jB.a(fA, true);
                        if (objA != null) {
                            return objA;
                        }
                    } else {
                        Object objA2 = jB.a(fA, false);
                        if (objA2 != null) {
                            return objA2;
                        }
                    }
                }
                return value3;
            default:
                return ((C6994q) obj).V();
        }
    }
}
