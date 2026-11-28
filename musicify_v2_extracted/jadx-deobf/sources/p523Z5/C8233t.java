package p523Z5;

import java.io.File;
import kotlin.jvm.internal.C19981l;
import p775n6.C20758g;
import p803oi.InterfaceC21222a;
import p939wk.AbstractC24748l;
import p939wk.C24756t;
import p939wk.InterfaceC24744h;

/* JADX INFO: renamed from: Z5.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8233t extends AbstractC8229p {

    /* JADX INFO: renamed from: a */
    public final AbstractC8229p.a f28585a;

    /* JADX INFO: renamed from: b */
    public boolean f28586b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC24744h f28587c;

    public C8233t(InterfaceC24744h interfaceC24744h, InterfaceC21222a<? extends File> interfaceC21222a, AbstractC8229p.a aVar) {
        this.f28585a = aVar;
        this.f28587c = interfaceC24744h;
    }

    @Override // p523Z5.AbstractC8229p
    /* JADX INFO: renamed from: a */
    public final AbstractC8229p.a mo10762a() {
        return this.f28585a;
    }

    @Override // p523Z5.AbstractC8229p
    /* JADX INFO: renamed from: b */
    public final synchronized InterfaceC24744h mo10763b() {
        InterfaceC24744h interfaceC24744h;
        try {
            if (this.f28586b) {
                throw new IllegalStateException("closed");
            }
            interfaceC24744h = this.f28587c;
            if (interfaceC24744h == null) {
                C24756t c24756t = AbstractC24748l.f84279a;
                C19981l.m26522d(null);
                c24756t.mo10957i(null);
                throw null;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return interfaceC24744h;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.f28586b = true;
        InterfaceC24744h interfaceC24744h = this.f28587c;
        if (interfaceC24744h != null) {
            C20758g.m27349a(interfaceC24744h);
        }
    }
}
