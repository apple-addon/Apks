package La;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends android.content.BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f11649a = 0;

    /* JADX INFO: renamed from: La.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0101a extends java.lang.Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ android.content.Context f11650a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ android.content.BroadcastReceiver.PendingResult f11651b;

        public C0101a(android.content.Context r1, android.content.BroadcastReceiver.PendingResult r2) {
                r0 = this;
                r0.f11650a = r1
                r0.f11651b = r2
                r0.<init>()
                return
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
                r4 = this;
                gc.d r0 = p144gc.d.d()
                android.content.Context r1 = r4.f11650a
                r0.getClass()
                boolean r0 = p144gc.d.h(r1)
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
                p202ja.C5143u0.f60984z = r1
                ja.u0 r1 = p202ja.C5143u0.f60961a
                r1.getClass()
                ja.E0 r1 = p202ja.C5143u0.j()
                O2.e$a<java.lang.Boolean> r2 = p202ja.C5143u0.f60974o
                java.lang.Boolean r3 = java.lang.Boolean.valueOf(r0)
                r1.h(r2, r3)
                com.apple.android.music.playback.preferences.MediaPlaybackPreferences r1 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
                r1.setCellularDataSaverEnabled(r0)
                int r0 = La.a.f11649a
                android.content.BroadcastReceiver$PendingResult r4 = r4.f11651b
                r4.finish()
                return
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(android.content.Context r1, android.content.Intent r2) {
            r0 = this;
            android.content.BroadcastReceiver$PendingResult r0 = r0.goAsync()
            La.a$a r2 = new La.a$a
            r2.<init>(r1, r0)
            r2.start()
            return
    }
}
