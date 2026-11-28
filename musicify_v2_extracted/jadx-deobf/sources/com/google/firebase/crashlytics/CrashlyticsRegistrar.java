package com.google.firebase.crashlytics;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kg.C19945f;
import kotlin.jvm.internal.C19981l;
import mg.InterfaceC20656a;
import p138G8.C1598s;
import p352Qg.InterfaceC4796g;
import p493Xg.C7843f;
import p513Yg.InterfaceC7994a;
import p537Zj.C8348c;
import p551ah.C8515a;
import p551ah.InterfaceC8517c;
import p801og.InterfaceC21210a;
import p801og.InterfaceC21211b;
import p801og.InterfaceC21212c;
import pg.C21639a;
import pg.C21649k;
import pg.C21659u;
import sg.InterfaceC23197a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class CrashlyticsRegistrar implements ComponentRegistrar {

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ int f57024d = 0;

    /* JADX INFO: renamed from: a */
    public final C21659u<ExecutorService> f57025a = new C21659u<>(InterfaceC21210a.class, ExecutorService.class);

    /* JADX INFO: renamed from: b */
    public final C21659u<ExecutorService> f57026b = new C21659u<>(InterfaceC21211b.class, ExecutorService.class);

    /* JADX INFO: renamed from: c */
    public final C21659u<ExecutorService> f57027c = new C21659u<>(InterfaceC21212c.class, ExecutorService.class);

    static {
        InterfaceC8517c.a subscriberName = InterfaceC8517c.a.CRASHLYTICS;
        C8515a c8515a = C8515a.f29489a;
        C19981l.m26525g(subscriberName, "subscriberName");
        if (subscriberName == InterfaceC8517c.a.PERFORMANCE) {
            throw new IllegalArgumentException("Incompatible versions of Firebase Perf and Firebase Sessions.\nA safe combination would be:\n  firebase-sessions:1.1.0\n  firebase-crashlytics:18.5.0\n  firebase-perf:20.5.0\nFor more information contact Firebase Support.");
        }
        Map<InterfaceC8517c.a, C8515a.a> map = C8515a.f29490b;
        if (map.containsKey(subscriberName)) {
            subscriberName.toString();
        } else {
            map.put(subscriberName, new C8515a.a(new C8348c(true)));
            subscriberName.toString();
        }
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List<C21639a<?>> getComponents() {
        C21639a.a aVarM28296a = C21639a.m28296a(FirebaseCrashlytics.class);
        aVarM28296a.f70253a = "fire-cls";
        aVarM28296a.m28299a(C21649k.m28314a(C19945f.class));
        aVarM28296a.m28299a(C21649k.m28314a(InterfaceC4796g.class));
        aVarM28296a.m28299a(new C21649k(this.f57025a, 1, 0));
        aVarM28296a.m28299a(new C21649k(this.f57026b, 1, 0));
        aVarM28296a.m28299a(new C21649k(this.f57027c, 1, 0));
        aVarM28296a.m28299a(new C21649k(0, 2, InterfaceC23197a.class));
        aVarM28296a.m28299a(new C21649k(0, 2, InterfaceC20656a.class));
        aVarM28296a.m28299a(new C21649k(0, 2, InterfaceC7994a.class));
        aVarM28296a.f70258f = new C1598s(this, 5);
        aVarM28296a.m28301c(2);
        return Arrays.asList(aVarM28296a.m28300b(), C7843f.m10284a("fire-cls", "19.4.1"));
    }
}
