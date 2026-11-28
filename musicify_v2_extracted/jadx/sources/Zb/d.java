package Zb;

import com.apple.android.music.connect.fragments.ReportConcernFragment;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f28267b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f28268c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f28269d;

    public /* synthetic */ d(ReportConcernFragment reportConcernFragment, List list, int i10) {
        this.f28266a = 2;
        this.f28267b = reportConcernFragment;
        this.f28269d = list;
        this.f28268c = i10;
    }

    @Override // p308oi.a
    public final Object invoke() {
        int i10 = this.f28268c;
        List list = this.f28269d;
        Object obj = this.f28267b;
        switch (this.f28266a) {
            case 0:
                ((p) obj).invoke(Integer.valueOf(i10), list);
                break;
            case 1:
                ((p) obj).invoke(Integer.valueOf(i10), list);
                break;
            default:
                int i11 = ReportConcernFragment.f42932c;
                ReportConcernFragment reportConcernFragment = (ReportConcernFragment) obj;
                reportConcernFragment.t1().notifyConcernSelected(!kotlin.jvm.internal.l.c(reportConcernFragment.t1().getSelectedConcernFlow().getValue(), ((Map.Entry) list.get(i10)).getKey()) ? (String) ((Map.Entry) list.get(i10)).getKey() : null);
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ d(p pVar, int i10, List list, int i11) {
        this.f28266a = i11;
        this.f28267b = pVar;
        this.f28268c = i10;
        this.f28269d = list;
    }
}
