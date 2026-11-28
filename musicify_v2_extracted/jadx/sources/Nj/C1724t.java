package Nj;

import java.util.concurrent.CancellationException;
import kotlin.Unit;

/* JADX INFO: renamed from: Nj.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1724t<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final R f13655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC1703i f13656b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p308oi.q<Throwable, R, p108ei.e, Unit> f13657c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f13658d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Throwable f13659e;

    /* JADX WARN: Multi-variable type inference failed */
    public C1724t(R r10, InterfaceC1703i interfaceC1703i, p308oi.q<? super Throwable, ? super R, ? super p108ei.e, Unit> qVar, Object obj, Throwable th2) {
        this.f13655a = r10;
        this.f13656b = interfaceC1703i;
        this.f13657c = qVar;
        this.f13658d = obj;
        this.f13659e = th2;
    }

    public static C1724t a(C1724t c1724t, InterfaceC1703i interfaceC1703i, CancellationException cancellationException, int i10) {
        R r10 = c1724t.f13655a;
        if ((i10 & 2) != 0) {
            interfaceC1703i = c1724t.f13656b;
        }
        InterfaceC1703i interfaceC1703i2 = interfaceC1703i;
        p308oi.q<Throwable, R, p108ei.e, Unit> qVar = c1724t.f13657c;
        Object obj = c1724t.f13658d;
        Throwable th2 = cancellationException;
        if ((i10 & 16) != 0) {
            th2 = c1724t.f13659e;
        }
        c1724t.getClass();
        return new C1724t(r10, interfaceC1703i2, qVar, obj, th2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1724t)) {
            return false;
        }
        C1724t c1724t = (C1724t) obj;
        return kotlin.jvm.internal.l.c(this.f13655a, c1724t.f13655a) && kotlin.jvm.internal.l.c(this.f13656b, c1724t.f13656b) && kotlin.jvm.internal.l.c(this.f13657c, c1724t.f13657c) && kotlin.jvm.internal.l.c(this.f13658d, c1724t.f13658d) && kotlin.jvm.internal.l.c(this.f13659e, c1724t.f13659e);
    }

    public final int hashCode() {
        R r10 = this.f13655a;
        int iHashCode = (r10 == null ? 0 : r10.hashCode()) * 31;
        InterfaceC1703i interfaceC1703i = this.f13656b;
        int iHashCode2 = (iHashCode + (interfaceC1703i == null ? 0 : interfaceC1703i.hashCode())) * 31;
        p308oi.q<Throwable, R, p108ei.e, Unit> qVar = this.f13657c;
        int iHashCode3 = (iHashCode2 + (qVar == null ? 0 : qVar.hashCode())) * 31;
        Object obj = this.f13658d;
        int iHashCode4 = (iHashCode3 + (obj == null ? 0 : obj.hashCode())) * 31;
        Throwable th2 = this.f13659e;
        return iHashCode4 + (th2 != null ? th2.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.f13655a + ", cancelHandler=" + this.f13656b + ", onCancellation=" + this.f13657c + ", idempotentResume=" + this.f13658d + ", cancelCause=" + this.f13659e + ')';
    }

    public /* synthetic */ C1724t(Object obj, InterfaceC1703i interfaceC1703i, p308oi.q qVar, CancellationException cancellationException, int i10) {
        this(obj, (i10 & 2) != 0 ? null : interfaceC1703i, (p308oi.q<? super Throwable, ? super Object, ? super p108ei.e, Unit>) ((i10 & 4) != 0 ? null : qVar), (Object) null, (i10 & 16) != 0 ? null : cancellationException);
    }
}
