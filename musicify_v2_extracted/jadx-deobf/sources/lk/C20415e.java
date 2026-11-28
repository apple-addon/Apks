package lk;

import java.io.IOException;
import kotlin.Unit;
import p939wk.AbstractC24750n;
import p939wk.InterfaceC24734I;

/* JADX INFO: renamed from: lk.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20415e extends AbstractC24750n {

    /* JADX INFO: renamed from: b */
    public boolean f66247b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C20414d f66248c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C20414d.b f66249d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20415e(InterfaceC24734I interfaceC24734I, C20414d c20414d, C20414d.b bVar) {
        super(interfaceC24734I);
        this.f66248c = c20414d;
        this.f66249d = bVar;
    }

    @Override // p939wk.AbstractC24750n, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        super.close();
        if (this.f66247b) {
            return;
        }
        this.f66247b = true;
        C20414d c20414d = this.f66248c;
        C20414d.b bVar = this.f66249d;
        synchronized (c20414d) {
            try {
                int i10 = bVar.f66240h - 1;
                bVar.f66240h = i10;
                if (i10 == 0 && bVar.f66238f) {
                    c20414d.m26923o(bVar);
                }
                Unit unit = Unit.f64582a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
