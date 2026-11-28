package Vb;

import Nj.C1727u0;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import com.apple.android.music.collection.mediaapi.fragment.AlbumFragment;
import com.apple.android.music.collection.mediaapi.fragment.ManageCollaboratorsFragment;
import com.apple.android.music.commerce.fragments.StorePageFragment;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
import com.apple.android.music.icloud2.fragment.AddNewMemberFragment;
import com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment;
import com.apple.android.music.library2.LibraryRecyclerContentFragment;
import com.apple.android.music.playback.player.cache.MediaAssetCacheManager;
import com.apple.android.music.radio3.RadioScheduleFragment;
import com.apple.android.music.radio3.RadioScheduleFragment.d;
import com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.apple.android.music.utils.f1;
import java.util.Objects;
import kotlin.Unit;
import p233l0.b1;
import p233l0.l1;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class B implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f23712b;

    public /* synthetic */ B(Object obj, int i10) {
        this.f23711a = i10;
        this.f23712b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        int i10 = 3;
        Object obj2 = this.f23712b;
        switch (this.f23711a) {
            case 0:
                p447w1.L semantics = (p447w1.L) obj;
                kotlin.jvm.internal.l.g(semantics, "$this$semantics");
                p447w1.H.n(semantics, 0);
                p447w1.H.h((String) obj2, semantics);
                return Unit.f62964a;
            case 1:
                int i11 = AddNewMemberFragment.f43284g;
                kotlin.jvm.internal.l.g((FamilyMemberDetailsResponse) obj, "it");
                AddNewMemberFragment addNewMemberFragment = (AddNewMemberFragment) obj2;
                addNewMemberFragment.t1().refreshFamilyMemberDetails();
                addNewMemberFragment.finish();
                return Unit.f62964a;
            case 2:
                IcloudMemberInviteOptionsFragment.a it = (IcloudMemberInviteOptionsFragment.a) obj;
                int i12 = IcloudMemberInviteOptionsFragment.f43438f;
                kotlin.jvm.internal.l.g(it, "it");
                ((InterfaceC7000t0) obj2).setValue(it);
                return Unit.f62964a;
            case 3:
                Integer num = (Integer) obj;
                AlbumFragment albumFragment = (AlbumFragment) obj2;
                View view = albumFragment.f38641y;
                if (view == null) {
                    kotlin.jvm.internal.l.m("classicalPrestoTooltipViewLayout");
                    throw null;
                }
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.topMargin = f1.d(albumFragment.requireContext()) + num.intValue();
                view.setLayoutParams(marginLayoutParams);
                return Unit.f62964a;
            case 4:
                ManageCollaboratorsFragment manageCollaboratorsFragment = (ManageCollaboratorsFragment) obj2;
                manageCollaboratorsFragment.d1().queryPlaylistCollaborators(manageCollaboratorsFragment.d1().isHost());
                return Unit.f62964a;
            case 5:
                T0 viewModelResult = (T0) obj;
                kotlin.jvm.internal.l.g(viewModelResult, "viewModelResult");
                U0 u9 = viewModelResult.f40702a;
                Objects.toString(u9);
                StorePageFragment storePageFragment = (StorePageFragment) obj2;
                if (u9 == U0.SUCCESS) {
                    storePageFragment.D1((Response) viewModelResult.f40704c);
                } else {
                    storePageFragment.C1(viewModelResult.f40703b);
                }
                return Unit.f62964a;
            case 6:
                Throwable th2 = (Throwable) obj;
                LibraryRecyclerContentFragment libraryRecyclerContentFragment = (LibraryRecyclerContentFragment) obj2;
                libraryRecyclerContentFragment.f44113a0 = null;
                if (th2 == null) {
                    new Handler(Looper.getMainLooper()).post(new F6.f(libraryRecyclerContentFragment, i10));
                } else {
                    th2.toString();
                }
                return Unit.f62964a;
            case 7:
                return MediaAssetCacheManager._init_$lambda$0((MediaAssetCacheManager.UpdatedListener) obj2, (Throwable) obj);
            case 8:
                b1 b1Var = (b1) obj2;
                l1 l1Var = b1Var.f63154T;
                long jI = ((U0.c) obj).f21743a;
                p252m1.A aB = l1Var.b();
                if (aB != null && aB.b()) {
                    jI = aB.i(jI);
                }
                int iD = b1Var.f63154T.d(jI, true);
                if (iD >= 0) {
                    b1Var.f63153Q.j(C1727u0.d(iD, iD));
                }
                b1Var.f63155U.z(p024b0.F0.Cursor, jI);
                return Unit.f62964a;
            default:
                U.E StackedListScreen = (U.E) obj;
                int i13 = RadioScheduleFragment.f48281d;
                kotlin.jvm.internal.l.g(StackedListScreen, "$this$StackedListScreen");
                U.E.f(StackedListScreen, null, new H0.h(746048422, ((RadioScheduleFragment) obj2).new d(), true), 3);
                U.E.f(StackedListScreen, null, p300oa.a.f67111a, 3);
                return Unit.f62964a;
        }
    }
}
