package com.google.firebase.concurrent;

import android.annotation.SuppressLint;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import p157H6.C1902c;
import p157H6.C1903d;
import p177I6.C2282P;
import p195J3.C2533x;
import p801og.InterfaceC21210a;
import p801og.InterfaceC21211b;
import p801og.InterfaceC21212c;
import p801og.InterfaceC21213d;
import p835qg.C22822k;
import p835qg.C22823l;
import p835qg.C22824m;
import p835qg.C22825n;
import p899ue.C23512a;
import pg.C21639a;
import pg.C21654p;
import pg.C21659u;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"ThreadPoolCreation"})
public class ExecutorsRegistrar implements ComponentRegistrar {

    /* JADX INFO: renamed from: a */
    public static final C21654p<ScheduledExecutorService> f57020a = new C21654p<>(new C22822k());

    /* JADX INFO: renamed from: b */
    public static final C21654p<ScheduledExecutorService> f57021b = new C21654p<>(new C22823l());

    /* JADX INFO: renamed from: c */
    public static final C21654p<ScheduledExecutorService> f57022c = new C21654p<>(new C22824m());

    /* JADX INFO: renamed from: d */
    public static final C21654p<ScheduledExecutorService> f57023d = new C21654p<>(new C22825n());

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List<C21639a<?>> getComponents() {
        C21659u c21659u = new C21659u(InterfaceC21210a.class, ScheduledExecutorService.class);
        C21659u[] c21659uArr = {new C21659u(InterfaceC21210a.class, ExecutorService.class), new C21659u(InterfaceC21210a.class, Executor.class)};
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(c21659u);
        for (C21659u c21659u2 : c21659uArr) {
            C23512a.m29824d(c21659u2, "Null interface");
        }
        Collections.addAll(hashSet, c21659uArr);
        C21639a c21639a = new C21639a(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new C1902c(), hashSet3);
        C21659u c21659u3 = new C21659u(InterfaceC21211b.class, ScheduledExecutorService.class);
        C21659u[] c21659uArr2 = {new C21659u(InterfaceC21211b.class, ExecutorService.class), new C21659u(InterfaceC21211b.class, Executor.class)};
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        HashSet hashSet6 = new HashSet();
        hashSet4.add(c21659u3);
        for (C21659u c21659u4 : c21659uArr2) {
            C23512a.m29824d(c21659u4, "Null interface");
        }
        Collections.addAll(hashSet4, c21659uArr2);
        C21639a c21639a2 = new C21639a(null, new HashSet(hashSet4), new HashSet(hashSet5), 0, 0, new C1903d(5), hashSet6);
        C21659u c21659u5 = new C21659u(InterfaceC21212c.class, ScheduledExecutorService.class);
        C21659u[] c21659uArr3 = {new C21659u(InterfaceC21212c.class, ExecutorService.class), new C21659u(InterfaceC21212c.class, Executor.class)};
        HashSet hashSet7 = new HashSet();
        HashSet hashSet8 = new HashSet();
        HashSet hashSet9 = new HashSet();
        hashSet7.add(c21659u5);
        for (C21659u c21659u6 : c21659uArr3) {
            C23512a.m29824d(c21659u6, "Null interface");
        }
        Collections.addAll(hashSet7, c21659uArr3);
        C21639a c21639a3 = new C21639a(null, new HashSet(hashSet7), new HashSet(hashSet8), 0, 0, new C2282P(), hashSet9);
        C21639a.a aVarM28297b = C21639a.m28297b(new C21659u(InterfaceC21213d.class, Executor.class));
        aVarM28297b.f70258f = new C2533x();
        return Arrays.asList(c21639a, c21639a2, c21639a3, aVarM28297b.m28300b());
    }
}
