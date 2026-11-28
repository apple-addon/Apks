package com.google.android.gms.internal.cast;

import android.content.Context;
import java.util.Collections;
import java.util.List;
import p038be.C3117f;
import p060ce.AbstractC3212l;
import p060ce.C3203c;
import p060ce.C3205e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class J extends AbstractC3212l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C3203c f52932d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Z f52933e;

    /* JADX WARN: Illegal instructions before constructor call */
    public J(Context context, C3203c c3203c, Z z10) {
        String strA;
        boolean zIsEmpty = Collections.unmodifiableList(c3203c.f37245b).isEmpty();
        String str = c3203c.f37244a;
        if (zIsEmpty) {
            strA = C3117f.a(str);
        } else {
            List listUnmodifiableList = Collections.unmodifiableList(c3203c.f37245b);
            if (str == null) {
                throw new IllegalArgumentException("applicationId cannot be null");
            }
            if (listUnmodifiableList == null) {
                throw new IllegalArgumentException("namespaces cannot be null");
            }
            strA = new p038be.m0(str, listUnmodifiableList).a();
        }
        super(context, strA);
        this.f52932d = c3203c;
        this.f52933e = z10;
    }

    @Override // p060ce.AbstractC3212l
    public final C3205e a(String str) {
        Context context = this.f37274a;
        C3203c c3203c = this.f52932d;
        Z z10 = this.f52933e;
        return new C3205e(this.f37274a, this.f37275b, str, c3203c, z10, new p104ee.r(context, c3203c, z10));
    }

    @Override // p060ce.AbstractC3212l
    public final boolean b() {
        return this.f52932d.f37248e;
    }
}
