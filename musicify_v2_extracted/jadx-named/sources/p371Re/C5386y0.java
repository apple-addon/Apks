package p371Re;

import android.content.SharedPreferences;
import ne.C20856m;

/* JADX INFO: renamed from: Re.y0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5386y0 {

    /* JADX INFO: renamed from: a */
    public final String f18459a;

    /* JADX INFO: renamed from: b */
    public final long f18460b;

    /* JADX INFO: renamed from: c */
    public boolean f18461c;

    /* JADX INFO: renamed from: d */
    public long f18462d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C5381x0 f18463e;

    public C5386y0(C5381x0 c5381x0, String str, long j10) {
        this.f18463e = c5381x0;
        C20856m.m27424e(str);
        this.f18459a = str;
        this.f18460b = j10;
    }

    /* JADX INFO: renamed from: a */
    public final long m7999a() {
        if (!this.f18461c) {
            this.f18461c = true;
            this.f18462d = this.f18463e.m7989q().getLong(this.f18459a, this.f18460b);
        }
        return this.f18462d;
    }

    /* JADX INFO: renamed from: b */
    public final void m8000b(long j10) {
        SharedPreferences.Editor editorEdit = this.f18463e.m7989q().edit();
        editorEdit.putLong(this.f18459a, j10);
        editorEdit.apply();
        this.f18462d = j10;
    }
}
