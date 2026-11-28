package p082Dg;

import android.content.Context;
import android.util.Log;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;
import p452Ve.C7202l;
import p649g1.C18623c;
import vg.C23767E;

/* JADX INFO: renamed from: Dg.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0864h {

    /* JADX INFO: renamed from: a */
    public final Context f2882a;

    /* JADX INFO: renamed from: b */
    public final C0867k f2883b;

    /* JADX INFO: renamed from: c */
    public final C0865i f2884c;

    /* JADX INFO: renamed from: d */
    public final C18623c f2885d;

    /* JADX INFO: renamed from: e */
    public final C0857a f2886e;

    /* JADX INFO: renamed from: f */
    public final C0859c f2887f;

    /* JADX INFO: renamed from: g */
    public final C23767E f2888g;

    /* JADX INFO: renamed from: h */
    public final AtomicReference<C0860d> f2889h;

    /* JADX INFO: renamed from: i */
    public final AtomicReference<C7202l<C0860d>> f2890i;

    public C0864h(Context context, C0867k c0867k, C18623c c18623c, C0865i c0865i, C0857a c0857a, C0859c c0859c, C23767E c23767e) {
        AtomicReference<C0860d> atomicReference = new AtomicReference<>();
        this.f2889h = atomicReference;
        this.f2890i = new AtomicReference<>(new C7202l());
        this.f2882a = context;
        this.f2883b = c0867k;
        this.f2885d = c18623c;
        this.f2884c = c0865i;
        this.f2886e = c0857a;
        this.f2887f = c0859c;
        this.f2888g = c23767e;
        atomicReference.set(C0858b.m1518b(c18623c));
    }

    /* JADX INFO: renamed from: a */
    public final C0860d m1524a(EnumC0861e enumC0861e) {
        try {
            if (EnumC0861e.SKIP_CACHE_LOOKUP.equals(enumC0861e)) {
                return null;
            }
            JSONObject jSONObjectM1517c = this.f2886e.m1517c();
            if (jSONObjectM1517c == null) {
                Log.isLoggable("FirebaseCrashlytics", 3);
                return null;
            }
            C0865i c0865i = this.f2884c;
            c0865i.getClass();
            C0860d c0860dMo1519a = (jSONObjectM1517c.getInt("settings_version") != 3 ? new C0858b() : new C0868l()).mo1519a((C18623c) c0865i.f2891a, jSONObjectM1517c);
            jSONObjectM1517c.toString();
            Log.isLoggable("FirebaseCrashlytics", 3);
            this.f2885d.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (!EnumC0861e.IGNORE_CACHE_EXPIRATION.equals(enumC0861e) && c0860dMo1519a.f2871c < jCurrentTimeMillis) {
                Log.isLoggable("FirebaseCrashlytics", 2);
                return null;
            }
            try {
                Log.isLoggable("FirebaseCrashlytics", 2);
                return c0860dMo1519a;
            } catch (Exception unused) {
                return c0860dMo1519a;
            }
        } catch (Exception unused2) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final C0860d m1525b() {
        return this.f2889h.get();
    }
}
