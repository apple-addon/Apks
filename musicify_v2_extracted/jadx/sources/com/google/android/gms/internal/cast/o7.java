package com.google.android.gms.internal.cast;

import java.nio.charset.Charset;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o7 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final o7 f53234c = new o7();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f53236b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b7 f53235a = new b7();

    public final r7 a(Class cls) {
        r7 m7Var;
        Charset charset = Q6.f52973a;
        if (cls == null) {
            throw new NullPointerException("messageType");
        }
        ConcurrentHashMap concurrentHashMap = this.f53236b;
        r7 r7Var = (r7) concurrentHashMap.get(cls);
        if (r7Var != null) {
            return r7Var;
        }
        b7 b7Var = this.f53235a;
        b7Var.getClass();
        B1 b10 = s7.f53288a;
        if (!K6.class.isAssignableFrom(cls)) {
            int i10 = C4455m6.f53209a;
        }
        g7 g7VarC = ((a7) b7Var.f53089a).c(cls);
        if (g7VarC.a()) {
            int i11 = C4455m6.f53209a;
            B1 b11 = s7.f53288a;
            C4558z6 c4558z6 = A6.f52867a;
            m7Var = new m7(b11, g7VarC.b());
        } else {
            int i12 = C4455m6.f53209a;
            int i13 = n7.f53219a;
            int i14 = Y6.f53036a;
            B1 b12 = s7.f53288a;
            C4558z6 c4558z7 = g7VarC.c() + (-1) != 1 ? A6.f52867a : null;
            int i15 = f7.f53135a;
            m7Var = l7.l(g7VarC, b12, c4558z7);
        }
        r7 r7Var2 = (r7) concurrentHashMap.putIfAbsent(cls, m7Var);
        return r7Var2 != null ? r7Var2 : m7Var;
    }
}
