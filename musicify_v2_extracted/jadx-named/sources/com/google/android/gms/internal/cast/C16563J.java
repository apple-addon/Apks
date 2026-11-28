package com.google.android.gms.internal.cast;

import android.content.Context;
import be.C10003m0;
import be.C9988f;
import ee.C18297r;
import java.util.Collections;
import java.util.List;
import p582ce.AbstractC10319l;
import p582ce.C10310c;
import p582ce.C10312e;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16563J extends AbstractC10319l {

    /* JADX INFO: renamed from: d */
    public final C10310c f54368d;

    /* JADX INFO: renamed from: e */
    public final BinderC16690Z f54369e;

    /* JADX WARN: Illegal instructions before constructor call */
    public C16563J(Context context, C10310c c10310c, BinderC16690Z binderC16690Z) {
        String strM14247a;
        boolean zIsEmpty = Collections.unmodifiableList(c10310c.f37825b).isEmpty();
        String str = c10310c.f37824a;
        if (zIsEmpty) {
            strM14247a = C9988f.m14234a(str);
        } else {
            List listUnmodifiableList = Collections.unmodifiableList(c10310c.f37825b);
            if (str == null) {
                throw new IllegalArgumentException("applicationId cannot be null");
            }
            if (listUnmodifiableList == null) {
                throw new IllegalArgumentException("namespaces cannot be null");
            }
            strM14247a = new C10003m0(str, listUnmodifiableList).m14247a();
        }
        super(context, strM14247a);
        this.f54368d = c10310c;
        this.f54369e = binderC16690Z;
    }

    @Override // p582ce.AbstractC10319l
    /* JADX INFO: renamed from: a */
    public final C10312e mo14807a(String str) {
        Context context = this.f37856a;
        C10310c c10310c = this.f54368d;
        BinderC16690Z binderC16690Z = this.f54369e;
        return new C10312e(this.f37856a, this.f37857b, str, c10310c, binderC16690Z, new C18297r(context, c10310c, binderC16690Z));
    }

    @Override // p582ce.AbstractC10319l
    /* JADX INFO: renamed from: b */
    public final boolean mo14808b() {
        return this.f54368d.f37828e;
    }
}
