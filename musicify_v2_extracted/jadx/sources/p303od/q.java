package p303od;

import java.io.Serializable;
import p164hd.F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q implements Serializable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final q f67388h = new q(Boolean.TRUE, null, null, null, null, null, null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final q f67389j = new q(Boolean.FALSE, null, null, null, null, null, null);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final q f67390k = new q(null, null, null, null, null, null, null);
    private static final long serialVersionUID = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Boolean f67391a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f67392b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f67393c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f67394d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient a f67395e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final F f67396f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final F f67397g;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    public q(Boolean bool, String str, Integer num, String str2, a aVar, F f10, F f11) {
        this.f67391a = bool;
        this.f67392b = str;
        this.f67393c = num;
        this.f67394d = (str2 == null || str2.isEmpty()) ? null : str2;
        this.f67395e = aVar;
        this.f67396f = f10;
        this.f67397g = f11;
    }

    public Object readResolve() {
        if (this.f67392b != null || this.f67393c != null || this.f67394d != null || this.f67395e != null || this.f67396f != null || this.f67397g != null) {
            return this;
        }
        Boolean bool = this.f67391a;
        if (bool == null) {
            return f67390k;
        }
        return bool.booleanValue() ? f67388h : f67389j;
    }
}
