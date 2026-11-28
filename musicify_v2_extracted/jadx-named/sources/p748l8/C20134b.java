package p748l8;

import bi.C10086y;
import com.apple.android.music.R;
import java.util.Map;
import kotlin.jvm.internal.C19981l;
import p170I.C2084W;

/* JADX INFO: renamed from: l8.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C20134b {

    /* JADX INFO: renamed from: a */
    public final String f65060a;

    /* JADX INFO: renamed from: b */
    public final int f65061b;

    /* JADX INFO: renamed from: c */
    public final Integer f65062c;

    /* JADX INFO: renamed from: d */
    public final Map<String, String> f65063d;

    public C20134b(String str, int i10, Integer num, Map<String, String> concernIdsAndLabels) {
        C19981l.m26525g(concernIdsAndLabels, "concernIdsAndLabels");
        this.f65060a = str;
        this.f65061b = i10;
        this.f65062c = num;
        this.f65063d = concernIdsAndLabels;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20134b)) {
            return false;
        }
        C20134b c20134b = (C20134b) obj;
        return C19981l.m26521c(this.f65060a, c20134b.f65060a) && this.f65061b == c20134b.f65061b && C19981l.m26521c(this.f65062c, c20134b.f65062c) && C19981l.m26521c(this.f65063d, c20134b.f65063d);
    }

    public final int hashCode() {
        String str = this.f65060a;
        int iM3470a = C2084W.m3470a(this.f65061b, (str == null ? 0 : str.hashCode()) * 31, 31);
        Integer num = this.f65062c;
        return this.f65063d.hashCode() + ((iM3470a + (num != null ? num.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "ReportConcernBagResponse(reportConcernURL=" + this.f65060a + ", concernActionTitleResId=" + this.f65061b + ", commentHintResId=" + this.f65062c + ", concernIdsAndLabels=" + this.f65063d + ")";
    }

    public C20134b() {
        this(null, R.string.report_concern_activity_title, null, C10086y.f36820a);
    }
}
