package p366rg;

import java.util.HashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f75138a;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final HashMap f75139a = new HashMap();

        public final void a(String str, boolean z10) {
            this.f75139a.put(str, Boolean.toString(z10));
        }

        public final void b(String str, long j10) {
            this.f75139a.put(str, Long.toString(j10));
        }

        public final void c(String str, String str2) {
            this.f75139a.put(str, str2);
        }
    }

    public b(a aVar) {
        this.f75138a = aVar.f75139a;
    }
}
