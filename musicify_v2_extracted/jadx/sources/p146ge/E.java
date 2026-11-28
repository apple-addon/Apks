package p146ge;

import com.google.android.gms.common.api.Status;
import p038be.C3115d;
import p038be.C3116e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class E implements C3116e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Status f58726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3115d f58727b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f58728c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f58729d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f58730e;

    public E(Status status, C3115d c3115d, String str, String str2, boolean z10) {
        this.f58726a = status;
        this.f58727b = c3115d;
        this.f58728c = str;
        this.f58729d = str2;
        this.f58730e = z10;
    }

    @Override // p038be.C3116e.a
    public final C3115d L() {
        return this.f58727b;
    }

    @Override // p227ke.k
    public final Status d() {
        return this.f58726a;
    }

    @Override // p038be.C3116e.a
    public final String f() {
        return this.f58729d;
    }

    @Override // p038be.C3116e.a
    public final boolean n() {
        return this.f58730e;
    }

    @Override // p038be.C3116e.a
    public final String r() {
        return this.f58728c;
    }
}
