package p024b0;

/* JADX INFO: renamed from: b0.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3039s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Ck.C1030o f34660a = null;

    /* JADX INFO: renamed from: b0.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p024b0.InterfaceC2996d0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ android.content.ContentResolver f34661a;

        public a(android.content.ContentResolver r1) {
                r0 = this;
                r0.<init>()
                r0.f34661a = r1
                return
        }

        @Override // p024b0.InterfaceC2996d0
        public final boolean a() {
                r2 = this;
                r0 = 1
                android.content.ContentResolver r2 = r2.f34661a     // Catch: java.lang.Exception -> Le
                java.lang.String r1 = "show_password"
                int r2 = android.provider.Settings.System.getInt(r2, r1)     // Catch: java.lang.Exception -> Le
                if (r2 <= 0) goto Lc
                return r0
            Lc:
                r2 = 0
                return r2
            Le:
                return r0
        }

        @Override // p024b0.InterfaceC2996d0
        public final void b(android.database.ContentObserver r1) {
                r0 = this;
                android.content.ContentResolver r0 = r0.f34661a
                r0.unregisterContentObserver(r1)
                return
        }

        @Override // p024b0.InterfaceC2996d0
        public final void c(android.net.Uri r2, android.database.ContentObserver r3) {
                r1 = this;
                r0 = 0
                android.content.ContentResolver r1 = r1.f34661a
                r1.registerContentObserver(r2, r0, r3)
                return
        }
    }

    static {
            Ck.o r0 = new Ck.o
            r1 = 2
            r0.<init>(r1)
            p024b0.C3039s.f34660a = r0
            return
    }
}
