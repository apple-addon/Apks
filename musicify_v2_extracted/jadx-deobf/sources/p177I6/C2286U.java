package p177I6;

import java.util.concurrent.FutureTask;
import java.util.function.Predicate;

/* JADX INFO: renamed from: I6.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2286U implements Predicate {
    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        return !((FutureTask) ((Runnable) obj)).isDone();
    }
}
