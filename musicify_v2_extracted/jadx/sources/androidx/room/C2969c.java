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

/* JADX INFO: renamed from: androidx.room.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2969c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f33725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f33726b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p316p5.c.InterfaceC0799c f33727c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w.e f33728d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List<w.b> f33729e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f33730f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final w.d f33731g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Executor f33732h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Executor f33733i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Intent f33734j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f33735k;
    public final boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Set<Integer> f33736m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f33737n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final File f33738o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Callable<InputStream> f33739p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final List<Object> f33740q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final List<Object> f33741r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f33742s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final p295o5.b f33743t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final p108ei.e f33744u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f33745v;

    @SuppressLint({"LambdaLast"})
    public C2969c(Context context, String str, p316p5.c.InterfaceC0799c interfaceC0799c, w.e migrationContainer, List list, boolean z10, w.d journalMode, Executor queryExecutor, Executor transactionExecutor, Intent intent, boolean z11, boolean z12, Set set, String str2, File file, Callable callable, List typeConverters, List autoMigrationSpecs, boolean z13, p295o5.b bVar, p108ei.e eVar) {
        kotlin.jvm.internal.l.g(context, "context");
        kotlin.jvm.internal.l.g(migrationContainer, "migrationContainer");
        kotlin.jvm.internal.l.g(journalMode, "journalMode");
        kotlin.jvm.internal.l.g(queryExecutor, "queryExecutor");
        kotlin.jvm.internal.l.g(transactionExecutor, "transactionExecutor");
        kotlin.jvm.internal.l.g(typeConverters, "typeConverters");
        kotlin.jvm.internal.l.g(autoMigrationSpecs, "autoMigrationSpecs");
        this.f33725a = context;
        this.f33726b = str;
        this.f33727c = interfaceC0799c;
        this.f33728d = migrationContainer;
        this.f33729e = list;
        this.f33730f = z10;
        this.f33731g = journalMode;
        this.f33732h = queryExecutor;
        this.f33733i = transactionExecutor;
        this.f33734j = intent;
        this.f33735k = z11;
        this.l = z12;
        this.f33736m = set;
        this.f33737n = str2;
        this.f33738o = file;
        this.f33739p = callable;
        this.f33740q = typeConverters;
        this.f33741r = autoMigrationSpecs;
        this.f33742s = z13;
        this.f33743t = bVar;
        this.f33744u = eVar;
        this.f33745v = true;
    }
}
