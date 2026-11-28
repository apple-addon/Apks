package com.apple.android.music.navigation.deeplink;

import android.net.Uri;
import android.os.Bundle;
import com.apple.android.music.R;
import com.apple.android.music.common.EnumC3570z;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String[] f45626a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y f45627b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f45628c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final EnumC3570z f45629d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f45630e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Set<EnumC3834c> f45631f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final N9.a f45632g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Set<String> f45633h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final EnumC3832a f45634i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Class<?> f45635j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p308oi.r<Uri, Map<String, String>, String, Bundle, Unit> f45636k;
    public final p308oi.p<Uri, Bundle, Unit> l;

    public j() {
        throw null;
    }

    public j(String[] paths, y type, int i10, EnumC3570z enumC3570z, String str, Set set, N9.a aVar, Set set2, EnumC3832a enumC3832a, Class cls, p308oi.r rVar, D7.l lVar, int i11) {
        type = (i11 & 2) != 0 ? y.APP : type;
        i10 = (i11 & 4) != 0 ? R.id.destination_none : i10;
        enumC3570z = (i11 & 8) != 0 ? null : enumC3570z;
        str = (i11 & 16) != 0 ? "url" : str;
        set = (i11 & 32) != 0 ? p042bi.z.f36260a : set;
        aVar = (i11 & 64) != 0 ? null : aVar;
        set2 = (i11 & 128) != 0 ? null : set2;
        enumC3832a = (i11 & 256) != 0 ? null : enumC3832a;
        cls = (i11 & 512) != 0 ? null : cls;
        rVar = (i11 & 1024) != 0 ? new C3840i() : rVar;
        lVar = (i11 & com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 ? null : lVar;
        kotlin.jvm.internal.l.g(paths, "paths");
        kotlin.jvm.internal.l.g(type, "type");
        this.f45626a = paths;
        this.f45627b = type;
        this.f45628c = i10;
        this.f45629d = enumC3570z;
        this.f45630e = str;
        this.f45631f = set;
        this.f45632g = aVar;
        this.f45633h = set2;
        this.f45634i = enumC3832a;
        this.f45635j = cls;
        this.f45636k = rVar;
        this.l = lVar;
        if (type == y.COMMERCE && enumC3832a == null) {
            throw new IllegalArgumentException("Commerce routes must specify a commerceAction");
        }
        if (!set.isEmpty() && (cls != null || (type != y.APP && type != y.APP_ACTIVITY_LEVEL))) {
            throw new IllegalArgumentException("gates are only checked for APP/APP_ACTIVITY_LEVEL routes without activityClass");
        }
        if (aVar != null) {
            if (cls != null || (type != y.APP && type != y.APP_ACTIVITY_LEVEL)) {
                throw new IllegalArgumentException("handlerOverride is only checked for APP/APP_ACTIVITY_LEVEL routes without activityClass");
            }
        }
    }
}
