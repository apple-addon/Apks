package p424U5;

import ai.C8537n;
import android.os.Bundle;
import androidx.fragment.app.ActivityC9033t;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.collection.mediaapi.fragment.StartCollabUpsellFragment;
import com.apple.android.music.common.C11931r;
import com.apple.android.music.library.fragments.LibraryDetailsPageFragment;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.profiles2.ArtistFragment;
import com.apple.android.music.profiles2.InterfaceC14153c;
import com.apple.android.music.social.lightidentity.JoinSocialSessionModel;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p035Bd.C0354c;
import p089E1.C0952L;
import p304Oa.EnumC4427d;
import p347Qb.C4777a;
import p438V0.InterfaceC6967M;
import p558b0.C9641U0;
import p558b0.EnumC9600G0;
import p731k8.C19754V;
import p790o5.InterfaceC21050a;
import p790o5.InterfaceC21052c;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p850r9.C22940j;
import p880t7.C23292b;
import p921w1.C24245D;
import p921w1.C24249H;
import p921w1.InterfaceC24253L;
import p984z0.C25512C0;
import p984z0.InterfaceC25617r0;
import p985z1.C25664W;
import p985z1.C25672c;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: U5.V */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6637V implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f22403a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f22404b;

    public /* synthetic */ C6637V(Object obj, int i10) {
        this.f22403a = i10;
        this.f22404b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005d  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        ActivityC9033t activity;
        Object obj2 = this.f22404b;
        switch (this.f22403a) {
            case 0:
                String str = (String) obj2;
                InterfaceC21050a _connection = (InterfaceC21050a) obj;
                C19981l.m26525g(_connection, "_connection");
                InterfaceC21052c interfaceC21052cMo24558J0 = _connection.mo24558J0("DELETE FROM worktag WHERE work_spec_id=?");
                try {
                    interfaceC21052cMo24558J0.mo13840J(1, str);
                    interfaceC21052cMo24558J0.mo13839H0();
                    return Unit.f64582a;
                } finally {
                    interfaceC21052cMo24558J0.close();
                }
            case 1:
                InterfaceC24253L clearAndSetSemantics = (InterfaceC24253L) obj;
                C19981l.m26525g(clearAndSetSemantics, "$this$clearAndSetSemantics");
                InterfaceC23823l<Object>[] interfaceC23823lArr = C24249H.f81936a;
                clearAndSetSemantics.mo11527d(C24245D.f81874B, C0354c.m568l((C25672c) obj2));
                return Unit.f64582a;
            case 2:
                C0952L c0952l = (C0952L) obj;
                String str2 = c0952l.f3074a.f88265b;
                C9641U0 c9641u0 = (C9641U0) obj2;
                C25672c c25672c = c9641u0.f34926j;
                if (!C19981l.m26521c(str2, c25672c != null ? c25672c.f88265b : null)) {
                    c9641u0.f34927k.setValue(EnumC9600G0.None);
                    C25512C0 c25512c0 = c9641u0.f34936t;
                    if (((Boolean) c25512c0.getValue()).booleanValue()) {
                        c25512c0.setValue(Boolean.FALSE);
                    } else {
                        c9641u0.f34935s.setValue(Boolean.FALSE);
                    }
                }
                long j10 = C25664W.f88245b;
                c9641u0.m14006f(j10);
                c9641u0.m14005e(j10);
                c9641u0.f34937u.invoke(c0952l);
                c9641u0.f34918b.invalidate();
                return Unit.f64582a;
            case 3:
                ((InterfaceC25617r0) obj2).mo31949f(((Integer) obj).intValue());
                return Unit.f64582a;
            case 4:
                C22940j c22940j = (C22940j) obj;
                String str3 = StartCollabUpsellFragment.f40203h;
                Objects.toString(c22940j);
                String str4 = c22940j.f76612b;
                StartCollabUpsellFragment startCollabUpsellFragment = (StartCollabUpsellFragment) obj2;
                if (str4 != null && str4.length() > 0) {
                    JoinSocialSessionModel.INSTANCE.getClass();
                    String str5 = JoinSocialSessionModel.KEY_UPSELL_API_RESULT;
                    Bundle arguments = startCollabUpsellFragment.getArguments();
                    C19981l.m26522d(arguments);
                    arguments.putString("collab_url", c22940j.f76612b);
                    Long l = c22940j.f76615e;
                    C19981l.m26522d(l);
                    arguments.putLong("collab_new_PID", l.longValue());
                    arguments.putBoolean("query_collaboration_data", false);
                    Unit unit = Unit.f64582a;
                    C19754V.m26291d(arguments, startCollabUpsellFragment, str5);
                }
                ExtensionsKt.m19317w(startCollabUpsellFragment);
                return Unit.f64582a;
            case 5:
                ((RecyclerView) obj2).m13457S();
                return Unit.f64582a;
            case 6:
                EnumC4427d selectedSort = (EnumC4427d) obj;
                C19981l.m26525g(selectedSort, "selectedSort");
                LibraryDetailsPageFragment libraryDetailsPageFragment = (LibraryDetailsPageFragment) obj2;
                libraryDetailsPageFragment.m16526y1(selectedSort.getPosition());
                if (libraryDetailsPageFragment.getActivity() != null) {
                    libraryDetailsPageFragment.getActivity().invalidateOptionsMenu();
                }
                libraryDetailsPageFragment.mo16493x1();
                return Unit.f64582a;
            case 7:
                MediaEntity it = (MediaEntity) obj;
                int i10 = ArtistFragment.f49161f;
                C19981l.m26525g(it, "it");
                ArtistFragment artistFragment = (ArtistFragment) obj2;
                if (!artistFragment.isFragmentFinishing() && (activity = artistFragment.getActivity()) != null) {
                    InterfaceC14153c interfaceC14153c = artistFragment.m17638y1().toggleArtistFavorite();
                    if (C19981l.m26521c(interfaceC14153c, InterfaceC14153c.b.f49238a)) {
                        if (C0001b.m7g()) {
                            C4777a.f15977a.getClass();
                            if (C4777a.m7054h()) {
                                C11931r.m16059u0(activity);
                            } else {
                                artistFragment.showContextualUpsell(it);
                            }
                        } else {
                            artistFragment.showContextualUpsell(it);
                        }
                    } else if (C19981l.m26521c(interfaceC14153c, InterfaceC14153c.c.f49239a)) {
                        EnumC13331b.m16894A(activity, it, null);
                    } else if (C19981l.m26521c(interfaceC14153c, InterfaceC14153c.d.f49240a)) {
                        EnumC13331b.m16912S(activity, it, null);
                    } else if (!C19981l.m26521c(interfaceC14153c, InterfaceC14153c.a.f49237a)) {
                        throw new C8537n();
                    }
                }
                return Unit.f64582a;
            default:
                InterfaceC6967M graphicsLayer = (InterfaceC6967M) obj;
                C19981l.m26525g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.mo9340F(((C23292b) ((InterfaceC21222a) obj2).invoke()).f77855a);
                return Unit.f64582a;
        }
    }
}
