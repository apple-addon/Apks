package O;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao_Impl;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.bindings.Session;
import com.apple.mediaservices.amsuikit.pageview.sheets.SendSMSViewKt;
import com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebViewKt;
import kotlin.Pair;
import kotlin.Unit;
import p507z1.AbstractC7027o;
import p507z1.C7015c;

/* JADX INFO: renamed from: O.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1777u implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14260a;

    public /* synthetic */ C1777u(int i10) {
        this.f14260a = i10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f14260a) {
            case 0:
                if (((Context) ((p506z0.D) obj).n(AndroidCompositionLocals_androidKt.f29972b)).getPackageManager().hasSystemFeature("android.software.leanback")) {
                    return C1779v.f14273b;
                }
                InterfaceC1775t.f14241a.getClass();
                return InterfaceC1775t.a.f14244c;
            case 1:
                return EmojiSubGroupDao_Impl.deleteAllRecord$lambda$5("DELETE FROM emoji_sub_group", (p295o5.a) obj);
            case 2:
                return AMSKit.getSessionOrThrow$lambda$10((Session) obj);
            case 3:
                return SendSMSViewKt.SendSMSView$lambda$1$lambda$0((gk.z) obj);
            case 4:
                return Boolean.valueOf(UIKitAndroidWebViewKt.toWebResourceResponse$lambda$2((Pair) obj));
            case 5:
                C7015c.d annotation = (C7015c.d) obj;
                kotlin.jvm.internal.l.g(annotation, "annotation");
                return annotation.f86357a instanceof AbstractC7027o ? p042bi.x.f36258a : Bd.c.l(annotation);
            default:
                return Unit.f62964a;
        }
    }
}
