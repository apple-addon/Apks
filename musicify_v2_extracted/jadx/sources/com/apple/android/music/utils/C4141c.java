package com.apple.android.music.utils;

import Gj.C1149a;
import J3.C1367y;
import com.apple.android.music.AppleMusicApplication;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import java.util.Objects;
import kotlin.Unit;

/* JADX INFO: renamed from: com.apple.android.music.utils.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4141c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f51236a = 0;

    /* JADX INFO: renamed from: com.apple.android.music.utils.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends Exception {
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(p150gi.c cVar) {
        C4143d c4143d;
        kotlin.jvm.internal.F f10;
        if (cVar instanceof C4143d) {
            c4143d = (C4143d) cVar;
            int i10 = c4143d.f51243d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c4143d.f51243d = i10 - Integer.MIN_VALUE;
            } else {
                c4143d = new C4143d(this, cVar);
            }
        } else {
            c4143d = new C4143d(this, cVar);
        }
        Object obj = c4143d.f51241b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c4143d.f51243d;
        if (i11 == 0) {
            kotlin.jvm.internal.F fA = C1367y.a(obj);
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            if (!C4153i.w(AppleMusicApplication.a.a())) {
                return null;
            }
            int i12 = Hj.a.f6551d;
            long jV = C1149a.v(5000L, Hj.c.MILLISECONDS);
            C4145e c4145e = new C4145e(fA, null);
            c4143d.f51240a = fA;
            c4143d.f51243d = 1;
            Object objD = Nj.S0.d(Nj.S.e(jV), c4145e, c4143d);
            if (objD == aVar) {
                return aVar;
            }
            f10 = fA;
            obj = objD;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f10 = c4143d.f51240a;
            p020ai.r.b(obj);
        }
        if (((p020ai.q) obj) == null) {
            FirebaseCrashlytics.getInstance().recordException(new a("Play Integrity token request timed out after 5000ms"));
            Unit unit = Unit.f62964a;
        }
        Objects.toString(f10.f62969a);
        return f10.f62969a;
    }
}
