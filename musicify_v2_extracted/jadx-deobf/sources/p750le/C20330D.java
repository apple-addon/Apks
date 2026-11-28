package p750le;

import ae.AbstractC8502l;
import com.google.android.gms.common.api.internal.AbstractC16481a;
import com.google.android.gms.common.api.internal.BasePendingResult;
import ke.AbstractC19925f;
import p144Ge.HandlerC1671f;

/* JADX INFO: renamed from: le.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20330D extends C20381u {

    /* JADX INFO: renamed from: b */
    public final AbstractC19925f f65986b;

    public C20330D(AbstractC19925f abstractC19925f) {
        this.f65986b = abstractC19925f;
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC16481a m26802a(AbstractC8502l abstractC8502l) {
        AbstractC19925f abstractC19925f = this.f65986b;
        abstractC19925f.getClass();
        boolean z10 = true;
        if (!abstractC8502l.f54277l && !((Boolean) BasePendingResult.f54265m.get()).booleanValue()) {
            z10 = false;
        }
        abstractC8502l.f54277l = z10;
        C20360e c20360e = abstractC19925f.f64493k;
        c20360e.getClass();
        C20335I c20335i = new C20335I(new C20346U(abstractC8502l), c20360e.f66056j.get(), abstractC19925f);
        HandlerC1671f handlerC1671f = c20360e.f66046H;
        handlerC1671f.sendMessage(handlerC1671f.obtainMessage(4, c20335i));
        return abstractC8502l;
    }
}
