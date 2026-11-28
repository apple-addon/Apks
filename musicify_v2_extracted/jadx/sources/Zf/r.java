package Zf;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface r extends ExecutorService {
    @Override // java.util.concurrent.ExecutorService
    <T> q<T> submit(Callable<T> callable);
}
