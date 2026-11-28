package p292Nj;

import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: Nj.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4127t<R> {

    /* JADX INFO: renamed from: a */
    public final R f13829a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC4105i f13830b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC21238q<Throwable, R, InterfaceC18310e, Unit> f13831c;

    /* JADX INFO: renamed from: d */
    public final Object f13832d;

    /* JADX INFO: renamed from: e */
    public final Throwable f13833e;

    /* JADX WARN: Multi-variable type inference failed */
    public C4127t(R r10, InterfaceC4105i interfaceC4105i, InterfaceC21238q<? super Throwable, ? super R, ? super InterfaceC18310e, Unit> interfaceC21238q, Object obj, Throwable th2) {
        this.f13829a = r10;
        this.f13830b = interfaceC4105i;
        this.f13831c = interfaceC21238q;
        this.f13832d = obj;
        this.f13833e = th2;
    }

    /* JADX INFO: renamed from: a */
    public static C4127t m6254a(C4127t c4127t, InterfaceC4105i interfaceC4105i, CancellationException cancellationException, int i10) {
        R r10 = c4127t.f13829a;
        if ((i10 & 2) != 0) {
            interfaceC4105i = c4127t.f13830b;
        }
        InterfaceC4105i interfaceC4105i2 = interfaceC4105i;
        InterfaceC21238q<Throwable, R, InterfaceC18310e, Unit> interfaceC21238q = c4127t.f13831c;
        Object obj = c4127t.f13832d;
        Throwable th2 = cancellationException;
        if ((i10 & 16) != 0) {
            th2 = c4127t.f13833e;
        }
        c4127t.getClass();
        return new C4127t(r10, interfaceC4105i2, interfaceC21238q, obj, th2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4127t)) {
            return false;
        }
        C4127t c4127t = (C4127t) obj;
        return C19981l.m26521c(this.f13829a, c4127t.f13829a) && C19981l.m26521c(this.f13830b, c4127t.f13830b) && C19981l.m26521c(this.f13831c, c4127t.f13831c) && C19981l.m26521c(this.f13832d, c4127t.f13832d) && C19981l.m26521c(this.f13833e, c4127t.f13833e);
    }

    public final int hashCode() {
        R r10 = this.f13829a;
        int iHashCode = (r10 == null ? 0 : r10.hashCode()) * 31;
        InterfaceC4105i interfaceC4105i = this.f13830b;
        int iHashCode2 = (iHashCode + (interfaceC4105i == null ? 0 : interfaceC4105i.hashCode())) * 31;
        InterfaceC21238q<Throwable, R, InterfaceC18310e, Unit> interfaceC21238q = this.f13831c;
        int iHashCode3 = (iHashCode2 + (interfaceC21238q == null ? 0 : interfaceC21238q.hashCode())) * 31;
        Object obj = this.f13832d;
        int iHashCode4 = (iHashCode3 + (obj == null ? 0 : obj.hashCode())) * 31;
        Throwable th2 = this.f13833e;
        return iHashCode4 + (th2 != null ? th2.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.f13829a + ", cancelHandler=" + this.f13830b + ", onCancellation=" + this.f13831c + ", idempotentResume=" + this.f13832d + ", cancelCause=" + this.f13833e + ')';
    }

    public /* synthetic */ C4127t(Object obj, InterfaceC4105i interfaceC4105i, InterfaceC21238q interfaceC21238q, CancellationException cancellationException, int i10) {
        this(obj, (i10 & 2) != 0 ? null : interfaceC4105i, (InterfaceC21238q<? super Throwable, ? super Object, ? super InterfaceC18310e, Unit>) ((i10 & 4) != 0 ? null : interfaceC21238q), (Object) null, (i10 & 16) != 0 ? null : cancellationException);
    }
}
