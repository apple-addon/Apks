package androidx.emoji2.text;

import R2.l;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d extends c.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c.h f30837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ThreadPoolExecutor f30838b;

    public d(c.h hVar, ThreadPoolExecutor threadPoolExecutor) {
        this.f30837a = hVar;
        this.f30838b = threadPoolExecutor;
    }

    @Override // androidx.emoji2.text.c.h
    public final void a(Throwable th2) {
        ThreadPoolExecutor threadPoolExecutor = this.f30838b;
        try {
            this.f30837a.a(th2);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // androidx.emoji2.text.c.h
    public final void b(l lVar) {
        ThreadPoolExecutor threadPoolExecutor = this.f30838b;
        try {
            this.f30837a.b(lVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
