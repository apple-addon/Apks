package p167Hh;

import p017Ah.InterfaceC0136b;
import p1000zh.InterfaceC25925k;
import p105Eh.EnumC1101b;
import p415Th.InterfaceC6486b;
import p455Vh.C7220a;

/* JADX INFO: renamed from: Hh.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC1968a<T, R> implements InterfaceC25925k<T>, InterfaceC6486b<R> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC25925k<? super R> f6364a;

    /* JADX INFO: renamed from: b */
    public InterfaceC0136b f6365b;

    /* JADX INFO: renamed from: c */
    public InterfaceC6486b<T> f6366c;

    /* JADX INFO: renamed from: d */
    public boolean f6367d;

    public AbstractC1968a(InterfaceC25925k<? super R> interfaceC25925k) {
        this.f6364a = interfaceC25925k;
    }

    @Override // p1000zh.InterfaceC25925k
    /* JADX INFO: renamed from: a */
    public final void mo1742a(InterfaceC0136b interfaceC0136b) {
        if (EnumC1101b.m1813p(this.f6365b, interfaceC0136b)) {
            this.f6365b = interfaceC0136b;
            if (interfaceC0136b instanceof InterfaceC6486b) {
                this.f6366c = (InterfaceC6486b) interfaceC0136b;
            }
            this.f6364a.mo1742a(this);
        }
    }

    @Override // p1000zh.InterfaceC25925k
    /* JADX INFO: renamed from: b */
    public final void mo1743b() {
        if (this.f6367d) {
            return;
        }
        this.f6367d = true;
        this.f6364a.mo1743b();
    }

    @Override // p415Th.InterfaceC6491g
    public final void clear() {
        this.f6366c.clear();
    }

    @Override // p017Ah.InterfaceC0136b
    public final void dispose() {
        this.f6365b.dispose();
    }

    @Override // p017Ah.InterfaceC0136b
    /* JADX INFO: renamed from: e */
    public final boolean mo318e() {
        return this.f6365b.mo318e();
    }

    @Override // p415Th.InterfaceC6491g
    public final boolean isEmpty() {
        return this.f6366c.isEmpty();
    }

    @Override // p415Th.InterfaceC6491g
    public final boolean offer(R r10) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // p1000zh.InterfaceC25925k
    public final void onError(Throwable th2) {
        if (this.f6367d) {
            C7220a.m9702a(th2);
        } else {
            this.f6367d = true;
            this.f6364a.onError(th2);
        }
    }
}
