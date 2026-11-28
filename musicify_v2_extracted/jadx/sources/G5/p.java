package G5;

import android.content.Context;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f5055a = a.f5056a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f5056a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final q f5057b = new q();
    }

    default o a(Context context) {
        throw new p020ai.o("Must override computeCurrentWindowMetrics(context) and provide an implementation.");
    }
}
