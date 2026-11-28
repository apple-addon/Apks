package p750le;

import com.google.android.gms.common.api.Status;
import ke.C19921b;
import p452Ve.AbstractC7201k;
import p452Ve.InterfaceC7192b;

/* JADX INFO: renamed from: le.Q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20343Q implements InterfaceC7192b {
    @Override // p452Ve.InterfaceC7192b
    /* JADX INFO: renamed from: c */
    public final Object mo45c(AbstractC7201k abstractC7201k) throws Exception {
        if (((Boolean) abstractC7201k.mo9671k()).booleanValue()) {
            return null;
        }
        throw new C19921b(new Status(13, "listener already unregistered", null, null));
    }
}
