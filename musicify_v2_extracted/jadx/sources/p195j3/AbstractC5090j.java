package p195j3;

import H0.h;
import Pj.c;
import Pj.k;
import X2.p;
import Z2.a1;
import android.content.Context;
import com.google.android.exoplayer2.util.Log;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import p129fi.a;

/* JADX INFO: renamed from: j3.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5090j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f60082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f60083b = new AtomicBoolean(true);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f60084c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f60085d = k.a(Log.LOG_LEVEL_OFF, 6, null);

    public AbstractC5090j(String str) {
        this.f60082a = str;
    }

    public abstract a1 a();

    public Unit c(Context context, Throwable th2) {
        return Unit.f62964a;
    }

    public abstract Object d(Context context, p pVar, x.a aVar);

    public abstract Object e(Context context, Object obj, C5089i c5089i);

    public abstract h f(Context context);

    /* JADX WARN: Code duplicated, block: B:24:0x0060  */
    /* JADX WARN: Code duplicated, block: B:25:0x0061  */
    /* JADX WARN: Code duplicated, block: B:28:0x006c A[Catch: o -> 0x0082, TRY_LEAVE, TryCatch #0 {o -> 0x0082, blocks: (B:13:0x002c, B:22:0x0052, B:26:0x0064, B:28:0x006c, B:18:0x0041, B:21:0x0048), top: B:34:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x007f, code lost:
    
        if (e(r2, r9, r0) == r1) goto L30;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x007f -> B:14:0x002f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(android.content.Context r7, com.apple.android.music.social.fragments.onboarding.v r8, p150gi.c r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof p195j3.C5089i
            if (r0 == 0) goto L13
            r0 = r9
            j3.i r0 = (p195j3.C5089i) r0
            int r1 = r0.f60081f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f60081f = r1
            goto L18
        L13:
            j3.i r0 = new j3.i
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.f60079d
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f60081f
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L45
            if (r2 == r4) goto L3b
            if (r2 != r3) goto L33
            Pj.j r7 = r0.f60078c
            oi.l r8 = r0.f60077b
            android.content.Context r2 = r0.f60076a
            p020ai.r.b(r9)     // Catch: Pj.o -> L82
        L2f:
            r5 = r2
            r2 = r7
            r7 = r5
            goto L52
        L33:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3b:
            Pj.j r7 = r0.f60078c
            oi.l r8 = r0.f60077b
            android.content.Context r2 = r0.f60076a
            p020ai.r.b(r9)     // Catch: Pj.o -> L82
            goto L64
        L45:
            p020ai.r.b(r9)
            Pj.c r9 = r6.f60085d     // Catch: Pj.o -> L82
            r9.getClass()     // Catch: Pj.o -> L82
            Pj.c$a r2 = new Pj.c$a     // Catch: Pj.o -> L82
            r2.<init>()     // Catch: Pj.o -> L82
        L52:
            r0.f60076a = r7     // Catch: Pj.o -> L82
            r0.f60077b = r8     // Catch: Pj.o -> L82
            r0.f60078c = r2     // Catch: Pj.o -> L82
            r0.f60081f = r4     // Catch: Pj.o -> L82
            java.lang.Object r9 = r2.a(r0)     // Catch: Pj.o -> L82
            if (r9 != r1) goto L61
            goto L81
        L61:
            r5 = r2
            r2 = r7
            r7 = r5
        L64:
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: Pj.o -> L82
            boolean r9 = r9.booleanValue()     // Catch: Pj.o -> L82
            if (r9 == 0) goto L82
            java.lang.Object r9 = r7.next()     // Catch: Pj.o -> L82
            r8.invoke(r9)     // Catch: Pj.o -> L82
            r0.f60076a = r2     // Catch: Pj.o -> L82
            r0.f60077b = r8     // Catch: Pj.o -> L82
            r0.f60078c = r7     // Catch: Pj.o -> L82
            r0.f60081f = r3     // Catch: Pj.o -> L82
            java.lang.Object r9 = r6.e(r2, r9, r0)     // Catch: Pj.o -> L82
            if (r9 != r1) goto L2f
        L81:
            return r1
        L82:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p195j3.AbstractC5090j.g(android.content.Context, com.apple.android.music.social.fragments.onboarding.v, gi.c):java.lang.Object");
    }

    public abstract Object h(ArrayList arrayList, o oVar);

    public final Object i(Object obj, p150gi.c cVar) {
        Object objI = this.f60085d.I(obj, cVar);
        return objI == a.COROUTINE_SUSPENDED ? objI : Unit.f62964a;
    }

    public void b() {
    }
}
