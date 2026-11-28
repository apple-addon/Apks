package p421uc;

import Gj.A;
import O2.e;
import O2.h;
import Z2.AbstractC2753f0;
import android.content.Context;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.events.RecentlyPlayedUpdateEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.widget.RecentlyPlayedWidgetProvider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p020ai.q;
import p020ai.r;
import p248lh.b;
import p263mc.AbstractC5494m;
import p263mc.C5490i;
import p263mc.H;
import p263mc.O;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class J extends AbstractC5494m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final J f76574c = new J();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f76575d = J.class.getSimpleName();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e.a<String> f76576e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final e.a<String> f76577f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Class<?> f76578g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f76579h;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public final void onEventMainThread(RecentlyPlayedUpdateEvent event) {
            l.g(event, "event");
            J j10 = J.f76574c;
            j10.getClass();
            AbstractC5494m.g(j10, null, null, 3);
        }
    }

    static {
        Object objA;
        e.a<String> aVarD = h.d("recently-played-widget-cache");
        f76576e = aVarD;
        f76577f = aVarD;
        f76578g = RecentlyPlayedWidgetProvider.class;
        f76579h = new a();
        try {
            i();
            objA = Unit.f62964a;
        } catch (Throwable th2) {
            objA = r.a(th2);
        }
        if (q.a(objA) != null) {
            f76574c.getClass();
        }
    }

    public static void i() {
        O o10 = O.f65263a;
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        Context contextA = AppleMusicApplication.a.a();
        o10.getClass();
        int[] iArrD = O.d(contextA, f76578g);
        if (iArrD == null || iArrD.length == 0) {
            return;
        }
        b bVarB = b.b();
        a aVar = f76579h;
        if (bVarB.e(aVar)) {
            return;
        }
        bVarB.j(0, aVar, false);
    }

    @Override // p263mc.AbstractC5494m
    public final e.a<String> a() {
        return f76577f;
    }

    @Override // p263mc.AbstractC5494m
    public final Class<?> b() {
        return f76578g;
    }

    @Override // p263mc.AbstractC5494m
    public final String d() {
        return f76575d;
    }

    @Override // p263mc.AbstractC5494m
    public final AbstractC2753f0 e() {
        return C6297e.f76598c;
    }

    @Override // p263mc.AbstractC5494m
    public final Object f(boolean z10, C5490i c5490i) {
        return k(z10, c5490i);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0021  */
    public final ArrayList j(List list) {
        String title;
        H h3;
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MediaEntity mediaEntity = (MediaEntity) it.next();
            String id2 = mediaEntity.getId();
            if (id2 == null || (title = mediaEntity.getTitle()) == null) {
                h3 = null;
            } else {
                String str = !A.Q(title) ? title : null;
                if (str == null) {
                    h3 = null;
                } else {
                    h3 = new H(id2, str, mediaEntity.getImageUrl(), mediaEntity, mediaEntity.isExplicit(), mediaEntity.getSubtitle());
                }
            }
            if (h3 != null) {
                arrayList.add(h3);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0081, code lost:
    
        if (r7 == r9) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x008f, code lost:
    
        if (r7 == r9) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.io.Serializable k(boolean r8, p150gi.c r9) {
        /*
            Method dump skipped, instruction units count: 201
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p421uc.J.k(boolean, gi.c):java.io.Serializable");
    }
}
