package p224kb;

/* JADX INFO: renamed from: kb.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5252f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.gson.Gson f62724a = null;

    static {
            com.google.gson.Gson r0 = com.apple.android.music.model.serialization.GsonFactory.createGson()
            p224kb.C5252f.f62724a = r0
            return
    }

    public static final Mh.m a(java.lang.String r1, java.util.HashMap r2, java.util.Map r3, java.lang.Class r4) {
            java.lang.String r0 = "url"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "responseClass"
            kotlin.jvm.internal.l.g(r4, r0)
            kb.c r0 = new kb.c
            r0.<init>(r1, r2, r3, r4)
            Mh.a r1 = new Mh.a
            r1.<init>(r0)
            zh.l r2 = p502yh.a.a()
            Mh.m r1 = r1.i(r2)
            return r1
    }
}
