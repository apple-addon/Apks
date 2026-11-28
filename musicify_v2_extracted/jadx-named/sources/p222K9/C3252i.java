package p222K9;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: K9.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3252i {

    /* JADX INFO: renamed from: a */
    public Object f10850a;

    /* JADX INFO: renamed from: b */
    public Map f10851b;

    /* JADX INFO: renamed from: c */
    public Map f10852c;

    /* JADX INFO: renamed from: a */
    public int m5103a() {
        return ((ArrayList) ((C3246c) this.f10850a).f10828a).size();
    }

    /* JADX INFO: renamed from: b */
    public void m5104b(int i10, String str, String str2) {
        ((HashMap) this.f10850a).put(str, str2);
        ((HashMap) this.f10851b).put(str2, str);
        ((HashMap) this.f10852c).put(str, Integer.valueOf(i10));
    }
}
