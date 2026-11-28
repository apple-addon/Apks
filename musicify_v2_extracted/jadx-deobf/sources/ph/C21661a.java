package ph;

import java.util.Date;
import p802oh.InterfaceC21214a;

/* JADX INFO: renamed from: ph.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C21661a extends C21664d implements InterfaceC21214a {
    @Override // ph.C21664d, java.util.Map
    /* JADX INFO: renamed from: a */
    public final Object put(Object obj, String str) {
        return ((obj instanceof Date) && ("exp".equals(str) || "iat".equals(str) || "nbf".equals(str))) ? m28320b(str, (Date) obj) : super.put(obj, str);
    }
}
