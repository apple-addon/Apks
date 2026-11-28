package p033b9;

import G7.a;
import M.c;
import Q.g;
import com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController;
import com.apple.android.music.collection.mediaapi.fragment.ManageCollaboratorsFragment;
import com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel;
import com.apple.android.music.commerce.fragments.StorePageFragment;
import com.apple.android.music.icloud2.fragment.AddNewMemberFragment;
import com.apple.android.music.icloud2.model.AddNewMemberViewModel;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.radio3.RadioScheduleFragment;
import com.apple.android.music.replayinapp.ReplayInAppFragment;
import com.apple.android.music.ui.modal.Z;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.Unit;
import p233l0.b1;
import p252m1.y0;
import p308oi.l;
import p506z0.L;
import p506z0.S;

/* JADX INFO: renamed from: b9.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3087a implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f35473b;

    public /* synthetic */ C3087a(Object obj, int i10) {
        this.f35472a = i10;
        this.f35473b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Object obj2 = this.f35473b;
        switch (this.f35472a) {
            case 0:
                AddNewMemberViewModel.b contact = (AddNewMemberViewModel.b) obj;
                int i10 = AddNewMemberFragment.f43284g;
                kotlin.jvm.internal.l.g(contact, "contact");
                ((AddNewMemberFragment) obj2).y1(contact.f43467c, contact.f43466b);
                return Unit.f62964a;
            case 1:
                Long l = (Long) obj;
                ManageCollabEpoxyController manageCollabEpoxyController = ((ManageCollaboratorsFragment) obj2).f38789a;
                if (manageCollabEpoxyController != null) {
                    kotlin.jvm.internal.l.d(l);
                    manageCollabEpoxyController.putBackSwipedItem(l.longValue());
                }
                return Unit.f62964a;
            case 2:
                return Boolean.valueOf(NewPlaylistViewModel.loadDataForNewPlaylist$lambda$3((NewPlaylistViewModel) obj2, (MediaApiResponse) obj));
            case 3:
                a.b urlData = (a.b) obj;
                kotlin.jvm.internal.l.g(urlData, "urlData");
                StorePageFragment storePageFragment = (StorePageFragment) obj2;
                Objects.toString(storePageFragment);
                String str = urlData.f5073a;
                if (str != null) {
                    storePageFragment.I1(str, null, urlData.f5074b);
                }
                return Unit.f62964a;
            case 4:
                return ((Z) ((ArrayList) obj2).get(((Integer) obj).intValue())).f50831a;
            case 5:
                g gVar = new g();
                b1 b1Var = (b1) obj2;
                b1Var.f63160Z.a(gVar);
                b1Var.f63165e0 = gVar;
                M.a aVarA = c.a(b1Var);
                if (aVarA != null) {
                    aVarA.a();
                }
                return Unit.f62964a;
            case 6:
                y0.a layout = (y0.a) obj;
                kotlin.jvm.internal.l.g(layout, "$this$layout");
                layout.h((y0) obj2, 0, 0, 0.0f);
                return Unit.f62964a;
            case 7:
                S DisposableEffect = (S) obj;
                int i11 = RadioScheduleFragment.f48281d;
                kotlin.jvm.internal.l.g(DisposableEffect, "$this$DisposableEffect");
                com.apple.android.music.metrics.c.i((RadioScheduleFragment) obj2, null);
                return new RadioScheduleFragment.b();
            case 8:
                S DisposableEffect2 = (S) obj;
                int i12 = ReplayInAppFragment.f48404e;
                kotlin.jvm.internal.l.g(DisposableEffect2, "$this$DisposableEffect");
                ((ReplayInAppFragment) obj2).invalidateOptionsMenu();
                return new ReplayInAppFragment.b();
            default:
                ((L) obj2).a(obj);
                return Unit.f62964a;
        }
    }
}
