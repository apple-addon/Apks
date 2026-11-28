package com.google.android.gms.internal.cast;

import Je.C1513p;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import p060ce.C3205e;
import p146ge.C4993b;
import p245le.InterfaceC5409n;
import p519ze.C7094j;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C4401g0 implements Ve.g, InterfaceC5409n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f53136a;

    public /* synthetic */ C4401g0(Object obj) {
        this.f53136a = obj;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x0158  */
    /* JADX WARN: Code duplicated, block: B:78:0x0170  */
    /* JADX WARN: Code duplicated, block: B:85:0x019c  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0194, code lost:
    
        if (r3 == r4) goto L82;
     */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, java.lang.String, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object, java.lang.String, kotlin.coroutines.Continuation] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(java.lang.Long r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.util.LinkedHashMap r26, p150gi.c r27) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 416
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.cast.C4401g0.a(java.lang.Long, java.lang.String, java.lang.String, java.lang.String, java.util.LinkedHashMap, gi.c):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p245le.InterfaceC5409n
    public void accept(Object obj, Object obj2) {
        p499ye.b bVar = new p499ye.b((Ve.l) obj2);
        Je.X x10 = (Je.X) ((Je.V) obj).z();
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(x10.f9350g);
        int i10 = C1513p.f9361a;
        parcelObtain.writeStrongBinder(bVar);
        C7094j c7094j = (C7094j) this.f53136a;
        parcelObtain.writeInt(1);
        c7094j.writeToParcel(parcelObtain, 0);
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            x10.f9349f.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain.recycle();
            parcelObtain2.recycle();
        }
    }

    @Override // Ve.g
    public void onSuccess(Object obj) {
        C4993b c4993b = C3205e.f37257n;
        ((C4385e0) this.f53136a).a(new Status(0, null, null, null));
    }
}
