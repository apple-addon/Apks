package O4;

import E1.C1049h;
import I.C1257p;
import android.content.Context;
import android.content.ContextWrapper;
import com.apple.android.music.mli.MLIViewModel;
import com.apple.mediaservices.amskit.accounts.AccountProvider;
import com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderImpl;
import com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask;
import kotlin.Unit;
import p311p0.g0;
import p377s6.C6263g;

/* JADX INFO: renamed from: O4.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1791a implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14707a;

    public /* synthetic */ C1791a(int i10) {
        this.f14707a = i10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f14707a) {
            case 0:
                Context it = (Context) obj;
                kotlin.jvm.internal.l.g(it, "it");
                if (it instanceof ContextWrapper) {
                    return ((ContextWrapper) it).getBaseContext();
                }
                return null;
            case 1:
                g0 g0Var = (g0) obj;
                String str = g0Var.f67633g.f86347b;
                long j10 = g0Var.f67632f;
                int i10 = p507z1.W.f86328c;
                int iG = Fi.i.g((int) (j10 & 4294967295L), str);
                if (iG != -1) {
                    return new C1049h(0, iG - ((int) (4294967295L & g0Var.f67632f)));
                }
                return null;
            case 2:
                return MLIViewModel.postBannerAction$lambda$0((Q7.e) obj);
            case 3:
                return Unit.f62964a;
            case 4:
                return AccountProvider.getCookieProvider$lambda$0((HTTPCookieProviderImpl) obj);
            case 5:
                return GooglePurchaseTask.showInAppMessages$lambda$17((C6263g.a) obj);
            default:
                C1257p c1257p = (C1257p) obj;
                float f10 = c1257p.f6814a;
                return new U0.c((((long) Float.floatToRawIntBits(c1257p.f6815b)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32));
        }
    }
}
