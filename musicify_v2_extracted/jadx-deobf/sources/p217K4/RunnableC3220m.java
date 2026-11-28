package p217K4;

import android.os.Bundle;
import android.os.IBinder;
import com.google.android.exoplayer2.util.Log;
import java.util.HashMap;
import java.util.List;
import p108F.C1199a;
import p922w2.C24287b;

/* JADX INFO: renamed from: K4.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC3220m implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C3203B.b f10733a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f10734b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Bundle f10735c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractServiceC3214g.d f10736d;

    public RunnableC3220m(AbstractServiceC3214g.d dVar, C3203B.b bVar, String str, Bundle bundle) {
        this.f10736d = dVar;
        this.f10733a = bVar;
        this.f10734b = str;
        this.f10735c = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10;
        int i11;
        int i12;
        int i13 = 0;
        while (true) {
            AbstractServiceC3214g.d dVar = this.f10736d;
            C1199a<IBinder, AbstractServiceC3214g.c> c1199a = AbstractServiceC3214g.this.f10691e;
            if (i13 >= c1199a.f3600c) {
                return;
            }
            AbstractServiceC3214g.c cVarM2099l = c1199a.m2099l(i13);
            if (cVarM2099l.f10705d.equals(this.f10733a)) {
                dVar.getClass();
                HashMap<String, List<C24287b<IBinder, Bundle>>> map = cVarM2099l.f10707f;
                String str = this.f10734b;
                List<C24287b<IBinder, Bundle>> list = map.get(str);
                if (list != null) {
                    for (C24287b<IBinder, Bundle> c24287b : list) {
                        Bundle bundle = c24287b.f82022b;
                        Bundle bundle2 = this.f10735c;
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
                            AbstractServiceC3214g.this.m5070j(str, cVarM2099l, c24287b.f82022b, bundle2);
                        }
                    }
                }
            }
            i13++;
        }
    }
}
