package Dg;

import android.content.Context;
import android.util.Log;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;
import p443vg.E;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f2880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f2881b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f2882c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p133g1.c f2883d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f2884e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f2885f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final E f2886g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicReference<d> f2887h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicReference<Ve.l<d>> f2888i;

    public h(Context context, k kVar, p133g1.c cVar, i iVar, a aVar, c cVar2, E e10) {
        AtomicReference<d> atomicReference = new AtomicReference<>();
        this.f2887h = atomicReference;
        this.f2888i = new AtomicReference<>(new Ve.l());
        this.f2880a = context;
        this.f2881b = kVar;
        this.f2883d = cVar;
        this.f2882c = iVar;
        this.f2884e = aVar;
        this.f2885f = cVar2;
        this.f2886g = e10;
        atomicReference.set(b.b(cVar));
    }

    public final d a(e eVar) {
        try {
            if (e.SKIP_CACHE_LOOKUP.equals(eVar)) {
                return null;
            }
            JSONObject jSONObjectC = this.f2884e.c();
            if (jSONObjectC == null) {
                Log.isLoggable("FirebaseCrashlytics", 3);
                return null;
            }
            i iVar = this.f2882c;
            iVar.getClass();
            d dVarA = (jSONObjectC.getInt("settings_version") != 3 ? new b() : new l()).a((p133g1.c) iVar.f2889a, jSONObjectC);
            jSONObjectC.toString();
            Log.isLoggable("FirebaseCrashlytics", 3);
            this.f2883d.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (!e.IGNORE_CACHE_EXPIRATION.equals(eVar) && dVarA.f2869c < jCurrentTimeMillis) {
                Log.isLoggable("FirebaseCrashlytics", 2);
                return null;
            }
            try {
                Log.isLoggable("FirebaseCrashlytics", 2);
                return dVarA;
            } catch (Exception unused) {
                return dVarA;
            }
        } catch (Exception unused2) {
            return null;
        }
    }

    public final d b() {
        return this.f2887h.get();
    }
}
