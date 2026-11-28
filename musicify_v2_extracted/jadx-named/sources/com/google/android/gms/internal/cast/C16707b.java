package com.google.android.gms.internal.cast;

import android.text.TextUtils;
import com.google.android.gms.cast.CastDevice;
import ge.C18732b;
import ge.C18734d;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p170I.C2157v1;
import p582ce.C10312e;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16707b {

    /* JADX INFO: renamed from: v */
    public static final C18732b f54500v = new C18732b("SessionFlowSummary", null);

    /* JADX INFO: renamed from: w */
    public static final String f54501w = "22.2.0";

    /* JADX INFO: renamed from: x */
    public static long f54502x = System.currentTimeMillis();

    /* JADX INFO: renamed from: f */
    public final C16889v1 f54508f;

    /* JADX INFO: renamed from: g */
    public final String f54509g;

    /* JADX INFO: renamed from: i */
    public final long f54511i;

    /* JADX INFO: renamed from: j */
    public C10312e f54512j;

    /* JADX INFO: renamed from: k */
    public String f54513k;

    /* JADX INFO: renamed from: l */
    public String f54514l;

    /* JADX INFO: renamed from: m */
    public C16829o4 f54515m;

    /* JADX INFO: renamed from: n */
    public String f54516n;

    /* JADX INFO: renamed from: o */
    public String f54517o;

    /* JADX INFO: renamed from: p */
    public String f54518p;

    /* JADX INFO: renamed from: q */
    public String f54519q;

    /* JADX INFO: renamed from: r */
    public String f54520r;

    /* JADX INFO: renamed from: s */
    public String f54521s;

    /* JADX INFO: renamed from: u */
    public int f54523u;

    /* JADX INFO: renamed from: a */
    public final C16691Z0 f54503a = new C16691Z0();

    /* JADX INFO: renamed from: b */
    public final List f54504b = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: renamed from: c */
    public final List f54505c = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: renamed from: d */
    public final List f54506d = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: renamed from: e */
    public final Map f54507e = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: t */
    public int f54522t = 0;

    /* JADX INFO: renamed from: h */
    public final long f54510h = System.currentTimeMillis();

    public C16707b(C16889v1 c16889v1, String str) {
        this.f54508f = c16889v1;
        this.f54509g = str;
        long j10 = f54502x;
        f54502x = 1 + j10;
        this.f54511i = j10;
    }

    /* JADX INFO: renamed from: a */
    public final void m20489a(C10312e c10312e) {
        if (c10312e == null) {
            m20490b(2);
            return;
        }
        CastDevice castDeviceM14792j = c10312e.m14792j();
        if (castDeviceM14792j == null) {
            m20490b(3);
            return;
        }
        this.f54512j = c10312e;
        String str = this.f54514l;
        String str2 = castDeviceM14792j.f54192x;
        if (str != null) {
            if (TextUtils.equals(str, str2)) {
                return;
            }
            m20490b(5);
            return;
        }
        this.f54514l = str2;
        this.f54516n = castDeviceM14792j.f54185e;
        this.f54522t = castDeviceM14792j.m20335d0();
        C18734d c18734dM20334b0 = castDeviceM14792j.m20334b0();
        if (c18734dM20334b0 != null) {
            this.f54517o = c18734dM20334b0.f60335d;
            this.f54518p = c18734dM20334b0.f60336e;
            this.f54519q = c18734dM20334b0.f60337f;
            this.f54520r = c18734dM20334b0.f60338g;
            this.f54521s = c18734dM20334b0.f60339h;
        }
        c10312e.m14801i();
    }

    /* JADX INFO: renamed from: b */
    public final void m20490b(int i10) {
        Integer numValueOf = Integer.valueOf(i10 - 1);
        Map map = this.f54507e;
        C16515D c16515d = (C16515D) map.get(numValueOf);
        if (c16515d != null) {
            c16515d.f54320d.incrementAndGet();
            c16515d.f54318b = System.currentTimeMillis();
        } else {
            C16515D c16515d2 = new C16515D(new C2157v1(i10));
            c16515d2.f54319c = this.f54510h;
            map.put(numValueOf, c16515d2);
        }
    }
}
