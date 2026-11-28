package sg;

import android.content.Context;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import vg.C23789h;

/* JADX INFO: renamed from: sg.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23200d {

    /* JADX INFO: renamed from: a */
    public final Context f77428a;

    /* JADX INFO: renamed from: b */
    public a f77429b = null;

    /* JADX INFO: renamed from: sg.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a {

        /* JADX INFO: renamed from: a */
        public final String f77430a;

        /* JADX INFO: renamed from: b */
        public final String f77431b;

        public a(C23200d c23200d) {
            int iM30151e = C23789h.m30151e(c23200d.f77428a, "com.google.firebase.crashlytics.unity_version", "string");
            Context context = c23200d.f77428a;
            if (iM30151e != 0) {
                this.f77430a = "Unity";
                this.f77431b = context.getResources().getString(iM30151e);
                Log.isLoggable("FirebaseCrashlytics", 2);
                return;
            }
            if (context.getAssets() != null) {
                try {
                    InputStream inputStreamOpen = context.getAssets().open("flutter_assets/NOTICES.Z");
                    if (inputStreamOpen != null) {
                        inputStreamOpen.close();
                    }
                    this.f77430a = "Flutter";
                    this.f77431b = null;
                    Log.isLoggable("FirebaseCrashlytics", 2);
                    return;
                } catch (IOException unused) {
                }
            }
            this.f77430a = null;
            this.f77431b = null;
        }
    }

    public C23200d(Context context) {
        this.f77428a = context;
    }

    /* JADX INFO: renamed from: a */
    public final a m29494a() {
        if (this.f77429b == null) {
            this.f77429b = new a(this);
        }
        return this.f77429b;
    }
}
