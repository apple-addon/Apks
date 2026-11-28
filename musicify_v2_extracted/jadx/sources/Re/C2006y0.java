package Re;

import android.content.SharedPreferences;
import p283ne.C5538m;

/* JADX INFO: renamed from: Re.y0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2006y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f18224b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f18225c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f18226d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C2001x0 f18227e;

    public C2006y0(C2001x0 c2001x0, String str, long j10) {
        this.f18227e = c2001x0;
        C5538m.e(str);
        this.f18223a = str;
        this.f18224b = j10;
    }

    public final long a() {
        if (!this.f18225c) {
            this.f18225c = true;
            this.f18226d = this.f18227e.q().getLong(this.f18223a, this.f18224b);
        }
        return this.f18226d;
    }

    public final void b(long j10) {
        SharedPreferences.Editor editorEdit = this.f18227e.q().edit();
        editorEdit.putLong(this.f18223a, j10);
        editorEdit.apply();
        this.f18226d = j10;
    }
}
