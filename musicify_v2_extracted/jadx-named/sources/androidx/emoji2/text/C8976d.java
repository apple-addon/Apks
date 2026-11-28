package androidx.emoji2.text;

import java.util.concurrent.ThreadPoolExecutor;
import p359R2.C4952l;

/* JADX INFO: renamed from: androidx.emoji2.text.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8976d extends C8975c.h {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C8975c.h f31294a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ThreadPoolExecutor f31295b;

    public C8976d(C8975c.h hVar, ThreadPoolExecutor threadPoolExecutor) {
        this.f31294a = hVar;
        this.f31295b = threadPoolExecutor;
    }

    @Override // androidx.emoji2.text.C8975c.h
    /* JADX INFO: renamed from: a */
    public final void mo12119a(Throwable th2) {
        ThreadPoolExecutor threadPoolExecutor = this.f31295b;
        try {
            this.f31294a.mo12119a(th2);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // androidx.emoji2.text.C8975c.h
    /* JADX INFO: renamed from: b */
    public final void mo12120b(C4952l c4952l) {
        ThreadPoolExecutor threadPoolExecutor = this.f31295b;
        try {
            this.f31294a.mo12120b(c4952l);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
