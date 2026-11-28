package I5;

import G5.j;
import G5.n;
import G5.q;
import android.content.Context;
import androidx.window.extensions.layout.WindowLayoutInfo;
import androidx.window.reflection.Consumer2;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h implements p448w2.a<WindowLayoutInfo>, Consumer2<WindowLayoutInfo> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f7204a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public n f7206c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ReentrantLock f7205b = new ReentrantLock();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashSet f7207d = new LinkedHashSet();

    public h(Context context) {
        this.f7204a = context;
    }

    public final void a(j jVar) {
        ReentrantLock reentrantLock = this.f7205b;
        reentrantLock.lock();
        try {
            n nVar = this.f7206c;
            if (nVar != null) {
                jVar.accept(nVar);
            }
            this.f7207d.add(jVar);
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // p448w2.a
    public final void accept(WindowLayoutInfo windowLayoutInfo) {
        WindowLayoutInfo value = windowLayoutInfo;
        l.g(value, "value");
        ReentrantLock reentrantLock = this.f7205b;
        reentrantLock.lock();
        try {
            n nVarB = g.b(new q().a(this.f7204a), value);
            this.f7206c = nVarB;
            Iterator it = this.f7207d.iterator();
            while (it.hasNext()) {
                ((p448w2.a) it.next()).accept(nVarB);
            }
            Unit unit = Unit.f62964a;
        } finally {
            reentrantLock.unlock();
        }
    }
}
