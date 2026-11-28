package I6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class U implements java.util.function.Predicate {
    @Override // java.util.function.Predicate
    public final boolean test(java.lang.Object r1) {
            r0 = this;
            java.lang.Runnable r1 = (java.lang.Runnable) r1
            java.util.concurrent.FutureTask r1 = (java.util.concurrent.FutureTask) r1
            boolean r0 = r1.isDone()
            r0 = r0 ^ 1
            return r0
    }
}
