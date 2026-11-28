package p176I5;

import android.app.Activity;
import android.content.Context;
import androidx.window.extensions.layout.WindowLayoutComponent;
import androidx.window.extensions.layout.WindowLayoutInfo;
import androidx.window.layout.adapter.extensions.MulticastConsumer;
import bi.C10085x;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.internal.C19965G;
import p114F5.C1282d;
import p135G5.C1554j;
import p544a5.ExecutorC8417i;

/* JADX INFO: renamed from: I5.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C2261c extends C2259a {

    /* JADX INFO: renamed from: a */
    public final WindowLayoutComponent f7269a;

    /* JADX INFO: renamed from: b */
    public final C1282d f7270b;

    /* JADX INFO: renamed from: c */
    public final ReentrantLock f7271c = new ReentrantLock();

    /* JADX INFO: renamed from: d */
    public final LinkedHashMap f7272d = new LinkedHashMap();

    /* JADX INFO: renamed from: e */
    public final LinkedHashMap f7273e = new LinkedHashMap();

    /* JADX INFO: renamed from: f */
    public final LinkedHashMap f7274f = new LinkedHashMap();

    public C2261c(WindowLayoutComponent windowLayoutComponent, C1282d c1282d) {
        this.f7269a = windowLayoutComponent;
        this.f7270b = c1282d;
    }

    @Override // p176I5.C2259a, p156H5.InterfaceC1899a
    /* JADX INFO: renamed from: a */
    public void mo3204a(Context context, ExecutorC8417i executorC8417i, C1554j c1554j) {
        ReentrantLock reentrantLock = this.f7271c;
        reentrantLock.lock();
        LinkedHashMap linkedHashMap = this.f7272d;
        try {
            MulticastConsumer multicastConsumer = (MulticastConsumer) linkedHashMap.get(context);
            LinkedHashMap linkedHashMap2 = this.f7273e;
            if (multicastConsumer != null) {
                multicastConsumer.m13915a(c1554j);
                linkedHashMap2.put(c1554j, context);
            } else {
                MulticastConsumer multicastConsumer2 = new MulticastConsumer(context);
                linkedHashMap.put(context, multicastConsumer2);
                linkedHashMap2.put(c1554j, context);
                multicastConsumer2.m13915a(c1554j);
                if (!(context instanceof Activity)) {
                    multicastConsumer2.accept(new WindowLayoutInfo(C10085x.f36819a));
                    return;
                } else {
                    this.f7274f.put(multicastConsumer2, this.f7270b.m2241a(this.f7269a, C19965G.f64588a.mo26494b(WindowLayoutInfo.class), (Activity) context, new C2260b(1, multicastConsumer2, MulticastConsumer.class, "accept", "accept(Landroidx/window/extensions/layout/WindowLayoutInfo;)V", 0)));
                }
            }
            Unit unit = Unit.f64582a;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // p176I5.C2259a, p156H5.InterfaceC1899a
    /* JADX INFO: renamed from: b */
    public void mo3205b(C1554j c1554j) {
        ReentrantLock reentrantLock = this.f7271c;
        reentrantLock.lock();
        LinkedHashMap linkedHashMap = this.f7273e;
        try {
            Context context = (Context) linkedHashMap.get(c1554j);
            if (context == null) {
                reentrantLock.unlock();
                return;
            }
            LinkedHashMap linkedHashMap2 = this.f7272d;
            MulticastConsumer multicastConsumer = (MulticastConsumer) linkedHashMap2.get(context);
            if (multicastConsumer == null) {
                reentrantLock.unlock();
                return;
            }
            ReentrantLock reentrantLock2 = multicastConsumer.f34531b;
            reentrantLock2.lock();
            LinkedHashSet linkedHashSet = multicastConsumer.f34533d;
            try {
                linkedHashSet.remove(c1554j);
                reentrantLock2.unlock();
                linkedHashMap.remove(c1554j);
                if (linkedHashSet.isEmpty()) {
                    linkedHashMap2.remove(context);
                    C1282d.b bVar = (C1282d.b) this.f7274f.remove(multicastConsumer);
                    if (bVar != null) {
                        bVar.dispose();
                    }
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
