package androidx.room;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class u extends AbstractC2967a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C2969c f33804c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final x f33805d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List<w.b> f33806e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p116f5.b f33807f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p316p5.b f33808g;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends x {
        @Override // androidx.room.x
        public final void createAllTables(p295o5.a connection) {
            kotlin.jvm.internal.l.g(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // androidx.room.x
        public final void dropAllTables(p295o5.a connection) {
            kotlin.jvm.internal.l.g(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // androidx.room.x
        public final void onCreate(p295o5.a connection) {
            kotlin.jvm.internal.l.g(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // androidx.room.x
        public final void onOpen(p295o5.a connection) {
            kotlin.jvm.internal.l.g(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // androidx.room.x
        public final void onPostMigrate(p295o5.a connection) {
            kotlin.jvm.internal.l.g(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // androidx.room.x
        public final void onPreMigrate(p295o5.a connection) {
            kotlin.jvm.internal.l.g(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // androidx.room.x
        public final x.a onValidateSchema(p295o5.a connection) {
            kotlin.jvm.internal.l.g(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class b extends p5.c.a {
        public b(int i10) {
            super(i10);
        }

        @Override // p5.c.a
        public final void b(p335q5.d dVar) {
            u.this.f(new p137g5.a(dVar));
        }

        @Override // p5.c.a
        public final void c(p335q5.d dVar, int i10, int i11) {
            e(dVar, i10, i11);
        }

        @Override // p5.c.a
        public final void d(p335q5.d dVar) {
            p137g5.a aVar = new p137g5.a(dVar);
            u uVar = u.this;
            uVar.h(aVar);
            uVar.f33808g = dVar;
        }

        @Override // p5.c.a
        public final void e(p335q5.d dVar, int i10, int i11) {
            u.this.g(new p137g5.a(dVar), i10, i11);
        }
    }

    public u(C2969c c2969c, x xVar) {
        int i10;
        p116f5.d dVar;
        this.f33804c = c2969c;
        this.f33805d = xVar;
        List<w.b> list = c2969c.f33729e;
        this.f33806e = list == null ? p042bi.x.f36258a : list;
        w.d dVar2 = c2969c.f33731g;
        String str = c2969c.f33726b;
        p295o5.b bVar = c2969c.f33743t;
        if (bVar == null) {
            p316p5.c.InterfaceC0799c interfaceC0799c = c2969c.f33727c;
            if (interfaceC0799c == null) {
                throw new IllegalArgumentException("SQLiteManager was constructed with both null driver and open helper factory!");
            }
            Context context = c2969c.f33725a;
            kotlin.jvm.internal.l.g(context, "context");
            this.f33807f = new p137g5.b(new Dg.a(interfaceC0799c.a(new p5.c.b(context, str, new b(xVar.getVersion()), false, false))));
        } else {
            if (str == null) {
                dVar = new p116f5.d(new AbstractC2967a.C0400a(this, bVar));
            } else {
                AbstractC2967a.C0400a c0400a = new AbstractC2967a.C0400a(this, bVar);
                kotlin.jvm.internal.l.g(dVar2, "<this>");
                int[] iArr = AbstractC2967a.b.f33723a;
                int i11 = iArr[dVar2.ordinal()];
                if (i11 == 1) {
                    i10 = 1;
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException(("Can't get max number of reader for journal mode '" + dVar2 + '\'').toString());
                    }
                    i10 = 4;
                }
                int i12 = iArr[dVar2.ordinal()];
                if (i12 != 1 && i12 != 2) {
                    throw new IllegalStateException(("Can't get max number of writers for journal mode '" + dVar2 + '\'').toString());
                }
                dVar = new p116f5.d(c0400a, str, i10);
            }
            this.f33807f = dVar;
        }
        boolean z10 = dVar2 == w.d.WRITE_AHEAD_LOGGING;
        p316p5.c cVarJ = j();
        if (cVarJ != null) {
            cVarJ.setWriteAheadLoggingEnabled(z10);
        }
    }

    @Override // androidx.room.AbstractC2967a
    public final List<w.b> c() {
        return this.f33806e;
    }

    @Override // androidx.room.AbstractC2967a
    public final C2969c d() {
        return this.f33804c;
    }

    @Override // androidx.room.AbstractC2967a
    public final x e() {
        return this.f33805d;
    }

    public final p316p5.c j() {
        Dg.a aVar;
        p116f5.b bVar = this.f33807f;
        p137g5.b bVar2 = bVar instanceof p137g5.b ? (p137g5.b) bVar : null;
        if (bVar2 == null || (aVar = bVar2.f58610a) == null) {
            return null;
        }
        return (p316p5.c) aVar.f2865a;
    }

    public u(C2969c c2969c, Y9.i iVar) {
        this.f33804c = c2969c;
        this.f33805d = new a(-1, "", "");
        List<w.b> list = p042bi.x.f36258a;
        List<w.b> list2 = c2969c.f33729e;
        this.f33806e = list2 == null ? list : list2;
        ArrayList arrayListV0 = p042bi.v.v0(new v(new M0.s(this, 2)), list2 != null ? list2 : list);
        Context context = c2969c.f33725a;
        kotlin.jvm.internal.l.g(context, "context");
        w.e migrationContainer = c2969c.f33728d;
        kotlin.jvm.internal.l.g(migrationContainer, "migrationContainer");
        w.d journalMode = c2969c.f33731g;
        kotlin.jvm.internal.l.g(journalMode, "journalMode");
        Executor queryExecutor = c2969c.f33732h;
        kotlin.jvm.internal.l.g(queryExecutor, "queryExecutor");
        Executor transactionExecutor = c2969c.f33733i;
        kotlin.jvm.internal.l.g(transactionExecutor, "transactionExecutor");
        List<Object> typeConverters = c2969c.f33740q;
        kotlin.jvm.internal.l.g(typeConverters, "typeConverters");
        List<Object> autoMigrationSpecs = c2969c.f33741r;
        kotlin.jvm.internal.l.g(autoMigrationSpecs, "autoMigrationSpecs");
        this.f33807f = new p137g5.b(new Dg.a(w.createConnectionManager$lambda$1((w) iVar.f26887b, new C2969c(context, c2969c.f33726b, c2969c.f33727c, migrationContainer, arrayListV0, c2969c.f33730f, journalMode, queryExecutor, transactionExecutor, c2969c.f33734j, c2969c.f33735k, c2969c.l, c2969c.f33736m, c2969c.f33737n, c2969c.f33738o, c2969c.f33739p, typeConverters, autoMigrationSpecs, c2969c.f33742s, c2969c.f33743t, c2969c.f33744u))));
        boolean z10 = journalMode == w.d.WRITE_AHEAD_LOGGING;
        p316p5.c cVarJ = j();
        if (cVarJ != null) {
            cVarJ.setWriteAheadLoggingEnabled(z10);
        }
    }
}
