package p567b9;

import com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController;
import com.apple.android.music.collection.mediaapi.fragment.ManageCollaboratorsFragment;
import com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel;
import com.apple.android.music.commerce.fragments.StorePageFragment;
import com.apple.android.music.icloud2.fragment.AddNewMemberFragment;
import com.apple.android.music.icloud2.model.AddNewMemberViewModel;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.metrics.C13332c;
import com.apple.android.music.p586ui.modal.C15410Z;
import com.apple.android.music.radio3.RadioScheduleFragment;
import com.apple.android.music.replayinapp.ReplayInAppFragment;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p137G7.C1573a;
import p252M.AbstractC3563a;
import p252M.C3565c;
import p335Q.C4705g;
import p740l0.C20052b1;
import p757m1.AbstractC20556y0;
import p803oi.InterfaceC21233l;
import p984z0.C25549S;
import p984z0.InterfaceC25536L;

/* JADX INFO: renamed from: b9.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C9874a implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f36019a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f36020b;

    public /* synthetic */ C9874a(Object obj, int i10) {
        this.f36019a = i10;
        this.f36020b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        Object obj2 = this.f36020b;
        switch (this.f36019a) {
            case 0:
                AddNewMemberViewModel.C12530b contact = (AddNewMemberViewModel.C12530b) obj;
                int i10 = AddNewMemberFragment.f44502g;
                C19981l.m26525g(contact, "contact");
                ((AddNewMemberFragment) obj2).m16370y1(contact.f44685c, contact.f44684b);
                return Unit.f64582a;
            case 1:
                Long l = (Long) obj;
                ManageCollabEpoxyController manageCollabEpoxyController = ((ManageCollaboratorsFragment) obj2).f39960a;
                if (manageCollabEpoxyController != null) {
                    C19981l.m26522d(l);
                    manageCollabEpoxyController.putBackSwipedItem(l.longValue());
                }
                return Unit.f64582a;
            case 2:
                return Boolean.valueOf(NewPlaylistViewModel.loadDataForNewPlaylist$lambda$3((NewPlaylistViewModel) obj2, (MediaApiResponse) obj));
            case 3:
                C1573a.b urlData = (C1573a.b) obj;
                C19981l.m26525g(urlData, "urlData");
                StorePageFragment storePageFragment = (StorePageFragment) obj2;
                Objects.toString(storePageFragment);
                String str = urlData.f5111a;
                if (str != null) {
                    storePageFragment.m15703I1(str, null, urlData.f5112b);
                }
                return Unit.f64582a;
            case 4:
                return ((C15410Z) ((ArrayList) obj2).get(((Integer) obj).intValue())).f52207a;
            case 5:
                C4705g c4705g = new C4705g();
                C20052b1 c20052b1 = (C20052b1) obj2;
                c20052b1.f64781Z.mo6985a(c4705g);
                c20052b1.f64786e0 = c4705g;
                AbstractC3563a abstractC3563aM5479a = C3565c.m5479a(c20052b1);
                if (abstractC3563aM5479a != null) {
                    abstractC3563aM5479a.m5478a();
                }
                return Unit.f64582a;
            case 6:
                AbstractC20556y0.a layout = (AbstractC20556y0.a) obj;
                C19981l.m26525g(layout, "$this$layout");
                layout.m27094h((AbstractC20556y0) obj2, 0, 0, 0.0f);
                return Unit.f64582a;
            case 7:
                C25549S DisposableEffect = (C25549S) obj;
                int i11 = RadioScheduleFragment.f49582d;
                C19981l.m26525g(DisposableEffect, "$this$DisposableEffect");
                C13332c.m16938i((RadioScheduleFragment) obj2, null);
                return new RadioScheduleFragment.C14276b();
            case 8:
                C25549S DisposableEffect2 = (C25549S) obj;
                int i12 = ReplayInAppFragment.f49762e;
                C19981l.m26525g(DisposableEffect2, "$this$DisposableEffect");
                ((ReplayInAppFragment) obj2).invalidateOptionsMenu();
                return new ReplayInAppFragment.C14463b();
            default:
                ((InterfaceC25536L) obj2).mo31652a(obj);
                return Unit.f64582a;
        }
    }
}
