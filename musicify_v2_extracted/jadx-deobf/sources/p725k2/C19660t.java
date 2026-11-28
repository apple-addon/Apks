package p725k2;

import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import java.util.Objects;

/* JADX INFO: renamed from: k2.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19660t {

    /* JADX INFO: renamed from: a */
    public CharSequence f63434a;

    /* JADX INFO: renamed from: b */
    public IconCompat f63435b;

    /* JADX INFO: renamed from: c */
    public String f63436c;

    /* JADX INFO: renamed from: d */
    public String f63437d;

    /* JADX INFO: renamed from: e */
    public boolean f63438e;

    /* JADX INFO: renamed from: f */
    public boolean f63439f;

    /* JADX INFO: renamed from: a */
    public static C19660t m26243a(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("icon");
        CharSequence charSequence = bundle.getCharSequence("name");
        IconCompat iconCompatM11638a = bundle2 != null ? IconCompat.m11638a(bundle2) : null;
        String string = bundle.getString("uri");
        String string2 = bundle.getString("key");
        boolean z10 = bundle.getBoolean("isBot");
        boolean z11 = bundle.getBoolean("isImportant");
        C19660t c19660t = new C19660t();
        c19660t.f63434a = charSequence;
        c19660t.f63435b = iconCompatM11638a;
        c19660t.f63436c = string;
        c19660t.f63437d = string2;
        c19660t.f63438e = z10;
        c19660t.f63439f = z11;
        return c19660t;
    }

    /* JADX INFO: renamed from: b */
    public final Bundle m26244b() {
        Bundle bundle = new Bundle();
        bundle.putCharSequence("name", this.f63434a);
        IconCompat iconCompat = this.f63435b;
        bundle.putBundle("icon", iconCompat != null ? iconCompat.m11645h() : null);
        bundle.putString("uri", this.f63436c);
        bundle.putString("key", this.f63437d);
        bundle.putBoolean("isBot", this.f63438e);
        bundle.putBoolean("isImportant", this.f63439f);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C19660t)) {
            return false;
        }
        C19660t c19660t = (C19660t) obj;
        String str = this.f63437d;
        String str2 = c19660t.f63437d;
        if (str == null && str2 == null) {
            return Objects.equals(Objects.toString(this.f63434a), Objects.toString(c19660t.f63434a)) && Objects.equals(this.f63436c, c19660t.f63436c) && Boolean.valueOf(this.f63438e).equals(Boolean.valueOf(c19660t.f63438e)) && Boolean.valueOf(this.f63439f).equals(Boolean.valueOf(c19660t.f63439f));
        }
        return Objects.equals(str, str2);
    }

    public final int hashCode() {
        String str = this.f63437d;
        if (str != null) {
            return str.hashCode();
        }
        return Objects.hash(this.f63434a, this.f63436c, Boolean.valueOf(this.f63438e), Boolean.valueOf(this.f63439f));
    }
}
