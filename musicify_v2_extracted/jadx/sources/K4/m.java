package K4;

import F.C1093a;
import android.os.Bundle;
import android.os.IBinder;
import com.google.android.exoplayer2.util.Log;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ B.b f10611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f10612b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Bundle f10613c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g.d f10614d;

    public m(g.d dVar, B.b bVar, String str, Bundle bundle) {
        this.f10614d = dVar;
        this.f10611a = bVar;
        this.f10612b = str;
        this.f10613c = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10;
        int i11;
        int i12;
        int i13 = 0;
        while (true) {
            g.d dVar = this.f10614d;
            C1093a<IBinder, g.c> c1093a = g.this.f10569e;
            if (i13 >= c1093a.f3590c) {
                return;
            }
            g.c cVarL = c1093a.l(i13);
            if (cVarL.f10583d.equals(this.f10611a)) {
                dVar.getClass();
                HashMap<String, List<p448w2.b<IBinder, Bundle>>> map = cVarL.f10585f;
                String str = this.f10612b;
                List<p448w2.b<IBinder, Bundle>> list = map.get(str);
                if (list != null) {
                    for (p448w2.b<IBinder, Bundle> bVar : list) {
                        Bundle bundle = bVar.f80195b;
                        Bundle bundle2 = this.f10613c;
                        int i14 = bundle2 == null ? -1 : bundle2.getInt("android.media.browse.extra.PAGE", -1);
                        int i15 = bundle == null ? -1 : bundle.getInt("android.media.browse.extra.PAGE", -1);
                        int i16 = bundle2 == null ? -1 : bundle2.getInt("android.media.browse.extra.PAGE_SIZE", -1);
                        int i17 = bundle == null ? -1 : bundle.getInt("android.media.browse.extra.PAGE_SIZE", -1);
                        int i18 = Log.LOG_LEVEL_OFF;
                        if (i14 == -1 || i16 == -1) {
                            i10 = 0;
                            i11 = Integer.MAX_VALUE;
                        } else {
                            i10 = i14 * i16;
                            i11 = (i16 + i10) - 1;
                        }
                        if (i15 == -1 || i17 == -1) {
                            i12 = 0;
                        } else {
                            i12 = i15 * i17;
                            i18 = (i17 + i12) - 1;
                        }
                        if (i11 >= i12 && i18 >= i10) {
                            g.this.j(str, cVarL, bVar.f80195b, bundle2);
                        }
                    }
                }
            }
            i13++;
        }
    }
}
