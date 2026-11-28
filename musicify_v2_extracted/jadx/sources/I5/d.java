package I5;

import G5.j;
import android.content.Context;
import androidx.window.extensions.layout.WindowLayoutComponent;
import java.util.LinkedHashMap;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import p007a5.i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class d extends c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ReentrantLock f7201g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final LinkedHashMap f7202h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LinkedHashMap f7203i;

    public d(WindowLayoutComponent windowLayoutComponent, F5.d dVar) {
        super(windowLayoutComponent, dVar);
        this.f7201g = new ReentrantLock();
        this.f7202h = new LinkedHashMap();
        this.f7203i = new LinkedHashMap();
    }

    @Override // I5.c, I5.a, H5.a
    public final void a(Context context, i iVar, j jVar) {
        ReentrantLock reentrantLock = this.f7201g;
        reentrantLock.lock();
        LinkedHashMap linkedHashMap = this.f7202h;
        try {
            h hVar = (h) linkedHashMap.get(context);
            LinkedHashMap linkedHashMap2 = this.f7203i;
            if (hVar != null) {
                hVar.a(jVar);
                linkedHashMap2.put(jVar, context);
            } else {
                h hVar2 = new h(context);
                linkedHashMap.put(context, hVar2);
                linkedHashMap2.put(jVar, context);
                hVar2.a(jVar);
                this.f7195a.addWindowLayoutInfoListener(context, hVar2);
            }
            Unit unit = Unit.f62964a;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // I5.c, I5.a, H5.a
    public final void b(j jVar) {
        ReentrantLock reentrantLock = this.f7201g;
        reentrantLock.lock();
        LinkedHashMap linkedHashMap = this.f7203i;
        try {
            Context context = (Context) linkedHashMap.get(jVar);
            if (context == null) {
                reentrantLock.unlock();
                return;
            }
            LinkedHashMap linkedHashMap2 = this.f7202h;
            h hVar = (h) linkedHashMap2.get(context);
            if (hVar == null) {
                reentrantLock.unlock();
                return;
            }
            ReentrantLock reentrantLock2 = hVar.f7205b;
            reentrantLock2.lock();
            try {
                hVar.f7207d.remove(jVar);
                reentrantLock2.unlock();
                linkedHashMap.remove(jVar);
                if (hVar.f7207d.isEmpty()) {
                    linkedHashMap2.remove(context);
                    this.f7195a.removeWindowLayoutInfoListener(hVar);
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
