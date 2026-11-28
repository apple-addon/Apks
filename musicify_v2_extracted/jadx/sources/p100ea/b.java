package p100ea;

import M0.k;
import androidx.lifecycle.b0;
import androidx.lifecycle.e0;
import com.apple.android.music.player.queuefa.NewPlayerQueueViewModel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements e0.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f57198a;

    public b(k kVar) {
        this.f57198a = kVar;
    }

    @Override // androidx.lifecycle.e0.c
    public final <T extends b0> T a(Class<T> cls) {
        return new NewPlayerQueueViewModel(this.f57198a);
    }
}
