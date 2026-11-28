package p302O8;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p462W4.C7413f;

/* JADX INFO: renamed from: O8.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C4407a {

    /* JADX INFO: renamed from: O8.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static SharedPreferences m6741a(Context context) {
            C19981l.m26525g(context, "context");
            SharedPreferences sharedPreferences = context.getSharedPreferences(C7413f.m9853a(context), 0);
            C19981l.m26524f(sharedPreferences, "getDefaultSharedPreferences(...)");
            return sharedPreferences;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final String m6738a(Context context) {
        C19981l.m26525g(context, "context");
        return a.m6741a(context).getString("key_private_client_id_timestamp_day", null);
    }

    /* JADX INFO: renamed from: b */
    public static final void m6739b(Context context, int i10) {
        try {
            try {
                SharedPreferences.Editor editorEdit = a.m6741a(context).edit();
                editorEdit.putInt("key_private_client_id_event_count", i10);
                editorEdit.apply();
            } catch (ClassCastException unused) {
            }
        } catch (ClassCastException unused2) {
            SharedPreferences.Editor editorEdit2 = a.m6741a(context).edit();
            editorEdit2.putInt("key_private_client_id_event_count", i10);
            editorEdit2.apply();
            Unit unit = Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m6740c(float f10, Context context) {
        SharedPreferences.Editor editorEdit = a.m6741a(context).edit();
        C19981l.m26524f(editorEdit, "edit(...)");
        editorEdit.putString("key_performance_metrics_session_start_time", String.valueOf(f10));
        editorEdit.apply();
    }
}
