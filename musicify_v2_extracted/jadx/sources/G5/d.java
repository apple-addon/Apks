package G5;

import O4.C1808s;
import Qj.C1849y;
import Sb.C2214i5;
import android.os.Bundle;
import androidx.fragment.app.C2853a;
import androidx.fragment.app.G;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.player2.FullScreenVideoActivity;
import com.apple.android.music.player2.FullScreenVideoActivity.c;
import com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment;
import com.apple.android.music.ui.modal.V;
import com.apple.applemediaservices.onboardingkit.PrivacyModalBottomSheetKt;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import kotlin.Unit;
import p033b9.AbstractC3109x;
import p242la.C5382v0;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5029a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5030b;

    public /* synthetic */ d(Object obj, int i10) {
        this.f5029a = i10;
        this.f5030b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.a
    public final Object invoke() throws NoSuchMethodException, ClassNotFoundException {
        int i10 = 2;
        boolean z10 = false;
        Object obj = this.f5030b;
        switch (this.f5029a) {
            case 0:
                Class<?> clsLoadClass = ((g) obj).f5035a.loadClass("androidx.window.extensions.layout.DisplayFoldFeature");
                kotlin.jvm.internal.l.f(clsLoadClass, "loadClass(...)");
                Method method = clsLoadClass.getMethod("getType", new Class[0]);
                Class cls = Integer.TYPE;
                Method method2 = clsLoadClass.getMethod("hasProperty", cls);
                Method method3 = clsLoadClass.getMethod("hasProperties", int[].class);
                kotlin.jvm.internal.l.d(method);
                if (Modifier.isPublic(method.getModifiers()) && D1.c.j(cls, method)) {
                    kotlin.jvm.internal.l.d(method2);
                    if (Modifier.isPublic(method2.getModifiers())) {
                        Class cls2 = Boolean.TYPE;
                        if (D1.c.j(cls2, method2)) {
                            kotlin.jvm.internal.l.d(method3);
                            if (Modifier.isPublic(method3.getModifiers()) && D1.c.j(cls2, method3)) {
                                z10 = true;
                            }
                        }
                    }
                }
                return Boolean.valueOf(z10);
            case 1:
                AbstractC3109x abstractC3109x = (AbstractC3109x) obj;
                String str = (String) abstractC3109x.f35578f.getValue();
                if (str == null) {
                    abstractC3109x.z1();
                } else {
                    String string = abstractC3109x.getString(abstractC3109x.A1());
                    String string2 = abstractC3109x.getString(R.string.t_and_c_disagree);
                    kotlin.jvm.internal.l.f(string2, "getString(...)");
                    V.b bVar = new V.b(string2, new e(abstractC3109x, 4), i10);
                    String string3 = abstractC3109x.getString(R.string.t_and_c_agree);
                    kotlin.jvm.internal.l.f(string3, "getString(...)");
                    abstractC3109x.showAlertDialog(new V(string, str, p042bi.o.t(bVar, new V.b(string3, new f(abstractC3109x, 5), i10)), null, 56));
                }
                return Unit.f62964a;
            case 2:
                HashMap<String, String> map = PlaylistEditCoverFragment.f38841g;
                return (C1808s) obj;
            case 3:
                int i11 = FullScreenVideoActivity.f47214n0;
                return new C1849y(Q0.g(Q0.h(((FullScreenVideoActivity) obj).new c(null)), -1), new FullScreenVideoActivity.d(2, null));
            case 4:
                int i12 = Search2ResultsPagerFragment.f48920u0;
                return new p184ic.a(((Search2ResultsPagerFragment) obj).getActivity());
            case 5:
                return PrivacyModalBottomSheetKt.PrivacyModalBottomSheet$lambda$1$lambda$0((p308oi.a) obj);
            case 6:
                return A.b.e("accept: recommendedFriendsResponseObservable ", ((Throwable) obj).getMessage());
            case 7:
                p308oi.a<Unit> aVar = ((C5382v0) obj).f64199h;
                if (aVar != null) {
                    aVar.invoke();
                }
                return Unit.f62964a;
            case 8:
                return Integer.valueOf(((C2214i5) obj).f20216a.p());
            case 9:
                p308oi.a<Unit> aVar2 = ((p251m0.q) obj).f64751m;
                if (aVar2 != null) {
                    aVar2.invoke();
                }
                return Unit.f62964a;
            case 10:
                p281nc.e eVar = (p281nc.e) obj;
                if (!eVar.getParentFragmentManager().Q()) {
                    com.apple.android.music.widget.charts.a aVar3 = new com.apple.android.music.widget.charts.a();
                    Bundle arguments = eVar.getArguments();
                    aVar3.setArguments(arguments != null ? new Bundle(arguments) : new Bundle());
                    G parentFragmentManager = eVar.getParentFragmentManager();
                    parentFragmentManager.getClass();
                    C2853a c2853a = new C2853a(parentFragmentManager);
                    c2853a.l(eVar);
                    c2853a.d(R.id.appwidget_fragment_container, aVar3, null, 1);
                    c2853a.c(eVar.getTag());
                    c2853a.h(false);
                }
                return Unit.f62964a;
            case 11:
                return Float.valueOf(((p410u0.m) obj).f76383f.a() * 0.5f);
            default:
                ((InterfaceC7000t0) obj).setValue(Boolean.FALSE);
                return Unit.f62964a;
        }
    }
}
