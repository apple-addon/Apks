package U2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: compiled from: MusicApp */
    public static class a {
        public static void a(java.io.FileDescriptor r0) throws android.system.ErrnoException {
                android.system.Os.close(r0)
                return
        }

        public static java.io.FileDescriptor b(java.io.FileDescriptor r0) throws android.system.ErrnoException {
                java.io.FileDescriptor r0 = android.system.Os.dup(r0)
                return r0
        }

        public static long c(java.io.FileDescriptor r0, long r1, int r3) throws android.system.ErrnoException {
                long r0 = android.system.Os.lseek(r0, r1, r3)
                return r0
        }
    }

    /* JADX INFO: renamed from: U2.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0229b {
        public static void a(android.media.MediaMetadataRetriever r0, android.media.MediaDataSource r1) {
                r0.setDataSource(r1)
                return
        }
    }

    public static long[] a(java.io.Serializable r4) {
            boolean r0 = r4 instanceof int[]
            if (r0 == 0) goto L16
            int[] r4 = (int[]) r4
            int r0 = r4.length
            long[] r0 = new long[r0]
            r1 = 0
        La:
            int r2 = r4.length
            if (r1 >= r2) goto L15
            r2 = r4[r1]
            long r2 = (long) r2
            r0[r1] = r2
            int r1 = r1 + 1
            goto La
        L15:
            return r0
        L16:
            boolean r0 = r4 instanceof long[]
            if (r0 == 0) goto L1d
            long[] r4 = (long[]) r4
            return r4
        L1d:
            r4 = 0
            return r4
    }
}
