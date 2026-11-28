package p427v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b extends androidx.lifecycle.H<java.lang.Integer> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final android.net.Uri f77091d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f77092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v.b.c f77093b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p427v.b.C0842b f77094c;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {
        public static void a(android.content.Context r1, android.content.BroadcastReceiver r2, android.content.IntentFilter r3) {
                r0 = 2
                r1.registerReceiver(r2, r3, r0)
                return
        }
    }

    /* JADX INFO: renamed from: v.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0842b extends android.content.BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p427v.b f77095a;

        public C0842b(p427v.b r1) {
                r0 = this;
                r0.f77095a = r1
                r0.<init>()
                return
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(android.content.Context r9, android.content.Intent r10) {
                r8 = this;
                java.lang.String r9 = "CarConnectionState"
                java.lang.String[] r4 = new java.lang.String[]{r9}
                android.net.Uri r3 = p427v.b.f77091d
                v.b r8 = r8.f77095a
                v.b$c r0 = r8.f77093b
                r6 = 0
                r7 = 0
                r1 = 42
                r2 = 0
                r5 = 0
                r0.startQuery(r1, r2, r3, r4, r5, r6, r7)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c extends android.content.AsyncQueryHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p427v.b f77096a;

        public c(p427v.b r1, android.content.ContentResolver r2) {
                r0 = this;
                r0.f77096a = r1
                r0.<init>(r2)
                return
        }

        @Override // android.content.AsyncQueryHandler
        public final void onQueryComplete(int r2, java.lang.Object r3, android.database.Cursor r4) {
                r1 = this;
                r2 = 0
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                v.b r1 = r1.f77096a
                if (r4 != 0) goto Ld
                r1.postValue(r2)
                return
            Ld:
                java.lang.String r3 = "CarConnectionState"
                int r3 = r4.getColumnIndex(r3)
                if (r3 >= 0) goto L19
                r1.postValue(r2)
                return
            L19:
                boolean r0 = r4.moveToNext()
                if (r0 != 0) goto L23
                r1.postValue(r2)
                return
            L23:
                int r2 = r4.getInt(r3)
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                r1.postValue(r2)
                return
        }
    }

    static {
            android.net.Uri$Builder r0 = new android.net.Uri$Builder
            r0.<init>()
            java.lang.String r1 = "content"
            android.net.Uri$Builder r0 = r0.scheme(r1)
            java.lang.String r1 = "androidx.car.app.connection"
            android.net.Uri$Builder r0 = r0.authority(r1)
            android.net.Uri r0 = r0.build()
            p427v.b.f77091d = r0
            return
    }

    public b(android.content.Context r2) {
            r1 = this;
            r1.<init>()
            r1.f77092a = r2
            v.b$c r0 = new v.b$c
            android.content.ContentResolver r2 = r2.getContentResolver()
            r0.<init>(r1, r2)
            r1.f77093b = r0
            v.b$b r2 = new v.b$b
            r2.<init>(r1)
            r1.f77094c = r2
            return
    }

    @Override // androidx.lifecycle.H
    public final void onActive() {
            r9 = this;
            android.content.IntentFilter r0 = new android.content.IntentFilter
            java.lang.String r1 = "androidx.car.app.connection.action.CAR_CONNECTION_UPDATED"
            r0.<init>(r1)
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 33
            v.b$b r3 = r9.f77094c
            android.content.Context r4 = r9.f77092a
            if (r1 < r2) goto L15
            v.b.a.a(r4, r3, r0)
            goto L18
        L15:
            r4.registerReceiver(r3, r0)
        L18:
            java.lang.String r0 = "CarConnectionState"
            java.lang.String[] r5 = new java.lang.String[]{r0}
            r7 = 0
            r8 = 0
            v.b$c r1 = r9.f77093b
            r2 = 42
            r3 = 0
            android.net.Uri r4 = p427v.b.f77091d
            r6 = 0
            r1.startQuery(r2, r3, r4, r5, r6, r7, r8)
            return
    }

    @Override // androidx.lifecycle.H
    public final void onInactive() {
            r2 = this;
            android.content.Context r0 = r2.f77092a
            v.b$b r1 = r2.f77094c
            r0.unregisterReceiver(r1)
            v.b$c r2 = r2.f77093b
            r0 = 42
            r2.cancelOperation(r0)
            return
    }
}
