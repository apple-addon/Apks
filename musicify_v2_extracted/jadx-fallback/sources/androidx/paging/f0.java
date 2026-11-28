package androidx.paging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f0 extends androidx.paging.e0.a<java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.paging.e0<java.lang.Object> f32725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Nj.C1709l f32726b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.paging.e0.b f32727c;

    public f0(androidx.paging.e0 r1, Nj.C1709l r2, androidx.paging.e0.b r3) {
            r0 = this;
            r0.f32725a = r1
            r0.f32726b = r2
            r0.f32727c = r3
            r0.<init>()
            return
    }

    @Override // androidx.paging.e0.a
    public final void a(int r8, java.util.List r9) {
            r7 = this;
            androidx.paging.e0<java.lang.Object> r0 = r7.f32725a
            boolean r0 = r0.d()
            if (r0 == 0) goto L19
            androidx.paging.h$a r1 = new androidx.paging.h$a
            bi.x r2 = p042bi.x.f36258a
            r5 = 0
            r6 = 0
            r3 = 0
            r4 = 0
            r1.<init>(r2, r3, r4, r5, r6)
            Nj.l r7 = r7.f32726b
            r7.resumeWith(r1)
            return
        L19:
            int r0 = r9.size()
            androidx.paging.h$a r1 = new androidx.paging.h$a
            r3 = 0
            if (r0 != r8) goto L24
            r4 = r3
            goto L29
        L24:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r4 = r0
        L29:
            int r0 = r9.size()
            int r6 = r8 - r0
            r5 = 0
            r2 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            androidx.paging.e0$b r8 = r7.f32727c
            r7.c(r8, r1)
            return
    }

    @Override // androidx.paging.e0.a
    public final void b(int r9, java.util.List r10) {
            r8 = this;
            java.lang.String r0 = "data"
            kotlin.jvm.internal.l.g(r10, r0)
            androidx.paging.e0<java.lang.Object> r0 = r8.f32725a
            boolean r0 = r0.d()
            if (r0 == 0) goto L1e
            androidx.paging.h$a r1 = new androidx.paging.h$a
            bi.x r2 = p042bi.x.f36258a
            r5 = 0
            r6 = 0
            r3 = 0
            r4 = 0
            r1.<init>(r2, r3, r4, r5, r6)
            Nj.l r8 = r8.f32726b
            r8.resumeWith(r1)
            return
        L1e:
            androidx.paging.h$a r2 = new androidx.paging.h$a
            if (r9 != 0) goto L25
            r0 = 0
        L23:
            r4 = r0
            goto L2a
        L25:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r9)
            goto L23
        L2a:
            int r0 = r10.size()
            int r0 = r0 + r9
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
            r7 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r9
            r3 = r10
            r2.<init>(r3, r4, r5, r6, r7)
            androidx.paging.e0$b r9 = r8.f32727c
            r8.c(r9, r2)
            return
    }

    public final void c(androidx.paging.e0.b r5, androidx.paging.AbstractC2935h.a<java.lang.Object> r6) {
            r4 = this;
            boolean r0 = r5.f32718d
            if (r0 == 0) goto L6d
            int r0 = r6.f32751d
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r0 == r1) goto L65
            int r2 = r6.f32752e
            if (r2 == r1) goto L65
            int r5 = r5.f32717c
            if (r2 <= 0) goto L52
            java.util.List<Value> r1 = r6.f32748a
            int r3 = r1.size()
            int r3 = r3 % r5
            if (r3 != 0) goto L1c
            goto L52
        L1c:
            int r4 = r1.size()
            int r4 = r4 + r0
            int r4 = r4 + r2
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "PositionalDataSource requires initial load size to be a multiple of page size to support internal tiling. loadSize "
            r2.<init>(r3)
            int r1 = r1.size()
            r2.append(r1)
            java.lang.String r1 = ", position "
            r2.append(r1)
            r2.append(r0)
            java.lang.String r0 = ", totalCount "
            r2.append(r0)
            r2.append(r4)
            java.lang.String r4 = ", pageSize "
            r2.append(r4)
            r2.append(r5)
            java.lang.String r4 = r2.toString()
            r6.<init>(r4)
            throw r6
        L52:
            int r1 = r0 % r5
            if (r1 != 0) goto L57
            goto L6d
        L57:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "Initial load must be pageSize aligned.Position = "
            java.lang.String r1 = ", pageSize = "
            java.lang.String r5 = J3.r.d(r0, r5, r6, r1)
            r4.<init>(r5)
            throw r4
        L65:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "Placeholders requested, but totalCount not provided. Please call the three-parameter onResult method, or disable placeholders in the PagedList.Config"
            r4.<init>(r5)
            throw r4
        L6d:
            Nj.l r4 = r4.f32726b
            r4.resumeWith(r6)
            return
    }
}
