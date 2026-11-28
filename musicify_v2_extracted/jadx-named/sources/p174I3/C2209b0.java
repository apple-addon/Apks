package p174I3;

import android.content.res.Resources;

/* JADX INFO: renamed from: I3.b0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2209b0 {

    /* JADX INFO: renamed from: a */
    public Object f7085a;

    /* JADX INFO: renamed from: b */
    public Object f7086b;

    /* JADX INFO: renamed from: a */
    public void m3573a() {
        this.f7085a = null;
        this.f7086b = null;
    }

    /* JADX INFO: renamed from: b */
    public String m3574b(String str) {
        String str2 = (String) this.f7086b;
        Resources resources = (Resources) this.f7085a;
        int identifier = resources.getIdentifier(str, "string", str2);
        if (identifier == 0) {
            return null;
        }
        return resources.getString(identifier);
    }
}
