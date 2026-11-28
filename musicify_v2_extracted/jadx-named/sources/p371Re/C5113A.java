package p371Re;

import java.util.Calendar;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import p195J3.C2495e;

/* JADX INFO: renamed from: Re.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5113A extends AbstractC5382x1 {

    /* JADX INFO: renamed from: c */
    public long f17390c;

    /* JADX INFO: renamed from: d */
    public String f17391d;

    @Override // p371Re.AbstractC5382x1
    /* JADX INFO: renamed from: l */
    public final boolean mo7410l() {
        Calendar calendar = Calendar.getInstance();
        this.f17390c = TimeUnit.MINUTES.convert(calendar.get(16) + calendar.get(15), TimeUnit.MILLISECONDS);
        Locale locale = Locale.getDefault();
        String language = locale.getLanguage();
        Locale locale2 = Locale.ENGLISH;
        this.f17391d = C2495e.m3980a(language.toLowerCase(locale2), "-", locale.getCountry().toLowerCase(locale2));
        return false;
    }

    /* JADX INFO: renamed from: m */
    public final long m7411m() {
        m7992h();
        return this.f17390c;
    }

    /* JADX INFO: renamed from: n */
    public final String m7412n() {
        m7992h();
        return this.f17391d;
    }
}
