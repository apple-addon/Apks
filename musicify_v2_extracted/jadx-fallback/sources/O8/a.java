package O8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: O8.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0148a {
        public static android.content.SharedPreferences a(android.content.Context r2) {
                java.lang.String r0 = "context"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = W4.f.a(r2)
                r1 = 0
                android.content.SharedPreferences r2 = r2.getSharedPreferences(r0, r1)
                java.lang.String r0 = "getDefaultSharedPreferences(...)"
                kotlin.jvm.internal.l.f(r2, r0)
                return r2
        }
    }

    public static final java.lang.String a(android.content.Context r2) {
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            android.content.SharedPreferences r2 = O8.a.C0148a.a(r2)
            java.lang.String r0 = "key_private_client_id_timestamp_day"
            r1 = 0
            java.lang.String r2 = r2.getString(r0, r1)
            return r2
    }

    public static final void b(android.content.Context r2, int r3) {
            java.lang.String r0 = "key_private_client_id_event_count"
            android.content.SharedPreferences r1 = O8.a.C0148a.a(r2)     // Catch: java.lang.ClassCastException -> L11
            android.content.SharedPreferences$Editor r1 = r1.edit()     // Catch: java.lang.ClassCastException -> L11
            r1.putInt(r0, r3)     // Catch: java.lang.ClassCastException -> L11
            r1.apply()     // Catch: java.lang.ClassCastException -> L11
            return
        L11:
            android.content.SharedPreferences r2 = O8.a.C0148a.a(r2)     // Catch: java.lang.ClassCastException -> L21
            android.content.SharedPreferences$Editor r2 = r2.edit()     // Catch: java.lang.ClassCastException -> L21
            r2.putInt(r0, r3)     // Catch: java.lang.ClassCastException -> L21
            r2.apply()     // Catch: java.lang.ClassCastException -> L21
            kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.ClassCastException -> L21
        L21:
            return
    }

    public static final void c(float r1, android.content.Context r2) {
            android.content.SharedPreferences r2 = O8.a.C0148a.a(r2)
            android.content.SharedPreferences$Editor r2 = r2.edit()
            java.lang.String r0 = "edit(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r0 = "key_performance_metrics_session_start_time"
            r2.putString(r0, r1)
            r2.apply()
            return
    }
}
