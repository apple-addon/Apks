package com.apple.android.music.foothill.impl;

import ai.C8546w;
import bi.C10083v;
import com.apple.android.music.foothill.javanative.FairPlayAndroidHWInfo;
import com.apple.android.music.foothill.javanative.FootHillPublic;
import java.security.MessageDigest;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1709B;
import p149Gj.C1732w;
import p152H1.C1865a;
import p326Pb.C4601c;
import p326Pb.C4603e;
import p655g7.C18686d;

/* JADX INFO: renamed from: com.apple.android.music.foothill.impl.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12382d {

    /* JADX INFO: renamed from: a */
    public final C18686d f44320a;

    /* JADX INFO: renamed from: b */
    public String f44321b;

    public C12382d(C18686d connector) {
        C19981l.m26525g(connector, "connector");
        this.f44320a = connector;
    }

    /* JADX INFO: renamed from: b */
    public static String m16344b(FairPlayAndroidHWInfo fairPlayAndroidHWInfo, int i10) {
        FairPlayAndroidHWInfo fairPlayAndroidHWInfoM16356at = fairPlayAndroidHWInfo.m16356at(i10);
        return !fairPlayAndroidHWInfoM16356at.AndroidHwIDFieldFilledFlag() ? C1732w.m2969A(i10 == 0 ? 36 : 14, "0") : C10083v.m14454j0(new C8546w(C4603e.m6905f(fairPlayAndroidHWInfoM16356at.AndroidHwID(), fairPlayAndroidHWInfoM16356at.AndroidHwIDFieldLength())), "", null, null, new C4601c(0), 30);
    }

    /* JADX INFO: renamed from: a */
    public final String m16345a() {
        synchronized (this) {
            String str = this.f44321b;
            if (str != null) {
                return str;
            }
            FairPlayAndroidHWInfo fairPlayAndroidHWInfo = new FairPlayAndroidHWInfo(6L);
            fairPlayAndroidHWInfo.m16356at(0L).AndroidHwIDFieldFilledFlag(false);
            FairPlayAndroidHWInfo fairPlayAndroidHWInfoM16356at = fairPlayAndroidHWInfo.m16356at(0L);
            FairPlayAndroidHWInfo.INSTANCE.getClass();
            fairPlayAndroidHWInfoM16356at.AndroidHwIDFieldEnum(FairPlayAndroidHWInfo.kFairPlayAndroidHwProperties);
            fairPlayAndroidHWInfo.m16356at(0L).AndroidHwIDFieldLength(0);
            fairPlayAndroidHWInfo.m16356at(1L).AndroidHwIDFieldFilledFlag(false);
            fairPlayAndroidHWInfo.m16356at(1L).AndroidHwIDFieldEnum(FairPlayAndroidHWInfo.kFairPlayAndroidMacAddress);
            fairPlayAndroidHWInfo.m16356at(1L).AndroidHwIDFieldLength(0);
            fairPlayAndroidHWInfo.m16356at(0L);
            C1865a.m3098n(FootHillPublic.INSTANCE.FairPlayGetAndroidGUIDFields(fairPlayAndroidHWInfo, 2));
            String strM16344b = m16344b(fairPlayAndroidHWInfo, 0);
            String strM16344b2 = m16344b(fairPlayAndroidHWInfo, 1);
            this.f44320a.getClass();
            byte[] bArrM24818a = this.f44320a.m24818a();
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
            messageDigest.update(bArrM24818a, 0, bArrM24818a.length);
            byte[] bArrDigest = messageDigest.digest();
            C19981l.m26522d(bArrDigest);
            String strM14454j0 = C10083v.m14454j0(new C8546w(bArrDigest), "", null, null, new C4601c(0), 30);
            String strM2887r0 = strM14454j0.length() > 0 ? C1709B.m2887r0(14, strM14454j0) : C1732w.m2969A(14, "0");
            String str2 = strM16344b + "." + strM16344b2 + ".00000000000001." + strM2887r0 + "." + C1732w.m2969A(14, "0") + "." + C1732w.m2969A(14, "0");
            fairPlayAndroidHWInfo.deallocate();
            this.f44321b = str2;
            return str2;
        }
    }
}
