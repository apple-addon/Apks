package Zg;

import java.util.Locale;
import java.util.UUID;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final L f28448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p308oi.a<UUID> f28449b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f28450c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f28451d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public v f28452e;

    public C() {
        throw null;
    }

    public C(int i10) {
        L l = L.f28475a;
        B uuidGenerator = B.f28447a;
        kotlin.jvm.internal.l.g(uuidGenerator, "uuidGenerator");
        this.f28448a = l;
        this.f28449b = uuidGenerator;
        this.f28450c = a();
        this.f28451d = -1;
    }

    public final String a() {
        String string = this.f28449b.invoke().toString();
        kotlin.jvm.internal.l.f(string, "uuidGenerator().toString()");
        String lowerCase = Gj.w.B(string, "-", "").toLowerCase(Locale.ROOT);
        kotlin.jvm.internal.l.f(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        return lowerCase;
    }
}
