package p054c8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends com.airbnb.epoxy.M {
    public final /* synthetic */ p054c8.c l;

    public b(p054c8.c r1) {
            r0 = this;
            r0.l = r1
            r0.<init>()
            return
    }

    @Override // com.airbnb.epoxy.M
    public final void a(androidx.recyclerview.widget.RecyclerView r2) {
            r1 = this;
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.l.g(r2, r0)
            super.a(r2)
            c8.c r2 = r1.l
            r2.getClass()
            java.util.LinkedHashSet r2 = r2.f36619a
            r2.add(r1)
            return
    }

    @Override // com.airbnb.epoxy.M
    public final void c(androidx.recyclerview.widget.RecyclerView r2) {
            r1 = this;
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.l.g(r2, r0)
            super.c(r2)
            c8.c r2 = r1.l
            r2.getClass()
            java.util.LinkedHashSet r2 = r2.f36619a
            r2.remove(r1)
            return
    }
}
