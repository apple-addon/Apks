package p212K;

import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment;
import com.apple.android.music.common.actionsheet.DialogC11724v;
import com.apple.android.music.common.actionsheet.lyrics.C11706g;
import com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment;
import com.apple.android.music.common.actionsheet.lyrics.ViewOnLayoutChangeListenerC11707h;
import com.apple.android.music.settings2.model.AbstractC15100b;
import com.apple.mediaservices.amsuikit.pageview.controls.PhoneNumberFieldKt;
import com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p419U0.C6544d;
import p437V.C6917S;
import p438V0.InterfaceC6976W;
import p438V0.InterfaceC7016x;
import p478X0.InterfaceC7566c;
import p803oi.InterfaceC21233l;
import p902ui.C23539j;
import p920w0.C23953M4;
import p984z0.C25506A0;

/* JADX INFO: renamed from: K.n1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3033n1 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9860a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f9861b;

    public /* synthetic */ C3033n1(Object obj, int i10) {
        this.f9860a = i10;
        this.f9861b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) throws NoSuchMethodException, ClassNotFoundException {
        Object obj2 = this.f9861b;
        switch (this.f9860a) {
            case 0:
                float fFloatValue = ((Float) obj).floatValue();
                C3039p1 c3039p1 = (C3039p1) obj2;
                float fMo31950p = c3039p1.f9871a.mo31950p() + fFloatValue + c3039p1.f9876f;
                float fM29859g = C23539j.m29859g(fMo31950p, 0.0f, c3039p1.f9875e.mo31950p());
                boolean z10 = fMo31950p == fM29859g;
                C25506A0 c25506a0 = c3039p1.f9871a;
                float fMo31950p2 = fM29859g - c25506a0.mo31950p();
                int iRound = Math.round(fMo31950p2);
                c25506a0.mo31949f(c25506a0.mo31950p() + iRound);
                c3039p1.f9876f = fMo31950p2 - iRound;
                if (!z10) {
                    fFloatValue = fMo31950p2;
                }
                return Float.valueOf(fFloatValue);
            case 1:
                int iIntValue = ((Integer) obj).intValue();
                AbstractC15100b.a aVar = (AbstractC15100b.a) obj2;
                return aVar.f51306a + "_" + iIntValue + "_" + aVar.f51308c.get(iIntValue).mo19119a();
            case 2:
                return Integer.valueOf(((C6917S) obj2).m9310c(((Integer) obj).intValue()));
            case 3:
                Uri uri = (Uri) obj;
                HashMap<String, String> map = PlaylistEditCoverFragment.f40012g;
                C19981l.m26525g(uri, "uri");
                ((PlaylistEditCoverFragment) obj2).m15511x1().updatePlaylistWithCroppedImage(uri);
                return Unit.f64582a;
            case 4:
                DialogC11724v dialogC11724v = (DialogC11724v) obj;
                String str = ShareLyricsActionSheetFragment.f42162b0;
                ShareLyricsActionSheetFragment shareLyricsActionSheetFragment = (ShareLyricsActionSheetFragment) obj2;
                dialogC11724v.f42319U.m22251x(new C11706g(dialogC11724v, shareLyricsActionSheetFragment));
                View view = shareLyricsActionSheetFragment.getView();
                if (view != null) {
                    if (!view.isLaidOut() || view.isLayoutRequested()) {
                        view.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC11707h(dialogC11724v, shareLyricsActionSheetFragment));
                    } else {
                        Window window = dialogC11724v.getWindow();
                        if (window != null) {
                            window.setNavigationBarColor(shareLyricsActionSheetFragment.requireContext().getColor(R.color.background_color_layer1));
                        }
                        dialogC11724v.f42319U.m22239M(3);
                    }
                }
                return Unit.f64582a;
            case 5:
                Integer num = (Integer) obj;
                View view2 = (View) obj2;
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.topMargin = num.intValue();
                view2.setLayoutParams(marginLayoutParams);
                return Unit.f64582a;
            case 6:
                return PhoneNumberFieldKt.PhoneNumberField$lambda$3$lambda$2((InterfaceC21233l) obj2, (String) obj);
            case 7:
                return Boolean.valueOf(UIKitView.removeFromSuperview$lambda$15((UIKitView) obj2, (UIKitView) obj));
            case 8:
                InterfaceC7566c drawWithContent = (InterfaceC7566c) obj;
                C19981l.m26525g(drawWithContent, "$this$drawWithContent");
                InterfaceC7016x interfaceC7016xM10019a = drawWithContent.mo10004E1().m10019a();
                interfaceC7016xM10019a.mo9419n(new C6544d(0.0f, 0.0f, Float.intBitsToFloat((int) (drawWithContent.mo10050c() >> 32)), Float.intBitsToFloat((int) (drawWithContent.mo10050c() & 4294967295L))), (InterfaceC6976W) obj2);
                drawWithContent.mo10035Z1();
                interfaceC7016xM10019a.mo9412g();
                return Unit.f64582a;
            default:
                C23953M4 c23953m4 = (C23953M4) obj2;
                c23953m4.m30296b(0.0f);
                c23953m4.f80175o.invoke();
                return Unit.f64582a;
        }
    }
}
