package U9;

import java.io.Serializable;
import java.util.Calendar;
import java.util.TimeZone;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f22227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f22228b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f22229c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f22230d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f22231e;

    public final long a() {
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("GMT"));
        long timeInMillis = calendar.getTimeInMillis();
        calendar.set(1, 2001);
        calendar.set(2, 0);
        calendar.set(5, 1);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(11, 0);
        long timeInMillis2 = (timeInMillis - calendar.getTimeInMillis()) / 1000;
        this.f22231e = timeInMillis2;
        return timeInMillis2;
    }
}
