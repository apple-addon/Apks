package p289Ng;

import android.content.Context;
import android.util.Base64OutputStream;
import com.google.android.exoplayer2.C16311C;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;
import p331Pg.InterfaceC4662b;
import p452Ve.C7190F;
import p452Ve.C7204n;
import p493Xg.InterfaceC7844g;
import p843r2.C22908i;

/* JADX INFO: renamed from: Ng.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3995e implements InterfaceC3997g, InterfaceC3998h {

    /* JADX INFO: renamed from: a */
    public final C3994d f13612a;

    /* JADX INFO: renamed from: b */
    public final Context f13613b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC4662b<InterfaceC7844g> f13614c;

    /* JADX INFO: renamed from: d */
    public final Set<InterfaceC3996f> f13615d;

    /* JADX INFO: renamed from: e */
    public final Executor f13616e;

    public C3995e() {
        throw null;
    }

    public C3995e(Context context, String str, Set<InterfaceC3996f> set, InterfaceC4662b<InterfaceC7844g> interfaceC4662b, Executor executor) {
        this.f13612a = new C3994d(context, str);
        this.f13615d = set;
        this.f13616e = executor;
        this.f13614c = interfaceC4662b;
        this.f13613b = context;
    }

    @Override // p289Ng.InterfaceC3997g
    /* JADX INFO: renamed from: a */
    public final C7190F mo6071a() {
        if (!C22908i.m29234a(this.f13613b)) {
            return C7204n.m9693e("");
        }
        return C7204n.m9691c(this.f13616e, new Callable() { // from class: Ng.c
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String string;
                C3995e c3995e = this.f13609a;
                synchronized (c3995e) {
                    try {
                        C3999i c3999i = (C3999i) c3995e.f13612a.get();
                        ArrayList arrayListM6077c = c3999i.m6077c();
                        c3999i.m6076b();
                        JSONArray jSONArray = new JSONArray();
                        for (int i10 = 0; i10 < arrayListM6077c.size(); i10++) {
                            AbstractC4000j abstractC4000j = (AbstractC4000j) arrayListM6077c.get(i10);
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("agent", abstractC4000j.mo6070b());
                            jSONObject.put("dates", new JSONArray((Collection) abstractC4000j.mo6069a()));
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
                                gZIPOutputStream.write(jSONObject2.toString().getBytes(C16311C.UTF8_NAME));
                                gZIPOutputStream.close();
                                base64OutputStream.close();
                                string = byteArrayOutputStream.toString(C16311C.UTF8_NAME);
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

    @Override // p289Ng.InterfaceC3998h
    /* JADX INFO: renamed from: b */
    public final synchronized InterfaceC3998h.a mo6072b() {
        boolean zM6081g;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C3999i c3999i = (C3999i) this.f13612a.get();
        synchronized (c3999i) {
            zM6081g = c3999i.m6081g(jCurrentTimeMillis);
        }
        if (!zM6081g) {
            return InterfaceC3998h.a.NONE;
        }
        synchronized (c3999i) {
            String strM6078d = c3999i.m6078d(System.currentTimeMillis());
            c3999i.f13617a.edit().putString("last-used-date", strM6078d).commit();
            c3999i.m6080f(strM6078d);
        }
        return InterfaceC3998h.a.GLOBAL;
    }

    /* JADX INFO: renamed from: c */
    public final void m6073c() {
        if (this.f13615d.size() <= 0) {
            C7204n.m9693e(null);
        } else if (!C22908i.m29234a(this.f13613b)) {
            C7204n.m9693e(null);
        } else {
            C7204n.m9691c(this.f13616e, new Callable() { // from class: Ng.b
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    C3995e c3995e = this.f13608a;
                    synchronized (c3995e) {
                        ((C3999i) c3995e.f13612a.get()).m6082h(System.currentTimeMillis(), c3995e.f13614c.get().getUserAgent());
                    }
                    return null;
                }
            });
        }
    }
}
