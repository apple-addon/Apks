package U5;

import android.os.Bundle;
import androidx.fragment.app.ActivityC2871t;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.collection.mediaapi.fragment.StartCollabUpsellFragment;
import com.apple.android.music.library.fragments.LibraryDetailsPageFragment;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.profiles2.ArtistFragment;
import com.apple.android.music.social.lightidentity.JoinSocialSessionModel;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.Objects;
import kotlin.Unit;
import p024b0.G0;
import p024b0.U0;
import p506z0.C0;
import p506z0.InterfaceC6996r0;
import p507z1.C7015c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class V implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f22121b;

    public /* synthetic */ V(Object obj, int i10) {
        this.f22120a = i10;
        this.f22121b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005d  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        ActivityC2871t activity;
        Object obj2 = this.f22121b;
        switch (this.f22120a) {
            case 0:
                String str = (String) obj2;
                p295o5.a _connection = (p295o5.a) obj;
                kotlin.jvm.internal.l.g(_connection, "_connection");
                p295o5.c cVarJ0 = _connection.J0("DELETE FROM worktag WHERE work_spec_id=?");
                try {
                    cVarJ0.J(1, str);
                    cVarJ0.H0();
                    return Unit.f62964a;
                } finally {
                    cVarJ0.close();
                }
            case 1:
                p447w1.L clearAndSetSemantics = (p447w1.L) obj;
                kotlin.jvm.internal.l.g(clearAndSetSemantics, "$this$clearAndSetSemantics");
                p445vi.l<Object>[] lVarArr = p447w1.H.f80111a;
                clearAndSetSemantics.d(p447w1.D.f80051B, Bd.c.l((C7015c) obj2));
                return Unit.f62964a;
            case 2:
                E1.L l = (E1.L) obj;
                String str2 = l.f3071a.f86347b;
                U0 u9 = (U0) obj2;
                C7015c c7015c = u9.f34399j;
                if (!kotlin.jvm.internal.l.c(str2, c7015c != null ? c7015c.f86347b : null)) {
                    u9.f34400k.setValue(G0.None);
                    C0 c10 = u9.f34408t;
                    if (((Boolean) c10.getValue()).booleanValue()) {
                        c10.setValue(Boolean.FALSE);
                    } else {
                        u9.f34407s.setValue(Boolean.FALSE);
                    }
                }
                long j10 = p507z1.W.f86327b;
                u9.f(j10);
                u9.e(j10);
                u9.f34409u.invoke(l);
                u9.f34391b.invalidate();
                return Unit.f62964a;
            case 3:
                ((InterfaceC6996r0) obj2).f(((Integer) obj).intValue());
                return Unit.f62964a;
            case 4:
                p359r9.j jVar = (p359r9.j) obj;
                String str3 = StartCollabUpsellFragment.f39027h;
                Objects.toString(jVar);
                String str4 = jVar.f74890b;
                StartCollabUpsellFragment startCollabUpsellFragment = (StartCollabUpsellFragment) obj2;
                if (str4 != null && str4.length() > 0) {
                    JoinSocialSessionModel.INSTANCE.getClass();
                    String str5 = JoinSocialSessionModel.KEY_UPSELL_API_RESULT;
                    Bundle arguments = startCollabUpsellFragment.getArguments();
                    kotlin.jvm.internal.l.d(arguments);
                    arguments.putString("collab_url", jVar.f74890b);
                    Long l10 = jVar.f74893e;
                    kotlin.jvm.internal.l.d(l10);
                    arguments.putLong("collab_new_PID", l10.longValue());
                    arguments.putBoolean("query_collaboration_data", false);
                    Unit unit = Unit.f62964a;
                    p221k8.V.d(arguments, startCollabUpsellFragment, str5);
                }
                ExtensionsKt.w(startCollabUpsellFragment);
                return Unit.f62964a;
            case 5:
                ((RecyclerView) obj2).S();
                return Unit.f62964a;
            case 6:
                Oa.d selectedSort = (Oa.d) obj;
                kotlin.jvm.internal.l.g(selectedSort, "selectedSort");
                LibraryDetailsPageFragment libraryDetailsPageFragment = (LibraryDetailsPageFragment) obj2;
                libraryDetailsPageFragment.y1(selectedSort.getPosition());
                if (libraryDetailsPageFragment.getActivity() != null) {
                    libraryDetailsPageFragment.getActivity().invalidateOptionsMenu();
                }
                libraryDetailsPageFragment.x1();
                return Unit.f62964a;
            case 7:
                MediaEntity it = (MediaEntity) obj;
                int i10 = ArtistFragment.f47871f;
                kotlin.jvm.internal.l.g(it, "it");
                ArtistFragment artistFragment = (ArtistFragment) obj2;
                if (!artistFragment.isFragmentFinishing() && (activity = artistFragment.getActivity()) != null) {
                    com.apple.android.music.profiles2.c cVar = artistFragment.y1().toggleArtistFavorite();
                    if (kotlin.jvm.internal.l.c(cVar, com.apple.android.music.profiles2.c.b.f47948a)) {
                        if (A.b.g()) {
                            Qb.a.f15781a.getClass();
                            if (Qb.a.h()) {
                                com.apple.android.music.common.r.u0(activity);
                            } else {
                                artistFragment.showContextualUpsell(it);
                            }
                        } else {
                            artistFragment.showContextualUpsell(it);
                        }
                    } else if (kotlin.jvm.internal.l.c(cVar, com.apple.android.music.profiles2.c.C0558c.f47949a)) {
                        com.apple.android.music.metrics.b.A(activity, it, null);
                    } else if (kotlin.jvm.internal.l.c(cVar, com.apple.android.music.profiles2.c.d.f47950a)) {
                        com.apple.android.music.metrics.b.S(activity, it, null);
                    } else if (!kotlin.jvm.internal.l.c(cVar, com.apple.android.music.profiles2.c.a.f47947a)) {
                        throw new p020ai.n();
                    }
                }
                return Unit.f62964a;
            default:
                V0.M graphicsLayer = (V0.M) obj;
                kotlin.jvm.internal.l.g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.F(((p397t7.b) ((p308oi.a) obj2).invoke()).f76110a);
                return Unit.f62964a;
        }
    }
}
