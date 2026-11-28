package J6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.apple.android.music.model.CollectionItemView f9170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.apple.android.music.model.CollectionItemView f9171b;

    public a(com.apple.android.music.model.CollectionItemView r2, com.apple.android.music.model.CollectionItemView r3) {
            r1 = this;
            java.lang.String r0 = "entityCollectionItemView"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f9170a = r2
            if (r3 == 0) goto Lf
            r1.f9171b = r3
            return
        Lf:
            com.apple.android.music.model.CollectionItemView r2 = r1.b()
            r1.f9171b = r2
            return
    }

    public final java.lang.String a() {
            r1 = this;
            com.apple.android.music.model.CollectionItemView r0 = r1.b()
            java.lang.String r0 = r0.getId()
            if (r0 == 0) goto L1a
            boolean r0 = Gj.A.Q(r0)
            if (r0 == 0) goto L11
            goto L1a
        L11:
            com.apple.android.music.model.CollectionItemView r1 = r1.b()
            java.lang.String r1 = r1.getId()
            return r1
        L1a:
            java.lang.String r1 = ""
            return r1
    }

    public final com.apple.android.music.model.CollectionItemView b() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.f9170a
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.String r0 = "mEntityCollectionItemView"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }
}
