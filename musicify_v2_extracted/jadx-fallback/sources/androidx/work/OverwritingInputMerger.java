package androidx.work;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/work/OverwritingInputMerger;", "LM5/l;", "<init>", "()V", "work-runtime_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OverwritingInputMerger extends M5.l {
    public OverwritingInputMerger() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // M5.l
    public final androidx.work.b a(java.util.ArrayList r4) {
            r3 = this;
            androidx.work.b$a r3 = new androidx.work.b$a
            r3.<init>()
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            java.util.Iterator r4 = r4.iterator()
        Le:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L29
            java.lang.Object r1 = r4.next()
            androidx.work.b r1 = (androidx.work.b) r1
            java.util.HashMap r1 = r1.f34063a
            java.util.Map r1 = java.util.Collections.unmodifiableMap(r1)
            java.lang.String r2 = "unmodifiableMap(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            r0.putAll(r1)
            goto Le
        L29:
            r3.b(r0)
            androidx.work.b r4 = new androidx.work.b
            java.util.LinkedHashMap r3 = r3.f34064a
            r4.<init>(r3)
            androidx.work.b.C0407b.c(r4)
            return r4
    }
}
