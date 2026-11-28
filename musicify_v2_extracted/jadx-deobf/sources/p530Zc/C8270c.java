package p530Zc;

import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.player.fragment.C13661B;
import com.apple.android.music.player.fragment.NewPlayerQueueViewFragment;
import java.util.concurrent.atomic.AtomicReference;
import p083Dh.InterfaceC0875g;
import p108F.C1199a;
import p475Wh.C7482a;
import p494Xh.C7846b;

/* JADX INFO: renamed from: Zc.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8270c implements InterfaceC0875g {

    /* JADX INFO: renamed from: a */
    public final Object f28724a;

    /* JADX INFO: renamed from: b */
    public final Object f28725b;

    public C8270c(C13661B c13661b, NewPlayerQueueViewFragment newPlayerQueueViewFragment) {
        this.f28724a = c13661b;
        this.f28725b = newPlayerQueueViewFragment;
    }

    @Override // p083Dh.InterfaceC0875g
    /* JADX INFO: renamed from: apply */
    public Object mo32311apply(Object obj) {
        C7846b c7846b;
        if (!((Boolean) obj).booleanValue()) {
            return Boolean.FALSE;
        }
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        C13661B c13661b = (C13661B) this.f28724a;
        if (mediaLibraryM15114d0 != null && (c7846b = ((C10503a) mediaLibraryM15114d0).f38384t) != null) {
            c7846b.m32278i(C7482a.f25399c).mo32274d(c13661b);
        }
        ((NewPlayerQueueViewFragment) this.f28725b).f47760F0.mo316c(c13661b);
        return Boolean.TRUE;
    }

    public C8270c() {
        this.f28724a = new AtomicReference();
        this.f28725b = new C1199a();
    }
}
