package Zc;

import Dh.g;
import F.C1093a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.player.fragment.B;
import com.apple.android.music.player.fragment.NewPlayerQueueViewFragment;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f28321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f28322b;

    public c(B b10, NewPlayerQueueViewFragment newPlayerQueueViewFragment) {
        this.f28321a = b10;
        this.f28322b = newPlayerQueueViewFragment;
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public Object mo3apply(Object obj) {
        Xh.b bVar;
        if (!((Boolean) obj).booleanValue()) {
            return Boolean.FALSE;
        }
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        B b10 = (B) this.f28321a;
        if (mediaLibraryD0 != null && (bVar = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).f37790t) != null) {
            bVar.i(Wh.a.f25062c).d(b10);
        }
        ((NewPlayerQueueViewFragment) this.f28322b).f46489F0.c(b10);
        return Boolean.TRUE;
    }

    public c() {
        this.f28321a = new AtomicReference();
        this.f28322b = new C1093a();
    }
}
