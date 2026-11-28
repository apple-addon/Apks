package p082Dg;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import kotlin.jvm.internal.C19981l;
import org.json.JSONObject;
import p038Bg.C0402g;
import p653g5.C18670a;
import p790o5.InterfaceC21050a;
import p790o5.InterfaceC21051b;
import p812p5.InterfaceC21519c;
import vg.C23789h;

/* JADX INFO: renamed from: Dg.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0857a implements InterfaceC21051b {

    /* JADX INFO: renamed from: a */
    public final Object f2867a;

    public C0857a(InterfaceC21519c openHelper) {
        C19981l.m26525g(openHelper, "openHelper");
        this.f2867a = openHelper;
    }

    @Override // p790o5.InterfaceC21051b
    /* JADX INFO: renamed from: a */
    public InterfaceC21050a mo1515a(String fileName) {
        C19981l.m26525g(fileName, "fileName");
        return new C18670a(((InterfaceC21519c) this.f2867a).getWritableDatabase());
    }

    /* JADX INFO: renamed from: b */
    public Boolean m1516b() {
        Bundle bundle = (Bundle) this.f2867a;
        if (bundle.containsKey("firebase_sessions_enabled")) {
            return Boolean.valueOf(bundle.getBoolean("firebase_sessions_enabled"));
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public JSONObject m1517c() throws Throwable {
        FileInputStream fileInputStream;
        JSONObject jSONObject;
        Log.isLoggable("FirebaseCrashlytics", 3);
        FileInputStream fileInputStream2 = null;
        try {
            File file = (File) this.f2867a;
            if (file.exists()) {
                fileInputStream = new FileInputStream(file);
                try {
                    jSONObject = new JSONObject(C23789h.m30156j(fileInputStream));
                    fileInputStream2 = fileInputStream;
                } catch (Exception unused) {
                    C23789h.m30148b(fileInputStream);
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream2 = fileInputStream;
                    C23789h.m30148b(fileInputStream2);
                    throw th;
                }
            } else {
                Log.isLoggable("FirebaseCrashlytics", 2);
                jSONObject = null;
            }
            C23789h.m30148b(fileInputStream2);
            return jSONObject;
        } catch (Exception unused2) {
            fileInputStream = null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public C0857a(Context context) {
        C19981l.m26525g(context, "context");
        Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
        this.f2867a = bundle == null ? Bundle.EMPTY : bundle;
    }

    public C0857a(C0402g c0402g) {
        this.f2867a = new File(c0402g.f1424c, "com.crashlytics.settings.json");
    }
}
