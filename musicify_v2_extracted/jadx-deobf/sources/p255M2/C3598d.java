package p255M2;

import android.content.SharedPreferences;
import java.util.Set;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: M2.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3598d {

    /* JADX INFO: renamed from: a */
    public final SharedPreferences f12117a;

    /* JADX INFO: renamed from: b */
    public final Set<String> f12118b;

    public C3598d(SharedPreferences prefs, Set<String> set) {
        C19981l.m26525g(prefs, "prefs");
        this.f12117a = prefs;
        this.f12118b = set;
    }
}
