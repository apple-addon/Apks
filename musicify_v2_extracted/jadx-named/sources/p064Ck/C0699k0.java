package p064Ck;

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController;
import com.apple.android.music.collection.mediaapi.fragment.ManageCollaboratorsFragment;
import com.apple.android.music.collection.mediaapi.fragment.ViewOnClickListenerC10940V;
import com.apple.android.music.collection.mediaapi.fragment.ViewOnClickListenerC10946X;
import com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel;
import com.apple.android.music.commerce.fragments.C11378b;
import com.apple.android.music.common.QRCodeFragment;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.social.fragments.SocialEditProfileOptionsFragment;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.google.firebase.messaging.Constants;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p118F9.C1361g;
import p177I6.C2282P;
import p306Oc.C4446c;
import p438V0.InterfaceC6967M;
import p558b0.InterfaceC9700m1;
import p648g0.C18596b;
import p648g0.C18601g;
import p658gc.C18715d;
import p683i1.C19081x;
import p757m1.AbstractC20556y0;
import p786o1.C21008k;
import p786o1.InterfaceC20971L0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p921w1.C24249H;
import p921w1.InterfaceC24253L;
import p941x0.C24818j0;

/* JADX INFO: renamed from: Ck.k0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C0699k0 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2370a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f2371b;

    public /* synthetic */ C0699k0(Object obj, int i10) {
        this.f2370a = i10;
        this.f2371b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        int i10 = 0;
        Object obj2 = this.f2371b;
        switch (this.f2370a) {
            case 0:
                InterfaceC6967M graphicsLayer = (InterfaceC6967M) obj;
                C19981l.m26525g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.mo9340F(Float.intBitsToFloat((int) (((C0713r0) obj2).f2235t.m3481d().f22019a & 4294967295L)));
                return Unit.f64582a;
            case 1:
                AbstractC20556y0.a.m27088k((AbstractC20556y0.a) obj, (AbstractC20556y0) obj2, 0, 0);
                return Unit.f64582a;
            case 2:
                InterfaceC24253L semantics = (InterfaceC24253L) obj;
                C19981l.m26525g(semantics, "$this$semantics");
                C24249H.m30468h((String) obj2, semantics);
                return Unit.f64582a;
            case 3:
                Integer num = (Integer) obj;
                final ManageCollaboratorsFragment manageCollaboratorsFragment = (ManageCollaboratorsFragment) obj2;
                if (num != null && num.intValue() == 1) {
                    Loader loader = manageCollaboratorsFragment.f39963d;
                    if (loader != null) {
                        loader.m16163e(true);
                    }
                } else if (num != null && num.intValue() == 7) {
                    Loader loader2 = manageCollaboratorsFragment.f39963d;
                    if (loader2 != null) {
                        loader2.m16160b();
                    }
                    ManageCollabEpoxyController manageCollabEpoxyController = manageCollaboratorsFragment.f39960a;
                    if (manageCollabEpoxyController != null) {
                        manageCollabEpoxyController.setData(manageCollaboratorsFragment.m15497d1().getPlaylistCollectionItemView(), manageCollaboratorsFragment.m15497d1().getManageCollabLiveData().getValue());
                    }
                    ManageCollabViewModel manageCollabViewModelM15497d1 = manageCollaboratorsFragment.m15497d1();
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("refresh_pl_metadata", true);
                    manageCollabViewModelM15497d1.setResultBundle(bundle);
                } else if (num != null && num.intValue() == 8) {
                    Loader loader3 = manageCollaboratorsFragment.f39963d;
                    if (loader3 != null) {
                        loader3.m16160b();
                    }
                    manageCollaboratorsFragment.m15497d1().queryPlaylistCollaborators(manageCollaboratorsFragment.m15497d1().isHost());
                } else if (num != null && num.intValue() == 9) {
                    Bundle bundleM2291d = C1361g.m2291d("qrcode_url", manageCollaboratorsFragment.m15497d1().getPlaylistCollectionItemView().getCollaborationInviteUrl());
                    bundleM2291d.putString("qrcode_title", manageCollaboratorsFragment.getString(R.string.collab_scan_qrcode_title));
                    bundleM2291d.putString("qrcode_subtitle", manageCollaboratorsFragment.getString(R.string.collab_scan_qrcode_desc));
                    bundleM2291d.putInt("qrcode_height", 500);
                    QRCodeFragment qRCodeFragment = new QRCodeFragment();
                    qRCodeFragment.setArguments(bundleM2291d);
                    qRCodeFragment.show(manageCollaboratorsFragment.getParentFragmentManager(), "QRCOdeFragment");
                } else if (num != null && num.intValue() == 10) {
                    String collaborationInviteUrl = manageCollaboratorsFragment.m15497d1().getPlaylistCollectionItemView().getCollaborationInviteUrl();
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
                    ArrayList<C11378b.d> arrayList = new ArrayList<>(2);
                    arrayList.add(new C11378b.d(manageCollaboratorsFragment.getString(R.string.cancel), new ViewOnClickListenerC10940V()));
                    C11378b.c cVarM3638d = C2282P.m3638d(arrayList, new C11378b.d(manageCollaboratorsFragment.getString(R.string.collaboration_leave), new View.OnClickListener() { // from class: com.apple.android.music.collection.mediaapi.fragment.W
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            manageCollaboratorsFragment.m15497d1().leaveCollaboration();
                        }
                    }));
                    cVarM3638d.f41406a = manageCollaboratorsFragment.getString(R.string.leave_collab_dialog_title);
                    cVarM3638d.f41407b = manageCollaboratorsFragment.getString(R.string.leave_collab_dialog_message);
                    cVarM3638d.f41408c = arrayList;
                    C11378b.m15723e1(cVarM3638d).show(manageCollaboratorsFragment.getChildFragmentManager(), "b");
                } else if (num != null && num.intValue() == 6) {
                    ArrayList<C11378b.d> arrayList2 = new ArrayList<>(2);
                    arrayList2.add(new C11378b.d(manageCollaboratorsFragment.getString(R.string.cancel), new ViewOnClickListenerC10940V()));
                    C11378b.c cVarM3638d2 = C2282P.m3638d(arrayList2, new C11378b.d(manageCollaboratorsFragment.getString(R.string.collaboration_end), new ViewOnClickListenerC10946X(manageCollaboratorsFragment, i10)));
                    cVarM3638d2.f41406a = manageCollaboratorsFragment.getString(R.string.end_collab_dialog_title);
                    cVarM3638d2.f41407b = manageCollaboratorsFragment.getString(R.string.end_collab_dialog_message);
                    cVarM3638d2.f41408c = arrayList2;
                    C11378b.m15723e1(cVarM3638d2).show(manageCollaboratorsFragment.getChildFragmentManager(), "b");
                } else if (num != null && num.intValue() == 11) {
                    C18715d c18715dM24829d = C18715d.m24829d();
                    Context context = manageCollaboratorsFragment.getContext();
                    c18715dM24829d.getClass();
                    C18715d.m24834i(context);
                } else if (num != null && num.intValue() == 12) {
                    ArrayList<C11378b.d> arrayList3 = new ArrayList<>(1);
                    C11378b.c cVarM3638d3 = C2282P.m3638d(arrayList3, new C11378b.d(manageCollaboratorsFragment.getString(R.string.ok), new ViewOnClickListenerC10940V()));
                    cVarM3638d3.f41406a = manageCollaboratorsFragment.getString(R.string.collab_error_title_maxusers);
                    cVarM3638d3.f41407b = manageCollaboratorsFragment.getString(R.string.collab_error_message_maxusers);
                    cVarM3638d3.f41408c = arrayList3;
                    C11378b.m15723e1(cVarM3638d3).show(manageCollaboratorsFragment.getChildFragmentManager(), "b");
                }
                return Unit.f64582a;
            case 4:
                ((InterfaceC21222a) obj2).invoke();
                return Unit.f64582a;
            case 5:
                Uri uri = (Uri) obj;
                float f10 = SocialEditProfileOptionsFragment.f51412g;
                C19981l.m26525g(uri, "uri");
                SocialEditProfileOptionsFragment.m19137h1((SocialEditProfileOptionsFragment) obj2, null, uri, 1);
                return Unit.f64582a;
            case 6:
                C18596b c18596b = (C18596b) obj2;
                c18596b.f59947e.m5564d();
                return new C18601g(c18596b);
            case 7:
                C19081x c19081x = (C19081x) obj;
                ((InterfaceC9700m1) obj2).mo14034e(C4446c.m6775m(c19081x, false));
                c19081x.m25297a();
                return Unit.f64582a;
            default:
                InterfaceC20971L0 interfaceC20971L0 = (InterfaceC20971L0) obj;
                C19981l.m26523e(interfaceC20971L0, "null cannot be cast to non-null type androidx.compose.material3.internal.ParentSemanticsNode");
                C24818j0 c24818j0 = (C24818j0) interfaceC20971L0;
                c24818j0.f84466M = true;
                c24818j0.f84465L.invoke((InterfaceC24253L) obj2);
                C21008k.m27770g(c24818j0).m27572Q();
                return Boolean.FALSE;
        }
    }
}
