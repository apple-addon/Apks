package com.apple.android.music.foothill.impl;

import Gj.B;
import Gj.w;
import com.apple.android.music.foothill.javanative.FairPlayAndroidHWInfo;
import com.apple.android.music.foothill.javanative.FootHillPublic;
import java.security.MessageDigest;
import kotlin.jvm.internal.l;
import p042bi.v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p139g7.d f43106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f43107b;

    public d(p139g7.d connector) {
        l.g(connector, "connector");
        this.f43106a = connector;
    }

    public static String b(FairPlayAndroidHWInfo fairPlayAndroidHWInfo, int i10) {
        FairPlayAndroidHWInfo fairPlayAndroidHWInfoAt = fairPlayAndroidHWInfo.at(i10);
        return !fairPlayAndroidHWInfoAt.AndroidHwIDFieldFilledFlag() ? w.A(i10 == 0 ? 36 : 14, "0") : v.j0(new p020ai.w(Pb.e.f(fairPlayAndroidHWInfoAt.AndroidHwID(), fairPlayAndroidHWInfoAt.AndroidHwIDFieldLength())), "", null, null, new Pb.c(0), 30);
    }

    public final String a() {
        synchronized (this) {
            String str = this.f43107b;
            if (str != null) {
                return str;
            }
            FairPlayAndroidHWInfo fairPlayAndroidHWInfo = new FairPlayAndroidHWInfo(6L);
            fairPlayAndroidHWInfo.at(0L).AndroidHwIDFieldFilledFlag(false);
            FairPlayAndroidHWInfo fairPlayAndroidHWInfoAt = fairPlayAndroidHWInfo.at(0L);
            FairPlayAndroidHWInfo.INSTANCE.getClass();
            fairPlayAndroidHWInfoAt.AndroidHwIDFieldEnum(FairPlayAndroidHWInfo.kFairPlayAndroidHwProperties);
            fairPlayAndroidHWInfo.at(0L).AndroidHwIDFieldLength(0);
            fairPlayAndroidHWInfo.at(1L).AndroidHwIDFieldFilledFlag(false);
            fairPlayAndroidHWInfo.at(1L).AndroidHwIDFieldEnum(FairPlayAndroidHWInfo.kFairPlayAndroidMacAddress);
            fairPlayAndroidHWInfo.at(1L).AndroidHwIDFieldLength(0);
            fairPlayAndroidHWInfo.at(0L);
            H1.a.n(FootHillPublic.INSTANCE.FairPlayGetAndroidGUIDFields(fairPlayAndroidHWInfo, 2));
            String strB = b(fairPlayAndroidHWInfo, 0);
            String strB2 = b(fairPlayAndroidHWInfo, 1);
            this.f43106a.getClass();
            byte[] bArrA = this.f43106a.a();
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
            messageDigest.update(bArrA, 0, bArrA.length);
            byte[] bArrDigest = messageDigest.digest();
            l.d(bArrDigest);
            String strJ0 = v.j0(new p020ai.w(bArrDigest), "", null, null, new Pb.c(0), 30);
            String strR0 = strJ0.length() > 0 ? B.r0(14, strJ0) : w.A(14, "0");
            String str2 = strB + "." + strB2 + ".00000000000001." + strR0 + "." + w.A(14, "0") + "." + w.A(14, "0");
            fairPlayAndroidHWInfo.deallocate();
            this.f43107b = str2;
            return str2;
        }
    }
}
