package androidx.lifecycle;

import ai.InterfaceC8527d;
import java.io.Closeable;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p292Nj.InterfaceC4052G;
import p890u3.C23410c;

/* JADX INFO: renamed from: androidx.lifecycle.b0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006B%\b\u0016\u0012\u001a\u0010\n\u001a\u000e\u0012\n\b\u0001\u0012\u00060\bj\u0002`\t0\u0007\"\u00060\bj\u0002`\t¢\u0006\u0004\b\u0002\u0010\u000bB-\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u001a\u0010\n\u001a\u000e\u0012\n\b\u0001\u0012\u00060\bj\u0002`\t0\u0007\"\u00060\bj\u0002`\t¢\u0006\u0004\b\u0002\u0010\fB\u001d\b\u0017\u0012\u0012\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\r0\u0007\"\u00020\r¢\u0006\u0004\b\u0002\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0011\u0010\u0003J!\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00132\n\u0010\u0015\u001a\u00060\bj\u0002`\t¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u0016\u001a\u00020\u000f2\n\u0010\u0015\u001a\u00060\bj\u0002`\tH\u0016¢\u0006\u0004\b\u0016\u0010\u0018J\u0017\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\rH\u0017¢\u0006\u0004\b\u0016\u0010\u0019J%\u0010\u001b\u001a\u0004\u0018\u00018\u0000\"\f\b\u0000\u0010\u001a*\u00060\bj\u0002`\t2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, m26487d2 = {"Landroidx/lifecycle/b0;", "", "<init>", "()V", "LNj/G;", "viewModelScope", "(LNj/G;)V", "", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "closeables", "([Ljava/lang/AutoCloseable;)V", "(LNj/G;[Ljava/lang/AutoCloseable;)V", "Ljava/io/Closeable;", "([Ljava/io/Closeable;)V", "", "onCleared", "clear$lifecycle_viewmodel", "clear", "", "key", "closeable", "addCloseable", "(Ljava/lang/String;Ljava/lang/AutoCloseable;)V", "(Ljava/lang/AutoCloseable;)V", "(Ljava/io/Closeable;)V", "T", "getCloseable", "(Ljava/lang/String;)Ljava/lang/AutoCloseable;", "Lu3/c;", "impl", "Lu3/c;", "lifecycle-viewmodel"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
public abstract class AbstractC9159b0 {
    private final C23410c impl;

    public AbstractC9159b0() {
        this.impl = new C23410c();
    }

    public final void addCloseable(String key, AutoCloseable closeable) {
        C19981l.m26525g(key, "key");
        C19981l.m26525g(closeable, "closeable");
        C23410c c23410c = this.impl;
        if (c23410c != null) {
            c23410c.m29700b(key, closeable);
        }
    }

    public final void clear$lifecycle_viewmodel() {
        C23410c c23410c = this.impl;
        if (c23410c != null && !c23410c.f78158d) {
            c23410c.f78158d = true;
            synchronized (c23410c.f78155a) {
                try {
                    Iterator it = c23410c.f78156b.values().iterator();
                    while (it.hasNext()) {
                        C23410c.m29698c((AutoCloseable) it.next());
                    }
                    Iterator it2 = c23410c.f78157c.iterator();
                    while (it2.hasNext()) {
                        C23410c.m29698c((AutoCloseable) it2.next());
                    }
                    c23410c.f78157c.clear();
                    Unit unit = Unit.f64582a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        onCleared();
    }

    public final <T extends AutoCloseable> T getCloseable(String key) {
        T t9;
        C19981l.m26525g(key, "key");
        C23410c c23410c = this.impl;
        if (c23410c == null) {
            return null;
        }
        synchronized (c23410c.f78155a) {
            t9 = (T) c23410c.f78156b.get(key);
        }
        return t9;
    }

    public void addCloseable(AutoCloseable closeable) {
        C19981l.m26525g(closeable, "closeable");
        C23410c c23410c = this.impl;
        if (c23410c != null) {
            c23410c.m29699a(closeable);
        }
    }

    public AbstractC9159b0(InterfaceC4052G viewModelScope) {
        C19981l.m26525g(viewModelScope, "viewModelScope");
        this.impl = new C23410c(viewModelScope);
    }

    @InterfaceC8527d
    public /* synthetic */ void addCloseable(Closeable closeable) {
        C19981l.m26525g(closeable, "closeable");
        C23410c c23410c = this.impl;
        if (c23410c != null) {
            c23410c.m29699a(closeable);
        }
    }

    public AbstractC9159b0(AutoCloseable... closeables) {
        C19981l.m26525g(closeables, "closeables");
        this.impl = new C23410c((AutoCloseable[]) Arrays.copyOf(closeables, closeables.length));
    }

    public AbstractC9159b0(InterfaceC4052G viewModelScope, AutoCloseable... closeables) {
        C19981l.m26525g(viewModelScope, "viewModelScope");
        C19981l.m26525g(closeables, "closeables");
        this.impl = new C23410c(viewModelScope, (AutoCloseable[]) Arrays.copyOf(closeables, closeables.length));
    }

    @InterfaceC8527d
    public /* synthetic */ AbstractC9159b0(Closeable... closeables) {
        C19981l.m26525g(closeables, "closeables");
        this.impl = new C23410c((AutoCloseable[]) Arrays.copyOf(closeables, closeables.length));
    }

    public void onCleared() {
    }
}
