package androidx.window.layout.adapter.extensions;

import G5.j;
import G5.n;
import G5.q;
import I5.g;
import android.content.Context;
import androidx.window.extensions.layout.WindowLayoutInfo;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p448w2.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/window/layout/adapter/extensions/MulticastConsumer;", "Lw2/a;", "Landroidx/window/extensions/layout/WindowLayoutInfo;", "value", "", "accept", "(Landroidx/window/extensions/layout/WindowLayoutInfo;)V", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MulticastConsumer implements a<WindowLayoutInfo> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f34010a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public n f34012c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ReentrantLock f34011b = new ReentrantLock();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashSet f34013d = new LinkedHashSet();

    public MulticastConsumer(Context context) {
        this.f34010a = context;
    }

    public final void a(j jVar) {
        ReentrantLock reentrantLock = this.f34011b;
        reentrantLock.lock();
        try {
            n nVar = this.f34012c;
            if (nVar != null) {
                jVar.accept(nVar);
            }
            this.f34013d.add(jVar);
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // p448w2.a
    public void accept(WindowLayoutInfo value) {
        l.g(value, "value");
        ReentrantLock reentrantLock = this.f34011b;
        reentrantLock.lock();
        try {
            n nVarB = g.b(new q().a(this.f34010a), value);
            this.f34012c = nVarB;
            Iterator it = this.f34013d.iterator();
            while (it.hasNext()) {
                ((a) it.next()).accept(nVarB);
            }
            Unit unit = Unit.f62964a;
        } finally {
            reentrantLock.unlock();
        }
    }
}
