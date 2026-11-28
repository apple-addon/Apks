package Df;

import I.AbstractC1262s;
import I.k1;
import I.l1;
import I.m1;
import I.o1;
import I.p1;
import android.content.Intent;
import android.os.ResultReceiver;
import android.util.Log;
import android.view.View;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.apple.android.music.common.B;
import com.google.android.gms.internal.play_billing.C;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import java.util.Objects;
import p468x2.InterfaceC6773q;
import p468x2.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements InterfaceC6773q, o1, Dh.e, p152h.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f2860a;

    public /* synthetic */ d(Object obj) {
        this.f2860a = obj;
    }

    @Override // I.o1, I.j1
    public boolean a() {
        ((p1) this.f2860a).getClass();
        return false;
    }

    @Override // Dh.e
    public void accept(Object obj) {
        String str = ((B) this.f2860a).f40332d;
        Objects.toString((Throwable) obj);
    }

    @Override // I.j1
    public long b(AbstractC1262s abstractC1262s, AbstractC1262s abstractC1262s2, AbstractC1262s abstractC1262s3) {
        return ((p1) this.f2860a).b(abstractC1262s, abstractC1262s2, abstractC1262s3);
    }

    @Override // p152h.b
    public void c(Object obj) {
        p152h.a aVar = (p152h.a) obj;
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.f2860a;
        proxyBillingActivityV2.getClass();
        Intent intent = aVar.f58946b;
        int i10 = C.e("ProxyBillingActivityV2", intent).f37672a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.f37620g0;
        if (resultReceiver != null) {
            resultReceiver.send(i10, intent == null ? null : intent.getExtras());
        }
        if (aVar.f58945a != -1 || i10 != 0) {
            Log.isLoggable("ProxyBillingActivityV2", 5);
        }
        proxyBillingActivityV2.finish();
    }

    @Override // I.j1
    public AbstractC1262s d(AbstractC1262s abstractC1262s, AbstractC1262s abstractC1262s2, AbstractC1262s abstractC1262s3) {
        return ((p1) this.f2860a).d(abstractC1262s, abstractC1262s2, abstractC1262s3);
    }

    @Override // p468x2.InterfaceC6773q
    public V f(View view, V v9) {
        int iA = v9.a();
        BaseTransientBottomBar baseTransientBottomBar = (BaseTransientBottomBar) this.f2860a;
        baseTransientBottomBar.f55043n = iA;
        baseTransientBottomBar.f55044o = v9.b();
        baseTransientBottomBar.f55045p = v9.c();
        baseTransientBottomBar.j();
        return v9;
    }

    @Override // I.j1
    public AbstractC1262s h(long j10, AbstractC1262s abstractC1262s, AbstractC1262s abstractC1262s2, AbstractC1262s abstractC1262s3) {
        return ((p1) this.f2860a).h(j10, abstractC1262s, abstractC1262s2, abstractC1262s3);
    }

    @Override // I.j1
    public AbstractC1262s i(long j10, AbstractC1262s abstractC1262s, AbstractC1262s abstractC1262s2, AbstractC1262s abstractC1262s3) {
        return ((p1) this.f2860a).i(j10, abstractC1262s, abstractC1262s2, abstractC1262s3);
    }

    public d(float f10, float f11, AbstractC1262s abstractC1262s) {
        int[] iArr = m1.f6799a;
        this.f2860a = new p1(abstractC1262s != null ? new k1(f10, f11, abstractC1262s) : new l1(f10, f11));
    }
}
