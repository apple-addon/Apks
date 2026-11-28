package O;

import H.C1154b0;
import H.C1155c;
import H.C1182p0;
import H.InterfaceC1183q;
import I.C1251m;
import android.content.Context;
import android.view.LayoutInflater;
import com.apple.android.music.R;
import com.apple.android.music.connect.fragments.ReportConcernFragment;
import com.apple.android.music.settings2.model.InternalDebugSettingsViewModel;
import com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor;
import com.apple.mediaservices.amskit.webcontainers.WebClientContext;
import java.util.LinkedHashMap;
import kotlin.Unit;

/* JADX INFO: renamed from: O.p0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1769p0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14173a;

    public /* synthetic */ C1769p0(int i10) {
        this.f14173a = i10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        int i10 = 0;
        switch (this.f14173a) {
            case 0:
                ((Long) obj).longValue();
                return Unit.f62964a;
            case 1:
                return InternalDebugSettingsViewModel.getPreferenceItems$lambda$6(((Boolean) obj).booleanValue());
            case 2:
                InterfaceC1183q AnimatedContent = (InterfaceC1183q) obj;
                kotlin.jvm.internal.l.g(AnimatedContent, "$this$AnimatedContent");
                I.C c10 = I.D.f6597d;
                H.N0 n0B = C1182p0.e(C1251m.f(640, 0, c10, 2), 2).b(C1182p0.g(C1251m.e(0.2f, 0.0f, null, 6), 0.9f)).b(new H.N0(new H.f1((H.Q0) null, new H.c1(new H.H0(new I.h1(2)), C1251m.e(0.5f, 50.0f, null, 4)), (H.X) null, (H.V0) null, (LinkedHashMap) null, 125)));
                H.P0 p0B = C1182p0.f(C1251m.f(640, 0, c10, 2), 2).b(C1182p0.h(C1251m.e(0.2f, 0.0f, null, 6))).b(new H.P0(new H.f1((H.Q0) null, new H.c1(new H.K0(new Vb.N(i10)), C1251m.e(0.5f, 50.0f, null, 4)), (H.X) null, (H.V0) null, (LinkedHashMap) null, 125)));
                int i11 = C1155c.f5745b;
                return new C1154b0(n0B, p0B);
            case 3:
                ((Integer) obj).getClass();
                int i12 = ReportConcernFragment.f42932c;
                return "CONCERN";
            case 4:
                return WebClientContext.getAccountFromJSAccount$lambda$1((MediaAccountAdaptor) obj);
            case 5:
                Context ctx = (Context) obj;
                kotlin.jvm.internal.l.g(ctx, "ctx");
                return ((p338q8.O0) androidx.databinding.g.d(LayoutInflater.from(ctx), R.layout.bubble_tip_actionable, null, false, androidx.databinding.g.f30585b)).f30564d;
            case 6:
                p258m7.d it = (p258m7.d) obj;
                kotlin.jvm.internal.l.g(it, "it");
                return Integer.valueOf(it.f65131h);
            case 7:
                p447w1.H.n((p447w1.L) obj, 0);
                return Unit.f62964a;
            default:
                D7.p it2 = (D7.p) obj;
                kotlin.jvm.internal.l.g(it2, "it");
                return it2.a();
        }
    }
}
