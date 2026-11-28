package Sa;

import S.C2074k;
import android.content.Context;
import com.apple.android.music.common.views.N0;
import com.apple.android.music.common.views.VocalAttenuationControl;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.anthem.Operation;
import com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment;
import com.apple.android.music.settings2.model.InternalDebugSettingsViewModel;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.bindings.Session;
import com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher;
import com.apple.mediaservices.amsuikit.pageview.PageView;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Objects;
import kotlin.Unit;
import p202ja.C5107c;
import p202ja.C5120i0;
import p202ja.C5143u0;

/* JADX INFO: renamed from: Sa.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2151z implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19323a;

    public /* synthetic */ C2151z(int i10) {
        this.f19323a = i10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        int i10 = 8;
        int i11 = 9;
        int i12 = 7;
        switch (this.f19323a) {
            case 0:
                return InternalDebugSettingsViewModel.getPreferenceItems$lambda$21(((Boolean) obj).booleanValue());
            case 1:
                int i13 = VocalAttenuationControl.f42483T;
                Objects.toString((Throwable) obj);
                return Unit.f62964a;
            case 2:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                int i14 = InternalDebugSettingsFragment.f49374l0;
                InternalDebugSettingsFragment.u1().setAlwaysPlayHLS(zBooleanValue);
                return Unit.f62964a;
            case 3:
                return AMSKit._get_fairPlayCoreProvider_$lambda$15((Session) obj);
            case 4:
                return PageView.isSupportedURL$lambda$0((URLPatternMatcher.Type) obj);
            case 5:
                Context context = (Context) obj;
                kotlin.jvm.internal.l.g(context, "context");
                N5.Q q2 = new N5.Q(context, i10);
                LinkedHashSet keysToMigrate = N2.j.f12677a;
                kotlin.jvm.internal.l.g(keysToMigrate, "keysToMigrate");
                N2.i iVar = new N2.i(keysToMigrate, null);
                N2.h hVar = new N2.h(3, null);
                LinkedHashSet keysToMigrate2 = M2.c.f11975a;
                kotlin.jvm.internal.l.g(keysToMigrate2, "keysToMigrate");
                M2.b bVar = new M2.b(q2, keysToMigrate2, iVar, hVar, null, null);
                M2.b bVarA = N2.j.a(context, "preferences");
                M2.b bVarA2 = N2.j.a(context, "foothill");
                M2.b bVarA3 = N2.j.a(context, "storeservices");
                C5107c.f60731a.getClass();
                C5143u0.f60961a.getClass();
                p202ja.r.f60901a.getClass();
                return p042bi.o.t(bVar, bVarA, bVarA2, bVarA3, C5107c.f60740e0, C5120i0.f60854v, C5107c.f60746h0, C5143u0.f60960E, p202ja.r.f60918s);
            default:
                gk.g Json = (gk.g) obj;
                kotlin.jvm.internal.l.g(Json, "$this$Json");
                Json.f58917h = "type";
                Json.f58912c = true;
                ik.e eVar = new ik.e();
                kotlin.jvm.internal.H h3 = kotlin.jvm.internal.G.f62970a;
                p445vi.d kClass = h3.b(Map.class);
                N0 provider = new N0(i12);
                kotlin.jvm.internal.l.g(kClass, "kClass");
                kotlin.jvm.internal.l.g(provider, "provider");
                ik.e.c(eVar, kClass, new ik.a.b(provider));
                ik.b bVar2 = new ik.b(h3.b(MediaEntity.class));
                bVar2.b(new C2074k(i12));
                bVar2.a(eVar);
                ik.b bVar3 = new ik.b(h3.b(Operation.class));
                bVar3.b(new Q9.k(i11));
                bVar3.a(eVar);
                Json.f58920k = eVar.a();
                Json.f58916g = true;
                Json.f58913d = true;
                Json.f58919j = false;
                return Unit.f62964a;
        }
    }

    public /* synthetic */ C2151z(InternalDebugSettingsFragment internalDebugSettingsFragment) {
        this.f19323a = 2;
    }
}
