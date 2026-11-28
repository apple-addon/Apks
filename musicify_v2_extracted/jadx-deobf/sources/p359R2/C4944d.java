package p359R2;

import android.os.Looper;
import androidx.emoji2.text.EmojiCompatInitializer;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9170h;

/* JADX INFO: renamed from: R2.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4944d implements InterfaceC9170h {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC9187u f16638a;

    public C4944d(EmojiCompatInitializer emojiCompatInitializer, AbstractC9187u abstractC9187u) {
        this.f16638a = abstractC9187u;
    }

    @Override // androidx.lifecycle.InterfaceC9170h
    public final void onResume(InterfaceC9131C interfaceC9131C) {
        C4942b.m7179a(Looper.getMainLooper()).postDelayed(new EmojiCompatInitializer.RunnableC8972c(), 500L);
        this.f16638a.mo12772d(this);
    }
}
