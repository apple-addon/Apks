package com.google.android.gms.internal.cast;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.support.v4.media.session.MediaSessionCompat;
import androidx.mediarouter.media.MediaTransferReceiver;
import ge.C18721B;
import ge.C18732b;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import p020Ak.C0201s;
import p278N4.C3820a;
import p278N4.C3820a.c;
import p278N4.C3831l;
import p278N4.C3832m;
import p582ce.C10310c;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.Z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class BinderC16690Z extends AbstractBinderC16587M {

    /* JADX INFO: renamed from: m */
    public static final C18732b f54473m = new C18732b("MediaRouterProxy", null);

    /* JADX INFO: renamed from: f */
    public final C3832m f54474f;

    /* JADX INFO: renamed from: g */
    public final C10310c f54475g;

    /* JADX INFO: renamed from: h */
    public final HashMap f54476h;

    /* JADX INFO: renamed from: i */
    public final C16726d0 f54477i;

    /* JADX INFO: renamed from: j */
    public final boolean f54478j;

    /* JADX INFO: renamed from: k */
    public boolean f54479k;

    /* JADX INFO: renamed from: l */
    public boolean f54480l;

    public BinderC16690Z(Context context, C3832m c3832m, C10310c c10310c, C18721B c18721b) {
        super("com.google.android.gms.cast.framework.internal.IMediaRouter");
        this.f54476h = new HashMap();
        this.f54474f = c3832m;
        this.f54475g = c10310c;
        if (Build.VERSION.SDK_INT < 33) {
            return;
        }
        f54473m.m24856a("Set up MediaRouterParams based on module flag and CastOptions for Android T or above", new Object[0]);
        this.f54477i = new C16726d0(c10310c);
        Intent intent = new Intent(context, (Class<?>) MediaTransferReceiver.class);
        intent.setPackage(context.getPackageName());
        this.f54478j = !context.getPackageManager().queryBroadcastReceivers(intent, 0).isEmpty();
        this.f54479k = true;
        c18721b.m24840e(new String[]{"com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED"}).mo9662b(new C0201s(this));
    }

    /* JADX INFO: renamed from: A */
    public final boolean m20474A() {
        C10310c c10310c;
        return this.f54478j && this.f54479k && (c10310c = this.f54475g) != null && c10310c.f37836y;
    }

    /* JADX INFO: renamed from: M3 */
    public final void m20475M3(C3831l c3831l, int i10) {
        Set set = (Set) this.f54476h.get(c3831l);
        if (set == null) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            this.f54474f.m5889a(c3831l, (C3832m.a) it.next(), i10);
        }
    }

    /* JADX INFO: renamed from: N3 */
    public final void m20476N3(C3831l c3831l) {
        Set set = (Set) this.f54476h.get(c3831l);
        if (set == null) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            this.f54474f.m5890j((C3832m.a) it.next());
        }
    }

    /* JADX INFO: renamed from: j1 */
    public final void m20477j1(MediaSessionCompat mediaSessionCompat) {
        this.f54474f.getClass();
        C3832m.m5878b();
        C3820a c3820aM5879c = C3832m.m5879c();
        c3820aM5879c.f12869E = mediaSessionCompat;
        C3820a.c cVar = mediaSessionCompat != null ? c3820aM5879c.new c(mediaSessionCompat) : null;
        C3820a.c cVar2 = c3820aM5879c.f12868D;
        if (cVar2 != null) {
            cVar2.m5838a();
        }
        c3820aM5879c.f12868D = cVar;
        if (cVar != null) {
            c3820aM5879c.m5831o();
        }
    }
}
