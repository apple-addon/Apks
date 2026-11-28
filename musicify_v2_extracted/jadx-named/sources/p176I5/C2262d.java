package p176I5;

import android.content.Context;
import androidx.window.extensions.layout.WindowLayoutComponent;
import java.util.LinkedHashMap;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import p114F5.C1282d;
import p135G5.C1554j;
import p544a5.ExecutorC8417i;

/* JADX INFO: renamed from: I5.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C2262d extends C2261c {

    /* JADX INFO: renamed from: g */
    public final ReentrantLock f7275g;

    /* JADX INFO: renamed from: h */
    public final LinkedHashMap f7276h;

    /* JADX INFO: renamed from: i */
    public final LinkedHashMap f7277i;

    public C2262d(WindowLayoutComponent windowLayoutComponent, C1282d c1282d) {
        super(windowLayoutComponent, c1282d);
        this.f7275g = new ReentrantLock();
        this.f7276h = new LinkedHashMap();
        this.f7277i = new LinkedHashMap();
    }

    @Override // p176I5.C2261c, p176I5.C2259a, p156H5.InterfaceC1899a
    /* JADX INFO: renamed from: a */
    public final void mo3204a(Context context, ExecutorC8417i executorC8417i, C1554j c1554j) {
        ReentrantLock reentrantLock = this.f7275g;
        reentrantLock.lock();
        LinkedHashMap linkedHashMap = this.f7276h;
        try {
            C2266h c2266h = (C2266h) linkedHashMap.get(context);
            LinkedHashMap linkedHashMap2 = this.f7277i;
            if (c2266h != null) {
                c2266h.m3633a(c1554j);
                linkedHashMap2.put(c1554j, context);
            } else {
                C2266h c2266h2 = new C2266h(context);
                linkedHashMap.put(context, c2266h2);
                linkedHashMap2.put(c1554j, context);
                c2266h2.m3633a(c1554j);
                this.f7269a.addWindowLayoutInfoListener(context, c2266h2);
            }
            Unit unit = Unit.f64582a;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // p176I5.C2261c, p176I5.C2259a, p156H5.InterfaceC1899a
    /* JADX INFO: renamed from: b */
    public final void mo3205b(C1554j c1554j) {
        ReentrantLock reentrantLock = this.f7275g;
        reentrantLock.lock();
        LinkedHashMap linkedHashMap = this.f7277i;
        try {
            Context context = (Context) linkedHashMap.get(c1554j);
            if (context == null) {
                reentrantLock.unlock();
                return;
            }
            LinkedHashMap linkedHashMap2 = this.f7276h;
            C2266h c2266h = (C2266h) linkedHashMap2.get(context);
            if (c2266h == null) {
                reentrantLock.unlock();
                return;
            }
            ReentrantLock reentrantLock2 = c2266h.f7279b;
            reentrantLock2.lock();
            try {
                c2266h.f7281d.remove(c1554j);
                reentrantLock2.unlock();
                linkedHashMap.remove(c1554j);
                if (c2266h.f7281d.isEmpty()) {
                    linkedHashMap2.remove(context);
                    this.f7269a.removeWindowLayoutInfoListener(c2266h);
                }
                Unit unit = Unit.f64582a;
                reentrantLock.unlock();
            } catch (Throwable th2) {
                reentrantLock2.unlock();
                throw th2;
            }
        } catch (Throwable th3) {
            reentrantLock.unlock();
            throw th3;
        }
    }
}
