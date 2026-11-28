package p371Re;

import android.content.SharedPreferences;
import ne.C20856m;

/* JADX INFO: renamed from: Re.A0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5114A0 {

    /* JADX INFO: renamed from: a */
    public final String f17392a;

    /* JADX INFO: renamed from: b */
    public boolean f17393b;

    /* JADX INFO: renamed from: c */
    public String f17394c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C5381x0 f17395d;

    public C5114A0(C5381x0 c5381x0, String str) {
        this.f17395d = c5381x0;
        C20856m.m27424e(str);
        this.f17392a = str;
    }

    /* JADX INFO: renamed from: a */
    public final String m7413a() {
        if (!this.f17393b) {
            this.f17393b = true;
            this.f17394c = this.f17395d.m7989q().getString(this.f17392a, null);
        }
        return this.f17394c;
    }

    /* JADX INFO: renamed from: b */
    public final void m7414b(String str) {
        SharedPreferences.Editor editorEdit = this.f17395d.m7989q().edit();
        editorEdit.putString(this.f17392a, str);
        editorEdit.apply();
        this.f17394c = str;
    }
}
