package p509z3;

import java.util.HashSet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashSet<String> f87120a = new HashSet<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f87121b = "media3.common";

    public static synchronized void a(String str) {
        if (f87120a.add(str)) {
            f87121b += ", " + str;
        }
    }
}
