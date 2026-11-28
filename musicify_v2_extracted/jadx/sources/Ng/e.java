package Ng;

import Ve.F;
import Ve.n;
import android.content.Context;
import android.util.Base64OutputStream;
import com.google.android.exoplayer2.C;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements g, h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f13442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f13443b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Pg.b<Xg.g> f13444c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set<f> f13445d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Executor f13446e;

    public e() {
        throw null;
    }

    public e(Context context, String str, Set<f> set, Pg.b<Xg.g> bVar, Executor executor) {
        this.f13442a = new d(context, str);
        this.f13445d = set;
        this.f13446e = executor;
        this.f13444c = bVar;
        this.f13443b = context;
    }

    @Override // Ng.g
    public final F a() {
        if (!p352r2.i.a(this.f13443b)) {
            return n.e("");
        }
        return n.c(this.f13446e, new Callable() { // from class: Ng.c
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String string;
                e eVar = this.f13439a;
                synchronized (eVar) {
                    try {
                        i iVar = (i) eVar.f13442a.get();
                        ArrayList arrayListC = iVar.c();
                        iVar.b();
                        JSONArray jSONArray = new JSONArray();
                        for (int i10 = 0; i10 < arrayListC.size(); i10++) {
                            j jVar = (j) arrayListC.get(i10);
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("agent", jVar.b());
                            jSONObject.put("dates", new JSONArray((Collection) jVar.a()));
                            jSONArray.put(jSONObject);
                        }
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("heartbeats", jSONArray);
                        jSONObject2.put("version", "2");
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        Base64OutputStream base64OutputStream = new Base64OutputStream(byteArrayOutputStream, 11);
                        try {
                            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(base64OutputStream);
                            try {
                                gZIPOutputStream.write(jSONObject2.toString().getBytes(C.UTF8_NAME));
                                gZIPOutputStream.close();
                                base64OutputStream.close();
                                string = byteArrayOutputStream.toString(C.UTF8_NAME);
                            } catch (Throwable th2) {
                                try {
                                    gZIPOutputStream.close();
                                } catch (Throwable th3) {
                                    th2.addSuppressed(th3);
                                }
                                throw th2;
                            }
                        } catch (Throwable th4) {
                            try {
                                base64OutputStream.close();
                            } catch (Throwable th5) {
                                th4.addSuppressed(th5);
                            }
                            throw th4;
                        }
                    } catch (Throwable th6) {
                        throw th6;
                    }
                }
                return string;
            }
        });
    }

    @Override // Ng.h
    public final synchronized h.a b() {
        boolean zG;
        long jCurrentTimeMillis = System.currentTimeMillis();
        i iVar = (i) this.f13442a.get();
        synchronized (iVar) {
            zG = iVar.g(jCurrentTimeMillis);
        }
        if (!zG) {
            return h.a.NONE;
        }
        synchronized (iVar) {
            String strD = iVar.d(System.currentTimeMillis());
            iVar.f13447a.edit().putString("last-used-date", strD).commit();
            iVar.f(strD);
        }
        return h.a.GLOBAL;
    }

    public final void c() {
        if (this.f13445d.size() <= 0) {
            n.e(null);
        } else if (!p352r2.i.a(this.f13443b)) {
            n.e(null);
        } else {
            n.c(this.f13446e, new Callable() { // from class: Ng.b
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    e eVar = this.f13438a;
                    synchronized (eVar) {
                        ((i) eVar.f13442a.get()).h(System.currentTimeMillis(), eVar.f13444c.get().getUserAgent());
                    }
                    return null;
                }
            });
        }
    }
}
