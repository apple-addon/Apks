package ke;

import je.C19514d;

/* JADX INFO: renamed from: ke.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19932m extends UnsupportedOperationException {

    /* JADX INFO: renamed from: a */
    public final C19514d f64498a;

    public C19932m(C19514d c19514d) {
        this.f64498a = c19514d;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return "Missing ".concat(String.valueOf(this.f64498a));
    }
}
