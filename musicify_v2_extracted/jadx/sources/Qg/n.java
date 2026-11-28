package Qg;

import android.text.TextUtils;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f15854b = TimeUnit.HOURS.toSeconds(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f15855c = Pattern.compile("\\AA[\\w-]{38}\\z");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static n f15856d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Oc.c f15857a;

    public n(Oc.c cVar) {
        this.f15857a = cVar;
    }

    public final boolean a(Sg.a aVar) {
        if (TextUtils.isEmpty(aVar.f20628d)) {
            return true;
        }
        long j10 = aVar.f20630f + aVar.f20631g;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.f15857a.getClass();
        return j10 < timeUnit.toSeconds(System.currentTimeMillis()) + f15854b;
    }
}
