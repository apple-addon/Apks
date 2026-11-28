package O8;

import W4.f;
import android.content.Context;
import android.content.SharedPreferences;
import kotlin.Unit;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: O8.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0148a {
        public static SharedPreferences a(Context context) {
            l.g(context, "context");
            SharedPreferences sharedPreferences = context.getSharedPreferences(f.a(context), 0);
            l.f(sharedPreferences, "getDefaultSharedPreferences(...)");
            return sharedPreferences;
        }
    }

    public static final String a(Context context) {
        l.g(context, "context");
        return C0148a.a(context).getString("key_private_client_id_timestamp_day", null);
    }

    public static final void b(Context context, int i10) {
        try {
            try {
                SharedPreferences.Editor editorEdit = C0148a.a(context).edit();
                editorEdit.putInt("key_private_client_id_event_count", i10);
                editorEdit.apply();
            } catch (ClassCastException unused) {
            }
        } catch (ClassCastException unused2) {
            SharedPreferences.Editor editorEdit2 = C0148a.a(context).edit();
            editorEdit2.putInt("key_private_client_id_event_count", i10);
            editorEdit2.apply();
            Unit unit = Unit.f62964a;
        }
    }

    public static final void c(float f10, Context context) {
        SharedPreferences.Editor editorEdit = C0148a.a(context).edit();
        l.f(editorEdit, "edit(...)");
        editorEdit.putString("key_performance_metrics_session_start_time", String.valueOf(f10));
        editorEdit.apply();
    }
}
