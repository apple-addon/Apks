package p523Z5;

import p545a6.InterfaceC8422a;
import p775n6.C20758g;
import p939wk.AbstractC24748l;
import p939wk.C24728C;
import p939wk.C24758v;
import p939wk.C24762z;
import p939wk.InterfaceC24744h;

/* JADX INFO: renamed from: Z5.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8228o extends AbstractC8229p {

    /* JADX INFO: renamed from: a */
    public final C24762z f28576a;

    /* JADX INFO: renamed from: b */
    public final AbstractC24748l f28577b;

    /* JADX INFO: renamed from: c */
    public final String f28578c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC8422a.b f28579d;

    /* JADX INFO: renamed from: e */
    public boolean f28580e;

    /* JADX INFO: renamed from: f */
    public C24728C f28581f;

    public C8228o(C24762z c24762z, AbstractC24748l abstractC24748l, String str, InterfaceC8422a.b bVar) {
        this.f28576a = c24762z;
        this.f28577b = abstractC24748l;
        this.f28578c = str;
        this.f28579d = bVar;
    }

    @Override // p523Z5.AbstractC8229p
    /* JADX INFO: renamed from: a */
    public final AbstractC8229p.a mo10762a() {
        return null;
    }

    @Override // p523Z5.AbstractC8229p
    /* JADX INFO: renamed from: b */
    public final synchronized InterfaceC24744h mo10763b() {
        if (this.f28580e) {
            throw new IllegalStateException("closed");
        }
        C24728C c24728c = this.f28581f;
        if (c24728c != null) {
            return c24728c;
        }
        C24728C c24728cM30835b = C24758v.m30835b(this.f28577b.mo10957i(this.f28576a));
        this.f28581f = c24728cM30835b;
        return c24728cM30835b;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            this.f28580e = true;
            C24728C c24728c = this.f28581f;
            if (c24728c != null) {
                C20758g.m27349a(c24728c);
            }
            InterfaceC8422a.b bVar = this.f28579d;
            if (bVar != null) {
                C20758g.m27349a(bVar);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
