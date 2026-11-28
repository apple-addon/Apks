package K9;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f10728a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Map f10729b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map f10730c;

    public int a() {
        return ((ArrayList) ((c) this.f10728a).f10706a).size();
    }

    public void b(int i10, String str, String str2) {
        ((HashMap) this.f10728a).put(str, str2);
        ((HashMap) this.f10729b).put(str2, str);
        ((HashMap) this.f10730c).put(str, Integer.valueOf(i10));
    }
}
