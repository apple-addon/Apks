package p228Kf;

import android.app.Activity;
import p118F9.C1364j;

/* JADX INFO: renamed from: Kf.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3311q extends AbstractC3295a {

    /* JADX INFO: renamed from: a */
    public final Activity f11127a;

    public /* synthetic */ C3311q(Activity activity) {
        this.f11127a = activity;
    }

    @Override // p228Kf.AbstractC3295a
    /* JADX INFO: renamed from: a */
    public final Activity mo5174a() {
        return this.f11127a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC3295a) {
            return this.f11127a.equals(((AbstractC3295a) obj).mo5174a());
        }
        return false;
    }

    public final int hashCode() {
        return this.f11127a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return C1364j.m2297c("AgeSignalsAccessRequest{activity=", this.f11127a.toString(), "}");
    }
}
