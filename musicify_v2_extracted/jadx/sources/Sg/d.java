package Sg;

import com.google.auto.value.AutoValue;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@AutoValue
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f20645a = 0;

    /* JADX INFO: compiled from: MusicApp */
    @AutoValue.Builder
    public static abstract class a {
    }

    static {
        c.a aVar = c.a.ATTEMPT_MIGRATION;
        if (aVar == null) {
            throw new NullPointerException("Null registrationStatus");
        }
        new Sg.a(null, aVar, null, null, 0L, 0L, null);
    }

    public abstract String a();

    public abstract long b();

    public abstract String c();

    public abstract String d();

    public abstract String e();

    public abstract c.a f();

    public abstract long g();
}
