package com.apple.mediaservices.amskit.webcontainers.action;

import Qj.j0;
import android.content.Context;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.BillingMode;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.webcontainers.IWebAction;
import com.apple.mediaservices.amskit.webcontainers.WebClientContext;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p020ai.n;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JI\u0010\u0010\u001a\"\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0018\u00010\nj\u0004\u0018\u0001`\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/action/AndroidBuyAction;", "", "<init>", "()V", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "LQj/j0;", "Ljava/lang/ref/WeakReference;", "Landroid/content/Context;", "activityContextHint", "Lkotlin/Function2;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;", "Lcom/apple/mediaservices/amskit/webcontainers/WebActionFactory;", "makeFactory", "(Lcom/apple/mediaservices/amskit/AMSKit;LQj/j0;)Loi/p;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndroidBuyAction {
    public static final AndroidBuyAction INSTANCE = new AndroidBuyAction();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BillingMode.values().length];
            try {
                iArr[BillingMode.PlayStore.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BillingMode.Apple.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BillingMode.None.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private AndroidBuyAction() {
    }

    public final p<AMSAnyMap, WebClientContext, Expected<IWebAction>> makeFactory(AMSKit amsKit, j0<WeakReference<Context>> activityContextHint) {
        l.g(amsKit, "amsKit");
        l.g(activityContextHint, "activityContextHint");
        int i10 = WhenMappings.$EnumSwitchMapping$0[amsKit.getAndroidOptions().getBillingMode().ordinal()];
        if (i10 == 1) {
            return PlayStoreBuyAction.INSTANCE.makeFactory(amsKit, activityContextHint);
        }
        if (i10 == 2) {
            return AppleBuyAction.INSTANCE.makeFactory();
        }
        if (i10 == 3) {
            return null;
        }
        throw new n();
    }
}
