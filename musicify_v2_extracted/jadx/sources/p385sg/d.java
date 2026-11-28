package p385sg;

import android.content.Context;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import p443vg.C6353h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f75694a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f75695b = null;

    /* JADX INFO: compiled from: MusicApp */
    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f75696a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f75697b;

        public a(d dVar) {
            int iE = C6353h.e(dVar.f75694a, "com.google.firebase.crashlytics.unity_version", "string");
            Context context = dVar.f75694a;
            if (iE != 0) {
                this.f75696a = "Unity";
                this.f75697b = context.getResources().getString(iE);
                Log.isLoggable("FirebaseCrashlytics", 2);
                return;
            }
            if (context.getAssets() != null) {
                try {
                    InputStream inputStreamOpen = context.getAssets().open("flutter_assets/NOTICES.Z");
                    if (inputStreamOpen != null) {
                        inputStreamOpen.close();
                    }
                    this.f75696a = "Flutter";
                    this.f75697b = null;
                    Log.isLoggable("FirebaseCrashlytics", 2);
                    return;
                } catch (IOException unused) {
                }
            }
            this.f75696a = null;
            this.f75697b = null;
        }
    }

    public d(Context context) {
        this.f75694a = context;
    }

    public final a a() {
        if (this.f75695b == null) {
            this.f75695b = new a(this);
        }
        return this.f75695b;
    }
}
