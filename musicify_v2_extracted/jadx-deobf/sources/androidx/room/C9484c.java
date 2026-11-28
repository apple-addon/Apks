package androidx.room;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import java.io.File;
import java.io.InputStream;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.C19981l;
import p625ei.InterfaceC18310e;
import p790o5.InterfaceC21051b;
import p812p5.InterfaceC21519c;

/* JADX INFO: renamed from: androidx.room.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9484c {

    /* JADX INFO: renamed from: a */
    public final Context f34239a;

    /* JADX INFO: renamed from: b */
    public final String f34240b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC21519c.c f34241c;

    /* JADX INFO: renamed from: d */
    public final AbstractC9504w.e f34242d;

    /* JADX INFO: renamed from: e */
    public final List<AbstractC9504w.b> f34243e;

    /* JADX INFO: renamed from: f */
    public final boolean f34244f;

    /* JADX INFO: renamed from: g */
    public final AbstractC9504w.d f34245g;

    /* JADX INFO: renamed from: h */
    public final Executor f34246h;

    /* JADX INFO: renamed from: i */
    public final Executor f34247i;

    /* JADX INFO: renamed from: j */
    public final Intent f34248j;

    /* JADX INFO: renamed from: k */
    public final boolean f34249k;

    /* JADX INFO: renamed from: l */
    public final boolean f34250l;

    /* JADX INFO: renamed from: m */
    public final Set<Integer> f34251m;

    /* JADX INFO: renamed from: n */
    public final String f34252n;

    /* JADX INFO: renamed from: o */
    public final File f34253o;

    /* JADX INFO: renamed from: p */
    public final Callable<InputStream> f34254p;

    /* JADX INFO: renamed from: q */
    public final List<Object> f34255q;

    /* JADX INFO: renamed from: r */
    public final List<Object> f34256r;

    /* JADX INFO: renamed from: s */
    public final boolean f34257s;

    /* JADX INFO: renamed from: t */
    public final InterfaceC21051b f34258t;

    /* JADX INFO: renamed from: u */
    public final InterfaceC18310e f34259u;

    /* JADX INFO: renamed from: v */
    public boolean f34260v;

    @SuppressLint({"LambdaLast"})
    public C9484c(Context context, String str, InterfaceC21519c.c cVar, AbstractC9504w.e migrationContainer, List list, boolean z10, AbstractC9504w.d journalMode, Executor queryExecutor, Executor transactionExecutor, Intent intent, boolean z11, boolean z12, Set set, String str2, File file, Callable callable, List typeConverters, List autoMigrationSpecs, boolean z13, InterfaceC21051b interfaceC21051b, InterfaceC18310e interfaceC18310e) {
        C19981l.m26525g(context, "context");
        C19981l.m26525g(migrationContainer, "migrationContainer");
        C19981l.m26525g(journalMode, "journalMode");
        C19981l.m26525g(queryExecutor, "queryExecutor");
        C19981l.m26525g(transactionExecutor, "transactionExecutor");
        C19981l.m26525g(typeConverters, "typeConverters");
        C19981l.m26525g(autoMigrationSpecs, "autoMigrationSpecs");
        this.f34239a = context;
        this.f34240b = str;
        this.f34241c = cVar;
        this.f34242d = migrationContainer;
        this.f34243e = list;
        this.f34244f = z10;
        this.f34245g = journalMode;
        this.f34246h = queryExecutor;
        this.f34247i = transactionExecutor;
        this.f34248j = intent;
        this.f34249k = z11;
        this.f34250l = z12;
        this.f34251m = set;
        this.f34252n = str2;
        this.f34253o = file;
        this.f34254p = callable;
        this.f34255q = typeConverters;
        this.f34256r = autoMigrationSpecs;
        this.f34257s = z13;
        this.f34258t = interfaceC21051b;
        this.f34259u = interfaceC18310e;
        this.f34260v = true;
    }
}
