package p046c0;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import java.util.List;
import kotlin.Unit;
import p068d0.a;
import p090e0.g;
import p308oi.l;
import p507z1.W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {
    public static final void a(a aVar, final Context context, final boolean z10, final CharSequence charSequence, final long j10) {
        if (W.d(j10) || charSequence.length() == 0) {
            return;
        }
        PackageManager packageManager = context.getPackageManager();
        List list = (List) b.f36358a.invoke(context);
        if (list.isEmpty()) {
            return;
        }
        aVar.a();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            final ResolveInfo resolveInfo = (ResolveInfo) list.get(i10);
            aVar.f56508a.g(new p090e0.d(new p090e0.a(i10), resolveInfo.loadLabel(packageManager).toString(), 0, new l() { // from class: c0.c
                @Override // p308oi.l
                public final Object invoke(Object obj) {
                    a aVar2 = b.f36359b;
                    Boolean boolValueOf = Boolean.valueOf(z10);
                    W w = new W(j10);
                    aVar2.k(context, resolveInfo, boolValueOf, charSequence, w);
                    ((g) obj).close();
                    return Unit.f62964a;
                }
            }));
        }
        aVar.a();
    }
}
