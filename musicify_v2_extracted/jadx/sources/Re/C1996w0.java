package Re;

import android.content.SharedPreferences;
import p283ne.C5538m;

/* JADX INFO: renamed from: Re.w0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1996w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f18174b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f18175c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f18176d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C2001x0 f18177e;

    public C1996w0(C2001x0 c2001x0, String str, boolean z10) {
        this.f18177e = c2001x0;
        C5538m.e(str);
        this.f18173a = str;
        this.f18174b = z10;
    }

    public final void a(boolean z10) {
        SharedPreferences.Editor editorEdit = this.f18177e.q().edit();
        editorEdit.putBoolean(this.f18173a, z10);
        editorEdit.apply();
        this.f18176d = z10;
    }

    public final boolean b() {
        if (!this.f18175c) {
            this.f18175c = true;
            this.f18176d = this.f18177e.q().getBoolean(this.f18173a, this.f18174b);
        }
        return this.f18176d;
    }
}
