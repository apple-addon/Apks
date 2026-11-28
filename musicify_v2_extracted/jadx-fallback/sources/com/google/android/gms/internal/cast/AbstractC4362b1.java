package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.b1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4362b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53086a;

    public /* synthetic */ AbstractC4362b1(int r1) {
            r0 = this;
            r0.f53086a = r1
            r0.<init>()
            return
    }

    public java.lang.String toString() {
            r1 = this;
            int r0 = r1.f53086a
            switch(r0) {
                case 0: goto La;
                default: goto L5;
            }
        L5:
            java.lang.String r1 = super.toString()
            return r1
        La:
            com.google.android.gms.internal.cast.d6 r1 = (com.google.android.gms.internal.cast.ScheduledFutureC4383d6) r1
            com.google.android.gms.internal.cast.K5 r1 = r1.f53114b
            java.lang.String r1 = r1.toString()
            return r1
    }
}
