package p003A3;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: A3.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0058m implements InterfaceC0057l {

    /* JADX INFO: renamed from: b */
    public InterfaceC0057l.a f170b;

    /* JADX INFO: renamed from: c */
    public InterfaceC0057l.a f171c;

    /* JADX INFO: renamed from: d */
    public InterfaceC0057l.a f172d;

    /* JADX INFO: renamed from: e */
    public InterfaceC0057l.a f173e;

    /* JADX INFO: renamed from: f */
    public ByteBuffer f174f;

    /* JADX INFO: renamed from: g */
    public ByteBuffer f175g;

    /* JADX INFO: renamed from: h */
    public boolean f176h;

    public AbstractC0058m() {
        ByteBuffer byteBuffer = InterfaceC0057l.f162a;
        this.f174f = byteBuffer;
        this.f175g = byteBuffer;
        InterfaceC0057l.a aVar = InterfaceC0057l.a.f163e;
        this.f172d = aVar;
        this.f173e = aVar;
        this.f170b = aVar;
        this.f171c = aVar;
    }

    @Override // p003A3.InterfaceC0057l
    /* JADX INFO: renamed from: a */
    public final InterfaceC0057l.a mo148a(InterfaceC0057l.a aVar) throws InterfaceC0057l.c {
        this.f172d = aVar;
        this.f173e = mo151d(aVar);
        return isActive() ? this.f173e : InterfaceC0057l.a.f163e;
    }

    @Override // p003A3.InterfaceC0057l
    /* JADX INFO: renamed from: c */
    public final void mo150c(InterfaceC0057l.b bVar) {
        this.f175g = InterfaceC0057l.f162a;
        this.f176h = false;
        this.f170b = this.f172d;
        this.f171c = this.f173e;
        mo152e();
    }

    /* JADX INFO: renamed from: d */
    public abstract InterfaceC0057l.a mo151d(InterfaceC0057l.a aVar) throws InterfaceC0057l.c;

    @Override // p003A3.InterfaceC0057l
    @Deprecated
    public final void flush() {
        mo150c(InterfaceC0057l.b.f168b);
    }

    @Override // p003A3.InterfaceC0057l
    public ByteBuffer getOutput() {
        ByteBuffer byteBuffer = this.f175g;
        this.f175g = InterfaceC0057l.f162a;
        return byteBuffer;
    }

    /* JADX INFO: renamed from: h */
    public final ByteBuffer m155h(int i10) {
        if (this.f174f.capacity() < i10) {
            this.f174f = ByteBuffer.allocateDirect(i10).order(ByteOrder.nativeOrder());
        } else {
            this.f174f.clear();
        }
        ByteBuffer byteBuffer = this.f174f;
        this.f175g = byteBuffer;
        return byteBuffer;
    }

    @Override // p003A3.InterfaceC0057l
    public boolean isActive() {
        return this.f173e != InterfaceC0057l.a.f163e;
    }

    @Override // p003A3.InterfaceC0057l
    public boolean isEnded() {
        return this.f176h && this.f175g == InterfaceC0057l.f162a;
    }

    @Override // p003A3.InterfaceC0057l
    public final void queueEndOfStream() {
        this.f176h = true;
        mo153f();
    }

    @Override // p003A3.InterfaceC0057l
    public final void reset() {
        ByteBuffer byteBuffer = InterfaceC0057l.f162a;
        this.f175g = byteBuffer;
        this.f176h = false;
        this.f174f = byteBuffer;
        InterfaceC0057l.a aVar = InterfaceC0057l.a.f163e;
        this.f172d = aVar;
        this.f173e = aVar;
        this.f170b = aVar;
        this.f171c = aVar;
        mo154g();
    }

    /* JADX INFO: renamed from: e */
    public void mo152e() {
    }

    /* JADX INFO: renamed from: f */
    public void mo153f() {
    }

    /* JADX INFO: renamed from: g */
    public void mo154g() {
    }
}
