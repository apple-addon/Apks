package com.apple.mediaservices.amskit.webcontainers.action;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.datastorage.AMSAny;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.webcontainers.IWebAction;
import com.apple.mediaservices.amskit.webcontainers.WebActionContext;
import com.apple.mediaservices.amskit.webcontainers.WebClientContext;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import org.json.JSONException;
import org.json.JSONObject;
import p000A.C0001b;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000f\u001a\u00020\u0010H\u0096@¢\u0006\u0002\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0013"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/action/OpenApplicationAction;", "Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;", "intent", "Landroid/content/Intent;", "androidContext", "Landroid/content/Context;", "<init>", "(Landroid/content/Intent;Landroid/content/Context;)V", "getIntent", "()Landroid/content/Intent;", "getAndroidContext", "()Landroid/content/Context;", "runAction", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAny;", "webActionContext", "Lcom/apple/mediaservices/amskit/webcontainers/WebActionContext;", "(Lcom/apple/mediaservices/amskit/webcontainers/WebActionContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class OpenApplicationAction implements IWebAction {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Context androidContext;
    private final Intent intent;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u000eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\f\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u0006j\u0002`\u000b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\r¨\u0006\u000f"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/action/OpenApplicationAction$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "androidContext", "Lkotlin/Function2;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;", "Lcom/apple/mediaservices/amskit/webcontainers/WebActionFactory;", "makeFactory", "(Landroid/content/Context;)Loi/p;", "Factory", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000f"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/action/OpenApplicationAction$Companion$Factory;", "", "androidContext", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getAndroidContext", "()Landroid/content/Context;", "run", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;", "data", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "ignore", "Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Factory {
            private final Context androidContext;

            public Factory(Context androidContext) {
                C19981l.m26525g(androidContext, "androidContext");
                this.androidContext = androidContext;
            }

            public final Context getAndroidContext() {
                return this.androidContext;
            }

            public final Expected<IWebAction> run(AMSAnyMap data, WebClientContext ignore) throws JSONException {
                C19981l.m26525g(data, "data");
                C19981l.m26525g(ignore, "ignore");
                JSONObject jSONObject = new JSONObject(AMSAnyMap.toJson$default(data, null, 1, null));
                if (!C19981l.m26521c(jSONObject.getString("actionClass"), "AMSOpenApplicationAction")) {
                    throw new IllegalArgumentException("incorrect action class");
                }
                String string = jSONObject.getString("bundleIdentifier");
                PackageManager packageManager = this.androidContext.getPackageManager();
                C19981l.m26524f(packageManager, "getPackageManager(...)");
                Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(string);
                if (launchIntentForPackage == null) {
                    return Expected.INSTANCE.failure(new AMSException(AMSException.ErrorCode.notFound, AMSException.Category.Generic, C0001b.m5e("failed to get intent for bundleIdentifier=", string), (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C19976g) null));
                }
                launchIntentForPackage.addFlags(268435456);
                return Expected.INSTANCE.success(new OpenApplicationAction(launchIntentForPackage, this.androidContext));
            }
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final InterfaceC21237p<AMSAnyMap, WebClientContext, Expected<IWebAction>> makeFactory(Context androidContext) {
            C19981l.m26525g(androidContext, "androidContext");
            return new OpenApplicationAction$Companion$makeFactory$1(new Factory(androidContext));
        }

        private Companion() {
        }
    }

    public OpenApplicationAction(Intent intent, Context androidContext) {
        C19981l.m26525g(intent, "intent");
        C19981l.m26525g(androidContext, "androidContext");
        this.intent = intent;
        this.androidContext = androidContext;
    }

    public final Context getAndroidContext() {
        return this.androidContext;
    }

    public final Intent getIntent() {
        return this.intent;
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebAction
    public Object runAction(WebActionContext webActionContext, Continuation<? super Expected<AMSAny>> continuation) {
        this.androidContext.startActivity(this.intent);
        return Expected.INSTANCE.success(new AMSAny(true));
    }
}
