package A3;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class m implements l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public l.a f209b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public l.a f210c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public l.a f211d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public l.a f212e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ByteBuffer f213f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ByteBuffer f214g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f215h;

    public m() {
        ByteBuffer byteBuffer = l.f201a;
        this.f213f = byteBuffer;
        this.f214g = byteBuffer;
        l.a aVar = l.a.f202e;
        this.f211d = aVar;
        this.f212e = aVar;
        this.f209b = aVar;
        this.f210c = aVar;
    }

    @Override // A3.l
    public final l.a a(l.a aVar) throws l.c {
        this.f211d = aVar;
        this.f212e = d(aVar);
        return isActive() ? this.f212e : l.a.f202e;
    }

    @Override // A3.l
    public final void c(l.b bVar) {
        this.f214g = l.f201a;
        this.f215h = false;
        this.f209b = this.f211d;
        this.f210c = this.f212e;
        e();
    }

    public abstract l.a d(l.a aVar) throws l.c;

    @Override // A3.l
    @Deprecated
    public final void flush() {
        c(l.b.f207b);
    }

    @Override // A3.l
    public ByteBuffer getOutput() {
        ByteBuffer byteBuffer = this.f214g;
        this.f214g = l.f201a;
        return byteBuffer;
    }

    public final ByteBuffer h(int i10) {
        if (this.f213f.capacity() < i10) {
            this.f213f = ByteBuffer.allocateDirect(i10).order(ByteOrder.nativeOrder());
        } else {
            this.f213f.clear();
        }
        ByteBuffer byteBuffer = this.f213f;
        this.f214g = byteBuffer;
        return byteBuffer;
    }

    @Override // A3.l
    public boolean isActive() {
        return this.f212e != l.a.f202e;
    }

    @Override // A3.l
    public boolean isEnded() {
        return this.f215h && this.f214g == l.f201a;
    }

    @Override // A3.l
    public final void queueEndOfStream() {
        this.f215h = true;
        f();
    }

    @Override // A3.l
    public final void reset() {
        ByteBuffer byteBuffer = l.f201a;
        this.f214g = byteBuffer;
        this.f215h = false;
        this.f213f = byteBuffer;
        l.a aVar = l.a.f202e;
        this.f211d = aVar;
        this.f212e = aVar;
        this.f209b = aVar;
        this.f210c = aVar;
        g();
    }

    public void e() {
    }

    public void f() {
    }

    public void g() {
    }
}
