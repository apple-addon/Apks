package Re;

import F.C1093a;
import p283ne.C5538m;

/* JADX INFO: renamed from: Re.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1886a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f17692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f17693b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1995w f17694c;

    public RunnableC1886a(C1995w c1995w, String str, long j10) {
        this.f17692a = str;
        this.f17693b = j10;
        this.f17694c = c1995w;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        C1995w c1995w = this.f17694c;
        c1995w.g();
        String str = this.f17692a;
        C5538m.e(str);
        C1093a c1093a = c1995w.f18171c;
        boolean zIsEmpty = c1093a.isEmpty();
        long j10 = this.f17693b;
        if (zIsEmpty) {
            c1995w.f18172d = j10;
        }
        Integer num = (Integer) c1093a.get(str);
        if (num != null) {
            c1093a.put(str, Integer.valueOf(num.intValue() + 1));
        } else if (c1093a.f3590c >= 100) {
            c1995w.j().f17994j.b("Too many ads visible");
        } else {
            c1093a.put(str, 1);
            c1995w.f18170b.put(str, Long.valueOf(j10));
        }
    }
}
