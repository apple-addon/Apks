package com.apple.mediaservices.amskit.purchase.google;

import Nj.C1709l;
import Nj.G;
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
import com.android.billingclient.api.b;
import com.android.billingclient.api.d;
import com.apple.android.music.library3.W;
import com.google.android.gms.internal.play_billing.A2;
import com.google.android.gms.internal.play_billing.C;
import com.google.android.gms.internal.play_billing.InterfaceC4760f;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p377s6.A;
import p377s6.C6263g;
import p377s6.C6265i;
import p377s6.InterfaceC6264h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "Ls6/i;", "<anonymous>", "(LNj/G;)Ls6/i;"}, k = 3, mv = {2, 1, 0})
@e(c = "com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$showInAppMessages$3$1", f = "GooglePurchaseTask.kt", l = {582}, m = "invokeSuspend")
public final class GooglePurchaseTask$showInAppMessages$3$1 extends i implements p<G, Continuation<? super C6265i>, Object> {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ C6263g $params;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ GooglePurchaseTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GooglePurchaseTask$showInAppMessages$3$1(GooglePurchaseTask googlePurchaseTask, Activity activity, C6263g c6263g, Continuation<? super GooglePurchaseTask$showInAppMessages$3$1> continuation) {
        super(2, continuation);
        this.this$0 = googlePurchaseTask;
        this.$activity = activity;
        this.$params = c6263g;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GooglePurchaseTask$showInAppMessages$3$1(this.this$0, this.$activity, this.$params, continuation);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        d dVar;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            return obj;
        }
        r.b(obj);
        GooglePurchaseTask googlePurchaseTask = this.this$0;
        final Activity activity = this.$activity;
        C6263g c6263g = this.$params;
        this.L$0 = googlePurchaseTask;
        this.L$1 = activity;
        this.L$2 = c6263g;
        this.label = 1;
        final C1709l c1709l = new C1709l(1, W.c(this));
        c1709l.s();
        com.android.billingclient.api.a aVar2 = googlePurchaseTask.billingClient;
        InterfaceC6264h interfaceC6264h = new InterfaceC6264h() { // from class: com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$showInAppMessages$3$1$1$launchResult$1
            @Override // p377s6.InterfaceC6264h
            public final void onInAppMessageResponse(C6265i result) {
                l.g(result, "result");
                if (c1709l.isActive()) {
                    c1709l.resumeWith(result);
                }
            }
        };
        final com.android.billingclient.api.b bVar = (com.android.billingclient.api.b) aVar2;
        if (!bVar.H()) {
            int i11 = C.f53942a;
            Log.isLoggable("BillingClient", 5);
            dVar = com.android.billingclient.api.i.f37737j;
        } else if (bVar.f37648q) {
            View viewFindViewById = activity.findViewById(R.id.content);
            IBinder windowToken = viewFindViewById.getWindowToken();
            if (windowToken == null) {
                int i12 = C.f53942a;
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
            bundle.putString("playBillingLibraryVersion", bVar.f37635c);
            String str = bVar.f37636d;
            if (str != null) {
                bundle.putString("playBillingLibraryWrapperVersion", str);
            }
            bundle.putIntegerArrayList("KEY_CATEGORY_IDS", c6263g.f75285a);
            if (!TextUtils.isEmpty(null)) {
                bundle.putString("accountName", null);
            }
            Handler handler = bVar.f37637e;
            final A a10 = new A(bVar, handler, interfaceC6264h);
            com.android.billingclient.api.b.h(new Callable() { // from class: s6.x
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    InterfaceC4760f interfaceC4760f;
                    b bVar2 = bVar;
                    Bundle bundle2 = bundle;
                    Activity activity2 = activity;
                    A a11 = a10;
                    try {
                        synchronized (bVar2.f37633a) {
                            interfaceC4760f = bVar2.f37641i;
                        }
                        if (interfaceC4760f == null) {
                            bVar2.A(-1, A2.SERVICE_RESET_TO_NULL, null);
                            return null;
                        }
                        interfaceC4760f.d2(bVar2.f37639g.getPackageName(), bundle2, new F(new WeakReference(activity2), a11));
                        return null;
                    } catch (DeadObjectException e10) {
                        bVar2.A(-1, A2.SERVICE_CALL_EXCEPTION, e10);
                        return null;
                    } catch (Exception e11) {
                        bVar2.A(6, A2.SERVICE_CALL_EXCEPTION, e11);
                        return null;
                    }
                }
            }, 5000L, null, handler, bVar.g());
            dVar = com.android.billingclient.api.i.f37736i;
        } else {
            int i13 = C.f53942a;
            Log.isLoggable("BillingClient", 5);
            dVar = com.android.billingclient.api.i.f37746t;
        }
        l.f(dVar, "showInAppMessages(...)");
        GooglePurchaseTaskKt.requireSuccessfulBillingResult(dVar, "showInAppMessages");
        Object objR = c1709l.r();
        return objR == aVar ? aVar : objR;
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super C6265i> continuation) {
        return ((GooglePurchaseTask$showInAppMessages$3$1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }
}
