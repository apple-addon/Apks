package Re;

import android.content.SharedPreferences;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f17173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f17174b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f17175c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C2001x0 f17176d;

    public A0(C2001x0 c2001x0, String str) {
        this.f17176d = c2001x0;
        C5538m.e(str);
        this.f17173a = str;
    }

    public final String a() {
        if (!this.f17174b) {
            this.f17174b = true;
            this.f17175c = this.f17176d.q().getString(this.f17173a, null);
        }
        return this.f17175c;
    }

    public final void b(String str) {
        SharedPreferences.Editor editorEdit = this.f17176d.q().edit();
        editorEdit.putString(this.f17173a, str);
        editorEdit.apply();
        this.f17175c = str;
    }
}
