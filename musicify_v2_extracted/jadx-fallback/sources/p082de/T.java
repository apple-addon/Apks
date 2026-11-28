package p082de;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class T extends p082de.C4929h.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p082de.C4925d f56763a;

    public T(p082de.C4925d r1) {
            r0 = this;
            java.util.Objects.requireNonNull(r1)
            r0.f56763a = r1
            r0.<init>()
            return
    }

    @Override // p082de.C4929h.a
    public final void onStatusUpdated() {
            r4 = this;
            de.d r4 = r4.f56763a
            long r0 = r4.i()
            long r2 = r4.f56780b
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L1c
            r4.f56780b = r0
            r4.e()
            long r0 = r4.f56780b
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L1c
            r4.f()
        L1c:
            return
    }

    @Override // p082de.C4929h.a
    public final void zzb(int[] r2) {
            r1 = this;
            java.util.ArrayList r2 = p146ge.C4992a.f(r2)
            de.d r1 = r1.f56763a
            java.util.List r0 = r1.f56782d
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto Lf
            return
        Lf:
            r1.j()
            de.P r0 = r1.f56784f
            r0.evictAll()
            java.util.ArrayList r0 = r1.f56785g
            r0.clear()
            r1.f56782d = r2
            r1.g()
            r1.l()
            r1.k()
            return
    }

    @Override // p082de.C4929h.a
    public final void zzc(int[] r4, int r5) {
            r3 = this;
            if (r5 != 0) goto Lb
            de.d r5 = r3.f56763a
            java.util.List r5 = r5.f56782d
            int r5 = r5.size()
            goto L1a
        Lb:
            de.d r0 = r3.f56763a
            android.util.SparseIntArray r1 = r0.f56783e
            r2 = -1
            int r5 = r1.get(r5, r2)
            if (r5 != r2) goto L1a
            r0.f()
            return
        L1a:
            int r0 = r4.length
            de.d r3 = r3.f56763a
            r3.j()
            java.util.List r1 = r3.f56782d
            java.util.ArrayList r4 = p146ge.C4992a.f(r4)
            r1.addAll(r5, r4)
            r3.g()
            java.util.Set r4 = r3.f56791n
            monitor-enter(r4)
            java.util.Iterator r1 = r4.iterator()     // Catch: java.lang.Throwable -> L43
        L33:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L43
            if (r2 == 0) goto L45
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L43
            de.d$a r2 = (p082de.C4925d.a) r2     // Catch: java.lang.Throwable -> L43
            r2.itemsInsertedInRange(r5, r0)     // Catch: java.lang.Throwable -> L43
            goto L33
        L43:
            r3 = move-exception
            goto L4a
        L45:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L43
            r3.k()
            return
        L4a:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L43
            throw r3
    }

    @Override // p082de.C4929h.a
    public final void zzd(int[] r7) {
            r6 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 0
        L6:
            int r2 = r7.length
            de.d r3 = r6.f56763a
            if (r1 >= r2) goto L2d
            r2 = r7[r1]
            de.P r4 = r3.f56784f
            java.lang.Integer r5 = java.lang.Integer.valueOf(r2)
            r4.remove(r5)
            android.util.SparseIntArray r4 = r3.f56783e
            r5 = -1
            int r2 = r4.get(r2, r5)
            if (r2 != r5) goto L23
            r3.f()
            return
        L23:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.add(r2)
            int r1 = r1 + 1
            goto L6
        L2d:
            java.util.Collections.sort(r0)
            r3.j()
            int[] r6 = p146ge.C4992a.e(r0)
            r3.h(r6)
            r3.k()
            return
    }

    @Override // p082de.C4929h.a
    public final void zze(int[] r8) {
            r7 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 0
        L6:
            int r2 = r8.length
            if (r1 >= r2) goto L30
            r2 = r8[r1]
            de.d r3 = r7.f56763a
            de.P r4 = r3.f56784f
            java.lang.Integer r5 = java.lang.Integer.valueOf(r2)
            r4.remove(r5)
            android.util.SparseIntArray r4 = r3.f56783e
            r5 = -1
            int r6 = r4.get(r2, r5)
            if (r6 != r5) goto L23
            r3.f()
            return
        L23:
            r4.delete(r2)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r6)
            r0.add(r2)
            int r1 = r1 + 1
            goto L6
        L30:
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L37
            return
        L37:
            java.util.Collections.sort(r0)
            de.d r7 = r7.f56763a
            r7.j()
            java.util.List r1 = r7.f56782d
            java.util.ArrayList r8 = p146ge.C4992a.f(r8)
            r1.removeAll(r8)
            r7.g()
            int[] r8 = p146ge.C4992a.e(r0)
            java.util.Set r0 = r7.f56791n
            monitor-enter(r0)
            java.util.Iterator r1 = r0.iterator()     // Catch: java.lang.Throwable -> L66
        L56:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L66
            if (r2 == 0) goto L68
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L66
            de.d$a r2 = (p082de.C4925d.a) r2     // Catch: java.lang.Throwable -> L66
            r2.itemsRemovedAtIndexes(r8)     // Catch: java.lang.Throwable -> L66
            goto L56
        L66:
            r7 = move-exception
            goto L6d
        L68:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L66
            r7.k()
            return
        L6d:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L66
            throw r7
    }

    @Override // p082de.C4929h.a
    public final void zzf(p038be.C3125n[] r10) {
            r9 = this;
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            de.d r9 = r9.f56763a
            java.util.ArrayList r1 = r9.f56785g
            r1.clear()
            r2 = 0
        Ld:
            int r3 = r10.length
            android.util.SparseIntArray r4 = r9.f56783e
            r5 = -1
            if (r2 >= r3) goto L34
            r3 = r10[r2]
            int r6 = r3.f36042b
            de.P r7 = r9.f56784f
            java.lang.Integer r8 = java.lang.Integer.valueOf(r6)
            r7.put(r8, r3)
            int r3 = r4.get(r6, r5)
            if (r3 != r5) goto L2a
            r9.f()
            return
        L2a:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r0.add(r3)
            int r2 = r2 + 1
            goto Ld
        L34:
            java.util.Iterator r10 = r1.iterator()
        L38:
            boolean r2 = r10.hasNext()
            if (r2 == 0) goto L56
            java.lang.Object r2 = r10.next()
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            int r2 = r4.get(r2, r5)
            if (r2 == r5) goto L38
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.add(r2)
            goto L38
        L56:
            r1.clear()
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>(r0)
            java.util.Collections.sort(r10)
            r9.j()
            int[] r10 = p146ge.C4992a.e(r10)
            r9.h(r10)
            r9.k()
            return
    }

    @Override // p082de.C4929h.a
    public final void zzg(java.util.List r6, java.util.List r7, int r8) {
            r5 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = -1
            if (r8 != 0) goto L11
            de.d r8 = r5.f56763a
            java.util.List r8 = r8.f56782d
            int r8 = r8.size()
            goto L3d
        L11:
            boolean r2 = r7.isEmpty()
            r3 = 0
            if (r2 == 0) goto L25
            de.d r8 = r5.f56763a
            java.lang.Object[] r2 = new java.lang.Object[r3]
            ge.b r8 = r8.f56779a
            java.lang.String r3 = "Received a Queue Reordered message with an empty reordered items IDs list."
            r8.c(r3, r2)
            r8 = r1
            goto L3d
        L25:
            de.d r2 = r5.f56763a
            android.util.SparseIntArray r2 = r2.f56783e
            int r8 = r2.get(r8, r1)
            if (r8 != r1) goto L3d
            java.lang.Object r8 = r7.get(r3)
            java.lang.Integer r8 = (java.lang.Integer) r8
            int r8 = r8.intValue()
            int r8 = r2.get(r8, r1)
        L3d:
            java.util.Iterator r7 = r7.iterator()
        L41:
            boolean r2 = r7.hasNext()
            if (r2 == 0) goto L67
            java.lang.Object r2 = r7.next()
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            de.d r3 = r5.f56763a
            android.util.SparseIntArray r4 = r3.f56783e
            int r2 = r4.get(r2, r1)
            if (r2 != r1) goto L5f
            r3.f()
            return
        L5f:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.add(r2)
            goto L41
        L67:
            de.d r5 = r5.f56763a
            r5.j()
            r5.f56782d = r6
            r5.g()
            java.util.Set r6 = r5.f56791n
            monitor-enter(r6)
            java.util.Iterator r7 = r6.iterator()     // Catch: java.lang.Throwable -> L88
        L78:
            boolean r1 = r7.hasNext()     // Catch: java.lang.Throwable -> L88
            if (r1 == 0) goto L8a
            java.lang.Object r1 = r7.next()     // Catch: java.lang.Throwable -> L88
            de.d$a r1 = (p082de.C4925d.a) r1     // Catch: java.lang.Throwable -> L88
            r1.itemsReorderedAtIndexes(r0, r8)     // Catch: java.lang.Throwable -> L88
            goto L78
        L88:
            r5 = move-exception
            goto L8f
        L8a:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L88
            r5.k()
            return
        L8f:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L88
            throw r5
    }

    @Override // p082de.C4929h.a
    public final void zzh() {
            r0 = this;
            de.d r0 = r0.f56763a
            r0.f()
            return
    }
}
