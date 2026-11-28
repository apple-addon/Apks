package p239L6;

import android.content.Context;
import android.content.SharedPreferences;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.music.connect.activity.ReportConcernViewModel;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONException;
import org.json.JSONObject;
import p028B6.C0251h;
import p126Fh.C1434a;
import p163Hd.C1960w;
import p195J3.C2446B;

/* JADX INFO: renamed from: L6.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class SharedPreferencesOnSharedPreferenceChangeListenerC3477a implements SharedPreferences.OnSharedPreferenceChangeListener {

    /* JADX INFO: renamed from: b */
    public static volatile SharedPreferencesOnSharedPreferenceChangeListenerC3477a f11757b;

    /* JADX INFO: renamed from: a */
    public final SharedPreferences f11758a;

    public SharedPreferencesOnSharedPreferenceChangeListenerC3477a(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.apple.android.music.library_preferences", 0);
        this.f11758a = sharedPreferences;
        sharedPreferences.registerOnSharedPreferenceChangeListener(this);
        new CopyOnWriteArraySet();
        if (!sharedPreferences.contains("version")) {
            SharedPreferences sharedPreferences2 = context.getSharedPreferences(MediaPlaybackPreferences.PREFERENCES_FILE_NAME, 0);
            if (sharedPreferences2.contains("initial_library_revision_steps")) {
                String string = sharedPreferences2.getString("initial_library_revision_steps", null);
                long j10 = sharedPreferences2.getLong("cloud_revision", 0L);
                sharedPreferences.edit().putInt("version", 1).putString("initial_library_revision_steps", string).putLong("cloud_revision", j10).putBoolean("pins_download", sharedPreferences2.getBoolean("pins_download", false)).apply();
                sharedPreferences2.edit().remove("initial_library_revision_steps").remove("cloud_revision").remove("pins_download").apply();
            }
        }
        if (sharedPreferences.getInt("version", 0) != 1) {
            sharedPreferences.edit().putInt("version", 1).apply();
        }
    }

    /* JADX INFO: renamed from: d */
    public static SharedPreferencesOnSharedPreferenceChangeListenerC3477a m5401d(Context context) {
        if (f11757b == null) {
            synchronized (SharedPreferencesOnSharedPreferenceChangeListenerC3477a.class) {
                f11757b = new SharedPreferencesOnSharedPreferenceChangeListenerC3477a(context.getApplicationContext());
            }
        }
        return f11757b;
    }

    /* JADX INFO: renamed from: a */
    public final C0251h m5402a() {
        String string = this.f11758a.getString("initial_library_revision_steps", null);
        if (string == null) {
            return new C0251h();
        }
        C0251h c0251h = new C0251h();
        try {
            JSONObject jSONObject = new JSONObject(string);
            int i10 = jSONObject.getInt("itemsVersion");
            int i11 = jSONObject.getInt("playlistVersion");
            int i12 = jSONObject.getInt(ReportConcernViewModel.REQUEST_PARAM_LYRICS_VER);
            int i13 = jSONObject.getInt("tastesVersion");
            c0251h.f881a = i10;
            c0251h.f882b = i11;
            c0251h.f883c = i12;
            c0251h.f884d = i13;
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
        return c0251h;
    }

    /* JADX INFO: renamed from: b */
    public final void m5403b(C0251h c0251h) {
        SharedPreferences.Editor editorEdit = this.f11758a.edit();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("itemsVersion", c0251h.f881a);
            jSONObject.put("playlistVersion", c0251h.f882b);
            jSONObject.put(ReportConcernViewModel.REQUEST_PARAM_LYRICS_VER, c0251h.f883c);
            jSONObject.put("tastesVersion", c0251h.f884d);
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
        editorEdit.putString("initial_library_revision_steps", jSONObject.toString()).apply();
    }

    /* JADX INFO: renamed from: c */
    public final void m5404c(boolean z10) {
        C1960w.m3267c(this.f11758a, "pins_download", z10);
        if (!z10 || C10503a.m15114d0() == null) {
            return;
        }
        ((C10503a) C10503a.m15114d0()).m15130l0(false).m32295j(new C2446B(), C1434a.f4452e);
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
    }
}
