package p215k2;

import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CharSequence f61830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public IconCompat f61831b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f61832c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f61833d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f61834e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f61835f;

    public static t a(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("icon");
        CharSequence charSequence = bundle.getCharSequence("name");
        IconCompat iconCompatA = bundle2 != null ? IconCompat.a(bundle2) : null;
        String string = bundle.getString("uri");
        String string2 = bundle.getString("key");
        boolean z10 = bundle.getBoolean("isBot");
        boolean z11 = bundle.getBoolean("isImportant");
        t tVar = new t();
        tVar.f61830a = charSequence;
        tVar.f61831b = iconCompatA;
        tVar.f61832c = string;
        tVar.f61833d = string2;
        tVar.f61834e = z10;
        tVar.f61835f = z11;
        return tVar;
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        bundle.putCharSequence("name", this.f61830a);
        IconCompat iconCompat = this.f61831b;
        bundle.putBundle("icon", iconCompat != null ? iconCompat.h() : null);
        bundle.putString("uri", this.f61832c);
        bundle.putString("key", this.f61833d);
        bundle.putBoolean("isBot", this.f61834e);
        bundle.putBoolean("isImportant", this.f61835f);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        String str = this.f61833d;
        String str2 = tVar.f61833d;
        if (str == null && str2 == null) {
            return Objects.equals(Objects.toString(this.f61830a), Objects.toString(tVar.f61830a)) && Objects.equals(this.f61832c, tVar.f61832c) && Boolean.valueOf(this.f61834e).equals(Boolean.valueOf(tVar.f61834e)) && Boolean.valueOf(this.f61835f).equals(Boolean.valueOf(tVar.f61835f));
        }
        return Objects.equals(str, str2);
    }

    public final int hashCode() {
        String str = this.f61833d;
        if (str != null) {
            return str.hashCode();
        }
        return Objects.hash(this.f61830a, this.f61832c, Boolean.valueOf(this.f61834e), Boolean.valueOf(this.f61835f));
    }
}
