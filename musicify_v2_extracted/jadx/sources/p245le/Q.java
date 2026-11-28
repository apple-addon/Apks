package p245le;

import Ve.InterfaceC2599b;
import Ve.k;
import com.google.android.gms.common.api.Status;
import p227ke.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Q implements InterfaceC2599b {
    @Override // Ve.InterfaceC2599b
    public final Object c(k kVar) throws Exception {
        if (((Boolean) kVar.k()).booleanValue()) {
            return null;
        }
        throw new b(new Status(13, "listener already unregistered", null, null));
    }
}
