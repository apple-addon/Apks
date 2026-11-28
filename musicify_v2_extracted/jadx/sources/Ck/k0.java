package Ck;

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController;
import com.apple.android.music.collection.mediaapi.fragment.ManageCollaboratorsFragment;
import com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel;
import com.apple.android.music.commerce.fragments.C3368b;
import com.apple.android.music.common.QRCodeFragment;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.social.fragments.SocialEditProfileOptionsFragment;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.google.firebase.messaging.Constants;
import java.util.ArrayList;
import kotlin.Unit;
import p024b0.InterfaceC3024m1;
import p132g0.C4984b;
import p291o1.C5571k;
import p291o1.L0;
import p466x0.C6741j0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class k0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2371a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2372b;

    public /* synthetic */ k0(Object obj, int i10) {
        this.f2371a = i10;
        this.f2372b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        int i10 = 0;
        Object obj2 = this.f2372b;
        switch (this.f2371a) {
            case 0:
                V0.M graphicsLayer = (V0.M) obj;
                kotlin.jvm.internal.l.g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.F(Float.intBitsToFloat((int) (((r0) obj2).f2236t.d().f21743a & 4294967295L)));
                return Unit.f62964a;
            case 1:
                m1.y0.a.k((m1.y0.a) obj, (p252m1.y0) obj2, 0, 0);
                return Unit.f62964a;
            case 2:
                p447w1.L semantics = (p447w1.L) obj;
                kotlin.jvm.internal.l.g(semantics, "$this$semantics");
                p447w1.H.h((String) obj2, semantics);
                return Unit.f62964a;
            case 3:
                Integer num = (Integer) obj;
                final ManageCollaboratorsFragment manageCollaboratorsFragment = (ManageCollaboratorsFragment) obj2;
                if (num != null && num.intValue() == 1) {
                    Loader loader = manageCollaboratorsFragment.f38792d;
                    if (loader != null) {
                        loader.e(true);
                    }
                } else if (num != null && num.intValue() == 7) {
                    Loader loader2 = manageCollaboratorsFragment.f38792d;
                    if (loader2 != null) {
                        loader2.b();
                    }
                    ManageCollabEpoxyController manageCollabEpoxyController = manageCollaboratorsFragment.f38789a;
                    if (manageCollabEpoxyController != null) {
                        manageCollabEpoxyController.setData(manageCollaboratorsFragment.d1().getPlaylistCollectionItemView(), manageCollaboratorsFragment.d1().getManageCollabLiveData().getValue());
                    }
                    ManageCollabViewModel manageCollabViewModelD1 = manageCollaboratorsFragment.d1();
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("refresh_pl_metadata", true);
                    manageCollabViewModelD1.setResultBundle(bundle);
                } else if (num != null && num.intValue() == 8) {
                    Loader loader3 = manageCollaboratorsFragment.f38792d;
                    if (loader3 != null) {
                        loader3.b();
                    }
                    manageCollaboratorsFragment.d1().queryPlaylistCollaborators(manageCollaboratorsFragment.d1().isHost());
                } else if (num != null && num.intValue() == 9) {
                    Bundle bundleD = F9.g.d("qrcode_url", manageCollaboratorsFragment.d1().getPlaylistCollectionItemView().getCollaborationInviteUrl());
                    bundleD.putString("qrcode_title", manageCollaboratorsFragment.getString(R.string.collab_scan_qrcode_title));
                    bundleD.putString("qrcode_subtitle", manageCollaboratorsFragment.getString(R.string.collab_scan_qrcode_desc));
                    bundleD.putInt("qrcode_height", 500);
                    QRCodeFragment qRCodeFragment = new QRCodeFragment();
                    qRCodeFragment.setArguments(bundleD);
                    qRCodeFragment.show(manageCollaboratorsFragment.getParentFragmentManager(), "QRCOdeFragment");
                } else if (num != null && num.intValue() == 10) {
                    String collaborationInviteUrl = manageCollaboratorsFragment.d1().getPlaylistCollectionItemView().getCollaborationInviteUrl();
                    if (collaborationInviteUrl != null) {
                        Intent intent = new Intent("android.intent.action.SEND");
                        intent.setType(AppleHeaderName.ContentTypePlainText);
                        intent.putExtra("android.intent.extra.TEXT", collaborationInviteUrl);
                        intent.putExtra("android.intent.extra.SUBJECT", "");
                        intent.putExtra("sms_body", collaborationInviteUrl);
                        intent.setClipData(ClipData.newPlainText(Constants.ScionAnalytics.PARAM_LABEL, collaborationInviteUrl));
                        Intent intentCreateChooser = Intent.createChooser(intent, manageCollaboratorsFragment.getString(R.string.collaboration));
                        intentCreateChooser.addFlags(268435456);
                        if (intent.resolveActivity(manageCollaboratorsFragment.requireContext().getPackageManager()) != null) {
                            manageCollaboratorsFragment.requireContext().startActivity(intentCreateChooser);
                        }
                    }
                } else if (num != null && num.intValue() == 4) {
                    ArrayList<C3368b.d> arrayList = new ArrayList<>(2);
                    arrayList.add(new C3368b.d(manageCollaboratorsFragment.getString(R.string.cancel), new com.apple.android.music.collection.mediaapi.fragment.V()));
                    C3368b.c cVarD = I6.P.d(arrayList, new C3368b.d(manageCollaboratorsFragment.getString(R.string.collaboration_leave), new View.OnClickListener() { // from class: com.apple.android.music.collection.mediaapi.fragment.W
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            manageCollaboratorsFragment.d1().leaveCollaboration();
                        }
                    }));
                    cVarD.f40223a = manageCollaboratorsFragment.getString(R.string.leave_collab_dialog_title);
                    cVarD.f40224b = manageCollaboratorsFragment.getString(R.string.leave_collab_dialog_message);
                    cVarD.f40225c = arrayList;
                    C3368b.e1(cVarD).show(manageCollaboratorsFragment.getChildFragmentManager(), "b");
                } else if (num != null && num.intValue() == 6) {
                    ArrayList<C3368b.d> arrayList2 = new ArrayList<>(2);
                    arrayList2.add(new C3368b.d(manageCollaboratorsFragment.getString(R.string.cancel), new com.apple.android.music.collection.mediaapi.fragment.V()));
                    C3368b.c cVarD2 = I6.P.d(arrayList2, new C3368b.d(manageCollaboratorsFragment.getString(R.string.collaboration_end), new com.apple.android.music.collection.mediaapi.fragment.X(manageCollaboratorsFragment, i10)));
                    cVarD2.f40223a = manageCollaboratorsFragment.getString(R.string.end_collab_dialog_title);
                    cVarD2.f40224b = manageCollaboratorsFragment.getString(R.string.end_collab_dialog_message);
                    cVarD2.f40225c = arrayList2;
                    C3368b.e1(cVarD2).show(manageCollaboratorsFragment.getChildFragmentManager(), "b");
                } else if (num != null && num.intValue() == 11) {
                    p144gc.d dVarD = p144gc.d.d();
                    Context context = manageCollaboratorsFragment.getContext();
                    dVarD.getClass();
                    p144gc.d.i(context);
                } else if (num != null && num.intValue() == 12) {
                    ArrayList<C3368b.d> arrayList3 = new ArrayList<>(1);
                    C3368b.c cVarD3 = I6.P.d(arrayList3, new C3368b.d(manageCollaboratorsFragment.getString(R.string.ok), new com.apple.android.music.collection.mediaapi.fragment.V()));
                    cVarD3.f40223a = manageCollaboratorsFragment.getString(R.string.collab_error_title_maxusers);
                    cVarD3.f40224b = manageCollaboratorsFragment.getString(R.string.collab_error_message_maxusers);
                    cVarD3.f40225c = arrayList3;
                    C3368b.e1(cVarD3).show(manageCollaboratorsFragment.getChildFragmentManager(), "b");
                }
                return Unit.f62964a;
            case 4:
                ((p308oi.a) obj2).invoke();
                return Unit.f62964a;
            case 5:
                Uri uri = (Uri) obj;
                float f10 = SocialEditProfileOptionsFragment.f50041g;
                kotlin.jvm.internal.l.g(uri, "uri");
                SocialEditProfileOptionsFragment.h1((SocialEditProfileOptionsFragment) obj2, null, uri, 1);
                return Unit.f62964a;
            case 6:
                C4984b c4984b = (C4984b) obj2;
                c4984b.f58396e.d();
                return new p132g0.g(c4984b);
            case 7:
                p173i1.x xVar = (p173i1.x) obj;
                ((InterfaceC3024m1) obj2).e(Oc.c.m(xVar, false));
                xVar.a();
                return Unit.f62964a;
            default:
                L0 l10 = (L0) obj;
                kotlin.jvm.internal.l.e(l10, "null cannot be cast to non-null type androidx.compose.material3.internal.ParentSemanticsNode");
                C6741j0 c6741j0 = (C6741j0) l10;
                c6741j0.f82620M = true;
                c6741j0.f82619L.invoke((p447w1.L) obj2);
                C5571k.g(c6741j0).Q();
                return Boolean.FALSE;
        }
    }
}
