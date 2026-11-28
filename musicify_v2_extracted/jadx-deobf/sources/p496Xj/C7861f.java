package p496Xj;

import java.util.concurrent.Executor;
import p292Nj.AbstractC4106i0;
import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: Xj.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C7861f extends AbstractC4106i0 {

    /* JADX INFO: renamed from: b */
    public ExecutorC7856a f26838b;

    @Override // p292Nj.AbstractC4044C
    /* JADX INFO: renamed from: c0 */
    public final void mo6124c0(InterfaceC18310e interfaceC18310e, Runnable runnable) {
        ExecutorC7856a.m10297c(this.f26838b, runnable, 6);
    }

    @Override // p292Nj.AbstractC4044C
    /* JADX INFO: renamed from: l0 */
    public final void mo6125l0(InterfaceC18310e interfaceC18310e, Runnable runnable) {
        ExecutorC7856a.m10297c(this.f26838b, runnable, 2);
    }

    @Override // p292Nj.AbstractC4106i0
    /* JADX INFO: renamed from: z0 */
    public final Executor mo6225z0() {
        return this.f26838b;
    }
}
