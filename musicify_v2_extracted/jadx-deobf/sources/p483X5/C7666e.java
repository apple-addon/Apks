package p483X5;

import android.content.Context;
import android.graphics.Bitmap;
import java.io.File;
import kotlin.jvm.internal.AbstractC19983n;
import li.C20405d;
import p545a6.C8427f;
import p545a6.InterfaceC8422a;
import p775n6.C20758g;
import p775n6.C20762k;
import p803oi.InterfaceC21222a;
import p939wk.C24762z;

/* JADX INFO: renamed from: X5.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7666e extends AbstractC19983n implements InterfaceC21222a<InterfaceC8422a> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC7668g.a f26150a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7666e(InterfaceC7668g.a aVar) {
        super(0);
        this.f26150a = aVar;
    }

    @Override // p803oi.InterfaceC21222a
    public final InterfaceC8422a invoke() {
        C8427f c8427fM10934a;
        C20762k c20762k = C20762k.f67410a;
        Context context = this.f26150a.f26152a;
        synchronized (c20762k) {
            try {
                c8427fM10934a = C20762k.f67411b;
                if (c8427fM10934a == null) {
                    InterfaceC8422a.a aVar = new InterfaceC8422a.a();
                    Bitmap.Config[] configArr = C20758g.f67397a;
                    File cacheDir = context.getCacheDir();
                    if (cacheDir == null) {
                        throw new IllegalStateException("cacheDir == null");
                    }
                    cacheDir.mkdirs();
                    File fileM26885k = C20405d.m26885k(cacheDir);
                    String str = C24762z.f84300b;
                    aVar.f29183a = C24762z.a.m30849b(fileM26885k);
                    c8427fM10934a = aVar.m10934a();
                    C20762k.f67411b = c8427fM10934a;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c8427fM10934a;
    }
}
