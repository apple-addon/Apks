package p352Qg;

import android.text.TextUtils;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import p306Oc.C4446c;
import p393Sg.C6201a;

/* JADX INFO: renamed from: Qg.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4803n {

    /* JADX INFO: renamed from: b */
    public static final long f16051b = TimeUnit.HOURS.toSeconds(1);

    /* JADX INFO: renamed from: c */
    public static final Pattern f16052c = Pattern.compile("\\AA[\\w-]{38}\\z");

    /* JADX INFO: renamed from: d */
    public static C4803n f16053d;

    /* JADX INFO: renamed from: a */
    public final C4446c f16054a;

    public C4803n(C4446c c4446c) {
        this.f16054a = c4446c;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m7083a(C6201a c6201a) {
        if (TextUtils.isEmpty(c6201a.f20890d)) {
            return true;
        }
        long j10 = c6201a.f20892f + c6201a.f20893g;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.f16054a.getClass();
        return j10 < timeUnit.toSeconds(System.currentTimeMillis()) + f16051b;
    }
}
