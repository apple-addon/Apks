package p212K;

import android.app.Activity;
import android.content.ClipData;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.graphics.BlendMode;
import android.net.Uri;
import android.os.Bundle;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.ManageCollaboratorsFragment;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel;
import com.apple.android.music.commerce.fragments.StorePageFragment;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.icloud2.fragment.AddNewMemberFragment;
import com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.apple.android.music.search.C14660d;
import com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.utils.StoreListener;
import com.apple.android.music.viewmodel.FloatingElementsViewModel;
import java.util.HashMap;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.C19960B;
import kotlin.jvm.internal.C19981l;
import la.C20261l1;
import p032Ba.C0322j0;
import p032Ba.C0326l0;
import p201J9.InterfaceC2854a;
import p252M.C3565c;
import p293O.C4174P0;
import p357R0.C4912d;
import p740l0.C20052b1;
import p757m1.InterfaceC20458A;
import p786o1.C21010l;
import p786o1.InterfaceC20971L0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p829q8.AbstractC22521lc;
import p837qi.C22829a;
import p850r9.C22937g;
import p984z0.C25549S;
import p984z0.InterfaceC25617r0;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: K.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2971P implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9629a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f9630b;

    public /* synthetic */ C2971P(Object obj, int i10) {
        this.f9629a = i10;
        this.f9630b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x0160  */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        boolean z10;
        Activity activity;
        Object obj2 = this.f9630b;
        switch (this.f9629a) {
            case 0:
                InterfaceC20971L0 interfaceC20971L0 = (InterfaceC20971L0) obj;
                C19960B c19960b = (C19960B) obj2;
                if (!c19960b.f64583a) {
                    C19981l.m26523e(interfaceC20971L0, "null cannot be cast to non-null type androidx.compose.foundation.gestures.ScrollableContainerNode");
                    z10 = ((C4174P0) interfaceC20971L0).f14009M;
                }
                c19960b.f64583a = z10;
                return Boolean.valueOf(!z10);
            case 1:
                ((InterfaceC21222a) obj2).invoke();
                return Unit.f64582a;
            case 2:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                int i10 = AddNewMemberFragment.f44502g;
                ((AddNewMemberFragment) obj2).m16369A1().setContactsPermission(zBooleanValue);
                return Unit.f64582a;
            case 3:
                String it = (String) obj;
                C19981l.m26525g(it, "it");
                int i11 = ICloudMemberEnterPasswordFragment.f44646e;
                ((InterfaceC25623t0) obj2).setValue(it);
                return Unit.f64582a;
            case 4:
                C22937g c22937g = (C22937g) obj;
                Objects.toString(c22937g.f76606a);
                ManageCollaboratorsFragment manageCollaboratorsFragment = (ManageCollaboratorsFragment) obj2;
                Loader loader = manageCollaboratorsFragment.f39963d;
                if (loader != null) {
                    loader.m16160b();
                }
                Error error = c22937g.f76606a;
                if (error != null) {
                    Objects.toString(error);
                } else {
                    ManageCollabViewModel manageCollabViewModelM15497d1 = manageCollaboratorsFragment.m15497d1();
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("leaveCollab", true);
                    manageCollabViewModelM15497d1.setResultBundle(bundle);
                    ExtensionsKt.m19317w(manageCollaboratorsFragment);
                }
                return Unit.f64582a;
            case 5:
                HashMap<String, String> map = PlaylistEditFragment.f40032e;
                ((PlaylistEditFragment) obj2).notifyActivityOfEvent(56, (InterfaceC2854a) obj);
                return Unit.f64582a;
            case 6:
                StoreListener.EnumC15521a signInEvent = (StoreListener.EnumC15521a) obj;
                C19981l.m26525g(signInEvent, "signInEvent");
                signInEvent.toString();
                StorePageFragment storePageFragment = (StorePageFragment) obj2;
                Objects.toString(storePageFragment);
                if (signInEvent == StoreListener.EnumC15521a.SIGN_IN_CANCELLED) {
                    storePageFragment.onSignInCancelled();
                }
                return Unit.f64582a;
            case 7:
                C14660d c14660d = SearchLandingFragment.f50202l;
                AbstractC22521lc abstractC22521lc = (AbstractC22521lc) obj2;
                abstractC22521lc.f74618b0.setBackgroundTintBlendMode(BlendMode.SRC_OVER);
                abstractC22521lc.f74618b0.setBackgroundTintList(ColorStateList.valueOf(abstractC22521lc.f31017d.getContext().getColor(R.color.apple_material_background)).withAlpha(C22829a.m29134b((((C0326l0) obj).f1143a ? C0322j0.f1127c : C0322j0.f1126b) * 255)));
                return Unit.f64582a;
            case 8:
                C4912d c4912d = (C4912d) obj;
                C20052b1 c20052b1 = (C20052b1) obj2;
                if (C3565c.m5479a(c20052b1) != null) {
                    ClipData clipData = c4912d.f16491a.getClipData();
                    int itemCount = clipData.getItemCount();
                    for (int i12 = 0; i12 < itemCount; i12++) {
                        Uri uri = clipData.getItemAt(i12).getUri();
                        if (uri != null && C19981l.m26521c(uri.getScheme(), GetTracksResponseConstants.RESPONSE_KEY_CONTENT)) {
                            if (c20052b1.f14549a.f14548H) {
                                Context context = C21010l.m27772a(c20052b1).getContext();
                                while (true) {
                                    if (!(context instanceof ContextWrapper)) {
                                        activity = null;
                                    } else if (context instanceof Activity) {
                                        activity = (Activity) context;
                                    } else {
                                        context = ((ContextWrapper) context).getBaseContext();
                                    }
                                }
                                if (activity != null) {
                                    activity.requestDragAndDropPermissions(c4912d.f16491a);
                                }
                            }
                        }
                    }
                }
                return Unit.f64582a;
            case 9:
                C25549S DisposableEffect = (C25549S) obj;
                C19981l.m26525g(DisposableEffect, "$this$DisposableEffect");
                return new C20261l1((FloatingElementsViewModel) obj2);
            default:
                InterfaceC20458A interfaceC20458A = (InterfaceC20458A) obj;
                C19981l.m26525g(interfaceC20458A, "<this>");
                ((InterfaceC25617r0) obj2).mo31949f((int) (interfaceC20458A.mo26997a() & 4294967295L));
                return Unit.f64582a;
        }
    }
}
