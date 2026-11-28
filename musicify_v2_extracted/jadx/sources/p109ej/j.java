package p109ej;

import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p f57396a;

    public j(String str) {
        super(str);
        this.f57396a = null;
    }

    public static j a() {
        return new j("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either than the input has been truncated or that an embedded message misreported its own length.");
    }
}
