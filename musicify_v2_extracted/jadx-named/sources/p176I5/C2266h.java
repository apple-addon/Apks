package p176I5;

import android.content.Context;
import androidx.window.extensions.layout.WindowLayoutInfo;
import androidx.window.reflection.Consumer2;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p135G5.C1554j;
import p135G5.C1558n;
import p135G5.C1561q;
import p922w2.InterfaceC24286a;

/* JADX INFO: renamed from: I5.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2266h implements InterfaceC24286a<WindowLayoutInfo>, Consumer2<WindowLayoutInfo> {

    /* JADX INFO: renamed from: a */
    public final Context f7278a;

    /* JADX INFO: renamed from: c */
    public C1558n f7280c;

    /* JADX INFO: renamed from: b */
    public final ReentrantLock f7279b = new ReentrantLock();

    /* JADX INFO: renamed from: d */
    public final LinkedHashSet f7281d = new LinkedHashSet();

    public C2266h(Context context) {
        this.f7278a = context;
    }

    /* JADX INFO: renamed from: a */
    public final void m3633a(C1554j c1554j) {
        ReentrantLock reentrantLock = this.f7279b;
        reentrantLock.lock();
        try {
            C1558n c1558n = this.f7280c;
            if (c1558n != null) {
                c1554j.accept(c1558n);
            }
            this.f7281d.add(c1554j);
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // p922w2.InterfaceC24286a
    public final void accept(WindowLayoutInfo windowLayoutInfo) {
        WindowLayoutInfo value = windowLayoutInfo;
        C19981l.m26525g(value, "value");
        ReentrantLock reentrantLock = this.f7279b;
        reentrantLock.lock();
        try {
            C1558n c1558nM3632b = C2265g.m3632b(new C1561q().mo2667a(this.f7278a), value);
            this.f7280c = c1558nM3632b;
            Iterator it = this.f7281d.iterator();
            while (it.hasNext()) {
                ((InterfaceC24286a) it.next()).accept(c1558nM3632b);
            }
            Unit unit = Unit.f64582a;
        } finally {
            reentrantLock.unlock();
        }
    }
}
