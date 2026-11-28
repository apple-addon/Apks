package K;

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
import com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.utils.StoreListener;
import com.apple.android.music.viewmodel.FloatingElementsViewModel;
import java.util.HashMap;
import java.util.Objects;
import kotlin.Unit;
import p242la.C5354l1;
import p291o1.C5573l;
import p338q8.AbstractC5997lc;
import p506z0.InterfaceC6996r0;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class P implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f9518b;

    public /* synthetic */ P(Object obj, int i10) {
        this.f9517a = i10;
        this.f9518b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x0160  */
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        boolean z10;
        Activity activity;
        Object obj2 = this.f9518b;
        switch (this.f9517a) {
            case 0:
                p291o1.L0 l10 = (p291o1.L0) obj;
                kotlin.jvm.internal.B b10 = (kotlin.jvm.internal.B) obj2;
                if (!b10.f62965a) {
                    kotlin.jvm.internal.l.e(l10, "null cannot be cast to non-null type androidx.compose.foundation.gestures.ScrollableContainerNode");
                    z10 = ((O.P0) l10).f13833M;
                }
                b10.f62965a = z10;
                return Boolean.valueOf(!z10);
            case 1:
                ((p308oi.a) obj2).invoke();
                return Unit.f62964a;
            case 2:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                int i10 = AddNewMemberFragment.f43284g;
                ((AddNewMemberFragment) obj2).A1().setContactsPermission(zBooleanValue);
                return Unit.f62964a;
            case 3:
                String it = (String) obj;
                kotlin.jvm.internal.l.g(it, "it");
                int i11 = ICloudMemberEnterPasswordFragment.f43428e;
                ((InterfaceC7000t0) obj2).setValue(it);
                return Unit.f62964a;
            case 4:
                p359r9.g gVar = (p359r9.g) obj;
                Objects.toString(gVar.f74884a);
                ManageCollaboratorsFragment manageCollaboratorsFragment = (ManageCollaboratorsFragment) obj2;
                Loader loader = manageCollaboratorsFragment.f38792d;
                if (loader != null) {
                    loader.b();
                }
                Error error = gVar.f74884a;
                if (error != null) {
                    Objects.toString(error);
                } else {
                    ManageCollabViewModel manageCollabViewModelD1 = manageCollaboratorsFragment.d1();
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("leaveCollab", true);
                    manageCollabViewModelD1.setResultBundle(bundle);
                    ExtensionsKt.w(manageCollaboratorsFragment);
                }
                return Unit.f62964a;
            case 5:
                HashMap<String, String> map = PlaylistEditFragment.f38861e;
                ((PlaylistEditFragment) obj2).notifyActivityOfEvent(56, (J9.a) obj);
                return Unit.f62964a;
            case 6:
                StoreListener.a signInEvent = (StoreListener.a) obj;
                kotlin.jvm.internal.l.g(signInEvent, "signInEvent");
                signInEvent.toString();
                StorePageFragment storePageFragment = (StorePageFragment) obj2;
                Objects.toString(storePageFragment);
                if (signInEvent == StoreListener.a.SIGN_IN_CANCELLED) {
                    storePageFragment.onSignInCancelled();
                }
                return Unit.f62964a;
            case 7:
                com.apple.android.music.search.d dVar = SearchLandingFragment.l;
                AbstractC5997lc abstractC5997lc = (AbstractC5997lc) obj2;
                abstractC5997lc.f72910b0.setBackgroundTintBlendMode(BlendMode.SRC_OVER);
                abstractC5997lc.f72910b0.setBackgroundTintList(ColorStateList.valueOf(abstractC5997lc.f30564d.getContext().getColor(R.color.apple_material_background)).withAlpha(p347qi.a.b((((Ba.l0) obj).f1161a ? Ba.j0.f1145c : Ba.j0.f1144b) * 255)));
                return Unit.f62964a;
            case 8:
                R0.d dVar2 = (R0.d) obj;
                p233l0.b1 b1Var = (p233l0.b1) obj2;
                if (M.c.a(b1Var) != null) {
                    ClipData clipData = dVar2.f16291a.getClipData();
                    int itemCount = clipData.getItemCount();
                    for (int i12 = 0; i12 < itemCount; i12++) {
                        Uri uri = clipData.getItemAt(i12).getUri();
                        if (uri != null && kotlin.jvm.internal.l.c(uri.getScheme(), GetTracksResponseConstants.RESPONSE_KEY_CONTENT)) {
                            if (b1Var.f14367a.f14366H) {
                                Context context = C5573l.a(b1Var).getContext();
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
                                    activity.requestDragAndDropPermissions(dVar2.f16291a);
                                }
                            }
                        }
                    }
                }
                return Unit.f62964a;
            case 9:
                p506z0.S DisposableEffect = (p506z0.S) obj;
                kotlin.jvm.internal.l.g(DisposableEffect, "$this$DisposableEffect");
                return new C5354l1((FloatingElementsViewModel) obj2);
            default:
                p252m1.A a10 = (p252m1.A) obj;
                kotlin.jvm.internal.l.g(a10, "<this>");
                ((InterfaceC6996r0) obj2).f((int) (a10.a() & 4294967295L));
                return Unit.f62964a;
        }
    }
}
