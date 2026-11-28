package L6;

import B6.h;
import Hd.w;
import J3.B;
import android.content.Context;
import android.content.SharedPreferences;
import com.apple.android.music.connect.activity.ReportConcernViewModel;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements SharedPreferences.OnSharedPreferenceChangeListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile a f11623b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f11624a;

    public a(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.apple.android.music.library_preferences", 0);
        this.f11624a = sharedPreferences;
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

    public static a d(Context context) {
        if (f11623b == null) {
            synchronized (a.class) {
                f11623b = new a(context.getApplicationContext());
            }
        }
        return f11623b;
    }

    public final h a() {
        String string = this.f11624a.getString("initial_library_revision_steps", null);
        if (string == null) {
            return new h();
        }
        h hVar = new h();
        try {
            JSONObject jSONObject = new JSONObject(string);
            int i10 = jSONObject.getInt("itemsVersion");
            int i11 = jSONObject.getInt("playlistVersion");
            int i12 = jSONObject.getInt(ReportConcernViewModel.REQUEST_PARAM_LYRICS_VER);
            int i13 = jSONObject.getInt("tastesVersion");
            hVar.f900a = i10;
            hVar.f901b = i11;
            hVar.f902c = i12;
            hVar.f903d = i13;
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
        return hVar;
    }

    public final void b(h hVar) {
        SharedPreferences.Editor editorEdit = this.f11624a.edit();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("itemsVersion", hVar.f900a);
            jSONObject.put("playlistVersion", hVar.f901b);
            jSONObject.put(ReportConcernViewModel.REQUEST_PARAM_LYRICS_VER, hVar.f902c);
            jSONObject.put("tastesVersion", hVar.f903d);
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
        editorEdit.putString("initial_library_revision_steps", jSONObject.toString()).apply();
    }

    public final void c(boolean z10) {
        w.c(this.f11624a, "pins_download", z10);
        if (!z10 || com.apple.android.medialibrary.library.a.d0() == null) {
            return;
        }
        ((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).l0(false).j(new B(), Fh.a.f4432e);
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
    }
}
