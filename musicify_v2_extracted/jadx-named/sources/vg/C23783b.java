package vg;

import java.io.File;
import p978yg.AbstractC25403F;
import p978yg.C25406b;

/* JADX INFO: renamed from: vg.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23783b extends AbstractC23765C {

    /* JADX INFO: renamed from: a */
    public final C25406b f79564a;

    /* JADX INFO: renamed from: b */
    public final String f79565b;

    /* JADX INFO: renamed from: c */
    public final File f79566c;

    public C23783b(C25406b c25406b, String str, File file) {
        this.f79564a = c25406b;
        if (str == null) {
            throw new NullPointerException("Null sessionId");
        }
        this.f79565b = str;
        if (file == null) {
            throw new NullPointerException("Null reportFile");
        }
        this.f79566c = file;
    }

    @Override // vg.AbstractC23765C
    /* JADX INFO: renamed from: a */
    public final AbstractC25403F mo30123a() {
        return this.f79564a;
    }

    @Override // vg.AbstractC23765C
    /* JADX INFO: renamed from: b */
    public final File mo30124b() {
        return this.f79566c;
    }

    @Override // vg.AbstractC23765C
    /* JADX INFO: renamed from: c */
    public final String mo30125c() {
        return this.f79565b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC23765C)) {
            return false;
        }
        AbstractC23765C abstractC23765C = (AbstractC23765C) obj;
        return this.f79564a.equals(abstractC23765C.mo30123a()) && this.f79565b.equals(abstractC23765C.mo30125c()) && this.f79566c.equals(abstractC23765C.mo30124b());
    }

    public final int hashCode() {
        return this.f79566c.hashCode() ^ ((((this.f79564a.hashCode() ^ 1000003) * 1000003) ^ this.f79565b.hashCode()) * 1000003);
    }

    public final String toString() {
        return "CrashlyticsReportWithSessionId{report=" + this.f79564a + ", sessionId=" + this.f79565b + ", reportFile=" + this.f79566c + "}";
    }
}
