package Zd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements java.util.Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ Zd.b f28331a = null;

    static {
            Zd.b r0 = new Zd.b
            r0.<init>()
            Zd.b.f28331a = r0
            return
    }

    @Override // java.util.Comparator
    public final int compare(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            com.google.android.gms.common.api.Scope r2 = (com.google.android.gms.common.api.Scope) r2
            com.google.android.gms.common.api.Scope r1 = (com.google.android.gms.common.api.Scope) r1
            java.lang.String r0 = r1.f52821b
            java.lang.String r1 = r2.f52821b
            int r0 = r0.compareTo(r1)
            return r0
    }
}
