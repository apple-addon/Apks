package p293O;

import android.content.Context;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import bi.C10085x;
import com.apple.android.music.data.emoji.p584db.dao.EmojiSubGroupDao_Impl;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.bindings.Session;
import com.apple.mediaservices.amsuikit.pageview.sheets.SendSMSViewKt;
import com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebViewKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p660gk.C18831z;
import p790o5.InterfaceC21050a;
import p803oi.InterfaceC21233l;
import p984z0.InterfaceC25514D;
import p985z1.AbstractC25684o;
import p985z1.C25672c;

/* JADX INFO: renamed from: O.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4254u implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14441a;

    public /* synthetic */ C4254u(int i10) {
        this.f14441a = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f14441a) {
            case 0:
                if (((Context) ((InterfaceC25514D) obj).mo31679n(AndroidCompositionLocals_androidKt.f30409b)).getPackageManager().hasSystemFeature("android.software.leanback")) {
                    return C4257v.f14454b;
                }
                InterfaceC4251t.f14421a.getClass();
                return InterfaceC4251t.a.f14424c;
            case 1:
                return EmojiSubGroupDao_Impl.deleteAllRecord$lambda$5("DELETE FROM emoji_sub_group", (InterfaceC21050a) obj);
            case 2:
                return AMSKit.getSessionOrThrow$lambda$10((Session) obj);
            case 3:
                return SendSMSViewKt.SendSMSView$lambda$1$lambda$0((C18831z) obj);
            case 4:
                return Boolean.valueOf(UIKitAndroidWebViewKt.toWebResourceResponse$lambda$2((Pair) obj));
            case 5:
                C25672c.d annotation = (C25672c.d) obj;
                C19981l.m26525g(annotation, "annotation");
                return annotation.f88275a instanceof AbstractC25684o ? C10085x.f36819a : C0354c.m568l(annotation);
            default:
                return Unit.f64582a;
        }
    }
}
