package I5;

import G5.j;
import android.app.Activity;
import android.content.Context;
import androidx.window.extensions.layout.WindowLayoutComponent;
import androidx.window.extensions.layout.WindowLayoutInfo;
import androidx.window.layout.adapter.extensions.MulticastConsumer;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.internal.G;
import p007a5.i;
import p042bi.x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class c extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WindowLayoutComponent f7195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F5.d f7196b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ReentrantLock f7197c = new ReentrantLock();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f7198d = new LinkedHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashMap f7199e = new LinkedHashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinkedHashMap f7200f = new LinkedHashMap();

    public c(WindowLayoutComponent windowLayoutComponent, F5.d dVar) {
        this.f7195a = windowLayoutComponent;
        this.f7196b = dVar;
    }

    @Override // I5.a, H5.a
    public void a(Context context, i iVar, j jVar) {
        ReentrantLock reentrantLock = this.f7197c;
        reentrantLock.lock();
        LinkedHashMap linkedHashMap = this.f7198d;
        try {
            MulticastConsumer multicastConsumer = (MulticastConsumer) linkedHashMap.get(context);
            LinkedHashMap linkedHashMap2 = this.f7199e;
            if (multicastConsumer != null) {
                multicastConsumer.a(jVar);
                linkedHashMap2.put(jVar, context);
            } else {
                MulticastConsumer multicastConsumer2 = new MulticastConsumer(context);
                linkedHashMap.put(context, multicastConsumer2);
                linkedHashMap2.put(jVar, context);
                multicastConsumer2.a(jVar);
                if (!(context instanceof Activity)) {
                    multicastConsumer2.accept(new WindowLayoutInfo(x.f36258a));
                    return;
                } else {
                    this.f7200f.put(multicastConsumer2, this.f7196b.a(this.f7195a, G.f62970a.b(WindowLayoutInfo.class), (Activity) context, new b(1, multicastConsumer2, MulticastConsumer.class, "accept", "accept(Landroidx/window/extensions/layout/WindowLayoutInfo;)V", 0)));
                }
            }
            Unit unit = Unit.f62964a;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // I5.a, H5.a
    public void b(j jVar) {
        ReentrantLock reentrantLock = this.f7197c;
        reentrantLock.lock();
        LinkedHashMap linkedHashMap = this.f7199e;
        try {
            Context context = (Context) linkedHashMap.get(jVar);
            if (context == null) {
                reentrantLock.unlock();
                return;
            }
            LinkedHashMap linkedHashMap2 = this.f7198d;
            MulticastConsumer multicastConsumer = (MulticastConsumer) linkedHashMap2.get(context);
            if (multicastConsumer == null) {
                reentrantLock.unlock();
                return;
            }
            ReentrantLock reentrantLock2 = multicastConsumer.f34011b;
            reentrantLock2.lock();
            LinkedHashSet linkedHashSet = multicastConsumer.f34013d;
            try {
                linkedHashSet.remove(jVar);
                reentrantLock2.unlock();
                linkedHashMap.remove(jVar);
                if (linkedHashSet.isEmpty()) {
                    linkedHashMap2.remove(context);
                    F5.d.b bVar = (F5.d.b) this.f7200f.remove(multicastConsumer);
                    if (bVar != null) {
                        bVar.dispose();
                    }
                }
                Unit unit = Unit.f62964a;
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
