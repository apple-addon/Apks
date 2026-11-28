package p923w3;

import android.text.TextUtils;
import java.util.Objects;

/* JADX INFO: renamed from: w3.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C24293c {

    /* JADX INFO: renamed from: a */
    public String f82029a;

    /* JADX INFO: renamed from: b */
    public int f82030b;

    /* JADX INFO: renamed from: c */
    public int f82031c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C24293c)) {
            return false;
        }
        C24293c c24293c = (C24293c) obj;
        int i10 = this.f82031c;
        String str = this.f82029a;
        int i11 = this.f82030b;
        if (i11 < 0 || c24293c.f82030b < 0) {
            return TextUtils.equals(str, c24293c.f82029a) && i10 == c24293c.f82031c;
        }
        return TextUtils.equals(str, c24293c.f82029a) && i11 == c24293c.f82030b && i10 == c24293c.f82031c;
    }

    public final int hashCode() {
        return Objects.hash(this.f82029a, Integer.valueOf(this.f82031c));
    }
}
