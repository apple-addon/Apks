package com.google.firebase.messaging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
class Store {
    static final java.lang.String NO_BACKUP_FILE = "com.google.android.gms.appid-no-backup";
    static final java.lang.String PREFERENCES = "com.google.android.gms.appid";
    private static final java.lang.String SCOPE_ALL = "*";
    private static final java.lang.String STORE_KEY_TOKEN = "|T|";
    final android.content.SharedPreferences store;

    /* JADX INFO: compiled from: MusicApp */
    public static class Token {
        private static final java.lang.String KEY_APP_VERSION = "appVersion";
        private static final java.lang.String KEY_TIMESTAMP = "timestamp";
        private static final java.lang.String KEY_TOKEN = "token";
        private static final long REFRESH_PERIOD_MILLIS = 0;
        final java.lang.String appVersion;
        final long timestamp;
        final java.lang.String token;

        static {
                java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.DAYS
                r1 = 7
                long r0 = r0.toMillis(r1)
                com.google.firebase.messaging.Store.Token.REFRESH_PERIOD_MILLIS = r0
                return
        }

        private Token(java.lang.String r1, java.lang.String r2, long r3) {
                r0 = this;
                r0.<init>()
                r0.token = r1
                r0.appVersion = r2
                r0.timestamp = r3
                return
        }

        public static java.lang.String encode(java.lang.String r2, java.lang.String r3, long r4) {
                org.json.JSONObject r0 = new org.json.JSONObject     // Catch: org.json.JSONException -> L19
                r0.<init>()     // Catch: org.json.JSONException -> L19
                java.lang.String r1 = "token"
                r0.put(r1, r2)     // Catch: org.json.JSONException -> L19
                java.lang.String r2 = "appVersion"
                r0.put(r2, r3)     // Catch: org.json.JSONException -> L19
                java.lang.String r2 = "timestamp"
                r0.put(r2, r4)     // Catch: org.json.JSONException -> L19
                java.lang.String r2 = r0.toString()     // Catch: org.json.JSONException -> L19
                return r2
            L19:
                r2 = move-exception
                r2.toString()
                r2 = 0
                return r2
        }

        public static com.google.firebase.messaging.Store.Token parse(java.lang.String r6) {
                boolean r0 = android.text.TextUtils.isEmpty(r6)
                r1 = 0
                if (r0 == 0) goto L8
                return r1
            L8:
                java.lang.String r0 = "{"
                boolean r0 = r6.startsWith(r0)
                if (r0 == 0) goto L32
                org.json.JSONObject r0 = new org.json.JSONObject     // Catch: org.json.JSONException -> L2d
                r0.<init>(r6)     // Catch: org.json.JSONException -> L2d
                com.google.firebase.messaging.Store$Token r6 = new com.google.firebase.messaging.Store$Token     // Catch: org.json.JSONException -> L2d
                java.lang.String r2 = "token"
                java.lang.String r2 = r0.getString(r2)     // Catch: org.json.JSONException -> L2d
                java.lang.String r3 = "appVersion"
                java.lang.String r3 = r0.getString(r3)     // Catch: org.json.JSONException -> L2d
                java.lang.String r4 = "timestamp"
                long r4 = r0.getLong(r4)     // Catch: org.json.JSONException -> L2d
                r6.<init>(r2, r3, r4)     // Catch: org.json.JSONException -> L2d
                return r6
            L2d:
                r6 = move-exception
                r6.toString()
                return r1
            L32:
                com.google.firebase.messaging.Store$Token r0 = new com.google.firebase.messaging.Store$Token
                r2 = 0
                r0.<init>(r6, r1, r2)
                return r0
        }

