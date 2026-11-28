package p626ej;

import java.io.IOException;

/* JADX INFO: renamed from: ej.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18322j extends IOException {

    /* JADX INFO: renamed from: a */
    public InterfaceC18328p f58917a;

    public C18322j(String str) {
        super(str);
        this.f58917a = null;
    }

    /* JADX INFO: renamed from: a */
    public static C18322j m24430a() {
        return new C18322j("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either than the input has been truncated or that an embedded message misreported its own length.");
    }
}
