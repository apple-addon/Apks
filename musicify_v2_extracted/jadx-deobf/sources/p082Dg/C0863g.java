package p082Dg;

import android.content.SharedPreferences;
import android.util.Log;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.Callable;
import org.json.JSONObject;
import p016Ag.C0133a;
import p016Ag.C0134b;
import p452Ve.AbstractC7201k;
import p452Ve.C7204n;
import p452Ve.InterfaceC7200j;
import p649g1.C18623c;
import p935wg.C24701e;
import p935wg.C24702f;
import p935wg.C24705i;
import vg.C23789h;

/* JADX INFO: renamed from: Dg.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0863g implements InterfaceC7200j<Void, Void> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24705i f2880a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0864h f2881b;

    public C0863g(C0864h c0864h, C24705i c24705i) {
        this.f2881b = c0864h;
        this.f2880a = c24705i;
    }

    @Override // p452Ve.InterfaceC7200j
    /* JADX INFO: renamed from: a */
    public final AbstractC7201k<Void> mo1523a(Void r10) throws Exception {
        FileWriter fileWriter;
        JSONObject jSONObject = (JSONObject) this.f2880a.f84184c.f84175a.submit(new Callable() { // from class: Dg.f
            @Override // java.util.concurrent.Callable
            public final Object call() {
                C0864h c0864h = this.f2879a.f2881b;
                C0867k c0867k = c0864h.f2883b;
                C0859c c0859c = c0864h.f2887f;
                c0859c.getClass();
                C24705i.a aVar = C24705i.f84181d;
                aVar.getClass();
                C24705i.a.m30705a(new C24701e(0, aVar, C24705i.a.class, "isBlockingThread", "isBlockingThread()Z", 0), C24702f.f84179a);
                try {
                    HashMap mapM1521b = C0859c.m1521b(c0867k);
                    C0133a c0133a = new C0133a((String) c0859c.f2868a, mapM1521b);
                    c0133a.m309c(AppleHeaderName.UserAgent, "Crashlytics Android SDK/19.4.1");
                    c0133a.m309c("X-CRASHLYTICS-DEVELOPER-TOKEN", "470fa2b4ae81cd56ecbcda9735803434cec591fa");
                    C0859c.m1520a(c0133a, c0867k);
                    Log.isLoggable("FirebaseCrashlytics", 3);
                    mapM1521b.toString();
                    Log.isLoggable("FirebaseCrashlytics", 2);
                    C0134b c0134bM308b = c0133a.m308b();
                    Log.isLoggable("FirebaseCrashlytics", 2);
                    int i10 = c0134bM308b.f461a;
                    if (i10 == 200 || i10 == 201 || i10 == 202 || i10 == 203) {
                        return new JSONObject((String) c0134bM308b.f462b);
                    }
                    return null;
                } catch (IOException | Exception unused) {
                    return null;
                }
            }
        }).get();
        FileWriter fileWriter2 = null;
        if (jSONObject != null) {
            C0864h c0864h = this.f2881b;
            C0865i c0865i = c0864h.f2884c;
            c0865i.getClass();
            C0860d c0860dMo1519a = (jSONObject.getInt("settings_version") != 3 ? new C0858b() : new C0868l()).mo1519a((C18623c) c0865i.f2891a, jSONObject);
            long j10 = c0860dMo1519a.f2871c;
            C0857a c0857a = c0864h.f2886e;
            c0857a.getClass();
            Log.isLoggable("FirebaseCrashlytics", 2);
            try {
                jSONObject.put("expires_at", j10);
                fileWriter = new FileWriter((File) c0857a.f2867a);
                try {
                    fileWriter.write(jSONObject.toString());
                    fileWriter.flush();
                } catch (Exception unused) {
                } catch (Throwable th2) {
                    th = th2;
                    fileWriter2 = fileWriter;
                    C23789h.m30148b(fileWriter2);
                    throw th;
                }
            } catch (Exception unused2) {
                fileWriter = null;
            } catch (Throwable th3) {
                th = th3;
            }
            C23789h.m30148b(fileWriter);
            jSONObject.toString();
            Log.isLoggable("FirebaseCrashlytics", 3);
            String str = c0864h.f2883b.f2897f;
            SharedPreferences.Editor editorEdit = c0864h.f2882a.getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
            editorEdit.putString("existing_instance_identifier", str);
            editorEdit.apply();
            c0864h.f2889h.set(c0860dMo1519a);
            c0864h.f2890i.get().m9688d(c0860dMo1519a);
        }
        return C7204n.m9693e(null);
    }
}
