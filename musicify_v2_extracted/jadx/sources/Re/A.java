package Re;

import J3.C1334e;
import java.util.Calendar;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A extends AbstractC2002x1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f17171c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f17172d;

    @Override // Re.AbstractC2002x1
    public final boolean l() {
        Calendar calendar = Calendar.getInstance();
        this.f17171c = TimeUnit.MINUTES.convert(calendar.get(16) + calendar.get(15), TimeUnit.MILLISECONDS);
        Locale locale = Locale.getDefault();
        String language = locale.getLanguage();
        Locale locale2 = Locale.ENGLISH;
        this.f17172d = C1334e.a(language.toLowerCase(locale2), "-", locale.getCountry().toLowerCase(locale2));
        return false;
    }

    public final long m() {
        h();
        return this.f17171c;
    }

    public final String n() {
        h();
        return this.f17172d;
    }
}
