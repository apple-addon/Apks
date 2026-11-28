package I;

import F7.C1127f;
import F7.C1128g;
import K.C1541j0;
import Sb.C2263p5;
import X0.c;
import Y0.e;
import Y0.g;
import android.view.View;
import androidx.lifecycle.CoroutineLiveData;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.connect.fragments.ReportConcernFragment;
import com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.replayinapp.ReplayInAppFragment;
import com.apple.android.music.search2.RecentlySearchedFragment;
import com.apple.android.music.search2.RecentlySearchedViewModel;
import com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment;
import com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse;
import com.apple.android.music.ui.modal.C4086a;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p446w0.C6472p1;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: I.t0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1265t0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6859b;

    public /* synthetic */ C1265t0(Object obj, int i10) {
        this.f6858a = i10;
        this.f6859b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r8v26, types: [com.apple.android.music.search2.RecentlySearchedEpoxyController] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        View view;
        ?? arrayList = 0;
        Object obj2 = this.f6859b;
        switch (this.f6858a) {
            case 0:
                Long l = (Long) obj;
                l.longValue();
                return ((p308oi.l) obj2).invoke(l);
            case 1:
                m1.y0.a.k((m1.y0.a) obj, (p252m1.y0) obj2, 0, 0);
                return Unit.f62964a;
            case 2:
                ((CoroutineLiveData) obj2).setValue(obj);
                return Unit.f62964a;
            case 3:
                FamilyMemberDetailsResponse it = (FamilyMemberDetailsResponse) obj;
                int i10 = IcloudMemberInviteOptionsFragment.f43438f;
                kotlin.jvm.internal.l.g(it, "it");
                IcloudMemberInviteOptionsFragment icloudMemberInviteOptionsFragment = (IcloudMemberInviteOptionsFragment) obj2;
                icloudMemberInviteOptionsFragment.t1().refreshFamilyMemberDetails();
                icloudMemberInviteOptionsFragment.finish();
                return Unit.f62964a;
            case 4:
                String[] strArr = (String[]) obj;
                if (strArr != null && strArr.length != 0) {
                    ((InterfaceC7000t0) obj2).setValue(p042bi.n.m0(strArr));
                }
                return Unit.f62964a;
            case 5:
                int i11 = ReportConcernFragment.f42932c;
                com.apple.android.music.common.U0 u9 = ((com.apple.android.music.common.T0) obj).f40702a;
                ReportConcernFragment reportConcernFragment = (ReportConcernFragment) obj2;
                if (u9 == com.apple.android.music.common.U0.SUCCESS) {
                    reportConcernFragment.showAlertDialog(new C4086a(reportConcernFragment.getString(R.string.report_concern_submitted_confirmation_status), null, new C1127f(reportConcernFragment, 8)));
                } else if (u9 != com.apple.android.music.common.U0.LOADING) {
                    reportConcernFragment.showAlertDialog(new C4086a(reportConcernFragment.getString(R.string.network_error_title), reportConcernFragment.getString(R.string.share_lyrics_general_error), new C1128g(reportConcernFragment, 3)));
                }
                return Unit.f62964a;
            case 6:
                int i12 = RecentlySearchedFragment.f49053m0;
                RecentlySearchedViewModel.a aVar = (RecentlySearchedViewModel.a) ((com.apple.android.music.common.T0) obj).f40704c;
                List<? extends MediaEntity> list = aVar != null ? aVar.f49066a : null;
                RecentlySearchedFragment recentlySearchedFragment = (RecentlySearchedFragment) obj2;
                if (recentlySearchedFragment.isAddMusicToPlaylistMode()) {
                    if (list != null) {
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj3 : list) {
                            if (recentlySearchedFragment.f49059k0.contains(Integer.valueOf(((MediaEntity) obj3).getContentType()))) {
                                arrayList2.add(obj3);
                            }
                        }
                        list = arrayList2;
                    } else {
                        list = null;
                    }
                }
                if (recentlySearchedFragment.canLoadContent()) {
                    arrayList = list;
                } else if (list != null) {
                    arrayList = new ArrayList();
                    for (Object obj4 : list) {
                        if (kotlin.jvm.internal.l.c(((MediaEntity) obj4).getIsFromLibrary(), Boolean.TRUE)) {
                            arrayList.add(obj4);
                        }
                    }
                }
                ?? r10 = recentlySearchedFragment.f49055g0;
                if (r10 != 0) {
                    r10.setData(arrayList);
                }
                if (!recentlySearchedFragment.isFragmentFinishing() && (view = recentlySearchedFragment.getView()) != null) {
                    view.post(new A3.b(recentlySearchedFragment, 4));
                }
                return Unit.f62964a;
            case 7:
                String id2 = (String) obj;
                kotlin.jvm.internal.l.g(id2, "id");
                int i13 = SocialProfileFollowRequestsFragment.f50059b;
                ((SocialProfileFollowRequestsFragment) obj2).r1().decline(id2);
                return Unit.f62964a;
            case 8:
                S0.f drawWithCache = (S0.f) obj;
                kotlin.jvm.internal.l.g(drawWithCache, "$this$drawWithCache");
                final long jB = (((long) p347qi.a.b(Float.intBitsToFloat((int) (drawWithCache.f18920a.c() & 4294967295L)))) & 4294967295L) | (((long) p347qi.a.b(Float.intBitsToFloat((int) (drawWithCache.f18920a.c() >> 32)))) << 32);
                final Y0.e eVar = (Y0.e) obj2;
                return drawWithCache.d(new p308oi.l() { // from class: la.n0
                    @Override // p308oi.l
                    public final Object invoke(Object obj5) {
                        c onDrawWithContent = (c) obj5;
                        l.g(onDrawWithContent, "$this$onDrawWithContent");
                        C2263p5 c2263p5 = new C2263p5(onDrawWithContent, 6);
                        long j10 = jB;
                        e eVar2 = eVar;
                        onDrawWithContent.h1(j10, eVar2, c2263p5);
                        g.a(onDrawWithContent, eVar2);
                        return Unit.f62964a;
                    }
                });
            case 9:
                ((C6472p1) obj2).e(((Long) obj).longValue());
                return Unit.f62964a;
            default:
                File assetFile = (File) obj;
                int i14 = ReplayInAppFragment.f48404e;
                kotlin.jvm.internal.l.g(assetFile, "assetFile");
                ReplayInAppFragment replayInAppFragment = (ReplayInAppFragment) obj2;
                replayInAppFragment.dismissAlertDialog();
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                replayInAppFragment.showModalBottomSheet(com.apple.android.music.replayinapp.q.a(AppleMusicApplication.a.a(), assetFile, new C1541j0(replayInAppFragment, 2, assetFile)));
                return Unit.f62964a;
        }
    }
}
