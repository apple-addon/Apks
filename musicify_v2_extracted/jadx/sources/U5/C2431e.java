package U5;

import android.os.Handler;
import android.os.Looper;
import com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController;
import com.apple.android.music.collection.mediaapi.fragment.ManageCollaboratorsFragment;
import com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel;
import com.apple.android.music.commerce.fragments.StorePageFragment;
import com.apple.android.music.icloud2.fragment.AddNewMemberFragment;
import com.apple.android.music.library2.LibraryRecyclerContentFragment;
import com.apple.android.music.replayinapp.ReplayInAppFragment;
import com.apple.android.music.room.viewmodel.PaginatedPathRoomViewModel;
import com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse;
import com.apple.android.music.ui.modal.Z;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import p506z0.InterfaceC6996r0;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: U5.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2431e implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f22135b;

    public /* synthetic */ C2431e(Object obj, int i10) {
        this.f22134a = i10;
        this.f22135b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.l
    public final Object invoke(Object obj) throws Exception {
        int i10 = 1;
        Object obj2 = this.f22135b;
        switch (this.f22134a) {
            case 0:
                String str = (String) obj2;
                p295o5.a _connection = (p295o5.a) obj;
                kotlin.jvm.internal.l.g(_connection, "_connection");
                p295o5.c cVarJ0 = _connection.J0("SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)");
                try {
                    cVarJ0.J(1, str);
                    boolean z10 = 0;
                    if (cVarJ0.H0()) {
                        z10 = ((int) cVarJ0.n0(0)) == 0 ? 0 : 1;
                    }
                    return Boolean.valueOf(z10);
                } finally {
                    cVarJ0.close();
                }
            case 1:
                FamilyMemberDetailsResponse it = (FamilyMemberDetailsResponse) obj;
                int i11 = AddNewMemberFragment.f43284g;
                kotlin.jvm.internal.l.g(it, "it");
                AddNewMemberFragment addNewMemberFragment = (AddNewMemberFragment) obj2;
                addNewMemberFragment.t1().refreshFamilyMemberDetails();
                addNewMemberFragment.finish();
                return Unit.f62964a;
            case 2:
                Integer num = (Integer) obj;
                ManageCollaboratorsFragment manageCollaboratorsFragment = (ManageCollaboratorsFragment) obj2;
                p359r9.c value = manageCollaboratorsFragment.d1().getManageCollabLiveData().getValue();
                ArrayList arrayList = value != null ? value.f74876a : null;
                if (arrayList != null) {
                    arrayList.size();
                }
                if (arrayList != null) {
                    kotlin.jvm.internal.l.d(num);
                }
                if (arrayList != null) {
                    arrayList.size();
                    ManageCollabEpoxyController manageCollabEpoxyController = manageCollaboratorsFragment.f38789a;
                    if (manageCollabEpoxyController != null) {
                        manageCollabEpoxyController.setData(manageCollaboratorsFragment.d1().getPlaylistCollectionItemView(), manageCollaboratorsFragment.d1().getManageCollabLiveData().getValue());
                    }
                }
                ManageCollabEpoxyController manageCollabEpoxyController2 = manageCollaboratorsFragment.f38789a;
                if (manageCollabEpoxyController2 != null) {
                    kotlin.jvm.internal.l.d(num);
                    manageCollabEpoxyController2.notifyModelChanged(num.intValue());
                }
                return Unit.f62964a;
            case 3:
                return NewPlaylistViewModel.result_delegate$lambda$1$lambda$0((NewPlaylistViewModel) obj2, (Unit) obj);
            case 4:
                String js = (String) obj;
                kotlin.jvm.internal.l.g(js, "js");
                G7.e eVar = ((StorePageFragment) obj2).f40137c;
                if (eVar != null) {
                    eVar.evaluateJavascript(js, null);
                }
                return Unit.f62964a;
            case 5:
                Throwable th2 = (Throwable) obj;
                LibraryRecyclerContentFragment libraryRecyclerContentFragment = (LibraryRecyclerContentFragment) obj2;
                libraryRecyclerContentFragment.f44112Z = null;
                if (th2 == null) {
                    new Handler(Looper.getMainLooper()).post(new F6.d(libraryRecyclerContentFragment, i10));
                } else {
                    th2.toString();
                }
                return Unit.f62964a;
            case 6:
                BagConfig storeConfig = (BagConfig) obj;
                com.apple.android.music.search.d dVar = SearchLandingFragment.l;
                kotlin.jvm.internal.l.g(storeConfig, "storeConfig");
                ((SearchLandingFragment) obj2).t1().getLandingSearchItems();
                return Unit.f62964a;
            case 7:
                return ((Z) ((List) obj2).get(((Integer) obj).intValue())).f50831a;
            case 8:
                ((InterfaceC7000t0) obj2).setValue((p252m1.A) obj);
                return Unit.f62964a;
            case 9:
                ((InterfaceC6996r0) obj2).f((int) (((O1.l) obj).f14406a >> 32));
                return Unit.f62964a;
            case 10:
                p506z0.S DisposableEffect = (p506z0.S) obj;
                int i12 = ReplayInAppFragment.f48404e;
                kotlin.jvm.internal.l.g(DisposableEffect, "$this$DisposableEffect");
                ((ReplayInAppFragment) obj2).showUpsell();
                return new ReplayInAppFragment.c();
            default:
                return PaginatedPathRoomViewModel.loadInitial$lambda$2((PaginatedPathRoomViewModel) obj2, (List) obj);
        }
    }
}
