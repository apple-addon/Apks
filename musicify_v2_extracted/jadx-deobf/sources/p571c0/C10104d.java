package p571c0;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import java.util.List;
import kotlin.Unit;
import p591d0.C18029a;
import p610e0.C18216a;
import p610e0.C18219d;
import p610e0.InterfaceC18222g;
import p803oi.InterfaceC21233l;
import p985z1.C25664W;

/* JADX INFO: renamed from: c0.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10104d {
    /* JADX INFO: renamed from: a */
    public static final void m14491a(C18029a c18029a, final Context context, final boolean z10, final CharSequence charSequence, final long j10) {
        if (C25664W.m31988d(j10) || charSequence.length() == 0) {
            return;
        }
        PackageManager packageManager = context.getPackageManager();
        List list = (List) C10102b.f36922a.invoke(context);
        if (list.isEmpty()) {
            return;
        }
        c18029a.m24017a();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            final ResolveInfo resolveInfo = (ResolveInfo) list.get(i10);
            c18029a.f58005a.m2024g(new C18219d(new C18216a(i10), resolveInfo.loadLabel(packageManager).toString(), 0, new InterfaceC21233l() { // from class: c0.c
                @Override // p803oi.InterfaceC21233l
                public final Object invoke(Object obj) {
                    C10101a c10101a = C10102b.f36923b;
                    Boolean boolValueOf = Boolean.valueOf(z10);
                    C25664W c25664w = new C25664W(j10);
                    c10101a.mo3070k(context, resolveInfo, boolValueOf, charSequence, c25664w);
                    ((InterfaceC18222g) obj).close();
                    return Unit.f64582a;
                }
            }));
        }
        c18029a.m24017a();
    }
}
