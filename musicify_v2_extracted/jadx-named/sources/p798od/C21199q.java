package p798od;

import java.io.Serializable;
import p674hd.EnumC18924F;

/* JADX INFO: renamed from: od.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21199q implements Serializable {

    /* JADX INFO: renamed from: h */
    public static final C21199q f69065h = new C21199q(Boolean.TRUE, null, null, null, null, null, null);

    /* JADX INFO: renamed from: j */
    public static final C21199q f69066j = new C21199q(Boolean.FALSE, null, null, null, null, null, null);

    /* JADX INFO: renamed from: k */
    public static final C21199q f69067k = new C21199q(null, null, null, null, null, null, null);
    private static final long serialVersionUID = -1;

    /* JADX INFO: renamed from: a */
    public final Boolean f69068a;

    /* JADX INFO: renamed from: b */
    public final String f69069b;

    /* JADX INFO: renamed from: c */
    public final Integer f69070c;

    /* JADX INFO: renamed from: d */
    public final String f69071d;

    /* JADX INFO: renamed from: e */
    public final transient a f69072e;

    /* JADX INFO: renamed from: f */
    public final EnumC18924F f69073f;

    /* JADX INFO: renamed from: g */
    public final EnumC18924F f69074g;

    /* JADX INFO: renamed from: od.q$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    public C21199q(Boolean bool, String str, Integer num, String str2, a aVar, EnumC18924F enumC18924F, EnumC18924F enumC18924F2) {
        this.f69068a = bool;
        this.f69069b = str;
        this.f69070c = num;
        this.f69071d = (str2 == null || str2.isEmpty()) ? null : str2;
        this.f69072e = aVar;
        this.f69073f = enumC18924F;
        this.f69074g = enumC18924F2;
    }

    public Object readResolve() {
        if (this.f69069b != null || this.f69070c != null || this.f69071d != null || this.f69072e != null || this.f69073f != null || this.f69074g != null) {
            return this;
        }
        Boolean bool = this.f69068a;
        if (bool == null) {
            return f69067k;
        }
        return bool.booleanValue() ? f69065h : f69066j;
    }
}
