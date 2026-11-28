package Ba;

import K.p1;
import android.os.Handler;
import android.os.Looper;
import com.apple.android.music.R;
import com.apple.android.music.player2.FullScreenVideoActivity;
import com.apple.android.music.player2.FullScreenVideoActivity.k;
import com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment;
import com.apple.android.music.settings2.fragment.SettingsFragment;
import com.apple.android.music.songcredits.SongCreditsEpoxyController;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.Unit;
import p024b0.C2991b1;
import p033b9.AbstractC3109x;
import p233l0.m1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class A implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f983a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f984b;

    public /* synthetic */ A(Object obj, int i10) {
        this.f983a = i10;
        this.f984b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00f9  */
    @Override // p308oi.a
    public final Object invoke() throws NoSuchMethodException, ClassNotFoundException {
        boolean z10;
        Object obj = this.f984b;
        switch (this.f983a) {
            case 0:
                p308oi.l<p252m1.A, Unit> lVar = ((C.d) obj).f1005d;
                if (lVar != null) {
                    lVar.invoke(null);
                }
                return Unit.f62964a;
            case 1:
                G5.g gVar = (G5.g) obj;
                Class<?> clsLoadClass = gVar.f5035a.loadClass("androidx.window.extensions.layout.SupportedWindowFeatures");
                kotlin.jvm.internal.l.f(clsLoadClass, "loadClass(...)");
                Method method = clsLoadClass.getMethod("getDisplayFoldFeatures", new Class[0]);
                Type genericReturnType = method.getGenericReturnType();
                kotlin.jvm.internal.l.e(genericReturnType, "null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
                Type type = ((ParameterizedType) genericReturnType).getActualTypeArguments()[0];
                kotlin.jvm.internal.l.e(type, "null cannot be cast to non-null type java.lang.Class<*>");
                Class cls = (Class) type;
                if (Modifier.isPublic(method.getModifiers()) && method.getReturnType().equals(List.class)) {
                    Class<?> clsLoadClass2 = gVar.f5035a.loadClass("androidx.window.extensions.layout.DisplayFoldFeature");
                    kotlin.jvm.internal.l.f(clsLoadClass2, "loadClass(...)");
                    z10 = cls.equals(clsLoadClass2);
                }
                return Boolean.valueOf(z10);
            case 2:
                return Boolean.valueOf(((p1) obj).f9759a.p() > 0);
            case 3:
                int i10 = AbstractC3109x.f35576j;
                ((AbstractC3109x) obj).x1();
                return Unit.f62964a;
            case 4:
                int i11 = FullScreenVideoActivity.f47214n0;
                return ((FullScreenVideoActivity) obj).new k(new Handler(Looper.getMainLooper()));
            case 5:
                int i12 = Search2ResultsPagerFragment.f48920u0;
                return new p184ic.a(((Search2ResultsPagerFragment) obj).getActivity());
            case 6:
                int i13 = SettingsFragment.f49489Y;
                SettingsFragment settingsFragment = (SettingsFragment) obj;
                M9.p.p(E1.M.g(settingsFragment), R.id.settings_restrictions, null, settingsFragment.f49502d, null, 10);
                return Unit.f62964a;
            case 7:
                ((p308oi.l) obj).invoke(Boolean.FALSE);
                return Unit.f62964a;
            case 8:
                return "unblockProfile failed for profileId=" + ((String) obj);
            case 9:
                return SongCreditsEpoxyController.metric_delegate$lambda$1((SongCreditsEpoxyController) obj);
            default:
                m1 m1Var = ((p251m0.q) obj).f64740a;
                C2991b1 c2991b1 = m1Var.f63326b;
                p270n0.c cVar = p270n0.c.MergeIfPossible;
                p213k0.e eVar = m1Var.f63325a;
                eVar.f61749b.a().b();
                p213k0.a aVar = eVar.f61749b;
                Re.M.g(aVar, 0, aVar.f61730b.length());
                p213k0.e.a(eVar, c2991b1, true, cVar);
                return Unit.f62964a;
        }
    }
}
