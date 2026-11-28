package p856rg;

import java.util.HashMap;

/* JADX INFO: renamed from: rg.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C22988b {

    /* JADX INFO: renamed from: a */
    public final HashMap f76864a;

    /* JADX INFO: renamed from: rg.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final HashMap f76865a = new HashMap();

        /* JADX INFO: renamed from: a */
        public final void m29323a(String str, boolean z10) {
            this.f76865a.put(str, Boolean.toString(z10));
        }

        /* JADX INFO: renamed from: b */
        public final void m29324b(String str, long j10) {
            this.f76865a.put(str, Long.toString(j10));
        }

        /* JADX INFO: renamed from: c */
        public final void m29325c(String str, String str2) {
            this.f76865a.put(str, str2);
        }
    }

    public C22988b(a aVar) {
        this.f76864a = aVar.f76865a;
    }
}
