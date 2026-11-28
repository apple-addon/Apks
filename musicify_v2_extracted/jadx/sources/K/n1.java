package K;

import V0.InterfaceC2557x;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment;
import com.apple.android.music.common.actionsheet.DialogC3430v;
import com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment;
import com.apple.mediaservices.amsuikit.pageview.controls.PhoneNumberFieldKt;
import com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView;
import java.util.HashMap;
import kotlin.Unit;
import p446w0.M4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n1 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f9749b;

    public /* synthetic */ n1(Object obj, int i10) {
        this.f9748a = i10;
        this.f9749b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) throws NoSuchMethodException, ClassNotFoundException {
        Object obj2 = this.f9749b;
        switch (this.f9748a) {
            case 0:
                float fFloatValue = ((Float) obj).floatValue();
                p1 p1Var = (p1) obj2;
                float fP = p1Var.f9759a.p() + fFloatValue + p1Var.f9764f;
                float fG = p425ui.j.g(fP, 0.0f, p1Var.f9763e.p());
                boolean z10 = fP == fG;
                p506z0.A0 a10 = p1Var.f9759a;
                float fP2 = fG - a10.p();
                int iRound = Math.round(fP2);
                a10.f(a10.p() + iRound);
                p1Var.f9764f = fP2 - iRound;
                if (!z10) {
                    fFloatValue = fP2;
                }
                return Float.valueOf(fFloatValue);
            case 1:
                int iIntValue = ((Integer) obj).intValue();
                com.apple.android.music.settings2.model.b.a aVar = (com.apple.android.music.settings2.model.b.a) obj2;
                return aVar.f49935a + "_" + iIntValue + "_" + aVar.f49937c.get(iIntValue).a();
            case 2:
                return Integer.valueOf(((V.S) obj2).c(((Integer) obj).intValue()));
            case 3:
                Uri uri = (Uri) obj;
                HashMap<String, String> map = PlaylistEditCoverFragment.f38841g;
                kotlin.jvm.internal.l.g(uri, "uri");
                ((PlaylistEditCoverFragment) obj2).x1().updatePlaylistWithCroppedImage(uri);
                return Unit.f62964a;
            case 4:
                DialogC3430v dialogC3430v = (DialogC3430v) obj;
                String str = ShareLyricsActionSheetFragment.f40971b0;
                ShareLyricsActionSheetFragment shareLyricsActionSheetFragment = (ShareLyricsActionSheetFragment) obj2;
                dialogC3430v.f41127U.x(new com.apple.android.music.common.actionsheet.lyrics.g(dialogC3430v, shareLyricsActionSheetFragment));
                View view = shareLyricsActionSheetFragment.getView();
                if (view != null) {
                    if (!view.isLaidOut() || view.isLayoutRequested()) {
                        view.addOnLayoutChangeListener(new com.apple.android.music.common.actionsheet.lyrics.h(dialogC3430v, shareLyricsActionSheetFragment));
                    } else {
                        Window window = dialogC3430v.getWindow();
                        if (window != null) {
                            window.setNavigationBarColor(shareLyricsActionSheetFragment.requireContext().getColor(R.color.background_color_layer1));
                        }
                        dialogC3430v.f41127U.M(3);
                    }
                }
                return Unit.f62964a;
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
                return Unit.f62964a;
            case 6:
                return PhoneNumberFieldKt.PhoneNumberField$lambda$3$lambda$2((p308oi.l) obj2, (String) obj);
            case 7:
                return Boolean.valueOf(UIKitView.removeFromSuperview$lambda$15((UIKitView) obj2, (UIKitView) obj));
            case 8:
                X0.c drawWithContent = (X0.c) obj;
                kotlin.jvm.internal.l.g(drawWithContent, "$this$drawWithContent");
                InterfaceC2557x interfaceC2557xA = drawWithContent.E1().a();
                interfaceC2557xA.n(new U0.d(0.0f, 0.0f, Float.intBitsToFloat((int) (drawWithContent.c() >> 32)), Float.intBitsToFloat((int) (drawWithContent.c() & 4294967295L))), (V0.W) obj2);
                drawWithContent.Z1();
                interfaceC2557xA.g();
                return Unit.f62964a;
            default:
                M4 m10 = (M4) obj2;
                m10.b(0.0f);
                m10.f78397o.invoke();
                return Unit.f62964a;
        }
    }
}
