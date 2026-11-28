package M2;

import android.content.SharedPreferences;
import java.util.Set;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f11976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set<String> f11977b;

    public d(SharedPreferences prefs, Set<String> set) {
        l.g(prefs, "prefs");
        this.f11976a = prefs;
        this.f11977b = set;
    }
}
