package p443vg;

import java.io.File;
import p501yg.C6922b;
import p501yg.F;

/* JADX INFO: renamed from: vg.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6347b extends C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C6922b f77802a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f77803b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final File f77804c;

    public C6347b(C6922b c6922b, String str, File file) {
        this.f77802a = c6922b;
        if (str == null) {
            throw new NullPointerException("Null sessionId");
        }
        this.f77803b = str;
        if (file == null) {
            throw new NullPointerException("Null reportFile");
        }
        this.f77804c = file;
    }

    @Override // p443vg.C
    public final F a() {
        return this.f77802a;
    }

    @Override // p443vg.C
    public final File b() {
        return this.f77804c;
    }

    @Override // p443vg.C
    public final String c() {
        return this.f77803b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C)) {
            return false;
        }
        C c10 = (C) obj;
        return this.f77802a.equals(c10.a()) && this.f77803b.equals(c10.c()) && this.f77804c.equals(c10.b());
    }

    public final int hashCode() {
        return this.f77804c.hashCode() ^ ((((this.f77802a.hashCode() ^ 1000003) * 1000003) ^ this.f77803b.hashCode()) * 1000003);
    }

    public final String toString() {
        return "CrashlyticsReportWithSessionId{report=" + this.f77802a + ", sessionId=" + this.f77803b + ", reportFile=" + this.f77804c + "}";
    }
}
