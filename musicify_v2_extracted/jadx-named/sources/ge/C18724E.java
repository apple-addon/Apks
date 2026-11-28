package ge;

import be.C9984d;
import be.C9986e;
import com.google.android.gms.common.api.Status;

/* JADX INFO: renamed from: ge.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18724E implements C9986e.a {

    /* JADX INFO: renamed from: a */
    public final Status f60284a;

    /* JADX INFO: renamed from: b */
    public final C9984d f60285b;

    /* JADX INFO: renamed from: c */
    public final String f60286c;

    /* JADX INFO: renamed from: d */
    public final String f60287d;

    /* JADX INFO: renamed from: e */
    public final boolean f60288e;

    public C18724E(Status status, C9984d c9984d, String str, String str2, boolean z10) {
        this.f60284a = status;
        this.f60285b = c9984d;
        this.f60286c = str;
        this.f60287d = str2;
        this.f60288e = z10;
    }

    @Override // be.C9986e.a
    /* JADX INFO: renamed from: L */
    public final C9984d mo14230L() {
        return this.f60285b;
    }

    @Override // ke.InterfaceC19930k
    /* JADX INFO: renamed from: d */
    public final Status mo5443d() {
        return this.f60284a;
    }

    @Override // be.C9986e.a
    /* JADX INFO: renamed from: f */
    public final String mo14231f() {
        return this.f60287d;
    }

    @Override // be.C9986e.a
    /* JADX INFO: renamed from: n */
    public final boolean mo14232n() {
        return this.f60288e;
    }

    @Override // be.C9986e.a
    /* JADX INFO: renamed from: r */
    public final String mo14233r() {
        return this.f60286c;
    }
}
