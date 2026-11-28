package p428U9;

import java.io.Serializable;
import java.util.Calendar;
import java.util.TimeZone;

/* JADX INFO: renamed from: U9.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6673b implements Serializable {

    /* JADX INFO: renamed from: a */
    public String f22513a;

    /* JADX INFO: renamed from: b */
    public long f22514b;

    /* JADX INFO: renamed from: c */
    public boolean f22515c;

    /* JADX INFO: renamed from: d */
    public long f22516d;

    /* JADX INFO: renamed from: e */
    public long f22517e;

    /* JADX INFO: renamed from: a */
    public final long m9036a() {
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("GMT"));
        long timeInMillis = calendar.getTimeInMillis();
        calendar.set(1, 2001);
        calendar.set(2, 0);
        calendar.set(5, 1);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(11, 0);
        long timeInMillis2 = (timeInMillis - calendar.getTimeInMillis()) / 1000;
        this.f22517e = timeInMillis2;
        return timeInMillis2;
    }
}
