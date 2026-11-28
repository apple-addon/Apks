package p620ea;

import androidx.lifecycle.AbstractC9159b0;
import androidx.lifecycle.C9165e0;
import com.apple.android.music.player.queuefa.NewPlayerQueueViewModel;
import p253M0.C3578k;

/* JADX INFO: renamed from: ea.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C18262b implements C9165e0.c {

    /* JADX INFO: renamed from: a */
    public final C3578k f58714a;

    public C18262b(C3578k c3578k) {
        this.f58714a = c3578k;
    }

    @Override // androidx.lifecycle.C9165e0.c
    /* JADX INFO: renamed from: a */
    public final <T extends AbstractC9159b0> T mo12234a(Class<T> cls) {
        return new NewPlayerQueueViewModel(this.f58714a);
    }
}
