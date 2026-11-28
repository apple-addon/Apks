package p032Ba;

import android.os.Handler;
import android.os.Looper;
import com.apple.android.music.R;
import com.apple.android.music.player2.FullScreenVideoActivity;
import com.apple.android.music.player2.FullScreenVideoActivity.C13927k;
import com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment;
import com.apple.android.music.settings2.fragment.SettingsFragment;
import com.apple.android.music.songcredits.SongCreditsEpoxyController;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p135G5.C1551g;
import p212K.C3039p1;
import p262M9.C3671p;
import p371Re.C5173M;
import p558b0.C9664b1;
import p567b9.AbstractC9903x;
import p694ic.C19137a;
import p723k0.C19631a;
import p723k0.C19635e;
import p740l0.C20085m1;
import p756m0.C20448q;
import p757m1.InterfaceC20458A;
import p769n0.EnumC20716c;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Ba.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0278A implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f965a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f966b;

    public /* synthetic */ C0278A(Object obj, int i10) {
        this.f965a = i10;
        this.f966b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00f9  */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() throws NoSuchMethodException, ClassNotFoundException {
        boolean z10;
        Object obj = this.f966b;
        switch (this.f965a) {
            case 0:
                InterfaceC21233l<InterfaceC20458A, Unit> interfaceC21233l = ((C0280C.d) obj).f987d;
                if (interfaceC21233l != null) {
                    interfaceC21233l.invoke(null);
                }
                return Unit.f64582a;
            case 1:
                C1551g c1551g = (C1551g) obj;
                Class<?> clsLoadClass = c1551g.f5073a.loadClass("androidx.window.extensions.layout.SupportedWindowFeatures");
                C19981l.m26524f(clsLoadClass, "loadClass(...)");
                Method method = clsLoadClass.getMethod("getDisplayFoldFeatures", new Class[0]);
                Type genericReturnType = method.getGenericReturnType();
                C19981l.m26523e(genericReturnType, "null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
                Type type = ((ParameterizedType) genericReturnType).getActualTypeArguments()[0];
                C19981l.m26523e(type, "null cannot be cast to non-null type java.lang.Class<*>");
                Class cls = (Class) type;
                if (Modifier.isPublic(method.getModifiers()) && method.getReturnType().equals(List.class)) {
                    Class<?> clsLoadClass2 = c1551g.f5073a.loadClass("androidx.window.extensions.layout.DisplayFoldFeature");
                    C19981l.m26524f(clsLoadClass2, "loadClass(...)");
                    z10 = cls.equals(clsLoadClass2);
                }
                return Boolean.valueOf(z10);
            case 2:
                return Boolean.valueOf(((C3039p1) obj).f9871a.mo31950p() > 0);
            case 3:
                int i10 = AbstractC9903x.f36123j;
                ((AbstractC9903x) obj).m14180x1();
                return Unit.f64582a;
            case 4:
                int i11 = FullScreenVideoActivity.f48494n0;
                return ((FullScreenVideoActivity) obj).new C13927k(new Handler(Looper.getMainLooper()));
            case 5:
                int i12 = Search2ResultsPagerFragment.f50285u0;
                return new C19137a(((Search2ResultsPagerFragment) obj).getActivity());
            case 6:
                int i13 = SettingsFragment.f50859Y;
                SettingsFragment settingsFragment = (SettingsFragment) obj;
                C3671p.m5699p(C0953M.m1666g(settingsFragment), R.id.settings_restrictions, null, settingsFragment.f50872d, null, 10);
                return Unit.f64582a;
            case 7:
                ((InterfaceC21233l) obj).invoke(Boolean.FALSE);
                return Unit.f64582a;
            case 8:
                return "unblockProfile failed for profileId=" + ((String) obj);
            case 9:
                return SongCreditsEpoxyController.metric_delegate$lambda$1((SongCreditsEpoxyController) obj);
            default:
                C20085m1 c20085m1 = ((C20448q) obj).f66388a;
                C9664b1 c9664b1 = c20085m1.f64949b;
                EnumC20716c enumC20716c = EnumC20716c.MergeIfPossible;
                C19635e c19635e = c20085m1.f64948a;
                c19635e.f63351b.m26195a().m26636b();
                C19631a c19631a = c19635e.f63351b;
                C5173M.m7514g(c19631a, 0, c19631a.f63332b.length());
                C19635e.m26201a(c19635e, c9664b1, true, enumC20716c);
                return Unit.f64582a;
        }
    }
}
