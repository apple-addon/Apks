package com.apple.android.music.navigation.deeplink;

import android.net.Uri;
import android.os.Bundle;
import bi.C10087z;
import com.apple.android.music.R;
import com.apple.android.music.common.EnumC12179z;
import com.google.android.exoplayer2.C16311C;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p073D7.C0806l;
import p283N9.C3948a;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21239r;

/* JADX INFO: renamed from: com.apple.android.music.navigation.deeplink.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13402j {

    /* JADX INFO: renamed from: a */
    public final String[] f46874a;

    /* JADX INFO: renamed from: b */
    public final EnumC13417y f46875b;

    /* JADX INFO: renamed from: c */
    public final int f46876c;

    /* JADX INFO: renamed from: d */
    public final EnumC12179z f46877d;

    /* JADX INFO: renamed from: e */
    public final String f46878e;

    /* JADX INFO: renamed from: f */
    public final Set<EnumC13395c> f46879f;

    /* JADX INFO: renamed from: g */
    public final C3948a f46880g;

    /* JADX INFO: renamed from: h */
    public final Set<String> f46881h;

    /* JADX INFO: renamed from: i */
    public final EnumC13393a f46882i;

    /* JADX INFO: renamed from: j */
    public final Class<?> f46883j;

    /* JADX INFO: renamed from: k */
    public final InterfaceC21239r<Uri, Map<String, String>, String, Bundle, Unit> f46884k;

    /* JADX INFO: renamed from: l */
    public final InterfaceC21237p<Uri, Bundle, Unit> f46885l;

    public C13402j() {
        throw null;
    }

    public C13402j(String[] paths, EnumC13417y type, int i10, EnumC12179z enumC12179z, String str, Set set, C3948a c3948a, Set set2, EnumC13393a enumC13393a, Class cls, InterfaceC21239r interfaceC21239r, C0806l c0806l, int i11) {
        type = (i11 & 2) != 0 ? EnumC13417y.APP : type;
        i10 = (i11 & 4) != 0 ? R.id.destination_none : i10;
        enumC12179z = (i11 & 8) != 0 ? null : enumC12179z;
        str = (i11 & 16) != 0 ? "url" : str;
        set = (i11 & 32) != 0 ? C10087z.f36821a : set;
        c3948a = (i11 & 64) != 0 ? null : c3948a;
        set2 = (i11 & 128) != 0 ? null : set2;
        enumC13393a = (i11 & 256) != 0 ? null : enumC13393a;
        cls = (i11 & 512) != 0 ? null : cls;
        interfaceC21239r = (i11 & 1024) != 0 ? new C13401i() : interfaceC21239r;
        c0806l = (i11 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 ? null : c0806l;
        C19981l.m26525g(paths, "paths");
        C19981l.m26525g(type, "type");
        this.f46874a = paths;
        this.f46875b = type;
        this.f46876c = i10;
        this.f46877d = enumC12179z;
        this.f46878e = str;
        this.f46879f = set;
        this.f46880g = c3948a;
        this.f46881h = set2;
        this.f46882i = enumC13393a;
        this.f46883j = cls;
        this.f46884k = interfaceC21239r;
        this.f46885l = c0806l;
        if (type == EnumC13417y.COMMERCE && enumC13393a == null) {
            throw new IllegalArgumentException("Commerce routes must specify a commerceAction");
        }
        if (!set.isEmpty() && (cls != null || (type != EnumC13417y.APP && type != EnumC13417y.APP_ACTIVITY_LEVEL))) {
            throw new IllegalArgumentException("gates are only checked for APP/APP_ACTIVITY_LEVEL routes without activityClass");
        }
        if (c3948a != null) {
            if (cls != null || (type != EnumC13417y.APP && type != EnumC13417y.APP_ACTIVITY_LEVEL)) {
                throw new IllegalArgumentException("handlerOverride is only checked for APP/APP_ACTIVITY_LEVEL routes without activityClass");
            }
        }
    }
}
