package p116F7;

import android.content.Context;
import androidx.lifecycle.InterfaceC9131C;
import com.apple.android.music.library2.C12863m;
import com.apple.android.music.library2.LibraryTabbedContentFragment;
import com.apple.android.music.social.viewmodel.SocialProfileViewModel;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p029B7.C0264i;
import p118F9.C1364j;
import p149Gj.C1723n;
import p298O4.C4348E;
import p355Qj.C4901y0;
import p457W.C7349r0;
import p756m0.C20448q;
import p803oi.InterfaceC21222a;
import p822q0.C21807j;
import p822q0.InterfaceC21747J;
import p984z0.C25512C0;
import p984z0.C25613q;

/* JADX INFO: renamed from: F7.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1339v implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4034a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f4035b;

    public /* synthetic */ C1339v(Object obj, int i10) {
        this.f4034a = i10;
        this.f4035b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        C4901y0 c4901y0;
        Object value;
        Object obj = this.f4035b;
        switch (this.f4034a) {
            case 0:
                C1341x c1341x = (C1341x) obj;
                do {
                    c4901y0 = c1341x.f4046h;
                    value = c4901y0.getValue();
                } while (!c4901y0.compareAndSet(value, C0264i.m520a((C0264i) value, null, null, null, null, false, false, 31)));
                return Unit.f64582a;
            case 1:
                String str = ((C4348E) obj).f14806n;
                if (str != null) {
                    return new C1723n(str);
                }
                return null;
            case 2:
                C7349r0 c7349r0 = (C7349r0) obj;
                return Float.valueOf(c7349r0.f24890M.mo8778e() - c7349r0.f24890M.mo8774a());
            case 3:
                int i10 = LibraryTabbedContentFragment.f45366W;
                LibraryTabbedContentFragment libraryTabbedContentFragment = (LibraryTabbedContentFragment) obj;
                Context contextRequireContext = libraryTabbedContentFragment.requireContext();
                C19981l.m26524f(contextRequireContext, "requireContext(...)");
                InterfaceC9131C viewLifecycleOwner = libraryTabbedContentFragment.getViewLifecycleOwner();
                C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                return new C12863m(contextRequireContext, viewLifecycleOwner, libraryTabbedContentFragment.getLibraryViewModel());
            case 4:
                return C1364j.m2297c("reload(): failed resolving handle=", ((SocialProfileViewModel) obj).handle, " to a profileId");
            case 5:
                ((C20448q) obj).m26964d();
                return Unit.f64582a;
            case 6:
                C21807j c21807j = (C21807j) obj;
                T value2 = c21807j.f70909i.getValue();
                if (value2 != 0) {
                    return value2;
                }
                float fMo31756a = c21807j.f70907g.mo31756a();
                boolean zIsNaN = Float.isNaN(fMo31756a);
                C25512C0 c25512c0 = c21807j.f70905e;
                if (zIsNaN) {
                    return c25512c0.getValue();
                }
                T value3 = c25512c0.getValue();
                InterfaceC21747J interfaceC21747JM28491b = c21807j.m28491b();
                float fMo28466c = interfaceC21747JM28491b.mo28466c(value3);
                if (fMo28466c != fMo31756a && !Float.isNaN(fMo28466c)) {
                    if (fMo28466c < fMo31756a) {
                        Object objMo28464a = interfaceC21747JM28491b.mo28464a(fMo31756a, true);
                        if (objMo28464a != null) {
                            return objMo28464a;
                        }
                    } else {
                        Object objMo28464a2 = interfaceC21747JM28491b.mo28464a(fMo31756a, false);
                        if (objMo28464a2 != null) {
                            return objMo28464a2;
                        }
                    }
                }
                return value3;
            default:
                return ((C25613q) obj).m31914V();
        }
    }
}
