package Dg;

import Ve.n;
import android.content.SharedPreferences;
import android.util.Log;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.Callable;
import org.json.JSONObject;
import p443vg.C6353h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g implements Ve.j<Void, Void> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p462wg.i f2878a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f2879b;

    public g(h hVar, p462wg.i iVar) {
        this.f2879b = hVar;
        this.f2878a = iVar;
    }

    @Override // Ve.j
    public final Ve.k<Void> a(Void r10) throws Exception {
        FileWriter fileWriter;
        JSONObject jSONObject = (JSONObject) this.f2878a.f82340c.f82331a.submit(new Callable() { // from class: Dg.f
            @Override // java.util.concurrent.Callable
            public final Object call() {
                h hVar = this.f2877a.f2879b;
                k kVar = hVar.f2881b;
                c cVar = hVar.f2885f;
                cVar.getClass();
                wg.i.a aVar = p462wg.i.f82337d;
                aVar.getClass();
                wg.i.a.a(new p462wg.e(0, aVar, wg.i.a.class, "isBlockingThread", "isBlockingThread()Z", 0), p462wg.f.f82335a);
                try {
                    HashMap mapB = c.b(kVar);
                    Ag.a aVar2 = new Ag.a((String) cVar.f2866a, mapB);
                    aVar2.c(AppleHeaderName.UserAgent, "Crashlytics Android SDK/19.4.1");
                    aVar2.c("X-CRASHLYTICS-DEVELOPER-TOKEN", "470fa2b4ae81cd56ecbcda9735803434cec591fa");
                    c.a(aVar2, kVar);
                    Log.isLoggable("FirebaseCrashlytics", 3);
                    mapB.toString();
                    Log.isLoggable("FirebaseCrashlytics", 2);
                    Ag.b bVarB = aVar2.b();
                    Log.isLoggable("FirebaseCrashlytics", 2);
                    int i10 = bVarB.f489a;
                    if (i10 == 200 || i10 == 201 || i10 == 202 || i10 == 203) {
                        return new JSONObject((String) bVarB.f490b);
                    }
                    return null;
                } catch (IOException | Exception unused) {
                    return null;
                }
            }
        }).get();
        FileWriter fileWriter2 = null;
        if (jSONObject != null) {
            h hVar = this.f2879b;
            i iVar = hVar.f2882c;
            iVar.getClass();
            d dVarA = (jSONObject.getInt("settings_version") != 3 ? new b() : new l()).a((p133g1.c) iVar.f2889a, jSONObject);
            long j10 = dVarA.f2869c;
            a aVar = hVar.f2884e;
            aVar.getClass();
            Log.isLoggable("FirebaseCrashlytics", 2);
            try {
                jSONObject.put("expires_at", j10);
                fileWriter = new FileWriter((File) aVar.f2865a);
                try {
                    fileWriter.write(jSONObject.toString());
                    fileWriter.flush();
                } catch (Exception unused) {
                } catch (Throwable th2) {
                    th = th2;
                    fileWriter2 = fileWriter;
                    C6353h.b(fileWriter2);
                    throw th;
                }
            } catch (Exception unused2) {
                fileWriter = null;
            } catch (Throwable th3) {
                th = th3;
            }
            C6353h.b(fileWriter);
            jSONObject.toString();
            Log.isLoggable("FirebaseCrashlytics", 3);
            String str = hVar.f2881b.f2895f;
            SharedPreferences.Editor editorEdit = hVar.f2880a.getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
            editorEdit.putString("existing_instance_identifier", str);
            editorEdit.apply();
            hVar.f2887h.set(dVarA);
            hVar.f2888i.get().d(dVarA);
        }
        return n.e(null);
    }
}
