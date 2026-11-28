package p483X5;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Bitmap;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p654g6.C18675a;
import p654g6.C18678d;
import p654g6.C18679e;
import p654g6.C18680f;
import p654g6.InterfaceC18676b;
import p775n6.C20758g;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: X5.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7665d extends AbstractC19983n implements InterfaceC21222a<InterfaceC18676b> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC7668g.a f26149a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7665d(InterfaceC7668g.a aVar) {
        super(0);
        this.f26149a = aVar;
    }

    @Override // p803oi.InterfaceC21222a
    public final InterfaceC18676b invoke() {
        int i10;
        int largeMemoryClass;
        Context context = this.f26149a.f26152a;
        Bitmap.Config[] configArr = C20758g.f67397a;
        double d10 = 0.2d;
        try {
            Object systemService = context.getSystemService((Class<Object>) ActivityManager.class);
            C19981l.m26522d(systemService);
            if (((ActivityManager) systemService).isLowRamDevice()) {
                d10 = 0.15d;
            }
        } catch (Exception unused) {
        }
        C18680f c18680f = new C18680f();
        if (d10 > 0.0d) {
            Bitmap.Config[] configArr2 = C20758g.f67397a;
            try {
                Object systemService2 = context.getSystemService((Class<Object>) ActivityManager.class);
                C19981l.m26522d(systemService2);
                ActivityManager activityManager = (ActivityManager) systemService2;
                largeMemoryClass = (context.getApplicationInfo().flags & 1048576) != 0 ? activityManager.getLargeMemoryClass() : activityManager.getMemoryClass();
            } catch (Exception unused2) {
                largeMemoryClass = 256;
            }
            double d11 = 1024;
            i10 = (int) (d10 * ((double) largeMemoryClass) * d11 * d11);
        } else {
            i10 = 0;
        }
        return new C18678d(i10 > 0 ? new C18679e(i10, c18680f) : new C18675a(c18680f), c18680f);
    }
}
