package p161Hb;

import com.apple.android.music.storeapi.model.responses.PurchaseStatus;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: Hb.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.requests.private.PurchaseRequestKt", m24904f = "PurchaseRequest.kt", m24905l = {46}, m24906m = "executeBuyProductRequest")
public final class C1933u extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public PurchaseStatus.Companion f6267a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f6268b;

    /* JADX INFO: renamed from: c */
    public int f6269c;

    public C1933u() {
        throw null;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f6268b = obj;
        this.f6269c |= Integer.MIN_VALUE;
        return C1934v.m3225c(null, this);
    }
}
