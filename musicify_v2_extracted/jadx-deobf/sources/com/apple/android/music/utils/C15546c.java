package com.apple.android.music.utils;

import ai.C8540q;
import ai.C8541r;
import com.apple.android.music.AppleMusicApplication;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.C19964F;
import p149Gj.C1710a;
import p169Hj.C2035a;
import p169Hj.EnumC2037c;
import p195J3.C2535y;
import p292Nj.C4075S;
import p292Nj.C4076S0;

/* JADX INFO: renamed from: com.apple.android.music.utils.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15546c {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f52617a = 0;

    /* JADX INFO: renamed from: com.apple.android.music.utils.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends Exception {
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m19390a(AbstractC18775c abstractC18775c) {
        C15549d c15549d;
        C19964F c19964f;
        if (abstractC18775c instanceof C15549d) {
            c15549d = (C15549d) abstractC18775c;
            int i10 = c15549d.f52624d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c15549d.f52624d = i10 - Integer.MIN_VALUE;
            } else {
                c15549d = new C15549d(this, abstractC18775c);
            }
        } else {
            c15549d = new C15549d(this, abstractC18775c);
        }
        Object obj = c15549d.f52622b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c15549d.f52624d;
        if (i11 == 0) {
            C19964F c19964fM4050a = C2535y.m4050a(obj);
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            if (!C15564i.m19440w(AppleMusicApplication.C10541a.m15193a())) {
                return null;
            }
            int i12 = C2035a.f6615d;
            long jM2908v = C1710a.m2908v(5000L, EnumC2037c.MILLISECONDS);
            C15552e c15552e = new C15552e(c19964fM4050a, null);
            c15549d.f52621a = c19964fM4050a;
            c15549d.f52624d = 1;
            Object objM6185d = C4076S0.m6185d(C4075S.m6181e(jM2908v), c15552e, c15549d);
            if (objM6185d == enumC18475a) {
                return enumC18475a;
            }
            c19964f = c19964fM4050a;
            obj = objM6185d;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c19964f = c15549d.f52621a;
            C8541r.m11034b(obj);
        }
        if (((C8540q) obj) == null) {
            FirebaseCrashlytics.getInstance().recordException(new a("Play Integrity token request timed out after 5000ms"));
            Unit unit = Unit.f64582a;
        }
        Objects.toString(c19964f.f64587a);
        return c19964f.f64587a;
    }
}
