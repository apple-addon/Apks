package p545a6;

import p496Xj.ExecutorC7857b;
import p939wk.AbstractC24748l;
import p939wk.C24745i;
import p939wk.C24756t;
import p939wk.C24762z;

/* JADX INFO: renamed from: a6.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8427f implements InterfaceC8422a {

    /* JADX INFO: renamed from: a */
    public final C24756t f29228a;

    /* JADX INFO: renamed from: b */
    public final C8423b f29229b;

    /* JADX INFO: renamed from: a6.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final C8423b.a f29230a;

        public a(C8423b.a aVar) {
            this.f29230a = aVar;
        }

        /* JADX INFO: renamed from: a */
        public final b m10960a() {
            C8423b.c cVarM10939c;
            C8423b.a aVar = this.f29230a;
            C8423b c8423b = C8423b.this;
            synchronized (c8423b) {
                aVar.m10949a(true);
                cVarM10939c = c8423b.m10939c(aVar.f29206a.f29210a);
            }
            if (cVarM10939c != null) {
                return new b(cVarM10939c);
            }
            return null;
        }

        /* JADX INFO: renamed from: b */
        public final C24762z m10961b() {
            return this.f29230a.m10950b(0);
        }
    }

    /* JADX INFO: renamed from: a6.f$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC8422a.b {

        /* JADX INFO: renamed from: a */
        public final C8423b.c f29231a;

        public b(C8423b.c cVar) {
            this.f29231a = cVar;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            this.f29231a.close();
        }

        @Override // p545a6.InterfaceC8422a.b
        public final C24762z getData() {
            C8423b.c cVar = this.f29231a;
            if (cVar.f29220b) {
                throw new IllegalStateException("snapshot is closed");
            }
            return cVar.f29219a.f29212c.get(1);
        }

        @Override // p545a6.InterfaceC8422a.b
        public final C24762z getMetadata() {
            C8423b.c cVar = this.f29231a;
            if (cVar.f29220b) {
                throw new IllegalStateException("snapshot is closed");
            }
            return cVar.f29219a.f29212c.get(0);
        }

        @Override // p545a6.InterfaceC8422a.b
        /* JADX INFO: renamed from: r0 */
        public final a mo10935r0() {
            C8423b.a aVarM10938b;
            C8423b.c cVar = this.f29231a;
            C8423b c8423b = C8423b.this;
            synchronized (c8423b) {
                cVar.close();
                aVarM10938b = c8423b.m10938b(cVar.f29219a.f29210a);
            }
            if (aVarM10938b != null) {
                return new a(aVarM10938b);
            }
            return null;
        }
    }

    public C8427f(long j10, ExecutorC7857b executorC7857b, C24756t c24756t, C24762z c24762z) {
        this.f29228a = c24756t;
        this.f29229b = new C8423b(j10, executorC7857b, c24756t, c24762z);
    }

    @Override // p545a6.InterfaceC8422a
    /* JADX INFO: renamed from: a */
    public final a mo10931a(String str) {
        C24745i c24745i = C24745i.f84261d;
        C8423b.a aVarM10938b = this.f29229b.m10938b(C24745i.a.m30820c(str).mo30759g("SHA-256").mo30761o());
        if (aVarM10938b != null) {
            return new a(aVarM10938b);
        }
        return null;
    }

    @Override // p545a6.InterfaceC8422a
    /* JADX INFO: renamed from: b */
    public final b mo10932b(String str) {
        C24745i c24745i = C24745i.f84261d;
        C8423b.c cVarM10939c = this.f29229b.m10939c(C24745i.a.m30820c(str).mo30759g("SHA-256").mo30761o());
        if (cVarM10939c != null) {
            return new b(cVarM10939c);
        }
        return null;
    }

    @Override // p545a6.InterfaceC8422a
    /* JADX INFO: renamed from: c */
    public final AbstractC24748l mo10933c() {
        return this.f29228a;
    }
}
