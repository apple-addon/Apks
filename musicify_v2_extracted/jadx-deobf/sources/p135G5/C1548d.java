package p135G5;

import android.os.Bundle;
import androidx.fragment.app.AbstractC8989G;
import androidx.fragment.app.C9008a;
import bi.C10076o;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.p586ui.modal.C15402V;
import com.apple.android.music.player2.FullScreenVideoActivity;
import com.apple.android.music.player2.FullScreenVideoActivity.C13919c;
import com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment;
import com.apple.android.music.widget.charts.C15643a;
import com.apple.applemediaservices.onboardingkit.PrivacyModalBottomSheetKt;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import la.C20292v0;
import nc.C20786e;
import p000A.C0001b;
import p067D1.C0748c;
import p298O4.C4386s;
import p355Qj.C4900y;
import p389Sb.C6072i5;
import p567b9.AbstractC9903x;
import p694ic.C19137a;
import p756m0.C20448q;
import p803oi.InterfaceC21222a;
import p887u0.C23394m;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: G5.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1548d implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5067a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f5068b;

    public /* synthetic */ C1548d(Object obj, int i10) {
        this.f5067a = i10;
        this.f5068b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() throws NoSuchMethodException, ClassNotFoundException {
        int i10 = 2;
        boolean z10 = false;
        Object obj = this.f5068b;
        switch (this.f5067a) {
            case 0:
                Class<?> clsLoadClass = ((C1551g) obj).f5073a.loadClass("androidx.window.extensions.layout.DisplayFoldFeature");
                C19981l.m26524f(clsLoadClass, "loadClass(...)");
                Method method = clsLoadClass.getMethod("getType", new Class[0]);
                Class cls = Integer.TYPE;
                Method method2 = clsLoadClass.getMethod("hasProperty", cls);
                Method method3 = clsLoadClass.getMethod("hasProperties", int[].class);
                C19981l.m26522d(method);
                if (Modifier.isPublic(method.getModifiers()) && C0748c.m1369j(cls, method)) {
                    C19981l.m26522d(method2);
                    if (Modifier.isPublic(method2.getModifiers())) {
                        Class cls2 = Boolean.TYPE;
                        if (C0748c.m1369j(cls2, method2)) {
                            C19981l.m26522d(method3);
                            if (Modifier.isPublic(method3.getModifiers()) && C0748c.m1369j(cls2, method3)) {
                                z10 = true;
                            }
                        }
                    }
                }
                return Boolean.valueOf(z10);
            case 1:
                AbstractC9903x abstractC9903x = (AbstractC9903x) obj;
                String str = (String) abstractC9903x.f36125f.getValue();
                if (str == null) {
                    abstractC9903x.mo14187z1();
                } else {
                    String string = abstractC9903x.getString(abstractC9903x.mo14184A1());
                    String string2 = abstractC9903x.getString(R.string.t_and_c_disagree);
                    C19981l.m26524f(string2, "getString(...)");
                    C15402V.b bVar = new C15402V.b(string2, new C1549e(abstractC9903x, 4), i10);
                    String string3 = abstractC9903x.getString(R.string.t_and_c_agree);
                    C19981l.m26524f(string3, "getString(...)");
                    abstractC9903x.showAlertDialog(new C15402V(string, str, C10076o.m14390t(bVar, new C15402V.b(string3, new C1550f(abstractC9903x, 5), i10)), null, 56));
                }
                return Unit.f64582a;
            case 2:
                HashMap<String, String> map = PlaylistEditCoverFragment.f40012g;
                return (C4386s) obj;
            case 3:
                int i11 = FullScreenVideoActivity.f48494n0;
                return new C4900y(C12947Q0.m16677g(C12947Q0.m16678h(((FullScreenVideoActivity) obj).new C13919c(null)), -1), new FullScreenVideoActivity.C13920d(2, null));
            case 4:
                int i12 = Search2ResultsPagerFragment.f50285u0;
                return new C19137a(((Search2ResultsPagerFragment) obj).getActivity());
            case 5:
                return PrivacyModalBottomSheetKt.PrivacyModalBottomSheet$lambda$1$lambda$0((InterfaceC21222a) obj);
            case 6:
                return C0001b.m5e("accept: recommendedFriendsResponseObservable ", ((Throwable) obj).getMessage());
            case 7:
                InterfaceC21222a<Unit> interfaceC21222a = ((C20292v0) obj).f65837h;
                if (interfaceC21222a != null) {
                    interfaceC21222a.invoke();
                }
                return Unit.f64582a;
            case 8:
                return Integer.valueOf(((C6072i5) obj).f20475a.mo31950p());
            case 9:
                InterfaceC21222a<Unit> interfaceC21222a2 = ((C20448q) obj).f66400m;
                if (interfaceC21222a2 != null) {
                    interfaceC21222a2.invoke();
                }
                return Unit.f64582a;
            case 10:
                C20786e c20786e = (C20786e) obj;
                if (!c20786e.getParentFragmentManager().m12166Q()) {
                    C15643a c15643a = new C15643a();
                    Bundle arguments = c20786e.getArguments();
                    c15643a.setArguments(arguments != null ? new Bundle(arguments) : new Bundle());
                    AbstractC8989G parentFragmentManager = c20786e.getParentFragmentManager();
                    parentFragmentManager.getClass();
                    C9008a c9008a = new C9008a(parentFragmentManager);
                    c9008a.m12301l(c20786e);
                    c9008a.mo12268d(R.id.appwidget_fragment_container, c15643a, null, 1);
                    c9008a.m12267c(c20786e.getTag());
                    c9008a.m12297h(false);
                }
                return Unit.f64582a;
            case 11:
                return Float.valueOf(((C23394m) obj).f78129f.mo31756a() * 0.5f);
            default:
                ((InterfaceC25623t0) obj).setValue(Boolean.FALSE);
                return Unit.f64582a;
        }
    }
}
