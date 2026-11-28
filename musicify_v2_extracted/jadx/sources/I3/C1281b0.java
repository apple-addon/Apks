package I3;

import android.content.res.Resources;

/* JADX INFO: renamed from: I3.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1281b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f7017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f7018b;

    public void a() {
        this.f7017a = null;
        this.f7018b = null;
    }

    public String b(String str) {
        String str2 = (String) this.f7018b;
        Resources resources = (Resources) this.f7017a;
        int identifier = resources.getIdentifier(str, "string", str2);
        if (identifier == 0) {
            return null;
        }
        return resources.getString(identifier);
    }
}
