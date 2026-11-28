package p371Re;

import android.content.SharedPreferences;
import ne.C20856m;

/* JADX INFO: renamed from: Re.w0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5375w0 {

    /* JADX INFO: renamed from: a */
    public final String f18408a;

    /* JADX INFO: renamed from: b */
    public final boolean f18409b;

    /* JADX INFO: renamed from: c */
    public boolean f18410c;

    /* JADX INFO: renamed from: d */
    public boolean f18411d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C5381x0 f18412e;

    public C5375w0(C5381x0 c5381x0, String str, boolean z10) {
        this.f18412e = c5381x0;
        C20856m.m27424e(str);
        this.f18408a = str;
        this.f18409b = z10;
    }

    /* JADX INFO: renamed from: a */
    public final void m7978a(boolean z10) {
        SharedPreferences.Editor editorEdit = this.f18412e.m7989q().edit();
        editorEdit.putBoolean(this.f18408a, z10);
        editorEdit.apply();
        this.f18411d = z10;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m7979b() {
        if (!this.f18410c) {
            this.f18410c = true;
            this.f18411d = this.f18412e.m7989q().getBoolean(this.f18408a, this.f18409b);
        }
        return this.f18411d;
    }
}