        public boolean needsRefresh(java.lang.String r7) {
                r6 = this;
                long r0 = java.lang.System.currentTimeMillis()
                long r2 = r6.timestamp
                long r4 = com.google.firebase.messaging.Store.Token.REFRESH_PERIOD_MILLIS
                long r2 = r2 + r4
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 > 0) goto L18
                java.lang.String r6 = r6.appVersion
                boolean r6 = r7.equals(r6)
                if (r6 != 0) goto L16
                goto L18
            L16:
                r6 = 0
                return r6
            L18:
                r6 = 1
                return r6
        }
    }

    public Store(android.content.Context r3) {
            r2 = this;
            r2.<init>()
            java.lang.String r0 = "com.google.android.gms.appid"
            r1 = 0
            android.content.SharedPreferences r0 = r3.getSharedPreferences(r0, r1)
            r2.store = r0
            java.lang.String r0 = "com.google.android.gms.appid-no-backup"
            r2.checkForRestore(r3, r0)
            return
    }

    private void checkForRestore(android.content.Context r2, java.lang.String r3) {
            r1 = this;
            java.io.File r2 = r2.getNoBackupFilesDir()
            java.io.File r0 = new java.io.File
            r0.<init>(r2, r3)
            boolean r2 = r0.exists()
            if (r2 == 0) goto L10
            goto L2d
        L10:
            boolean r2 = r0.createNewFile()     // Catch: java.io.IOException -> L20
            if (r2 == 0) goto L2d
            boolean r2 = r1.isEmpty()     // Catch: java.io.IOException -> L20
            if (r2 != 0) goto L2d
            r1.deleteAll()     // Catch: java.io.IOException -> L20
            return
        L20:
            r1 = move-exception
            java.lang.String r2 = "FirebaseMessaging"
            r3 = 3
            boolean r2 = android.util.Log.isLoggable(r2, r3)
            if (r2 == 0) goto L2d
            r1.getMessage()
        L2d:
            return
    }

    private java.lang.String createTokenKey(java.lang.String r2, java.lang.String r3) {
            r1 = this;
            java.lang.String r1 = "|T|"
            java.lang.String r0 = "|*"
            java.lang.String r1 = I3.C1283d.d(r2, r1, r3, r0)
            return r1
    }

    public synchronized void deleteAll() {
            r1 = this;
            monitor-enter(r1)
            android.content.SharedPreferences r0 = r1.store     // Catch: java.lang.Throwable -> L10
            android.content.SharedPreferences$Editor r0 = r0.edit()     // Catch: java.lang.Throwable -> L10
            android.content.SharedPreferences$Editor r0 = r0.clear()     // Catch: java.lang.Throwable -> L10
            r0.commit()     // Catch: java.lang.Throwable -> L10
            monitor-exit(r1)
            return
        L10:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L10
            throw r0
    }

    public synchronized void deleteToken(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            monitor-enter(r0)
            java.lang.String r1 = r0.createTokenKey(r1, r2)     // Catch: java.lang.Throwable -> L13
            android.content.SharedPreferences r2 = r0.store     // Catch: java.lang.Throwable -> L13
            android.content.SharedPreferences$Editor r2 = r2.edit()     // Catch: java.lang.Throwable -> L13
            r2.remove(r1)     // Catch: java.lang.Throwable -> L13
            r2.commit()     // Catch: java.lang.Throwable -> L13
            monitor-exit(r0)
            return
        L13:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L13
            throw r1
    }

    public synchronized com.google.firebase.messaging.Store.Token getToken(java.lang.String r2, java.lang.String r3) {
            r1 = this;
            monitor-enter(r1)
            android.content.SharedPreferences r0 = r1.store     // Catch: java.lang.Throwable -> L12
            java.lang.String r2 = r1.createTokenKey(r2, r3)     // Catch: java.lang.Throwable -> L12
            r3 = 0
            java.lang.String r2 = r0.getString(r2, r3)     // Catch: java.lang.Throwable -> L12
            com.google.firebase.messaging.Store$Token r2 = com.google.firebase.messaging.Store.Token.parse(r2)     // Catch: java.lang.Throwable -> L12
            monitor-exit(r1)
            return r2
        L12:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L12
            throw r2
    }

    public synchronized boolean isEmpty() {
            r1 = this;
            monitor-enter(r1)
            android.content.SharedPreferences r0 = r1.store     // Catch: java.lang.Throwable -> Ld
            java.util.Map r0 = r0.getAll()     // Catch: java.lang.Throwable -> Ld
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> Ld
            monitor-exit(r1)
            return r0
        Ld:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Ld
            throw r0
    }

    public synchronized void saveToken(java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6) {
            r2 = this;
            monitor-enter(r2)
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L1f
            java.lang.String r5 = com.google.firebase.messaging.Store.Token.encode(r5, r6, r0)     // Catch: java.lang.Throwable -> L1f
            if (r5 != 0) goto Ld
            monitor-exit(r2)
            return
        Ld:
            android.content.SharedPreferences r6 = r2.store     // Catch: java.lang.Throwable -> L1f
            android.content.SharedPreferences$Editor r6 = r6.edit()     // Catch: java.lang.Throwable -> L1f
            java.lang.String r3 = r2.createTokenKey(r3, r4)     // Catch: java.lang.Throwable -> L1f
            r6.putString(r3, r5)     // Catch: java.lang.Throwable -> L1f
            r6.commit()     // Catch: java.lang.Throwable -> L1f
            monitor-exit(r2)
            return
        L1f:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1f
            throw r3
    }
}
