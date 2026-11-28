package androidx.room;

import android.content.Context;
import bi.C10083v;
import bi.C10085x;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.C19981l;
import p082Dg.C0857a;
import p253M0.C3586s;
import p507Y9.C7958i;
import p634f5.C18395d;
import p634f5.InterfaceC18393b;
import p653g5.C18670a;
import p653g5.C18671b;
import p790o5.InterfaceC21050a;
import p790o5.InterfaceC21051b;
import p812p5.InterfaceC21518b;
import p812p5.InterfaceC21519c;
import p826q5.C21850d;

/* JADX INFO: renamed from: androidx.room.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9502u extends AbstractC9482a {

    /* JADX INFO: renamed from: c */
    public final C9484c f34319c;

    /* JADX INFO: renamed from: d */
    public final AbstractC9505x f34320d;

    /* JADX INFO: renamed from: e */
    public final List<AbstractC9504w.b> f34321e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC18393b f34322f;

    /* JADX INFO: renamed from: g */
    public InterfaceC21518b f34323g;

    /* JADX INFO: renamed from: androidx.room.u$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC9505x {
        @Override // androidx.room.AbstractC9505x
        public final void createAllTables(InterfaceC21050a connection) {
            C19981l.m26525g(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // androidx.room.AbstractC9505x
        public final void dropAllTables(InterfaceC21050a connection) {
            C19981l.m26525g(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // androidx.room.AbstractC9505x
        public final void onCreate(InterfaceC21050a connection) {
            C19981l.m26525g(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // androidx.room.AbstractC9505x
        public final void onOpen(InterfaceC21050a connection) {
            C19981l.m26525g(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // androidx.room.AbstractC9505x
        public final void onPostMigrate(InterfaceC21050a connection) {
            C19981l.m26525g(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // androidx.room.AbstractC9505x
        public final void onPreMigrate(InterfaceC21050a connection) {
            C19981l.m26525g(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // androidx.room.AbstractC9505x
        public final AbstractC9505x.a onValidateSchema(InterfaceC21050a connection) {
            C19981l.m26525g(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }
    }

    /* JADX INFO: renamed from: androidx.room.u$b */
    /* JADX INFO: compiled from: MusicApp */
    public final class b extends InterfaceC21519c.a {
        public b(int i10) {
            super(i10);
        }

        @Override // p812p5.InterfaceC21519c.a
        /* JADX INFO: renamed from: b */
        public final void mo13859b(C21850d c21850d) {
            C9502u.this.m13833f(new C18670a(c21850d));
        }

        @Override // p812p5.InterfaceC21519c.a
        /* JADX INFO: renamed from: c */
        public final void mo13860c(C21850d c21850d, int i10, int i11) {
            mo13862e(c21850d, i10, i11);
        }

        @Override // p812p5.InterfaceC21519c.a
        /* JADX INFO: renamed from: d */
        public final void mo13861d(C21850d c21850d) {
            C18670a c18670a = new C18670a(c21850d);
            C9502u c9502u = C9502u.this;
            c9502u.m13835h(c18670a);
            c9502u.f34323g = c21850d;
        }

        @Override // p812p5.InterfaceC21519c.a
        /* JADX INFO: renamed from: e */
        public final void mo13862e(C21850d c21850d, int i10, int i11) {
            C9502u.this.m13834g(new C18670a(c21850d), i10, i11);
        }
    }

    public C9502u(C9484c c9484c, AbstractC9505x abstractC9505x) {
        int i10;
        C18395d c18395d;
        this.f34319c = c9484c;
        this.f34320d = abstractC9505x;
        List<AbstractC9504w.b> list = c9484c.f34243e;
        this.f34321e = list == null ? C10085x.f36819a : list;
        AbstractC9504w.d dVar = c9484c.f34245g;
        String str = c9484c.f34240b;
        InterfaceC21051b interfaceC21051b = c9484c.f34258t;
        if (interfaceC21051b == null) {
            InterfaceC21519c.c cVar = c9484c.f34241c;
            if (cVar == null) {
                throw new IllegalArgumentException("SQLiteManager was constructed with both null driver and open helper factory!");
            }
            Context context = c9484c.f34239a;
            C19981l.m26525g(context, "context");
            this.f34322f = new C18671b(new C0857a(cVar.mo4239a(new InterfaceC21519c.b(context, str, new b(abstractC9505x.getVersion()), false, false))));
        } else {
            if (str == null) {
                c18395d = new C18395d(new AbstractC9482a.a(this, interfaceC21051b));
            } else {
                AbstractC9482a.a aVar = new AbstractC9482a.a(this, interfaceC21051b);
                C19981l.m26525g(dVar, "<this>");
                int[] iArr = AbstractC9482a.b.f34237a;
                int i11 = iArr[dVar.ordinal()];
                if (i11 == 1) {
                    i10 = 1;
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException(("Can't get max number of reader for journal mode '" + dVar + '\'').toString());
                    }
                    i10 = 4;
                }
                int i12 = iArr[dVar.ordinal()];
                if (i12 != 1 && i12 != 2) {
                    throw new IllegalStateException(("Can't get max number of writers for journal mode '" + dVar + '\'').toString());
                }
                c18395d = new C18395d(aVar, str, i10);
            }
            this.f34322f = c18395d;
        }
        boolean z10 = dVar == AbstractC9504w.d.WRITE_AHEAD_LOGGING;
        InterfaceC21519c interfaceC21519cM13858j = m13858j();
        if (interfaceC21519cM13858j != null) {
            interfaceC21519cM13858j.setWriteAheadLoggingEnabled(z10);
        }
    }

    @Override // androidx.room.AbstractC9482a
    /* JADX INFO: renamed from: c */
    public final List<AbstractC9504w.b> mo13830c() {
        return this.f34321e;
    }

    @Override // androidx.room.AbstractC9482a
    /* JADX INFO: renamed from: d */
    public final C9484c mo13831d() {
        return this.f34319c;
    }

    @Override // androidx.room.AbstractC9482a
    /* JADX INFO: renamed from: e */
    public final AbstractC9505x mo13832e() {
        return this.f34320d;
    }

    /* JADX INFO: renamed from: j */
    public final InterfaceC21519c m13858j() {
        C0857a c0857a;
        InterfaceC18393b interfaceC18393b = this.f34322f;
        C18671b c18671b = interfaceC18393b instanceof C18671b ? (C18671b) interfaceC18393b : null;
        if (c18671b == null || (c0857a = c18671b.f60165a) == null) {
            return null;
        }
        return (InterfaceC21519c) c0857a.f2867a;
    }

    public C9502u(C9484c c9484c, C7958i c7958i) {
        this.f34319c = c9484c;
        this.f34320d = new a(-1, "", "");
        List<AbstractC9504w.b> list = C10085x.f36819a;
        List<AbstractC9504w.b> list2 = c9484c.f34243e;
        this.f34321e = list2 == null ? list : list2;
        ArrayList arrayListM14466v0 = C10083v.m14466v0(new C9503v(new C3586s(this, 2)), list2 != null ? list2 : list);
        Context context = c9484c.f34239a;
        C19981l.m26525g(context, "context");
        AbstractC9504w.e migrationContainer = c9484c.f34242d;
        C19981l.m26525g(migrationContainer, "migrationContainer");
        AbstractC9504w.d journalMode = c9484c.f34245g;
        C19981l.m26525g(journalMode, "journalMode");
        Executor queryExecutor = c9484c.f34246h;
        C19981l.m26525g(queryExecutor, "queryExecutor");
        Executor transactionExecutor = c9484c.f34247i;
        C19981l.m26525g(transactionExecutor, "transactionExecutor");
        List<Object> typeConverters = c9484c.f34255q;
        C19981l.m26525g(typeConverters, "typeConverters");
        List<Object> autoMigrationSpecs = c9484c.f34256r;
        C19981l.m26525g(autoMigrationSpecs, "autoMigrationSpecs");
        this.f34322f = new C18671b(new C0857a(AbstractC9504w.createConnectionManager$lambda$1((AbstractC9504w) c7958i.f27253b, new C9484c(context, c9484c.f34240b, c9484c.f34241c, migrationContainer, arrayListM14466v0, c9484c.f34244f, journalMode, queryExecutor, transactionExecutor, c9484c.f34248j, c9484c.f34249k, c9484c.f34250l, c9484c.f34251m, c9484c.f34252n, c9484c.f34253o, c9484c.f34254p, typeConverters, autoMigrationSpecs, c9484c.f34257s, c9484c.f34258t, c9484c.f34259u))));
        boolean z10 = journalMode == AbstractC9504w.d.WRITE_AHEAD_LOGGING;
        InterfaceC21519c interfaceC21519cM13858j = m13858j();
        if (interfaceC21519cM13858j != null) {
            interfaceC21519cM13858j.setWriteAheadLoggingEnabled(z10);
        }
    }
}
