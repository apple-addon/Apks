package p533Zf;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;

/* JADX INFO: renamed from: Zf.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceExecutorServiceC8298r extends ExecutorService {
    @Override // java.util.concurrent.ExecutorService
    <T> InterfaceFutureC8297q<T> submit(Callable<T> callable);
}
