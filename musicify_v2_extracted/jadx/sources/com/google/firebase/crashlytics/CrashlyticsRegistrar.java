package com.google.firebase.crashlytics;

import G8.s;
import Qg.g;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.l;
import p229kg.f;
import p306og.a;
import p306og.b;
import p306og.c;
import p326pg.k;
import p326pg.u;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class CrashlyticsRegistrar implements ComponentRegistrar {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f55550d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u<ExecutorService> f55551a = new u<>(a.class, ExecutorService.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u<ExecutorService> f55552b = new u<>(b.class, ExecutorService.class);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u<ExecutorService> f55553c = new u<>(c.class, ExecutorService.class);

    static {
        ah.c.a subscriberName = ah.c.a.CRASHLYTICS;
        p019ah.a aVar = p019ah.a.f29075a;
        l.g(subscriberName, "subscriberName");
        if (subscriberName == ah.c.a.PERFORMANCE) {
            throw new IllegalArgumentException("Incompatible versions of Firebase Perf and Firebase Sessions.\nA safe combination would be:\n  firebase-sessions:1.1.0\n  firebase-crashlytics:18.5.0\n  firebase-perf:20.5.0\nFor more information contact Firebase Support.");
        }
        Map<ah.c.a, p019ah.a.C0335a> map = p019ah.a.f29076b;
        if (map.containsKey(subscriberName)) {
            subscriberName.toString();
        } else {
            map.put(subscriberName, new p019ah.a.C0335a(new Zj.c(true)));
            subscriberName.toString();
        }
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List<p326pg.a<?>> getComponents() {
        p326pg.a.C0805a c0805aA = p326pg.a.a(FirebaseCrashlytics.class);
        c0805aA.f68562a = "fire-cls";
        c0805aA.a(k.a(f.class));
        c0805aA.a(k.a(g.class));
        c0805aA.a(new k(this.f55551a, 1, 0));
        c0805aA.a(new k(this.f55552b, 1, 0));
        c0805aA.a(new k(this.f55553c, 1, 0));
        c0805aA.a(new k(0, 2, p385sg.a.class));
        c0805aA.a(new k(0, 2, p267mg.a.class));
        c0805aA.a(new k(0, 2, Yg.a.class));
        c0805aA.f68567f = new s(this, 5);
        c0805aA.c(2);
        return Arrays.asList(c0805aA.b(), Xg.f.a("fire-cls", "19.4.1"));
    }
}
