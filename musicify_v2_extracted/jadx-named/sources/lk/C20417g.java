package lk;

import java.io.EOFException;
import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;
import p939wk.AbstractC24749m;
import p939wk.C24742f;
import p939wk.InterfaceC24732G;

/* JADX INFO: renamed from: lk.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20417g extends AbstractC24749m {

    /* JADX INFO: renamed from: b */
    public final AbstractC19983n f66251b;

    /* JADX INFO: renamed from: c */
    public boolean f66252c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C20417g(InterfaceC24732G delegate, InterfaceC21233l<? super IOException, Unit> interfaceC21233l) {
        super(delegate);
        C19981l.m26525g(delegate, "delegate");
        this.f66251b = (AbstractC19983n) interfaceC21233l;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [kotlin.jvm.internal.n, oi.l] */
    @Override // p939wk.AbstractC24749m, p939wk.InterfaceC24732G
    /* JADX INFO: renamed from: a0 */
    public final void mo10959a0(C24742f source, long j10) throws EOFException {
        C19981l.m26525g(source, "source");
        if (this.f66252c) {
            source.m30783C(j10);
            return;
        }
        try {
            super.mo10959a0(source, j10);
        } catch (IOException e10) {
            this.f66252c = true;
            this.f66251b.invoke(e10);
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [kotlin.jvm.internal.n, oi.l] */
    @Override // p939wk.AbstractC24749m, p939wk.InterfaceC24732G, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f66252c) {
            return;
        }
        try {
            super.close();
        } catch (IOException e10) {
            this.f66252c = true;
            this.f66251b.invoke(e10);
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [kotlin.jvm.internal.n, oi.l] */
    @Override // p939wk.AbstractC24749m, p939wk.InterfaceC24732G, java.io.Flushable
    public final void flush() {
        if (this.f66252c) {
            return;
        }
        try {
            super.flush();
        } catch (IOException e10) {
            this.f66252c = true;
            this.f66251b.invoke(e10);
        }
    }
}
