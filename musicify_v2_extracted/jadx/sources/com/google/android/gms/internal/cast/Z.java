package com.google.android.gms.internal.cast;

import N4.a.c;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.support.v4.media.session.MediaSessionCompat;
import androidx.mediarouter.media.MediaTransferReceiver;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import p060ce.C3203c;
import p146ge.C4993b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Z extends M {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final C4993b f53037m = new C4993b("MediaRouterProxy", null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final N4.m f53038f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C3203c f53039g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap f53040h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C4377d0 f53041i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f53042j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f53043k;
    public boolean l;

    public Z(Context context, N4.m mVar, C3203c c3203c, p146ge.B b10) {
        super("com.google.android.gms.cast.framework.internal.IMediaRouter");
        this.f53040h = new HashMap();
        this.f53038f = mVar;
        this.f53039g = c3203c;
        if (Build.VERSION.SDK_INT < 33) {
            return;
        }
        f53037m.a("Set up MediaRouterParams based on module flag and CastOptions for Android T or above", new Object[0]);
        this.f53041i = new C4377d0(c3203c);
        Intent intent = new Intent(context, (Class<?>) MediaTransferReceiver.class);
        intent.setPackage(context.getPackageName());
        this.f53042j = !context.getPackageManager().queryBroadcastReceivers(intent, 0).isEmpty();
        this.f53043k = true;
        b10.e(new String[]{"com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED"}).b(new Ak.s(this));
    }

    public final boolean A() {
        C3203c c3203c;
        return this.f53042j && this.f53043k && (c3203c = this.f53039g) != null && c3203c.f37255y;
    }

    public final void M3(N4.l lVar, int i10) {
        Set set = (Set) this.f53040h.get(lVar);
        if (set == null) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            this.f53038f.a(lVar, (N4.m.a) it.next(), i10);
        }
    }

    public final void N3(N4.l lVar) {
        Set set = (Set) this.f53040h.get(lVar);
        if (set == null) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            this.f53038f.j((N4.m.a) it.next());
        }
    }

    public final void j1(MediaSessionCompat mediaSessionCompat) {
        this.f53038f.getClass();
        N4.m.b();
        N4.a aVarC = N4.m.c();
        aVarC.f12715E = mediaSessionCompat;
        N4.a.c cVar = mediaSessionCompat != null ? aVarC.new c(mediaSessionCompat) : null;
        N4.a.c cVar2 = aVarC.f12714D;
        if (cVar2 != null) {
            cVar2.a();
        }
        aVarC.f12714D = cVar;
        if (cVar != null) {
            aVarC.o();
        }
    }
}
