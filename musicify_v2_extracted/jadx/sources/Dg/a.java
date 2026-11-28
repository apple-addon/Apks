package Dg;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import org.json.JSONObject;
import p443vg.C6353h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements p295o5.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f2865a;

    public a(p316p5.c openHelper) {
        kotlin.jvm.internal.l.g(openHelper, "openHelper");
        this.f2865a = openHelper;
    }

    @Override // p295o5.b
    public p295o5.a a(String fileName) {
        kotlin.jvm.internal.l.g(fileName, "fileName");
        return new p137g5.a(((p316p5.c) this.f2865a).getWritableDatabase());
    }

    public Boolean b() {
        Bundle bundle = (Bundle) this.f2865a;
        if (bundle.containsKey("firebase_sessions_enabled")) {
            return Boolean.valueOf(bundle.getBoolean("firebase_sessions_enabled"));
        }
        return null;
    }

    public JSONObject c() throws Throwable {
        FileInputStream fileInputStream;
        JSONObject jSONObject;
        Log.isLoggable("FirebaseCrashlytics", 3);
        FileInputStream fileInputStream2 = null;
        try {
            File file = (File) this.f2865a;
            if (file.exists()) {
                fileInputStream = new FileInputStream(file);
                try {
                    jSONObject = new JSONObject(C6353h.j(fileInputStream));
                    fileInputStream2 = fileInputStream;
                } catch (Exception unused) {
                    C6353h.b(fileInputStream);
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream2 = fileInputStream;
                    C6353h.b(fileInputStream2);
                    throw th;
                }
            } else {
                Log.isLoggable("FirebaseCrashlytics", 2);
                jSONObject = null;
            }
            C6353h.b(fileInputStream2);
            return jSONObject;
        } catch (Exception unused2) {
            fileInputStream = null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public a(Context context) {
        kotlin.jvm.internal.l.g(context, "context");
        Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
        this.f2865a = bundle == null ? Bundle.EMPTY : bundle;
    }

    public a(Bg.g gVar) {
        this.f2865a = new File(gVar.f1436c, "com.crashlytics.settings.json");
    }
}
