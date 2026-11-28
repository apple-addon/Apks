package p466x0;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import kotlin.Pair;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Locale f82546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f82547b = new LinkedHashMap();

    public M(Locale locale) {
        this.f82546a = locale;
    }

    public abstract String a(long j10, String str, Locale locale);

    public abstract L b(long j10);

    public abstract T c(Locale locale);

    public abstract int d();

    public abstract P e(int i10, int i11);

    public abstract P f(long j10);

    public abstract L g();

    public abstract List<Pair<String, String>> h();

    public abstract L i(String str, String str2, Locale locale);

    public abstract P j(P p8, int i10);
}
