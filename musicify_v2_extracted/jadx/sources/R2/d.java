package R2;

import android.os.Looper;
import androidx.emoji2.text.EmojiCompatInitializer;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.C;
import androidx.lifecycle.InterfaceC2910h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d implements InterfaceC2910h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC2922u f16437a;

    public d(EmojiCompatInitializer emojiCompatInitializer, AbstractC2922u abstractC2922u) {
        this.f16437a = abstractC2922u;
    }

    @Override // androidx.lifecycle.InterfaceC2910h
    public final void onResume(C c10) {
        b.a(Looper.getMainLooper()).postDelayed(new EmojiCompatInitializer.c(), 500L);
        this.f16437a.d(this);
    }
}
