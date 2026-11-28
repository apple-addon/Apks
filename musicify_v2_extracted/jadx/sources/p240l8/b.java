package p240l8;

import I.W;
import com.apple.android.music.R;
import java.util.Map;
import kotlin.jvm.internal.l;
import p042bi.y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f63436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f63437b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f63438c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map<String, String> f63439d;

    public b(String str, int i10, Integer num, Map<String, String> concernIdsAndLabels) {
        l.g(concernIdsAndLabels, "concernIdsAndLabels");
        this.f63436a = str;
        this.f63437b = i10;
        this.f63438c = num;
        this.f63439d = concernIdsAndLabels;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return l.c(this.f63436a, bVar.f63436a) && this.f63437b == bVar.f63437b && l.c(this.f63438c, bVar.f63438c) && l.c(this.f63439d, bVar.f63439d);
    }

    public final int hashCode() {
        String str = this.f63436a;
        int iA = W.a(this.f63437b, (str == null ? 0 : str.hashCode()) * 31, 31);
        Integer num = this.f63438c;
        return this.f63439d.hashCode() + ((iA + (num != null ? num.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "ReportConcernBagResponse(reportConcernURL=" + this.f63436a + ", concernActionTitleResId=" + this.f63437b + ", commentHintResId=" + this.f63438c + ", concernIdsAndLabels=" + this.f63439d + ")";
    }

    public b() {
        this(null, R.string.report_concern_activity_title, null, y.f36259a);
    }
}
