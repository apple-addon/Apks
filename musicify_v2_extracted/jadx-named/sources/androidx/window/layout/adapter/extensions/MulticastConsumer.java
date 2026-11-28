package androidx.window.layout.adapter.extensions;

import android.content.Context;
import androidx.window.extensions.layout.WindowLayoutInfo;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p135G5.C1554j;
import p135G5.C1558n;
import p135G5.C1561q;
import p176I5.C2265g;
import p922w2.InterfaceC24286a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m26487d2 = {"Landroidx/window/layout/adapter/extensions/MulticastConsumer;", "Lw2/a;", "Landroidx/window/extensions/layout/WindowLayoutInfo;", "value", "", "accept", "(Landroidx/window/extensions/layout/WindowLayoutInfo;)V", "window_release"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
public final class MulticastConsumer implements InterfaceC24286a<WindowLayoutInfo> {

    /* JADX INFO: renamed from: a */
    public final Context f34530a;

    /* JADX INFO: renamed from: c */
    public C1558n f34532c;

    /* JADX INFO: renamed from: b */
    public final ReentrantLock f34531b = new ReentrantLock();

    /* JADX INFO: renamed from: d */
    public final LinkedHashSet f34533d = new LinkedHashSet();

    public MulticastConsumer(Context context) {
        this.f34530a = context;
    }

    /* JADX INFO: renamed from: a */
    public final void m13915a(C1554j c1554j) {
        ReentrantLock reentrantLock = this.f34531b;
        reentrantLock.lock();
        try {
            C1558n c1558n = this.f34532c;
            if (c1558n != null) {
                c1554j.accept(c1558n);
            }
            this.f34533d.add(c1554j);
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // p922w2.InterfaceC24286a
    public void accept(WindowLayoutInfo value) {
        C19981l.m26525g(value, "value");
        ReentrantLock reentrantLock = this.f34531b;
        reentrantLock.lock();
        try {
            C1558n c1558nM3632b = C2265g.m3632b(new C1561q().mo2667a(this.f34530a), value);
            this.f34532c = c1558nM3632b;
            Iterator it = this.f34533d.iterator();
            while (it.hasNext()) {
                ((InterfaceC24286a) it.next()).accept(c1558nM3632b);
            }
            Unit unit = Unit.f64582a;
        } finally {
            reentrantLock.unlock();
        }
    }
}
