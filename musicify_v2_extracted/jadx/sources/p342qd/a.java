package p342qd;

import Ad.n;
import java.io.Serializable;
import java.text.DateFormat;
import java.util.Locale;
import java.util.TimeZone;
import p422ud.o;
import p422ud.s;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Serializable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final TimeZone f74268g = TimeZone.getTimeZone("UTC");
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f74269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f74270b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n f74271c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final DateFormat f74272d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Locale f74273e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.fasterxml.jackson.core.a f74274f;

    public a(o oVar, s sVar, n nVar, DateFormat dateFormat, Locale locale, com.fasterxml.jackson.core.a aVar) {
        this.f74269a = oVar;
        this.f74270b = sVar;
        this.f74271c = nVar;
        this.f74272d = dateFormat;
        this.f74273e = locale;
        this.f74274f = aVar;
    }
}
