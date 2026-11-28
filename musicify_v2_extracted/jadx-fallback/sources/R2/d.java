package R2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d implements androidx.lifecycle.InterfaceC2910h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.AbstractC2922u f16437a;

    public d(androidx.emoji2.text.EmojiCompatInitializer r1, androidx.lifecycle.AbstractC2922u r2) {
            r0 = this;
            r0.<init>()
            r0.f16437a = r2
            return
    }

    @Override // androidx.lifecycle.InterfaceC2910h
    public final void onResume(androidx.lifecycle.C r4) {
            r3 = this;
            android.os.Looper r4 = android.os.Looper.getMainLooper()
            android.os.Handler r4 = R2.b.a(r4)
            androidx.emoji2.text.EmojiCompatInitializer$c r0 = new androidx.emoji2.text.EmojiCompatInitializer$c
            r0.<init>()
            r1 = 500(0x1f4, double:2.47E-321)
            r4.postDelayed(r0, r1)
            androidx.lifecycle.u r4 = r3.f16437a
            r4.d(r3)
            return
    }
}
