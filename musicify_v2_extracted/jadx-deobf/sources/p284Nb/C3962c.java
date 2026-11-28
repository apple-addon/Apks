package p284Nb;

import com.apple.android.music.storeapi.model.responses.subscription.FairplaySubscriptionStatus;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: Nb.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.requests.subscription.FairplaySubscriptionStatusRequestKt", m24904f = "FairplaySubscriptionStatusRequest.kt", m24905l = {46}, m24906m = "fetchFairplaySubscriptionStatus")
public final class C3962c extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public FairplaySubscriptionStatus.Companion f13530a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f13531b;

    /* JADX INFO: renamed from: c */
    public int f13532c;

    public C3962c() {
        throw null;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f13531b = obj;
        this.f13532c |= Integer.MIN_VALUE;
        return C3963d.m6055a(this);
    }
}
