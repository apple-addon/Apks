package p170I;

import android.view.View;
import androidx.lifecycle.CoroutineLiveData;
import bi.C10075n;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.connect.fragments.ReportConcernFragment;
import com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.p586ui.modal.C15412a;
import com.apple.android.music.replayinapp.C14524q;
import com.apple.android.music.replayinapp.ReplayInAppFragment;
import com.apple.android.music.search2.RecentlySearchedFragment;
import com.apple.android.music.search2.RecentlySearchedViewModel;
import com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment;
import com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p003A3.RunnableC0047b;
import p116F7.C1323f;
import p116F7.C1324g;
import p212K.C3020j0;
import p378S0.C5656f;
import p389Sb.C6121p5;
import p478X0.InterfaceC7566c;
import p498Y0.C7880e;
import p498Y0.C7882g;
import p757m1.AbstractC20556y0;
import p803oi.InterfaceC21233l;
import p837qi.C22829a;
import p920w0.C24167p1;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: I.t0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2150t0 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6923a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f6924b;

    public /* synthetic */ C2150t0(Object obj, int i10) {
        this.f6923a = i10;
        this.f6924b = obj;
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
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        View view;
        ?? arrayList = 0;
        Object obj2 = this.f6924b;
        switch (this.f6923a) {
            case 0:
                Long l = (Long) obj;
                l.longValue();
                return ((InterfaceC21233l) obj2).invoke(l);
            case 1:
                AbstractC20556y0.a.m27088k((AbstractC20556y0.a) obj, (AbstractC20556y0) obj2, 0, 0);
                return Unit.f64582a;
            case 2:
                ((CoroutineLiveData) obj2).setValue(obj);
                return Unit.f64582a;
            case 3:
                FamilyMemberDetailsResponse it = (FamilyMemberDetailsResponse) obj;
                int i10 = IcloudMemberInviteOptionsFragment.f44656f;
                C19981l.m26525g(it, "it");
                IcloudMemberInviteOptionsFragment icloudMemberInviteOptionsFragment = (IcloudMemberInviteOptionsFragment) obj2;
                icloudMemberInviteOptionsFragment.m14175t1().refreshFamilyMemberDetails();
                icloudMemberInviteOptionsFragment.finish();
                return Unit.f64582a;
            case 4:
                String[] strArr = (String[]) obj;
                if (strArr != null && strArr.length != 0) {
                    ((InterfaceC25623t0) obj2).setValue(C10075n.m14379m0(strArr));
                }
                return Unit.f64582a;
            case 5:
                int i11 = ReportConcernFragment.f44140c;
                EnumC11592U0 enumC11592U0 = ((C11590T0) obj).f41890a;
                ReportConcernFragment reportConcernFragment = (ReportConcernFragment) obj2;
                if (enumC11592U0 == EnumC11592U0.SUCCESS) {
                    reportConcernFragment.showAlertDialog(new C15412a(reportConcernFragment.getString(R.string.report_concern_submitted_confirmation_status), null, new C1323f(reportConcernFragment, 8)));
                } else if (enumC11592U0 != EnumC11592U0.LOADING) {
                    reportConcernFragment.showAlertDialog(new C15412a(reportConcernFragment.getString(R.string.network_error_title), reportConcernFragment.getString(R.string.share_lyrics_general_error), new C1324g(reportConcernFragment, 3)));
                }
                return Unit.f64582a;
            case 6:
                int i12 = RecentlySearchedFragment.f50420m0;
                RecentlySearchedViewModel.C14752a c14752a = (RecentlySearchedViewModel.C14752a) ((C11590T0) obj).f41892c;
                List<? extends MediaEntity> list = c14752a != null ? c14752a.f50433a : null;
                RecentlySearchedFragment recentlySearchedFragment = (RecentlySearchedFragment) obj2;
                if (recentlySearchedFragment.isAddMusicToPlaylistMode()) {
                    if (list != null) {
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj3 : list) {
                            if (recentlySearchedFragment.f50426k0.contains(Integer.valueOf(((MediaEntity) obj3).getContentType()))) {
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
                        if (C19981l.m26521c(((MediaEntity) obj4).getIsFromLibrary(), Boolean.TRUE)) {
                            arrayList.add(obj4);
                        }
                    }
                }
                ?? r10 = recentlySearchedFragment.f50422g0;
                if (r10 != 0) {
                    r10.setData(arrayList);
                }
                if (!recentlySearchedFragment.isFragmentFinishing() && (view = recentlySearchedFragment.getView()) != null) {
                    view.post(new RunnableC0047b(recentlySearchedFragment, 4));
                }
                return Unit.f64582a;
            case 7:
                String id2 = (String) obj;
                C19981l.m26525g(id2, "id");
                int i13 = SocialProfileFollowRequestsFragment.f51430b;
                ((SocialProfileFollowRequestsFragment) obj2).m19140r1().decline(id2);
                return Unit.f64582a;
            case 8:
                C5656f drawWithCache = (C5656f) obj;
                C19981l.m26525g(drawWithCache, "$this$drawWithCache");
                final long jM29134b = (((long) C22829a.m29134b(Float.intBitsToFloat((int) (drawWithCache.f19163a.mo8250c() & 4294967295L)))) & 4294967295L) | (((long) C22829a.m29134b(Float.intBitsToFloat((int) (drawWithCache.f19163a.mo8250c() >> 32)))) << 32);
                final C7880e c7880e = (C7880e) obj2;
                return drawWithCache.m8254d(new InterfaceC21233l() { // from class: la.n0
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj5) {
                        InterfaceC7566c onDrawWithContent = (InterfaceC7566c) obj5;
                        C19981l.m26525g(onDrawWithContent, "$this$onDrawWithContent");
                        C6121p5 c6121p5 = new C6121p5(onDrawWithContent, 6);
                        long j10 = jM29134b;
                        C7880e c7880e2 = c7880e;
                        onDrawWithContent.mo10051h1(j10, c7880e2, c6121p5);
                        C7882g.m10332a(onDrawWithContent, c7880e2);
                        return Unit.f64582a;
                    }
                });
            case 9:
                ((C24167p1) obj2).m30418e(((Long) obj).longValue());
                return Unit.f64582a;
            default:
                File assetFile = (File) obj;
                int i14 = ReplayInAppFragment.f49762e;
                C19981l.m26525g(assetFile, "assetFile");
                ReplayInAppFragment replayInAppFragment = (ReplayInAppFragment) obj2;
                replayInAppFragment.dismissAlertDialog();
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                replayInAppFragment.showModalBottomSheet(C14524q.m18819a(AppleMusicApplication.C10541a.m15193a(), assetFile, new C3020j0(replayInAppFragment, 2, assetFile)));
                return Unit.f64582a;
        }
    }
}
