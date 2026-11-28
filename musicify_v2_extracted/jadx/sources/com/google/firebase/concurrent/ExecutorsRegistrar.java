package com.google.firebase.concurrent;

import H6.c;
import H6.d;
import I6.P;
import J3.C1366x;
import android.annotation.SuppressLint;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import p306og.b;
import p326pg.a;
import p326pg.p;
import p326pg.u;
import p345qg.k;
import p345qg.l;
import p345qg.m;
import p345qg.n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"ThreadPoolCreation"})
public class ExecutorsRegistrar implements ComponentRegistrar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p<ScheduledExecutorService> f55546a = new p<>(new k());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p<ScheduledExecutorService> f55547b = new p<>(new l());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p<ScheduledExecutorService> f55548c = new p<>(new m());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p<ScheduledExecutorService> f55549d = new p<>(new n());

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List<a<?>> getComponents() {
        u uVar = new u(p306og.a.class, ScheduledExecutorService.class);
        u[] uVarArr = {new u(p306og.a.class, ExecutorService.class), new u(p306og.a.class, Executor.class)};
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(uVar);
        for (u uVar2 : uVarArr) {
            p423ue.a.d(uVar2, "Null interface");
        }
        Collections.addAll(hashSet, uVarArr);
        a aVar = new a(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new c(), hashSet3);
        u uVar3 = new u(b.class, ScheduledExecutorService.class);
        u[] uVarArr2 = {new u(b.class, ExecutorService.class), new u(b.class, Executor.class)};
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        HashSet hashSet6 = new HashSet();
        hashSet4.add(uVar3);
        for (u uVar4 : uVarArr2) {
            p423ue.a.d(uVar4, "Null interface");
        }
        Collections.addAll(hashSet4, uVarArr2);
        a aVar2 = new a(null, new HashSet(hashSet4), new HashSet(hashSet5), 0, 0, new d(5), hashSet6);
        u uVar5 = new u(p306og.c.class, ScheduledExecutorService.class);
        u[] uVarArr3 = {new u(p306og.c.class, ExecutorService.class), new u(p306og.c.class, Executor.class)};
        HashSet hashSet7 = new HashSet();
        HashSet hashSet8 = new HashSet();
        HashSet hashSet9 = new HashSet();
        hashSet7.add(uVar5);
        for (u uVar6 : uVarArr3) {
            p423ue.a.d(uVar6, "Null interface");
        }
        Collections.addAll(hashSet7, uVarArr3);
        a aVar3 = new a(null, new HashSet(hashSet7), new HashSet(hashSet8), 0, 0, new P(), hashSet9);
        a.C0805a c0805aB = a.b(new u(p306og.d.class, Executor.class));
        c0805aB.f68567f = new C1366x();
        return Arrays.asList(aVar, aVar2, aVar3, c0805aB.b());
    }
}
