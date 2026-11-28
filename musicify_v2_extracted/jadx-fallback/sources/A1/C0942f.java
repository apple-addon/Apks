package A1;

/* JADX INFO: renamed from: A1.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0942f {
    public static /* bridge */ /* synthetic */ android.text.BoringLayout.Metrics a(java.lang.CharSequence r2, android.text.TextPaint r3, android.text.TextDirectionHeuristic r4) {
            r0 = 1
            r1 = 0
            android.text.BoringLayout$Metrics r2 = android.text.BoringLayout.isBoring(r2, r3, r4, r0, r1)
            return r2
    }

    public static /* bridge */ /* synthetic */ java.util.List b(android.media.AudioManager r0, android.media.AudioAttributes r1) {
            java.util.List r0 = r0.getAudioDevicesForAttributes(r1)
            return r0
    }

    public static /* bridge */ /* synthetic */ void c(android.window.OnBackInvokedDispatcher r1, p212k.p r2) {
            r0 = 1000000(0xf4240, float:1.401298E-39)
            r1.registerOnBackInvokedCallback(r0, r2)
            return
    }
}
