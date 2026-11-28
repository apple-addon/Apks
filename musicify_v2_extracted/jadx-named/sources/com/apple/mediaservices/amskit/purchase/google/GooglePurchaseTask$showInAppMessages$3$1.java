package com.apple.mediaservices.amskit.purchase.google;

import ai.C8541r;
import android.R;
import android.app.Activity;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.android.billingclient.api.AbstractC10473a;
import com.android.billingclient.api.C10474b;
import com.android.billingclient.api.C10476d;
import com.android.billingclient.api.C10481i;
import com.apple.android.music.library3.C12957W;
import com.google.android.gms.internal.play_billing.C17307C;
import com.google.android.gms.internal.play_billing.EnumC17302A2;
import com.google.android.gms.internal.play_billing.InterfaceC17427f;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4111l;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;
import p868s6.C23063g;
import p868s6.C23065i;
import p868s6.InterfaceC23064h;
import p868s6.ResultReceiverC23031A;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "Ls6/i;", "<anonymous>", "(LNj/G;)Ls6/i;"}, m26488k = 3, m26489mv = {2, 1, 0})
@InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$showInAppMessages$3$1", m24904f = "GooglePurchaseTask.kt", m24905l = {582}, m24906m = "invokeSuspend")
public final class GooglePurchaseTask$showInAppMessages$3$1 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super C23065i>, Object> {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ C23063g $params;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ GooglePurchaseTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GooglePurchaseTask$showInAppMessages$3$1(GooglePurchaseTask googlePurchaseTask, Activity activity, C23063g c23063g, Continuation<? super GooglePurchaseTask$showInAppMessages$3$1> continuation) {
        super(2, continuation);
        this.this$0 = googlePurchaseTask;
        this.$activity = activity;
        this.$params = c23063g;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GooglePurchaseTask$showInAppMessages$3$1(this.this$0, this.$activity, this.$params, continuation);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) throws Throwable {
        C10476d c10476d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            return obj;
        }
        C8541r.m11034b(obj);
        GooglePurchaseTask googlePurchaseTask = this.this$0;
        final Activity activity = this.$activity;
        C23063g c23063g = this.$params;
        this.L$0 = googlePurchaseTask;
        this.L$1 = activity;
        this.L$2 = c23063g;
        this.label = 1;
        final C4111l c4111l = new C4111l(1, C12957W.m16698c(this));
        c4111l.m6245s();
        AbstractC10473a abstractC10473a = googlePurchaseTask.billingClient;
        InterfaceC23064h interfaceC23064h = new InterfaceC23064h() { // from class: com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$showInAppMessages$3$1$1$launchResult$1
            @Override // p868s6.InterfaceC23064h
            public final void onInAppMessageResponse(C23065i result) {
                C19981l.m26525g(result, "result");
                if (c4111l.isActive()) {
                    c4111l.resumeWith(result);
                }
            }
        };
        final C10474b c10474b = (C10474b) abstractC10473a;
        if (!c10474b.m15017H()) {
            int i11 = C17307C.f55387a;
            Log.isLoggable("BillingClient", 5);
            c10476d = C10481i.f38328j;
        } else if (c10474b.f38238q) {
            View viewFindViewById = activity.findViewById(R.id.content);
            IBinder windowToken = viewFindViewById.getWindowToken();
            if (windowToken == null) {
                int i12 = C17307C.f55387a;
                Log.isLoggable("BillingClient", 5);
            }
            Rect rect = new Rect();
            viewFindViewById.getGlobalVisibleRect(rect);
            final Bundle bundle = new Bundle();
            bundle.putBinder("KEY_WINDOW_TOKEN", windowToken);
            bundle.putInt("KEY_DIMEN_LEFT", rect.left);
            bundle.putInt("KEY_DIMEN_TOP", rect.top);
            bundle.putInt("KEY_DIMEN_RIGHT", rect.right);
            bundle.putInt("KEY_DIMEN_BOTTOM", rect.bottom);
            bundle.putString("playBillingLibraryVersion", c10474b.f38224c);
            String str = c10474b.f38225d;
            if (str != null) {
                bundle.putString("playBillingLibraryWrapperVersion", str);
            }
            bundle.putIntegerArrayList("KEY_CATEGORY_IDS", c23063g.f77013a);
            if (!TextUtils.isEmpty(null)) {
                bundle.putString("accountName", null);
            }
            Handler handler = c10474b.f38226e;
            final ResultReceiverC23031A resultReceiverC23031A = new ResultReceiverC23031A(c10474b, handler, interfaceC23064h);
            C10474b.m15005h(new Callable() { // from class: s6.x
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    InterfaceC17427f interfaceC17427f;
                    C10474b c10474b2 = c10474b;
                    Bundle bundle2 = bundle;
                    Activity activity2 = activity;
                    ResultReceiverC23031A resultReceiverC23031A2 = resultReceiverC23031A;
                    try {
                        synchronized (c10474b2.f38222a) {
                            interfaceC17427f = c10474b2.f38230i;
                        }
                        if (interfaceC17427f == null) {
                            c10474b2.m15010A(-1, EnumC17302A2.SERVICE_RESET_TO_NULL, null);
                            return null;
                        }
                        interfaceC17427f.mo22041d2(c10474b2.f38228g.getPackageName(), bundle2, new BinderC23036F(new WeakReference(activity2), resultReceiverC23031A2));
                        return null;
                    } catch (DeadObjectException e10) {
                        c10474b2.m15010A(-1, EnumC17302A2.SERVICE_CALL_EXCEPTION, e10);
                        return null;
                    } catch (Exception e11) {
                        c10474b2.m15010A(6, EnumC17302A2.SERVICE_CALL_EXCEPTION, e11);
                        return null;
                    }
                }
            }, 5000L, null, handler, c10474b.m15021g());
            c10476d = C10481i.f38327i;
        } else {
            int i13 = C17307C.f55387a;
            Log.isLoggable("BillingClient", 5);
            c10476d = C10481i.f38338t;
        }
        C19981l.m26524f(c10476d, "showInAppMessages(...)");
        GooglePurchaseTaskKt.requireSuccessfulBillingResult(c10476d, "showInAppMessages");
        Object objM6244r = c4111l.m6244r();
        return objM6244r == enumC18475a ? enumC18475a : objM6244r;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super C23065i> continuation) {
        return ((GooglePurchaseTask$showInAppMessages$3$1) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }
}
