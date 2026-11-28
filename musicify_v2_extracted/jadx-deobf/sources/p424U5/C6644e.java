package p424U5;

import android.os.Handler;
import android.os.Looper;
import com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController;
import com.apple.android.music.collection.mediaapi.fragment.ManageCollaboratorsFragment;
import com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel;
import com.apple.android.music.commerce.fragments.StorePageFragment;
import com.apple.android.music.icloud2.fragment.AddNewMemberFragment;
import com.apple.android.music.library2.LibraryRecyclerContentFragment;
import com.apple.android.music.p586ui.modal.C15410Z;
import com.apple.android.music.replayinapp.ReplayInAppFragment;
import com.apple.android.music.room.viewmodel.PaginatedPathRoomViewModel;
import com.apple.android.music.search.C14660d;
import com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p115F6.RunnableC1294d;
import p137G7.C1577e;
import p295O1.C4298l;
import p757m1.InterfaceC20458A;
import p790o5.InterfaceC21050a;
import p790o5.InterfaceC21052c;
import p803oi.InterfaceC21233l;
import p850r9.C22933c;
import p984z0.C25549S;
import p984z0.InterfaceC25617r0;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: U5.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6644e implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f22417a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f22418b;

    public /* synthetic */ C6644e(Object obj, int i10) {
        this.f22417a = i10;
        this.f22418b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) throws Exception {
        int i10 = 1;
        Object obj2 = this.f22418b;
        switch (this.f22417a) {
            case 0:
                String str = (String) obj2;
                InterfaceC21050a _connection = (InterfaceC21050a) obj;
                C19981l.m26525g(_connection, "_connection");
                InterfaceC21052c interfaceC21052cMo24558J0 = _connection.mo24558J0("SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)");
                try {
                    interfaceC21052cMo24558J0.mo13840J(1, str);
                    boolean z10 = 0;
                    if (interfaceC21052cMo24558J0.mo13839H0()) {
                        z10 = ((int) interfaceC21052cMo24558J0.mo13845n0(0)) == 0 ? 0 : 1;
                    }
                    return Boolean.valueOf(z10);
                } finally {
                    interfaceC21052cMo24558J0.close();
                }
            case 1:
                FamilyMemberDetailsResponse it = (FamilyMemberDetailsResponse) obj;
                int i11 = AddNewMemberFragment.f44502g;
                C19981l.m26525g(it, "it");
                AddNewMemberFragment addNewMemberFragment = (AddNewMemberFragment) obj2;
                addNewMemberFragment.m14175t1().refreshFamilyMemberDetails();
                addNewMemberFragment.finish();
                return Unit.f64582a;
            case 2:
                Integer num = (Integer) obj;
                ManageCollaboratorsFragment manageCollaboratorsFragment = (ManageCollaboratorsFragment) obj2;
                C22933c value = manageCollaboratorsFragment.m15497d1().getManageCollabLiveData().getValue();
                ArrayList arrayList = value != null ? value.f76598a : null;
                if (arrayList != null) {
                    arrayList.size();
                }
                if (arrayList != null) {
                    C19981l.m26522d(num);
                }
                if (arrayList != null) {
                    arrayList.size();
                    ManageCollabEpoxyController manageCollabEpoxyController = manageCollaboratorsFragment.f39960a;
                    if (manageCollabEpoxyController != null) {
                        manageCollabEpoxyController.setData(manageCollaboratorsFragment.m15497d1().getPlaylistCollectionItemView(), manageCollaboratorsFragment.m15497d1().getManageCollabLiveData().getValue());
                    }
                }
                ManageCollabEpoxyController manageCollabEpoxyController2 = manageCollaboratorsFragment.f39960a;
                if (manageCollabEpoxyController2 != null) {
                    C19981l.m26522d(num);
                    manageCollabEpoxyController2.notifyModelChanged(num.intValue());
                }
                return Unit.f64582a;
            case 3:
                return NewPlaylistViewModel.result_delegate$lambda$1$lambda$0((NewPlaylistViewModel) obj2, (Unit) obj);
            case 4:
                String js = (String) obj;
                C19981l.m26525g(js, "js");
                C1577e c1577e = ((StorePageFragment) obj2).f41318c;
                if (c1577e != null) {
                    c1577e.evaluateJavascript(js, null);
                }
                return Unit.f64582a;
            case 5:
                Throwable th2 = (Throwable) obj;
                LibraryRecyclerContentFragment libraryRecyclerContentFragment = (LibraryRecyclerContentFragment) obj2;
                libraryRecyclerContentFragment.f45339Z = null;
                if (th2 == null) {
                    new Handler(Looper.getMainLooper()).post(new RunnableC1294d(libraryRecyclerContentFragment, i10));
                } else {
                    th2.toString();
                }
                return Unit.f64582a;
            case 6:
                BagConfig storeConfig = (BagConfig) obj;
                C14660d c14660d = SearchLandingFragment.f50202l;
                C19981l.m26525g(storeConfig, "storeConfig");
                ((SearchLandingFragment) obj2).m18877t1().getLandingSearchItems();
                return Unit.f64582a;
            case 7:
                return ((C15410Z) ((List) obj2).get(((Integer) obj).intValue())).f52207a;
            case 8:
                ((InterfaceC25623t0) obj2).setValue((InterfaceC20458A) obj);
                return Unit.f64582a;
            case 9:
                ((InterfaceC25617r0) obj2).mo31949f((int) (((C4298l) obj).f14589a >> 32));
                return Unit.f64582a;
            case 10:
                C25549S DisposableEffect = (C25549S) obj;
                int i12 = ReplayInAppFragment.f49762e;
                C19981l.m26525g(DisposableEffect, "$this$DisposableEffect");
                ((ReplayInAppFragment) obj2).showUpsell();
                return new ReplayInAppFragment.C14464c();
            default:
                return PaginatedPathRoomViewModel.loadInitial$lambda$2((PaginatedPathRoomViewModel) obj2, (List) obj);
        }
    }
}
